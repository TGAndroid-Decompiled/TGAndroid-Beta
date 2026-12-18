package defpackage;

import android.content.Context;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import java.util.concurrent.Executor;
public final class tv7 implements bzc {
    public final byte a;
    public final ryc b;

    public tv7() {
        this.a = (byte) 1;
        this.b = new Object();
    }

    @Override
    public final dzc a(Context context, rp2 rp2Var, czc czcVar, Executor executor, long j, boolean z) {
        byte b = this.a;
        ryc rycVar = this.b;
        switch (b) {
            case 0:
                return new uv7(context, (ui3) rycVar, rp2Var, czcVar, executor, z);
            default:
                try {
                    return ((bzc) SingleInputVideoGraph$Factory.class.getConstructor(ryc.class).newInstance((jv8) rycVar)).a(context, rp2Var, czcVar, executor, j, z);
                } catch (Exception e) {
                    ffa.o(e);
                    return null;
                }
        }
    }

    public tv7(ui3 ui3Var) {
        this.a = (byte) 0;
        this.b = ui3Var;
    }
}
