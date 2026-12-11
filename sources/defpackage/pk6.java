package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class pk6 extends TextView implements bwb {
    public final pg0 a;
    public final pg6 b;
    public int c;
    public final nn6 d;

    public pk6(nn6 nn6Var, Context context) {
        super(context);
        this.d = nn6Var;
        int i = jwb.I6;
        pg0 f0 = jwb.f0(jwb.r1(0.1f, jwb.x0(null, i, false)), 7, -1);
        this.a = f0;
        pg6 pg6Var = new pg6();
        this.b = pg6Var;
        gxb gxbVar = hxb.a;
        this.c = jwb.r1(0.1f, jwb.x0(null, i, false));
        f0.setCallback(this);
        pg6Var.D = true;
        pg6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.Ce));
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
        xb6 xb6Var = new xb6(true);
        xb6Var.q = am.M(3.0f);
        xb6Var.r = am.M(6.0f);
        int length = text.length();
        xb6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, xb6Var);
        RectF rectF = am.P;
        rectF.set(xb6Var.s, xb6Var.u, xb6Var.t, xb6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        pg6 pg6Var = this.b;
        pg6Var.l(xb6Var);
        pg6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(jwb.Ce);
        pg6Var.g(jwb.r1(0.85f, themedColor), jwb.r1(2.0f, themedColor), jwb.r1(3.5f, themedColor), jwb.r1(6.0f, themedColor));
        pg6Var.k();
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
        pg6 pg6Var = this.b;
        if (!a && !pg6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        pg6Var.draw(canvas);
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
        pg0 pg0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            pg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            pg0Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            pg0Var.setState(new int[0]);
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
            int r1 = jwb.r1(0.1f, jwb.x0(null, jwb.I6, false));
            pg0 pg0Var = this.a;
            if (pg0Var != null && r1 != this.c) {
                jwb.H1(pg0Var, r1, true);
            }
            this.c = r1;
            pg6 pg6Var = this.b;
            if (pg6Var != null) {
                int themedColor = this.d.getThemedColor(jwb.Ce);
                pg6Var.g(jwb.r1(0.85f, themedColor), jwb.r1(2.0f, themedColor), jwb.r1(3.5f, themedColor), jwb.r1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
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
