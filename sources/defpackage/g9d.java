package defpackage;

import android.media.VolumeProvider;
public final class g9d extends VolumeProvider {
    public final k44 a;

    public g9d(k44 k44Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = k44Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        k44 k44Var = this.a;
        ((la5) ((re3) k44Var.f).d).a.post(new ja5(k44Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        k44 k44Var = this.a;
        ((la5) ((re3) k44Var.f).d).a.post(new ja5(k44Var, i, (byte) 0));
    }
}
