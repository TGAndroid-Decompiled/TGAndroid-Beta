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
public final class ula extends FrameLayout {
    public final wf0 a;
    public final TextView b;
    public final fd8 c;
    public final View d;
    public final xg2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public z77 n;
    public final xla r;

    public ula(xla xlaVar, Context context) {
        super(context);
        this.r = xlaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, g2i.c(-1.0f, -1));
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.getImageReceiver().J0 = true;
        wf0Var.getImageReceiver().K0 = true;
        frameLayout.addView(wf0Var, g2i.c(-1.0f, -1));
        fd8 fd8Var = new fd8(context, (byte) 1);
        fd8Var.b = new RectF();
        this.c = fd8Var;
        fd8Var.setWillNotDraw(false);
        fd8Var.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        frameLayout.addView(fd8Var, g2i.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232580);
        fd8Var.addView(imageView, g2i.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        fd8Var.addView(textView, g2i.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(ave.L0(false));
        addView(view, g2i.c(-1.0f, -1));
        xg2 xg2Var = new xg2(21, null, context);
        this.e = xg2Var;
        xg2Var.setVisibility(4);
        xg2Var.b(-1, ave.ui, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(1);
        addView(xg2Var, g2i.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            wf0 wf0Var = this.a;
            if (wf0Var.getImageReceiver().A() && wf0Var.getImageReceiver().l1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.R3()) {
            accessibilityNodeInfo.setText(rf6.M0(2131753915, null));
        } else if (z77.Z4(this.n.k)) {
            accessibilityNodeInfo.setText(rf6.M0(2131753886, null) + ", " + rf6.z((int) this.n.P0()));
        } else {
            accessibilityNodeInfo.setText(rf6.M0(2131753901, null));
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
        this.a.getImageReceiver().t0(!PhotoViewer.P0(z77Var), false);
        if (!TextUtils.isEmpty(gg7.w1(this.r.s).I1(z77Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232555);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (z77.Z4(z77Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(pm.h0((int) z77Var.P0(), false, false));
            TLRPC.Document I0 = z77Var.I0();
            TLRPC.PhotoSize y = le4.y(I0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(I0.thumbs, 320, false, null, false);
            if (y != y2) {
                photoSize = y2;
            }
            if (y != null) {
                BitmapDrawable bitmapDrawable = z77Var.I1;
                wf0 wf0Var = this.a;
                if (bitmapDrawable != null) {
                    wf0Var.o(tq5.d(photoSize, I0), "100_100", null, z77Var.I1, z77Var);
                    return;
                } else {
                    wf0Var.l(tq5.d(photoSize, I0), "100_100", tq5.d(y, I0), "b", a.b.getResources().getDrawable(2131232555), null, 0, z77Var);
                    return;
                }
            }
            this.a.setImageResource(2131232555);
            return;
        }
        mfc mfcVar = z77Var.k.media;
        if ((mfcVar instanceof fgc) && mfcVar.photo != null && !z77Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize y3 = le4.y(z77Var.p0, 50, false, null, false);
            TLRPC.PhotoSize y4 = le4.y(z77Var.p0, 320, false, y3, false);
            if (!z77Var.z0 && !ls3.q(this.r.s).d(z77Var)) {
                BitmapDrawable bitmapDrawable2 = z77Var.I1;
                wf0 wf0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    wf0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, z77Var);
                    return;
                } else {
                    wf0Var2.l(null, null, tq5.f(y3, z77Var.n0), "b", a.b.getResources().getDrawable(2131232555), null, 0, z77Var);
                    return;
                }
            }
            if (y4 != y3) {
                photoSize = y3;
            }
            BitmapDrawable bitmapDrawable3 = z77Var.I1;
            wf0 wf0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = wf0Var3.getImageReceiver();
                tq5 f = tq5.f(y4, z77Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = z77Var.I1;
                if (y4 != null) {
                    j = y4.size;
                }
                if (z77.h6(z77Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.X(f, "100_100", null, null, bitmapDrawable4, j, null, z77Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = wf0Var3.getImageReceiver();
            tq5 f2 = tq5.f(y4, z77Var.n0);
            tq5 f3 = tq5.f(photoSize, z77Var.n0);
            if (y4 != null) {
                j2 = y4.size;
            }
            if (z77.h6(z77Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.X(f2, "100_100", f3, "b", null, j2, null, z77Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232555);
    }
}
