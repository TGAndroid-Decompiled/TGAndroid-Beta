package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class f20 extends BroadcastReceiver {
    public final sd4 a;
    public final a0c b;
    public final tq4 c;

    public f20(tq4 tq4Var, a0c a0cVar, sd4 sd4Var) {
        this.c = tq4Var;
        this.b = a0cVar;
        this.a = sd4Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new h00(this, (byte) 5));
        }
    }
}
