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
public final class t1b extends FrameLayout {
    public final vg0 a;
    public final TextView b;
    public final ro8 c;
    public final View d;
    public final wk2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public vh7 n;
    public final w1b r;

    public t1b(w1b w1bVar, Context context) {
        super(context);
        this.r = w1bVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, tzg.c(-1.0f, -1));
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.getImageReceiver().J0 = true;
        vg0Var.getImageReceiver().K0 = true;
        frameLayout.addView(vg0Var, tzg.c(-1.0f, -1));
        ro8 ro8Var = new ro8(context, (byte) 1);
        ro8Var.b = new RectF();
        this.c = ro8Var;
        ro8Var.setWillNotDraw(false);
        ro8Var.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        frameLayout.addView(ro8Var, tzg.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232580);
        ro8Var.addView(imageView, tzg.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ro8Var.addView(textView, tzg.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(ord.L0(false));
        addView(view, tzg.c(-1.0f, -1));
        wk2 wk2Var = new wk2(21, null, context);
        this.e = wk2Var;
        wk2Var.setVisibility(4);
        wk2Var.b(-1, ord.ui, ord.e7);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(1);
        addView(wk2Var, tzg.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            vg0 vg0Var = this.a;
            if (vg0Var.getImageReceiver().A() && vg0Var.getImageReceiver().l1 == 1.0f && !PhotoViewer.Q0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.P3()) {
            accessibilityNodeInfo.setText(qo6.M0(2131753915, null));
        } else if (vh7.X4(this.n.k)) {
            accessibilityNodeInfo.setText(qo6.M0(2131753886, null) + ", " + qo6.z((int) this.n.P0()));
        } else {
            accessibilityNodeInfo.setText(qo6.M0(2131753901, null));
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

    public void setMessageObject(vh7 vh7Var) {
        int i;
        int i2;
        this.n = vh7Var;
        this.a.getImageReceiver().u0(!PhotoViewer.Q0(vh7Var), false);
        if (!TextUtils.isEmpty(kq7.w1(this.r.s).I1(vh7Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232555);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (vh7.X4(vh7Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(an.h0((int) vh7Var.P0(), false, false));
            TLRPC.Document I0 = vh7Var.I0();
            TLRPC.PhotoSize y = hk4.y(I0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize y2 = hk4.y(I0.thumbs, 320, false, null, false);
            if (y != y2) {
                photoSize = y2;
            }
            if (y != null) {
                BitmapDrawable bitmapDrawable = vh7Var.I1;
                vg0 vg0Var = this.a;
                if (bitmapDrawable != null) {
                    vg0Var.o(oz5.c(photoSize, I0), "100_100", null, vh7Var.I1, vh7Var);
                    return;
                } else {
                    vg0Var.l(oz5.c(photoSize, I0), "100_100", oz5.c(y, I0), "b", a.b.getResources().getDrawable(2131232555), null, 0, vh7Var);
                    return;
                }
            }
            this.a.setImageResource(2131232555);
            return;
        }
        TLRPC.MessageMedia messageMedia = vh7Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !vh7Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize y3 = hk4.y(vh7Var.p0, 50, false, null, false);
            TLRPC.PhotoSize y4 = hk4.y(vh7Var.p0, 320, false, y3, false);
            if (!vh7Var.z0 && !cx3.q(this.r.s).d(vh7Var)) {
                BitmapDrawable bitmapDrawable2 = vh7Var.I1;
                vg0 vg0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    vg0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, vh7Var);
                    return;
                } else {
                    vg0Var2.l(null, null, oz5.f(y3, vh7Var.n0), "b", a.b.getResources().getDrawable(2131232555), null, 0, vh7Var);
                    return;
                }
            }
            if (y4 != y3) {
                photoSize = y3;
            }
            BitmapDrawable bitmapDrawable3 = vh7Var.I1;
            vg0 vg0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = vg0Var3.getImageReceiver();
                oz5 f = oz5.f(y4, vh7Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = vh7Var.I1;
                if (y4 != null) {
                    j = y4.size;
                }
                if (vh7.f6(vh7Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Y(f, "100_100", null, null, bitmapDrawable4, j, null, vh7Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = vg0Var3.getImageReceiver();
            oz5 f2 = oz5.f(y4, vh7Var.n0);
            oz5 f3 = oz5.f(photoSize, vh7Var.n0);
            if (y4 != null) {
                j2 = y4.size;
            }
            if (vh7.f6(vh7Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Y(f2, "100_100", f3, "b", null, j2, null, vh7Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232555);
    }
}
