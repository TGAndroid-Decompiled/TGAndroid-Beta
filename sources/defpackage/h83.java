package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class h83 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public h83(DataSettingsActivity dataSettingsActivity, byte b) {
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
                l71.k0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                h83 h83Var = new h83(dataSettingsActivity2, (byte) 1);
                gl.e3(h83Var, 100L);
                l71.d0(new v9c(dataSettingsActivity2, h83Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
