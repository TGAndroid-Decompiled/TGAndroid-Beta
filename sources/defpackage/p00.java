package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class p00 extends BroadcastReceiver {
    public final o84 a;
    public final gob b;
    public final bl4 c;

    public p00(bl4 bl4Var, gob gobVar, o84 o84Var) {
        this.c = bl4Var;
        this.b = gobVar;
        this.a = o84Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new f00(this, (byte) 2));
        }
    }
}
