package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class a95 implements rjf {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public a95(aa5 aa5Var, i75 i75Var, v75 v75Var, u1d u1dVar, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = aa5Var;
        this.d = i75Var;
        this.g = v75Var;
        this.e = u1dVar;
        this.c = str;
        this.f = bArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        u1d u1dVar;
        CharSequence V;
        int i = 0;
        switch (this.a) {
            case 0:
                aa5 aa5Var = (aa5) this.b;
                i75 i75Var = (i75) this.d;
                u1d u1dVar2 = (u1d) this.e;
                String str = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                w95 w95Var = (w95) this.g;
                v75 v75Var = (v75) obj;
                String str2 = (String) obj2;
                aa5Var.getClass();
                if (str2 == null) {
                    if (v75Var == null) {
                        str2 = "Recovery phrase is unavailable";
                    } else {
                        v75 b = v75Var.b();
                        Utilities.e.b(new yd7(aa5Var, b, u1dVar2, str, bArr, w95Var, new i75(b, i75Var, (byte) 3), (byte) 9));
                        return;
                    }
                }
                i75Var.a(str2);
                return;
            case 1:
                aa5 aa5Var2 = (aa5) this.b;
                k96 k96Var = (k96) this.d;
                String str3 = (String) this.c;
                String str4 = (String) this.e;
                String str5 = (String) this.f;
                String str6 = (String) this.g;
                u1d u1dVar3 = (u1d) obj;
                jxb jxbVar = (jxb) obj2;
                aa5Var2.getClass();
                if (jxbVar == null && u1dVar3 != null) {
                    ArrayList arrayList = aa5Var2.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        u1d u1dVar4 = (u1d) obj3;
                        if (u1dVar4.id == u1dVar3.id && (u1dVar4.manifest != null || u1dVar4.manifest_error != null || u1dVar4.closed || u1dVar4.closing)) {
                            u1dVar = u1dVar4;
                            aa5Var2.p(u1dVar);
                            k96Var.a(new w95(u1dVar, str3, str4, str5, str6), null);
                            return;
                        }
                    }
                    u1dVar = u1dVar3;
                    aa5Var2.p(u1dVar);
                    k96Var.a(new w95(u1dVar, str3, str4, str5, str6), null);
                    return;
                }
                k96Var.a(null, aa5.z(jxbVar, "createSession"));
                return;
            case 2:
                aa5 aa5Var3 = (aa5) this.b;
                ye2 ye2Var = (ye2) this.d;
                r8d r8dVar = (r8d) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                u1d u1dVar5 = (u1d) obj;
                jxb jxbVar2 = (jxb) obj2;
                c cVar = aa5Var3.b;
                if (jxbVar2 == null && u1dVar5 != null) {
                    if (u1dVar5.id == r8dVar.tc_session_id && r8dVar.tc_client_id.equals(u1dVar5.dapp_client_id) && !u1dVar5.closed && !u1dVar5.closing && u1dVar5.nonce != null && TextUtils.equals(str7, cVar.A()) && Arrays.equals(bArr2, cVar.G())) {
                        cVar.H(true, false, false, new z85(aa5Var3, ye2Var, u1dVar5, str7, bArr2, jSONArray, r8dVar));
                        return;
                    } else {
                        ye2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                ye2Var.a(null, aa5.z(jxbVar2, "createSession"));
                return;
            case 3:
                aa5 aa5Var4 = (aa5) this.b;
                i75 i75Var2 = (i75) this.d;
                v75 v75Var2 = (v75) this.g;
                u1d u1dVar6 = (u1d) this.e;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.f;
                s1d s1dVar = (s1d) obj;
                jxb jxbVar3 = (jxb) obj2;
                aa5Var4.getClass();
                if (jxbVar3 == null && s1dVar != null) {
                    Utilities.e.b(new yd7(aa5Var4, v75Var2, u1dVar6, str8, bArr3, s1dVar, i75Var2, (byte) 8));
                    return;
                } else {
                    i75Var2.a(aa5.z(jxbVar3, "getNextEventId"));
                    return;
                }
            case 4:
                na5 na5Var = (na5) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.e;
                TextView textView = (TextView) this.c;
                z95 z95Var = (z95) this.f;
                wo1 wo1Var = (wo1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!na5Var.e && !na5Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar2.s(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(s)) {
                            V = rf6.V(null, null, 2131742525, t);
                        } else {
                            V = rf6.V(null, null, 2131742524, t, s);
                        }
                        textView.setText(V);
                    } else if (cVar2.C() < z95Var.c) {
                        iArr[0] = 2;
                        textView.setText(rf6.M0(2131742471, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(rf6.M0(2131742309, null));
                        if (str9 != null) {
                            aa5.m("widget preview", str9);
                        }
                    }
                    wo1Var.run();
                    return;
                }
                return;
            default:
                zxa zxaVar = (zxa) this.b;
                TextView textView2 = (TextView) this.e;
                drd[] drdVarArr = (drd[]) this.c;
                Runnable[] runnableArr = (Runnable[]) this.f;
                long[] jArr = (long[]) this.g;
                drd drdVar = (drd) obj;
                jxb jxbVar4 = (jxb) obj2;
                if (!((boolean[]) this.d)[0]) {
                    if (drdVar == null) {
                        textView2.setVisibility(8);
                        return;
                    }
                    drdVarArr[0] = drdVar;
                    if (c.F(zxaVar.a).C() < drdVar.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.F(zxaVar.a).l(drdVar, new cd7(textView2, jArr, (byte) 12));
                        return;
                    }
                }
                return;
        }
    }

    public a95(aa5 aa5Var, k96 k96Var, String str, String str2, String str3, String str4) {
        this.a = (byte) 1;
        this.b = aa5Var;
        this.d = k96Var;
        this.c = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }

    public a95(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
