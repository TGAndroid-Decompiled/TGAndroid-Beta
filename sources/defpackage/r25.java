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
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class r25 extends Drawable {
    public static y25 H = new y25();
    public float A;
    public int B;
    public Integer C;
    public long D;
    public Bitmap E;
    public Paint F;
    public int G;
    public final ViewGroup a;
    public final ewb b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    private final Path f;
    public final boolean g;
    public TL_stars.starGiftAttributeBackdrop h;
    public int i;
    public RadialGradient j;
    public final Matrix k;
    public final q25 l;
    public int[] m;
    public LinearGradient n;
    private final Path o;
    public final Matrix p;
    public boolean q;
    public final Paint r;
    public final fn s;
    public float t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public r25(ViewGroup viewGroup, ewb ewbVar, boolean z) {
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
        this.s = new fn(new wk4(this, (byte) 21), 320L, r63.h);
        this.t = am.M(11.0f);
        this.w = true;
        this.x = false;
        this.B = jwb.d6;
        this.a = viewGroup;
        this.b = ewbVar;
        q25 q25Var = new q25(this, viewGroup, am.M(28.0f));
        this.l = q25Var;
        viewGroup.addOnAttachStateChangeListener(new hd(this, (byte) 10));
        if (viewGroup.isAttachedToWindow()) {
            q25Var.a();
        }
        this.g = z;
        int t0 = jwb.t0(ewbVar);
        this.y = t0;
        paint.setColor(t0);
        a(z);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint2.setStyle(style);
    }

    public final void a(boolean z) {
        int i;
        if (z) {
            i = jwb.w0(jwb.a6, this.b);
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
            paint.setShadowLayer(am.M(1.66f), 0.0f, am.M(0.33f), i);
            return;
        }
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public final void b(android.graphics.Canvas r33, float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r25.b(android.graphics.Canvas, float):void");
    }

    public final int c() {
        int t0 = jwb.t0(this.b);
        float f = this.A;
        if (f > 0.0f) {
            if (this.z == 0) {
                return jwb.r1(1.0f - f, t0);
            }
            if (Color.alpha(t0) != 255) {
                return vo2.f(this.A, t0, this.z);
            }
        }
        return t0;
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
        q25 q25Var = this.l;
        if (stargiftattributepattern == null) {
            q25Var.g(null, false);
            return;
        }
        q25Var.i(stargiftattributepattern.document, false);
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
        rect.set(am.M(3.33f), am.M(4.0f), am.M(3.33f), am.M(4.0f));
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
