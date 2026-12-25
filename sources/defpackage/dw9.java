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
public final class dw9 extends FrameLayout implements w6c, e5c {
    public final z6c a;
    public final a79 b;
    public final AnimatedArrowDrawable c;
    public final pw9 d;
    public final Paint e;
    public mn0 f;
    public iy9 h;
    public boolean n;

    public dw9(Context context, z6c z6cVar) {
        super(context);
        this.e = new Paint();
        this.a = z6cVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(d7c.u0(d7c.ml, z6cVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new lp(this, (byte) 9));
        a79 a79Var = new a79((byte) 2, context, this);
        this.b = a79Var;
        a79Var.setOnClickListener(new uy8(this, (byte) 15));
        addView(a79Var, eff.e(53, -1, 51));
        pw9 pw9Var = new pw9(context, z6cVar);
        this.d = pw9Var;
        pw9Var.setAllowNewlines(false);
        pw9Var.setTextSize(1, xwa.S0);
        pw9Var.setHint(uo6.M0(2131753971, null));
        pw9Var.setPadding(0, cn.M(14.0f), 0, cn.M(12.66f));
        pw9Var.setListener(new aw9(this));
        pw9Var.setDelegate(new zj9(this, (byte) 5));
        addView(pw9Var, eff.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.ml));
        hashSet.add(Integer.valueOf(d7c.ol));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        f5c f5cVar;
        iy9 iy9Var = this.h;
        if (iy9Var != null) {
            f5cVar = iy9Var.a.getTextSelectionHelper();
        } else {
            f5cVar = null;
        }
        if (f5cVar != null) {
            pw9 pw9Var = this.d;
            if (pw9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(pw9Var.getPaddingLeft() + pw9Var.getLeft(), pw9Var.getPaddingTop() + pw9Var.getTop());
                f5cVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g(ArrayList arrayList) {
        pw9 pw9Var = this.d;
        Layout layout = pw9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new bw9(this, layout, pw9Var.getPaddingLeft() + pw9Var.getLeft(), pw9Var.getPaddingTop() + pw9Var.getTop()));
    }

    public pw9 getEditText() {
        return this.d;
    }

    public mn0 getRow() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        mn0 mn0Var = this.f;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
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
        int i = d7c.ml;
        z6c z6cVar = this.a;
        int u0 = d7c.u0(i, z6cVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(d7c.u0(d7c.ol, z6cVar));
    }
}
