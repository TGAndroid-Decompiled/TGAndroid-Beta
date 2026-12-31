package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.util.HashSet;
public final class ca4 extends m23 {
    public final uh2 b;
    public final bpg c;
    public final Object d;
    public boolean e;

    public ca4(bpg bpgVar) {
        super((byte) 2);
        this.b = new uh2((byte) 3);
        this.d = new Object();
        this.e = true;
        this.c = bpgVar;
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

    public final SparseArray h(oh2 oh2Var) {
        ByteBuffer v;
        aa4[] n;
        Bitmap bitmap = (Bitmap) oh2Var.d;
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
                    float i6 = os2.i(blue, 0.5f, ((-0.331f) * green) + ((-0.169f) * red), 128.0f);
                    float i7 = os2.i(blue, -0.081f, (green * (-0.419f)) + (red * 0.5f), 128.0f);
                    int i8 = i2 + 1;
                    v.put(i2, (byte) i6);
                    i2 += 2;
                    v.put(i8, (byte) i7);
                }
            }
        } else {
            v = oh2Var.v();
        }
        synchronized (this.d) {
            if (this.e) {
                bpg bpgVar = this.c;
                z6i.h(v);
                n = bpgVar.n(v, aqi.b(oh2Var));
            } else {
                throw new IllegalStateException("Cannot use detector after release()");
            }
        }
        HashSet hashSet = new HashSet();
        SparseArray sparseArray = new SparseArray(n.length);
        int i9 = 0;
        for (aa4 aa4Var : n) {
            int i10 = aa4Var.a;
            i9 = Math.max(i9, i10);
            if (hashSet.contains(Integer.valueOf(i10))) {
                i10 = i9 + 1;
                i9 = i10;
            }
            hashSet.add(Integer.valueOf(i10));
            sparseArray.append(this.b.x0(i10), aa4Var);
        }
        return sparseArray;
    }
}
