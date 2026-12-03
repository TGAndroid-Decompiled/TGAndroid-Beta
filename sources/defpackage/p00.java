package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class p00 extends BroadcastReceiver {
    public final p84 a;
    public final tmb b;
    public final qk4 c;

    public p00(qk4 qk4Var, tmb tmbVar, p84 p84Var) {
        this.c = qk4Var;
        this.b = tmbVar;
        this.a = p84Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new f00(this, (byte) 2));
        }
    }
}
