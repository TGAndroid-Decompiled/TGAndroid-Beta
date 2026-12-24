package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
public final class gl0 extends rxa {
    public final Context r;
    public final int s;

    public gl0(Context context) {
        super(new ic3[1], new el0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override
    public final kc3 g() {
        return new el0(this);
    }

    @Override
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override
    public final gc3 i(ic3 ic3Var, kc3 kc3Var, boolean z) {
        boolean z2;
        el0 el0Var = (el0) kc3Var;
        ByteBuffer byteBuffer = ic3Var.c;
        byteBuffer.getClass();
        uaf.p(byteBuffer.hasArray());
        if (byteBuffer.arrayOffset() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        uaf.f(z2);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = spc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    is4 is4Var = ic3Var.a;
                    if (is4Var != null) {
                        int i4 = is4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = is4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = 4096;
                }
            }
            el0Var.a = fz.h(byteBuffer.remaining(), i, byteBuffer.array());
            el0Var.timeUs = ic3Var.e;
            return null;
        } catch (p88 e) {
            return new Exception("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new Exception(e2);
        }
    }
}
