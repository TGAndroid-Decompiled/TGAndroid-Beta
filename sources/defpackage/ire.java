package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.w;
public final class ire implements ve, OnSuccessListener, x7f {
    public final byte a;
    public final Object b;
    public final Object c;

    public ire(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void o(df dfVar, int i) {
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
                dfVar.dismiss();
                yze yzeVar = new yze();
                yzeVar.r = !((Boolean) obj).booleanValue();
                ((f0f) obj2).presentFragment(yzeVar);
                return;
            case 2:
                ((lse) obj2).run();
                ((d01) obj).dismiss();
                return;
            case 3:
                c cVar = (c) obj;
                f31 h = dfVar.h(i, true, true);
                h.d();
                c0f c0fVar = new c0f((f0f) obj2, h, (byte) 1);
                c.V("disableBackupWithoutUpdatingPhrase");
                cVar.H0(new zc1((Object) cVar, (Object) new ee5(cVar, c0fVar, (byte) 2), true, false, (byte) 3));
                return;
            default:
                g31.r((Activity) obj2, Uri.parse((String) obj), true, false);
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Integer num = (Integer) obj;
        mk4.b("wear-auth: /token delivered to " + ((String) ((jq2) this.b).e));
        ((z71) this.c).setLoading(false);
        s3f.d = null;
        d01 d01Var = s3f.c;
        if (d01Var != null) {
            d01Var.dismiss();
            s3f.c = null;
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
