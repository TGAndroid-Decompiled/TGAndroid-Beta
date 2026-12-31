package defpackage;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;
public final class mw3 implements DialogInterface.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public mw3(Object obj, int i, byte b) {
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
                rw3 rw3Var = (rw3) ((nw3) obj).c;
                if (i == 0) {
                    rw3Var.e.remove(i2 - rw3Var.n);
                    rw3Var.l0();
                    qw3 qw3Var = rw3Var.f;
                    if (qw3Var != null) {
                        qw3Var.a();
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
                SharedPreferences.Editor edit = gg7.g1().edit();
                edit.putInt("sortContactsBy", i);
                edit.commit();
                c0 c0Var = themeActivity.a;
                if (c0Var != null) {
                    c0Var.g(i2);
                    return;
                }
                return;
        }
    }
}
