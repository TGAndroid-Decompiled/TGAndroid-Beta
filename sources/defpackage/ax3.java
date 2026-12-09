package defpackage;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class ax3 implements DialogInterface.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public ax3(Object obj, int i, byte b) {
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
                fx3 fx3Var = (fx3) ((jj2) obj).c;
                if (i == 0) {
                    fx3Var.e.remove(i2 - fx3Var.n);
                    fx3Var.e0();
                    ex3 ex3Var = fx3Var.f;
                    if (ex3Var != null) {
                        ex3Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ((NotificationsSettingsActivity) obj).C0(i2, i);
                return;
            default:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                themeActivity.getClass();
                SharedPreferences.Editor edit = xi7.e1().edit();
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
