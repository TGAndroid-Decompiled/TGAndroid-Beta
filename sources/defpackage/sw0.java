package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class sw0 implements f38, vi0, a11 {
    public static void l(int i, long j) {
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull b2 = pq7.v1(i).b2(j);
        if (b2 != null && (botInfo = b2.bot_info) != null) {
            String str = botInfo.privacy_policy_url;
            if (str == null && str == null) {
                ArrayList<TLRPC.BotCommand> arrayList = botInfo.commands;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        TLRPC.BotCommand botCommand = arrayList.get(i2);
                        i2++;
                        if ("privacy".equals(botCommand.command)) {
                            break;
                        }
                    } else {
                        str = xo6.M0(2131753053, null);
                        break;
                    }
                }
            }
            if (str != null) {
                m31.u(a.b, str);
                return;
            }
            e T = LaunchActivity.T();
            if (T == null) {
                return;
            }
            if (!(T instanceof yx1) || ((yx1) T).a() != j) {
                T.presentFragment(yx1.na(j));
            }
            cn.h3(new bp0(i, j, (byte) 1), 150L);
        }
    }
}
