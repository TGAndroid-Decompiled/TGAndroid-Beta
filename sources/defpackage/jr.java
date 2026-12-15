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

    public jr(my6 my6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = my6Var;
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
                us2 us2Var = (us2) this.d;
                int i2 = this.b;
                Object obj = ((v9) this.c).a;
                String str = (String) us2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    z9 z9Var = (z9) us2Var.e.get(str);
                    if (z9Var != null) {
                        u9 u9Var = z9Var.a;
                        if (us2Var.d.remove(str)) {
                            u9Var.g(obj);
                            return;
                        }
                        return;
                    }
                    us2Var.g.remove(str);
                    us2Var.f.put(str, obj);
                    return;
                }
                return;
            case 2:
                ((us2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((ug2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                bm.f3(new lo6(this, arrayList, (byte) 14));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((xa7) arrayList2.get(i)).T0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    uf4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                DynamiteClearcutLogger.zza((DynamiteClearcutLogger) this.d).zza(this.b, (ehe) this.c);
                return;
            default:
                yrd yrdVar = (yrd) this.c;
                d27 d27Var = (d27) this.d;
                int i3 = this.b;
                synchronized (yrdVar.d) {
                    yrdVar.U(d27Var, i3);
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
