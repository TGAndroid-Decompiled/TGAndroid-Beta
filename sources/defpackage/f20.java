package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class f20 extends BroadcastReceiver {
    public final ud4 a;
    public final h1c b;
    public final vq4 c;

    public f20(vq4 vq4Var, h1c h1cVar, ud4 ud4Var) {
        this.c = vq4Var;
        this.b = h1cVar;
        this.a = ud4Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new h00(this, (byte) 5));
        }
    }
}
