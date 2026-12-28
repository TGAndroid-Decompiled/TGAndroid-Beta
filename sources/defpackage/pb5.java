package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class pb5 implements w7f {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public pb5(sc5 sc5Var, aa5 aa5Var, oa5 oa5Var, ssc sscVar, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = sc5Var;
        this.d = aa5Var;
        this.g = oa5Var;
        this.e = sscVar;
        this.c = str;
        this.f = bArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        ssc sscVar;
        CharSequence V;
        int i = 0;
        switch (this.a) {
            case 0:
                sc5 sc5Var = (sc5) this.b;
                aa5 aa5Var = (aa5) this.d;
                ssc sscVar2 = (ssc) this.e;
                String str = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                oc5 oc5Var = (oc5) this.g;
                oa5 oa5Var = (oa5) obj;
                String str2 = (String) obj2;
                sc5Var.getClass();
                if (str2 == null) {
                    if (oa5Var == null) {
                        str2 = "Recovery phrase is unavailable";
                    } else {
                        oa5 b = oa5Var.b();
                        Utilities.e.b(new xg7(sc5Var, b, sscVar2, str, bArr, oc5Var, new aa5(b, aa5Var, (byte) 5), (byte) 8));
                        return;
                    }
                }
                aa5Var.a(str2);
                return;
            case 1:
                sc5 sc5Var2 = (sc5) this.b;
                uc6 uc6Var = (uc6) this.d;
                String str3 = (String) this.c;
                String str4 = (String) this.e;
                String str5 = (String) this.f;
                String str6 = (String) this.g;
                ssc sscVar3 = (ssc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                sc5Var2.getClass();
                if (tL_error == null && sscVar3 != null) {
                    ArrayList arrayList = sc5Var2.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        ssc sscVar4 = (ssc) obj3;
                        if (sscVar4.id == sscVar3.id && (sscVar4.manifest != null || sscVar4.manifest_error != null || sscVar4.closed || sscVar4.closing)) {
                            sscVar = sscVar4;
                            sc5Var2.p(sscVar);
                            uc6Var.a(new oc5(sscVar, str3, str4, str5, str6), null);
                            return;
                        }
                    }
                    sscVar = sscVar3;
                    sc5Var2.p(sscVar);
                    uc6Var.a(new oc5(sscVar, str3, str4, str5, str6), null);
                    return;
                }
                uc6Var.a(null, sc5.z(tL_error, "createSession"));
                return;
            case 2:
                sc5 sc5Var3 = (sc5) this.b;
                jg2 jg2Var = (jg2) this.d;
                pzc pzcVar = (pzc) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                ssc sscVar5 = (ssc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = sc5Var3.b;
                if (tL_error2 == null && sscVar5 != null) {
                    if (sscVar5.id == pzcVar.tc_session_id && pzcVar.tc_client_id.equals(sscVar5.dapp_client_id) && !sscVar5.closed && !sscVar5.closing && sscVar5.nonce != null && TextUtils.equals(str7, cVar.A()) && Arrays.equals(bArr2, cVar.G())) {
                        cVar.H(true, false, false, new sb5(sc5Var3, jg2Var, sscVar5, str7, bArr2, jSONArray, pzcVar));
                        return;
                    } else {
                        jg2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                jg2Var.a(null, sc5.z(tL_error2, "createSession"));
                return;
            case 3:
                sc5 sc5Var4 = (sc5) this.b;
                aa5 aa5Var2 = (aa5) this.d;
                oa5 oa5Var2 = (oa5) this.g;
                ssc sscVar6 = (ssc) this.e;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.f;
                qsc qscVar = (qsc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                sc5Var4.getClass();
                if (tL_error3 == null && qscVar != null) {
                    Utilities.e.b(new xg7(sc5Var4, oa5Var2, sscVar6, str8, bArr3, qscVar, aa5Var2, (byte) 10));
                    return;
                } else {
                    aa5Var2.a(sc5.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                fd5 fd5Var = (fd5) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.e;
                TextView textView = (TextView) this.c;
                rc5 rc5Var = (rc5) this.f;
                mp1 mp1Var = (mp1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!fd5Var.e && !fd5Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar2.s(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(s)) {
                            V = ki6.V(null, null, 2131742562, t);
                        } else {
                            V = ki6.V(null, null, 2131742561, t, s);
                        }
                        textView.setText(V);
                    } else if (cVar2.C() < rc5Var.c) {
                        iArr[0] = 2;
                        textView.setText(ki6.M0(2131742508, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(ki6.M0(2131742346, null));
                        if (str9 != null) {
                            sc5.m("widget preview", str9);
                        }
                    }
                    mp1Var.run();
                    return;
                }
                return;
            default:
                c3b c3bVar = (c3b) this.b;
                TextView textView2 = (TextView) this.e;
                rfd[] rfdVarArr = (rfd[]) this.c;
                Runnable[] runnableArr = (Runnable[]) this.f;
                long[] jArr = (long[]) this.g;
                rfd rfdVar = (rfd) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!((boolean[]) this.d)[0]) {
                    if (rfdVar == null) {
                        textView2.setVisibility(8);
                        return;
                    }
                    rfdVarArr[0] = rfdVar;
                    if (c.F(c3bVar.a).C() < rfdVar.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.F(c3bVar.a).l(rfdVar, new yf7(textView2, jArr, (byte) 12));
                        return;
                    }
                }
                return;
        }
    }

    public pb5(sc5 sc5Var, uc6 uc6Var, String str, String str2, String str3, String str4) {
        this.a = (byte) 1;
        this.b = sc5Var;
        this.d = uc6Var;
        this.c = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }

    public pb5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
