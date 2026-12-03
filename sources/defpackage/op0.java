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
public final class op0 implements lic {
    public final byte a;
    public final Object b;
    public final Object c;

    public op0(Object obj, Object obj2, byte b) {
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
        sgb sgbVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                sp0 sp0Var = (sp0) this.b;
                jic jicVar = (jic) this.c;
                Boolean bool = (Boolean) obj;
                fk0 fk0Var = (fk0) obj2;
                gk0 gk0Var = (gk0) obj3;
                sp0Var.getClass();
                if (fk0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            gk0Var = sp0Var.g(true);
                        }
                        String str4 = sp0Var.g;
                        if (gk0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(gk0Var.b.doFinal(Utilities.v(sp0Var.g)), StandardCharsets.UTF_8) : sp0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                jicVar.a(bool, str3);
                return;
            case 1:
                va2 va2Var = (va2) this.b;
                View view = (View) this.c;
                va2Var.getClass();
                va2Var.F0 = ((Boolean) obj).booleanValue();
                va2Var.H0 = ((Boolean) obj2).booleanValue();
                va2Var.I0 = ((Boolean) obj3).booleanValue();
                kc0 kc0Var = va2Var.e;
                if (va2Var.F0) {
                    f = 16.0f;
                } else {
                    f = 32.0f;
                }
                int M = pl.M(f);
                if (kc0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = kc0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(kc0Var.getRoundRadius()[0], M);
                    kc0Var.y = ofInt;
                    ofInt.addUpdateListener(new af0(kc0Var, (byte) 0));
                    kc0Var.y.setDuration(200L);
                    kc0Var.y.start();
                }
                ((qqb) view).setChecked(va2Var.F0);
                va2Var.u0(false, true);
                if (!va2Var.O0) {
                    TLRPC.Chat chat = va2Var.x0;
                    if (chat.forum != va2Var.F0 || chat.forum_tabs != va2Var.H0 || chat.forum_sidebar != va2Var.I0) {
                        if (!oe2.T(chat) && va2Var.F0) {
                            Context parentActivity = va2Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.H1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                qd qdVar = new qd(3, null, parentActivity);
                                va2Var.O0 = true;
                                qdVar.q(250L);
                                va2Var.getMessagesController().R(va2Var.getParentActivity(), va2Var.w0, va2Var, new f92(va2Var, qdVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        TLRPC.Chat chat2 = va2Var.x0;
                        if (chat2.forum_tabs != va2Var.H0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (chat2.forum_sidebar == va2Var.I0) {
                            z2 = false;
                        }
                        va2Var.getMessagesController().p5(va2Var.w0, va2Var.F0, va2Var.H0, va2Var.I0);
                        TLRPC.Chat chat3 = va2Var.x0;
                        chat3.forum = va2Var.F0;
                        chat3.forum_tabs = va2Var.H0;
                        chat3.forum_sidebar = va2Var.I0;
                        if (z || z2) {
                            va2Var.v0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                jic jicVar2 = (jic) this.c;
                TL_wallet.secretPhraseParts secretphraseparts = (TL_wallet.secretPhraseParts) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) obj3;
                if (secretphraseparts == null) {
                    c.m("getSecretPhrase: no secret parts: ".concat((tL_error == null || (r1 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (tL_error != null && (str = tL_error.text) != null) {
                        str2 = str;
                    }
                    jicVar2.a(null, str2);
                    return;
                }
                final u55 u55Var = new u55(jicVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.m("getSecretPhrase: no secret parts, zero dcs");
                    u55Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final qd qdVar2 = new qd(3, null, c.C());
                qdVar2.q(500L);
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
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fetchencryptedsecretphrasepart, new qc((byte) 0), new jic() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            u55 u55Var2 = u55Var;
                            qd qdVar3 = qdVar2;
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
                            p pVar = new p(cVar2, qdVar3, u55Var2, (byte) 19);
                            for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                if (encryptedsecretphrasepart == null) {
                                    TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                    StringBuilder l = ep9.l(i5, "getSecretPhrase: part ", ": ");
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
                                    StringBuilder l2 = ep9.l(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    l2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                    l2.append(")");
                                    c.m(l2.toString());
                                    pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.b(new ae7(cVar2, encryptedsecretphrasepartArr2, j4, pVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                kzc kzcVar = (kzc) this.c;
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
                    kzcVar.a(str2);
                    return;
                }
                cVar2.C0(walletState);
                kzcVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                pw9 pw9Var = (pw9) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP3 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error3 != null) {
                    String str7 = tL_error3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    pw9Var.a(str2);
                    return;
                }
                cVar3.C0(walletState2);
                cVar3.c0();
                pw9Var.a(null);
                return;
            case 5:
                ba8 ba8Var = (ba8) this.b;
                od6 od6Var = (od6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = ba8Var.O;
                if (((Boolean) obj2).booleanValue()) {
                    TL_phone.deleteGroupCallParticipantMessages deletegroupcallparticipantmessages = new TL_phone.deleteGroupCallParticipantMessages();
                    deletegroupcallparticipantmessages.call = ba8Var.P;
                    deletegroupcallparticipantmessages.participant = ah7.s1(i2).j1(od6Var.c);
                    deletegroupcallparticipantmessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallparticipantmessages, null);
                    long j4 = od6Var.c;
                    ArrayList arrayList2 = ba8Var.r;
                    ArrayList arrayList3 = ba8Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((od6) arrayList2.get(i3)).c == j4) {
                            od6 od6Var2 = (od6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((pd6) arrayList3.get(i4)).f.contains(od6Var2)) {
                                        ((pd6) arrayList3.get(i4)).f.remove(od6Var2);
                                        if (((pd6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            ba8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            ba8Var.e.O(true);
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
                        Collections.sort(arrayList3, new c23(ba8Var, (byte) 27));
                        ba8Var.n.O(true);
                        ba8Var.s();
                    }
                } else {
                    j = 0;
                    TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                    deletegroupcallmessages.call = ba8Var.P;
                    deletegroupcallmessages.messages.add(Integer.valueOf(od6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallmessages, null);
                    ba8Var.b(od6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (ba8Var.N >= j) {
                        ah7.s1(i2).u(ba8Var.N);
                        return;
                    } else {
                        ah7.s1(i2).c0(-ba8Var.N, ah7.s1(i2).j1(od6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                ehb ehbVar = (ehb) this.b;
                xc1 xc1Var = (xc1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                ohb ohbVar = ehbVar.S1;
                dhb dhbVar = ohbVar.Y0;
                if (dhbVar != null) {
                    dhbVar.P = false;
                    dhbVar.b();
                    dhb dhbVar2 = ohbVar.Y0;
                    dhbVar2.m(0L);
                    hyb hybVar = dhbVar2.G;
                    if (hybVar != null) {
                        hybVar.setProgress(0L);
                    }
                }
                wdb wdbVar = ohbVar.L1;
                if (wdbVar != null) {
                    wdbVar.o0 = file;
                    wdbVar.p0 = str8;
                    wdbVar.q0 = l.longValue();
                    wdb wdbVar2 = ohbVar.L1;
                    wdbVar2.s0 = 0.0f;
                    wdbVar2.t0 = 1.0f;
                    wdbVar2.r0 = 0L;
                    wdbVar2.u0 = 1.0f;
                    ohbVar.t();
                    if (ohbVar.Y0 != null && (sgbVar = ohbVar.w1) != null) {
                        zu9 l0 = sgbVar.l0(ohbVar.L1.p0, true);
                        ehbVar.setHasRoundVideo(true);
                        ohbVar.Y0.s(ohbVar.L1, l0, true);
                        pl.r(xc1Var.h);
                        xc1Var.a.destroy(true, null);
                        l0.setDraw(false);
                        xc1Var.post(new zo9(xc1Var, l0, (byte) 9));
                        return;
                    }
                    xc1Var.a(false);
                    return;
                }
                return;
        }
    }
}
