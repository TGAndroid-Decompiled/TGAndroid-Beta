package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class be3 implements et2 {
    public final byte a;
    public final j99 b;

    public be3(j99 j99Var, byte b) {
        this.a = b;
        this.b = j99Var;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        j99 j99Var = this.b;
        switch (b) {
            case 0:
                return new de3((Context) mo2Var.a(Context.class), ((gm4) mo2Var.a(gm4.class)).d(), mo2Var.H(xl5.class), mo2Var.e(ig3.class), (Executor) mo2Var.m(j99Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(j99Var, mo2Var);
                return lambda$getComponents$0;
        }
    }
}
