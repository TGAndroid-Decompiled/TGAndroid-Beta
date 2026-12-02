package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class vi6 extends TextView implements ptb {
    public final eg0 a;
    public final ve6 b;
    public int c;
    public final sl6 d;

    public vi6(sl6 sl6Var, Context context) {
        super(context);
        this.d = sl6Var;
        int i = xtb.I6;
        eg0 f0 = xtb.f0(xtb.p1(0.1f, xtb.w0(null, i, false)), 7, -1);
        this.a = f0;
        ve6 ve6Var = new ve6();
        this.b = ve6Var;
        uub uubVar = vub.a;
        this.c = xtb.p1(0.1f, xtb.w0(null, i, false));
        f0.setCallback(this);
        ve6Var.D = true;
        ve6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.I6));
        hashSet.add(Integer.valueOf(xtb.Ce));
    }

    public boolean b() {
        return true;
    }

    public final void c() {
        CharSequence text;
        Layout layout = getLayout();
        if (layout == null || (text = layout.getText()) == null) {
            return;
        }
        da6 da6Var = new da6(true);
        da6Var.q = ol.M(3.0f);
        da6Var.r = ol.M(6.0f);
        int length = text.length();
        da6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, da6Var);
        RectF rectF = ol.P;
        rectF.set(da6Var.s, da6Var.u, da6Var.t, da6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ve6 ve6Var = this.b;
        ve6Var.l(da6Var);
        ve6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(xtb.Ce);
        ve6Var.g(xtb.p1(0.85f, themedColor), xtb.p1(2.0f, themedColor), xtb.p1(3.5f, themedColor), xtb.p1(6.0f, themedColor));
        ve6Var.k();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float paddingTop;
        canvas.save();
        if ((getGravity() & 16) != 0 && getLayout() != null) {
            paddingTop = ((((getHeight() - getPaddingTop()) - getPaddingBottom()) - getLayout().getHeight()) / 2.0f) + getPaddingTop();
        } else {
            paddingTop = getPaddingTop();
        }
        canvas.translate(getPaddingLeft(), paddingTop);
        this.a.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        boolean a = a();
        ve6 ve6Var = this.b;
        if (!a && !ve6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        ve6Var.draw(canvas);
        canvas.restore();
        invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean b = b();
        eg0 eg0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            eg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            eg0Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            eg0Var.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override
    public final void updateColors() {
        try {
            int p1 = xtb.p1(0.1f, xtb.w0(null, xtb.I6, false));
            eg0 eg0Var = this.a;
            if (eg0Var != null && p1 != this.c) {
                xtb.F1(eg0Var, p1, true);
            }
            this.c = p1;
            ve6 ve6Var = this.b;
            if (ve6Var != null) {
                int themedColor = this.d.getThemedColor(xtb.Ce);
                ve6Var.g(xtb.p1(0.85f, themedColor), xtb.p1(2.0f, themedColor), xtb.p1(3.5f, themedColor), xtb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
