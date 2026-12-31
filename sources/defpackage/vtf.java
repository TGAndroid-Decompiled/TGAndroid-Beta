package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;
public final class vtf implements te, OnSuccessListener, s9g {
    public final byte a;
    public final Object b;
    public final Object c;

    public vtf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        qe4.b("wear-auth: /token delivered to " + ((String) ((hm2) this.b).e));
        ((k61) this.c).setLoading(false);
        s5g.d = null;
        sy0 sy0Var = s5g.c;
        if (sy0Var != null) {
            sy0Var.dismiss();
            s5g.c = null;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Activity activity = (Activity) obj2;
                Intent intent = new Intent(activity, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile((File) obj));
                activity.startActivity(intent);
                return;
            case 1:
                bfVar.dismiss();
                c2g c2gVar = new c2g();
                c2gVar.r = !((Boolean) obj).booleanValue();
                ((j2g) obj2).presentFragment(c2gVar);
                return;
            case 2:
                ((psf) obj2).run();
                ((sy0) obj).dismiss();
                return;
            case 3:
                c cVar = (c) obj;
                t11 h = bfVar.h(i, true, true);
                h.d();
                g2g g2gVar = new g2g((j2g) obj2, h, (byte) 1);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new db1((Object) cVar, (Object) new i75(cVar, g2gVar, (byte) 1), true, false, (byte) 3));
                return;
            default:
                j4h.r((Activity) obj2, Uri.parse((String) obj), true, false);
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
