package defpackage;

import android.media.VolumeProvider;
public final class rwc extends VolumeProvider {
    public final z04 a;

    public rwc(z04 z04Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = z04Var;
    }

    @Override
    public final void onAdjustVolume(int i) {
        z04 z04Var = this.a;
        ((e55) ((wo3) z04Var.f).d).a.post(new c55(z04Var, i, (byte) 1));
    }

    @Override
    public final void onSetVolumeTo(int i) {
        z04 z04Var = this.a;
        ((e55) ((wo3) z04Var.f).d).a.post(new c55(z04Var, i, (byte) 0));
    }
}
