package defpackage;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class j14 implements DialogInterface.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public j14(Object obj, int i, byte b) {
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
                o14 o14Var = (o14) ((ab7) obj).c;
                if (i == 0) {
                    o14Var.e.remove(i2 - o14Var.n);
                    o14Var.l0();
                    n14 n14Var = o14Var.f;
                    if (n14Var != null) {
                        n14Var.a();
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
                SharedPreferences.Editor edit = pq7.f1().edit();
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
