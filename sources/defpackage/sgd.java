package defpackage;

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;
public final class sgd implements we, OnSuccessListener, qod {
    public final byte a;
    public final Object b;
    public final Object c;

    public sgd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        tk4.b("wear-auth: /token delivered to " + ((String) ((rq2) this.b).e));
        ((f81) this.c).setLoading(false);
        lkd.d = null;
        i01 i01Var = lkd.c;
        if (i01Var != null) {
            i01Var.dismiss();
            lkd.c = null;
        }
    }

    @Override
    public final Object run() {
        w wVar = (w) this.b;
        byte[] bArr = (byte[]) this.c;
        synchronized (wVar) {
            if (bArr != null) {
                if (wVar.d.size() + bArr.length <= 16777216) {
                    wVar.d.write(bArr, 0, bArr.length);
                }
            }
            wVar.d.reset();
            throw new IllegalStateException("Widget engine: argument too large");
        }
        return null;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((a9d) obj2).run();
                ((i01) obj).dismiss();
                return;
            case 1:
                c cVar = (c) obj;
                l31 h = efVar.h(i, true, true);
                h.d();
                tgd tgdVar = new tgd((wgd) obj2, h, (byte) 1);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new fd1((Object) cVar, (Object) new je5(cVar, tgdVar, (byte) 2), true, false, (byte) 3));
                return;
            default:
                m31.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
    }
}
