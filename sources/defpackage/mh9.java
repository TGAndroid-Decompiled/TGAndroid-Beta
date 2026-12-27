package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.nio.ByteBuffer;
public final class mh9 implements Runnable {
    public final byte a;
    public final vh9 b;
    public final int c;

    public mh9(vh9 vh9Var, int i, byte b) {
        this.a = b;
        this.b = vh9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        float M;
        byte[] bArr;
        switch (this.a) {
            case 0:
                vh9 vh9Var = this.b;
                int i = this.c;
                synchronized (vh9.class) {
                    if (vh9.Q9 != null) {
                        bArr = vh9.Q9;
                    } else {
                        float M2 = an.M(30.0f) / 4.0f;
                        int ceil = (int) Math.ceil(3.0f * M);
                        int ceil2 = ((int) Math.ceil(M2)) + ceil + 1;
                        int i2 = (ceil2 << 1) + 2;
                        Bitmap createBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
                        Paint paint = new Paint(1);
                        paint.setMaskFilter(new BlurMaskFilter(sw2.C(((an.M(24.0f) * 0.57735f) + 0.5f) / 4.0f, 0.5f, 0.57735f, 0.1f), BlurMaskFilter.Blur.NORMAL));
                        float f = ceil;
                        float f2 = i2 - ceil;
                        new Canvas(createBitmap).drawRoundRect(f, f, f2, f2, M2, M2, paint);
                        Bitmap extractAlpha = createBitmap.extractAlpha();
                        createBitmap.recycle();
                        int rowBytes = extractAlpha.getRowBytes();
                        byte[] bArr2 = new byte[rowBytes * i2];
                        byte[] bArr3 = new byte[i2 * i2];
                        extractAlpha.copyPixelsToBuffer(ByteBuffer.wrap(bArr2));
                        extractAlpha.recycle();
                        for (int i3 = 0; i3 < i2; i3++) {
                            System.arraycopy(bArr2, i3 * rowBytes, bArr3, i3 * i2, i2);
                        }
                        vh9.R9 = i2;
                        vh9.S9 = ceil;
                        vh9.T9 = ceil2;
                        vh9.Q9 = bArr3;
                        bArr = bArr3;
                    }
                }
                int i4 = vh9.R9;
                Bitmap createBitmap2 = Bitmap.createBitmap(i4, i4, Bitmap.Config.ARGB_8888);
                int[] iArr = new int[i4 * i4];
                vh9.s(iArr, bArr, i);
                createBitmap2.setPixels(iArr, 0, i4, 0, 0, i4, i4);
                createBitmap2.prepareToDraw();
                an.h3(new wg6(vh9Var, createBitmap2, iArr, i, (byte) 23));
                return;
            case 1:
                this.b.F0(this.c);
                return;
            default:
                this.b.F0(this.c);
                return;
        }
    }
}
