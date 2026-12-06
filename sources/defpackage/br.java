package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import java.util.ArrayList;
public final class br implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public br(yw6 yw6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = yw6Var;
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
                es2 es2Var = (es2) this.d;
                int i2 = this.b;
                Object obj = ((u9) this.c).a;
                String str = (String) es2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    y9 y9Var = (y9) es2Var.e.get(str);
                    if (y9Var != null) {
                        t9 t9Var = y9Var.a;
                        if (es2Var.d.remove(str)) {
                            t9Var.j(obj);
                            return;
                        }
                        return;
                    }
                    es2Var.g.remove(str);
                    es2Var.f.put(str, obj);
                    return;
                }
                return;
            case 2:
                ((es2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((ig2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                ul.e3(new qq6(this, arrayList, (byte) 12));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((k97) arrayList2.get(i)).T0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    df4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                DynamiteClearcutLogger.zza((DynamiteClearcutLogger) this.d).zza(this.b, (afe) this.c);
                return;
            default:
                upd updVar = (upd) this.c;
                r07 r07Var = (r07) this.d;
                int i3 = this.b;
                synchronized (updVar.d) {
                    updVar.U(r07Var, i3);
                }
                return;
        }
    }

    public br(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public br(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
