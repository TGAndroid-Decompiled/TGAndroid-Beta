package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
public final class sm0 extends j5b {
    public final Context r;
    public final int s;

    public sm0(Context context) {
        super(new bf3[1], new qm0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override
    public final df3 g() {
        return new qm0(this);
    }

    @Override
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override
    public final ze3 i(bf3 bf3Var, df3 df3Var, boolean z) {
        boolean z2;
        qm0 qm0Var = (qm0) df3Var;
        ByteBuffer byteBuffer = bf3Var.c;
        byteBuffer.getClass();
        alf.q(byteBuffer.hasArray());
        if (byteBuffer.arrayOffset() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        alf.f(z2);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = ayc.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    ix4 ix4Var = bf3Var.a;
                    if (ix4Var != null) {
                        int i4 = ix4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = ix4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = 4096;
                }
            }
            qm0Var.a = m00.h(byteBuffer.array(), byteBuffer.remaining(), null, i);
            qm0Var.timeUs = bf3Var.e;
            return null;
        } catch (bf8 e) {
            return new Exception("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new Exception(e2);
        }
    }
}
