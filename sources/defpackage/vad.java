package defpackage;

import android.app.Activity;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import org.telegram.utils.twidget.w;
public final class vad implements OnSuccessListener, vd, bfd {
    public final Object a;
    public final Object b;

    public vad(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        zf4.b("wear-auth: /token delivered to " + ((String) ((ko2) this.a).e));
        ((l61) this.b).setLoading(false);
        xad.d = null;
        ry0 ry0Var = xad.c;
        if (ry0Var != null) {
            ry0Var.dismiss();
            xad.c = null;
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

    @Override
    public final void u(de deVar, int i) {
        s11.r((Activity) this.a, Uri.parse((String) this.b), true, false);
    }
}
