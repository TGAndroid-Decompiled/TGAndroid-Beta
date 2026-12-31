package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class n73 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public n73(DataSettingsActivity dataSettingsActivity, byte b) {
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
                    dataSettingsActivity.z0(r9 == true ? 1 : 0);
                    return;
                }
                return;
            default:
                h81.n0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                n73 n73Var = new n73(dataSettingsActivity2, (byte) 1);
                pm.i3(n73Var, 100L);
                h81.k0(new qbf(dataSettingsActivity2, n73Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
