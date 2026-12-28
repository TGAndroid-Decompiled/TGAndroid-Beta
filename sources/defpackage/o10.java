package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class o10 extends BroadcastReceiver {
    public final y94 a;
    public final cpb b;
    public final sm4 c;

    public o10(sm4 sm4Var, cpb cpbVar, y94 y94Var) {
        this.c = sm4Var;
        this.b = cpbVar;
        this.a = y94Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new qz(this, (byte) 5));
        }
    }
}
