package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class cv0 implements ss7, th0, jz0 {
    public static void l(int i, long j) {
        qlb qlbVar;
        t8d c2 = gg7.w1(i).c2(j);
        if (c2 != null && (qlbVar = c2.bot_info) != null) {
            String str = qlbVar.privacy_policy_url;
            if (str == null && str == null) {
                ArrayList<nlb> arrayList = qlbVar.commands;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        nlb nlbVar = arrayList.get(i2);
                        i2++;
                        if ("privacy".equals(nlbVar.command)) {
                            break;
                        }
                    } else {
                        str = rf6.M0(2131753053, null);
                        break;
                    }
                }
            }
            if (str != null) {
                j4h.u(a.b, str);
                return;
            }
            e T = LaunchActivity.T();
            if (T == null) {
                return;
            }
            if (!(T instanceof wu1) || ((wu1) T).a() != j) {
                T.presentFragment(wu1.ra(j));
            }
            pm.i3(new vn0(i, j, (byte) 1), 150L);
        }
    }
}
