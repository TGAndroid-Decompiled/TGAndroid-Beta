package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class fra extends FrameLayout {
    public final lf0 a;
    public final TextView b;
    public final lf8 c;
    public final View d;
    public final mi2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public ca7 n;
    public final ira r;

    public fra(ira iraVar, Context context) {
        super(context);
        this.r = iraVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, b1f.c(-1.0f, -1));
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.getImageReceiver().G0 = true;
        lf0Var.getImageReceiver().H0 = true;
        frameLayout.addView(lf0Var, b1f.c(-1.0f, -1));
        lf8 lf8Var = new lf8(context, (byte) 1);
        lf8Var.b = new RectF();
        this.c = lf8Var;
        lf8Var.setWillNotDraw(false);
        lf8Var.setPadding(am.M(5.0f), 0, am.M(5.0f), 0);
        frameLayout.addView(lf8Var, b1f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232575);
        lf8Var.addView(imageView, b1f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        lf8Var.addView(textView, b1f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(jwb.M0(false));
        addView(view, b1f.c(-1.0f, -1));
        mi2 mi2Var = new mi2(21, null, context);
        this.e = mi2Var;
        mi2Var.setVisibility(4);
        mi2Var.b(-1, jwb.Ai, jwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(1);
        addView(mi2Var, b1f.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
    }

    @Override
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (!this.e.a.q) {
            lf0 lf0Var = this.a;
            if (lf0Var.getImageReceiver().B() && lf0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.E3()) {
            accessibilityNodeInfo.setText(jh6.M0(2131753947, null));
        } else if (ca7.L4(this.n.k)) {
            accessibilityNodeInfo.setText(jh6.M0(2131753918, null) + ", " + jh6.z((int) this.n.M0()));
        } else {
            accessibilityNodeInfo.setText(jh6.M0(2131753933, null));
        }
        if (this.e.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    public void setMessageObject(ca7 ca7Var) {
        int i;
        int i2;
        this.n = ca7Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(ca7Var), false);
        if (!TextUtils.isEmpty(li7.s1(this.r.s).E1(ca7Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232550);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (ca7.L4(ca7Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(am.h0((int) ca7Var.M0(), false, false));
            TLRPC.Document F0 = ca7Var.F0();
            TLRPC.PhotoSize x = gf4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = gf4.x(F0.thumbs, 320, false, null, false);
            if (x != x2) {
                photoSize = x2;
            }
            if (x != null) {
                BitmapDrawable bitmapDrawable = ca7Var.I1;
                lf0 lf0Var = this.a;
                if (bitmapDrawable != null) {
                    lf0Var.o(vs5.c(photoSize, F0), "100_100", null, ca7Var.I1, ca7Var);
                    return;
                } else {
                    lf0Var.l(vs5.c(photoSize, F0), "100_100", vs5.c(x, F0), "b", a.b.getResources().getDrawable(2131232550), null, 0, ca7Var);
                    return;
                }
            }
            this.a.setImageResource(2131232550);
            return;
        }
        TLRPC.MessageMedia messageMedia = ca7Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !ca7Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize x3 = gf4.x(ca7Var.p0, 50, false, null, false);
            TLRPC.PhotoSize x4 = gf4.x(ca7Var.p0, 320, false, x3, false);
            if (!ca7Var.z0 && !us3.q(this.r.s).d(ca7Var)) {
                BitmapDrawable bitmapDrawable2 = ca7Var.I1;
                lf0 lf0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    lf0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, ca7Var);
                    return;
                } else {
                    lf0Var2.l(null, null, vs5.f(x3, ca7Var.n0), "b", a.b.getResources().getDrawable(2131232550), null, 0, ca7Var);
                    return;
                }
            }
            if (x4 != x3) {
                photoSize = x3;
            }
            BitmapDrawable bitmapDrawable3 = ca7Var.I1;
            lf0 lf0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = lf0Var3.getImageReceiver();
                vs5 f = vs5.f(x4, ca7Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = ca7Var.I1;
                if (x4 != null) {
                    j = x4.size;
                }
                if (ca7.T5(ca7Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, ca7Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = lf0Var3.getImageReceiver();
            vs5 f2 = vs5.f(x4, ca7Var.n0);
            vs5 f3 = vs5.f(photoSize, ca7Var.n0);
            if (x4 != null) {
                j2 = x4.size;
            }
            if (ca7.T5(ca7Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, ca7Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232550);
    }
}
