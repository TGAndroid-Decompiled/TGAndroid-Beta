package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class p00 extends BroadcastReceiver {
    public final q74 a;
    public final xjb b;
    public final bj4 c;

    public p00(bj4 bj4Var, xjb xjbVar, q74 q74Var) {
        this.c = bj4Var;
        this.b = xjbVar;
        this.a = q74Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new f00(this, (byte) 2));
        }
    }
}
