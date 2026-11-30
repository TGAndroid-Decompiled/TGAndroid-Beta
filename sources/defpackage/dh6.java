package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class dh6 extends TextView implements qrb {
    public final hf0 a;
    public final dd6 b;
    public int c;
    public final ak6 d;

    public dh6(ak6 ak6Var, Context context) {
        super(context);
        this.d = ak6Var;
        int i = xrb.I6;
        hf0 f0 = xrb.f0(xrb.p1(0.1f, xrb.w0(null, i, false)), 7, -1);
        this.a = f0;
        dd6 dd6Var = new dd6();
        this.b = dd6Var;
        usb usbVar = vsb.a;
        this.c = xrb.p1(0.1f, xrb.w0(null, i, false));
        f0.setCallback(this);
        dd6Var.D = true;
        dd6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.Ce));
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
        l86 l86Var = new l86(true);
        l86Var.q = hl.M(3.0f);
        l86Var.r = hl.M(6.0f);
        int length = text.length();
        l86Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, l86Var);
        RectF rectF = hl.P;
        rectF.set(l86Var.s, l86Var.u, l86Var.t, l86Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        dd6 dd6Var = this.b;
        dd6Var.l(l86Var);
        dd6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(xrb.Ce);
        dd6Var.g(xrb.p1(0.85f, themedColor), xrb.p1(2.0f, themedColor), xrb.p1(3.5f, themedColor), xrb.p1(6.0f, themedColor));
        dd6Var.k();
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
        dd6 dd6Var = this.b;
        if (!a && !dd6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        dd6Var.draw(canvas);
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
        hf0 hf0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            hf0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            hf0Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            hf0Var.setState(new int[0]);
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
            int p1 = xrb.p1(0.1f, xrb.w0(null, xrb.I6, false));
            hf0 hf0Var = this.a;
            if (hf0Var != null && p1 != this.c) {
                xrb.F1(hf0Var, p1, true);
            }
            this.c = p1;
            dd6 dd6Var = this.b;
            if (dd6Var != null) {
                int themedColor = this.d.getThemedColor(xrb.Ce);
                dd6Var.g(xrb.p1(0.85f, themedColor), xrb.p1(2.0f, themedColor), xrb.p1(3.5f, themedColor), xrb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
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
