package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class be3 implements et2 {
    public final byte a;
    public final p99 b;

    public be3(p99 p99Var, byte b) {
        this.a = b;
        this.b = p99Var;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        p99 p99Var = this.b;
        switch (b) {
            case 0:
                return new de3((Context) mo2Var.a(Context.class), ((jm4) mo2Var.a(jm4.class)).d(), mo2Var.H(cm5.class), mo2Var.e(ig3.class), (Executor) mo2Var.l(p99Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(p99Var, mo2Var);
                return lambda$getComponents$0;
        }
    }
}
