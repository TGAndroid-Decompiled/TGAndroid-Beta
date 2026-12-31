package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class vj9 extends FrameLayout implements tue, zse {
    public final wue a;
    public final ti8 b;
    public final AnimatedArrowDrawable c;
    public final gk9 d;
    public final Paint e;
    public hm0 f;
    public xl9 h;
    public boolean n;

    public vj9(Context context, wue wueVar) {
        super(context);
        this.e = new Paint();
        this.a = wueVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(ave.u0(ave.ml, wueVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new yo(this, (byte) 9));
        ti8 ti8Var = new ti8((byte) 5, context, this);
        this.b = ti8Var;
        ti8Var.setOnClickListener(new bo8(this, (byte) 15));
        addView(ti8Var, g2i.e(53, -1, 51));
        gk9 gk9Var = new gk9(context, wueVar);
        this.d = gk9Var;
        gk9Var.setAllowNewlines(false);
        gk9Var.setTextSize(1, oia.S0);
        gk9Var.setHint(rf6.M0(2131753971, null));
        gk9Var.setPadding(0, pm.M(14.0f), 0, pm.M(12.66f));
        gk9Var.setListener(new je8(this, (byte) 11));
        gk9Var.setDelegate(new s09(this, (byte) 11));
        addView(gk9Var, g2i.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.ml));
        hashSet.add(Integer.valueOf(ave.ol));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ate ateVar;
        xl9 xl9Var = this.h;
        if (xl9Var != null) {
            ateVar = xl9Var.a.getTextSelectionHelper();
        } else {
            ateVar = null;
        }
        if (ateVar != null) {
            gk9 gk9Var = this.d;
            if (gk9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(gk9Var.getPaddingLeft() + gk9Var.getLeft(), gk9Var.getPaddingTop() + gk9Var.getTop());
                ateVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f(ArrayList arrayList) {
        gk9 gk9Var = this.d;
        Layout layout = gk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new oj9(this, layout, gk9Var.getPaddingLeft() + gk9Var.getLeft(), gk9Var.getPaddingTop() + gk9Var.getTop(), (byte) 1));
    }

    public gk9 getEditText() {
        return this.d;
    }

    public hm0 getRow() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        hm0 hm0Var = this.f;
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if ((wjcVar instanceof mkc) && ((mkc) wjcVar).open) {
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
        int i = ave.ml;
        wue wueVar = this.a;
        int u0 = ave.u0(i, wueVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(ave.u0(ave.ol, wueVar));
    }
}
