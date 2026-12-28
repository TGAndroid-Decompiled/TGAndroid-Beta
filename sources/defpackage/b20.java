package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import j$.util.Objects;
public final class b20 {
    public final byte a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final n10 d;
    public final boolean e;
    public final Object f;

    public b20(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, n10 n10Var, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = n10Var;
        this.e = z;
        if (Build.VERSION.SDK_INT < 26) {
            this.b = new a20(onAudioFocusChangeListener, handler);
            this.f = null;
            return;
        }
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(n10Var.b()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b20) {
                b20 b20Var = (b20) obj;
                if (this.a == b20Var.a && this.e == b20Var.e && Objects.equals(this.b, b20Var.b) && this.c.equals(b20Var.c) && Objects.equals(this.d, b20Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e));
    }
}
