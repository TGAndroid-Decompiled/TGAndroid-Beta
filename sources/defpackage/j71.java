package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
public final class j71 {
    public float A;
    public float B;
    public float C;
    public float D;
    public final l71 E;
    public final Paint a;
    public Bitmap b;
    public float c;
    public float d;
    public final gn e;
    public final gn f;
    public float g;
    public final gn h;
    public float i;
    public final gn j;
    public final io k;
    public float l;
    public final gn m;
    public boolean n;
    public final gn o;
    Path p;
    public final Paint q;
    public final RectF r;
    public final Paint s;
    public final Paint t;
    public final RectF u;
    public RadialGradient v;
    public Matrix w;
    public float x;
    public float y;
    public float z;

    public j71(l71 l71Var) {
        this.E = l71Var;
        Paint paint = new Paint(3);
        this.a = paint;
        paint.setColor(-1);
        f73 f73Var = f73.h;
        this.e = new gn(650L, l71Var, f73Var);
        this.f = new gn(650L, l71Var, f73Var);
        f73 f73Var2 = f73.g;
        this.h = new gn(l71Var, 0L, 150L, f73Var2);
        this.i = 1.0f;
        this.j = new gn(l71Var, 0L, 150L, f73Var2);
        io ioVar = new io(false, true, true);
        this.k = ioVar;
        this.m = new gn(l71Var, 0L, 150L, f73Var2);
        this.o = new gn(l71Var, 0L, 200L, f73Var);
        ioVar.u(-1);
        ioVar.n(0.35f, 200L, f73Var);
        ioVar.x(bm.o());
        ioVar.w(bm.M(15.0f));
        ioVar.b = 17;
        this.p = new Path();
        Paint paint2 = new Paint(1);
        this.q = paint2;
        this.r = new RectF();
        this.s = new Paint(1);
        Paint paint3 = new Paint(1);
        this.t = paint3;
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        this.u = new RectF();
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        double d;
        if (f10 > 0.0f && ye6.e(360928)) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = l71.c0;
            if (j < 0) {
                l71.c0 = currentTimeMillis;
                j = currentTimeMillis;
            }
            float f11 = ((float) (currentTimeMillis - j)) / 10000.0f;
            Bitmap bitmap = this.b;
            if (bitmap != null) {
                int width = bitmap.getWidth();
                float f12 = width;
                float O = bm.O(15.0f) / f12;
                float f13 = 7.0f;
                int floor = (int) Math.floor((f5 % 360.0f) / 7.0f);
                int ceil = (int) Math.ceil((f6 % 360.0f) / 7.0f);
                while (floor <= ceil) {
                    float f14 = floor * f13;
                    float sin = (float) (((((Math.sin(2000.0f * f14) + 1.0d) * 0.25d) + 1.0d) * (100.0f + f11)) % 1.0d);
                    float f15 = 1.4142135f * f12;
                    float f16 = f11;
                    double U1 = bm.U1(f7 - f15, f8 + f15, sin);
                    float d2 = (float) ct8.d(l71.f(f14), U1, f);
                    float sin2 = (float) ((Math.sin(l71.f(f14)) * U1) + f2);
                    float f17 = j4c.f((float) (Math.sin(sin * 3.141592653589793d) - 1.0d), 0.25f, 1.0f, ((Math.abs(sin - 0.5f) * (-1.75f)) + 1.0f) * 0.65f * f10);
                    int i = width;
                    float f18 = O;
                    Paint paint = this.a;
                    paint.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, bm.U1(1.0f, Math.min(l4f.a(d2, sin2, f3, f4) / bm.O(64.0f), 1.0f), f9) * f17)) * 255.0f));
                    float sin3 = ((float) ((((Math.sin(f14) + 1.0d) * 0.25d) + 0.800000011920929d) * j4c.f((float) (Math.sin(d) - 1.0d), 0.25f, 1.0f, 0.75f))) * f18;
                    canvas.save();
                    canvas.translate(d2, sin2);
                    canvas.scale(sin3, sin3);
                    float f19 = -(i >> 1);
                    canvas.drawBitmap(this.b, f19, f19, paint);
                    canvas.restore();
                    floor++;
                    O = f18;
                    width = i;
                    f11 = f16;
                    f13 = 7.0f;
                }
            }
        }
    }
}
