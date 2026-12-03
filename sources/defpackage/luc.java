package defpackage;

import android.media.VolumeProvider;
public final class luc extends VolumeProvider {
    public final s04 a;

    public luc(s04 s04Var, int i, int i2, int i3) {
        super(i, i2, i3);
        this.a = s04Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        s04 s04Var = this.a;
        ((l35) ((oo3) s04Var.f).d).a.post(new j35(s04Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        s04 s04Var = this.a;
        ((l35) ((oo3) s04Var.f).d).a.post(new j35(s04Var, i, (byte) 0));
    }
}
