package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import java.util.ArrayList;
public final class vr implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public vr(sy6 sy6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = sy6Var;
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
                fs2 fs2Var = (fs2) this.d;
                int i2 = this.b;
                Object obj = ((t9) this.c).a;
                String str = (String) fs2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    x9 x9Var = (x9) fs2Var.e.get(str);
                    if (x9Var != null) {
                        s9 s9Var = x9Var.a;
                        if (fs2Var.d.remove(str)) {
                            s9Var.v(obj);
                            return;
                        }
                        return;
                    }
                    fs2Var.g.remove(str);
                    fs2Var.f.put(str, obj);
                    return;
                }
                return;
            case 2:
                ((fs2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((gg2) arrayList.get(i)).a.n(this.b);
                    i++;
                }
                nm.h3(new vm6(this, arrayList, (byte) 24));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((xa7) arrayList2.get(i)).W0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    og4.I(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                DynamiteClearcutLogger.zza((DynamiteClearcutLogger) this.d).zza(this.b, (b4h) this.c);
                return;
            default:
                ueg uegVar = (ueg) this.c;
                i27 i27Var = (i27) this.d;
                int i3 = this.b;
                synchronized (uegVar.d) {
                    uegVar.U(i27Var, i3);
                }
                return;
        }
    }

    public vr(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public vr(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
