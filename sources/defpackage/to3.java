package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Dictation.DictationAsr;
public final class to3 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public to3(k61 k61Var, boolean z, int i, x71 x71Var, Runnable runnable, Context context, wue wueVar) {
        this.d = k61Var;
        this.b = z;
        this.c = i;
        this.e = x71Var;
        this.f = runnable;
        this.h = context;
        this.n = wueVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        boolean z3 = this.b;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                xo3 xo3Var = (xo3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                d05 d05Var = (d05) obj;
                xo3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((io3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = xo3Var.h;
                    String S = xo3.S(str2);
                    if (z3 && str2.equals(M0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new m7(context, S, null, this.c, z));
                    arrayList2.add(new ov2(xo3Var, str, str2, (byte) 10));
                    i++;
                    z2 = false;
                }
                d05Var.h(arrayList, arrayList2);
                return;
            default:
                k61 k61Var = (k61) obj5;
                x71 x71Var = (x71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                wue wueVar = (wue) obj;
                k61Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    nyd nydVar = new nyd();
                    nydVar.key = y4c.inputPrivacyKeyStatusTimestamp;
                    nydVar.rules.add(new TLObject());
                    ConnectionsManager.getInstance(i2).sendRequest(nydVar, new ub5(k61Var, x71Var, runnable, (byte) 16));
                    return;
                }
                ?? tLMethod = new TLMethod();
                qyb qybVar = uv2.r(i2).b0;
                tLMethod.settings = qybVar;
                qyb qybVar2 = qybVar;
                if (qybVar == null) {
                    ?? tLObject = new TLObject();
                    tLMethod.settings = tLObject;
                    qybVar2 = tLObject;
                }
                qybVar2.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new zo0(context2, wueVar, k61Var, x71Var, runnable, (byte) 8));
                return;
        }
    }

    public to3(xo3 xo3Var, io3 io3Var, String str, String[] strArr, int i, boolean z, d05 d05Var) {
        this.d = xo3Var;
        this.e = io3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = d05Var;
    }
}
