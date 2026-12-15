package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class be3 implements et2 {
    public final byte a;
    public final m99 b;

    public be3(m99 m99Var, byte b) {
        this.a = b;
        this.b = m99Var;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        m99 m99Var = this.b;
        switch (b) {
            case 0:
                return new de3((Context) mo2Var.a(Context.class), ((im4) mo2Var.a(im4.class)).d(), mo2Var.H(zl5.class), mo2Var.e(ig3.class), (Executor) mo2Var.l(m99Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(m99Var, mo2Var);
                return lambda$getComponents$0;
        }
    }
}
