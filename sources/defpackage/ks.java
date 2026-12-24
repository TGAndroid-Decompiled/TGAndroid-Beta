package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import java.util.ArrayList;
public final class ks implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ks(x57 x57Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = x57Var;
        this.c = arrayList;
        this.b = i;
    }

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                ((TextView) this.c).setTypeface((Typeface) this.d, this.b);
                return;
            case 1:
                cv2 cv2Var = (cv2) this.d;
                int i2 = this.b;
                Object obj = ((v9) this.c).a;
                String str = (String) cv2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    z9 z9Var = (z9) cv2Var.e.get(str);
                    if (z9Var != null) {
                        u9 u9Var = z9Var.a;
                        if (cv2Var.d.remove(str)) {
                            u9Var.q(obj);
                            return;
                        }
                        return;
                    }
                    cv2Var.g.remove(str);
                    cv2Var.f.put(str, obj);
                    return;
                }
                return;
            case 2:
                ((cv2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((bj2) arrayList.get(i)).a.n(this.b);
                    i++;
                }
                cn.g3(new kt6(this, arrayList, (byte) 25));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((fi7) arrayList2.get(i)).W0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    ok4.I(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                DynamiteClearcutLogger.zza((DynamiteClearcutLogger) this.d).zza(this.b, (nue) this.c);
                return;
            default:
                h5e h5eVar = (h5e) this.c;
                n97 n97Var = (n97) this.d;
                int i3 = this.b;
                synchronized (h5eVar.d) {
                    h5eVar.U(n97Var, i3);
                }
                return;
        }
    }

    public ks(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public ks(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
