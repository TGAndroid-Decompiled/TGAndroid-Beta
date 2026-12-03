package defpackage;

import android.media.VolumeProvider;
public final class juc extends VolumeProvider {
    public final r04 a;

    public juc(r04 r04Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = r04Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        r04 r04Var = this.a;
        ((j35) ((no3) r04Var.f).d).a.post(new h35(r04Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        r04 r04Var = this.a;
        ((j35) ((no3) r04Var.f).d).a.post(new h35(r04Var, i, (byte) 0));
    }
}
