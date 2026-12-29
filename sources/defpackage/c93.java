package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class c93 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public c93(DataSettingsActivity dataSettingsActivity, byte b) {
        this.a = b;
        this.b = dataSettingsActivity;
    }

    @Override
    public final void run() {
        ?? r9;
        byte b = this.a;
        DataSettingsActivity dataSettingsActivity = this.b;
        switch (b) {
            case 0:
                dataSettingsActivity.getMediaDataController().H(true);
                return;
            case 1:
                dataSettingsActivity.a0 = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.A0(r9 == true ? 1 : 0);
                    return;
                }
                return;
            default:
                t81.n0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                c93 c93Var = new c93(dataSettingsActivity2, (byte) 1);
                nm.i3(c93Var, 100L);
                t81.l0(new i3f(dataSettingsActivity2, c93Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
