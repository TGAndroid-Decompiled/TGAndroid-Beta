package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public final class o00 extends BroadcastReceiver {
    public final o84 a;
    public final smb b;
    public final pk4 c;

    public o00(pk4 pk4Var, smb smbVar, o84 o84Var) {
        this.c = pk4Var;
        this.b = smbVar;
        this.a = o84Var;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.e(new e00(this, (byte) 2));
        }
    }
}
