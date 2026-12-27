package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class sg3 implements ev2 {
    public final byte a;
    public final yh9 b;

    public sg3(yh9 yh9Var, byte b) {
        this.a = b;
        this.b = yh9Var;
    }

    @Override
    public final Object x(jq2 jq2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        yh9 yh9Var = this.b;
        switch (b) {
            case 0:
                return new ug3((Context) jq2Var.a(Context.class), ((yq4) jq2Var.a(yq4.class)).d(), jq2Var.G(sr5.class), jq2Var.c(cj3.class), (Executor) jq2Var.g(yh9Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(yh9Var, jq2Var);
                return lambda$getComponents$0;
        }
    }
}
