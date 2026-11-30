package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class pz extends BroadcastReceiver {
    public final w64 a;
    public final njb b;
    public final si4 c;

    public pz(si4 si4Var, njb njbVar, w64 w64Var) {
        this.c = si4Var;
        this.b = njbVar;
        this.a = w64Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new oz(this, (byte) 0));
        }
    }
}
