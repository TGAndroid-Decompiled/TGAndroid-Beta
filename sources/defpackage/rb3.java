package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class rb3 implements dr2 {
    public final byte a;
    public final y39 b;

    public rb3(y39 y39Var, byte b) {
        this.a = b;
        this.b = y39Var;
    }

    @Override
    public final Object b0(km2 km2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        y39 y39Var = this.b;
        switch (b) {
            case 0:
                return new tb3((Context) km2Var.a(Context.class), ((mj4) km2Var.a(mj4.class)).d(), km2Var.G(sh5.class), km2Var.d(yd3.class), (Executor) km2Var.h(y39Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(y39Var, km2Var);
                return lambda$getComponents$0;
        }
    }
}
