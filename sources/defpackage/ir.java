package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import java.util.ArrayList;
public final class ir implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ir(rx6 rx6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = rx6Var;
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
                is2 is2Var = (is2) this.d;
                int i2 = this.b;
                Object obj = ((u9) this.c).a;
                String str = (String) is2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    y9 y9Var = (y9) is2Var.e.get(str);
                    if (y9Var != null) {
                        t9 t9Var = y9Var.a;
                        if (is2Var.d.remove(str)) {
                            t9Var.n(obj);
                            return;
                        }
                        return;
                    }
                    is2Var.g.remove(str);
                    is2Var.f.put(str, obj);
                    return;
                }
                return;
            case 2:
                ((is2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((lg2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                am.f3(new jn6(this, arrayList, (byte) 15));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((ca7) arrayList2.get(i)).T0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    gf4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                DynamiteClearcutLogger.zza((DynamiteClearcutLogger) this.d).zza(this.b, (mfe) this.c);
                return;
            default:
                gqd gqdVar = (gqd) this.c;
                j17 j17Var = (j17) this.d;
                int i3 = this.b;
                synchronized (gqdVar.d) {
                    gqdVar.U(j17Var, i3);
                }
                return;
        }
    }

    public ir(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public ir(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
