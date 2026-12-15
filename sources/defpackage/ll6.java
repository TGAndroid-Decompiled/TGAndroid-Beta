package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class ll6 extends TextView implements oxb {
    public final tv9 a;
    public final lh6 b;
    public int c;
    public final io6 d;

    public ll6(io6 io6Var, Context context) {
        super(context);
        this.d = io6Var;
        int i = vxb.C6;
        tv9 c0 = vxb.c0(vxb.p1(0.1f, vxb.v0(null, i, false)), 7, -1);
        this.a = c0;
        lh6 lh6Var = new lh6();
        this.b = lh6Var;
        wyb wybVar = xyb.a;
        this.c = vxb.p1(0.1f, vxb.v0(null, i, false));
        c0.setCallback(this);
        lh6Var.D = true;
        lh6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.we));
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
        tc6 tc6Var = new tc6(true);
        tc6Var.q = bm.M(3.0f);
        tc6Var.r = bm.M(6.0f);
        int length = text.length();
        tc6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, tc6Var);
        RectF rectF = bm.P;
        rectF.set(tc6Var.s, tc6Var.u, tc6Var.t, tc6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        lh6 lh6Var = this.b;
        lh6Var.m(tc6Var);
        lh6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(vxb.we);
        lh6Var.h(vxb.p1(0.85f, themedColor), vxb.p1(2.0f, themedColor), vxb.p1(3.5f, themedColor), vxb.p1(6.0f, themedColor));
        lh6Var.l();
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
        lh6 lh6Var = this.b;
        if (!a && !lh6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        lh6Var.draw(canvas);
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
        tv9 tv9Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            tv9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            tv9Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            tv9Var.setState(new int[0]);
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
            int p1 = vxb.p1(0.1f, vxb.v0(null, vxb.C6, false));
            tv9 tv9Var = this.a;
            if (tv9Var != null && p1 != this.c) {
                vxb.F1(tv9Var, p1, true);
            }
            this.c = p1;
            lh6 lh6Var = this.b;
            if (lh6Var != null) {
                int themedColor = this.d.getThemedColor(vxb.we);
                lh6Var.h(vxb.p1(0.85f, themedColor), vxb.p1(2.0f, themedColor), vxb.p1(3.5f, themedColor), vxb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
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
