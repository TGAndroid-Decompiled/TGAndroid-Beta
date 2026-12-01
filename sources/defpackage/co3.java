package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;
public final class co3 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public co3(o51 o51Var, boolean z, int i, c71 c71Var, Runnable runnable, Context context, atb atbVar) {
        this.d = o51Var;
        this.b = z;
        this.c = i;
        this.e = c71Var;
        this.f = runnable;
        this.h = context;
        this.n = atbVar;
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
                ho3 ho3Var = (ho3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                ny4 ny4Var = (ny4) obj;
                ho3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String j0 = DictationAsr.j0((sn3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = ho3Var.h;
                    String R = ho3.R(str2);
                    if (z3 && str2.equals(j0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new k7(context, R, null, this.c, z));
                    arrayList2.add(new kw2(ho3Var, str, str2, (byte) 10));
                    i++;
                    z2 = false;
                }
                ny4Var.h(arrayList, arrayList2);
                return;
            default:
                o51 o51Var = (o51) obj5;
                c71 c71Var = (c71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                atb atbVar = (atb) obj;
                o51Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new k95(o51Var, c71Var, runnable, (byte) 13));
                    return;
                }
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings = pw2.r(i2).Y;
                setglobalprivacysettings.settings = globalPrivacySettings;
                if (globalPrivacySettings == null) {
                    globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                    setglobalprivacysettings.settings = globalPrivacySettings;
                }
                globalPrivacySettings.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new tn0(context2, atbVar, o51Var, c71Var, runnable, (byte) 9));
                return;
        }
    }

    public co3(ho3 ho3Var, sn3 sn3Var, String str, String[] strArr, int i, boolean z, ny4 ny4Var) {
        this.d = ho3Var;
        this.e = sn3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = ny4Var;
    }
}
