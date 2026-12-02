package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class o00 extends BroadcastReceiver {
    public final o84 a;
    public final tmb b;
    public final qk4 c;

    public o00(qk4 qk4Var, tmb tmbVar, o84 o84Var) {
        this.c = qk4Var;
        this.b = tmbVar;
        this.a = o84Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new e00(this, (byte) 2));
        }
    }
}
