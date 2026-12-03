package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import j$.util.Objects;
public final class e10 {
    public final byte a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final o00 d;
    public final boolean e;
    public final Object f;

    public e10(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, o00 o00Var, boolean z, boolean z2) {
        this.a = i;
        this.c = handler;
        this.d = o00Var;
        this.e = z;
        if (Build.VERSION.SDK_INT < 26) {
            this.b = new d10(onAudioFocusChangeListener, handler);
            this.f = null;
            return;
        }
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(o00Var.b()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z2).build();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e10) {
                e10 e10Var = (e10) obj;
                if (this.a == e10Var.a && this.e == e10Var.e && Objects.equals(this.b, e10Var.b) && this.c.equals(e10Var.c) && Objects.equals(this.d, e10Var.d)) {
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
