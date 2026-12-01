package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class ai6 extends TextView implements xsb {
    public final rf0 a;
    public final ae6 b;
    public int c;
    public final xk6 d;

    public ai6(xk6 xk6Var, Context context) {
        super(context);
        this.d = xk6Var;
        int i = etb.I6;
        rf0 f0 = etb.f0(etb.p1(0.1f, etb.w0(null, i, false)), 7, -1);
        this.a = f0;
        ae6 ae6Var = new ae6();
        this.b = ae6Var;
        bub bubVar = cub.a;
        this.c = etb.p1(0.1f, etb.w0(null, i, false));
        f0.setCallback(this);
        ae6Var.D = true;
        ae6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.Ce));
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
        j96 j96Var = new j96(true);
        j96Var.q = gl.M(3.0f);
        j96Var.r = gl.M(6.0f);
        int length = text.length();
        j96Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, j96Var);
        RectF rectF = gl.P;
        rectF.set(j96Var.s, j96Var.u, j96Var.t, j96Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ae6 ae6Var = this.b;
        ae6Var.l(j96Var);
        ae6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(etb.Ce);
        ae6Var.g(etb.p1(0.85f, themedColor), etb.p1(2.0f, themedColor), etb.p1(3.5f, themedColor), etb.p1(6.0f, themedColor));
        ae6Var.k();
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
        ae6 ae6Var = this.b;
        if (!a && !ae6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        ae6Var.draw(canvas);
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
        rf0 rf0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            rf0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            rf0Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            rf0Var.setState(new int[0]);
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
            int p1 = etb.p1(0.1f, etb.w0(null, etb.I6, false));
            rf0 rf0Var = this.a;
            if (rf0Var != null && p1 != this.c) {
                etb.F1(rf0Var, p1, true);
            }
            this.c = p1;
            ae6 ae6Var = this.b;
            if (ae6Var != null) {
                int themedColor = this.d.getThemedColor(etb.Ce);
                ae6Var.g(etb.p1(0.85f, themedColor), etb.p1(2.0f, themedColor), etb.p1(3.5f, themedColor), etb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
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
