package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class jt3 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public jt3(z71 z71Var, boolean z, int i, n91 n91Var, Runnable runnable, Context context, krd krdVar) {
        this.d = z71Var;
        this.b = z;
        this.c = i;
        this.e = n91Var;
        this.f = runnable;
        this.h = context;
        this.n = krdVar;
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
                nt3 nt3Var = (nt3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                t65 t65Var = (t65) obj;
                nt3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((ys3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = nt3Var.h;
                    String R = nt3.R(str2);
                    if (z3 && str2.equals(M0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new m7(context, R, null, this.c, z));
                    arrayList2.add(new p33(nt3Var, str, str2, (byte) 9));
                    i++;
                    z2 = false;
                }
                t65Var.h(arrayList, arrayList2);
                return;
            default:
                z71 z71Var = (z71) obj5;
                n91 n91Var = (n91) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                krd krdVar = (krd) obj;
                z71Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    luc lucVar = new luc();
                    lucVar.key = p4c.inputPrivacyKeyStatusTimestamp;
                    lucVar.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(lucVar, new qi5(z71Var, n91Var, runnable, (byte) 16));
                    return;
                }
                ?? tLMethod = new TLMethod();
                TLRPC.GlobalPrivacySettings globalPrivacySettings = b03.r(i2).b0;
                tLMethod.settings = globalPrivacySettings;
                if (globalPrivacySettings == null) {
                    globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                    tLMethod.settings = globalPrivacySettings;
                }
                globalPrivacySettings.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new dq0(context2, krdVar, z71Var, n91Var, runnable, (byte) 8));
                return;
        }
    }

    public jt3(nt3 nt3Var, ys3 ys3Var, String str, String[] strArr, int i, boolean z, t65 t65Var) {
        this.d = nt3Var;
        this.e = ys3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = t65Var;
    }
}
