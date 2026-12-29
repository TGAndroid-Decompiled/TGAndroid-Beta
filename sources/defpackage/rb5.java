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
public final class rb5 implements nbf {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public rb5(uc5 uc5Var, ca5 ca5Var, pa5 pa5Var, lvc lvcVar, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = uc5Var;
        this.d = ca5Var;
        this.g = pa5Var;
        this.e = lvcVar;
        this.c = str;
        this.f = bArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        lvc lvcVar;
        CharSequence V;
        int i = 0;
        switch (this.a) {
            case 0:
                uc5 uc5Var = (uc5) this.b;
                ca5 ca5Var = (ca5) this.d;
                lvc lvcVar2 = (lvc) this.e;
                String str = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                qc5 qc5Var = (qc5) this.g;
                pa5 pa5Var = (pa5) obj;
                String str2 = (String) obj2;
                uc5Var.getClass();
                if (str2 == null) {
                    if (pa5Var == null) {
                        str2 = "Recovery phrase is unavailable";
                    } else {
                        pa5 b = pa5Var.b();
                        Utilities.e.b(new di7(uc5Var, b, lvcVar2, str, bArr, qc5Var, new ca5(b, ca5Var, (byte) 4), (byte) 8));
                        return;
                    }
                }
                ca5Var.a(str2);
                return;
            case 1:
                uc5 uc5Var2 = (uc5) this.b;
                yc6 yc6Var = (yc6) this.d;
                String str3 = (String) this.c;
                String str4 = (String) this.e;
                String str5 = (String) this.f;
                String str6 = (String) this.g;
                lvc lvcVar3 = (lvc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                uc5Var2.getClass();
                if (tL_error == null && lvcVar3 != null) {
                    ArrayList arrayList = uc5Var2.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        lvc lvcVar4 = (lvc) obj3;
                        if (lvcVar4.id == lvcVar3.id && (lvcVar4.manifest != null || lvcVar4.manifest_error != null || lvcVar4.closed || lvcVar4.closing)) {
                            lvcVar = lvcVar4;
                            uc5Var2.p(lvcVar);
                            yc6Var.a(new qc5(lvcVar, str3, str4, str5, str6), null);
                            return;
                        }
                    }
                    lvcVar = lvcVar3;
                    uc5Var2.p(lvcVar);
                    yc6Var.a(new qc5(lvcVar, str3, str4, str5, str6), null);
                    return;
                }
                yc6Var.a(null, uc5.z(tL_error, "createSession"));
                return;
            case 2:
                uc5 uc5Var3 = (uc5) this.b;
                kg2 kg2Var = (kg2) this.d;
                j2d j2dVar = (j2d) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                lvc lvcVar5 = (lvc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = uc5Var3.b;
                if (tL_error2 == null && lvcVar5 != null) {
                    if (lvcVar5.id == j2dVar.tc_session_id && j2dVar.tc_client_id.equals(lvcVar5.dapp_client_id) && !lvcVar5.closed && !lvcVar5.closing && lvcVar5.nonce != null && TextUtils.equals(str7, cVar.A()) && Arrays.equals(bArr2, cVar.G())) {
                        cVar.H(true, false, false, new ub5(uc5Var3, kg2Var, lvcVar5, str7, bArr2, jSONArray, j2dVar));
                        return;
                    } else {
                        kg2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                kg2Var.a(null, uc5.z(tL_error2, "createSession"));
                return;
            case 3:
                uc5 uc5Var4 = (uc5) this.b;
                ca5 ca5Var2 = (ca5) this.d;
                pa5 pa5Var2 = (pa5) this.g;
                lvc lvcVar6 = (lvc) this.e;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.f;
                jvc jvcVar = (jvc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                uc5Var4.getClass();
                if (tL_error3 == null && jvcVar != null) {
                    Utilities.e.b(new di7(uc5Var4, pa5Var2, lvcVar6, str8, bArr3, jvcVar, ca5Var2, (byte) 10));
                    return;
                } else {
                    ca5Var2.a(uc5.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                hd5 hd5Var = (hd5) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.e;
                TextView textView = (TextView) this.c;
                tc5 tc5Var = (tc5) this.f;
                qp1 qp1Var = (qp1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!hd5Var.e && !hd5Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar2.s(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(s)) {
                            V = fj6.V(null, null, 2131742527, t);
                        } else {
                            V = fj6.V(null, null, 2131742526, t, s);
                        }
                        textView.setText(V);
                    } else if (cVar2.C() < tc5Var.c) {
                        iArr[0] = 2;
                        textView.setText(fj6.M0(2131742473, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(fj6.M0(2131742311, null));
                        if (str9 != null) {
                            uc5.m("widget preview", str9);
                        }
                    }
                    qp1Var.run();
                    return;
                }
                return;
            default:
                v4b v4bVar = (v4b) this.b;
                TextView textView2 = (TextView) this.e;
                lid[] lidVarArr = (lid[]) this.c;
                Runnable[] runnableArr = (Runnable[]) this.f;
                long[] jArr = (long[]) this.g;
                lid lidVar = (lid) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!((boolean[]) this.d)[0]) {
                    if (lidVar == null) {
                        textView2.setVisibility(8);
                        return;
                    }
                    lidVarArr[0] = lidVar;
                    if (c.F(v4bVar.a).C() < lidVar.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.F(v4bVar.a).l(lidVar, new fh7(textView2, jArr, (byte) 12));
                        return;
                    }
                }
                return;
        }
    }

    public rb5(uc5 uc5Var, yc6 yc6Var, String str, String str2, String str3, String str4) {
        this.a = (byte) 1;
        this.b = uc5Var;
        this.d = yc6Var;
        this.c = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }

    public rb5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
