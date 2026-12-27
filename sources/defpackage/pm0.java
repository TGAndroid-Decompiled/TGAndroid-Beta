package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
public final class pm0 extends c5b {
    public final Context r;
    public final int s;

    public pm0(Context context) {
        super(new te3[1], new nm0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override
    public final ve3 g() {
        return new nm0(this);
    }

    @Override
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override
    public final re3 i(te3 te3Var, ve3 ve3Var, boolean z) {
        boolean z2;
        nm0 nm0Var = (nm0) ve3Var;
        ByteBuffer byteBuffer = te3Var.c;
        byteBuffer.getClass();
        i4h.q(byteBuffer.hasArray());
        if (byteBuffer.arrayOffset() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        i4h.f(z2);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = ghe.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    cx4 cx4Var = te3Var.a;
                    if (cx4Var != null) {
                        int i4 = cx4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = cx4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = 4096;
                }
            }
            nm0Var.a = k00.h(byteBuffer.array(), byteBuffer.remaining(), null, i);
            nm0Var.timeUs = te3Var.e;
            return null;
        } catch (we8 e) {
            return new Exception("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new Exception(e2);
        }
    }
}
