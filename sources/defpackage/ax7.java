package defpackage;

import android.content.Context;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.util.concurrent.Executor;
public final class ax7 implements rke {
    public final byte a;
    public final hke b;

    public ax7() {
        this.a = (byte) 1;
        this.b = new Object();
    }

    @Override
    public final tke a(Context context, lq2 lq2Var, ske skeVar, Executor executor, long j, boolean z) {
        byte b = this.a;
        hke hkeVar = this.b;
        switch (b) {
            case 0:
                return new bx7(context, (pj3) hkeVar, lq2Var, skeVar, executor, z);
            default:
                try {
                    return ((rke) SingleInputVideoGraph$Factory.class.getConstructor(hke.class).newInstance((rw8) hkeVar)).a(context, lq2Var, skeVar, executor, j, z);
                } catch (Exception e) {
                    oga.r(e);
                    return null;
                }
        }
    }

    public ax7(pj3 pj3Var) {
        this.a = (byte) 0;
        this.b = pj3Var;
    }
}
