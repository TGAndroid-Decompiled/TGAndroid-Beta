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
public final class b1b extends FrameLayout {
    public final yg0 a;
    public final TextView b;
    public final vn8 c;
    public final View d;
    public final dl2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public qh7 n;
    public final e1b r;

    public b1b(e1b e1bVar, Context context) {
        super(context);
        this.r = e1bVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, eff.c(-1.0f, -1));
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.getImageReceiver().J0 = true;
        yg0Var.getImageReceiver().K0 = true;
        frameLayout.addView(yg0Var, eff.c(-1.0f, -1));
        vn8 vn8Var = new vn8(context, (byte) 1);
        vn8Var.b = new RectF();
        this.c = vn8Var;
        vn8Var.setWillNotDraw(false);
        vn8Var.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        frameLayout.addView(vn8Var, eff.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232580);
        vn8Var.addView(imageView, eff.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        vn8Var.addView(textView, eff.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(d7c.L0(false));
        addView(view, eff.c(-1.0f, -1));
        dl2 dl2Var = new dl2(21, null, context);
        this.e = dl2Var;
        dl2Var.setVisibility(4);
        dl2Var.b(-1, d7c.ui, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(1);
        addView(dl2Var, eff.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            accessibilityNodeInfo.setText(uo6.M0(2131753915, null));
        } else if (qh7.X4(this.n.k)) {
            accessibilityNodeInfo.setText(uo6.M0(2131753886, null) + ", " + uo6.z((int) this.n.P0()));
        } else {
            accessibilityNodeInfo.setText(uo6.M0(2131753901, null));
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

    public void setMessageObject(qh7 qh7Var) {
        int i;
        int i2;
        this.n = qh7Var;
        this.a.getImageReceiver().u0(!PhotoViewer.Q0(qh7Var), false);
        if (!TextUtils.isEmpty(cq7.w1(this.r.s).I1(qh7Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232555);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (qh7.X4(qh7Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(cn.h0((int) qh7Var.P0(), false, false));
            TLRPC.Document I0 = qh7Var.I0();
            TLRPC.PhotoSize y = mk4.y(I0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(I0.thumbs, 320, false, null, false);
            if (y != y2) {
                photoSize = y2;
            }
            if (y != null) {
                BitmapDrawable bitmapDrawable = qh7Var.I1;
                yg0 yg0Var = this.a;
                if (bitmapDrawable != null) {
                    yg0Var.o(tz5.c(photoSize, I0), "100_100", null, qh7Var.I1, qh7Var);
                    return;
                } else {
                    yg0Var.l(tz5.c(photoSize, I0), "100_100", tz5.c(y, I0), "b", a.b.getResources().getDrawable(2131232555), null, 0, qh7Var);
                    return;
                }
            }
            this.a.setImageResource(2131232555);
            return;
        }
        TLRPC.MessageMedia messageMedia = qh7Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !qh7Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize y3 = mk4.y(qh7Var.p0, 50, false, null, false);
            TLRPC.PhotoSize y4 = mk4.y(qh7Var.p0, 320, false, y3, false);
            if (!qh7Var.z0 && !gx3.q(this.r.s).d(qh7Var)) {
                BitmapDrawable bitmapDrawable2 = qh7Var.I1;
                yg0 yg0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    yg0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, qh7Var);
                    return;
                } else {
                    yg0Var2.l(null, null, tz5.f(y3, qh7Var.n0), "b", a.b.getResources().getDrawable(2131232555), null, 0, qh7Var);
                    return;
                }
            }
            if (y4 != y3) {
                photoSize = y3;
            }
            BitmapDrawable bitmapDrawable3 = qh7Var.I1;
            yg0 yg0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = yg0Var3.getImageReceiver();
                tz5 f = tz5.f(y4, qh7Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = qh7Var.I1;
                if (y4 != null) {
                    j = y4.size;
                }
                if (qh7.f6(qh7Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Y(f, "100_100", null, null, bitmapDrawable4, j, null, qh7Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = yg0Var3.getImageReceiver();
            tz5 f2 = tz5.f(y4, qh7Var.n0);
            tz5 f3 = tz5.f(photoSize, qh7Var.n0);
            if (y4 != null) {
                j2 = y4.size;
            }
            if (qh7.f6(qh7Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Y(f2, "100_100", f3, "b", null, j2, null, qh7Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232555);
    }
}
