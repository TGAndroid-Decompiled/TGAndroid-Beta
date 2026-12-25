package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.tlgen.TLMethod_account_setPrivacy;
import org.telegram.ui.Dictation.DictationAsr;
public final class ot3 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ot3(d81 d81Var, boolean z, int i, r91 r91Var, Runnable runnable, Context context, z6c z6cVar) {
        this.d = d81Var;
        this.b = z;
        this.c = i;
        this.e = r91Var;
        this.f = runnable;
        this.h = context;
        this.n = z6cVar;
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
                st3 st3Var = (st3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                w65 w65Var = (w65) obj;
                st3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String M0 = DictationAsr.M0((dt3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = st3Var.h;
                    String R = st3.R(str2);
                    if (z3 && str2.equals(M0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new m7(context, R, null, this.c, z));
                    arrayList2.add(new v33(st3Var, str, str2, (byte) 9));
                    i++;
                    z2 = false;
                }
                w65Var.h(arrayList, arrayList2);
                return;
            default:
                d81 d81Var = (d81) obj5;
                r91 r91Var = (r91) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                z6c z6cVar = (z6c) obj;
                d81Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    TLMethod_account_setPrivacy tLMethod_account_setPrivacy = new TLMethod_account_setPrivacy();
                    tLMethod_account_setPrivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    tLMethod_account_setPrivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_setPrivacy, new vi5(d81Var, r91Var, runnable, (byte) 13));
                    return;
                }
                TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = new TLMethod_account_setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings = h03.r(i2).b0;
                tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings;
                if (globalPrivacySettings == null) {
                    globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                    tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings;
                }
                globalPrivacySettings.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_setGlobalPrivacySettings, new gq0(context2, z6cVar, d81Var, r91Var, runnable, (byte) 8));
                return;
        }
    }

    public ot3(st3 st3Var, dt3 dt3Var, String str, String[] strArr, int i, boolean z, w65 w65Var) {
        this.d = st3Var;
        this.e = dt3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = w65Var;
    }
}
