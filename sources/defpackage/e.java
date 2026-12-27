package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;
public final class e implements jhe {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;

    public e(int i, org.telegram.ui.ActionBar.e eVar, f31 f31Var, df dfVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = f31Var;
        this.e = dfVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        TLRPC.WebPage webPage = null;
        int i = this.d;
        boolean z2 = false;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj5;
                i5b i5bVar = (i5b) obj4;
                v3d v3dVar = (v3d) obj3;
                klc klcVar = (klc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = a1Var.C2;
                a1Var.V2 = -1;
                a1Var.W2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        g19.v(frameLayout, a1Var.K0, tL_error, false);
                        i5bVar.i(null);
                        a1Var.F2 = true;
                        a1Var.G2 = false;
                        a1Var.p1(true);
                        return;
                    }
                    new x51(frameLayout, a1Var.K0).I(2131624228, qo6.M0(2131754986, null), an.X2(qo6.M0(2131754987, null))).j();
                    a1Var.G2 = true;
                    a1Var.p1(true);
                    return;
                } else if (klcVar == null) {
                    i5bVar.i(null);
                    a1Var.F2 = true;
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    return;
                } else {
                    i5bVar.i(null);
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    a1Var.X2[i] = v3dVar;
                    if (i == 0) {
                        a1Var.T1 = false;
                        a1Var.U1 = vh7.i0(klcVar.result_text, false);
                    } else if (i == 1) {
                        a1Var.W1 = false;
                        a1Var.X1 = vh7.i0(klcVar.result_text, false);
                    } else if (i == 2) {
                        a1Var.Z1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = klcVar.diff_text;
                        if (tL_textWithEntities != null) {
                            a1Var.a2 = vh7.i0(tL_textWithEntities, false);
                            a1Var.c2 = vh7.i0(klcVar.result_text, false);
                        } else {
                            CharSequence i0 = vh7.i0(klcVar.result_text, false);
                            a1Var.c2 = i0;
                            a1Var.a2 = i0;
                        }
                    }
                    a1Var.P2.O(true);
                    return;
                }
            case 1:
                a1 a1Var2 = (a1) obj5;
                i5b i5bVar2 = (i5b) obj4;
                w3d w3dVar = (w3d) obj3;
                llc llcVar = (llc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = a1Var2.C2;
                a1Var2.V2 = -1;
                a1Var2.W2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        g19.v(frameLayout2, a1Var2.K0, tL_error2, false);
                        i5bVar2.i(null);
                        a1Var2.F2 = true;
                        a1Var2.G2 = false;
                        a1Var2.p1(true);
                        return;
                    }
                    new x51(frameLayout2, a1Var2.K0).I(2131624228, qo6.M0(2131754986, null), an.X2(qo6.M0(2131754987, null))).j();
                    a1Var2.G2 = true;
                    a1Var2.p1(true);
                    return;
                } else if (llcVar == null) {
                    i5bVar2.i(null);
                    a1Var2.F2 = true;
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    return;
                } else {
                    i5bVar2.i(null);
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    a1Var2.Y2[i] = w3dVar;
                    if (i == 0) {
                        a1Var2.T1 = false;
                        a1Var2.V1 = llcVar.result;
                    } else if (i == 1) {
                        a1Var2.W1 = false;
                        a1Var2.Y1 = llcVar.result;
                    } else if (i == 2) {
                        a1Var2.Z1 = false;
                        a1Var2.b2 = llcVar.result;
                    }
                    a1Var2.P2.O(true);
                    return;
                }
            case 2:
                bw bwVar = (bw) obj5;
                zyc zycVar = (zyc) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                dlc dlcVar = (dlc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    an.h3(new n27(bwVar, i2, tL_error3, zycVar, (byte) 3));
                    return;
                }
                if (dlcVar instanceof elc) {
                    TLRPC.Updates updates = ((elc) dlcVar).updates;
                    int i3 = 0;
                    while (true) {
                        if (i3 < updates.updates.size()) {
                            x9c x9cVar = updates.updates.get(i3);
                            if ((x9cVar instanceof bdc) && (((bdc) x9cVar).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                                z = true;
                            } else {
                                i3++;
                            }
                        } else {
                            z = false;
                        }
                    }
                    kq7.w1(i2).f4(updates, false);
                    z2 = z;
                } else if (dlcVar instanceof flc) {
                    an.h3(new ps7(i2, (flc) dlcVar, chat, (byte) 4));
                    z2 = true;
                }
                if (!z2) {
                    kq7.w1(i2).C0(chat.id, true);
                }
                an.h3(new b1(bwVar, (byte) 22));
                an.i3(new bf(i2, chat, (byte) 3), 1000L);
                at7 b0 = at7.b0(i2);
                long j = chat.id;
                b0.X1(-j, j, new ArrayList(), null);
                return;
            case 3:
                su0 su0Var = (su0) obj4;
                a38[] a38VarArr = (a38[]) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((TL_account.webPagePreview) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    TLRPC.WebPage webPage2 = messageMedia.webpage;
                    if (!(webPage2 instanceof TLRPC.TL_webPageEmpty)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (webPage2 instanceof TLRPC.TL_webPagePending) {
                                long j2 = webPage2.id;
                                int i4 = this.d;
                                wu0 wu0Var = new wu0(j2, a38VarArr, i4, su0Var);
                                a38VarArr[0] = wu0Var;
                                e38.f(i4).a(wu0Var, 62);
                                return;
                            }
                            if (webPage2 instanceof TLRPC.TL_webPage) {
                                webPage = webPage2;
                            }
                            su0Var.a(webPage);
                            return;
                        }
                        su0Var.a(null);
                        return;
                    }
                }
                su0Var.a(null);
                return;
            case 4:
                z91 z91Var = (z91) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (z91Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && z91Var.b(obj6)) {
                        z91Var.a(pair, obj2);
                        fi fiVar = new fi((Object) z91Var, (Object) pair, obj2, false, (byte) 2);
                        z91Var = z91Var;
                        pair = pair;
                        an.h3(fiVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    z91Var.f(i5, obj6, longValue, new y91(z91Var, pair, obj2, i5, obj6));
                    return;
                }
                z91Var.a(pair, obj2);
                an.h3(new fi((Object) z91Var, (Object) pair, obj2, true, (byte) 2));
                return;
            case 5:
                df[] dfVarArr = (df[]) obj5;
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    dfVar.dismiss();
                    dfVarArr[0] = null;
                }
                if (tL_error5 != null) {
                    x51.b0(eVar).g0(tL_error5, false);
                    return;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        sw2.v(null, 2131751828, x51.b0(eVar), 2131624084, 36);
                        return;
                    } else if (!arrayList.isEmpty()) {
                        eVar.showDialog(new it2(eVar, 0L, arrayList, new f91(eVar, chat2, i, (byte) 1)));
                        return;
                    } else {
                        x51.b0(eVar).Q(2131624084, 36, "").j();
                        return;
                    }
                } else {
                    return;
                }
            case 6:
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj5;
                f31 f31Var = (f31) obj4;
                df dfVar2 = (df) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error6 == null) {
                    kq7.w1(i).f4(updates2, false);
                }
                an.h3(new xq1(eVar2, tL_error6, f31Var, dfVar2));
                return;
            case 7:
                wde wdeVar = (wde) obj2;
                ((y08) obj5).h1(i, (u08) obj4, (Context) obj3, (ArrayList) obj);
                return;
            case 8:
                Context context = (Context) obj4;
                d01 d01Var = (d01) obj3;
                m6c m6cVar = (m6c) obj;
                String str = (String) obj2;
                ((z71) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = qo6.M0(2131747197, null);
                        df dfVar3 = alertDialog$Builder.a;
                        dfVar3.V = M0;
                        dfVar3.X = qo6.M0(2131747198, null);
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        dfVar3.setOnDismissListener(new n1(d01Var, (byte) 28));
                        alertDialog$Builder.o();
                        return;
                    }
                    org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                    if (T != null) {
                        if (str != null) {
                            new x51(d01Var.H, d01Var.K0).f0(str, false);
                            return;
                        } else if (m6cVar != null) {
                            kq7.w1(i).C4(0L, "SETUP_PASSKEY");
                            if (T instanceof PasskeysActivity) {
                                d01Var.dismiss();
                                ((PasskeysActivity) T).h0(m6cVar);
                                return;
                            } else if (T instanceof PrivacySettingsActivity) {
                                d01Var.dismiss();
                                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) T;
                                ArrayList arrayList2 = privacySettingsActivity.e;
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(m6cVar);
                                privacySettingsActivity.N0(true);
                                T.presentFragment(new PasskeysActivity(arrayList2));
                                return;
                            } else {
                                ConnectionsManager.getInstance(i).sendRequestTyped(new asc((byte) 5), new oc((byte) 0), new o(d01Var, m6cVar, str, (byte) 26));
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 9:
                boolean[] zArr = (boolean[]) obj5;
                Context context2 = (Context) obj4;
                krd krdVar = (krd) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    h55.c(i6).j(l2.longValue(), new he6((byte) 1, i6, zArr, context2, krdVar, str2));
                    return;
                }
                zArr[0] = false;
                return;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                jhe jheVar = (jhe) obj3;
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (!zArr2[0]) {
                    if (str3 != null) {
                        arrayList3.set(i, str3);
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            if (arrayList3.get(i7) == null) {
                                return;
                            }
                        }
                        zArr2[0] = true;
                        jheVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        return;
                    }
                    zArr2[0] = true;
                    jheVar.a(null, bool);
                    return;
                }
                return;
            default:
                krd krdVar2 = (krd) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(pxe.x0(i, j3, krdVar2));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public e(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = i;
        this.c = obj2;
        this.e = obj3;
    }

    public e(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public e(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }
}
