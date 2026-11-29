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
public final class qp0 implements mfc {
    public final byte a;
    public final Object b;
    public final Object c;

    public qp0(Object obj, Object obj2, byte b) {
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
        wdb wdbVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                up0 up0Var = (up0) this.b;
                kfc kfcVar = (kfc) this.c;
                Boolean bool = (Boolean) obj;
                gk0 gk0Var = (gk0) obj2;
                hk0 hk0Var = (hk0) obj3;
                up0Var.getClass();
                if (gk0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            hk0Var = up0Var.g(true);
                        }
                        String str4 = up0Var.g;
                        if (hk0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(hk0Var.b.doFinal(Utilities.v(up0Var.g)), StandardCharsets.UTF_8) : up0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        fd4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                kfcVar.a(bool, str3);
                return;
            case 1:
                ja2 ja2Var = (ja2) this.b;
                View view = (View) this.c;
                ja2Var.getClass();
                ja2Var.F0 = ((Boolean) obj).booleanValue();
                ja2Var.H0 = ((Boolean) obj2).booleanValue();
                ja2Var.I0 = ((Boolean) obj3).booleanValue();
                mc0 mc0Var = ja2Var.e;
                if (ja2Var.F0) {
                    f = 16.0f;
                } else {
                    f = 32.0f;
                }
                int L = hm.L(f);
                if (mc0Var.getRoundRadius()[0] != L) {
                    ValueAnimator valueAnimator = mc0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(mc0Var.getRoundRadius()[0], L);
                    mc0Var.y = ofInt;
                    ofInt.addUpdateListener(new cf0(mc0Var, (byte) 0));
                    mc0Var.y.setDuration(200L);
                    mc0Var.y.start();
                }
                ((tnb) view).setChecked(ja2Var.F0);
                ja2Var.u0(false, true);
                if (!ja2Var.O0) {
                    TLRPC.Chat chat = ja2Var.x0;
                    if (chat.forum != ja2Var.F0 || chat.forum_tabs != ja2Var.H0 || chat.forum_sidebar != ja2Var.I0) {
                        if (!de2.T(chat) && ja2Var.F0) {
                            Context parentActivity = ja2Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.H1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                ie ieVar = new ie(3, null, parentActivity);
                                ja2Var.O0 = true;
                                ieVar.q(250L);
                                ja2Var.getMessagesController().R(ja2Var.getParentActivity(), ja2Var.w0, ja2Var, new t82(ja2Var, ieVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        TLRPC.Chat chat2 = ja2Var.x0;
                        if (chat2.forum_tabs != ja2Var.H0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (chat2.forum_sidebar == ja2Var.I0) {
                            z2 = false;
                        }
                        ja2Var.getMessagesController().p5(ja2Var.w0, ja2Var.F0, ja2Var.H0, ja2Var.I0);
                        TLRPC.Chat chat3 = ja2Var.x0;
                        chat3.forum = ja2Var.F0;
                        chat3.forum_tabs = ja2Var.H0;
                        chat3.forum_sidebar = ja2Var.I0;
                        if (z || z2) {
                            ja2Var.v0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                kfc kfcVar2 = (kfc) this.c;
                TL_wallet.secretPhraseParts secretphraseparts = (TL_wallet.secretPhraseParts) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) obj3;
                if (secretphraseparts == null) {
                    c.m("getSecretPhrase: no secret parts: ".concat((tL_error == null || (r1 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (tL_error != null && (str = tL_error.text) != null) {
                        str2 = str;
                    }
                    kfcVar2.a(null, str2);
                    return;
                }
                final b45 b45Var = new b45(kfcVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.m("getSecretPhrase: no secret parts, zero dcs");
                    b45Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final ie ieVar2 = new ie(3, null, c.B());
                ieVar2.q(500L);
                final long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                final boolean[] zArr = new boolean[arrayList.size()];
                final TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr = new TL_wallet.encryptedSecretPhrasePart[arrayList.size()];
                final TLRPC.TL_error[] tL_errorArr = new TLRPC.TL_error[arrayList.size()];
                for (final int i = 0; i < arrayList.size(); i++) {
                    final int intValue = arrayList.get(i).intValue();
                    c.P("getSecretPhrase: requesting " + i + " part from dc" + intValue);
                    TL_wallet.fetchEncryptedSecretPhrasePart fetchencryptedsecretphrasepart = new TL_wallet.fetchEncryptedSecretPhrasePart();
                    fetchencryptedsecretphrasepart.token = secretphraseparts.token;
                    fetchencryptedsecretphrasepart.public_key = key_to_public_key;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fetchencryptedsecretphrasepart, new lc((byte) 0), new kfc() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            b45 b45Var2 = b45Var;
                            ie ieVar3 = ieVar2;
                            boolean z3 = true;
                            zArr2[i2] = true;
                            encryptedsecretphrasepartArr2[i2] = (TL_wallet.encryptedSecretPhrasePart) obj4;
                            tL_errorArr2[i2] = (TLRPC.TL_error) obj5;
                            c.P("getSecretPhrase: received " + i2 + " part from dc" + i3);
                            for (int i4 = 0; i4 < zArr2.length; i4++) {
                                if (!zArr2[i4]) {
                                    z3 = false;
                                }
                            }
                            if (!z3) {
                                return;
                            }
                            c.P("getSecretPhrase: received all parts");
                            p pVar = new p(cVar2, ieVar3, b45Var2, (byte) 19);
                            for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                if (encryptedsecretphrasepart == null) {
                                    TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                    StringBuilder m = mk9.m(i5, "getSecretPhrase: part ", ": ");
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
                                    StringBuilder m2 = mk9.m(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    m2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                    m2.append(")");
                                    c.m(m2.toString());
                                    pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.c(new gc7(cVar2, encryptedsecretphrasepartArr2, j4, pVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                jwc jwcVar = (jwc) this.c;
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
                    jwcVar.a(str2);
                    return;
                }
                cVar2.z0(walletState);
                jwcVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                xt9 xt9Var = (xt9) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP3 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error3 != null) {
                    String str7 = tL_error3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    xt9Var.a(str2);
                    return;
                }
                cVar3.z0(walletState2);
                cVar3.Z();
                xt9Var.a(null);
                return;
            case 5:
                k78 k78Var = (k78) this.b;
                mb6 mb6Var = (mb6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = k78Var.O;
                if (((Boolean) obj2).booleanValue()) {
                    TL_phone.deleteGroupCallParticipantMessages deletegroupcallparticipantmessages = new TL_phone.deleteGroupCallParticipantMessages();
                    deletegroupcallparticipantmessages.call = k78Var.P;
                    deletegroupcallparticipantmessages.participant = ye7.t1(i2).k1(mb6Var.c);
                    deletegroupcallparticipantmessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallparticipantmessages, null);
                    long j4 = mb6Var.c;
                    ArrayList arrayList2 = k78Var.r;
                    ArrayList arrayList3 = k78Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((mb6) arrayList2.get(i3)).c == j4) {
                            mb6 mb6Var2 = (mb6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((nb6) arrayList3.get(i4)).f.contains(mb6Var2)) {
                                        ((nb6) arrayList3.get(i4)).f.remove(mb6Var2);
                                        if (((nb6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            k78Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            k78Var.e.O(true);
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
                        Collections.sort(arrayList3, new k13(k78Var, (byte) 27));
                        k78Var.n.O(true);
                        k78Var.s();
                    }
                } else {
                    j = 0;
                    TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                    deletegroupcallmessages.call = k78Var.P;
                    deletegroupcallmessages.messages.add(Integer.valueOf(mb6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallmessages, null);
                    k78Var.b(mb6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (k78Var.N >= j) {
                        ye7.t1(i2).u(k78Var.N);
                        return;
                    } else {
                        ye7.t1(i2).c0(-k78Var.N, ye7.t1(i2).k1(mb6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                ieb iebVar = (ieb) this.b;
                zc1 zc1Var = (zc1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                seb sebVar = iebVar.S1;
                heb hebVar = sebVar.Y0;
                if (hebVar != null) {
                    hebVar.P = false;
                    hebVar.b();
                    heb hebVar2 = sebVar.Y0;
                    hebVar2.m(0L);
                    mvb mvbVar = hebVar2.G;
                    if (mvbVar != null) {
                        mvbVar.setProgress(0L);
                    }
                }
                zab zabVar = sebVar.L1;
                if (zabVar != null) {
                    zabVar.o0 = file;
                    zabVar.p0 = str8;
                    zabVar.q0 = l.longValue();
                    zab zabVar2 = sebVar.L1;
                    zabVar2.s0 = 0.0f;
                    zabVar2.t0 = 1.0f;
                    zabVar2.r0 = 0L;
                    zabVar2.u0 = 1.0f;
                    sebVar.t();
                    if (sebVar.Y0 != null && (wdbVar = sebVar.w1) != null) {
                        hs9 j0 = wdbVar.j0(sebVar.L1.p0, true);
                        iebVar.setHasRoundVideo(true);
                        sebVar.Y0.s(sebVar.L1, j0, true);
                        hm.r(zc1Var.h);
                        zc1Var.a.destroy(true, null);
                        j0.setDraw(false);
                        zc1Var.post(new op9(zc1Var, j0, (byte) 5));
                        return;
                    }
                    zc1Var.a(false);
                    return;
                }
                return;
        }
    }
}
