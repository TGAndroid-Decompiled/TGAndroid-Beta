package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import j$.util.Objects;
public final class s20 {
    public final byte a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final e20 d;
    public final boolean e;
    public final Object f;

    public s20(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, e20 e20Var, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = e20Var;
        this.e = z;
        if (Build.VERSION.SDK_INT < 26) {
            this.b = new r20(onAudioFocusChangeListener, handler);
            this.f = null;
            return;
        }
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(e20Var.b()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof s20) {
                s20 s20Var = (s20) obj;
                if (this.a == s20Var.a && this.e == s20Var.e && Objects.equals(this.b, s20Var.b) && this.c.equals(s20Var.c) && Objects.equals(this.d, s20Var.d)) {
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
