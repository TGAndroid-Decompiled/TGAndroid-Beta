package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class q3d {
    public float f;
    public float g;
    public Bitmap h;
    public boolean i;
    public int j;
    public Bitmap k;
    public int l;
    public float m;
    public int a = 255;
    public final RectF b = new RectF();
    public final Matrix c = new Matrix();
    public final Matrix d = new Matrix();
    public float e = 1.0f;
    public final y3d n = new y3d((byte) 1);
    public final z3d o = new Object();
    public final y3d p = new y3d((byte) 0);
    public final cxa q = new cxa((byte) 7);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        y3d y3dVar = this.p;
        zkc zkcVar = y3dVar.a;
        int round = Math.round(65535.0f * f);
        if (y3dVar.c == null || zkcVar.c(bitmap) || round != y3dVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = y3dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || y3dVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                y3dVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, y3dVar.c, f);
            zkcVar.f(bitmap);
            y3dVar.b = round;
        }
        return y3dVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        cxa cxaVar = this.q;
        zkc zkcVar = (zkc) cxaVar.c;
        if (((Bitmap) cxaVar.b) == null || zkcVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) cxaVar.b;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) cxaVar.b).getHeight() != height) {
                cxaVar.b = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) cxaVar.b, 255);
            zkcVar.f(bitmap);
        }
        return (Bitmap) cxaVar.b;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        y3d y3dVar = this.n;
        zkc zkcVar = y3dVar.a;
        if (y3dVar.c == null || zkcVar.c(bitmap) || i != y3dVar.b) {
            Bitmap bitmap2 = y3dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || y3dVar.c.getHeight() != bitmap.getHeight()) {
                y3dVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, y3dVar.c, i);
            zkcVar.f(bitmap);
            y3dVar.b = i;
        }
        return y3dVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        z3d z3dVar = this.o;
        if (!z3dVar.f || i != z3dVar.c || i2 != z3dVar.d) {
            if (z3dVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                z3dVar.a = Bitmap.createBitmap(1, 1, config);
                z3dVar.b = Bitmap.createBitmap(1, 1, config);
            }
            z3dVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(z3dVar.a, z3dVar.b, i2);
            z3dVar.e = z3dVar.b.getPixel(0, 0) | (-16777216);
            z3dVar.c = i;
            z3dVar.d = i2;
            z3dVar.f = true;
        }
        return z3dVar.e;
    }
}
