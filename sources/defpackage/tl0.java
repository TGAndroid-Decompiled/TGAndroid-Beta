package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
public final class tl0 extends bua {
    public final Context r;
    public final int s;

    public tl0(Context context) {
        super(new wb3[1], new rl0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override
    public final yb3 g() {
        return new rl0(this);
    }

    @Override
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override
    public final ub3 i(wb3 wb3Var, yb3 yb3Var, boolean z) {
        boolean z2;
        rl0 rl0Var = (rl0) yb3Var;
        ByteBuffer byteBuffer = wb3Var.c;
        byteBuffer.getClass();
        evh.q(byteBuffer.hasArray());
        if (byteBuffer.arrayOffset() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        evh.f(z2);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = t7f.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    dt4 dt4Var = wb3Var.a;
                    if (dt4Var != null) {
                        int i4 = dt4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = dt4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = 4096;
                }
            }
            rl0Var.a = vz.h(byteBuffer.array(), byteBuffer.remaining(), null, i);
            rl0Var.timeUs = wb3Var.e;
            return null;
        } catch (c78 e) {
            return new Exception("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new Exception(e2);
        }
    }
}
