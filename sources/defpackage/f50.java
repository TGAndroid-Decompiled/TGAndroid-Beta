package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
public final class f50 {
    public final AudioTrack a;
    public final rk6 b;
    public final Handler c;
    public d50 d;

    public f50(AudioTrack audioTrack, rk6 rk6Var) {
        this.a = audioTrack;
        this.b = rk6Var;
        Handler q = ifc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() {
            @Override
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final f50 f50Var = f50.this;
                if (f50Var.d == null) {
                    return;
                }
                re0.a().execute(new Runnable() {
                    @Override
                    public final void run() {
                        f50.this.a(audioRouting);
                    }
                });
            }
        };
        this.d = r0;
        audioTrack.addOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) r0, q);
    }

    public final void a(AudioRouting audioRouting) {
        AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        if (routedDevice != null) {
            this.c.post(new x30(this, routedDevice, (byte) 4));
        }
    }

    public final void b() {
        d50 d50Var = this.d;
        d50Var.getClass();
        this.a.removeOnRoutingChangedListener(d50Var);
        this.d = null;
    }
}
