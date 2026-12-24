package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class gc3 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public gc3(DataSettingsActivity dataSettingsActivity, byte b) {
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
                da1.n0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                gc3 gc3Var = new gc3(dataSettingsActivity2, (byte) 1);
                cn.h3(gc3Var, 100L);
                da1.k0(new vpc(dataSettingsActivity2, gc3Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
