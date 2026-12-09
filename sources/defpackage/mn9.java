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
public final class mn9 extends FrameLayout implements fwb, oub {
    public final iwb a;
    public final uy8 b;
    public final AnimatedArrowDrawable c;
    public final yn9 d;
    public final Paint e;
    public vl0 f;
    public sp9 h;
    public boolean n;

    public mn9(Context context, iwb iwbVar) {
        super(context);
        this.e = new Paint();
        this.a = iwbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(nwb.w0(nwb.sl, iwbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new jo(this, (byte) 9));
        uy8 uy8Var = new uy8((byte) 2, context, this);
        this.b = uy8Var;
        uy8Var.setOnClickListener(new zt8(this, (byte) 12));
        addView(uy8Var, k1f.e(53, -1, 51));
        yn9 yn9Var = new yn9(context, iwbVar);
        this.d = yn9Var;
        yn9Var.setAllowNewlines(false);
        yn9Var.setTextSize(1, bna.R0);
        yn9Var.setHint(kh6.M0(2131754003, null));
        yn9Var.setPadding(0, bm.M(14.0f), 0, bm.M(12.66f));
        yn9Var.setListener(new jn9(this));
        yn9Var.setDelegate(new qj9(this, (byte) 2));
        addView(yn9Var, k1f.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.sl));
        hashSet.add(Integer.valueOf(nwb.ul));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pub pubVar;
        sp9 sp9Var = this.h;
        if (sp9Var != null) {
            pubVar = sp9Var.a.getTextSelectionHelper();
        } else {
            pubVar = null;
        }
        if (pubVar != null) {
            yn9 yn9Var = this.d;
            if (yn9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(yn9Var.getPaddingLeft() + yn9Var.getLeft(), yn9Var.getPaddingTop() + yn9Var.getTop());
                pubVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public yn9 getEditText() {
        return this.d;
    }

    public vl0 getRow() {
        return this.f;
    }

    @Override
    public final void j(ArrayList arrayList) {
        yn9 yn9Var = this.d;
        Layout layout = yn9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new kn9(this, layout, yn9Var.getPaddingLeft() + yn9Var.getLeft(), yn9Var.getPaddingTop() + yn9Var.getTop()));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        vl0 vl0Var = this.f;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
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
        int i = nwb.sl;
        iwb iwbVar = this.a;
        int w0 = nwb.w0(i, iwbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(w0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(nwb.w0(nwb.ul, iwbVar));
    }
}
