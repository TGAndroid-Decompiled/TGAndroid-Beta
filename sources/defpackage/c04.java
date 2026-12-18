package defpackage;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class c04 implements DialogInterface.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public c04(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                h04 h04Var = (h04) ((yk2) obj).c;
                if (i == 0) {
                    h04Var.e.remove(i2 - h04Var.n);
                    h04Var.l0();
                    g04 g04Var = h04Var.f;
                    if (g04Var != null) {
                        g04Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ((NotificationsSettingsActivity) obj).K0(i2, i);
                return;
            default:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                themeActivity.getClass();
                SharedPreferences.Editor edit = ep7.e1().edit();
                edit.putInt("sortContactsBy", i);
                edit.commit();
                f0 f0Var = themeActivity.a;
                if (f0Var != null) {
                    f0Var.g(i2);
                    return;
                }
                return;
        }
    }
}
