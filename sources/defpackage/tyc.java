package defpackage;

import android.media.VolumeProvider;
public final class tyc extends VolumeProvider {
    public final o14 a;

    public tyc(o14 o14Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = o14Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        o14 o14Var = this.a;
        ((v55) ((lp3) o14Var.f).d).a.post(new t55(o14Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        o14 o14Var = this.a;
        ((v55) ((lp3) o14Var.f).d).a.post(new t55(o14Var, i, (byte) 0));
    }
}
