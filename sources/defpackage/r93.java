package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class r93 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public r93(DataSettingsActivity dataSettingsActivity, byte b) {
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
                dataSettingsActivity.X = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.t0(r9 == true ? 1 : 0);
                    return;
                }
                return;
            default:
                i81.k0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                r93 r93Var = new r93(dataSettingsActivity2, (byte) 1);
                bm.h3(r93Var, 100L);
                i81.d0(new ohc(dataSettingsActivity2, r93Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
