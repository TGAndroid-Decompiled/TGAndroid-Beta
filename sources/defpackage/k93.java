package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class k93 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public k93(DataSettingsActivity dataSettingsActivity, byte b) {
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
                i81.k0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                k93 k93Var = new k93(dataSettingsActivity2, (byte) 1);
                bm.g3(k93Var, 100L);
                i81.d0(new bdc(dataSettingsActivity2, k93Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
