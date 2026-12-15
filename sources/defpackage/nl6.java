package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class nl6 extends TextView implements vxb {
    public final wv9 a;
    public final nh6 b;
    public int c;
    public final ko6 d;

    public nl6(ko6 ko6Var, Context context) {
        super(context);
        this.d = ko6Var;
        int i = cyb.C6;
        wv9 c0 = cyb.c0(cyb.p1(0.1f, cyb.v0(null, i, false)), 7, -1);
        this.a = c0;
        nh6 nh6Var = new nh6();
        this.b = nh6Var;
        dzb dzbVar = ezb.a;
        this.c = cyb.p1(0.1f, cyb.v0(null, i, false));
        c0.setCallback(this);
        nh6Var.D = true;
        nh6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.C6));
        hashSet.add(Integer.valueOf(cyb.we));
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
        vc6 vc6Var = new vc6(true);
        vc6Var.q = bm.M(3.0f);
        vc6Var.r = bm.M(6.0f);
        int length = text.length();
        vc6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, vc6Var);
        RectF rectF = bm.P;
        rectF.set(vc6Var.s, vc6Var.u, vc6Var.t, vc6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        nh6 nh6Var = this.b;
        nh6Var.m(vc6Var);
        nh6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(cyb.we);
        nh6Var.h(cyb.p1(0.85f, themedColor), cyb.p1(2.0f, themedColor), cyb.p1(3.5f, themedColor), cyb.p1(6.0f, themedColor));
        nh6Var.l();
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
        nh6 nh6Var = this.b;
        if (!a && !nh6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        nh6Var.draw(canvas);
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
        wv9 wv9Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            wv9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            wv9Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            wv9Var.setState(new int[0]);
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
            int p1 = cyb.p1(0.1f, cyb.v0(null, cyb.C6, false));
            wv9 wv9Var = this.a;
            if (wv9Var != null && p1 != this.c) {
                cyb.F1(wv9Var, p1, true);
            }
            this.c = p1;
            nh6 nh6Var = this.b;
            if (nh6Var != null) {
                int themedColor = this.d.getThemedColor(cyb.we);
                nh6Var.h(cyb.p1(0.85f, themedColor), cyb.p1(2.0f, themedColor), cyb.p1(3.5f, themedColor), cyb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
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
