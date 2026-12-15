package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class j35 extends Drawable {
    public static q35 H = new q35();
    public float A;
    public int B;
    public Integer C;
    public long D;
    public Bitmap E;
    public Paint F;
    public int G;
    public final View a;
    public final cyb b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    private final Path f;
    public final boolean g;
    public TL_stars.starGiftAttributeBackdrop h;
    public int i;
    public RadialGradient j;
    public final Matrix k;
    public final i35 l;
    public int[] m;
    public LinearGradient n;
    private final Path o;
    public final Matrix p;
    public boolean q;
    public final Paint r;
    public final gn s;
    public float t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public j35(cyb cybVar, View view, boolean z) {
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new RectF();
        this.f = new Path();
        this.k = new Matrix();
        this.o = new Path();
        this.p = new Matrix();
        Paint paint3 = new Paint(1);
        this.r = paint3;
        this.s = new gn(new ll4(this, (byte) 22), 320L, f73.h);
        this.t = bm.M(11.0f);
        this.w = true;
        this.x = false;
        this.B = gyb.X5;
        this.a = view;
        this.b = cybVar;
        i35 i35Var = new i35(this, view, bm.M(28.0f));
        this.l = i35Var;
        view.addOnAttachStateChangeListener(new id(this, (byte) 10));
        if (view.isAttachedToWindow()) {
            i35Var.a();
        }
        this.g = z;
        int r0 = gyb.r0(cybVar);
        this.y = r0;
        paint.setColor(r0);
        a(z);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint2.setStyle(style);
    }

    public final void a(boolean z) {
        int i;
        if (z) {
            i = gyb.u0(gyb.U5, this.b);
        } else {
            i = 0;
        }
        if (this.u == z && (!z || this.v == i)) {
            return;
        }
        this.u = z;
        Paint paint = this.c;
        if (z) {
            this.v = i;
            paint.setShadowLayer(bm.M(1.66f), 0.0f, bm.M(0.33f), i);
            return;
        }
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public final void b(android.graphics.Canvas r33, float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j35.b(android.graphics.Canvas, float):void");
    }

    public final int c() {
        int r0 = gyb.r0(this.b);
        float f = this.A;
        if (f > 0.0f) {
            if (this.z == 0) {
                return gyb.p1(1.0f - f, r0);
            }
            if (Color.alpha(r0) != 255) {
                return hp2.f(this.A, r0, this.z);
            }
        }
        return r0;
    }

    public final void d() {
        this.a.invalidate();
        if (getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        b(canvas, 0.0f);
    }

    public final void e(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (this.h != stargiftattributebackdrop) {
            this.j = null;
        }
        this.h = stargiftattributebackdrop;
        d();
    }

    public final void f(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.D = 0L;
        i35 i35Var = this.l;
        if (stargiftattributepattern == null) {
            i35Var.g(null, false);
            return;
        }
        i35Var.i(stargiftattributepattern.document, false);
        TLRPC.Document document = stargiftattributepattern.document;
        if (document != null) {
            this.D = document.id;
        }
    }

    public final void g(boolean z, boolean z2) {
        if (this.q == z) {
            return;
        }
        this.q = z;
        if (!z2) {
            this.s.a(z);
        }
        d();
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final boolean getPadding(Rect rect) {
        rect.set(bm.M(3.33f), bm.M(4.0f), bm.M(3.33f), bm.M(4.0f));
        return true;
    }

    public final void h(int[] iArr) {
        if (this.m == iArr) {
            return;
        }
        this.m = iArr;
        this.n = null;
        d();
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
