package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;
public final class tp3 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public tp3(o61 o61Var, boolean z, int i, c81 c81Var, Runnable runnable, Context context, rxb rxbVar) {
        this.d = o61Var;
        this.b = z;
        this.c = i;
        this.e = c81Var;
        this.f = runnable;
        this.h = context;
        this.n = rxbVar;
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
                xp3 xp3Var = (xp3) obj5;
                String str = (String) obj3;
                String[] strArr = (String[]) obj2;
                m15 m15Var = (m15) obj;
                xp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                String x0 = DictationAsr.x0((hp3) obj4, str);
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str2 = strArr[i];
                    Context context = xp3Var.h;
                    String R = xp3.R(str2);
                    if (z3 && str2.equals(x0)) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    arrayList.add(new m7(context, R, null, this.c, z));
                    arrayList2.add(new g33(xp3Var, str, str2, (byte) 8));
                    i++;
                    z2 = false;
                }
                m15Var.h(arrayList, arrayList2);
                return;
            default:
                o61 o61Var = (o61) obj5;
                c81 c81Var = (c81) obj4;
                Runnable runnable = (Runnable) obj3;
                Context context2 = (Context) obj2;
                rxb rxbVar = (rxb) obj;
                o61Var.setLoading(true);
                int i2 = this.c;
                if (z3) {
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                    ConnectionsManager.getInstance(i2).sendRequest(setprivacy, new uc5(o61Var, c81Var, runnable, (byte) 13));
                    return;
                }
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings = by2.r(i2).Y;
                setglobalprivacysettings.settings = globalPrivacySettings;
                if (globalPrivacySettings == null) {
                    globalPrivacySettings = new TLRPC.TL_globalPrivacySettings();
                    setglobalprivacysettings.settings = globalPrivacySettings;
                }
                globalPrivacySettings.hide_read_marks = false;
                ConnectionsManager.getInstance(i2).sendRequest(setglobalprivacysettings, new ro0(context2, rxbVar, o61Var, c81Var, runnable, (byte) 9));
                return;
        }
    }

    public tp3(xp3 xp3Var, hp3 hp3Var, String str, String[] strArr, int i, boolean z, m15 m15Var) {
        this.d = xp3Var;
        this.e = hp3Var;
        this.f = str;
        this.h = strArr;
        this.c = i;
        this.b = z;
        this.n = m15Var;
    }
}
