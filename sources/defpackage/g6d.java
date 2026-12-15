package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class g6d {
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
    public final o6d n = new o6d((byte) 1);
    public final p6d o = new Object();
    public final o6d p = new o6d((byte) 0);
    public final fza q = new fza((byte) 7);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        o6d o6dVar = this.p;
        mnc mncVar = o6dVar.a;
        int round = Math.round(65535.0f * f);
        if (o6dVar.c == null || mncVar.c(bitmap) || round != o6dVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = o6dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || o6dVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                o6dVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, o6dVar.c, f);
            mncVar.f(bitmap);
            o6dVar.b = round;
        }
        return o6dVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        fza fzaVar = this.q;
        mnc mncVar = (mnc) fzaVar.c;
        if (((Bitmap) fzaVar.b) == null || mncVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) fzaVar.b;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) fzaVar.b).getHeight() != height) {
                fzaVar.b = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) fzaVar.b, 255);
            mncVar.f(bitmap);
        }
        return (Bitmap) fzaVar.b;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        o6d o6dVar = this.n;
        mnc mncVar = o6dVar.a;
        if (o6dVar.c == null || mncVar.c(bitmap) || i != o6dVar.b) {
            Bitmap bitmap2 = o6dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || o6dVar.c.getHeight() != bitmap.getHeight()) {
                o6dVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, o6dVar.c, i);
            mncVar.f(bitmap);
            o6dVar.b = i;
        }
        return o6dVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        p6d p6dVar = this.o;
        if (!p6dVar.f || i != p6dVar.c || i2 != p6dVar.d) {
            if (p6dVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                p6dVar.a = Bitmap.createBitmap(1, 1, config);
                p6dVar.b = Bitmap.createBitmap(1, 1, config);
            }
            p6dVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(p6dVar.a, p6dVar.b, i2);
            p6dVar.e = p6dVar.b.getPixel(0, 0) | (-16777216);
            p6dVar.c = i;
            p6dVar.d = i2;
            p6dVar.f = true;
        }
        return p6dVar.e;
    }
}
