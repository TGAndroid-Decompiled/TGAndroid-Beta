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
public final class voa extends FrameLayout {
    public final bf0 a;
    public final TextView b;
    public final ad8 c;
    public final View d;
    public final ei2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public u87 n;
    public final zoa r;

    public voa(zoa zoaVar, Context context) {
        super(context);
        this.r = zoaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, sye.c(-1.0f, -1));
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.getImageReceiver().G0 = true;
        bf0Var.getImageReceiver().H0 = true;
        frameLayout.addView(bf0Var, sye.c(-1.0f, -1));
        ad8 ad8Var = new ad8(context, (byte) 1);
        ad8Var.b = new RectF();
        this.c = ad8Var;
        ad8Var.setWillNotDraw(false);
        ad8Var.setPadding(pl.M(5.0f), 0, pl.M(5.0f), 0);
        frameLayout.addView(ad8Var, sye.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232569);
        ad8Var.addView(imageView, sye.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ad8Var.addView(textView, sye.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(wtb.L0(false));
        addView(view, sye.c(-1.0f, -1));
        ei2 ei2Var = new ei2(21, null, context);
        this.e = ei2Var;
        ei2Var.setVisibility(4);
        ei2Var.b(-1, wtb.Ci, wtb.k7);
        ei2Var.setDrawUnchecked(false);
        ei2Var.setDrawBackgroundAsArc(1);
        addView(ei2Var, sye.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            bf0 bf0Var = this.a;
            if (bf0Var.getImageReceiver().B() && bf0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.E3()) {
            accessibilityNodeInfo.setText(qf6.M0(2131753947, null));
        } else if (u87.L4(this.n.k)) {
            accessibilityNodeInfo.setText(qf6.M0(2131753918, null) + ", " + qf6.z((int) this.n.M0()));
        } else {
            accessibilityNodeInfo.setText(qf6.M0(2131753933, null));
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

    public void setMessageObject(u87 u87Var) {
        int i;
        int i2;
        this.n = u87Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(u87Var), false);
        if (!TextUtils.isEmpty(ah7.s1(this.r.s).E1(u87Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232544);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (u87.L4(u87Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(pl.h0((int) u87Var.M0(), false, false));
            TLRPC.Document F0 = u87Var.F0();
            TLRPC.PhotoSize x = qe4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(F0.thumbs, 320, false, null, false);
            if (x != x2) {
                photoSize = x2;
            }
            if (x != null) {
                BitmapDrawable bitmapDrawable = u87Var.I1;
                bf0 bf0Var = this.a;
                if (bitmapDrawable != null) {
                    bf0Var.o(er5.c(photoSize, F0), "100_100", null, u87Var.I1, u87Var);
                    return;
                } else {
                    bf0Var.l(er5.c(photoSize, F0), "100_100", er5.c(x, F0), "b", a.b.getResources().getDrawable(2131232544), null, 0, u87Var);
                    return;
                }
            }
            this.a.setImageResource(2131232544);
            return;
        }
        TLRPC.MessageMedia messageMedia = u87Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !u87Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize x3 = qe4.x(u87Var.p0, 50, false, null, false);
            TLRPC.PhotoSize x4 = qe4.x(u87Var.p0, 320, false, x3, false);
            if (!u87Var.z0 && !ns3.q(this.r.s).d(u87Var)) {
                BitmapDrawable bitmapDrawable2 = u87Var.I1;
                bf0 bf0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    bf0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, u87Var);
                    return;
                } else {
                    bf0Var2.l(null, null, er5.f(x3, u87Var.n0), "b", a.b.getResources().getDrawable(2131232544), null, 0, u87Var);
                    return;
                }
            }
            if (x4 != x3) {
                photoSize = x3;
            }
            BitmapDrawable bitmapDrawable3 = u87Var.I1;
            bf0 bf0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = bf0Var3.getImageReceiver();
                er5 f = er5.f(x4, u87Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = u87Var.I1;
                if (x4 != null) {
                    j = x4.size;
                }
                if (u87.S5(u87Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, u87Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = bf0Var3.getImageReceiver();
            er5 f2 = er5.f(x4, u87Var.n0);
            er5 f3 = er5.f(photoSize, u87Var.n0);
            if (x4 != null) {
                j2 = x4.size;
            }
            if (u87.S5(u87Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, u87Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232544);
    }
}
