package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class nc3 implements zr2 {
    public final byte a;
    public final z29 b;

    public nc3(z29 z29Var, byte b) {
        this.a = b;
        this.b = z29Var;
    }

    @Override
    public final Object b0(hn2 hn2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        z29 z29Var = this.b;
        switch (b) {
            case 0:
                return new pc3((Context) hn2Var.a(Context.class), ((oj4) hn2Var.a(oj4.class)).d(), hn2Var.G(jh5.class), hn2Var.d(ve3.class), (Executor) hn2Var.g(z29Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(z29Var, hn2Var);
                return lambda$getComponents$0;
        }
    }
}
