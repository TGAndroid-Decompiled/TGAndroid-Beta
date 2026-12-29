package defpackage;

import android.media.VolumeProvider;
public final class fpf extends VolumeProvider {
    public final i24 a;

    public fpf(i24 i24Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = i24Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        i24 i24Var = this.a;
        ((n75) ((cl2) i24Var.f).d).a.post(new l75(i24Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        i24 i24Var = this.a;
        ((n75) ((cl2) i24Var.f).d).a.post(new l75(i24Var, i, (byte) 0));
    }
}
