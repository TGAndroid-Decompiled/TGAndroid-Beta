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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class pq0 implements tvc {
    public final byte a;
    public final Object b;
    public final Object c;

    public pq0(Object obj, Object obj2, byte b) {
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
        vsb vsbVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                tq0 tq0Var = (tq0) this.b;
                rvc rvcVar = (rvc) this.c;
                Boolean bool = (Boolean) obj;
                bl0 bl0Var = (bl0) obj2;
                cl0 cl0Var = (cl0) obj3;
                tq0Var.getClass();
                if (bl0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            cl0Var = tq0Var.g(true);
                        }
                        String str4 = tq0Var.g;
                        if (cl0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(cl0Var.b.doFinal(Utilities.v(tq0Var.g)), StandardCharsets.UTF_8) : tq0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                rvcVar.a(bool, str3);
                return;
            case 1:
                ic2 ic2Var = (ic2) this.b;
                View view = (View) this.c;
                ic2Var.getClass();
                ic2Var.I0 = ((Boolean) obj).booleanValue();
                ic2Var.K0 = ((Boolean) obj2).booleanValue();
                ic2Var.L0 = ((Boolean) obj3).booleanValue();
                gd0 gd0Var = ic2Var.e;
                if (ic2Var.I0) {
                    f = 16.0f;
                } else {
                    f = 32.0f;
                }
                int M = cm.M(f);
                if (gd0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = gd0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(gd0Var.getRoundRadius()[0], M);
                    gd0Var.y = ofInt;
                    ofInt.addUpdateListener(new wf0(gd0Var, (byte) 0));
                    gd0Var.y.setDuration(200L);
                    gd0Var.y.start();
                }
                ((b3c) view).setChecked(ic2Var.I0);
                ic2Var.C0(false, true);
                if (!ic2Var.R0) {
                    TLRPC.Chat chat = ic2Var.A0;
                    if (chat.forum != ic2Var.I0 || chat.forum_tabs != ic2Var.K0 || chat.forum_sidebar != ic2Var.L0) {
                        if (!dg2.T(chat) && ic2Var.I0) {
                            Context parentActivity = ic2Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.L1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                ee eeVar = new ee(3, null, parentActivity);
                                ic2Var.R0 = true;
                                eeVar.r(250L);
                                ic2Var.getMessagesController().R(ic2Var.getParentActivity(), ic2Var.z0, ic2Var, new oa2(ic2Var, eeVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        TLRPC.Chat chat2 = ic2Var.A0;
                        if (chat2.forum_tabs != ic2Var.K0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (chat2.forum_sidebar == ic2Var.L0) {
                            z2 = false;
                        }
                        ic2Var.getMessagesController().p5(ic2Var.z0, ic2Var.I0, ic2Var.K0, ic2Var.L0);
                        TLRPC.Chat chat3 = ic2Var.A0;
                        chat3.forum = ic2Var.I0;
                        chat3.forum_tabs = ic2Var.K0;
                        chat3.forum_sidebar = ic2Var.L0;
                        if (z || z2) {
                            ic2Var.D0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                rvc rvcVar2 = (rvc) this.c;
                TL_wallet.secretPhraseParts secretphraseparts = (TL_wallet.secretPhraseParts) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) obj3;
                if (secretphraseparts == null) {
                    c.m("getSecretPhrase: no secret parts: ".concat((tL_error == null || (r1 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (tL_error != null && (str = tL_error.text) != null) {
                        str2 = str;
                    }
                    rvcVar2.a(null, str2);
                    return;
                }
                final vc5 vc5Var = new vc5(rvcVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.m("getSecretPhrase: no secret parts, zero dcs");
                    vc5Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final ee eeVar2 = new ee(3, null, c.C());
                eeVar2.r(500L);
                final long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                final boolean[] zArr = new boolean[arrayList.size()];
                final TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr = new TL_wallet.encryptedSecretPhrasePart[arrayList.size()];
                final TLRPC.TL_error[] tL_errorArr = new TLRPC.TL_error[arrayList.size()];
                for (final int i = 0; i < arrayList.size(); i++) {
                    final int intValue = arrayList.get(i).intValue();
                    c.S("getSecretPhrase: requesting " + i + " part from dc" + intValue);
                    TL_wallet.fetchEncryptedSecretPhrasePart fetchencryptedsecretphrasepart = new TL_wallet.fetchEncryptedSecretPhrasePart();
                    fetchencryptedsecretphrasepart.token = secretphraseparts.token;
                    fetchencryptedsecretphrasepart.public_key = key_to_public_key;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fetchencryptedsecretphrasepart, new tc((byte) 0), new rvc() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            vc5 vc5Var2 = vc5Var;
                            ee eeVar3 = eeVar2;
                            boolean z3 = true;
                            zArr2[i2] = true;
                            encryptedsecretphrasepartArr2[i2] = (TL_wallet.encryptedSecretPhrasePart) obj4;
                            tL_errorArr2[i2] = (TLRPC.TL_error) obj5;
                            c.S("getSecretPhrase: received " + i2 + " part from dc" + i3);
                            for (int i4 = 0; i4 < zArr2.length; i4++) {
                                if (!zArr2[i4]) {
                                    z3 = false;
                                }
                            }
                            if (!z3) {
                                return;
                            }
                            c.S("getSecretPhrase: received all parts");
                            o oVar = new o(cVar2, eeVar3, vc5Var2, (byte) 19);
                            for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                if (encryptedsecretphrasepart == null) {
                                    TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                    StringBuilder m = le9.m(i5, "getSecretPhrase: part ", ": ");
                                    String str5 = tL_error2.text;
                                    String str6 = "NULL_ERROR";
                                    if (str5 == null) {
                                        str5 = "NULL_ERROR";
                                    }
                                    m.append(str5);
                                    c.m(m.toString());
                                    String str7 = tL_error2.text;
                                    if (str7 != null) {
                                        str6 = str7;
                                    }
                                    oVar.a(null, str6);
                                    return;
                                } else if (encryptedsecretphrasepart.data.length < 33) {
                                    StringBuilder m2 = le9.m(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    m2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                    m2.append(")");
                                    c.m(m2.toString());
                                    oVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.b(new jm7(cVar2, encryptedsecretphrasepartArr2, j4, oVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                ged gedVar = (ged) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error2 != null) {
                    String str5 = tL_error2.text;
                    if (str5 == null) {
                        str5 = "NULL_ERROR";
                    }
                    c.m("failed to disable backup: ".concat(str5));
                    String str6 = tL_error2.text;
                    if (str6 != null) {
                        str2 = str6;
                    }
                    gedVar.a(str2);
                    return;
                }
                cVar2.D0(walletState);
                gedVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                tv9 tv9Var = (tv9) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP3 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error3 != null) {
                    String str7 = tL_error3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    tv9Var.a(str2);
                    return;
                }
                cVar3.D0(walletState2);
                cVar3.c0();
                tv9Var.a(null);
                return;
            case 5:
                mk8 mk8Var = (mk8) this.b;
                ml6 ml6Var = (ml6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = mk8Var.R;
                if (((Boolean) obj2).booleanValue()) {
                    TL_phone.deleteGroupCallParticipantMessages deletegroupcallparticipantmessages = new TL_phone.deleteGroupCallParticipantMessages();
                    deletegroupcallparticipantmessages.call = mk8Var.S;
                    deletegroupcallparticipantmessages.participant = ep7.s1(i2).j1(ml6Var.c);
                    deletegroupcallparticipantmessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallparticipantmessages, null);
                    long j4 = ml6Var.c;
                    ArrayList arrayList2 = mk8Var.r;
                    ArrayList arrayList3 = mk8Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((ml6) arrayList2.get(i3)).c == j4) {
                            ml6 ml6Var2 = (ml6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((nl6) arrayList3.get(i4)).f.contains(ml6Var2)) {
                                        ((nl6) arrayList3.get(i4)).f.remove(ml6Var2);
                                        if (((nl6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            mk8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            mk8Var.e.O(true);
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
                        Collections.sort(arrayList3, new a43(mk8Var));
                        mk8Var.n.O(true);
                        mk8Var.s();
                    }
                } else {
                    j = 0;
                    TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                    deletegroupcallmessages.call = mk8Var.S;
                    deletegroupcallmessages.messages.add(Integer.valueOf(ml6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallmessages, null);
                    mk8Var.b(ml6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (mk8Var.Q >= j) {
                        ep7.s1(i2).u(mk8Var.Q);
                        return;
                    } else {
                        ep7.s1(i2).c0(-mk8Var.Q, ep7.s1(i2).j1(ml6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                htb htbVar = (htb) this.b;
                be1 be1Var = (be1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                qtb qtbVar = htbVar.V1;
                gtb gtbVar = qtbVar.b1;
                if (gtbVar != null) {
                    gtbVar.S = false;
                    gtbVar.b();
                    gtb gtbVar2 = qtbVar.b1;
                    gtbVar2.m(0L);
                    fbc fbcVar = gtbVar2.J;
                    if (fbcVar != null) {
                        fbcVar.setProgress(0L);
                    }
                }
                aqb aqbVar = qtbVar.O1;
                if (aqbVar != null) {
                    aqbVar.o0 = file;
                    aqbVar.p0 = str8;
                    aqbVar.q0 = l.longValue();
                    aqb aqbVar2 = qtbVar.O1;
                    aqbVar2.s0 = 0.0f;
                    aqbVar2.t0 = 1.0f;
                    aqbVar2.r0 = 0L;
                    aqbVar2.u0 = 1.0f;
                    qtbVar.t();
                    if (qtbVar.b1 != null && (vsbVar = qtbVar.z1) != null) {
                        d6a d0 = vsbVar.d0(qtbVar.O1.p0, true);
                        htbVar.setHasRoundVideo(true);
                        qtbVar.b1.s(qtbVar.O1, d0, true);
                        cm.r(be1Var.h);
                        be1Var.a.destroy(true, null);
                        d0.setDraw(false);
                        be1Var.post(new ay9(be1Var, d0, (byte) 11));
                        return;
                    }
                    be1Var.a(false);
                    return;
                }
                return;
        }
    }
}
