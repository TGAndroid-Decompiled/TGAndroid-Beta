package defpackage;

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.utils.twidget.w;
public final class m7d implements OnSuccessListener, vd, rbd {
    public final Object a;
    public final Object b;

    public m7d(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override
    public final void o(de deVar, int i) {
        v11.r((Activity) this.a, Uri.parse((String) this.b), true, false);
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        cg4.b("wear-auth: /token delivered to " + ((String) ((mo2) this.a).e));
        ((o61) this.b).setLoading(false);
        o7d.d = null;
        vy0 vy0Var = o7d.c;
        if (vy0Var != null) {
            vy0Var.dismiss();
            o7d.c = null;
        }
    }

    @Override
    public final Object run() {
        w wVar = (w) this.a;
        byte[] bArr = (byte[]) this.b;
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
