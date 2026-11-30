package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class k73 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public k73(DataSettingsActivity dataSettingsActivity, byte b) {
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
                    dataSettingsActivity.q0(r9 == true ? 1 : 0);
                    return;
                }
                return;
            default:
                a71.k0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                k73 k73Var = new k73(dataSettingsActivity2, (byte) 1);
                gl.e3(k73Var, 100L);
                a71.b0(new g7c(dataSettingsActivity2, k73Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
