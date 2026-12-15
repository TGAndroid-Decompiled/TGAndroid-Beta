package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
public final class hl0 extends sva {
    public final Context r;
    public final int s;

    public hl0(Context context) {
        super(new nc3[1], new fl0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override
    public final pc3 g() {
        return new fl0(this);
    }

    @Override
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override
    public final lc3 i(nc3 nc3Var, pc3 pc3Var, boolean z) {
        boolean z2;
        fl0 fl0Var = (fl0) pc3Var;
        ByteBuffer byteBuffer = nc3Var.c;
        byteBuffer.getClass();
        o7f.p(byteBuffer.hasArray());
        if (byteBuffer.arrayOffset() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        o7f.f(z2);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = smc.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    is4 is4Var = nc3Var.a;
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
            fl0Var.a = fz.h(byteBuffer.remaining(), i, byteBuffer.array());
            fl0Var.timeUs = nc3Var.e;
            return null;
        } catch (y68 e) {
            return new Exception("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new Exception(e2);
        }
    }
}
