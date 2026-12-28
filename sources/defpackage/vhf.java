package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;
public final class vhf implements re, OnSuccessListener, hyf {
    public final byte a;
    public final Object b;
    public final Object c;

    public vhf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        tg4.b("wear-auth: /token delivered to " + ((String) ((un2) this.b).e));
        ((v61) this.c).setLoading(false);
        cuf.d = null;
        dz0 dz0Var = cuf.c;
        if (dz0Var != null) {
            dz0Var.dismiss();
            cuf.c = null;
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
    public final void u(ze zeVar, int i) {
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
                zeVar.dismiss();
                lqf lqfVar = new lqf();
                lqfVar.r = !((Boolean) obj).booleanValue();
                ((sqf) obj2).presentFragment(lqfVar);
                return;
            case 2:
                ((qkf) obj2).run();
                ((dz0) obj).dismiss();
                return;
            case 3:
                c cVar = (c) obj;
                d21 h = zeVar.h(i, true, true);
                h.d();
                pqf pqfVar = new pqf((sqf) obj2, h, (byte) 1);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new rb1((Object) cVar, (Object) new aa5(cVar, pqfVar, (byte) 2), true, false, (byte) 3));
                return;
            default:
                e21.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
    }
}
