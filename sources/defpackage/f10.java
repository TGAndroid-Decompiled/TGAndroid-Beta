package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class f10 extends BroadcastReceiver {
    public final pc4 a;
    public final fzb b;
    public final pp4 c;

    public f10(pp4 pp4Var, fzb fzbVar, pc4 pc4Var) {
        this.c = pp4Var;
        this.b = fzbVar;
        this.a = pc4Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new a00(this, (byte) 3));
        }
    }
}
