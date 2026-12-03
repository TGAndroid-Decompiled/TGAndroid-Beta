package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class fd3 implements ks2 {
    public final byte a;
    public final t59 b;

    public fd3(t59 t59Var, byte b) {
        this.a = b;
        this.b = t59Var;
    }

    @Override
    public final Object X(sn2 sn2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        t59 t59Var = this.b;
        switch (b) {
            case 0:
                return new hd3((Context) sn2Var.b(Context.class), ((cl4) sn2Var.b(cl4.class)).d(), sn2Var.H(lj5.class), sn2Var.e(nf3.class), (Executor) sn2Var.j(t59Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(t59Var, sn2Var);
                return lambda$getComponents$0;
        }
    }
}
