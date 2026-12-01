package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import java.util.ArrayList;
public final class iq implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public iq(ov6 ov6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = ov6Var;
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
                mr2 mr2Var = (mr2) this.d;
                int i2 = this.b;
                Object obj = ((yl6) this.c).b;
                String str = (String) mr2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    v9 v9Var = (v9) mr2Var.e.get(str);
                    if (v9Var != null) {
                        r9 r9Var = v9Var.a;
                        if (mr2Var.d.remove(str)) {
                            r9Var.k(obj);
                            return;
                        }
                        return;
                    }
                    mr2Var.g.remove(str);
                    mr2Var.f.put(str, obj);
                    return;
                }
                return;
            case 2:
                ((mr2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((qf2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                gl.d3(new tq6(this, arrayList, (byte) 10));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((a87) arrayList2.get(i)).S0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    vd4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                DynamiteClearcutLogger.zza((DynamiteClearcutLogger) this.d).zza(this.b, (gce) this.c);
                return;
            default:
                and andVar = (and) this.c;
                hz6 hz6Var = (hz6) this.d;
                int i3 = this.b;
                synchronized (andVar.d) {
                    andVar.U(hz6Var, i3);
                }
                return;
        }
    }

    public iq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public iq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
