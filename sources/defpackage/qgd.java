package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class qgd {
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
    public final ygd n = new ygd((byte) 1);
    public final zgd o = new Object();
    public final ygd p = new ygd((byte) 0);
    public final hsa q = new hsa((byte) 9);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        ygd ygdVar = this.p;
        lwc lwcVar = ygdVar.a;
        int round = Math.round(65535.0f * f);
        if (ygdVar.c == null || lwcVar.c(bitmap) || round != ygdVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = ygdVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ygdVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                ygdVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, ygdVar.c, f);
            lwcVar.f(bitmap);
            ygdVar.b = round;
        }
        return ygdVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        hsa hsaVar = this.q;
        lwc lwcVar = (lwc) hsaVar.b;
        if (((Bitmap) hsaVar.c) == null || lwcVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) hsaVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) hsaVar.c).getHeight() != height) {
                hsaVar.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) hsaVar.c, 255);
            lwcVar.f(bitmap);
        }
        return (Bitmap) hsaVar.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        ygd ygdVar = this.n;
        lwc lwcVar = ygdVar.a;
        if (ygdVar.c == null || lwcVar.c(bitmap) || i != ygdVar.b) {
            Bitmap bitmap2 = ygdVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || ygdVar.c.getHeight() != bitmap.getHeight()) {
                ygdVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, ygdVar.c, i);
            lwcVar.f(bitmap);
            ygdVar.b = i;
        }
        return ygdVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        zgd zgdVar = this.o;
        if (!zgdVar.f || i != zgdVar.c || i2 != zgdVar.d) {
            if (zgdVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                zgdVar.a = Bitmap.createBitmap(1, 1, config);
                zgdVar.b = Bitmap.createBitmap(1, 1, config);
            }
            zgdVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(zgdVar.a, zgdVar.b, i2);
            zgdVar.e = zgdVar.b.getPixel(0, 0) | (-16777216);
            zgdVar.c = i;
            zgdVar.d = i2;
            zgdVar.f = true;
        }
        return zgdVar.e;
    }
}
