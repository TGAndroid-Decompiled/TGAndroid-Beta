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
public final class doa extends FrameLayout {
    public final ne0 a;
    public final TextView b;
    public final gc8 c;
    public final View d;
    public final qh2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public z77 n;
    public final goa r;

    public doa(goa goaVar, Context context) {
        super(context);
        this.r = goaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, rxe.c(-1.0f, -1));
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.getImageReceiver().G0 = true;
        ne0Var.getImageReceiver().H0 = true;
        frameLayout.addView(ne0Var, rxe.c(-1.0f, -1));
        gc8 gc8Var = new gc8(context, (byte) 1);
        gc8Var.b = new RectF();
        this.c = gc8Var;
        gc8Var.setWillNotDraw(false);
        gc8Var.setPadding(gl.M(5.0f), 0, gl.M(5.0f), 0);
        frameLayout.addView(gc8Var, rxe.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232568);
        gc8Var.addView(imageView, rxe.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        gc8Var.addView(textView, rxe.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(zsb.L0(false));
        addView(view, rxe.c(-1.0f, -1));
        qh2 qh2Var = new qh2(21, null, context);
        this.e = qh2Var;
        qh2Var.setVisibility(4);
        qh2Var.b(-1, zsb.Ci, zsb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(1);
        addView(qh2Var, rxe.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            ne0 ne0Var = this.a;
            if (ne0Var.getImageReceiver().B() && ne0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.D3()) {
            accessibilityNodeInfo.setText(ue6.M0(2131753947, null));
        } else if (z77.K4(this.n.k)) {
            accessibilityNodeInfo.setText(ue6.M0(2131753918, null) + ", " + ue6.z((int) this.n.L0()));
        } else {
            accessibilityNodeInfo.setText(ue6.M0(2131753933, null));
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

    public void setMessageObject(z77 z77Var) {
        int i;
        int i2;
        this.n = z77Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(z77Var), false);
        if (!TextUtils.isEmpty(fg7.s1(this.r.s).E1(z77Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232543);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (z77.K4(z77Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(gl.h0((int) z77Var.L0(), false, false));
            TLRPC.Document F0 = z77Var.F0();
            TLRPC.PhotoSize x = ud4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = ud4.x(F0.thumbs, 320, false, null, false);
            if (x != x2) {
                photoSize = x2;
            }
            if (x != null) {
                BitmapDrawable bitmapDrawable = z77Var.I1;
                ne0 ne0Var = this.a;
                if (bitmapDrawable != null) {
                    ne0Var.o(iq5.c(photoSize, F0), "100_100", null, z77Var.I1, z77Var);
                    return;
                } else {
                    ne0Var.m(iq5.c(photoSize, F0), "100_100", iq5.c(x, F0), "b", a.b.getResources().getDrawable(2131232543), null, 0, z77Var);
                    return;
                }
            }
            this.a.setImageResource(2131232543);
            return;
        }
        TLRPC.MessageMedia messageMedia = z77Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !z77Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize x3 = ud4.x(z77Var.p0, 50, false, null, false);
            TLRPC.PhotoSize x4 = ud4.x(z77Var.p0, 320, false, x3, false);
            if (!z77Var.z0 && !sr3.q(this.r.s).d(z77Var)) {
                BitmapDrawable bitmapDrawable2 = z77Var.I1;
                ne0 ne0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    ne0Var2.m(null, null, null, null, bitmapDrawable2, null, 0, z77Var);
                    return;
                } else {
                    ne0Var2.m(null, null, iq5.f(x3, z77Var.n0), "b", a.b.getResources().getDrawable(2131232543), null, 0, z77Var);
                    return;
                }
            }
            if (x4 != x3) {
                photoSize = x3;
            }
            BitmapDrawable bitmapDrawable3 = z77Var.I1;
            ne0 ne0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = ne0Var3.getImageReceiver();
                iq5 f = iq5.f(x4, z77Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = z77Var.I1;
                if (x4 != null) {
                    j = x4.size;
                }
                if (z77.Q5(z77Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, z77Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = ne0Var3.getImageReceiver();
            iq5 f2 = iq5.f(x4, z77Var.n0);
            iq5 f3 = iq5.f(photoSize, z77Var.n0);
            if (x4 != null) {
                j2 = x4.size;
            }
            if (z77.Q5(z77Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, z77Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232543);
    }
}
