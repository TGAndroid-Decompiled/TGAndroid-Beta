package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import java.util.ArrayList;
public final class jq implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public jq(ot6 ot6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = ot6Var;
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
                sq2 sq2Var = (sq2) this.d;
                int i2 = this.b;
                Object obj = ((wj6) this.c).b;
                String str = (String) sq2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    v9 v9Var = (v9) sq2Var.e.get(str);
                    if (v9Var != null) {
                        r9 r9Var = v9Var.a;
                        if (sq2Var.d.remove(str)) {
                            r9Var.k(obj);
                            return;
                        }
                        return;
                    }
                    sq2Var.g.remove(str);
                    sq2Var.f.put(str, obj);
                    return;
                }
                return;
            case 2:
                ((sq2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((we2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                gl.d3(new ro6(this, arrayList, (byte) 10));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((y57) arrayList2.get(i)).S0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    tc4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                DynamiteClearcutLogger.zza((DynamiteClearcutLogger) this.d).zza(this.b, (k9e) this.c);
                return;
            default:
                ekd ekdVar = (ekd) this.c;
                hx6 hx6Var = (hx6) this.d;
                int i3 = this.b;
                synchronized (ekdVar.d) {
                    ekdVar.U(hx6Var, i3);
                }
                return;
        }
    }

    public jq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public jq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
