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
public final class foa extends FrameLayout {
    public final ne0 a;
    public final TextView b;
    public final jc8 c;
    public final View d;
    public final qh2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public a87 n;
    public final joa r;

    public foa(joa joaVar, Context context) {
        super(context);
        this.r = joaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, uxe.c(-1.0f, -1));
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.getImageReceiver().G0 = true;
        ne0Var.getImageReceiver().H0 = true;
        frameLayout.addView(ne0Var, uxe.c(-1.0f, -1));
        jc8 jc8Var = new jc8(context, (byte) 1);
        jc8Var.b = new RectF();
        this.c = jc8Var;
        jc8Var.setWillNotDraw(false);
        jc8Var.setPadding(gl.M(5.0f), 0, gl.M(5.0f), 0);
        frameLayout.addView(jc8Var, uxe.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232568);
        jc8Var.addView(imageView, uxe.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        jc8Var.addView(textView, uxe.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(ctb.L0(false));
        addView(view, uxe.c(-1.0f, -1));
        qh2 qh2Var = new qh2(21, null, context);
        this.e = qh2Var;
        qh2Var.setVisibility(4);
        qh2Var.b(-1, ctb.Ci, ctb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(1);
        addView(qh2Var, uxe.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            accessibilityNodeInfo.setText(ve6.M0(2131753947, null));
        } else if (a87.K4(this.n.k)) {
            accessibilityNodeInfo.setText(ve6.M0(2131753918, null) + ", " + ve6.z((int) this.n.L0()));
        } else {
            accessibilityNodeInfo.setText(ve6.M0(2131753933, null));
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

    public void setMessageObject(a87 a87Var) {
        int i;
        int i2;
        this.n = a87Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(a87Var), false);
        if (!TextUtils.isEmpty(fg7.s1(this.r.s).E1(a87Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232543);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (a87.K4(a87Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(gl.h0((int) a87Var.L0(), false, false));
            TLRPC.Document F0 = a87Var.F0();
            TLRPC.PhotoSize x = vd4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = vd4.x(F0.thumbs, 320, false, null, false);
            if (x != x2) {
                photoSize = x2;
            }
            if (x != null) {
                BitmapDrawable bitmapDrawable = a87Var.I1;
                ne0 ne0Var = this.a;
                if (bitmapDrawable != null) {
                    ne0Var.o(jq5.c(photoSize, F0), "100_100", null, a87Var.I1, a87Var);
                    return;
                } else {
                    ne0Var.m(jq5.c(photoSize, F0), "100_100", jq5.c(x, F0), "b", a.b.getResources().getDrawable(2131232543), null, 0, a87Var);
                    return;
                }
            }
            this.a.setImageResource(2131232543);
            return;
        }
        TLRPC.MessageMedia messageMedia = a87Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !a87Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize x3 = vd4.x(a87Var.p0, 50, false, null, false);
            TLRPC.PhotoSize x4 = vd4.x(a87Var.p0, 320, false, x3, false);
            if (!a87Var.z0 && !tr3.q(this.r.s).d(a87Var)) {
                BitmapDrawable bitmapDrawable2 = a87Var.I1;
                ne0 ne0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    ne0Var2.m(null, null, null, null, bitmapDrawable2, null, 0, a87Var);
                    return;
                } else {
                    ne0Var2.m(null, null, jq5.f(x3, a87Var.n0), "b", a.b.getResources().getDrawable(2131232543), null, 0, a87Var);
                    return;
                }
            }
            if (x4 != x3) {
                photoSize = x3;
            }
            BitmapDrawable bitmapDrawable3 = a87Var.I1;
            ne0 ne0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = ne0Var3.getImageReceiver();
                jq5 f = jq5.f(x4, a87Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = a87Var.I1;
                if (x4 != null) {
                    j = x4.size;
                }
                if (a87.Q5(a87Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, a87Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = ne0Var3.getImageReceiver();
            jq5 f2 = jq5.f(x4, a87Var.n0);
            jq5 f3 = jq5.f(photoSize, a87Var.n0);
            if (x4 != null) {
                j2 = x4.size;
            }
            if (a87.Q5(a87Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, a87Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232543);
    }
}
