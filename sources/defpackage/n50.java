package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
public final class n50 {
    public final AudioTrack a;
    public final oo6 b;
    public final Handler c;
    public l50 d;

    public n50(AudioTrack audioTrack, oo6 oo6Var) {
        this.a = audioTrack;
        this.b = oo6Var;
        Handler q = wkc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() {
            @Override
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final n50 n50Var = n50.this;
                if (n50Var.d == null) {
                    return;
                }
                ze0.a().execute(new Runnable() {
                    @Override
                    public final void run() {
                        n50.this.a(audioRouting);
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
            this.c.post(new f40(this, routedDevice, (byte) 4));
        }
    }

    public final void b() {
        l50 l50Var = this.d;
        l50Var.getClass();
        this.a.removeOnRoutingChangedListener(l50Var);
        this.d = null;
    }
}
