package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.util.HashSet;
public final class ra4 extends k43 {
    public final jj2 b;
    public final bpd c;
    public final Object d;
    public boolean e;

    public ra4(bpd bpdVar) {
        super((byte) 2);
        this.b = new jj2((byte) 3);
        this.d = new Object();
        this.e = true;
        this.c = bpdVar;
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

    public final SparseArray h(wo3 wo3Var) {
        ByteBuffer v;
        pa4[] n;
        Bitmap bitmap = (Bitmap) wo3Var.d;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = width * height;
            v = ByteBuffer.allocateDirect(((((height + 1) / 2) * ((width + 1) / 2)) << 1) + i);
            int i2 = i;
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 % width;
                int i5 = i3 / width;
                int pixel = bitmap.getPixel(i4, i5);
                float red = Color.red(pixel);
                float green = Color.green(pixel);
                float blue = Color.blue(pixel);
                v.put(i3, (byte) ((0.114f * blue) + (0.587f * green) + (0.299f * red)));
                if (i5 % 2 == 0 && i4 % 2 == 0) {
                    float g = ku2.g(blue, 0.5f, ((-0.331f) * green) + ((-0.169f) * red), 128.0f);
                    float g2 = ku2.g(blue, -0.081f, (green * (-0.419f)) + (red * 0.5f), 128.0f);
                    int i6 = i2 + 1;
                    v.put(i2, (byte) g);
                    i2 += 2;
                    v.put(i6, (byte) g2);
                }
            }
        } else {
            v = wo3Var.v();
        }
        synchronized (this.d) {
            if (this.e) {
                bpd bpdVar = this.c;
                f5f.h(v);
                n = bpdVar.n(v, iqf.b(wo3Var));
            } else {
                throw new IllegalStateException("Cannot use detector after release()");
            }
        }
        HashSet hashSet = new HashSet();
        SparseArray sparseArray = new SparseArray(n.length);
        int i7 = 0;
        for (pa4 pa4Var : n) {
            int i8 = pa4Var.a;
            i7 = Math.max(i7, i8);
            if (hashSet.contains(Integer.valueOf(i8))) {
                i8 = i7 + 1;
                i7 = i8;
            }
            hashSet.add(Integer.valueOf(i8));
            sparseArray.append(this.b.S(i8), pa4Var);
        }
        return sparseArray;
    }
}
