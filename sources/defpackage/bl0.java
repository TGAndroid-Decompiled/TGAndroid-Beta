package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
public final class bl0 extends nta {
    public final Context r;
    public final int s;

    public bl0(Context context) {
        super(new wb3[1], new zk0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override
    public final yb3 g() {
        return new zk0(this);
    }

    @Override
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override
    public final ub3 i(wb3 wb3Var, yb3 yb3Var, boolean z) {
        boolean z2;
        zk0 zk0Var = (zk0) yb3Var;
        ByteBuffer byteBuffer = wb3Var.c;
        byteBuffer.getClass();
        u4f.p(byteBuffer.hasArray());
        if (byteBuffer.arrayOffset() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        u4f.f(z2);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = dkc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    or4 or4Var = wb3Var.a;
                    if (or4Var != null) {
                        int i4 = or4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = or4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = 4096;
                }
            }
            zk0Var.a = az.h(byteBuffer.remaining(), i, byteBuffer.array());
            zk0Var.timeUs = wb3Var.e;
            return null;
        } catch (u48 e) {
            return new Exception("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new Exception(e2);
        }
    }
}
