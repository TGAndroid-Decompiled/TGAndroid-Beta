package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
public final class c50 {
    public final AudioTrack a;
    public final hf9 b;
    public final Handler c;
    public a50 d;

    public c50(AudioTrack audioTrack, hf9 hf9Var) {
        this.a = audioTrack;
        this.b = hf9Var;
        Handler q = gic.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() {
            @Override
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final c50 c50Var = c50.this;
                if (c50Var.d == null) {
                    return;
                }
                oe0.a().execute(new Runnable() {
                    @Override
                    public final void run() {
                        c50.this.a(audioRouting);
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
            this.c.post(new w30(this, routedDevice, (byte) 3));
        }
    }

    public final void b() {
        a50 a50Var = this.d;
        a50Var.getClass();
        this.a.removeOnRoutingChangedListener(a50Var);
        this.d = null;
    }
}
