package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class gj6 extends TextView implements evb {
    public final fg0 a;
    public final gf6 b;
    public int c;
    public final dm6 d;

    public gj6(dm6 dm6Var, Context context) {
        super(context);
        this.d = dm6Var;
        int i = lvb.I6;
        fg0 f0 = lvb.f0(lvb.p1(0.1f, lvb.w0(null, i, false)), 7, -1);
        this.a = f0;
        gf6 gf6Var = new gf6();
        this.b = gf6Var;
        iwb iwbVar = jwb.a;
        this.c = lvb.p1(0.1f, lvb.w0(null, i, false));
        f0.setCallback(this);
        gf6Var.D = true;
        gf6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.Ce));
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
        oa6 oa6Var = new oa6(true);
        oa6Var.q = pl.M(3.0f);
        oa6Var.r = pl.M(6.0f);
        int length = text.length();
        oa6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, oa6Var);
        RectF rectF = pl.P;
        rectF.set(oa6Var.s, oa6Var.u, oa6Var.t, oa6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        gf6 gf6Var = this.b;
        gf6Var.l(oa6Var);
        gf6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(lvb.Ce);
        gf6Var.g(lvb.p1(0.85f, themedColor), lvb.p1(2.0f, themedColor), lvb.p1(3.5f, themedColor), lvb.p1(6.0f, themedColor));
        gf6Var.k();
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
        gf6 gf6Var = this.b;
        if (!a && !gf6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        gf6Var.draw(canvas);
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
        fg0 fg0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            fg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            fg0Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            fg0Var.setState(new int[0]);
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
            int p1 = lvb.p1(0.1f, lvb.w0(null, lvb.I6, false));
            fg0 fg0Var = this.a;
            if (fg0Var != null && p1 != this.c) {
                lvb.F1(fg0Var, p1, true);
            }
            this.c = p1;
            gf6 gf6Var = this.b;
            if (gf6Var != null) {
                int themedColor = this.d.getThemedColor(lvb.Ce);
                gf6Var.g(lvb.p1(0.85f, themedColor), lvb.p1(2.0f, themedColor), lvb.p1(3.5f, themedColor), lvb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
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
