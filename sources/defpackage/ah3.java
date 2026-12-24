package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class ah3 implements mv2 {
    public final byte a;
    public final ei9 b;

    public ah3(ei9 ei9Var, byte b) {
        this.a = b;
        this.b = ei9Var;
    }

    @Override
    public final Object w(rq2 rq2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        ei9 ei9Var = this.b;
        switch (b) {
            case 0:
                return new ch3((Context) rq2Var.a(Context.class), ((hr4) rq2Var.a(hr4.class)).d(), rq2Var.H(bs5.class), rq2Var.c(lj3.class), (Executor) rq2Var.g(ei9Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(ei9Var, rq2Var);
                return lambda$getComponents$0;
        }
    }
}
