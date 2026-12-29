package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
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
public final class n45 extends Drawable {
    public static v45 G = new v45();
    public int A;
    public Integer B;
    public long C;
    public Bitmap D;
    public Paint E;
    public int F;
    public final View a;
    public final ule b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    private final Path f;
    public final boolean g;
    public jsc h;
    public int i;
    public RadialGradient j;
    public final Matrix k;
    public final m45 l;
    public int[] m;
    public LinearGradient n;
    private final Path o;
    public final Matrix p;
    public boolean q;
    public final Paint r;
    public final sn s;
    public float t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public float z;

    public n45(ule uleVar, View view, boolean z) {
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
        this.s = new sn(new al4(this, (byte) 29), 320L, i63.h);
        this.t = nm.M(11.0f);
        this.w = true;
        this.x = false;
        int i = yle.X5;
        this.A = i;
        this.a = view;
        this.b = uleVar;
        m45 m45Var = new m45(this, view, nm.M(28.0f));
        this.l = m45Var;
        view.addOnAttachStateChangeListener(new ge(this, (byte) 10));
        if (view.isAttachedToWindow()) {
            m45Var.a();
        }
        this.g = z;
        int u0 = yle.u0(i, uleVar);
        this.y = u0;
        paint.setColor(u0);
        a(z);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint2.setStyle(style);
    }

    public final void a(boolean z) {
        int i;
        if (z) {
            i = yle.u0(yle.U5, this.b);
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
            paint.setShadowLayer(nm.M(1.66f), 0.0f, nm.M(0.33f), i);
            return;
        }
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public final void b(android.graphics.Canvas r34, float r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n45.b(android.graphics.Canvas, float):void");
    }

    public final void c() {
        this.a.invalidate();
        if (getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public final void d(jsc jscVar) {
        if (this.h != jscVar) {
            this.j = null;
        }
        this.h = jscVar;
        c();
    }

    @Override
    public final void draw(Canvas canvas) {
        b(canvas, 0.0f);
    }

    public final void e(psc pscVar) {
        this.C = 0L;
        m45 m45Var = this.l;
        if (pscVar == null) {
            m45Var.g(null, false);
            return;
        }
        m45Var.i(pscVar.document, false);
        TLRPC.Document document = pscVar.document;
        if (document != null) {
            this.C = document.id;
        }
    }

    public final void f(boolean z, boolean z2) {
        if (this.q == z) {
            return;
        }
        this.q = z;
        if (!z2) {
            this.s.a(z);
        }
        c();
    }

    public final void g(int[] iArr) {
        if (this.m == iArr) {
            return;
        }
        this.m = iArr;
        this.n = null;
        c();
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final boolean getPadding(Rect rect) {
        rect.set(nm.M(3.33f), nm.M(4.0f), nm.M(3.33f), nm.M(4.0f));
        return true;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
