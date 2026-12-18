package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;
public final class js3 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public js3(f71 f71Var, boolean z, int i, t81 t81Var, Runnable runnable, Context context, f6c f6cVar) {
        this.d = f71Var;
        this.b = z;
        this.c = i;
        this.e = t81Var;
        this.f = runnable;
        this.h = context;
        this.n = f6cVar;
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
                ns3 ns3Var = (ns3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                s55 s55Var = (s55) obj;
                ns3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String A0 = DictationAsr.A0((yr3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = ns3Var.h;
                    String R = ns3.R(str2);
                    if (z3 && str2.equals(A0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new m7(context, R, null, this.c, z));
                    arrayList2.add(new l43(ns3Var, str, str2, (byte) 8));
                    i++;
                    z2 = false;
                }
                s55Var.h(arrayList, arrayList2);
                return;
            default:
                f71 f71Var = (f71) obj5;
                t81 t81Var = (t81) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                f6c f6cVar = (f6c) obj;
                f71Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new sh5(f71Var, t81Var, runnable, (byte) 16));
                    return;
                }
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings = gz2.r(i2).b0;
                setglobalprivacysettings.settings = globalPrivacySettings;
                if (globalPrivacySettings == null) {
                    globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                    setglobalprivacysettings.settings = globalPrivacySettings;
                }
                globalPrivacySettings.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new hp0(context2, f6cVar, f71Var, t81Var, runnable, (byte) 9));
                return;
        }
    }

    public js3(ns3 ns3Var, yr3 yr3Var, String str, String[] strArr, int i, boolean z, s55 s55Var) {
        this.d = ns3Var;
        this.e = yr3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = s55Var;
    }
}
