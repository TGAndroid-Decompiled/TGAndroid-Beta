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
public final class lua extends FrameLayout {
    public final mf0 a;
    public final TextView b;
    public final ii8 c;
    public final View d;
    public final yi2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public fc7 n;
    public final oua r;

    public lua(oua ouaVar, Context context) {
        super(context);
        this.r = ouaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, o6f.c(-1.0f, -1));
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.getImageReceiver().G0 = true;
        mf0Var.getImageReceiver().H0 = true;
        frameLayout.addView(mf0Var, o6f.c(-1.0f, -1));
        ii8 ii8Var = new ii8(context, (byte) 1);
        ii8Var.b = new RectF();
        this.c = ii8Var;
        ii8Var.setWillNotDraw(false);
        ii8Var.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        frameLayout.addView(ii8Var, o6f.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232579);
        ii8Var.addView(imageView, o6f.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ii8Var.addView(textView, o6f.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(p0c.L0(false));
        addView(view, o6f.c(-1.0f, -1));
        yi2 yi2Var = new yi2(21, null, context);
        this.e = yi2Var;
        yi2Var.setVisibility(4);
        yi2Var.b(-1, p0c.ui, p0c.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(1);
        addView(yi2Var, o6f.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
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
            mf0 mf0Var = this.a;
            if (mf0Var.getImageReceiver().A() && mf0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.Q0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.N3()) {
            accessibilityNodeInfo.setText(wi6.M0(2131753947, null));
        } else if (fc7.V4(this.n.k)) {
            accessibilityNodeInfo.setText(wi6.M0(2131753918, null) + ", " + wi6.z((int) this.n.P0()));
        } else {
            accessibilityNodeInfo.setText(wi6.M0(2131753933, null));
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

    public void setMessageObject(fc7 fc7Var) {
        int i;
        int i2;
        this.n = fc7Var;
        this.a.getImageReceiver().t0(!PhotoViewer.Q0(fc7Var), false);
        if (!TextUtils.isEmpty(pk7.u1(this.r.s).G1(fc7Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232554);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (fc7.V4(fc7Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(bm.h0((int) fc7Var.P0(), false, false));
            TLRPC.Document I0 = fc7Var.I0();
            TLRPC.PhotoSize y = uf4.y(I0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize y2 = uf4.y(I0.thumbs, 320, false, null, false);
            if (y != y2) {
                photoSize = y2;
            }
            if (y != null) {
                BitmapDrawable bitmapDrawable = fc7Var.I1;
                mf0 mf0Var = this.a;
                if (bitmapDrawable != null) {
                    mf0Var.o(gu5.c(photoSize, I0), "100_100", null, fc7Var.I1, fc7Var);
                    return;
                } else {
                    mf0Var.l(gu5.c(photoSize, I0), "100_100", gu5.c(y, I0), "b", a.b.getResources().getDrawable(2131232554), null, 0, fc7Var);
                    return;
                }
            }
            this.a.setImageResource(2131232554);
            return;
        }
        TLRPC.MessageMedia messageMedia = fc7Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !fc7Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize y3 = uf4.y(fc7Var.p0, 50, false, null, false);
            TLRPC.PhotoSize y4 = uf4.y(fc7Var.p0, 320, false, y3, false);
            if (!fc7Var.z0 && !ot3.q(this.r.s).d(fc7Var)) {
                BitmapDrawable bitmapDrawable2 = fc7Var.I1;
                mf0 mf0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    mf0Var2.l(null, null, null, null, bitmapDrawable2, null, 0, fc7Var);
                    return;
                } else {
                    mf0Var2.l(null, null, gu5.f(y3, fc7Var.n0), "b", a.b.getResources().getDrawable(2131232554), null, 0, fc7Var);
                    return;
                }
            }
            if (y4 != y3) {
                photoSize = y3;
            }
            BitmapDrawable bitmapDrawable3 = fc7Var.I1;
            mf0 mf0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = mf0Var3.getImageReceiver();
                gu5 f = gu5.f(y4, fc7Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = fc7Var.I1;
                if (y4 != null) {
                    j = y4.size;
                }
                if (fc7.d6(fc7Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.X(f, "100_100", null, null, bitmapDrawable4, j, null, fc7Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = mf0Var3.getImageReceiver();
            gu5 f2 = gu5.f(y4, fc7Var.n0);
            gu5 f3 = gu5.f(photoSize, fc7Var.n0);
            if (y4 != null) {
                j2 = y4.size;
            }
            if (fc7.d6(fc7Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.X(f2, "100_100", f3, "b", null, j2, null, fc7Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232554);
    }
}
