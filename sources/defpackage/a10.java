package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class a10 extends BroadcastReceiver {
    public final j94 a;
    public final ktb b;
    public final sl4 c;

    public a10(sl4 sl4Var, ktb ktbVar, j94 j94Var) {
        this.c = sl4Var;
        this.b = ktbVar;
        this.a = j94Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new vz(this, (byte) 3));
        }
    }
}
