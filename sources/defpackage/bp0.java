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
public final class bp0 implements nhc {
    public final byte a;
    public final Object b;
    public final Object c;

    public bp0(Object obj, Object obj2, byte b) {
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
        yfb yfbVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                fp0 fp0Var = (fp0) this.b;
                lhc lhcVar = (lhc) this.c;
                Boolean bool = (Boolean) obj;
                rj0 rj0Var = (rj0) obj2;
                sj0 sj0Var = (sj0) obj3;
                fp0Var.getClass();
                if (rj0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            sj0Var = fp0Var.g(true);
                        }
                        String str4 = fp0Var.g;
                        if (sj0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(sj0Var.b.doFinal(Utilities.v(fp0Var.g)), StandardCharsets.UTF_8) : fp0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        ae4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                lhcVar.a(bool, str3);
                return;
            case 1:
                ha2 ha2Var = (ha2) this.b;
                View view = (View) this.c;
                ha2Var.getClass();
                ha2Var.F0 = ((Boolean) obj).booleanValue();
                ha2Var.H0 = ((Boolean) obj2).booleanValue();
                ha2Var.I0 = ((Boolean) obj3).booleanValue();
                wb0 wb0Var = ha2Var.e;
                if (ha2Var.F0) {
                    f = 16.0f;
                } else {
                    f = 32.0f;
                }
                int M = gl.M(f);
                if (wb0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = wb0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(wb0Var.getRoundRadius()[0], M);
                    wb0Var.y = ofInt;
                    ofInt.addUpdateListener(new me0(wb0Var, (byte) 0));
                    wb0Var.y.setDuration(200L);
                    wb0Var.y.start();
                }
                ((vpb) view).setChecked(ha2Var.F0);
                ha2Var.t0(false, true);
                if (!ha2Var.O0) {
                    TLRPC.Chat chat = ha2Var.x0;
                    if (chat.forum != ha2Var.F0 || chat.forum_tabs != ha2Var.H0 || chat.forum_sidebar != ha2Var.I0) {
                        if (!ae2.T(chat) && ha2Var.F0) {
                            Context parentActivity = ha2Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.H1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                hd hdVar = new hd(3, null, parentActivity);
                                ha2Var.O0 = true;
                                hdVar.q(250L);
                                ha2Var.getMessagesController().R(ha2Var.getParentActivity(), ha2Var.w0, ha2Var, new r82(ha2Var, hdVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        TLRPC.Chat chat2 = ha2Var.x0;
                        if (chat2.forum_tabs != ha2Var.H0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (chat2.forum_sidebar == ha2Var.I0) {
                            z2 = false;
                        }
                        ha2Var.getMessagesController().o5(ha2Var.w0, ha2Var.F0, ha2Var.H0, ha2Var.I0);
                        TLRPC.Chat chat3 = ha2Var.x0;
                        chat3.forum = ha2Var.F0;
                        chat3.forum_tabs = ha2Var.H0;
                        chat3.forum_sidebar = ha2Var.I0;
                        if (z || z2) {
                            ha2Var.u0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                lhc lhcVar2 = (lhc) this.c;
                TL_wallet.secretPhraseParts secretphraseparts = (TL_wallet.secretPhraseParts) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) obj3;
                if (secretphraseparts == null) {
                    c.m("getSecretPhrase: no secret parts: ".concat((tL_error == null || (r1 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (tL_error != null && (str = tL_error.text) != null) {
                        str2 = str;
                    }
                    lhcVar2.a(null, str2);
                    return;
                }
                final z45 z45Var = new z45(lhcVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.m("getSecretPhrase: no secret parts, zero dcs");
                    z45Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final hd hdVar2 = new hd(3, null, c.C());
                hdVar2.q(500L);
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
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fetchencryptedsecretphrasepart, new hc((byte) 0), new lhc() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            z45 z45Var2 = z45Var;
                            hd hdVar3 = hdVar2;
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
                            p pVar = new p(cVar2, hdVar3, z45Var2, (byte) 19);
                            for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                if (encryptedsecretphrasepart == null) {
                                    TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                    StringBuilder l = mm9.l(i5, "getSecretPhrase: part ", ": ");
                                    String str5 = tL_error2.text;
                                    String str6 = "NULL_ERROR";
                                    if (str5 == null) {
                                        str5 = "NULL_ERROR";
                                    }
                                    l.append(str5);
                                    c.m(l.toString());
                                    String str7 = tL_error2.text;
                                    if (str7 != null) {
                                        str6 = str7;
                                    }
                                    pVar.a(null, str6);
                                    return;
                                } else if (encryptedsecretphrasepart.data.length < 33) {
                                    StringBuilder l2 = mm9.l(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    l2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                    l2.append(")");
                                    c.m(l2.toString());
                                    pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.c(new md7(cVar2, encryptedsecretphrasepartArr2, j4, pVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                oyc oycVar = (oyc) this.c;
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
                    oycVar.a(str2);
                    return;
                }
                cVar2.C0(walletState);
                oycVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                yv9 yv9Var = (yv9) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP3 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error3 != null) {
                    String str7 = tL_error3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    yv9Var.a(str2);
                    return;
                }
                cVar3.C0(walletState2);
                cVar3.c0();
                yv9Var.a(null);
                return;
            case 5:
                k98 k98Var = (k98) this.b;
                tc6 tc6Var = (tc6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = k98Var.O;
                if (((Boolean) obj2).booleanValue()) {
                    TL_phone.deleteGroupCallParticipantMessages deletegroupcallparticipantmessages = new TL_phone.deleteGroupCallParticipantMessages();
                    deletegroupcallparticipantmessages.call = k98Var.P;
                    deletegroupcallparticipantmessages.participant = fg7.s1(i2).j1(tc6Var.c);
                    deletegroupcallparticipantmessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallparticipantmessages, null);
                    long j4 = tc6Var.c;
                    ArrayList arrayList2 = k98Var.r;
                    ArrayList arrayList3 = k98Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((tc6) arrayList2.get(i3)).c == j4) {
                            tc6 tc6Var2 = (tc6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((uc6) arrayList3.get(i4)).f.contains(tc6Var2)) {
                                        ((uc6) arrayList3.get(i4)).f.remove(tc6Var2);
                                        if (((uc6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            k98Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            k98Var.e.O(true);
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
                        Collections.sort(arrayList3, new i13(k98Var, (byte) 27));
                        k98Var.n.O(true);
                        k98Var.s();
                    }
                } else {
                    j = 0;
                    TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                    deletegroupcallmessages.call = k98Var.P;
                    deletegroupcallmessages.messages.add(Integer.valueOf(tc6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallmessages, null);
                    k98Var.b(tc6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (k98Var.N >= j) {
                        fg7.s1(i2).u(k98Var.N);
                        return;
                    } else {
                        fg7.s1(i2).c0(-k98Var.N, fg7.s1(i2).j1(tc6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                kgb kgbVar = (kgb) this.b;
                kc1 kc1Var = (kc1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                ugb ugbVar = kgbVar.S1;
                jgb jgbVar = ugbVar.Y0;
                if (jgbVar != null) {
                    jgbVar.P = false;
                    jgbVar.b();
                    jgb jgbVar2 = ugbVar.Y0;
                    jgbVar2.m(0L);
                    nxb nxbVar = jgbVar2.G;
                    if (nxbVar != null) {
                        nxbVar.setProgress(0L);
                    }
                }
                cdb cdbVar = ugbVar.L1;
                if (cdbVar != null) {
                    cdbVar.o0 = file;
                    cdbVar.p0 = str8;
                    cdbVar.q0 = l.longValue();
                    cdb cdbVar2 = ugbVar.L1;
                    cdbVar2.s0 = 0.0f;
                    cdbVar2.t0 = 1.0f;
                    cdbVar2.r0 = 0L;
                    cdbVar2.u0 = 1.0f;
                    ugbVar.t();
                    if (ugbVar.Y0 != null && (yfbVar = ugbVar.w1) != null) {
                        iu9 j0 = yfbVar.j0(ugbVar.L1.p0, true);
                        kgbVar.setHasRoundVideo(true);
                        ugbVar.Y0.s(ugbVar.L1, j0, true);
                        gl.r(kc1Var.h);
                        kc1Var.a.destroy(true, null);
                        j0.setDraw(false);
                        kc1Var.post(new iq9(kc1Var, j0, (byte) 8));
                        return;
                    }
                    kc1Var.a(false);
                    return;
                }
                return;
        }
    }
}
