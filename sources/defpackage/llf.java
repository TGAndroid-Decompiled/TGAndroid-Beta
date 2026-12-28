package defpackage;

import android.media.VolumeProvider;
public final class llf extends VolumeProvider {
    public final h24 a;

    public llf(h24 h24Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = h24Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        h24 h24Var = this.a;
        ((m75) ((bl2) h24Var.f).d).a.post(new k75(h24Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        h24 h24Var = this.a;
        ((m75) ((bl2) h24Var.f).d).a.post(new k75(h24Var, i, (byte) 0));
    }
}
