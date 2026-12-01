package defpackage;

import android.media.VolumeProvider;
public final class ntc extends VolumeProvider {
    public final xz3 a;

    public ntc(xz3 xz3Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = xz3Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        xz3 xz3Var = this.a;
        ((q25) ((vn3) xz3Var.f).d).a.post(new o25(xz3Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        xz3 xz3Var = this.a;
        ((q25) ((vn3) xz3Var.f).d).a.post(new o25(xz3Var, i, (byte) 0));
    }
}
