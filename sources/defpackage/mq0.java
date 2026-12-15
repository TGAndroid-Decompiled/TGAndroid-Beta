package defpackage;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class mq0 extends zf9 {
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    public final void E(ro6 ro6Var) {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        for (int i = 0; i < ro6Var.m(); i++) {
            TL_bots.BotInfo botInfo = (TL_bots.BotInfo) ro6Var.n(i);
            for (int i2 = 0; i2 < botInfo.commands.size(); i2++) {
                TLRPC.BotCommand botCommand = botInfo.commands.get(i2);
                if (botCommand != null && botCommand.command != null) {
                    arrayList.add("/" + botCommand.command);
                    arrayList2.add(botCommand.description);
                    arrayList3.add(Boolean.valueOf(botCommand.ephemeral));
                }
            }
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        lq0 lq0Var = (lq0) bh9Var.a;
        String str = (String) this.c.get(i);
        if (((Boolean) this.e.get(i)).booleanValue()) {
            ip2 ip2Var = new ip2(2131231950, 0);
            ip2Var.a(vxb.u6);
            ip2Var.n = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) " *");
            spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            lq0Var.a.setText(spannableStringBuilder);
        } else {
            lq0Var.a.setText(str);
        }
        lq0Var.b.setText((CharSequence) this.d.get(i));
        lq0Var.c = str;
    }
}
