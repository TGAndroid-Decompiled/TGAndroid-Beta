package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class rwf {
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
    public final axf n = new axf((byte) 1);
    public final bxf o = new Object();
    public final axf p = new axf((byte) 0);
    public final ul9 q = new ul9((byte) 14);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        axf axfVar = this.p;
        hcf hcfVar = axfVar.a;
        int round = Math.round(65535.0f * f);
        if (axfVar.c == null || hcfVar.c(bitmap) || round != axfVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = axfVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || axfVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                axfVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, axfVar.c, f);
            hcfVar.f(bitmap);
            axfVar.b = round;
        }
        return axfVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        ul9 ul9Var = this.q;
        hcf hcfVar = (hcf) ul9Var.b;
        if (((Bitmap) ul9Var.c) == null || hcfVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) ul9Var.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) ul9Var.c).getHeight() != height) {
                ul9Var.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) ul9Var.c, 255);
            hcfVar.f(bitmap);
        }
        return (Bitmap) ul9Var.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        axf axfVar = this.n;
        hcf hcfVar = axfVar.a;
        if (axfVar.c == null || hcfVar.c(bitmap) || i != axfVar.b) {
            Bitmap bitmap2 = axfVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || axfVar.c.getHeight() != bitmap.getHeight()) {
                axfVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, axfVar.c, i);
            hcfVar.f(bitmap);
            axfVar.b = i;
        }
        return axfVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        bxf bxfVar = this.o;
        if (!bxfVar.f || i != bxfVar.c || i2 != bxfVar.d) {
            if (bxfVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                bxfVar.a = Bitmap.createBitmap(1, 1, config);
                bxfVar.b = Bitmap.createBitmap(1, 1, config);
            }
            bxfVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(bxfVar.a, bxfVar.b, i2);
            bxfVar.e = bxfVar.b.getPixel(0, 0) | (-16777216);
            bxfVar.c = i;
            bxfVar.d = i2;
            bxfVar.f = true;
        }
        return bxfVar.e;
    }
}
