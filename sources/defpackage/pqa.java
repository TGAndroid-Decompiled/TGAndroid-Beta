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
public final class pqa extends FrameLayout {
    public final gf0 a;
    public final TextView b;
    public final pe8 c;
    public final View d;
    public final ii2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public k97 n;
    public final tqa r;

    public pqa(tqa tqaVar, Context context) {
        super(context);
        this.r = tqaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, n0f.c(-1.0f, -1));
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.getImageReceiver().G0 = true;
        gf0Var.getImageReceiver().H0 = true;
        frameLayout.addView(gf0Var, n0f.c(-1.0f, -1));
        pe8 pe8Var = new pe8(context, (byte) 1);
        pe8Var.b = new RectF();
        this.c = pe8Var;
        pe8Var.setWillNotDraw(false);
        pe8Var.setPadding(ul.M(5.0f), 0, ul.M(5.0f), 0);
        frameLayout.addView(pe8Var, n0f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232573);
        pe8Var.addView(imageView, n0f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        pe8Var.addView(textView, n0f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(svb.M0(false));
        addView(view, n0f.c(-1.0f, -1));
        ii2 ii2Var = new ii2(21, null, context);
        this.e = ii2Var;
        ii2Var.setVisibility(4);
        ii2Var.b(-1, svb.Ai, svb.k7);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(1);
        addView(ii2Var, n0f.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            gf0 gf0Var = this.a;
            if (gf0Var.getImageReceiver().B() && gf0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.E3()) {
            accessibilityNodeInfo.setText(fg6.M0(2131753947, null));
        } else if (k97.L4(this.n.k)) {
            accessibilityNodeInfo.setText(fg6.M0(2131753918, null) + ", " + fg6.z((int) this.n.M0()));
        } else {
            accessibilityNodeInfo.setText(fg6.M0(2131753933, null));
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

    public void setMessageObject(k97 k97Var) {
        int i;
        int i2;
        this.n = k97Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(k97Var), false);
        if (!TextUtils.isEmpty(qh7.s1(this.r.s).E1(k97Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232548);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (k97.L4(k97Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(ul.h0((int) k97Var.M0(), false, false));
            TLRPC.Document F0 = k97Var.F0();
            TLRPC.PhotoSize x = df4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = df4.x(F0.thumbs, 320, false, null, false);
            if (x != x2) {
                photoSize = x2;
            }
            if (x != null) {
                BitmapDrawable bitmapDrawable = k97Var.I1;
                gf0 gf0Var = this.a;
                if (bitmapDrawable != null) {
                    gf0Var.o(sr5.c(photoSize, F0), "100_100", null, k97Var.I1, k97Var);
                    return;
                } else {
                    gf0Var.l(sr5.c(photoSize, F0), "100_100", sr5.c(x, F0), "b", a.b.getResources().getDrawable(2131232548), null, 0, k97Var);
                    return;
                }
            }
            this.a.setImageResource(2131232548);
            return;
        }
        TLRPC.MessageMedia messageMedia = k97Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !k97Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize x3 = df4.x(k97Var.p0, 50, false, null, false);
            TLRPC.PhotoSize x4 = df4.x(k97Var.p0, 320, false, x3, false);
            if (!k97Var.z0 && !ss3.q(this.r.s).d(k97Var)) {
                BitmapDrawable bitmapDrawable2 = k97Var.I1;
                gf0 gf0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    gf0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, k97Var);
                    return;
                } else {
                    gf0Var2.l(null, null, sr5.f(x3, k97Var.n0), "b", a.b.getResources().getDrawable(2131232548), null, 0, k97Var);
                    return;
                }
            }
            if (x4 != x3) {
                photoSize = x3;
            }
            BitmapDrawable bitmapDrawable3 = k97Var.I1;
            gf0 gf0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = gf0Var3.getImageReceiver();
                sr5 f = sr5.f(x4, k97Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = k97Var.I1;
                if (x4 != null) {
                    j = x4.size;
                }
                if (k97.S5(k97Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, k97Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = gf0Var3.getImageReceiver();
            sr5 f2 = sr5.f(x4, k97Var.n0);
            sr5 f3 = sr5.f(photoSize, k97Var.n0);
            if (x4 != null) {
                j2 = x4.size;
            }
            if (k97.S5(k97Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, k97Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232548);
    }
}
