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
public final class m45 extends Drawable {
    public static u45 G = new u45();
    public int A;
    public Integer B;
    public long C;
    public Bitmap D;
    public Paint E;
    public int F;
    public final View a;
    public final wie b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    private final Path f;
    public final boolean g;
    public rpc h;
    public int i;
    public RadialGradient j;
    public final Matrix k;
    public final l45 l;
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

    public m45(wie wieVar, View view, boolean z) {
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
        this.s = new sn(new zk4(this, (byte) 29), 320L, h63.h);
        this.t = nm.M(11.0f);
        this.w = true;
        this.x = false;
        int i = aje.X5;
        this.A = i;
        this.a = view;
        this.b = wieVar;
        l45 l45Var = new l45(this, view, nm.M(28.0f));
        this.l = l45Var;
        view.addOnAttachStateChangeListener(new ge(this, (byte) 10));
        if (view.isAttachedToWindow()) {
            l45Var.a();
        }
        this.g = z;
        int u0 = aje.u0(i, wieVar);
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
            i = aje.u0(aje.U5, this.b);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m45.b(android.graphics.Canvas, float):void");
    }

    public final void c() {
        this.a.invalidate();
        if (getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public final void d(rpc rpcVar) {
        if (this.h != rpcVar) {
            this.j = null;
        }
        this.h = rpcVar;
        c();
    }

    @Override
    public final void draw(Canvas canvas) {
        b(canvas, 0.0f);
    }

    public final void e(xpc xpcVar) {
        this.C = 0L;
        l45 l45Var = this.l;
        if (xpcVar == null) {
            l45Var.g(null, false);
            return;
        }
        l45Var.i(xpcVar.document, false);
        TLRPC.Document document = xpcVar.document;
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
