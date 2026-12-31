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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class eq0 implements tjf {
    public final byte a;
    public final Object b;
    public final Object c;

    public eq0(Object obj, Object obj2, byte b) {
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
        sdb sdbVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                iq0 iq0Var = (iq0) this.b;
                rjf rjfVar = (rjf) this.c;
                Boolean bool = (Boolean) obj;
                yk0 yk0Var = (yk0) obj2;
                zk0 zk0Var = (zk0) obj3;
                iq0Var.getClass();
                if (yk0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            zk0Var = iq0Var.g(true);
                        }
                        String str4 = iq0Var.g;
                        if (zk0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(zk0Var.b.doFinal(Utilities.w(iq0Var.g)), StandardCharsets.UTF_8) : iq0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                rjfVar.a(bool, str3);
                return;
            case 1:
                u92 u92Var = (u92) this.b;
                View view = (View) this.c;
                u92Var.getClass();
                u92Var.J0 = ((Boolean) obj).booleanValue();
                u92Var.L0 = ((Boolean) obj2).booleanValue();
                u92Var.M0 = ((Boolean) obj3).booleanValue();
                jd0 jd0Var = u92Var.e;
                if (u92Var.J0) {
                    f = 16.0f;
                } else {
                    f = 32.0f;
                }
                int M = pm.M(f);
                if (jd0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = jd0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(jd0Var.getRoundRadius()[0], M);
                    jd0Var.y = ofInt;
                    ofInt.addUpdateListener(new vf0(jd0Var, (byte) 0));
                    jd0Var.y.setDuration(200L);
                    jd0Var.y.start();
                }
                ((rre) view).setChecked(u92Var.J0);
                u92Var.B0(false, true);
                if (!u92Var.S0) {
                    iqb iqbVar = u92Var.B0;
                    if (iqbVar.forum != u92Var.J0 || iqbVar.forum_tabs != u92Var.L0 || iqbVar.forum_sidebar != u92Var.M0) {
                        if (!gd2.T(iqbVar) && u92Var.J0) {
                            Context parentActivity = u92Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.N1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                bf bfVar = new bf(3, null, parentActivity);
                                u92Var.S0 = true;
                                bfVar.r(250L);
                                u92Var.getMessagesController().R(u92Var.getParentActivity(), u92Var.A0, u92Var, new y72(u92Var, bfVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        iqb iqbVar2 = u92Var.B0;
                        if (iqbVar2.forum_tabs != u92Var.L0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (iqbVar2.forum_sidebar == u92Var.M0) {
                            z2 = false;
                        }
                        u92Var.getMessagesController().t5(u92Var.A0, u92Var.J0, u92Var.L0, u92Var.M0);
                        iqb iqbVar3 = u92Var.B0;
                        iqbVar3.forum = u92Var.J0;
                        iqbVar3.forum_tabs = u92Var.L0;
                        iqbVar3.forum_sidebar = u92Var.M0;
                        if (z || z2) {
                            u92Var.C0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                rjf rjfVar2 = (rjf) this.c;
                zud zudVar = (zud) obj;
                jxb jxbVar = (jxb) obj2;
                r0c r0cVar = (r0c) obj3;
                if (zudVar == null) {
                    c.o("getSecretPhrase: no secret parts: ".concat((jxbVar == null || (r1 = jxbVar.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (jxbVar != null && (str = jxbVar.text) != null) {
                        str2 = str;
                    }
                    rjfVar2.a(null, str2);
                    return;
                }
                final f75 f75Var = new f75(rjfVar2, (byte) 0);
                ArrayList<Integer> arrayList = zudVar.dcs;
                if (arrayList.size() <= 0) {
                    c.o("getSecretPhrase: no secret parts, zero dcs");
                    f75Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final bf bfVar2 = new bf(3, null, c.E());
                bfVar2.r(500L);
                final long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                final boolean[] zArr = new boolean[arrayList.size()];
                final sud[] sudVarArr = new sud[arrayList.size()];
                final jxb[] jxbVarArr = new jxb[arrayList.size()];
                for (final int i = 0; i < arrayList.size(); i++) {
                    final int intValue = arrayList.get(i).intValue();
                    c.V("getSecretPhrase: requesting " + i + " part from dc" + intValue);
                    ?? tLMethod = new TLMethod();
                    tLMethod.token = zudVar.token;
                    tLMethod.public_key = key_to_public_key;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod, new mc((byte) 0), new rjf() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            sud[] sudVarArr2 = sudVarArr;
                            jxb[] jxbVarArr2 = jxbVarArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            f75 f75Var2 = f75Var;
                            bf bfVar3 = bfVar2;
                            boolean z3 = true;
                            zArr2[i2] = true;
                            sudVarArr2[i2] = (sud) obj4;
                            jxbVarArr2[i2] = (jxb) obj5;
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
                            p pVar = new p(cVar2, bfVar3, f75Var2, (byte) 19);
                            for (int i5 = 0; i5 < sudVarArr2.length; i5++) {
                                sud sudVar = sudVarArr2[i5];
                                if (sudVar == null) {
                                    jxb jxbVar2 = jxbVarArr2[i5];
                                    StringBuilder n = loa.n(i5, "getSecretPhrase: part ", ": ");
                                    String str5 = jxbVar2.text;
                                    String str6 = "NULL_ERROR";
                                    if (str5 == null) {
                                        str5 = "NULL_ERROR";
                                    }
                                    n.append(str5);
                                    c.o(n.toString());
                                    String str7 = jxbVar2.text;
                                    if (str7 != null) {
                                        str6 = str7;
                                    }
                                    pVar.a(null, str6);
                                    return;
                                } else if (sudVar.data.length < 33) {
                                    StringBuilder n2 = loa.n(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    n2.append(sudVarArr2[i5].data.length);
                                    n2.append(")");
                                    c.o(n2.toString());
                                    pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.b(new dd7(cVar2, sudVarArr2, j4, pVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                g2g g2gVar = (g2g) this.c;
                acd acdVar = (acd) obj;
                jxb jxbVar2 = (jxb) obj2;
                r0c r0cVar2 = (r0c) obj3;
                if (jxbVar2 != null) {
                    String str5 = jxbVar2.text;
                    if (str5 == null) {
                        str5 = "NULL_ERROR";
                    }
                    c.o("failed to disable backup: ".concat(str5));
                    String str6 = jxbVar2.text;
                    if (str6 != null) {
                        str2 = str6;
                    }
                    g2gVar.a(str2);
                    return;
                }
                cVar2.G0(acdVar);
                g2gVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                b2g b2gVar = (b2g) this.c;
                acd acdVar2 = (acd) obj;
                jxb jxbVar3 = (jxb) obj2;
                r0c r0cVar3 = (r0c) obj3;
                if (jxbVar3 != null) {
                    String str7 = jxbVar3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    b2gVar.a(str2);
                    return;
                }
                cVar3.G0(acdVar2);
                cVar3.f0();
                b2gVar.a(null);
                return;
            case 5:
                ra8 ra8Var = (ra8) this.b;
                yc6 yc6Var = (yc6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = ra8Var.R;
                if (((Boolean) obj2).booleanValue()) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.call = ra8Var.S;
                    tLMethod2.participant = gg7.w1(i2).n1(yc6Var.c);
                    tLMethod2.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, null);
                    long j4 = yc6Var.c;
                    ArrayList arrayList2 = ra8Var.r;
                    ArrayList arrayList3 = ra8Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((yc6) arrayList2.get(i3)).c == j4) {
                            yc6 yc6Var2 = (yc6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((zc6) arrayList3.get(i4)).f.contains(yc6Var2)) {
                                        ((zc6) arrayList3.get(i4)).f.remove(yc6Var2);
                                        if (((zc6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            ra8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            ra8Var.e.O(true);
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
                        Collections.sort(arrayList3, new ic6(ra8Var, (byte) 0));
                        ra8Var.n.O(true);
                        ra8Var.s();
                    }
                } else {
                    j = 0;
                    pje pjeVar = new pje();
                    pjeVar.call = ra8Var.S;
                    pjeVar.messages.add(Integer.valueOf(yc6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(pjeVar, null);
                    ra8Var.b(yc6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (ra8Var.Q >= j) {
                        gg7.w1(i2).u(ra8Var.Q);
                        return;
                    } else {
                        gg7.w1(i2).d0(-ra8Var.Q, gg7.w1(i2).n1(yc6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                eeb eebVar = (eeb) this.b;
                yc1 yc1Var = (yc1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                neb nebVar = eebVar.V1;
                deb debVar = nebVar.b1;
                if (debVar != null) {
                    debVar.S = false;
                    debVar.b();
                    deb debVar2 = nebVar.b1;
                    debVar2.m(0L);
                    oze ozeVar = debVar2.J;
                    if (ozeVar != null) {
                        ozeVar.setProgress(0L);
                    }
                }
                bbb bbbVar = nebVar.O1;
                if (bbbVar != null) {
                    bbbVar.o0 = file;
                    bbbVar.p0 = str8;
                    bbbVar.q0 = l.longValue();
                    bbb bbbVar2 = nebVar.O1;
                    bbbVar2.s0 = 0.0f;
                    bbbVar2.t0 = 1.0f;
                    bbbVar2.r0 = 0L;
                    bbbVar2.u0 = 1.0f;
                    nebVar.t();
                    if (nebVar.b1 != null && (sdbVar = nebVar.z1) != null) {
                        wt9 d0 = sdbVar.d0(nebVar.O1.p0, true);
                        eebVar.setHasRoundVideo(true);
                        nebVar.b1.s(nebVar.O1, d0, true);
                        pm.r(yc1Var.h);
                        yc1Var.a.destroy(true, null);
                        d0.setDraw(false);
                        yc1Var.post(new cj9(yc1Var, d0, (byte) 15));
                        return;
                    }
                    yc1Var.a(false);
                    return;
                }
                return;
        }
    }
}
