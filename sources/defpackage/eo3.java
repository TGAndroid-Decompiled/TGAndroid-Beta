package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;
public final class eo3 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public eo3(c61 c61Var, boolean z, int i, q71 q71Var, Runnable runnable, Context context, wqb wqbVar) {
        this.d = c61Var;
        this.b = z;
        this.c = i;
        this.e = q71Var;
        this.f = runnable;
        this.h = context;
        this.n = wqbVar;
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
                rx4 rx4Var = (rx4) obj;
                io3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String i0 = DictationAsr.i0((un3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = io3Var.h;
                    String R = io3.R(str2);
                    if (z3 && str2.equals(i0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new k7(context, R, null, this.c, z));
                    arrayList2.add(new iw2(io3Var, str, str2, (byte) 11));
                    i++;
                    z2 = false;
                }
                rx4Var.h(arrayList, arrayList2);
                return;
            default:
                c61 c61Var = (c61) obj5;
                q71 q71Var = (q71) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                wqb wqbVar = (wqb) obj;
                c61Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new e85(c61Var, q71Var, runnable, (byte) 13));
                    return;
                }
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings = rw2.r(i2).Y;
                setglobalprivacysettings.settings = globalPrivacySettings;
                if (globalPrivacySettings == null) {
                    globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                    setglobalprivacysettings.settings = globalPrivacySettings;
                }
                globalPrivacySettings.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new io0(context2, wqbVar, c61Var, q71Var, runnable, (byte) 9));
                return;
        }
    }

    public eo3(io3 io3Var, un3 un3Var, String str, String[] strArr, int i, boolean z, rx4 rx4Var) {
        this.d = io3Var;
        this.e = un3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = rx4Var;
    }
}
