package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
public final class o50 {
    public final AudioTrack a;
    public final aj9 b;
    public final Handler c;
    public m50 d;

    public o50(AudioTrack audioTrack, aj9 aj9Var) {
        this.a = audioTrack;
        this.b = aj9Var;
        Handler q = smc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() {
            @Override
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final o50 o50Var = o50.this;
                if (o50Var.d == null) {
                    return;
                }
                af0.a().execute(new Runnable() {
                    @Override
                    public final void run() {
                        o50.this.a(audioRouting);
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
            this.c.post(new d40(this, routedDevice, (byte) 4));
        }
    }

    public final void b() {
        m50 m50Var = this.d;
        m50Var.getClass();
        this.a.removeOnRoutingChangedListener(m50Var);
        this.d = null;
    }
}
