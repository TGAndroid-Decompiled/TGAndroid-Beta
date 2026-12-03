package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
public final class uk0 extends nra {
    public final Context r;
    public final int s;

    public uk0(Context context) {
        super(new rb3[1], new sk0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override
    public final tb3 g() {
        return new sk0(this);
    }

    @Override
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override
    public final pb3 i(rb3 rb3Var, tb3 tb3Var, boolean z) {
        boolean z2;
        sk0 sk0Var = (sk0) tb3Var;
        ByteBuffer byteBuffer = rb3Var.c;
        byteBuffer.getClass();
        v2f.p(byteBuffer.hasArray());
        if (byteBuffer.arrayOffset() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        v2f.f(z2);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = gic.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    cr4 cr4Var = rb3Var.a;
                    if (cr4Var != null) {
                        int i4 = cr4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = cr4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = 4096;
                }
            }
            sk0Var.a = uy.h(byteBuffer.remaining(), i, byteBuffer.array());
            sk0Var.timeUs = rb3Var.e;
            return null;
        } catch (f38 e) {
            return new Exception("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new Exception(e2);
        }
    }
}
