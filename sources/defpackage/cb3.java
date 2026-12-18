package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class cb3 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public cb3(DataSettingsActivity dataSettingsActivity, byte b) {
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
                dataSettingsActivity.getMediaDataController().G(true);
                return;
            case 1:
                dataSettingsActivity.a0 = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.A0(r9 == true ? 1 : 0);
                    return;
                }
                return;
            default:
                c91.n0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                cb3 cb3Var = new cb3(dataSettingsActivity2, (byte) 1);
                cm.g3(cb3Var, 100L);
                c91.k0(new pnc(dataSettingsActivity2, cb3Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
