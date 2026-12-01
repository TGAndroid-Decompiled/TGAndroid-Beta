package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class b00 extends BroadcastReceiver {
    public final t74 a;
    public final amb b;
    public final wj4 c;

    public b00(wj4 wj4Var, amb ambVar, t74 t74Var) {
        this.c = wj4Var;
        this.b = ambVar;
        this.a = t74Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new rz(this, (byte) 2));
        }
    }
}
