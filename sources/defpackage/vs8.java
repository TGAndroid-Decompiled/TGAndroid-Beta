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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class vs8 extends FrameLayout {
    public ue0 a;
    public final ld2 b;
    public Drawable c;
    public final Drawable d;
    public final t87 e;
    public final PrivacyControlActivity f;

    public vs8(PrivacyControlActivity privacyControlActivity, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        this.f = privacyControlActivity;
        setWillNotDraw(false);
        setClipToPadding(false);
        this.d = xtb.W0(context, 2131231236, xtb.b7);
        setPadding(0, ol.M(11.0f), 0, ol.M(11.0f));
        i = ((e) privacyControlActivity).currentAccount;
        zg7 s1 = zg7.s1(i);
        i2 = ((e) privacyControlActivity).currentAccount;
        TLRPC.User X1 = s1.X1(Long.valueOf(ygc.h(i2).e()));
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = pf6.M0(2131746548, null);
        tL_message.date = ((int) (System.currentTimeMillis() / 1000)) - 3540;
        tL_message.dialog_id = 1L;
        tL_message.flags = 261;
        tL_message.from_id = new TLRPC.TL_peerUser();
        tL_message.id = 1;
        TLRPC.TL_messageFwdHeader tL_messageFwdHeader = new TLRPC.TL_messageFwdHeader();
        tL_message.fwd_from = tL_messageFwdHeader;
        tL_messageFwdHeader.from_name = ix2.m(0, X1.first_name, X1.last_name);
        tL_message.media = new TLRPC.TL_messageMediaEmpty();
        tL_message.out = false;
        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
        tL_message.peer_id = tL_peerUser;
        i3 = ((e) privacyControlActivity).currentAccount;
        tL_peerUser.user_id = ygc.h(i3).e();
        i4 = ((e) privacyControlActivity).currentAccount;
        t87 t87Var = new t87(i4, tL_message, true, false);
        this.e = t87Var;
        t87Var.T = 1L;
        t87Var.S1 = false;
        i5 = ((e) privacyControlActivity).currentAccount;
        ld2 ld2Var = new ld2(context, i5);
        this.b = ld2Var;
        ld2Var.setDelegate(new xgf((byte) 23));
        ld2Var.i6 = false;
        ld2Var.setFullyDraw(true);
        ld2Var.z3(t87Var, null, false, false, false, false);
        addView(ld2Var, tye.o(-1, -2));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.f.P0();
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
        this.f.P0();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.P0();
        ue0 ue0Var = this.a;
        if (ue0Var != null) {
            ue0Var.dispose();
            this.a = null;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Drawable s0 = xtb.s0();
        if (s0 != null && this.c != s0) {
            ue0 ue0Var = this.a;
            if (ue0Var != null) {
                ue0Var.dispose();
                this.a = null;
            }
            this.c = s0;
        }
        Drawable drawable = this.c;
        if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof nl7)) {
            if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / ol.p;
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
            if (drawable2 instanceof ve0) {
                this.a = ((ve0) drawable2).b(canvas, this);
            } else {
                drawable2.draw(canvas);
            }
        }
        if ((getParent() instanceof mc9) && ((mc9) getParent()).g1()) {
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
