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
public final class kk9 extends FrameLayout implements vsb, drb {
    public final ysb a;
    public final hv8 b;
    public final AnimatedArrowDrawable c;
    public final wk9 d;
    public final Paint e;
    public xk0 f;
    public qm9 h;
    public boolean n;

    public kk9(Context context, ysb ysbVar) {
        super(context);
        this.e = new Paint();
        this.a = ysbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(ctb.v0(ctb.ul, ysbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new in(this, (byte) 9));
        hv8 hv8Var = new hv8((byte) 1, context, this);
        this.b = hv8Var;
        hv8Var.setOnClickListener(new gs8(this, (byte) 9));
        addView(hv8Var, uxe.e(53, -1, 51));
        wk9 wk9Var = new wk9(context, ysbVar);
        this.d = wk9Var;
        wk9Var.setAllowNewlines(false);
        wk9Var.setTextSize(1, vja.S0);
        wk9Var.setHint(ve6.M0(2131754003, null));
        wk9Var.setPadding(0, gl.M(14.0f), 0, gl.M(12.66f));
        wk9Var.setListener(new hk9(this));
        wk9Var.setDelegate(new fg9(this, (byte) 2));
        addView(wk9Var, uxe.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.ul));
        hashSet.add(Integer.valueOf(ctb.wl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        erb erbVar;
        qm9 qm9Var = this.h;
        if (qm9Var != null) {
            erbVar = qm9Var.a.getTextSelectionHelper();
        } else {
            erbVar = null;
        }
        if (erbVar != null) {
            wk9 wk9Var = this.d;
            if (wk9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(wk9Var.getPaddingLeft() + wk9Var.getLeft(), wk9Var.getPaddingTop() + wk9Var.getTop());
                erbVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public wk9 getEditText() {
        return this.d;
    }

    public xk0 getRow() {
        return this.f;
    }

    @Override
    public final void k(ArrayList arrayList) {
        wk9 wk9Var = this.d;
        Layout layout = wk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new ik9(this, layout, wk9Var.getPaddingLeft() + wk9Var.getLeft(), wk9Var.getPaddingTop() + wk9Var.getTop()));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xk0 xk0Var = this.f;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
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
        int i = ctb.ul;
        ysb ysbVar = this.a;
        int v0 = ctb.v0(i, ysbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(ctb.v0(ctb.wl, ysbVar));
    }
}
