package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class u00 extends BroadcastReceiver {
    public final s84 a;
    public final oob b;
    public final dl4 c;

    public u00(dl4 dl4Var, oob oobVar, s84 s84Var) {
        this.c = dl4Var;
        this.b = oobVar;
        this.a = s84Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new k00(this, (byte) 2));
        }
    }
}
