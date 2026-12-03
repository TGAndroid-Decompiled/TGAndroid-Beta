package defpackage;

import android.content.Intent;
import org.telegram.ui.ThemeActivity;
public final class fub implements wb9, md {
    public final byte a;
    public final ThemeActivity b;

    public fub(ThemeActivity themeActivity, byte b) {
        this.a = b;
        this.b = themeActivity;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        ThemeActivity themeActivity = this.b;
        switch (b) {
            case 1:
                qj.T(themeActivity, 0, null, null);
                return;
            default:
                if (themeActivity.getParentActivity() != null) {
                    try {
                        themeActivity.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final int run() {
        return this.b.A0();
    }
}
