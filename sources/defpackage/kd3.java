package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class kd3 implements os2 {
    public final byte a;
    public final l79 b;

    public kd3(l79 l79Var, byte b) {
        this.a = b;
        this.b = l79Var;
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        l79 l79Var = this.b;
        switch (b) {
            case 0:
                return new md3((Context) vn2Var.b(Context.class), ((ol4) vn2Var.b(ol4.class)).d(), vn2Var.G(zj5.class), vn2Var.e(sf3.class), (Executor) vn2Var.j(l79Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(l79Var, vn2Var);
                return lambda$getComponents$0;
        }
    }
}
