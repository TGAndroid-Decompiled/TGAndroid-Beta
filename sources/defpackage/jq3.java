package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Dictation.DictationAsr;
public final class jq3 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public jq3(w61 w61Var, boolean z, int i, j81 j81Var, Runnable runnable, Context context, ule uleVar) {
        this.d = w61Var;
        this.b = z;
        this.c = i;
        this.e = j81Var;
        this.f = runnable;
        this.h = context;
        this.n = uleVar;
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
                nq3 nq3Var = (nq3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                t25 t25Var = (t25) obj;
                nq3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((yp3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = nq3Var.h;
                    String S = nq3.S(str2);
                    if (z3 && str2.equals(M0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new k7(context, S, null, this.c, z));
                    arrayList2.add(new ex2(nq3Var, str, str2, (byte) 10));
                    i++;
                    z2 = false;
                }
                t25Var.h(arrayList, arrayList2);
                return;
            default:
                w61 w61Var = (w61) obj5;
                j81 j81Var = (j81) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                ule uleVar = (ule) obj;
                w61Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    lpd lpdVar = new lpd();
                    lpdVar.key = x8c.inputPrivacyKeyStatusTimestamp;
                    lpdVar.rules.add(new TLObject());
                    ConnectionsManager.getInstance(i2).sendRequest(lpdVar, new oe5(w61Var, j81Var, runnable, (byte) 16));
                    return;
                }
                ?? tLMethod = new TLMethod();
                o3c o3cVar = jx2.r(i2).b0;
                tLMethod.settings = o3cVar;
                o3c o3cVar2 = o3cVar;
                if (o3cVar == null) {
                    ?? tLObject = new TLObject();
                    tLMethod.settings = tLObject;
                    o3cVar2 = tLObject;
                }
                o3cVar2.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new hp0(context2, uleVar, w61Var, j81Var, runnable, (byte) 8));
                return;
        }
    }

    public jq3(nq3 nq3Var, yp3 yp3Var, String str, String[] strArr, int i, boolean z, t25 t25Var) {
        this.d = nq3Var;
        this.e = yp3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = t25Var;
    }
}
