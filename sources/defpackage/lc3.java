package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class lc3 implements wr2 {
    public final byte a;
    public final c59 b;

    public lc3(c59 c59Var, byte b) {
        this.a = b;
        this.b = c59Var;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        c59 c59Var = this.b;
        switch (b) {
            case 0:
                return new nc3((Context) dn2Var.a(Context.class), ((ik4) dn2Var.a(ik4.class)).d(), dn2Var.H(pi5.class), dn2Var.c(te3.class), (Executor) dn2Var.f(c59Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(c59Var, dn2Var);
                return lambda$getComponents$0;
        }
    }
}
