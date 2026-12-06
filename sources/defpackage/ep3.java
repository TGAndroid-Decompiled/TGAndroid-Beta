package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;
public final class ep3 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ep3(g61 g61Var, boolean z, int i, u71 u71Var, Runnable runnable, Context context, nvb nvbVar) {
        this.d = g61Var;
        this.b = z;
        this.c = i;
        this.e = u71Var;
        this.f = runnable;
        this.h = context;
        this.n = nvbVar;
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
                ip3 ip3Var = (ip3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                xz4 xz4Var = (xz4) obj;
                ip3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String v0 = DictationAsr.v0((so3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = ip3Var.h;
                    String R = ip3.R(str2);
                    if (z3 && str2.equals(v0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new m7(context, R, null, this.c, z));
                    arrayList2.add(new ix2(ip3Var, str, str2, (byte) 10));
                    i++;
                    z2 = false;
                }
                xz4Var.h(arrayList, arrayList2);
                return;
            default:
                g61 g61Var = (g61) obj5;
                u71 u71Var = (u71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                nvb nvbVar = (nvb) obj;
                g61Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new ua5(g61Var, u71Var, runnable, (byte) 13));
                    return;
                }
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings = nx2.r(i2).Y;
                setglobalprivacysettings.settings = globalPrivacySettings;
                if (globalPrivacySettings == null) {
                    globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                    setglobalprivacysettings.settings = globalPrivacySettings;
                }
                globalPrivacySettings.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new lo0(context2, nvbVar, g61Var, u71Var, runnable, (byte) 9));
                return;
        }
    }

    public ep3(ip3 ip3Var, so3 so3Var, String str, String[] strArr, int i, boolean z, xz4 xz4Var) {
        this.d = ip3Var;
        this.e = so3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = xz4Var;
    }
}
