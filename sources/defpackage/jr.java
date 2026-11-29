package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import java.util.ArrayList;
public final class jr implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public jr(iu6 iu6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = iu6Var;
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
                pr2 pr2Var = (pr2) this.d;
                int i2 = this.b;
                Object obj = ((s9) this.c).a;
                String str = (String) pr2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    w9 w9Var = (w9) pr2Var.e.get(str);
                    if (w9Var != null) {
                        r9 r9Var = w9Var.a;
                        if (pr2Var.d.remove(str)) {
                            r9Var.c(obj);
                            return;
                        }
                        return;
                    }
                    pr2Var.g.remove(str);
                    pr2Var.f.put(str, obj);
                    return;
                }
                return;
            case 2:
                ((pr2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((tf2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                hm.c3(new mp6(this, arrayList, (byte) 11));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((s67) arrayList2.get(i)).S0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    ad4.G(this.b).l(arrayList2);
                    return;
                }
                return;
            case 5:
                DynamiteClearcutLogger.zza((DynamiteClearcutLogger) this.d).zza(this.b, (y9e) this.c);
                return;
            default:
                qkd qkdVar = (qkd) this.c;
                ay6 ay6Var = (ay6) this.d;
                int i3 = this.b;
                synchronized (qkdVar.d) {
                    qkdVar.U(ay6Var, i3);
                }
                return;
        }
    }

    public jr(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public jr(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
