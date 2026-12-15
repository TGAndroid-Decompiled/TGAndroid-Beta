package defpackage;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class mx3 implements DialogInterface.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public mx3(Object obj, int i, byte b) {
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
                rx3 rx3Var = (rx3) ((vj2) obj).c;
                if (i == 0) {
                    rx3Var.e.remove(i2 - rx3Var.n);
                    rx3Var.f0();
                    qx3 qx3Var = rx3Var.f;
                    if (qx3Var != null) {
                        qx3Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ((NotificationsSettingsActivity) obj).D0(i2, i);
                return;
            default:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                themeActivity.getClass();
                SharedPreferences.Editor edit = ij7.e1().edit();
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
