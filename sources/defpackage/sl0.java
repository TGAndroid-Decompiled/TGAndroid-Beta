package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
public final class sl0 extends n3b {
    public final Context r;
    public final int s;

    public sl0(Context context) {
        super(new xd3[1], new ql0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override
    public final zd3 g() {
        return new ql0(this);
    }

    @Override
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override
    public final vd3 i(xd3 xd3Var, zd3 zd3Var, boolean z) {
        boolean z2;
        ql0 ql0Var = (ql0) zd3Var;
        ByteBuffer byteBuffer = xd3Var.c;
        byteBuffer.getClass();
        nif.q(byteBuffer.hasArray());
        if (byteBuffer.arrayOffset() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nif.f(z2);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = ovc.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    ew4 ew4Var = xd3Var.a;
                    if (ew4Var != null) {
                        int i4 = ew4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = ew4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = 4096;
                }
            }
            ql0Var.a = kz.h(byteBuffer.array(), byteBuffer.remaining(), null, i);
            ql0Var.timeUs = xd3Var.e;
            return null;
        } catch (md8 e) {
            return new Exception("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new Exception(e2);
        }
    }
}
