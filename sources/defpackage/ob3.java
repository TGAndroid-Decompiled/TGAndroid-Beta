package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class ob3 implements cr2 {
    public final byte a;
    public final q29 b;

    public ob3(q29 q29Var, byte b) {
        this.a = b;
        this.b = q29Var;
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        q29 q29Var = this.b;
        switch (b) {
            case 0:
                return new qb3((Context) jm2Var.a(Context.class), ((gj4) jm2Var.a(gj4.class)).d(), jm2Var.G(og5.class), jm2Var.d(vd3.class), (Executor) jm2Var.g(q29Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(q29Var, jm2Var);
                return lambda$getComponents$0;
        }
    }
}
