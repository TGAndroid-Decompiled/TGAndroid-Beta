package defpackage;

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;
public final class jfd implements we, OnSuccessListener, ind {
    public final byte a;
    public final Object b;
    public final Object c;

    public jfd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        rk4.b("wear-auth: /token delivered to " + ((String) ((pq2) this.b).e));
        ((d81) this.c).setLoading(false);
        cjd.d = null;
        h01 h01Var = cjd.c;
        if (h01Var != null) {
            h01Var.dismiss();
            cjd.c = null;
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
                efVar.dismiss();
                hfd hfdVar = new hfd();
                hfdVar.r = !((Boolean) obj).booleanValue();
                ((pfd) obj2).presentFragment(hfdVar);
                return;
            case 1:
                ((l9d) obj2).run();
                ((h01) obj).dismiss();
                return;
            case 2:
                c cVar = (c) obj;
                j31 h = efVar.h(i, true, true);
                h.d();
                mfd mfdVar = new mfd((pfd) obj2, h, (byte) 1);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new dd1((Object) cVar, (Object) new fe5(cVar, mfdVar, (byte) 2), true, false, (byte) 3));
                return;
            default:
                k31.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
    }
}
