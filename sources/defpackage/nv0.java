package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class nv0 implements uv7, zh0, uz0 {
    public static void l(int i, long j) {
        oqb oqbVar;
        rzc c2 = gj7.w1(i).c2(j);
        if (c2 != null && (oqbVar = c2.bot_info) != null) {
            String str = oqbVar.privacy_policy_url;
            if (str == null && str == null) {
                ArrayList<lqb> arrayList = oqbVar.commands;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        lqb lqbVar = arrayList.get(i2);
                        i2++;
                        if ("privacy".equals(lqbVar.command)) {
                            break;
                        }
                    } else {
                        str = ki6.M0(2131753053, null);
                        break;
                    }
                }
            }
            if (str != null) {
                e21.u(a.b, str);
                return;
            }
            e T = LaunchActivity.T();
            if (T == null) {
                return;
            }
            if (!(T instanceof yv1) || ((yv1) T).a() != j) {
                T.presentFragment(yv1.ra(j));
            }
            nm.i3(new bo0(i, j, (byte) 1), 150L);
        }
    }
}
