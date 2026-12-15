package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class i6d {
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
    public final q6d n = new q6d((byte) 1);
    public final r6d o = new Object();
    public final q6d p = new q6d((byte) 0);
    public final hza q = new hza((byte) 7);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        q6d q6dVar = this.p;
        pnc pncVar = q6dVar.a;
        int round = Math.round(65535.0f * f);
        if (q6dVar.c == null || pncVar.c(bitmap) || round != q6dVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = q6dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || q6dVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                q6dVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, q6dVar.c, f);
            pncVar.f(bitmap);
            q6dVar.b = round;
        }
        return q6dVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        hza hzaVar = this.q;
        pnc pncVar = (pnc) hzaVar.c;
        if (((Bitmap) hzaVar.b) == null || pncVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) hzaVar.b;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) hzaVar.b).getHeight() != height) {
                hzaVar.b = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) hzaVar.b, 255);
            pncVar.f(bitmap);
        }
        return (Bitmap) hzaVar.b;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        q6d q6dVar = this.n;
        pnc pncVar = q6dVar.a;
        if (q6dVar.c == null || pncVar.c(bitmap) || i != q6dVar.b) {
            Bitmap bitmap2 = q6dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || q6dVar.c.getHeight() != bitmap.getHeight()) {
                q6dVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, q6dVar.c, i);
            pncVar.f(bitmap);
            q6dVar.b = i;
        }
        return q6dVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        r6d r6dVar = this.o;
        if (!r6dVar.f || i != r6dVar.c || i2 != r6dVar.d) {
            if (r6dVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                r6dVar.a = Bitmap.createBitmap(1, 1, config);
                r6dVar.b = Bitmap.createBitmap(1, 1, config);
            }
            r6dVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(r6dVar.a, r6dVar.b, i2);
            r6dVar.e = r6dVar.b.getPixel(0, 0) | (-16777216);
            r6dVar.c = i;
            r6dVar.d = i2;
            r6dVar.f = true;
        }
        return r6dVar.e;
    }
}
