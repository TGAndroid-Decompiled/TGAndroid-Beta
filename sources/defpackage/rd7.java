package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class rd7 implements qkc {
    public final byte a;
    public final li7 b;

    public rd7(li7 li7Var, byte b) {
        this.a = b;
        this.b = li7Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                am.f3(new ce7(li7Var, (TL_account.TL_webBrowserSettings) obj2, (byte) 1));
                return;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    li7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    return;
                }
                return;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    li7Var.Z3(updates, false);
                }
                am.f3(new xd7(li7Var, (byte) 29));
                return;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    li7Var.Z3(updates2, false);
                }
                am.f3(new xf7(li7Var, (byte) 2));
                return;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    li7Var.f5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    return;
                }
                return;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (emojiGameInfo != null) {
                    li7Var.q5 = emojiGameInfo;
                }
                ArrayList arrayList = li7Var.p5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((xkc) obj3).a(Boolean.valueOf(li7Var.q5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                li7Var.p5 = null;
                return;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (updates3 != null) {
                    li7Var.Z3(updates3, false);
                    return;
                }
                return;
        }
    }
}
