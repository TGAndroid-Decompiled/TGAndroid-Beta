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
public final class vqa extends FrameLayout {
    public final cg0 a;
    public final TextView b;
    public final ig8 c;
    public final View d;
    public final ji2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public xa7 n;
    public final yqa r;

    public vqa(yqa yqaVar, Context context) {
        super(context);
        this.r = yqaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, nqh.c(-1.0f, -1));
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.getImageReceiver().J0 = true;
        cg0Var.getImageReceiver().K0 = true;
        frameLayout.addView(cg0Var, nqh.c(-1.0f, -1));
        ig8 ig8Var = new ig8(context, (byte) 1);
        ig8Var.b = new RectF();
        this.c = ig8Var;
        ig8Var.setWillNotDraw(false);
        ig8Var.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        frameLayout.addView(ig8Var, nqh.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232580);
        ig8Var.addView(imageView, nqh.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ig8Var.addView(textView, nqh.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(aje.L0(false));
        addView(view, nqh.c(-1.0f, -1));
        ji2 ji2Var = new ji2(21, null, context);
        this.e = ji2Var;
        ji2Var.setVisibility(4);
        ji2Var.b(-1, aje.ui, aje.e7);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(1);
        addView(ji2Var, nqh.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            cg0 cg0Var = this.a;
            if (cg0Var.getImageReceiver().A() && cg0Var.getImageReceiver().l1 == 1.0f && !PhotoViewer.Q0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.Q3()) {
            accessibilityNodeInfo.setText(ki6.M0(2131753915, null));
        } else if (xa7.Y4(this.n.k)) {
            accessibilityNodeInfo.setText(ki6.M0(2131753886, null) + ", " + ki6.z((int) this.n.P0()));
        } else {
            accessibilityNodeInfo.setText(ki6.M0(2131753901, null));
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

    public void setMessageObject(xa7 xa7Var) {
        int i;
        int i2;
        this.n = xa7Var;
        this.a.getImageReceiver().t0(!PhotoViewer.Q0(xa7Var), false);
        if (!TextUtils.isEmpty(gj7.w1(this.r.s).I1(xa7Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232555);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (xa7.Y4(xa7Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(nm.h0((int) xa7Var.P0(), false, false));
            TLRPC.Document I0 = xa7Var.I0();
            TLRPC.PhotoSize y = og4.y(I0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize y2 = og4.y(I0.thumbs, 320, false, null, false);
            if (y != y2) {
                photoSize = y2;
            }
            if (y != null) {
                BitmapDrawable bitmapDrawable = xa7Var.I1;
                cg0 cg0Var = this.a;
                if (bitmapDrawable != null) {
                    cg0Var.o(yt5.c(photoSize, I0), "100_100", null, xa7Var.I1, xa7Var);
                    return;
                } else {
                    cg0Var.l(yt5.c(photoSize, I0), "100_100", yt5.c(y, I0), "b", a.b.getResources().getDrawable(2131232555), null, 0, xa7Var);
                    return;
                }
            }
            this.a.setImageResource(2131232555);
            return;
        }
        TLRPC.MessageMedia messageMedia = xa7Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !xa7Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize y3 = og4.y(xa7Var.p0, 50, false, null, false);
            TLRPC.PhotoSize y4 = og4.y(xa7Var.p0, 320, false, y3, false);
            if (!xa7Var.z0 && !au3.q(this.r.s).d(xa7Var)) {
                BitmapDrawable bitmapDrawable2 = xa7Var.I1;
                cg0 cg0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    cg0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, xa7Var);
                    return;
                } else {
                    cg0Var2.l(null, null, yt5.f(y3, xa7Var.n0), "b", a.b.getResources().getDrawable(2131232555), null, 0, xa7Var);
                    return;
                }
            }
            if (y4 != y3) {
                photoSize = y3;
            }
            BitmapDrawable bitmapDrawable3 = xa7Var.I1;
            cg0 cg0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = cg0Var3.getImageReceiver();
                yt5 f = yt5.f(y4, xa7Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = xa7Var.I1;
                if (y4 != null) {
                    j = y4.size;
                }
                if (xa7.g6(xa7Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.X(f, "100_100", null, null, bitmapDrawable4, j, null, xa7Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = cg0Var3.getImageReceiver();
            yt5 f2 = yt5.f(y4, xa7Var.n0);
            yt5 f3 = yt5.f(photoSize, xa7Var.n0);
            if (y4 != null) {
                j2 = y4.size;
            }
            if (xa7.g6(xa7Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.X(f2, "100_100", f3, "b", null, j2, null, xa7Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232555);
    }
}
