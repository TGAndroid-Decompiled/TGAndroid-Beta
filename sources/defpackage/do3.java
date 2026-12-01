package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;
public final class do3 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public do3(o51 o51Var, boolean z, int i, c71 c71Var, Runnable runnable, Context context, ysb ysbVar) {
        this.d = o51Var;
        this.b = z;
        this.c = i;
        this.e = c71Var;
        this.f = runnable;
        this.h = context;
        this.n = ysbVar;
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
                io3 io3Var = (io3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                oy4 oy4Var = (oy4) obj;
                io3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String j0 = DictationAsr.j0((tn3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = io3Var.h;
                    String R = io3.R(str2);
                    if (z3 && str2.equals(j0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new k7(context, R, null, this.c, z));
                    arrayList2.add(new kw2(io3Var, str, str2, (byte) 10));
                    i++;
                    z2 = false;
                }
                oy4Var.h(arrayList, arrayList2);
                return;
            default:
                o51 o51Var = (o51) obj5;
                c71 c71Var = (c71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                ysb ysbVar = (ysb) obj;
                o51Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new l95(o51Var, c71Var, runnable, (byte) 13));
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
                ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new tn0(context2, ysbVar, o51Var, c71Var, runnable, (byte) 9));
                return;
        }
    }

    public do3(io3 io3Var, tn3 tn3Var, String str, String[] strArr, int i, boolean z, oy4 oy4Var) {
        this.d = io3Var;
        this.e = tn3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = oy4Var;
    }
}
