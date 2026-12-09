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
public final class mra extends FrameLayout {
    public final lf0 a;
    public final TextView b;
    public final uf8 c;
    public final View d;
    public final mi2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public pa7 n;
    public final pra r;

    public mra(pra praVar, Context context) {
        super(context);
        this.r = praVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, k1f.c(-1.0f, -1));
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.getImageReceiver().G0 = true;
        lf0Var.getImageReceiver().H0 = true;
        frameLayout.addView(lf0Var, k1f.c(-1.0f, -1));
        uf8 uf8Var = new uf8(context, (byte) 1);
        uf8Var.b = new RectF();
        this.c = uf8Var;
        uf8Var.setWillNotDraw(false);
        uf8Var.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        frameLayout.addView(uf8Var, k1f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232575);
        uf8Var.addView(imageView, k1f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        uf8Var.addView(textView, k1f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(nwb.M0(false));
        addView(view, k1f.c(-1.0f, -1));
        mi2 mi2Var = new mi2(21, null, context);
        this.e = mi2Var;
        mi2Var.setVisibility(4);
        mi2Var.b(-1, nwb.Ai, nwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(1);
        addView(mi2Var, k1f.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            accessibilityNodeInfo.setText(kh6.M0(2131753947, null));
        } else if (pa7.L4(this.n.k)) {
            accessibilityNodeInfo.setText(kh6.M0(2131753918, null) + ", " + kh6.z((int) this.n.M0()));
        } else {
            accessibilityNodeInfo.setText(kh6.M0(2131753933, null));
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

    public void setMessageObject(pa7 pa7Var) {
        int i;
        int i2;
        this.n = pa7Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(pa7Var), false);
        if (!TextUtils.isEmpty(xi7.s1(this.r.s).E1(pa7Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232550);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (pa7.L4(pa7Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(bm.h0((int) pa7Var.M0(), false, false));
            TLRPC.Document F0 = pa7Var.F0();
            TLRPC.PhotoSize x = hf4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = hf4.x(F0.thumbs, 320, false, null, false);
            if (x != x2) {
                photoSize = x2;
            }
            if (x != null) {
                BitmapDrawable bitmapDrawable = pa7Var.I1;
                lf0 lf0Var = this.a;
                if (bitmapDrawable != null) {
                    lf0Var.o(ws5.c(photoSize, F0), "100_100", null, pa7Var.I1, pa7Var);
                    return;
                } else {
                    lf0Var.l(ws5.c(photoSize, F0), "100_100", ws5.c(x, F0), "b", a.b.getResources().getDrawable(2131232550), null, 0, pa7Var);
                    return;
                }
            }
            this.a.setImageResource(2131232550);
            return;
        }
        TLRPC.MessageMedia messageMedia = pa7Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !pa7Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize x3 = hf4.x(pa7Var.p0, 50, false, null, false);
            TLRPC.PhotoSize x4 = hf4.x(pa7Var.p0, 320, false, x3, false);
            if (!pa7Var.z0 && !ws3.q(this.r.s).d(pa7Var)) {
                BitmapDrawable bitmapDrawable2 = pa7Var.I1;
                lf0 lf0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    lf0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, pa7Var);
                    return;
                } else {
                    lf0Var2.l(null, null, ws5.f(x3, pa7Var.n0), "b", a.b.getResources().getDrawable(2131232550), null, 0, pa7Var);
                    return;
                }
            }
            if (x4 != x3) {
                photoSize = x3;
            }
            BitmapDrawable bitmapDrawable3 = pa7Var.I1;
            lf0 lf0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = lf0Var3.getImageReceiver();
                ws5 f = ws5.f(x4, pa7Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = pa7Var.I1;
                if (x4 != null) {
                    j = x4.size;
                }
                if (pa7.S5(pa7Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, pa7Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = lf0Var3.getImageReceiver();
            ws5 f2 = ws5.f(x4, pa7Var.n0);
            ws5 f3 = ws5.f(photoSize, pa7Var.n0);
            if (x4 != null) {
                j2 = x4.size;
            }
            if (pa7.S5(pa7Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, pa7Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232550);
    }
}
