package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class j10 extends BroadcastReceiver {
    public final y74 a;
    public final zjb b;
    public final gk4 c;

    public j10(gk4 gk4Var, zjb zjbVar, y74 y74Var) {
        this.c = gk4Var;
        this.b = zjbVar;
        this.a = y74Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new mz(this, (byte) 5));
        }
    }
}
