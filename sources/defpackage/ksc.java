package defpackage;

import android.media.VolumeProvider;
public final class ksc extends VolumeProvider {
    public final az3 a;

    public ksc(az3 az3Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = az3Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        az3 az3Var = this.a;
        ((s15) ((cn3) az3Var.f).d).a.post(new q15(az3Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        az3 az3Var = this.a;
        ((s15) ((cn3) az3Var.f).d).a.post(new q15(az3Var, i, (byte) 0));
    }
}
