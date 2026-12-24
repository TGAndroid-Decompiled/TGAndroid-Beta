package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class bv0 implements tw7, jh0, iz0 {
    public static void l(int i, long j) {
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull a2 = pk7.u1(i).a2(j);
        if (a2 != null && (botInfo = a2.bot_info) != null) {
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
                        str = wi6.M0(2131753085, null);
                        break;
                    }
                }
            }
            if (str != null) {
                s11.u(a.b, str);
                return;
            }
            e T = LaunchActivity.T();
            if (T == null) {
                return;
            }
            if (!(T instanceof zv1) || ((zv1) T).a() != j) {
                T.presentFragment(zv1.fa(j));
            }
            bm.h3(new in0(i, j, (byte) 1), 150L);
        }
    }
}
