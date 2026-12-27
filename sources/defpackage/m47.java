package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class m47 implements RequestDelegate {
    public final byte a;
    public final q57 b;
    public final byte c;

    public m47(q57 q57Var, int i, byte b) {
        this.a = b;
        this.b = q57Var;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ArrayList<TLRPC.Document> arrayList = null;
        switch (this.a) {
            case 0:
                q57 q57Var = this.b;
                Long[] lArr = q57Var.J0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b = this.c;
                lArr[b] = valueOf;
                if (tLObject instanceof TL_account.TL_emojiStatusesNotModified) {
                    q57Var.L0[b] = false;
                    return;
                } else if (tLObject instanceof TL_account.TL_emojiStatuses) {
                    TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) tLObject;
                    q57Var.H0[b] = tL_emojiStatuses.hash;
                    q57Var.I0[b] = tL_emojiStatuses.statuses;
                    q57Var.getMessagesStorage().a.b(new ck4(q57Var, b, tL_emojiStatuses, (byte) 7));
                    an.h3(new p27(q57Var, (byte) 2));
                    return;
                } else {
                    return;
                }
            case 1:
                if (tLObject instanceof enc) {
                    arrayList = ((enc) tLObject).gifs;
                }
                this.b.B1(this.c, arrayList, true, 0, true);
                return;
            default:
                byte b2 = this.c;
                if (b2 != 3 && b2 != 7) {
                    if (b2 == 2) {
                        if (tLObject instanceof wlc) {
                            arrayList = ((wlc) tLObject).stickers;
                        }
                    } else if (tLObject instanceof xmc) {
                        arrayList = ((xmc) tLObject).stickers;
                    }
                } else if (tLObject instanceof qnc) {
                    arrayList = ((qnc) tLObject).stickers;
                }
                this.b.B1(b2, arrayList, false, 0, true);
                return;
        }
    }
}
