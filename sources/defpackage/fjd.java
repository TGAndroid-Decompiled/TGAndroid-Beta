package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class fjd {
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
    public final njd n = new njd((byte) 1);
    public final ojd o = new Object();
    public final njd p = new njd((byte) 0);
    public final e6b q = new e6b((byte) 8);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        njd njdVar = this.p;
        xyc xycVar = njdVar.a;
        int round = Math.round(65535.0f * f);
        if (njdVar.c == null || xycVar.c(bitmap) || round != njdVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = njdVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || njdVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                njdVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, njdVar.c, f);
            xycVar.f(bitmap);
            njdVar.b = round;
        }
        return njdVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        e6b e6bVar = this.q;
        xyc xycVar = (xyc) e6bVar.b;
        if (((Bitmap) e6bVar.c) == null || xycVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) e6bVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) e6bVar.c).getHeight() != height) {
                e6bVar.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) e6bVar.c, 255);
            xycVar.f(bitmap);
        }
        return (Bitmap) e6bVar.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        njd njdVar = this.n;
        xyc xycVar = njdVar.a;
        if (njdVar.c == null || xycVar.c(bitmap) || i != njdVar.b) {
            Bitmap bitmap2 = njdVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || njdVar.c.getHeight() != bitmap.getHeight()) {
                njdVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, njdVar.c, i);
            xycVar.f(bitmap);
            njdVar.b = i;
        }
        return njdVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        ojd ojdVar = this.o;
        if (!ojdVar.f || i != ojdVar.c || i2 != ojdVar.d) {
            if (ojdVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ojdVar.a = Bitmap.createBitmap(1, 1, config);
                ojdVar.b = Bitmap.createBitmap(1, 1, config);
            }
            ojdVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(ojdVar.a, ojdVar.b, i2);
            ojdVar.e = ojdVar.b.getPixel(0, 0) | (-16777216);
            ojdVar.c = i;
            ojdVar.d = i2;
            ojdVar.f = true;
        }
        return ojdVar.e;
    }
}
