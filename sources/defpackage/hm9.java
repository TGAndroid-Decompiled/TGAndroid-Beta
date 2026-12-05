package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class hm9 extends FrameLayout implements evb, ltb {
    public final hvb a;
    public final fx8 b;
    public final AnimatedArrowDrawable c;
    public final tm9 d;
    public final Paint e;
    public kl0 f;
    public mo9 h;
    public boolean n;

    public hm9(Context context, hvb hvbVar) {
        super(context);
        this.e = new Paint();
        this.a = hvbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(lvb.v0(lvb.ul, hvbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new wn(this, (byte) 9));
        fx8 fx8Var = new fx8((byte) 1, context, this);
        this.b = fx8Var;
        fx8Var.setOnClickListener(new au8(this, (byte) 10));
        addView(fx8Var, j0f.e(53, -1, 51));
        tm9 tm9Var = new tm9(context, hvbVar);
        this.d = tm9Var;
        tm9Var.setAllowNewlines(false);
        tm9Var.setTextSize(1, tla.R0);
        tm9Var.setHint(ag6.M0(2131754003, null));
        tm9Var.setPadding(0, pl.M(14.0f), 0, pl.M(12.66f));
        tm9Var.setListener(new em9(this));
        tm9Var.setDelegate(new pl9(this, (byte) 1));
        addView(tm9Var, j0f.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.ul));
        hashSet.add(Integer.valueOf(lvb.wl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mtb mtbVar;
        mo9 mo9Var = this.h;
        if (mo9Var != null) {
            mtbVar = mo9Var.a.getTextSelectionHelper();
        } else {
            mtbVar = null;
        }
        if (mtbVar != null) {
            tm9 tm9Var = this.d;
            if (tm9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(tm9Var.getPaddingLeft() + tm9Var.getLeft(), tm9Var.getPaddingTop() + tm9Var.getTop());
                mtbVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public tm9 getEditText() {
        return this.d;
    }

    public kl0 getRow() {
        return this.f;
    }

    @Override
    public final void k(ArrayList arrayList) {
        tm9 tm9Var = this.d;
        Layout layout = tm9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new fm9(this, layout, tm9Var.getPaddingLeft() + tm9Var.getLeft(), tm9Var.getPaddingTop() + tm9Var.getTop()));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        kl0 kl0Var = this.f;
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockDetails) && ((TL_iv.pageBlockDetails) pageBlock).open) {
                return;
            }
        }
        int measuredHeight = getMeasuredHeight();
        canvas.drawRect(0.0f, measuredHeight - 1, getMeasuredWidth(), measuredHeight, this.e);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setLocked(boolean z) {
        this.d.setLocked(z);
    }

    @Override
    public final void updateColors() {
        this.d.updateColors();
        int i = lvb.ul;
        hvb hvbVar = this.a;
        int v0 = lvb.v0(i, hvbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(lvb.v0(lvb.wl, hvbVar));
    }
}
