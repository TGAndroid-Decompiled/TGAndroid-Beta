package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
public final class nl0 extends epa {
    public final Context r;
    public final int s;

    public nl0(Context context) {
        super(new ia3[1], new ll0[1]);
        this.r = context;
        this.s = -1;
    }

    @Override
    public final ka3 g() {
        return new ll0(this);
    }

    @Override
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override
    public final ga3 i(ia3 ia3Var, ka3 ka3Var, boolean z) {
        boolean z2;
        ll0 ll0Var = (ll0) ka3Var;
        ByteBuffer byteBuffer = ia3Var.c;
        byteBuffer.getClass();
        a7i.q(byteBuffer.hasArray());
        if (byteBuffer.arrayOffset() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        a7i.f(z2);
        try {
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point A = pjf.A(context);
                    int i2 = A.x;
                    int i3 = A.y;
                    qq4 qq4Var = ia3Var.a;
                    if (qq4Var != null) {
                        int i4 = qq4Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = qq4Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = 4096;
                }
            }
            ll0Var.a = rz.h(byteBuffer.array(), byteBuffer.remaining(), null, i);
            ll0Var.timeUs = ia3Var.e;
            return null;
        } catch (k48 e) {
            return new Exception("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new Exception(e2);
        }
    }
}
