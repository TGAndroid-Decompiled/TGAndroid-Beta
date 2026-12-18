package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import j$.util.Objects;
public final class s10 {
    public final byte a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final e10 d;
    public final boolean e;
    public final Object f;

    public s10(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, e10 e10Var, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = e10Var;
        this.e = z;
        if (Build.VERSION.SDK_INT < 26) {
            this.b = new r10(onAudioFocusChangeListener, handler);
            this.f = null;
            return;
        }
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(e10Var.b()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof s10) {
                s10 s10Var = (s10) obj;
                if (this.a == s10Var.a && this.e == s10Var.e && Objects.equals(this.b, s10Var.b) && this.c.equals(s10Var.c) && Objects.equals(this.d, s10Var.d)) {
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
