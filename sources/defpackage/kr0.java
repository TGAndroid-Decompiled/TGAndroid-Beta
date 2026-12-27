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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class kr0 implements lhe {
    public final byte a;
    public final Object b;
    public final Object c;

    public kr0(Object obj, Object obj2, byte b) {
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
        qub qubVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                or0 or0Var = (or0) this.b;
                jhe jheVar = (jhe) this.c;
                Boolean bool = (Boolean) obj;
                yl0 yl0Var = (yl0) obj2;
                zl0 zl0Var = (zl0) obj3;
                or0Var.getClass();
                if (yl0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            zl0Var = or0Var.g(true);
                        }
                        String str4 = or0Var.g;
                        if (zl0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(zl0Var.b.doFinal(Utilities.v(or0Var.g)), StandardCharsets.UTF_8) : or0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        mk4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                jheVar.a(bool, str3);
                return;
            case 1:
                cd2 cd2Var = (cd2) this.b;
                View view = (View) this.c;
                cd2Var.getClass();
                cd2Var.J0 = ((Boolean) obj).booleanValue();
                cd2Var.L0 = ((Boolean) obj2).booleanValue();
                cd2Var.M0 = ((Boolean) obj3).booleanValue();
                ee0 ee0Var = cd2Var.e;
                if (cd2Var.J0) {
                    f = 16.0f;
                } else {
                    f = 32.0f;
                }
                int M = an.M(f);
                if (ee0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = ee0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(ee0Var.getRoundRadius()[0], M);
                    ee0Var.y = ofInt;
                    ofInt.addUpdateListener(new ug0(ee0Var, (byte) 0));
                    ee0Var.y.setDuration(200L);
                    ee0Var.y.start();
                }
                ((hod) view).setChecked(cd2Var.J0);
                cd2Var.C0(false, true);
                if (!cd2Var.S0) {
                    TLRPC.Chat chat = cd2Var.B0;
                    if (chat.forum != cd2Var.J0 || chat.forum_tabs != cd2Var.L0 || chat.forum_sidebar != cd2Var.M0) {
                        if (!yg2.T(chat) && cd2Var.J0) {
                            Context parentActivity = cd2Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.N1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                df dfVar = new df(3, null, parentActivity);
                                cd2Var.S0 = true;
                                dfVar.r(250L);
                                cd2Var.getMessagesController().R(cd2Var.getParentActivity(), cd2Var.A0, cd2Var, new eb2(cd2Var, dfVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        TLRPC.Chat chat2 = cd2Var.B0;
                        if (chat2.forum_tabs != cd2Var.L0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (chat2.forum_sidebar == cd2Var.M0) {
                            z2 = false;
                        }
                        cd2Var.getMessagesController().v5(cd2Var.A0, cd2Var.J0, cd2Var.L0, cd2Var.M0);
                        TLRPC.Chat chat3 = cd2Var.B0;
                        chat3.forum = cd2Var.J0;
                        chat3.forum_tabs = cd2Var.L0;
                        chat3.forum_sidebar = cd2Var.M0;
                        if (z || z2) {
                            cd2Var.D0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                jhe jheVar2 = (jhe) this.c;
                xqc xqcVar = (xqc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                b4c b4cVar = (b4c) obj3;
                if (xqcVar == null) {
                    c.o("getSecretPhrase: no secret parts: ".concat((tL_error == null || (r1 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (tL_error != null && (str = tL_error.text) != null) {
                        str2 = str;
                    }
                    jheVar2.a(null, str2);
                    return;
                }
                final ae5 ae5Var = new ae5(jheVar2, (byte) 0);
                ArrayList<Integer> arrayList = xqcVar.dcs;
                if (arrayList.size() <= 0) {
                    c.o("getSecretPhrase: no secret parts, zero dcs");
                    ae5Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final df dfVar2 = new df(3, null, c.E());
                dfVar2.r(500L);
                final long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                final boolean[] zArr = new boolean[arrayList.size()];
                final rqc[] rqcVarArr = new rqc[arrayList.size()];
                final TLRPC.TL_error[] tL_errorArr = new TLRPC.TL_error[arrayList.size()];
                for (final int i = 0; i < arrayList.size(); i++) {
                    final int intValue = arrayList.get(i).intValue();
                    c.V("getSecretPhrase: requesting " + i + " part from dc" + intValue);
                    ?? tLMethod = new TLMethod();
                    tLMethod.token = xqcVar.token;
                    tLMethod.public_key = key_to_public_key;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(tLMethod, new oc((byte) 0), new jhe() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            rqc[] rqcVarArr2 = rqcVarArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            ae5 ae5Var2 = ae5Var;
                            df dfVar3 = dfVar2;
                            boolean z3 = true;
                            zArr2[i2] = true;
                            rqcVarArr2[i2] = (rqc) obj4;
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
                            o oVar = new o(cVar2, dfVar3, ae5Var2, (byte) 19);
                            for (int i5 = 0; i5 < rqcVarArr2.length; i5++) {
                                rqc rqcVar = rqcVarArr2[i5];
                                if (rqcVar == null) {
                                    TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                    StringBuilder l = ayb.l(i5, "getSecretPhrase: part ", ": ");
                                    String str5 = tL_error2.text;
                                    String str6 = "NULL_ERROR";
                                    if (str5 == null) {
                                        str5 = "NULL_ERROR";
                                    }
                                    l.append(str5);
                                    c.o(l.toString());
                                    String str7 = tL_error2.text;
                                    if (str7 != null) {
                                        str6 = str7;
                                    }
                                    oVar.a(null, str6);
                                    return;
                                } else if (rqcVar.data.length < 33) {
                                    StringBuilder l2 = ayb.l(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    l2.append(rqcVarArr2[i5].data.length);
                                    l2.append(")");
                                    c.o(l2.toString());
                                    oVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.b(new sn7(cVar2, rqcVarArr2, j4, oVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                c0f c0fVar = (c0f) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                b4c b4cVar2 = (b4c) obj3;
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
                    c0fVar.a(str2);
                    return;
                }
                cVar2.G0(walletState);
                c0fVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                xze xzeVar = (xze) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                b4c b4cVar3 = (b4c) obj3;
                if (tL_error3 != null) {
                    String str7 = tL_error3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    xzeVar.a(str2);
                    return;
                }
                cVar3.G0(walletState2);
                cVar3.f0();
                xzeVar.a(null);
                return;
            case 5:
                tl8 tl8Var = (tl8) this.b;
                om6 om6Var = (om6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = tl8Var.R;
                if (((Boolean) obj2).booleanValue()) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.call = tl8Var.S;
                    tLMethod2.participant = kq7.w1(i2).n1(om6Var.c);
                    tLMethod2.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, null);
                    long j4 = om6Var.c;
                    ArrayList arrayList2 = tl8Var.r;
                    ArrayList arrayList3 = tl8Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((om6) arrayList2.get(i3)).c == j4) {
                            om6 om6Var2 = (om6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((pm6) arrayList3.get(i4)).f.contains(om6Var2)) {
                                        ((pm6) arrayList3.get(i4)).f.remove(om6Var2);
                                        if (((pm6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            tl8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            tl8Var.e.O(true);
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
                        Collections.sort(arrayList3, new v43(tl8Var));
                        tl8Var.n.O(true);
                        tl8Var.s();
                    }
                } else {
                    j = 0;
                    tfd tfdVar = new tfd();
                    tfdVar.call = tl8Var.S;
                    tfdVar.messages.add(Integer.valueOf(om6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(tfdVar, null);
                    tl8Var.b(om6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (tl8Var.Q >= j) {
                        kq7.w1(i2).u(tl8Var.Q);
                        return;
                    } else {
                        kq7.w1(i2).d0(-tl8Var.Q, kq7.w1(i2).n1(om6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                cvb cvbVar = (cvb) this.b;
                ve1 ve1Var = (ve1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                lvb lvbVar = cvbVar.V1;
                bvb bvbVar = lvbVar.b1;
                if (bvbVar != null) {
                    bvbVar.S = false;
                    bvbVar.b();
                    bvb bvbVar2 = lvbVar.b1;
                    bvbVar2.m(0L);
                    owd owdVar = bvbVar2.J;
                    if (owdVar != null) {
                        owdVar.setProgress(0L);
                    }
                }
                urb urbVar = lvbVar.O1;
                if (urbVar != null) {
                    urbVar.o0 = file;
                    urbVar.p0 = str8;
                    urbVar.q0 = l.longValue();
                    urb urbVar2 = lvbVar.O1;
                    urbVar2.s0 = 0.0f;
                    urbVar2.t0 = 1.0f;
                    urbVar2.r0 = 0L;
                    urbVar2.u0 = 1.0f;
                    lvbVar.t();
                    if (lvbVar.b1 != null && (qubVar = lvbVar.z1) != null) {
                        k7a d0 = qubVar.d0(lvbVar.O1.p0, true);
                        cvbVar.setHasRoundVideo(true);
                        lvbVar.b1.s(lvbVar.O1, d0, true);
                        an.r(ve1Var.h);
                        ve1Var.a.destroy(true, null);
                        d0.setDraw(false);
                        ve1Var.post(new wy9(ve1Var, d0, (byte) 13));
                        return;
                    }
                    ve1Var.a(false);
                    return;
                }
                return;
        }
    }
}
