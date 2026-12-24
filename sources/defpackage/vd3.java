package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class vd3 implements ct2 {
    public final byte a;
    public final kb9 b;

    public vd3(kb9 kb9Var, byte b) {
        this.a = b;
        this.b = kb9Var;
    }

    @Override
    public final Object K(ko2 ko2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        kb9 kb9Var = this.b;
        switch (b) {
            case 0:
                return new xd3((Context) ko2Var.b(Context.class), ((dm4) ko2Var.b(dm4.class)).d(), ko2Var.F(nm5.class), ko2Var.d(fg3.class), (Executor) ko2Var.j(kb9Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(kb9Var, ko2Var);
                return lambda$getComponents$0;
        }
    }
}
