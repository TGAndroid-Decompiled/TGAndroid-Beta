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
import org.telegram.ui.l;
public final class gw extends FrameLayout implements zse {
    public final gm5 a;
    public final iy b;
    public Drawable c;
    public gx d;
    public gx e;
    public final ImageReceiver f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public elc y;

    public gw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.a = gm5Var;
        this.b = iyVar;
        setWillNotDraw(false);
        this.f = new ImageReceiver(this);
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.d;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.d;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.d;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.y == null) {
            return;
        }
        Paint paint = ave.Q1;
        int i = ave.af;
        gm5 gm5Var = this.a;
        ((l) gm5Var).getClass();
        paint.setColor(ave.t0(i));
        ImageReceiver imageReceiver = this.f;
        canvas.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), ave.Q1);
        float q = imageReceiver.q();
        Drawable[] drawableArr = ave.M4;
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
            int x = (int) vp1.x(imageReceiver.Q0, intrinsicWidth2, 2.0f, imageReceiver.O0);
            int i3 = (int) (((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0);
            this.c.setAlpha((int) (imageReceiver.l1 * 255.0f));
            this.c.setBounds(x, i3, intrinsicWidth2 + x, intrinsicHeight + i3);
            this.c.draw(canvas);
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.n, this.r);
            l.s(gm5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
            i2 = 1;
        }
        if (this.e != null) {
            canvas.save();
            canvas.translate(this.n, this.r + this.s);
            l.s(gm5Var, canvas, this, i2);
            this.e.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, gm5Var, this.y, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(rf6.M0(2131748296, null));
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
        tcd tcdVar;
        int size = View.MeasureSpec.getSize(i);
        elc elcVar = this.y;
        if (elcVar != null) {
            if (elcVar.level > 0) {
                i5 = pm.M(18.0f) + pm.M(i4 * 14);
                this.n = i5;
                i6 = qp8.C(18.0f, i5, size);
                M = i6;
            } else {
                this.n = pm.M(18.0f);
                i5 = 0;
                M = size - pm.M(36.0f);
                i6 = size;
            }
            elc elcVar2 = this.y;
            int i8 = (int) ((i6 / elcVar2.w) * elcVar2.h);
            Point point = pm.q;
            int max = (int) ((Math.max(point.x, point.y) - pm.M(56.0f)) * 0.9f);
            if (i8 > max) {
                elc elcVar3 = this.y;
                i6 = (int) ((max / elcVar3.h) * elcVar3.w);
                i5 += ((size - i5) - i6) / 2;
                i7 = max;
            } else {
                i7 = i8;
            }
            float f2 = i5;
            if (!this.h && this.y.level <= 0) {
                f = pm.M(8.0f);
            } else {
                f = 0.0f;
            }
            float f3 = i6;
            float f4 = i7;
            ImageReceiver imageReceiver = this.f;
            imageReceiver.g0(f2, f, f3, f4);
            int i9 = ((l) this.a).b0;
            lyb lybVar = this.y.geo;
            double d = lybVar.lat;
            double d2 = lybVar._long;
            float f5 = pm.p;
            String f0 = pm.f0(i9, d, d2, (int) (f3 / f5), (int) (f4 / f5), true, 15, -1);
            lyb lybVar2 = this.y.geo;
            float f6 = pm.p;
            o6g b = o6g.b(lybVar2, (int) (f3 / f6), (int) (f4 / f6), 15, Math.min(2, (int) Math.ceil(f6)));
            int i10 = gg7.w1(i9).k3;
            this.x = i10;
            iy iyVar = this.b;
            if (i10 == 2) {
                tq5 p = tq5.p(b);
                if (iyVar != null) {
                    tcdVar = iyVar.I;
                } else {
                    tcdVar = null;
                }
                imageReceiver.b0(p, null, null, null, tcdVar, 0);
            } else {
                imageReceiver.c0(f0, null, null, null, 0L);
            }
            int M2 = (int) (imageReceiver.P0 + imageReceiver.R0 + pm.M(8.0f));
            this.r = M2;
            elc elcVar4 = this.y;
            gx m = l.m(this.a, this, null, elcVar4.caption.text, M, M2, elcVar4, this.b);
            this.d = m;
            if (m != null) {
                int height = this.d.d.getHeight() + pm.M(4.0f);
                this.s = height;
                i7 = dd8.v(4.0f, height, i7);
                gx gxVar = this.d;
                gxVar.s = this.n;
                gxVar.w = this.r;
            }
            int i11 = i7;
            elc elcVar5 = this.y;
            urc urcVar = elcVar5.caption.credit;
            if (iyVar != null && iyVar.K) {
                alignment = o3b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            gx n = l.n(this.a, this, null, urcVar, M, 0, elcVar5, alignment, 0, this.b);
            this.e = n;
            if (n != null) {
                i11 += this.e.d.getHeight() + pm.M(4.0f);
                gx gxVar2 = this.e;
                gxVar2.s = this.n;
                gxVar2.w = this.r + this.s;
            }
            if (!this.h && this.y.level <= 0) {
                i11 += pm.M(8.0f);
            }
            i3 = pm.M(8.0f) + i11;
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
                lyb lybVar = this.y.geo;
                double d = lybVar.lat;
                double d2 = lybVar._long;
                Context context = getContext();
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                qe4.g(e, true);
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
