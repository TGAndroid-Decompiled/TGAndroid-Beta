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
public final class n0b extends FrameLayout {
    public final xf0 a;
    public final TextView b;
    public final jn8 c;
    public final View d;
    public final ck2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public ug7 n;
    public final q0b r;

    public n0b(q0b q0bVar, Context context) {
        super(context);
        this.r = q0bVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, zdf.c(-1.0f, -1));
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.getImageReceiver().J0 = true;
        xf0Var.getImageReceiver().K0 = true;
        frameLayout.addView(xf0Var, zdf.c(-1.0f, -1));
        jn8 jn8Var = new jn8(context, (byte) 1);
        jn8Var.b = new RectF();
        this.c = jn8Var;
        jn8Var.setWillNotDraw(false);
        jn8Var.setPadding(cm.M(5.0f), 0, cm.M(5.0f), 0);
        frameLayout.addView(jn8Var, zdf.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232579);
        jn8Var.addView(imageView, zdf.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        jn8Var.addView(textView, zdf.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(j6c.K0(false));
        addView(view, zdf.c(-1.0f, -1));
        ck2 ck2Var = new ck2(21, null, context);
        this.e = ck2Var;
        ck2Var.setVisibility(4);
        ck2Var.b(-1, j6c.ui, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(1);
        addView(ck2Var, zdf.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            xf0 xf0Var = this.a;
            if (xf0Var.getImageReceiver().A() && xf0Var.getImageReceiver().l1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.I3()) {
            accessibilityNodeInfo.setText(on6.M0(2131753947, null));
        } else if (ug7.Q4(this.n.k)) {
            accessibilityNodeInfo.setText(on6.M0(2131753918, null) + ", " + on6.z((int) this.n.M0()));
        } else {
            accessibilityNodeInfo.setText(on6.M0(2131753933, null));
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

    public void setMessageObject(ug7 ug7Var) {
        int i;
        int i2;
        this.n = ug7Var;
        this.a.getImageReceiver().u0(!PhotoViewer.P0(ug7Var), false);
        if (!TextUtils.isEmpty(ep7.s1(this.r.s).E1(ug7Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232554);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (ug7.Q4(ug7Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(cm.h0((int) ug7Var.M0(), false, false));
            TLRPC.Document F0 = ug7Var.F0();
            TLRPC.PhotoSize x = kj4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(F0.thumbs, 320, false, null, false);
            if (x != x2) {
                photoSize = x2;
            }
            if (x != null) {
                BitmapDrawable bitmapDrawable = ug7Var.I1;
                xf0 xf0Var = this.a;
                if (bitmapDrawable != null) {
                    xf0Var.o(qy5.c(photoSize, F0), "100_100", null, ug7Var.I1, ug7Var);
                    return;
                } else {
                    xf0Var.l(qy5.c(photoSize, F0), "100_100", qy5.c(x, F0), "b", a.b.getResources().getDrawable(2131232554), null, 0, ug7Var);
                    return;
                }
            }
            this.a.setImageResource(2131232554);
            return;
        }
        TLRPC.MessageMedia messageMedia = ug7Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !ug7Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize x3 = kj4.x(ug7Var.p0, 50, false, null, false);
            TLRPC.PhotoSize x4 = kj4.x(ug7Var.p0, 320, false, x3, false);
            if (!ug7Var.z0 && !bw3.q(this.r.s).d(ug7Var)) {
                BitmapDrawable bitmapDrawable2 = ug7Var.I1;
                xf0 xf0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    xf0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, ug7Var);
                    return;
                } else {
                    xf0Var2.l(null, null, qy5.f(x3, ug7Var.n0), "b", a.b.getResources().getDrawable(2131232554), null, 0, ug7Var);
                    return;
                }
            }
            if (x4 != x3) {
                photoSize = x3;
            }
            BitmapDrawable bitmapDrawable3 = ug7Var.I1;
            xf0 xf0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = xf0Var3.getImageReceiver();
                qy5 f = qy5.f(x4, ug7Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = ug7Var.I1;
                if (x4 != null) {
                    j = x4.size;
                }
                if (ug7.Y5(ug7Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Y(f, "100_100", null, null, bitmapDrawable4, j, null, ug7Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = xf0Var3.getImageReceiver();
            qy5 f2 = qy5.f(x4, ug7Var.n0);
            qy5 f3 = qy5.f(photoSize, ug7Var.n0);
            if (x4 != null) {
                j2 = x4.size;
            }
            if (ug7.Y5(ug7Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Y(f2, "100_100", f3, "b", null, j2, null, ug7Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232554);
    }
}
