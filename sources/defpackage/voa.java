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
    public final af0 a;
    public final TextView b;
    public final ad8 c;
    public final View d;
    public final di2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public t87 n;
    public final zoa r;

    public voa(zoa zoaVar, Context context) {
        super(context);
        this.r = zoaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, tye.c(-1.0f, -1));
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.getImageReceiver().G0 = true;
        af0Var.getImageReceiver().H0 = true;
        frameLayout.addView(af0Var, tye.c(-1.0f, -1));
        ad8 ad8Var = new ad8(context, (byte) 1);
        ad8Var.b = new RectF();
        this.c = ad8Var;
        ad8Var.setWillNotDraw(false);
        ad8Var.setPadding(ol.M(5.0f), 0, ol.M(5.0f), 0);
        frameLayout.addView(ad8Var, tye.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232569);
        ad8Var.addView(imageView, tye.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ad8Var.addView(textView, tye.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(xtb.L0(false));
        addView(view, tye.c(-1.0f, -1));
        di2 di2Var = new di2(21, null, context);
        this.e = di2Var;
        di2Var.setVisibility(4);
        di2Var.b(-1, xtb.Ci, xtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(1);
        addView(di2Var, tye.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            af0 af0Var = this.a;
            if (af0Var.getImageReceiver().B() && af0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.D3()) {
            accessibilityNodeInfo.setText(pf6.M0(2131753947, null));
        } else if (t87.K4(this.n.k)) {
            accessibilityNodeInfo.setText(pf6.M0(2131753918, null) + ", " + pf6.z((int) this.n.L0()));
        } else {
            accessibilityNodeInfo.setText(pf6.M0(2131753933, null));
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

    public void setMessageObject(t87 t87Var) {
        int i;
        int i2;
        this.n = t87Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(t87Var), false);
        if (!TextUtils.isEmpty(zg7.s1(this.r.s).E1(t87Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232544);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (t87.K4(t87Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(ol.h0((int) t87Var.L0(), false, false));
            TLRPC.Document F0 = t87Var.F0();
            TLRPC.PhotoSize x = qe4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(F0.thumbs, 320, false, null, false);
            if (x != x2) {
                photoSize = x2;
            }
            if (x != null) {
                BitmapDrawable bitmapDrawable = t87Var.I1;
                af0 af0Var = this.a;
                if (bitmapDrawable != null) {
                    af0Var.o(dr5.c(photoSize, F0), "100_100", null, t87Var.I1, t87Var);
                    return;
                } else {
                    af0Var.l(dr5.c(photoSize, F0), "100_100", dr5.c(x, F0), "b", a.b.getResources().getDrawable(2131232544), null, 0, t87Var);
                    return;
                }
            }
            this.a.setImageResource(2131232544);
            return;
        }
        TLRPC.MessageMedia messageMedia = t87Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !t87Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize x3 = qe4.x(t87Var.p0, 50, false, null, false);
            TLRPC.PhotoSize x4 = qe4.x(t87Var.p0, 320, false, x3, false);
            if (!t87Var.z0 && !ms3.q(this.r.s).d(t87Var)) {
                BitmapDrawable bitmapDrawable2 = t87Var.I1;
                af0 af0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    af0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, t87Var);
                    return;
                } else {
                    af0Var2.l(null, null, dr5.f(x3, t87Var.n0), "b", a.b.getResources().getDrawable(2131232544), null, 0, t87Var);
                    return;
                }
            }
            if (x4 != x3) {
                photoSize = x3;
            }
            BitmapDrawable bitmapDrawable3 = t87Var.I1;
            af0 af0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = af0Var3.getImageReceiver();
                dr5 f = dr5.f(x4, t87Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = t87Var.I1;
                if (x4 != null) {
                    j = x4.size;
                }
                if (t87.R5(t87Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, t87Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = af0Var3.getImageReceiver();
            dr5 f2 = dr5.f(x4, t87Var.n0);
            dr5 f3 = dr5.f(photoSize, t87Var.n0);
            if (x4 != null) {
                j2 = x4.size;
            }
            if (t87.R5(t87Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, t87Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232544);
    }
}
