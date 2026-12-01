package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class pb7 implements lhc {
    public final byte a;
    public final fg7 b;

    public pb7(fg7 fg7Var, byte b) {
        this.a = b;
        this.b = fg7Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                gl.d3(new yb7(fg7Var, (TL_account.TL_webBrowserSettings) obj2, (byte) 1));
                return;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    fg7Var.e5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    return;
                }
                return;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    fg7Var.Y3(updates, false);
                }
                gl.d3(new ae7(fg7Var, (byte) 1));
                return;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    fg7Var.Y3(updates2, false);
                }
                gl.d3(new ae7(fg7Var, (byte) 0));
                return;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    fg7Var.e5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    return;
                }
                return;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (emojiGameInfo != null) {
                    fg7Var.m5 = emojiGameInfo;
                }
                ArrayList arrayList = fg7Var.l5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((shc) obj3).a(Boolean.valueOf(fg7Var.m5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                fg7Var.l5 = null;
                return;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (updates3 != null) {
                    fg7Var.Y3(updates3, false);
                    return;
                }
                return;
        }
    }
}
