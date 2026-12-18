package defpackage;

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class i0a extends yz9 {
    public static Paint j0;
    public final TL_iv.pageBlockMap c0;
    public final ImageReceiver d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public boolean h0;
    public Drawable i0;

    public i0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockMap pageblockmap) {
        super(d1aVar, rect, i);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.d0 = imageReceiver;
        this.c0 = pageblockmap;
        imageReceiver.C1 = true;
        int i2 = pageblockmap.w;
        i2 = i2 <= 0 ? 100 : i2;
        int i3 = pageblockmap.h;
        int i4 = i3 > 0 ? i3 : 100;
        int i5 = this.c;
        int max = (int) ((i5 / Math.max(1, i2)) * i4);
        Point point = cm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i5 = (int) ((max2 / Math.max(1, i4)) * i2);
            max = max2;
        }
        this.e0 = i5;
        this.f0 = max;
        float f = i5;
        float f2 = max;
        imageReceiver.h0(0.0f, 0.0f, f, f2);
        d1a d1aVar2 = this.a;
        if (pageblockmap.geo == null) {
            return;
        }
        int i6 = d1aVar2.a;
        int i7 = ep7.s1(i6).k3;
        this.g0 = i7;
        float f3 = cm.p;
        int i8 = (int) (f / f3);
        int i9 = (int) (f2 / f3);
        int i10 = pageblockmap.zoom;
        int i11 = i10 <= 0 ? 15 : i10;
        TLRPC.GeoPoint geoPoint = pageblockmap.geo;
        if (i7 == 2) {
            imageReceiver.c0(qy5.p(vid.b(geoPoint, i8, i9, i11, Math.min(2, (int) Math.ceil(f3)))), null, null, null, d1aVar2.b, 0);
        } else {
            imageReceiver.d0(cm.f0(i6, geoPoint.lat, geoPoint._long, i8, i9, true, i11, -1), null, null, null, 0L);
        }
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.f0 + rect.bottom;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.e0 + rect.right;
    }

    @Override
    public final void U() {
        View view = this.b0;
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.o0(view);
        imageReceiver.H();
    }

    @Override
    public final void W() {
        this.d0.J();
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        Canvas canvas2;
        View view;
        Paint paint = j0;
        if (paint == null) {
            paint = new Paint(1);
            j0 = paint;
        }
        int i2 = j6c.af;
        d1a d1aVar = this.a;
        paint.setColor(j6c.u0(i2, d1aVar.D));
        boolean R = R();
        boolean C = d1aVar.C();
        int i3 = 0;
        if (!R && !C) {
            i = d1aVar.S;
        } else {
            i = 0;
        }
        if (!R && !C) {
            i3 = d1aVar.T;
        }
        ImageReceiver imageReceiver = this.d0;
        int i4 = this.f0;
        int i5 = this.e0;
        if (C) {
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, i5, i4);
            canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), j0);
            imageReceiver.p0(cm.M(12.0f));
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(-i, 0.0f, i5 + i3, i4, j0);
        }
        Drawable drawable = j6c.M4[d1aVar.D() ? 1 : 0];
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i6 = (i5 - intrinsicWidth) / 2;
            int i7 = (i4 - intrinsicHeight) / 2;
            drawable.setBounds(i6, i7, intrinsicWidth + i6, intrinsicHeight + i7);
            drawable.draw(canvas2);
        }
        imageReceiver.h0(-i, 0.0f, i + i5 + i3, i4);
        imageReceiver.g(canvas2);
        if (this.g0 == 2 && imageReceiver.D()) {
            Drawable drawable2 = this.i0;
            if (drawable2 == null && (view = this.b0) != null) {
                drawable2 = view.getContext().getDrawable(2131231655).mutate();
                this.i0 = drawable2;
            }
            if (drawable2 != null) {
                int intrinsicWidth2 = (int) (drawable2.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight2 = (int) (this.i0.getIntrinsicHeight() * 0.8f);
                int i8 = (i5 - intrinsicWidth2) / 2;
                int i9 = (i4 / 2) - intrinsicHeight2;
                this.i0.setAlpha((int) (imageReceiver.l1 * 255.0f));
                this.i0.setBounds(i8, i9, intrinsicWidth2 + i8, intrinsicHeight2 + i9);
                this.i0.draw(canvas2);
            }
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        boolean z;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        Rect rect = this.b;
        float f = x - rect.left;
        float y = motionEvent.getY() - rect.top;
        if (f >= 0.0f && f <= this.e0 && y >= 0.0f && y <= this.f0) {
            z = true;
        } else {
            z = false;
        }
        if (actionMasked == 0) {
            if (z) {
                this.h0 = true;
                return true;
            }
        } else if (actionMasked == 1) {
            if (this.h0) {
                this.h0 = false;
                if (z) {
                    TL_iv.pageBlockMap pageblockmap = this.c0;
                    if (pageblockmap.geo != null && (view = this.b0) != null) {
                        view.playSoundEffect(0);
                        try {
                            TLRPC.GeoPoint geoPoint = pageblockmap.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            this.b0.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            return true;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return true;
                        }
                    }
                }
            }
        } else {
            if (actionMasked == 3) {
                this.h0 = false;
            }
            return this.h0;
        }
        return false;
    }
}
