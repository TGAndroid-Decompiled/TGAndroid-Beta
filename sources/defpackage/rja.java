package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class rja implements Runnable {
    public final byte a;
    public final tja b;
    public final Integer c;

    public rja(tja tjaVar, Integer num, byte b) {
        this.a = b;
        this.b = tjaVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tja tjaVar = this.b;
        switch (b) {
            case 0:
                tjaVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        tjaVar.T.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    nia niaVar = (nia) tjaVar;
                    xja xjaVar = niaVar.W.e;
                    List list = xja.e2;
                    xjaVar.j();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = niaVar.U;
                    long j = ((hja) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    xjaVar.n(view, Long.valueOf(j), ((hja) niaVar.U).e.document, niaVar.V, num);
                    if (niaVar.V == null) {
                        x57.e0(xjaVar.c0).G1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
