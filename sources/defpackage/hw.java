package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;
public final class hw extends FrameLayout implements bhe {
    public final kp5 a;
    public final my b;
    public Drawable c;
    public kx d;
    public kx e;
    public final ImageReceiver f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public TL_iv.pageBlockMap y;

    public hw(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.a = kp5Var;
        this.b = myVar;
        setWillNotDraw(false);
        this.f = new ImageReceiver(this);
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.d;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.e;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.d;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.e;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.d;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.e;
        if (kxVar2 != null) {
            kxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.y == null) {
            return;
        }
        Paint paint = aje.Q1;
        int i = aje.af;
        kp5 kp5Var = this.a;
        ((l) kp5Var).getClass();
        paint.setColor(aje.t0(i));
        ImageReceiver imageReceiver = this.f;
        canvas.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), aje.Q1);
        float q = imageReceiver.q();
        Drawable[] drawableArr = aje.M4;
        int i2 = 0;
        int intrinsicWidth = (int) (q - (drawableArr[0].getIntrinsicWidth() / 2));
        int r = (int) (imageReceiver.r() - (drawableArr[0].getIntrinsicHeight() / 2));
        Drawable drawable = drawableArr[0];
        drawable.setBounds(intrinsicWidth, r, drawable.getIntrinsicWidth() + intrinsicWidth, drawableArr[0].getIntrinsicHeight() + r);
        drawableArr[0].draw(canvas);
        imageReceiver.g(canvas);
        if (this.x == 2 && imageReceiver.D()) {
            Drawable drawable2 = this.c;
            if (drawable2 == null) {
                drawable2 = getContext().getDrawable(2131231656).mutate();
                this.c = drawable2;
            }
            int intrinsicWidth2 = (int) (drawable2.getIntrinsicWidth() * 0.8f);
            int intrinsicHeight = (int) (this.c.getIntrinsicHeight() * 0.8f);
            int x = (int) mq1.x(imageReceiver.Q0, intrinsicWidth2, 2.0f, imageReceiver.O0);
            int i3 = (int) (((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0);
            this.c.setAlpha((int) (imageReceiver.l1 * 255.0f));
            this.c.setBounds(x, i3, intrinsicWidth2 + x, intrinsicHeight + i3);
            this.c.draw(canvas);
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.n, this.r);
            l.s(kp5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
            i2 = 1;
        }
        if (this.e != null) {
            canvas.save();
            canvas.translate(this.n, this.r + this.s);
            l.s(kp5Var, canvas, this, i2);
            this.e.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, kp5Var, this.y, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ki6.M0(2131748329, null));
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int M;
        int i6;
        int i7;
        float f;
        Layout.Alignment alignment;
        j2d j2dVar;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockMap pageblockmap = this.y;
        if (pageblockmap != null) {
            if (pageblockmap.level > 0) {
                i5 = nm.M(18.0f) + nm.M(i4 * 14);
                this.n = i5;
                i6 = vs8.C(18.0f, i5, size);
                M = i6;
            } else {
                this.n = nm.M(18.0f);
                i5 = 0;
                M = size - nm.M(36.0f);
                i6 = size;
            }
            TL_iv.pageBlockMap pageblockmap2 = this.y;
            int i8 = (int) ((i6 / pageblockmap2.w) * pageblockmap2.h);
            Point point = nm.q;
            int max = (int) ((Math.max(point.x, point.y) - nm.M(56.0f)) * 0.9f);
            if (i8 > max) {
                TL_iv.pageBlockMap pageblockmap3 = this.y;
                i6 = (int) ((max / pageblockmap3.h) * pageblockmap3.w);
                i5 += ((size - i5) - i6) / 2;
                i7 = max;
            } else {
                i7 = i8;
            }
            float f2 = i5;
            if (!this.h && this.y.level <= 0) {
                f = nm.M(8.0f);
            } else {
                f = 0.0f;
            }
            float f3 = i6;
            float f4 = i7;
            ImageReceiver imageReceiver = this.f;
            imageReceiver.g0(f2, f, f3, f4);
            int i9 = ((l) this.a).b0;
            t0c t0cVar = this.y.geo;
            double d = t0cVar.lat;
            double d2 = t0cVar._long;
            float f5 = nm.p;
            String f0 = nm.f0(i9, d, d2, (int) (f3 / f5), (int) (f4 / f5), true, 15, -1);
            t0c t0cVar2 = this.y.geo;
            float f6 = nm.p;
            zuf b = zuf.b(t0cVar2, (int) (f3 / f6), (int) (f4 / f6), 15, Math.min(2, (int) Math.ceil(f6)));
            int i10 = gj7.w1(i9).k3;
            this.x = i10;
            my myVar = this.b;
            if (i10 == 2) {
                yt5 p = yt5.p(b);
                if (myVar != null) {
                    j2dVar = myVar.I;
                } else {
                    j2dVar = null;
                }
                imageReceiver.b0(p, null, null, null, j2dVar, 0);
            } else {
                imageReceiver.c0(f0, null, null, null, 0L);
            }
            int M2 = (int) (imageReceiver.P0 + imageReceiver.R0 + nm.M(8.0f));
            this.r = M2;
            TL_iv.pageBlockMap pageblockmap4 = this.y;
            kx m = l.m(this.a, this, null, pageblockmap4.caption.text, M, M2, pageblockmap4, this.b);
            this.d = m;
            if (m != null) {
                int height = this.d.d.getHeight() + nm.M(4.0f);
                this.s = height;
                i7 = g59.v(4.0f, height, i7);
                kx kxVar = this.d;
                kxVar.s = this.n;
                kxVar.w = this.r;
            }
            int i11 = i7;
            TL_iv.pageBlockMap pageblockmap5 = this.y;
            TL_iv.RichText richText = pageblockmap5.caption.credit;
            if (myVar != null && myVar.K) {
                alignment = t8b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            kx n = l.n(this.a, this, null, richText, M, 0, pageblockmap5, alignment, 0, this.b);
            this.e = n;
            if (n != null) {
                i11 += this.e.d.getHeight() + nm.M(4.0f);
                kx kxVar2 = this.e;
                kxVar2.s = this.n;
                kxVar2.w = this.r + this.s;
            }
            if (!this.h && this.y.level <= 0) {
                i11 += nm.M(8.0f);
            }
            i3 = nm.M(8.0f) + i11;
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0 && this.f.G(x, y)) {
            this.w = true;
        } else if (motionEvent.getAction() == 1 && this.w) {
            this.w = false;
            try {
                t0c t0cVar = this.y.geo;
                double d = t0cVar.lat;
                double d2 = t0cVar._long;
                Context context = getContext();
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } else if (motionEvent.getAction() == 3) {
            this.w = false;
        }
        if (!this.w) {
            if (!l.i(this.a, this.b, motionEvent, this, this.d, this.n, this.r)) {
                if (!l.i(this.a, this.b, motionEvent, this, this.e, this.n, this.r + this.s) && !super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        }
        return true;
    }
}
