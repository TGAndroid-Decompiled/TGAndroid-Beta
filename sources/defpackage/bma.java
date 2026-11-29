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
public final class bma extends FrameLayout {
    public final df0 a;
    public final TextView b;
    public final ja8 c;
    public final View d;
    public final vh2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public s67 n;
    public final ema r;

    public bma(ema emaVar, Context context) {
        super(context);
        this.r = emaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, dve.c(-1.0f, -1));
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.getImageReceiver().G0 = true;
        df0Var.getImageReceiver().H0 = true;
        frameLayout.addView(df0Var, dve.c(-1.0f, -1));
        ja8 ja8Var = new ja8(context, (byte) 1);
        ja8Var.b = new RectF();
        this.c = ja8Var;
        ja8Var.setWillNotDraw(false);
        ja8Var.setPadding(hm.L(5.0f), 0, hm.L(5.0f), 0);
        frameLayout.addView(ja8Var, dve.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232566);
        ja8Var.addView(imageView, dve.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ja8Var.addView(textView, dve.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(brb.L0(false));
        addView(view, dve.c(-1.0f, -1));
        vh2 vh2Var = new vh2(21, null, context);
        this.e = vh2Var;
        vh2Var.setVisibility(4);
        vh2Var.b(-1, brb.Ci, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(1);
        addView(vh2Var, dve.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            df0 df0Var = this.a;
            if (df0Var.getImageReceiver().B() && df0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.D3()) {
            accessibilityNodeInfo.setText(nd6.M0(2131753923, null));
        } else if (s67.K4(this.n.k)) {
            accessibilityNodeInfo.setText(nd6.M0(2131753894, null) + ", " + nd6.z((int) this.n.L0()));
        } else {
            accessibilityNodeInfo.setText(nd6.M0(2131753909, null));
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

    public void setMessageObject(s67 s67Var) {
        int i;
        int i2;
        this.n = s67Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(s67Var), false);
        if (!TextUtils.isEmpty(ye7.t1(this.r.s).F1(s67Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232541);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (s67.K4(s67Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(hm.g0((int) s67Var.L0(), false, false));
            TLRPC.Document F0 = s67Var.F0();
            TLRPC.PhotoSize w = ad4.w(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize w2 = ad4.w(F0.thumbs, 320, false, null, false);
            if (w != w2) {
                photoSize = w2;
            }
            if (w != null) {
                BitmapDrawable bitmapDrawable = s67Var.I1;
                df0 df0Var = this.a;
                if (bitmapDrawable != null) {
                    df0Var.o(ep5.c(photoSize, F0), "100_100", null, s67Var.I1, s67Var);
                    return;
                } else {
                    df0Var.m(ep5.c(photoSize, F0), "100_100", ep5.c(w, F0), "b", a.b.getResources().getDrawable(2131232541), null, 0, s67Var);
                    return;
                }
            }
            this.a.setImageResource(2131232541);
            return;
        }
        TLRPC.MessageMedia messageMedia = s67Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !s67Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize w3 = ad4.w(s67Var.p0, 50, false, null, false);
            TLRPC.PhotoSize w4 = ad4.w(s67Var.p0, 320, false, w3, false);
            if (!s67Var.z0 && !sr3.q(this.r.s).d(s67Var)) {
                BitmapDrawable bitmapDrawable2 = s67Var.I1;
                df0 df0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    df0Var2.m(null, null, null, null, bitmapDrawable2, null, 0, s67Var);
                    return;
                } else {
                    df0Var2.m(null, null, ep5.f(w3, s67Var.n0), "b", a.b.getResources().getDrawable(2131232541), null, 0, s67Var);
                    return;
                }
            }
            if (w4 != w3) {
                photoSize = w3;
            }
            BitmapDrawable bitmapDrawable3 = s67Var.I1;
            df0 df0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = df0Var3.getImageReceiver();
                ep5 f = ep5.f(w4, s67Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = s67Var.I1;
                if (w4 != null) {
                    j = w4.size;
                }
                if (s67.Q5(s67Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, s67Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = df0Var3.getImageReceiver();
            ep5 f2 = ep5.f(w4, s67Var.n0);
            ep5 f3 = ep5.f(photoSize, s67Var.n0);
            if (w4 != null) {
                j2 = w4.size;
            }
            if (s67.Q5(s67Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, s67Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232541);
    }
}
