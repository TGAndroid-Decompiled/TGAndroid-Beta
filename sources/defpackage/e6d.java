package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class e6d {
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
    public final m6d n = new m6d((byte) 1);
    public final n6d o = new Object();
    public final m6d p = new m6d((byte) 0);
    public final eza q = new eza((byte) 7);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        m6d m6dVar = this.p;
        knc kncVar = m6dVar.a;
        int round = Math.round(65535.0f * f);
        if (m6dVar.c == null || kncVar.c(bitmap) || round != m6dVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = m6dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || m6dVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                m6dVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, m6dVar.c, f);
            kncVar.f(bitmap);
            m6dVar.b = round;
        }
        return m6dVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        eza ezaVar = this.q;
        knc kncVar = (knc) ezaVar.c;
        if (((Bitmap) ezaVar.b) == null || kncVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) ezaVar.b;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) ezaVar.b).getHeight() != height) {
                ezaVar.b = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) ezaVar.b, 255);
            kncVar.f(bitmap);
        }
        return (Bitmap) ezaVar.b;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        m6d m6dVar = this.n;
        knc kncVar = m6dVar.a;
        if (m6dVar.c == null || kncVar.c(bitmap) || i != m6dVar.b) {
            Bitmap bitmap2 = m6dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || m6dVar.c.getHeight() != bitmap.getHeight()) {
                m6dVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, m6dVar.c, i);
            kncVar.f(bitmap);
            m6dVar.b = i;
        }
        return m6dVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        n6d n6dVar = this.o;
        if (!n6dVar.f || i != n6dVar.c || i2 != n6dVar.d) {
            if (n6dVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                n6dVar.a = Bitmap.createBitmap(1, 1, config);
                n6dVar.b = Bitmap.createBitmap(1, 1, config);
            }
            n6dVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(n6dVar.a, n6dVar.b, i2);
            n6dVar.e = n6dVar.b.getPixel(0, 0) | (-16777216);
            n6dVar.c = i;
            n6dVar.d = i2;
            n6dVar.f = true;
        }
        return n6dVar.e;
    }
}
