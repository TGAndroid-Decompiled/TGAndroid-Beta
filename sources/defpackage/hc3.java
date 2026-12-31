package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class hc3 implements ar2 {
    public final byte a;
    public final k59 b;

    public hc3(k59 k59Var, byte b) {
        this.a = b;
        this.b = k59Var;
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        k59 k59Var = this.b;
        switch (b) {
            case 0:
                return new jc3((Context) hm2Var.b(Context.class), ((rk4) hm2Var.b(rk4.class)).d(), hm2Var.M(bj5.class), hm2Var.d(re3.class), (Executor) hm2Var.l(k59Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(k59Var, hm2Var);
                return lambda$getComponents$0;
        }
    }
}
