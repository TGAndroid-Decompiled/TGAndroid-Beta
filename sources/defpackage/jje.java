package defpackage;

import android.content.Intent;
import org.telegram.ui.ThemeActivity;
public final class jje implements ve9, re {
    public final byte a;
    public final ThemeActivity b;

    public jje(ThemeActivity themeActivity, byte b) {
        this.a = b;
        this.b = themeActivity;
    }

    @Override
    public final int run() {
        return this.b.I0();
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ThemeActivity themeActivity = this.b;
        switch (b) {
            case 1:
                qk.T(themeActivity, 0, null, null);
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
}
