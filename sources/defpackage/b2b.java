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
public final class b2b extends FrameLayout {
    public final yg0 a;
    public final TextView b;
    public final vo8 c;
    public final View d;
    public final fl2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public fi7 n;
    public final e2b r;

    public b2b(e2b e2bVar, Context context) {
        super(context);
        this.r = e2bVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, mgf.c(-1.0f, -1));
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.getImageReceiver().J0 = true;
        yg0Var.getImageReceiver().K0 = true;
        frameLayout.addView(yg0Var, mgf.c(-1.0f, -1));
        vo8 vo8Var = new vo8(context, (byte) 1);
        vo8Var.b = new RectF();
        this.c = vo8Var;
        vo8Var.setWillNotDraw(false);
        vo8Var.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        frameLayout.addView(vo8Var, mgf.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232580);
        vo8Var.addView(imageView, mgf.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        vo8Var.addView(textView, mgf.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(l8c.L0(false));
        addView(view, mgf.c(-1.0f, -1));
        fl2 fl2Var = new fl2(21, null, context);
        this.e = fl2Var;
        fl2Var.setVisibility(4);
        fl2Var.b(-1, l8c.ui, l8c.e7);
        fl2Var.setDrawUnchecked(false);
        fl2Var.setDrawBackgroundAsArc(1);
        addView(fl2Var, mgf.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            yg0 yg0Var = this.a;
            if (yg0Var.getImageReceiver().A() && yg0Var.getImageReceiver().l1 == 1.0f && !PhotoViewer.Q0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.P3()) {
            accessibilityNodeInfo.setText(xo6.M0(2131753915, null));
        } else if (fi7.X4(this.n.k)) {
            accessibilityNodeInfo.setText(xo6.M0(2131753886, null) + ", " + xo6.z((int) this.n.P0()));
        } else {
            accessibilityNodeInfo.setText(xo6.M0(2131753901, null));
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

    public void setMessageObject(fi7 fi7Var) {
        int i;
        int i2;
        this.n = fi7Var;
        this.a.getImageReceiver().u0(!PhotoViewer.Q0(fi7Var), false);
        if (!TextUtils.isEmpty(pq7.v1(this.r.s).H1(fi7Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232555);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (fi7.X4(fi7Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(cn.h0((int) fi7Var.P0(), false, false));
            TLRPC.Document I0 = fi7Var.I0();
            TLRPC.PhotoSize y = ok4.y(I0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize y2 = ok4.y(I0.thumbs, 320, false, null, false);
            if (y != y2) {
                photoSize = y2;
            }
            if (y != null) {
                BitmapDrawable bitmapDrawable = fi7Var.I1;
                yg0 yg0Var = this.a;
                if (bitmapDrawable != null) {
                    yg0Var.o(xz5.c(photoSize, I0), "100_100", null, fi7Var.I1, fi7Var);
                    return;
                } else {
                    yg0Var.l(xz5.c(photoSize, I0), "100_100", xz5.c(y, I0), "b", a.b.getResources().getDrawable(2131232555), null, 0, fi7Var);
                    return;
                }
            }
            this.a.setImageResource(2131232555);
            return;
        }
        TLRPC.MessageMedia messageMedia = fi7Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !fi7Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize y3 = ok4.y(fi7Var.p0, 50, false, null, false);
            TLRPC.PhotoSize y4 = ok4.y(fi7Var.p0, 320, false, y3, false);
            if (!fi7Var.z0 && !ix3.q(this.r.s).d(fi7Var)) {
                BitmapDrawable bitmapDrawable2 = fi7Var.I1;
                yg0 yg0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    yg0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, fi7Var);
                    return;
                } else {
                    yg0Var2.l(null, null, xz5.f(y3, fi7Var.n0), "b", a.b.getResources().getDrawable(2131232555), null, 0, fi7Var);
                    return;
                }
            }
            if (y4 != y3) {
                photoSize = y3;
            }
            BitmapDrawable bitmapDrawable3 = fi7Var.I1;
            yg0 yg0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = yg0Var3.getImageReceiver();
                xz5 f = xz5.f(y4, fi7Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = fi7Var.I1;
                if (y4 != null) {
                    j = y4.size;
                }
                if (fi7.f6(fi7Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Y(f, "100_100", null, null, bitmapDrawable4, j, null, fi7Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = yg0Var3.getImageReceiver();
            xz5 f2 = xz5.f(y4, fi7Var.n0);
            xz5 f3 = xz5.f(photoSize, fi7Var.n0);
            if (y4 != null) {
                j2 = y4.size;
            }
            if (fi7.f6(fi7Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Y(f2, "100_100", f3, "b", null, j2, null, fi7Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232555);
    }
}
