package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class b93 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public b93(DataSettingsActivity dataSettingsActivity, byte b) {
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
                s81.n0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                b93 b93Var = new b93(dataSettingsActivity2, (byte) 1);
                nm.i3(b93Var, 100L);
                s81.l0(new wze(dataSettingsActivity2, b93Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
