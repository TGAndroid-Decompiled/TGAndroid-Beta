package defpackage;

import android.media.VolumeProvider;
public final class kyc extends VolumeProvider {
    public final m14 a;

    public kyc(m14 m14Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = m14Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        m14 m14Var = this.a;
        ((t55) ((jp3) m14Var.f).d).a.post(new r55(m14Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        m14 m14Var = this.a;
        ((t55) ((jp3) m14Var.f).d).a.post(new r55(m14Var, i, (byte) 0));
    }
}
