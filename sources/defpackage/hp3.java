package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;
public final class hp3 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public hp3(l61 l61Var, boolean z, int i, z71 z71Var, Runnable runnable, Context context, iwb iwbVar) {
        this.d = l61Var;
        this.b = z;
        this.c = i;
        this.e = z71Var;
        this.f = runnable;
        this.h = context;
        this.n = iwbVar;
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
                lp3 lp3Var = (lp3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                w05 w05Var = (w05) obj;
                lp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String v0 = DictationAsr.v0((vo3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = lp3Var.h;
                    String R = lp3.R(str2);
                    if (z3 && str2.equals(v0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new m7(context, R, null, this.c, z));
                    arrayList2.add(new nx2(lp3Var, str, str2, (byte) 10));
                    i++;
                    z2 = false;
                }
                w05Var.h(arrayList, arrayList2);
                return;
            default:
                l61 l61Var = (l61) obj5;
                z71 z71Var = (z71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                iwb iwbVar = (iwb) obj;
                l61Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new zb5(l61Var, z71Var, runnable, (byte) 13));
                    return;
                }
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings = sx2.r(i2).Y;
                setglobalprivacysettings.settings = globalPrivacySettings;
                if (globalPrivacySettings == null) {
                    globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                    setglobalprivacysettings.settings = globalPrivacySettings;
                }
                globalPrivacySettings.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new qo0(context2, iwbVar, l61Var, z71Var, runnable, (byte) 9));
                return;
        }
    }

    public hp3(lp3 lp3Var, vo3 vo3Var, String str, String[] strArr, int i, boolean z, w05 w05Var) {
        this.d = lp3Var;
        this.e = vo3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = w05Var;
    }
}
