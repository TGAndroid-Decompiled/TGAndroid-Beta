package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class pd3 implements ts2 {
    public final byte a;
    public final r89 b;

    public pd3(r89 r89Var, byte b) {
        this.a = b;
        this.b = r89Var;
    }

    @Override
    public final Object e0(ao2 ao2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        r89 r89Var = this.b;
        switch (b) {
            case 0:
                return new rd3((Context) ao2Var.a(Context.class), ((sl4) ao2Var.a(sl4.class)).d(), ao2Var.H(dl5.class), ao2Var.c(wf3.class), (Executor) ao2Var.f(r89Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(r89Var, ao2Var);
                return lambda$getComponents$0;
        }
    }
}
