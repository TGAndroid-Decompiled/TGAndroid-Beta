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
public final class tla extends FrameLayout {
    public final de0 a;
    public final TextView b;
    public final y98 c;
    public final View d;
    public final xg2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public y57 n;
    public final wla r;

    public tla(wla wlaVar, Context context) {
        super(context);
        this.r = wlaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, que.c(-1.0f, -1));
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.getImageReceiver().G0 = true;
        de0Var.getImageReceiver().H0 = true;
        frameLayout.addView(de0Var, que.c(-1.0f, -1));
        y98 y98Var = new y98(context, (byte) 1);
        y98Var.b = new RectF();
        this.c = y98Var;
        y98Var.setWillNotDraw(false);
        y98Var.setPadding(gl.M(5.0f), 0, gl.M(5.0f), 0);
        frameLayout.addView(y98Var, que.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232568);
        y98Var.addView(imageView, que.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        y98Var.addView(textView, que.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(pqb.L0(false));
        addView(view, que.c(-1.0f, -1));
        xg2 xg2Var = new xg2(21, null, context);
        this.e = xg2Var;
        xg2Var.setVisibility(4);
        xg2Var.b(-1, pqb.Ci, pqb.k7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(1);
        addView(xg2Var, que.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            de0 de0Var = this.a;
            if (de0Var.getImageReceiver().B() && de0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.D3()) {
            accessibilityNodeInfo.setText(sc6.M0(2131753947, null));
        } else if (y57.K4(this.n.k)) {
            accessibilityNodeInfo.setText(sc6.M0(2131753918, null) + ", " + sc6.z((int) this.n.L0()));
        } else {
            accessibilityNodeInfo.setText(sc6.M0(2131753933, null));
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

    public void setMessageObject(y57 y57Var) {
        int i;
        int i2;
        this.n = y57Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(y57Var), false);
        if (!TextUtils.isEmpty(ce7.s1(this.r.s).E1(y57Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232543);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (y57.K4(y57Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(gl.h0((int) y57Var.L0(), false, false));
            TLRPC.Document F0 = y57Var.F0();
            TLRPC.PhotoSize x = tc4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = tc4.x(F0.thumbs, 320, false, null, false);
            if (x != x2) {
                photoSize = x2;
            }
            if (x != null) {
                BitmapDrawable bitmapDrawable = y57Var.I1;
                de0 de0Var = this.a;
                if (bitmapDrawable != null) {
                    de0Var.o(io5.c(photoSize, F0), "100_100", null, y57Var.I1, y57Var);
                    return;
                } else {
                    de0Var.m(io5.c(photoSize, F0), "100_100", io5.c(x, F0), "b", a.b.getResources().getDrawable(2131232543), null, 0, y57Var);
                    return;
                }
            }
            this.a.setImageResource(2131232543);
            return;
        }
        TLRPC.MessageMedia messageMedia = y57Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !y57Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize x3 = tc4.x(y57Var.p0, 50, false, null, false);
            TLRPC.PhotoSize x4 = tc4.x(y57Var.p0, 320, false, x3, false);
            if (!y57Var.z0 && !vq3.q(this.r.s).d(y57Var)) {
                BitmapDrawable bitmapDrawable2 = y57Var.I1;
                de0 de0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    de0Var2.m(null, null, null, null, bitmapDrawable2, null, 0, y57Var);
                    return;
                } else {
                    de0Var2.m(null, null, io5.f(x3, y57Var.n0), "b", a.b.getResources().getDrawable(2131232543), null, 0, y57Var);
                    return;
                }
            }
            if (x4 != x3) {
                photoSize = x3;
            }
            BitmapDrawable bitmapDrawable3 = y57Var.I1;
            de0 de0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = de0Var3.getImageReceiver();
                io5 f = io5.f(x4, y57Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = y57Var.I1;
                if (x4 != null) {
                    j = x4.size;
                }
                if (y57.Q5(y57Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, y57Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = de0Var3.getImageReceiver();
            io5 f2 = io5.f(x4, y57Var.n0);
            io5 f3 = io5.f(photoSize, y57Var.n0);
            if (x4 != null) {
                j2 = x4.size;
            }
            if (y57.Q5(y57Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, y57Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232543);
    }
}
