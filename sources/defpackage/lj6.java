package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class lj6 extends TextView implements kvb {
    public final kg0 a;
    public final lf6 b;
    public int c;
    public final im6 d;

    public lj6(im6 im6Var, Context context) {
        super(context);
        this.d = im6Var;
        int i = svb.I6;
        kg0 f0 = svb.f0(svb.r1(0.1f, svb.x0(null, i, false)), 7, -1);
        this.a = f0;
        lf6 lf6Var = new lf6();
        this.b = lf6Var;
        pwb pwbVar = qwb.a;
        this.c = svb.r1(0.1f, svb.x0(null, i, false));
        f0.setCallback(this);
        lf6Var.D = true;
        lf6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.Ce));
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
        ta6 ta6Var = new ta6(true);
        ta6Var.q = ul.M(3.0f);
        ta6Var.r = ul.M(6.0f);
        int length = text.length();
        ta6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, ta6Var);
        RectF rectF = ul.P;
        rectF.set(ta6Var.s, ta6Var.u, ta6Var.t, ta6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        lf6 lf6Var = this.b;
        lf6Var.l(ta6Var);
        lf6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(svb.Ce);
        lf6Var.g(svb.r1(0.85f, themedColor), svb.r1(2.0f, themedColor), svb.r1(3.5f, themedColor), svb.r1(6.0f, themedColor));
        lf6Var.k();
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
        lf6 lf6Var = this.b;
        if (!a && !lf6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        lf6Var.draw(canvas);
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
        kg0 kg0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            kg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            kg0Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            kg0Var.setState(new int[0]);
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
            int r1 = svb.r1(0.1f, svb.x0(null, svb.I6, false));
            kg0 kg0Var = this.a;
            if (kg0Var != null && r1 != this.c) {
                svb.H1(kg0Var, r1, true);
            }
            this.c = r1;
            lf6 lf6Var = this.b;
            if (lf6Var != null) {
                int themedColor = this.d.getThemedColor(svb.Ce);
                lf6Var.g(svb.r1(0.85f, themedColor), svb.r1(2.0f, themedColor), svb.r1(3.5f, themedColor), svb.r1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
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
