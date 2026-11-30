package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
public final class f40 {
    public final AudioTrack a;
    public final wj6 b;
    public final Handler c;
    public d40 d;

    public f40(AudioTrack audioTrack, wj6 wj6Var) {
        this.a = audioTrack;
        this.b = wj6Var;
        Handler q = xec.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() {
            @Override
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final f40 f40Var = f40.this;
                if (f40Var.d == null) {
                    return;
                }
                rd0.a().execute(new Runnable() {
                    @Override
                    public final void run() {
                        f40.this.a(audioRouting);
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
            this.c.post(new z20(this, routedDevice, (byte) 3));
        }
    }

    public final void b() {
        d40 d40Var = this.d;
        d40Var.getClass();
        this.a.removeOnRoutingChangedListener(d40Var);
        this.d = null;
    }
}
