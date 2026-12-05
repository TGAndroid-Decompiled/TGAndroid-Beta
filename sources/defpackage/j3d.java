package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class j3d {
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
    public final r3d n = new r3d((byte) 1);
    public final s3d o = new Object();
    public final r3d p = new r3d((byte) 0);
    public final wqb q = new wqb((byte) 4);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        r3d r3dVar = this.p;
        skc skcVar = r3dVar.a;
        int round = Math.round(65535.0f * f);
        if (r3dVar.c == null || skcVar.c(bitmap) || round != r3dVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = r3dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || r3dVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                r3dVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, r3dVar.c, f);
            skcVar.f(bitmap);
            r3dVar.b = round;
        }
        return r3dVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        wqb wqbVar = this.q;
        skc skcVar = (skc) wqbVar.b;
        if (((Bitmap) wqbVar.c) == null || skcVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) wqbVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) wqbVar.c).getHeight() != height) {
                wqbVar.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) wqbVar.c, 255);
            skcVar.f(bitmap);
        }
        return (Bitmap) wqbVar.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        r3d r3dVar = this.n;
        skc skcVar = r3dVar.a;
        if (r3dVar.c == null || skcVar.c(bitmap) || i != r3dVar.b) {
            Bitmap bitmap2 = r3dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || r3dVar.c.getHeight() != bitmap.getHeight()) {
                r3dVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, r3dVar.c, i);
            skcVar.f(bitmap);
            r3dVar.b = i;
        }
        return r3dVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        s3d s3dVar = this.o;
        if (!s3dVar.f || i != s3dVar.c || i2 != s3dVar.d) {
            if (s3dVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                s3dVar.a = Bitmap.createBitmap(1, 1, config);
                s3dVar.b = Bitmap.createBitmap(1, 1, config);
            }
            s3dVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(s3dVar.a, s3dVar.b, i2);
            s3dVar.e = s3dVar.b.getPixel(0, 0) | (-16777216);
            s3dVar.c = i;
            s3dVar.d = i2;
            s3dVar.f = true;
        }
        return s3dVar.e;
    }
}
