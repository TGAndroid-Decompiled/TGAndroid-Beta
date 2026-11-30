package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class pz extends BroadcastReceiver {
    public final y64 a;
    public final ukb b;
    public final zi4 c;

    public pz(zi4 zi4Var, ukb ukbVar, y64 y64Var) {
        this.c = zi4Var;
        this.b = ukbVar;
        this.a = y64Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new oz(this, (byte) 0));
        }
    }
}
