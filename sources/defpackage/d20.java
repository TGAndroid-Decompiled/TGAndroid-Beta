package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class d20 extends BroadcastReceiver {
    public final nd4 a;
    public final a1c b;
    public final mq4 c;

    public d20(mq4 mq4Var, a1c a1cVar, nd4 nd4Var) {
        this.c = mq4Var;
        this.b = a1cVar;
        this.a = nd4Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new f00(this, (byte) 5));
        }
    }
}
