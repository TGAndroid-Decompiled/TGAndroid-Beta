package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class l4g {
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
    public final t4g n = new t4g((byte) 1);
    public final u4g o = new Object();
    public final t4g p = new t4g((byte) 0);
    public final xc9 q = new xc9((byte) 21);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        t4g t4gVar = this.p;
        lkf lkfVar = t4gVar.a;
        int round = Math.round(65535.0f * f);
        if (t4gVar.c == null || lkfVar.c(bitmap) || round != t4gVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = t4gVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || t4gVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                t4gVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, t4gVar.c, f);
            lkfVar.f(bitmap);
            t4gVar.b = round;
        }
        return t4gVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        xc9 xc9Var = this.q;
        lkf lkfVar = (lkf) xc9Var.b;
        if (((Bitmap) xc9Var.c) == null || lkfVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) xc9Var.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) xc9Var.c).getHeight() != height) {
                xc9Var.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) xc9Var.c, 255);
            lkfVar.f(bitmap);
        }
        return (Bitmap) xc9Var.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        t4g t4gVar = this.n;
        lkf lkfVar = t4gVar.a;
        if (t4gVar.c == null || lkfVar.c(bitmap) || i != t4gVar.b) {
            Bitmap bitmap2 = t4gVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || t4gVar.c.getHeight() != bitmap.getHeight()) {
                t4gVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, t4gVar.c, i);
            lkfVar.f(bitmap);
            t4gVar.b = i;
        }
        return t4gVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        u4g u4gVar = this.o;
        if (!u4gVar.f || i != u4gVar.c || i2 != u4gVar.d) {
            if (u4gVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                u4gVar.a = Bitmap.createBitmap(1, 1, config);
                u4gVar.b = Bitmap.createBitmap(1, 1, config);
            }
            u4gVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(u4gVar.a, u4gVar.b, i2);
            u4gVar.e = u4gVar.b.getPixel(0, 0) | (-16777216);
            u4gVar.c = i;
            u4gVar.d = i2;
            u4gVar.f = true;
        }
        return u4gVar.e;
    }
}
