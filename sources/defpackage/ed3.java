package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class ed3 implements js2 {
    public final byte a;
    public final t59 b;

    public ed3(t59 t59Var, byte b) {
        this.a = b;
        this.b = t59Var;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        t59 t59Var = this.b;
        switch (b) {
            case 0:
                return new gd3((Context) rn2Var.b(Context.class), ((cl4) rn2Var.b(cl4.class)).d(), rn2Var.H(kj5.class), rn2Var.e(mf3.class), (Executor) rn2Var.j(t59Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(t59Var, rn2Var);
                return lambda$getComponents$0;
        }
    }
}
