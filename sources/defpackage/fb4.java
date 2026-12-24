package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.util.HashSet;
public final class fb4 extends t43 {
    public final vj2 b;
    public final pud c;
    public final Object d;
    public boolean e;

    public fb4(pud pudVar) {
        super((byte) 2);
        this.b = new vj2((byte) 3);
        this.d = new Object();
        this.e = true;
        this.c = pudVar;
    }

    @Override
    public final void d() {
        super.d();
        synchronized (this.d) {
            if (!this.e) {
                return;
            }
            this.c.l();
            this.e = false;
        }
    }

    public final void finalize() {
        try {
            synchronized (this.d) {
                if (this.e) {
                    Log.w("FaceDetector", "FaceDetector was not released with FaceDetector.release()");
                    d();
                }
            }
        } finally {
            super.finalize();
        }
    }

    public final SparseArray h(ue3 ue3Var) {
        ByteBuffer u;
        db4[] n;
        Bitmap bitmap = (Bitmap) ue3Var.d;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = width * height;
            u = ByteBuffer.allocateDirect(((((height + 1) / 2) * ((width + 1) / 2)) << 1) + i);
            int i2 = i;
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 % width;
                int i5 = i3 / width;
                int pixel = bitmap.getPixel(i4, i5);
                float red = Color.red(pixel);
                float green = Color.green(pixel);
                float blue = Color.blue(pixel);
                u.put(i3, (byte) ((0.114f * blue) + (0.587f * green) + (0.299f * red)));
                if (i5 % 2 == 0 && i4 % 2 == 0) {
                    float f = xu2.f(blue, 0.5f, ((-0.331f) * green) + ((-0.169f) * red), 128.0f);
                    float f2 = xu2.f(blue, -0.081f, (green * (-0.419f)) + (red * 0.5f), 128.0f);
                    int i6 = i2 + 1;
                    u.put(i2, (byte) f);
                    i2 += 2;
                    u.put(i6, (byte) f2);
                }
            }
        } else {
            u = ue3Var.u();
        }
        synchronized (this.d) {
            if (this.e) {
                pud pudVar = this.c;
                raf.h(u);
                n = pudVar.n(u, xvf.b(ue3Var));
            } else {
                throw new IllegalStateException("Cannot use detector after release()");
            }
        }
        HashSet hashSet = new HashSet();
        SparseArray sparseArray = new SparseArray(n.length);
        int i7 = 0;
        for (db4 db4Var : n) {
            int i8 = db4Var.a;
            i7 = Math.max(i7, i8);
            if (hashSet.contains(Integer.valueOf(i8))) {
                i8 = i7 + 1;
                i7 = i8;
            }
            hashSet.add(Integer.valueOf(i8));
            sparseArray.append(this.b.f0(i8), db4Var);
        }
        return sparseArray;
    }
}
