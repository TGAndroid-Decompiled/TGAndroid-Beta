package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class j83 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public j83(DataSettingsActivity dataSettingsActivity, byte b) {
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
                dataSettingsActivity.X = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.s0(r9 == true ? 1 : 0);
                    return;
                }
                return;
            default:
                z71.k0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                j83 j83Var = new j83(dataSettingsActivity2, (byte) 1);
                hm.d3(j83Var, 100L);
                z71.d0(new q7c(dataSettingsActivity2, j83Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
