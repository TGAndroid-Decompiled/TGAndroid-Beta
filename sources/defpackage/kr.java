package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import java.util.ArrayList;
public final class kr implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public kr(l47 l47Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = l47Var;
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
                zt2 zt2Var = (zt2) this.d;
                int i2 = this.b;
                Object obj = ((v9) this.c).a;
                String str = (String) zt2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    z9 z9Var = (z9) zt2Var.e.get(str);
                    if (z9Var != null) {
                        u9 u9Var = z9Var.a;
                        if (zt2Var.d.remove(str)) {
                            u9Var.s(obj);
                            return;
                        }
                        return;
                    }
                    zt2Var.g.remove(str);
                    zt2Var.f.put(str, obj);
                    return;
                }
                return;
            case 2:
                ((zt2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((xh2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                cm.f3(new ps6(this, arrayList, (byte) 23));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((ug7) arrayList2.get(i)).T0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    kj4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                DynamiteClearcutLogger.zza((DynamiteClearcutLogger) this.d).zza(this.b, (yre) this.c);
                return;
            default:
                s2e s2eVar = (s2e) this.c;
                b87 b87Var = (b87) this.d;
                int i3 = this.b;
                synchronized (s2eVar.d) {
                    s2eVar.U(b87Var, i3);
                }
                return;
        }
    }

    public kr(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public kr(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
