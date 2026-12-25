package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class f47 implements RequestDelegate {
    public final byte a;
    public final i57 b;
    public final byte c;

    public f47(i57 i57Var, int i, byte b) {
        this.a = b;
        this.b = i57Var;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ArrayList<TLRPC.Document> arrayList = null;
        switch (this.a) {
            case 0:
                i57 i57Var = this.b;
                Long[] lArr = i57Var.J0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b = this.c;
                lArr[b] = valueOf;
                if (tLObject instanceof TL_account.TL_emojiStatusesNotModified) {
                    i57Var.L0[b] = false;
                    return;
                } else if (tLObject instanceof TL_account.TL_emojiStatuses) {
                    TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) tLObject;
                    i57Var.H0[b] = tL_emojiStatuses.hash;
                    i57Var.I0[b] = tL_emojiStatuses.statuses;
                    i57Var.getMessagesStorage().a.b(new hk4(i57Var, b, tL_emojiStatuses, (byte) 7));
                    cn.g3(new i27(i57Var, (byte) 2));
                    return;
                } else {
                    return;
                }
            case 1:
                if (tLObject instanceof TLRPC.TL_messages_savedGifs) {
                    arrayList = ((TLRPC.TL_messages_savedGifs) tLObject).gifs;
                }
                this.b.B1(this.c, arrayList, true, 0, true);
                return;
            default:
                byte b2 = this.c;
                if (b2 != 3 && b2 != 7) {
                    if (b2 == 2) {
                        if (tLObject instanceof TLRPC.TL_messages_favedStickers) {
                            arrayList = ((TLRPC.TL_messages_favedStickers) tLObject).stickers;
                        }
                    } else if (tLObject instanceof TLRPC.TL_messages_recentStickers) {
                        arrayList = ((TLRPC.TL_messages_recentStickers) tLObject).stickers;
                    }
                } else if (tLObject instanceof TLRPC.TL_messages_stickers) {
                    arrayList = ((TLRPC.TL_messages_stickers) tLObject).stickers;
                }
                this.b.B1(b2, arrayList, false, 0, true);
                return;
        }
    }
}
