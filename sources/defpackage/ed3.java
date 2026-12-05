package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class ed3 implements ks2 {
    public final byte a;
    public final c79 b;

    public ed3(c79 c79Var, byte b) {
        this.a = b;
        this.b = c79Var;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        c79 c79Var = this.b;
        switch (b) {
            case 0:
                return new gd3((Context) rn2Var.a(Context.class), ((ml4) rn2Var.a(ml4.class)).d(), rn2Var.G(tj5.class), rn2Var.c(mf3.class), (Executor) rn2Var.f(c79Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(c79Var, rn2Var);
                return lambda$getComponents$0;
        }
    }
}
