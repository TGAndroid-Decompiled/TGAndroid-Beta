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
public final class tp0 implements hkc {
    public final byte a;
    public final Object b;
    public final Object c;

    public tp0(Object obj, Object obj2, byte b) {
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
        oib oibVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                xp0 xp0Var = (xp0) this.b;
                fkc fkcVar = (fkc) this.c;
                Boolean bool = (Boolean) obj;
                kk0 kk0Var = (kk0) obj2;
                lk0 lk0Var = (lk0) obj3;
                xp0Var.getClass();
                if (kk0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            lk0Var = xp0Var.g(true);
                        }
                        String str4 = xp0Var.g;
                        if (lk0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(lk0Var.b.doFinal(Utilities.v(xp0Var.g)), StandardCharsets.UTF_8) : xp0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        if4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                fkcVar.a(bool, str3);
                return;
            case 1:
                za2 za2Var = (za2) this.b;
                View view = (View) this.c;
                za2Var.getClass();
                za2Var.F0 = ((Boolean) obj).booleanValue();
                za2Var.H0 = ((Boolean) obj2).booleanValue();
                za2Var.I0 = ((Boolean) obj3).booleanValue();
                pc0 pc0Var = za2Var.e;
                if (za2Var.F0) {
                    f = 16.0f;
                } else {
                    f = 32.0f;
                }
                int M = ul.M(f);
                if (pc0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = pc0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(pc0Var.getRoundRadius()[0], M);
                    pc0Var.y = ofInt;
                    ofInt.addUpdateListener(new ff0(pc0Var, (byte) 0));
                    pc0Var.y.setDuration(200L);
                    pc0Var.y.start();
                }
                ((ksb) view).setChecked(za2Var.F0);
                za2Var.u0(false, true);
                if (!za2Var.O0) {
                    TLRPC.Chat chat = za2Var.x0;
                    if (chat.forum != za2Var.F0 || chat.forum_tabs != za2Var.H0 || chat.forum_sidebar != za2Var.I0) {
                        if (!se2.T(chat) && za2Var.F0) {
                            Context parentActivity = za2Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.H1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                wd wdVar = new wd(3, null, parentActivity);
                                za2Var.O0 = true;
                                wdVar.t(250L);
                                za2Var.getMessagesController().R(za2Var.getParentActivity(), za2Var.w0, za2Var, new j92(za2Var, wdVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        TLRPC.Chat chat2 = za2Var.x0;
                        if (chat2.forum_tabs != za2Var.H0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (chat2.forum_sidebar == za2Var.I0) {
                            z2 = false;
                        }
                        za2Var.getMessagesController().p5(za2Var.w0, za2Var.F0, za2Var.H0, za2Var.I0);
                        TLRPC.Chat chat3 = za2Var.x0;
                        chat3.forum = za2Var.F0;
                        chat3.forum_tabs = za2Var.H0;
                        chat3.forum_sidebar = za2Var.I0;
                        if (z || z2) {
                            za2Var.v0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                fkc fkcVar2 = (fkc) this.c;
                TL_wallet.secretPhraseParts secretphraseparts = (TL_wallet.secretPhraseParts) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) obj3;
                if (secretphraseparts == null) {
                    c.m("getSecretPhrase: no secret parts: ".concat((tL_error == null || (r1 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (tL_error != null && (str = tL_error.text) != null) {
                        str2 = str;
                    }
                    fkcVar2.a(null, str2);
                    return;
                }
                final i65 i65Var = new i65(fkcVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.m("getSecretPhrase: no secret parts, zero dcs");
                    i65Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final wd wdVar2 = new wd(3, null, c.C());
                wdVar2.t(500L);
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
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fetchencryptedsecretphrasepart, new sc((byte) 0), new fkc() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            i65 i65Var2 = i65Var;
                            wd wdVar3 = wdVar2;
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
                            p pVar = new p(cVar2, wdVar3, i65Var2, (byte) 19);
                            for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                if (encryptedsecretphrasepart == null) {
                                    TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                    StringBuilder m = to9.m(i5, "getSecretPhrase: part ", ": ");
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
                                    pVar.a(null, str6);
                                    return;
                                } else if (encryptedsecretphrasepart.data.length < 33) {
                                    StringBuilder m2 = to9.m(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    m2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                    m2.append(")");
                                    c.m(m2.toString());
                                    pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.b(new ye7(cVar2, encryptedsecretphrasepartArr2, j4, pVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                g1d g1dVar = (g1d) this.c;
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
                    g1dVar.a(str2);
                    return;
                }
                cVar2.C0(walletState);
                g1dVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                iy9 iy9Var = (iy9) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP3 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error3 != null) {
                    String str7 = tL_error3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    iy9Var.a(str2);
                    return;
                }
                cVar3.C0(walletState2);
                cVar3.c0();
                iy9Var.a(null);
                return;
            case 5:
                rb8 rb8Var = (rb8) this.b;
                de6 de6Var = (de6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = rb8Var.O;
                if (((Boolean) obj2).booleanValue()) {
                    TL_phone.deleteGroupCallParticipantMessages deletegroupcallparticipantmessages = new TL_phone.deleteGroupCallParticipantMessages();
                    deletegroupcallparticipantmessages.call = rb8Var.P;
                    deletegroupcallparticipantmessages.participant = qh7.s1(i2).j1(de6Var.c);
                    deletegroupcallparticipantmessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallparticipantmessages, null);
                    long j4 = de6Var.c;
                    ArrayList arrayList2 = rb8Var.r;
                    ArrayList arrayList3 = rb8Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((de6) arrayList2.get(i3)).c == j4) {
                            de6 de6Var2 = (de6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((ee6) arrayList3.get(i4)).f.contains(de6Var2)) {
                                        ((ee6) arrayList3.get(i4)).f.remove(de6Var2);
                                        if (((ee6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            rb8Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            rb8Var.e.O(true);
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
                        Collections.sort(arrayList3, new g23(rb8Var, (byte) 27));
                        rb8Var.n.O(true);
                        rb8Var.s();
                    }
                } else {
                    j = 0;
                    TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                    deletegroupcallmessages.call = rb8Var.P;
                    deletegroupcallmessages.messages.add(Integer.valueOf(de6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallmessages, null);
                    rb8Var.b(de6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (rb8Var.N >= j) {
                        qh7.s1(i2).u(rb8Var.N);
                        return;
                    } else {
                        qh7.s1(i2).c0(-rb8Var.N, qh7.s1(i2).j1(de6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                ajb ajbVar = (ajb) this.b;
                cd1 cd1Var = (cd1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                kjb kjbVar = ajbVar.S1;
                zib zibVar = kjbVar.Y0;
                if (zibVar != null) {
                    zibVar.P = false;
                    zibVar.b();
                    zib zibVar2 = kjbVar.Y0;
                    zibVar2.m(0L);
                    e0c e0cVar = zibVar2.G;
                    if (e0cVar != null) {
                        e0cVar.setProgress(0L);
                    }
                }
                ufb ufbVar = kjbVar.L1;
                if (ufbVar != null) {
                    ufbVar.o0 = file;
                    ufbVar.p0 = str8;
                    ufbVar.q0 = l.longValue();
                    ufb ufbVar2 = kjbVar.L1;
                    ufbVar2.s0 = 0.0f;
                    ufbVar2.t0 = 1.0f;
                    ufbVar2.r0 = 0L;
                    ufbVar2.u0 = 1.0f;
                    kjbVar.t();
                    if (kjbVar.Y0 != null && (oibVar = kjbVar.w1) != null) {
                        rw9 d0 = oibVar.d0(kjbVar.L1.p0, true);
                        ajbVar.setHasRoundVideo(true);
                        kjbVar.Y0.s(kjbVar.L1, d0, true);
                        ul.r(cd1Var.h);
                        cd1Var.a.destroy(true, null);
                        d0.setDraw(false);
                        cd1Var.post(new si9(cd1Var, d0, (byte) 19));
                        return;
                    }
                    cd1Var.a(false);
                    return;
                }
                return;
        }
    }
}
