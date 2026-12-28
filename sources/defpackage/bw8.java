package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class bw8 extends FrameLayout {
    public vf0 a;
    public final od2 b;
    public Drawable c;
    public final Drawable d;
    public final xa7 e;
    public final PrivacyControlActivity f;

    public bw8(PrivacyControlActivity privacyControlActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        this.f = privacyControlActivity;
        setWillNotDraw(false);
        setClipToPadding(false);
        this.d = aje.Y0(context, 2131231239, aje.V6);
        setPadding(0, nm.M(11.0f), 0, nm.M(11.0f));
        i = ((e) privacyControlActivity).currentAccount;
        gj7 w1 = gj7.w1(i);
        i2 = ((e) privacyControlActivity).currentAccount;
        qzc b2 = w1.b2(Long.valueOf(b6f.h(i2).e()));
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = ki6.M0(2131746398, null);
        tL_message.date = ((int) (System.currentTimeMillis() / 1000)) - 3540;
        tL_message.dialog_id = 1L;
        tL_message.flags = 261;
        tL_message.from_id = new TLObject();
        tL_message.id = 1;
        ?? tLObject = new TLObject();
        tL_message.fwd_from = tLObject;
        tLObject.from_name = hx2.m(0, b2.first_name, b2.last_name);
        tL_message.media = new TLRPC.TL_messageMediaEmpty();
        tL_message.out = false;
        ?? tLObject2 = new TLObject();
        tL_message.peer_id = tLObject2;
        i3 = ((e) privacyControlActivity).currentAccount;
        tLObject2.user_id = b6f.h(i3).e();
        i4 = ((e) privacyControlActivity).currentAccount;
        xa7 xa7Var = new xa7(i4, tL_message, true, false);
        this.e = xa7Var;
        xa7Var.T = 1L;
        xa7Var.S1 = false;
        i5 = ((e) privacyControlActivity).currentAccount;
        od2 od2Var = new od2(context, i5);
        this.b = od2Var;
        od2Var.setDelegate(new chi((byte) 24));
        od2Var.l6 = false;
        od2Var.setFullyDraw(true);
        od2Var.N3(xa7Var, null, false, false, false, false);
        addView(od2Var, nqh.o(-1, -2));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.f.X0();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.X0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.X0();
        vf0 vf0Var = this.a;
        if (vf0Var != null) {
            vf0Var.dispose();
            this.a = null;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Drawable r0 = aje.r0();
        if (r0 != null && this.c != r0) {
            vf0 vf0Var = this.a;
            if (vf0Var != null) {
                vf0Var.dispose();
                this.a = null;
            }
            this.c = r0;
        }
        Drawable drawable = this.c;
        if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof wn7)) {
            if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / nm.p;
                    canvas.scale(f, f);
                    this.c.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / this.c.getIntrinsicWidth(), measuredHeight / this.c.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(this.c.getIntrinsicWidth() * max);
                    int ceil2 = (int) Math.ceil(this.c.getIntrinsicHeight() * max);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    canvas.save();
                    canvas.clipRect(0, 0, ceil, getMeasuredHeight());
                    this.c.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                }
                this.c.draw(canvas);
                canvas.restore();
            } else {
                super.onDraw(canvas);
            }
        } else {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            Drawable drawable2 = this.c;
            if (drawable2 instanceof wf0) {
                this.a = ((wf0) drawable2).b(canvas, this);
            } else {
                drawable2.draw(canvas);
            }
        }
        if ((getParent() instanceof kf9) && ((kf9) getParent()).h1()) {
            return;
        }
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        Drawable drawable3 = this.d;
        drawable3.setBounds(0, 0, measuredWidth2, measuredHeight2);
        drawable3.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
