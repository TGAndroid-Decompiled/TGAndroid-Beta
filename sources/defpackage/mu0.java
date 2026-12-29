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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class mu0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public mu0(xfb xfbVar, TLRPC.TL_error tL_error, boolean z, long j, ubf ubfVar, ule uleVar) {
        this.a = (byte) 9;
        this.d = xfbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = ubfVar;
        this.h = uleVar;
    }

    @Override
    public final void run() {
        nn nnVar;
        SpannableStringBuilder X2;
        v41 i;
        byte b = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ru0 ru0Var = (ru0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j = this.b;
                ru0Var.getClass();
                if (tL_error == null) {
                    j6d j6dVar = (j6d) tLObject;
                    twoStepVerificationActivity.H = j6dVar;
                    TwoStepVerificationActivity.n0(j6dVar);
                    ru0Var.x0(z, j, twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                ox3 ox3Var = (ox3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j2 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((tz1) this.d).a;
                if (ox3Var != null) {
                    int selectionEnd = ox3Var.getSelectionEnd();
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
                                nnVar = new nn(document, ox3Var.getPaint().getFontMetricsInt());
                            } else {
                                nnVar = new nn(j2, ox3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                nnVar.fromEmojiKeyboard = true;
                            }
                            nnVar.cacheType = cn.f();
                            spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
                            ox3Var.setText(ox3Var.getText().insert(selectionEnd, spannableString));
                            ox3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.K3 = (byte) 0;
                    }
                }
                return;
            case 2:
                og5 og5Var = (og5) this.d;
                ze[] zeVarArr = (ze[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j3 = this.b;
                dbe dbeVar = (dbe) this.h;
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    og5Var.n1(null, j3, 3);
                    return;
                } else {
                    qk.c0(og5Var.a, tL_error2, (e) og5Var.a2.O().getFragmentStack().get(og5Var.a2.O().getFragmentStack().size() - 1), dbeVar, new Object[0]);
                    return;
                }
            case 3:
                dd6 dd6Var = (dd6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j4 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i3 = dd6Var.b;
                dd6Var.c();
                if (tLObject2 instanceof fad) {
                    fad fadVar = (fad) tLObject2;
                    mk7.w1(i3).o4(fadVar.users, false);
                    mk7.w1(i3).h4(fadVar.chats, false);
                    k2d b2 = mk7.w1(i3).b2(Long.valueOf(fadVar.peer.user_id));
                    if (b2 != null) {
                        gvf gvfVar = new gvf(b2);
                        gvfVar.s = j4;
                        gvfVar.k0 = str2;
                        gvfVar.l0 = z4;
                        gvfVar.j0 = true;
                        dd6Var.v(gvfVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    dd6.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                mk7 mk7Var = (mk7) this.d;
                i9d i9dVar = (i9d) this.e;
                sp6 sp6Var = (sp6) this.f;
                long j5 = this.b;
                ik7 ik7Var = (ik7) this.h;
                boolean z5 = this.c;
                if (i9dVar == null) {
                    sp6Var.l(j5);
                    return;
                }
                SystemClock.elapsedRealtime();
                ik7Var.a = i9dVar;
                mk7Var.getNotificationCenter().k(16, Long.valueOf(j5), i9dVar, Boolean.valueOf(z5));
                return;
            case 5:
                tg8 tg8Var = (tg8) this.d;
                final mk7 mk7Var2 = (mk7) this.e;
                final long j6 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                mk7Var2.S1().l0(j6, z6, false);
                c57 c57Var = new c57((byte) 10, false);
                c57Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b3 = r5;
                        boolean z7 = z6;
                        long j7 = j6;
                        mk7 mk7Var3 = mk7Var2;
                        switch (b3) {
                            case 0:
                                mk7Var3.S1().l0(j7, !z7, false);
                                return;
                            default:
                                mk7Var3.S1().l0(j7, z7, true);
                                return;
                        }
                    }
                };
                c57Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b3 = r5;
                        boolean z7 = z6;
                        long j7 = j6;
                        mk7 mk7Var3 = mk7Var2;
                        switch (b3) {
                            case 0:
                                mk7Var3.S1().l0(j7, !z7, false);
                                return;
                            default:
                                mk7Var3.S1().l0(j7, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    X2 = nm.X2(fj6.a0(null, null, 2131744178, jx2.m(10, str3, null)));
                } else {
                    X2 = nm.X2(fj6.a0(null, null, 2131744179, jx2.m(10, str3, null)));
                }
                o41 V = new v41(tg8Var.H0, tg8Var.f0).V(Arrays.asList(tLObject3), X2, null, c57Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                h19 h19Var = (h19) this.d;
                long j7 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = h19Var.b;
                mf2 mf2Var = new mf2(profileActivity.h1, -j7, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                mf2Var.b1 = new g19(h19Var, (an3) this.h);
                profileActivity.presentFragment(mf2Var);
                return;
            case 7:
                v4b v4bVar = (v4b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j8 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                g35 g35Var = (g35) this.h;
                z6b z6bVar = v4bVar.D2;
                if (g35Var != null) {
                    i = new v41(g35Var.c, v4bVar.K0);
                } else {
                    i = v4bVar.i();
                }
                v38.e(v4bVar.getContext(), v4bVar.a, tL_starGiftUnique, j8, tL_textWithEntities, !z8, v4bVar.K0, new u1b(v4bVar, g35Var, (byte) 1), i, new v1b(v4bVar, g35Var, (byte) 1), new w1b(z6bVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                h7b h7bVar = (h7b) this.d;
                ubf ubfVar = (ubf) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!h7bVar.e) {
                    h7b.c("NO_BALANCE");
                    ubfVar.a(null);
                    return;
                }
                h7bVar.E(starGift, j9, tL_textWithEntities2, z9, ubfVar);
                return;
            case 9:
                xfb xfbVar = (xfb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j10 = this.b;
                ubf ubfVar2 = (ubf) this.f;
                ule uleVar = (ule) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            mk7 w1 = mk7.w1(xfbVar.a);
                            w1.I0().a(j10, new k3f(xfbVar, ubfVar2, w1, j10, (byte) 9));
                            return;
                        }
                        ubfVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e R = LaunchActivity.R();
                        if (z10 && R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, R.getContext());
                            alertDialog$Builder.a.V = fj6.M0(2131748462, null);
                            alertDialog$Builder.a.X = fj6.M0(2131748463, null);
                            h50.v(null, 2131747363, alertDialog$Builder, null);
                        }
                        ubfVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e R2 = LaunchActivity.R();
                        if (z10 && R2 != null) {
                            R2.showDialog(new dv8(R2, 14, true));
                        }
                        ubfVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        v41 Y = v41.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        ubfVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                ubfVar2.a(Boolean.TRUE);
                return;
            case 10:
                wwe wweVar = (wwe) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j11 = this.b;
                HashSet hashSet = (HashSet) this.e;
                p50 p50Var = (p50) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        sp6 sp6Var2 = new sp6();
                        cgd cgdVar = (cgd) tLObject4;
                        ArrayList l = lt4.l(cgdVar.dialogs);
                        for (int i4 = 0; i4 < cgdVar.messages.size(); i4++) {
                            sp6Var2.k(cgdVar.messages.get(i4).id, cgdVar.messages.get(i4));
                        }
                        nm.h3(new gx6(wweVar, cgdVar, j11, l, sp6Var2, hashSet, p50Var));
                        return;
                    }
                    sp6 sp6Var3 = new sp6();
                    ued uedVar = (ued) tLObject4;
                    while (b < uedVar.messages.size()) {
                        sp6Var3.k(uedVar.messages.get(b).id, uedVar.messages.get(b));
                        b++;
                    }
                    nm.h3(new yn1(wweVar, tLObject4, j11, uedVar, sp6Var3, p50Var, (byte) 7));
                    return;
                }
                return;
            default:
                x3f x3fVar = (x3f) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j12 = this.b;
                t3f t3fVar = (t3f) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (x3fVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j12));
                    if (arrayList != null) {
                        arrayList.remove(t3fVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j12));
                        }
                    }
                }
                String str5 = (String) x3fVar.getMessagesController().r4.c3.g;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    z6e z6eVar = new z6e();
                    int i5 = z6eVar.flags;
                    if (z12) {
                        z6eVar.flags = i5 | 2;
                        z6eVar.text.addAll(t3fVar.c);
                    } else {
                        z6eVar.flags = i5 | 1;
                        z6eVar.peer = x3fVar.getMessagesController().n1(j12);
                        z6eVar.id = t3fVar.b;
                    }
                    if (x3fVar.x.contains(Long.valueOf(j12))) {
                        z6eVar.ref = "news";
                    }
                    z6eVar.to_lang = x3f.J(t3fVar.e);
                    int sendRequest = x3fVar.getConnectionsManager().sendRequest(z6eVar, new ju0(x3fVar, t3fVar, z12, j12, hashSet2, (byte) 6));
                    synchronized (x3fVar) {
                        t3fVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = t3fVar.e;
                while (i2 < t3fVar.b.size()) {
                    String str7 = str6;
                    h2f.z0(((TLRPC.TL_textWithEntities) t3fVar.c.get(i2)).text, null, str7, new c3f(x3fVar, (rbf) t3fVar.d.get(i2), z12, ((Integer) t3fVar.b.get(i2)).intValue(), str6, j12, (byte) 0));
                    i2++;
                    str6 = str7;
                }
                return;
        }
    }

    public mu0(tz1 tz1Var, ox3 ox3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = tz1Var;
        this.e = ox3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public mu0(og5 og5Var, ze[] zeVarArr, boolean z, TLRPC.TL_error tL_error, long j, dbe dbeVar) {
        this.a = (byte) 2;
        this.d = og5Var;
        this.f = zeVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = dbeVar;
    }

    public mu0(dd6 dd6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = dd6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public mu0(tg8 tg8Var, mk7 mk7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = tg8Var;
        this.e = mk7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public mu0(h19 h19Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, an3 an3Var) {
        this.a = (byte) 6;
        this.d = h19Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = an3Var;
    }

    public mu0(ru0 ru0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = ru0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public mu0(wwe wweVar, TLObject tLObject, boolean z, long j, HashSet hashSet, p50 p50Var) {
        this.a = (byte) 10;
        this.d = wweVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = p50Var;
    }

    public mu0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public mu0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
