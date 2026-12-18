package defpackage;

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;
public final class fed implements wd, OnSuccessListener, cmd {
    public final byte a;
    public final Object b;
    public final Object c;

    public fed(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        pj4.b("wear-auth: /token delivered to " + ((String) ((pp2) this.b).e));
        ((f71) this.c).setLoading(false);
        xhd.d = null;
        jz0 jz0Var = xhd.c;
        if (jz0Var != null) {
            jz0Var.dismiss();
            xhd.c = null;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((mad) obj2).run();
                ((jz0) obj).dismiss();
                return;
            case 1:
                c cVar = (c) obj;
                k21 h = eeVar.h(i, true, true);
                h.d();
                ged gedVar = new ged((jed) obj2, h, (byte) 1);
                c.S("disableBackupWithoutUpdatingPhrase");
                cVar.E0(new gc1((Object) cVar, (Object) new cd5(cVar, gedVar, (byte) 0), true, false, (byte) 3));
                return;
            default:
                l21.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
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
}
