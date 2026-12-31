package defpackage;

import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bu0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public bu0(t8b t8bVar, jxb jxbVar, boolean z, long j, yjf yjfVar, wue wueVar) {
        this.a = (byte) 9;
        this.d = t8bVar;
        this.e = jxbVar;
        this.c = z;
        this.b = j;
        this.f = yjfVar;
        this.h = wueVar;
    }

    @Override
    public final void run() {
        pn pnVar;
        SpannableStringBuilder X2;
        j41 j;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                gu0 gu0Var = (gu0) this.d;
                jxb jxbVar = (jxb) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j2 = this.b;
                gu0Var.getClass();
                if (jxbVar == null) {
                    led ledVar = (led) tLObject;
                    twoStepVerificationActivity.H = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    gu0Var.w0(z, j2, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                xv3 xv3Var = (xv3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((ry1) this.d).a;
                if (xv3Var != null) {
                    int selectionEnd = xv3Var.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        try {
                            chatActivityEnterView.K3 = (byte) 2;
                            if (str == null) {
                                str = "😀";
                            }
                            SpannableString spannableString = new SpannableString(str);
                            if (document != null) {
                                pnVar = new pn(document, xv3Var.getPaint().getFontMetricsInt());
                            } else {
                                pnVar = new pn(j3, xv3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                pnVar.fromEmojiKeyboard = true;
                            }
                            pnVar.cacheType = en.f();
                            spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
                            xv3Var.setText(xv3Var.getText().insert(selectionEnd, spannableString));
                            xv3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.K3 = (byte) 0;
                    }
                }
                return;
            case 2:
                rd5 rd5Var = (rd5) this.d;
                bf[] bfVarArr = (bf[]) this.f;
                boolean z3 = this.c;
                jxb jxbVar2 = (jxb) this.e;
                long j4 = this.b;
                eke ekeVar = (eke) this.h;
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                bfVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(jxbVar2.text)) {
                    rd5Var.n1(null, j4, 3);
                    return;
                } else {
                    sk.c0(rd5Var.a, jxbVar2, (e) rd5Var.a2.O().getFragmentStack().get(rd5Var.a2.O().getFragmentStack().size() - 1), ekeVar, new Object[0]);
                    return;
                }
            case 3:
                p96 p96Var = (p96) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                jxb jxbVar3 = (jxb) this.e;
                int i2 = p96Var.b;
                p96Var.c();
                if (tLObject2 instanceof hid) {
                    hid hidVar = (hid) tLObject2;
                    gg7.w1(i2).o4(hidVar.users, false);
                    gg7.w1(i2).h4(hidVar.chats, false);
                    s8d b2 = gg7.w1(i2).b2(Long.valueOf(hidVar.peer.user_id));
                    if (b2 != null) {
                        e3g e3gVar = new e3g(b2);
                        e3gVar.s = j5;
                        e3gVar.k0 = str2;
                        e3gVar.l0 = z4;
                        e3gVar.j0 = true;
                        p96Var.v(e3gVar, false);
                        return;
                    }
                    return;
                } else if (jxbVar3 != null) {
                    p96.d().f0(jxbVar3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                gg7 gg7Var = (gg7) this.d;
                khd khdVar = (khd) this.e;
                bm6 bm6Var = (bm6) this.f;
                long j6 = this.b;
                cg7 cg7Var = (cg7) this.h;
                boolean z5 = this.c;
                if (khdVar == null) {
                    bm6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                cg7Var.a = khdVar;
                gg7Var.getNotificationCenter().k(16, Long.valueOf(j6), khdVar, Boolean.valueOf(z5));
                return;
            case 5:
                xb8 xb8Var = (xb8) this.d;
                final gg7 gg7Var2 = (gg7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                gg7Var2.S1().l0(j7, z6, false);
                e17 e17Var = new e17((byte) 10);
                e17Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b3 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        gg7 gg7Var3 = gg7Var2;
                        switch (b3) {
                            case 0:
                                gg7Var3.S1().l0(j8, !z7, false);
                                return;
                            default:
                                gg7Var3.S1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                e17Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b3 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        gg7 gg7Var3 = gg7Var2;
                        switch (b3) {
                            case 0:
                                gg7Var3.S1().l0(j8, !z7, false);
                                return;
                            default:
                                gg7Var3.S1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    X2 = pm.X2(rf6.a0(null, null, 2131744176, uv2.m(10, str3, null)));
                } else {
                    X2 = pm.X2(rf6.a0(null, null, 2131744177, uv2.m(10, str3, null)));
                }
                c41 V = new j41(xb8Var.H0, xb8Var.f0).V(Arrays.asList(tLObject3), X2, null, e17Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                fw8 fw8Var = (fw8) this.d;
                long j8 = this.b;
                jqb jqbVar = (jqb) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = fw8Var.b;
                ce2 ce2Var = new ce2(profileActivity.h1, -j8, jqbVar, null, null, str4, 2, true, !z7, null);
                ce2Var.b1 = new ew8(fw8Var, (jl3) this.h);
                profileActivity.presentFragment(ce2Var);
                return;
            case 7:
                zxa zxaVar = (zxa) this.d;
                nxc nxcVar = (nxc) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                q05 q05Var = (q05) this.h;
                d0b d0bVar = zxaVar.D2;
                if (q05Var != null) {
                    j = new j41(q05Var.c, zxaVar.K0);
                } else {
                    j = zxaVar.j();
                }
                mz7.e(zxaVar.getContext(), zxaVar.a, nxcVar, j9, tL_textWithEntities, !z8, zxaVar.K0, new gva(zxaVar, q05Var, (byte) 1), j, new hva(zxaVar, q05Var, (byte) 1), new iva(d0bVar, nxcVar, (byte) 1));
                return;
            case 8:
                l0b l0bVar = (l0b) this.d;
                yjf yjfVar = (yjf) this.e;
                fwc fwcVar = (fwc) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!l0bVar.e) {
                    l0b.c("NO_BALANCE");
                    yjfVar.a(null);
                    return;
                }
                l0bVar.E(fwcVar, j10, tL_textWithEntities2, z9, yjfVar);
                return;
            case 9:
                t8b t8bVar = (t8b) this.d;
                jxb jxbVar4 = (jxb) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                yjf yjfVar2 = (yjf) this.f;
                wue wueVar = (wue) this.h;
                if (jxbVar4 != null) {
                    if (jxbVar4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            gg7 w1 = gg7.w1(t8bVar.a);
                            w1.I0().j(j11, new sbf(t8bVar, yjfVar2, w1, j11, (byte) 9));
                            return;
                        }
                        yjfVar2.a(Boolean.FALSE);
                        return;
                    } else if (jxbVar4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e R = LaunchActivity.R();
                        if (z10 && R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, R.getContext());
                            alertDialog$Builder.a.V = rf6.M0(2131748462, null);
                            alertDialog$Builder.a.X = rf6.M0(2131748463, null);
                            c50.v(null, 2131747363, alertDialog$Builder, null);
                        }
                        yjfVar2.a(Boolean.FALSE);
                        return;
                    } else if (jxbVar4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e R2 = LaunchActivity.R();
                        if (z10 && R2 != null) {
                            R2.showDialog(new gq8(R2, 14, true));
                        }
                        yjfVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        j41 Y = j41.Y();
                        if (Y != null) {
                            Y.f0(jxbVar4, false);
                        }
                        yjfVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                yjfVar2.a(Boolean.TRUE);
                return;
            case 10:
                r5f r5fVar = (r5f) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                k50 k50Var = (k50) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        bm6 bm6Var2 = new bm6();
                        lod lodVar = (lod) tLObject4;
                        ArrayList l = xq4.l(lodVar.dialogs);
                        for (int i3 = 0; i3 < lodVar.messages.size(); i3++) {
                            bm6Var2.k(lodVar.messages.get(i3).id, lodVar.messages.get(i3));
                        }
                        pm.h3(new gt6(r5fVar, lodVar, j12, l, bm6Var2, hashSet, k50Var));
                        return;
                    }
                    bm6 bm6Var3 = new bm6();
                    bnd bndVar = (bnd) tLObject4;
                    while (b < bndVar.messages.size()) {
                        bm6Var3.k(bndVar.messages.get(b).id, bndVar.messages.get(b));
                        b++;
                    }
                    pm.h3(new xn1(r5fVar, tLObject4, j12, bndVar, bm6Var3, k50Var, (byte) 7));
                    return;
                }
                return;
            default:
                ecf ecfVar = (ecf) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                bcf bcfVar = (bcf) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (ecfVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(bcfVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = (String) ecfVar.getMessagesController().r4.c3.g;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    age ageVar = new age();
                    int i4 = ageVar.flags;
                    if (z12) {
                        ageVar.flags = i4 | 2;
                        ageVar.text.addAll(bcfVar.c);
                    } else {
                        ageVar.flags = i4 | 1;
                        ageVar.peer = ecfVar.getMessagesController().n1(j13);
                        ageVar.id = bcfVar.b;
                    }
                    if (ecfVar.x.contains(Long.valueOf(j13))) {
                        ageVar.ref = "news";
                    }
                    ageVar.to_lang = ecf.J(bcfVar.e);
                    int sendRequest = ecfVar.getConnectionsManager().sendRequest(ageVar, new yt0(ecfVar, bcfVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (ecfVar) {
                        bcfVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = bcfVar.e;
                while (i < bcfVar.b.size()) {
                    String str7 = str6;
                    paf.y0(((TLRPC.TL_textWithEntities) bcfVar.c.get(i)).text, null, str7, new kbf(ecfVar, (vjf) bcfVar.d.get(i), z12, ((Integer) bcfVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public bu0(ry1 ry1Var, xv3 xv3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = ry1Var;
        this.e = xv3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public bu0(rd5 rd5Var, bf[] bfVarArr, boolean z, jxb jxbVar, long j, eke ekeVar) {
        this.a = (byte) 2;
        this.d = rd5Var;
        this.f = bfVarArr;
        this.c = z;
        this.e = jxbVar;
        this.b = j;
        this.h = ekeVar;
    }

    public bu0(p96 p96Var, TLObject tLObject, long j, String str, boolean z, jxb jxbVar) {
        this.a = (byte) 3;
        this.d = p96Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = jxbVar;
    }

    public bu0(xb8 xb8Var, gg7 gg7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = xb8Var;
        this.e = gg7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public bu0(fw8 fw8Var, long j, jqb jqbVar, String str, boolean z, jl3 jl3Var) {
        this.a = (byte) 6;
        this.d = fw8Var;
        this.b = j;
        this.e = jqbVar;
        this.f = str;
        this.c = z;
        this.h = jl3Var;
    }

    public bu0(gu0 gu0Var, jxb jxbVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = gu0Var;
        this.e = jxbVar;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public bu0(r5f r5fVar, TLObject tLObject, boolean z, long j, HashSet hashSet, k50 k50Var) {
        this.a = (byte) 10;
        this.d = r5fVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = k50Var;
    }

    public bu0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public bu0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
