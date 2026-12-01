package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class b00 extends BroadcastReceiver {
    public final u74 a;
    public final zlb b;
    public final wj4 c;

    public b00(wj4 wj4Var, zlb zlbVar, u74 u74Var) {
        this.c = wj4Var;
        this.b = zlbVar;
        this.a = u74Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new rz(this, (byte) 2));
        }
    }
}
