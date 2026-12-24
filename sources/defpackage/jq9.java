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
public final class jq9 extends FrameLayout implements h0c, pyb {
    public final k0c a;
    public final g19 b;
    public final AnimatedArrowDrawable c;
    public final wq9 d;
    public final Paint e;
    public vl0 f;
    public qs9 h;
    public boolean n;

    public jq9(Context context, k0c k0cVar) {
        super(context);
        this.e = new Paint();
        this.a = k0cVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(p0c.u0(p0c.ml, k0cVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new ko(this, (byte) 9));
        g19 g19Var = new g19((byte) 2, context, this);
        this.b = g19Var;
        g19Var.setOnClickListener(new aw8(this, (byte) 13));
        addView(g19Var, n6f.e(53, -1, 51));
        wq9 wq9Var = new wq9(context, k0cVar);
        this.d = wq9Var;
        wq9Var.setAllowNewlines(false);
        wq9Var.setTextSize(1, hqa.T0);
        wq9Var.setHint(wi6.M0(2131754003, null));
        wq9Var.setPadding(0, bm.M(14.0f), 0, bm.M(12.66f));
        wq9Var.setListener(new gq9(this));
        wq9Var.setDelegate(new gh9(this, (byte) 4));
        addView(wq9Var, n6f.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.ml));
        hashSet.add(Integer.valueOf(p0c.ol));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qyb qybVar;
        qs9 qs9Var = this.h;
        if (qs9Var != null) {
            qybVar = qs9Var.a.getTextSelectionHelper();
        } else {
            qybVar = null;
        }
        if (qybVar != null) {
            wq9 wq9Var = this.d;
            if (wq9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(wq9Var.getPaddingLeft() + wq9Var.getLeft(), wq9Var.getPaddingTop() + wq9Var.getTop());
                qybVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public wq9 getEditText() {
        return this.d;
    }

    public vl0 getRow() {
        return this.f;
    }

    @Override
    public final void j(ArrayList arrayList) {
        wq9 wq9Var = this.d;
        Layout layout = wq9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new hq9(this, layout, wq9Var.getPaddingLeft() + wq9Var.getLeft(), wq9Var.getPaddingTop() + wq9Var.getTop()));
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
        int i = p0c.ml;
        k0c k0cVar = this.a;
        int u0 = p0c.u0(i, k0cVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(p0c.u0(p0c.ol, k0cVar));
    }
}
