package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class ria implements Runnable {
    public final byte a;
    public final tia b;
    public final Integer c;

    public ria(tia tiaVar, Integer num, byte b) {
        this.a = b;
        this.b = tiaVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tia tiaVar = this.b;
        switch (b) {
            case 0:
                tiaVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        tiaVar.T.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    mha mhaVar = (mha) tiaVar;
                    xia xiaVar = mhaVar.W.e;
                    List list = xia.e2;
                    xiaVar.j();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = mhaVar.U;
                    long j = ((gia) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    xiaVar.n(view, Long.valueOf(j), ((gia) mhaVar.U).e.document, mhaVar.V, num);
                    if (mhaVar.V == null) {
                        i57.e0(xiaVar.c0).G1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
