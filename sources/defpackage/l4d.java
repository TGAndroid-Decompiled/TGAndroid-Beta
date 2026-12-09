package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class l4d {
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
    public final t4d n = new t4d((byte) 1);
    public final u4d o = new Object();
    public final t4d p = new t4d((byte) 0);
    public final yxa q = new yxa((byte) 7);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        t4d t4dVar = this.p;
        tlc tlcVar = t4dVar.a;
        int round = Math.round(65535.0f * f);
        if (t4dVar.c == null || tlcVar.c(bitmap) || round != t4dVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = t4dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || t4dVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                t4dVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, t4dVar.c, f);
            tlcVar.f(bitmap);
            t4dVar.b = round;
        }
        return t4dVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        yxa yxaVar = this.q;
        tlc tlcVar = (tlc) yxaVar.c;
        if (((Bitmap) yxaVar.b) == null || tlcVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) yxaVar.b;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) yxaVar.b).getHeight() != height) {
                yxaVar.b = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) yxaVar.b, 255);
            tlcVar.f(bitmap);
        }
        return (Bitmap) yxaVar.b;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        t4d t4dVar = this.n;
        tlc tlcVar = t4dVar.a;
        if (t4dVar.c == null || tlcVar.c(bitmap) || i != t4dVar.b) {
            Bitmap bitmap2 = t4dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || t4dVar.c.getHeight() != bitmap.getHeight()) {
                t4dVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, t4dVar.c, i);
            tlcVar.f(bitmap);
            t4dVar.b = i;
        }
        return t4dVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        u4d u4dVar = this.o;
        if (!u4dVar.f || i != u4dVar.c || i2 != u4dVar.d) {
            if (u4dVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                u4dVar.a = Bitmap.createBitmap(1, 1, config);
                u4dVar.b = Bitmap.createBitmap(1, 1, config);
            }
            u4dVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(u4dVar.a, u4dVar.b, i2);
            u4dVar.e = u4dVar.b.getPixel(0, 0) | (-16777216);
            u4dVar.c = i;
            u4dVar.d = i2;
            u4dVar.f = true;
        }
        return u4dVar.e;
    }
}
