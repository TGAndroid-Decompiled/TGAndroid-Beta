package defpackage;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;
public final class dy3 implements DialogInterface.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public dy3(Object obj, int i, byte b) {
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
                iy3 iy3Var = (iy3) ((ey3) obj).c;
                if (i == 0) {
                    iy3Var.e.remove(i2 - iy3Var.n);
                    iy3Var.m0();
                    hy3 hy3Var = iy3Var.f;
                    if (hy3Var != null) {
                        hy3Var.a();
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
                SharedPreferences.Editor edit = mk7.g1().edit();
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
