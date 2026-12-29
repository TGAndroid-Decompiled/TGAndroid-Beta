package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class mq0 implements pbf {
    public final byte a;
    public final Object b;
    public final Object c;

    public mq0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        float f;
        boolean z;
        String str;
        long j;
        long j2;
        wkb wkbVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                qq0 qq0Var = (qq0) this.b;
                nbf nbfVar = (nbf) this.c;
                Boolean bool = (Boolean) obj;
                el0 el0Var = (el0) obj2;
                fl0 fl0Var = (fl0) obj3;
                qq0Var.getClass();
                if (el0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            fl0Var = qq0Var.g(true);
                        }
                        String str4 = qq0Var.g;
                        if (fl0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(fl0Var.b.doFinal(Utilities.w(qq0Var.g)), StandardCharsets.UTF_8) : qq0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        ug4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                nbfVar.a(bool, str3);
                return;
            case 1:
                bb2 bb2Var = (bb2) this.b;
                View view = (View) this.c;
                bb2Var.getClass();
                bb2Var.J0 = ((Boolean) obj).booleanValue();
                bb2Var.L0 = ((Boolean) obj2).booleanValue();
                bb2Var.M0 = ((Boolean) obj3).booleanValue();
                od0 od0Var = bb2Var.e;
                if (bb2Var.J0) {
                    f = 16.0f;
                } else {
                    f = 32.0f;
                }
                int M = nm.M(f);
                if (od0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = od0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(od0Var.getRoundRadius()[0], M);
                    od0Var.y = ofInt;
                    ofInt.addUpdateListener(new bg0(od0Var, (byte) 0));
                    od0Var.y.setDuration(200L);
                    od0Var.y.start();
                }
                ((pie) view).setChecked(bb2Var.J0);
                bb2Var.C0(false, true);
                if (!bb2Var.S0) {
                    bxb bxbVar = bb2Var.B0;
                    if (bxbVar.forum != bb2Var.J0 || bxbVar.forum_tabs != bb2Var.L0 || bxbVar.forum_sidebar != bb2Var.M0) {
                        if (!qe2.T(bxbVar) && bb2Var.J0) {
                            Context parentActivity = bb2Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.N1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                ze zeVar = new ze(3, null, parentActivity);
                                bb2Var.S0 = true;
                                zeVar.r(250L);
                                bb2Var.getMessagesController().R(bb2Var.getParentActivity(), bb2Var.A0, bb2Var, new f92(bb2Var, zeVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        bxb bxbVar2 = bb2Var.B0;
                        if (bxbVar2.forum_tabs != bb2Var.L0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (bxbVar2.forum_sidebar == bb2Var.M0) {
                            z2 = false;
                        }
                        bb2Var.getMessagesController().t5(bb2Var.A0, bb2Var.J0, bb2Var.L0, bb2Var.M0);
                        bxb bxbVar3 = bb2Var.B0;
                        bxbVar3.forum = bb2Var.J0;
                        bxbVar3.forum_tabs = bb2Var.L0;
                        bxbVar3.forum_sidebar = bb2Var.M0;
                        if (z || z2) {
                            bb2Var.D0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                nbf nbfVar2 = (nbf) this.c;
                amd amdVar = (amd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                n5c n5cVar = (n5c) obj3;
                if (amdVar == null) {
                    c.o("getSecretPhrase: no secret parts: ".concat((tL_error == null || (r1 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (tL_error != null && (str = tL_error.text) != null) {
                        str2 = str;
                    }
                    nbfVar2.a(null, str2);
                    return;
                }
                final y95 y95Var = new y95(nbfVar2, (byte) 0);
                ArrayList<Integer> arrayList = amdVar.dcs;
                if (arrayList.size() <= 0) {
                    c.o("getSecretPhrase: no secret parts, zero dcs");
                    y95Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final ze zeVar2 = new ze(3, null, c.E());
                zeVar2.r(500L);
                final long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                final boolean[] zArr = new boolean[arrayList.size()];
                final uld[] uldVarArr = new uld[arrayList.size()];
                final TLRPC.TL_error[] tL_errorArr = new TLRPC.TL_error[arrayList.size()];
                for (final int i = 0; i < arrayList.size(); i++) {
                    final int intValue = arrayList.get(i).intValue();
                    c.V("getSecretPhrase: requesting " + i + " part from dc" + intValue);
                    ?? tLMethod = new TLMethod();
                    tLMethod.token = amdVar.token;
                    tLMethod.public_key = key_to_public_key;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod, new lc((byte) 0), new nbf() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            uld[] uldVarArr2 = uldVarArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            y95 y95Var2 = y95Var;
                            ze zeVar3 = zeVar2;
                            boolean z3 = true;
                            zArr2[i2] = true;
                            uldVarArr2[i2] = (uld) obj4;
                            tL_errorArr2[i2] = (TLRPC.TL_error) obj5;
                            c.V("getSecretPhrase: received " + i2 + " part from dc" + i3);
                            for (int i4 = 0; i4 < zArr2.length; i4++) {
                                if (!zArr2[i4]) {
                                    z3 = false;
                                }
                            }
                            if (!z3) {
                                return;
                            }
                            c.V("getSecretPhrase: received all parts");
                            p pVar = new p(cVar2, zeVar3, y95Var2, (byte) 19);
                            for (int i5 = 0; i5 < uldVarArr2.length; i5++) {
                                uld uldVar = uldVarArr2[i5];
                                if (uldVar == null) {
                                    TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                    StringBuilder m = mob.m(i5, "getSecretPhrase: part ", ": ");
                                    String str5 = tL_error2.text;
                                    String str6 = "NULL_ERROR";
                                    if (str5 == null) {
                                        str5 = "NULL_ERROR";
                                    }
                                    m.append(str5);
                                    c.o(m.toString());
                                    String str7 = tL_error2.text;
                                    if (str7 != null) {
                                        str6 = str7;
                                    }
                                    pVar.a(null, str6);
                                    return;
                                } else if (uldVar.data.length < 33) {
                                    StringBuilder m2 = mob.m(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    m2.append(uldVarArr2[i5].data.length);
                                    m2.append(")");
                                    c.o(m2.toString());
                                    pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.b(new qh7(cVar2, uldVarArr2, j4, pVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                iuf iufVar = (iuf) this.c;
                u4d u4dVar = (u4d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                n5c n5cVar2 = (n5c) obj3;
                if (tL_error2 != null) {
                    String str5 = tL_error2.text;
                    if (str5 == null) {
                        str5 = "NULL_ERROR";
                    }
                    c.o("failed to disable backup: ".concat(str5));
                    String str6 = tL_error2.text;
                    if (str6 != null) {
                        str2 = str6;
                    }
                    iufVar.a(str2);
                    return;
                }
                cVar2.G0(u4dVar);
                iufVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                duf dufVar = (duf) this.c;
                u4d u4dVar2 = (u4d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                n5c n5cVar3 = (n5c) obj3;
                if (tL_error3 != null) {
                    String str7 = tL_error3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    dufVar.a(str2);
                    return;
                }
                cVar3.G0(u4dVar2);
                cVar3.f0();
                dufVar.a(null);
                return;
            case 5:
                if8 if8Var = (if8) this.b;
                mg6 mg6Var = (mg6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = if8Var.R;
                if (((Boolean) obj2).booleanValue()) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.call = if8Var.S;
                    tLMethod2.participant = mk7.w1(i2).n1(mg6Var.c);
                    tLMethod2.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, null);
                    long j4 = mg6Var.c;
                    ArrayList arrayList2 = if8Var.r;
                    ArrayList arrayList3 = if8Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((mg6) arrayList2.get(i3)).c == j4) {
                            mg6 mg6Var2 = (mg6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((ng6) arrayList3.get(i4)).f.contains(mg6Var2)) {
                                        ((ng6) arrayList3.get(i4)).f.remove(mg6Var2);
                                        if (((ng6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            if8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            if8Var.e.O(true);
                            i3--;
                        } else {
                            j2 = j3;
                        }
                        i3++;
                        j3 = j2;
                    }
                    j = j3;
                    if (z3) {
                        ConnectionsManager.getInstance(i2).getCurrentTime();
                        Collections.sort(arrayList3, new wf6(if8Var, (byte) 0));
                        if8Var.n.O(true);
                        if8Var.s();
                    }
                } else {
                    j = 0;
                    oae oaeVar = new oae();
                    oaeVar.call = if8Var.S;
                    oaeVar.messages.add(Integer.valueOf(mg6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(oaeVar, null);
                    if8Var.b(mg6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (if8Var.Q >= j) {
                        mk7.w1(i2).u(if8Var.Q);
                        return;
                    } else {
                        mk7.w1(i2).d0(-if8Var.Q, mk7.w1(i2).n1(mg6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                ilb ilbVar = (ilb) this.b;
                nd1 nd1Var = (nd1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                rlb rlbVar = ilbVar.V1;
                hlb hlbVar = rlbVar.b1;
                if (hlbVar != null) {
                    hlbVar.S = false;
                    hlbVar.b();
                    hlb hlbVar2 = rlbVar.b1;
                    hlbVar2.m(0L);
                    rqe rqeVar = hlbVar2.J;
                    if (rqeVar != null) {
                        rqeVar.setProgress(0L);
                    }
                }
                fib fibVar = rlbVar.O1;
                if (fibVar != null) {
                    fibVar.o0 = file;
                    fibVar.p0 = str8;
                    fibVar.q0 = l.longValue();
                    fib fibVar2 = rlbVar.O1;
                    fibVar2.s0 = 0.0f;
                    fibVar2.t0 = 1.0f;
                    fibVar2.r0 = 0L;
                    fibVar2.u0 = 1.0f;
                    rlbVar.t();
                    if (rlbVar.b1 != null && (wkbVar = rlbVar.z1) != null) {
                        uz9 d0 = wkbVar.d0(rlbVar.O1.p0, true);
                        ilbVar.setHasRoundVideo(true);
                        rlbVar.b1.s(rlbVar.O1, d0, true);
                        nm.r(nd1Var.h);
                        nd1Var.a.destroy(true, null);
                        d0.setDraw(false);
                        nd1Var.post(new po9(nd1Var, d0, (byte) 15));
                        return;
                    }
                    nd1Var.a(false);
                    return;
                }
                return;
        }
    }
}
