package defpackage;

import org.telegram.ui.DataSettingsActivity;
public final class a93 implements Runnable {
    public final byte a;
    public final DataSettingsActivity b;

    public a93(DataSettingsActivity dataSettingsActivity, byte b) {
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
                y71.k0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                a93 a93Var = new a93(dataSettingsActivity2, (byte) 1);
                pl.f3(a93Var, 100L);
                y71.d0(new bcc(dataSettingsActivity2, a93Var, System.currentTimeMillis(), (byte) 1));
                return;
        }
    }
}
