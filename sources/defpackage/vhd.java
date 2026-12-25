package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class vhd {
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
    public final eid n = new eid((byte) 1);
    public final fid o = new Object();
    public final eid p = new eid((byte) 0);
    public final f5b q = new f5b((byte) 8);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        eid eidVar = this.p;
        pxc pxcVar = eidVar.a;
        int round = Math.round(65535.0f * f);
        if (eidVar.c == null || pxcVar.c(bitmap) || round != eidVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = eidVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || eidVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                eidVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, eidVar.c, f);
            pxcVar.f(bitmap);
            eidVar.b = round;
        }
        return eidVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        f5b f5bVar = this.q;
        pxc pxcVar = (pxc) f5bVar.b;
        if (((Bitmap) f5bVar.c) == null || pxcVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) f5bVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) f5bVar.c).getHeight() != height) {
                f5bVar.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) f5bVar.c, 255);
            pxcVar.f(bitmap);
        }
        return (Bitmap) f5bVar.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        eid eidVar = this.n;
        pxc pxcVar = eidVar.a;
        if (eidVar.c == null || pxcVar.c(bitmap) || i != eidVar.b) {
            Bitmap bitmap2 = eidVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || eidVar.c.getHeight() != bitmap.getHeight()) {
                eidVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, eidVar.c, i);
            pxcVar.f(bitmap);
            eidVar.b = i;
        }
        return eidVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        fid fidVar = this.o;
        if (!fidVar.f || i != fidVar.c || i2 != fidVar.d) {
            if (fidVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                fidVar.a = Bitmap.createBitmap(1, 1, config);
                fidVar.b = Bitmap.createBitmap(1, 1, config);
            }
            fidVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(fidVar.a, fidVar.b, i2);
            fidVar.e = fidVar.b.getPixel(0, 0) | (-16777216);
            fidVar.c = i;
            fidVar.d = i2;
            fidVar.f = true;
        }
        return fidVar.e;
    }
}
