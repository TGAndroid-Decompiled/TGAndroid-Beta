package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class o10 extends BroadcastReceiver {
    public final z94 a;
    public final krb b;
    public final tm4 c;

    public o10(tm4 tm4Var, krb krbVar, z94 z94Var) {
        this.c = tm4Var;
        this.b = krbVar;
        this.a = z94Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new qz(this, (byte) 5));
        }
    }
}
