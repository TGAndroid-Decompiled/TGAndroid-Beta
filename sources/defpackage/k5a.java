package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLObject;
public final class k5a implements Runnable {
    public final byte a;
    public final m5a b;
    public final Integer c;

    public k5a(m5a m5aVar, Integer num, byte b) {
        this.a = b;
        this.b = m5aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m5a m5aVar = this.b;
        switch (b) {
            case 0:
                m5aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        m5aVar.T.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    f4a f4aVar = (f4a) m5aVar;
                    q5a q5aVar = f4aVar.W.e;
                    List list = q5a.e2;
                    q5aVar.j();
                    ?? tLObject = new TLObject();
                    View view = f4aVar.U;
                    long j = ((z4a) view).e.documentId;
                    tLObject.document_id = j;
                    q5aVar.n(view, Long.valueOf(j), ((z4a) f4aVar.U).e.document, f4aVar.V, num);
                    if (f4aVar.V == null) {
                        cw6.e0(q5aVar.c0).G1(tLObject);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
