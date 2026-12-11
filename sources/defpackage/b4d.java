package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class b4d {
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
    public final j4d n = new j4d((byte) 1);
    public final k4d o = new Object();
    public final j4d p = new j4d((byte) 0);
    public final sxa q = new sxa((byte) 7);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        j4d j4dVar = this.p;
        klc klcVar = j4dVar.a;
        int round = Math.round(65535.0f * f);
        if (j4dVar.c == null || klcVar.c(bitmap) || round != j4dVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = j4dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || j4dVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                j4dVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, j4dVar.c, f);
            klcVar.f(bitmap);
            j4dVar.b = round;
        }
        return j4dVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        sxa sxaVar = this.q;
        klc klcVar = (klc) sxaVar.c;
        if (((Bitmap) sxaVar.b) == null || klcVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) sxaVar.b;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) sxaVar.b).getHeight() != height) {
                sxaVar.b = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) sxaVar.b, 255);
            klcVar.f(bitmap);
        }
        return (Bitmap) sxaVar.b;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        j4d j4dVar = this.n;
        klc klcVar = j4dVar.a;
        if (j4dVar.c == null || klcVar.c(bitmap) || i != j4dVar.b) {
            Bitmap bitmap2 = j4dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || j4dVar.c.getHeight() != bitmap.getHeight()) {
                j4dVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, j4dVar.c, i);
            klcVar.f(bitmap);
            j4dVar.b = i;
        }
        return j4dVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        k4d k4dVar = this.o;
        if (!k4dVar.f || i != k4dVar.c || i2 != k4dVar.d) {
            if (k4dVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                k4dVar.a = Bitmap.createBitmap(1, 1, config);
                k4dVar.b = Bitmap.createBitmap(1, 1, config);
            }
            k4dVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(k4dVar.a, k4dVar.b, i2);
            k4dVar.e = k4dVar.b.getPixel(0, 0) | (-16777216);
            k4dVar.c = i;
            k4dVar.d = i2;
            k4dVar.f = true;
        }
        return k4dVar.e;
    }
}
