package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Dictation.DictationAsr;
public final class iq3 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public iq3(v61 v61Var, boolean z, int i, i81 i81Var, Runnable runnable, Context context, wie wieVar) {
        this.d = v61Var;
        this.b = z;
        this.c = i;
        this.e = i81Var;
        this.f = runnable;
        this.h = context;
        this.n = wieVar;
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
                mq3 mq3Var = (mq3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                s25 s25Var = (s25) obj;
                mq3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((xp3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = mq3Var.h;
                    String Q = mq3.Q(str2);
                    if (z3 && str2.equals(M0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new k7(context, Q, null, this.c, z));
                    arrayList2.add(new u03(mq3Var, str, str2, (byte) 9));
                    i++;
                    z2 = false;
                }
                s25Var.h(arrayList, arrayList2);
                return;
            default:
                v61 v61Var = (v61) obj5;
                i81 i81Var = (i81) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                wie wieVar = (wie) obj;
                v61Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    qmd qmdVar = new qmd();
                    qmdVar.key = g6c.inputPrivacyKeyStatusTimestamp;
                    qmdVar.rules.add(new TLObject());
                    ConnectionsManager.getInstance(i2).sendRequest(qmdVar, new me5(v61Var, i81Var, runnable, (byte) 13));
                    return;
                }
                ?? tLMethod = new TLMethod();
                x0c x0cVar = hx2.r(i2).b0;
                tLMethod.settings = x0cVar;
                x0c x0cVar2 = x0cVar;
                if (x0cVar == null) {
                    ?? tLObject = new TLObject();
                    tLMethod.settings = tLObject;
                    x0cVar2 = tLObject;
                }
                x0cVar2.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new hp0(context2, wieVar, v61Var, i81Var, runnable, (byte) 8));
                return;
        }
    }

    public iq3(mq3 mq3Var, xp3 xp3Var, String str, String[] strArr, int i, boolean z, s25 s25Var) {
        this.d = mq3Var;
        this.e = xp3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = s25Var;
    }
}
