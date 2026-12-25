package defpackage;

import android.content.Context;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.util.concurrent.Executor;
public final class qw7 implements a0d {
    public final byte a;
    public final qzc b;

    public qw7() {
        this.a = (byte) 1;
        this.b = new Object();
    }

    @Override
    public final c0d a(Context context, rq2 rq2Var, b0d b0dVar, Executor executor, long j, boolean z) {
        byte b = this.a;
        qzc qzcVar = this.b;
        switch (b) {
            case 0:
                return new rw7(context, (wj3) qzcVar, rq2Var, b0dVar, executor, z);
            default:
                try {
                    return ((a0d) SingleInputVideoGraph$Factory.class.getConstructor(qzc.class).newInstance((wv8) qzcVar)).a(context, rq2Var, b0dVar, executor, j, z);
                } catch (Exception e) {
                    wfa.q(e);
                    return null;
                }
        }
    }

    public qw7(wj3 wj3Var) {
        this.a = (byte) 0;
        this.b = wj3Var;
    }
}
