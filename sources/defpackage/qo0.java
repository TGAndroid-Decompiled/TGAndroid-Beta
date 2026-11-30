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
public final class qo0 implements bfc {
    public final byte a;
    public final Object b;
    public final Object c;

    public qo0(Object obj, Object obj2, byte b) {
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
        ndb ndbVar;
        long j3 = 0;
        String str2 = "NULL_ERROR";
        boolean z2 = true;
        String str3 = null;
        switch (this.a) {
            case 0:
                uo0 uo0Var = (uo0) this.b;
                zec zecVar = (zec) this.c;
                Boolean bool = (Boolean) obj;
                gj0 gj0Var = (gj0) obj2;
                hj0 hj0Var = (hj0) obj3;
                uo0Var.getClass();
                if (gj0Var != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            hj0Var = uo0Var.g(true);
                        }
                        String str4 = uo0Var.g;
                        if (hj0Var != null) {
                            str3 = !TextUtils.isEmpty(str4) ? new String(hj0Var.b.doFinal(Utilities.v(uo0Var.g)), StandardCharsets.UTF_8) : uo0Var.g;
                        } else if (!TextUtils.isEmpty(str4)) {
                            throw new RuntimeException("No cryptoObject found");
                        }
                    } catch (Exception e) {
                        yc4.g(e, true);
                        bool = Boolean.FALSE;
                    }
                }
                zecVar.a(bool, str3);
                return;
            case 1:
                m92 m92Var = (m92) this.b;
                View view = (View) this.c;
                m92Var.getClass();
                m92Var.F0 = ((Boolean) obj).booleanValue();
                m92Var.H0 = ((Boolean) obj2).booleanValue();
                m92Var.I0 = ((Boolean) obj3).booleanValue();
                mb0 mb0Var = m92Var.e;
                if (m92Var.F0) {
                    f = 16.0f;
                } else {
                    f = 32.0f;
                }
                int M = gl.M(f);
                if (mb0Var.getRoundRadius()[0] != M) {
                    ValueAnimator valueAnimator = mb0Var.y;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofInt = ValueAnimator.ofInt(mb0Var.getRoundRadius()[0], M);
                    mb0Var.y = ofInt;
                    ofInt.addUpdateListener(new ce0(mb0Var, (byte) 0));
                    mb0Var.y.setDuration(200L);
                    mb0Var.y.start();
                }
                ((hnb) view).setChecked(m92Var.F0);
                m92Var.s0(false, true);
                if (!m92Var.O0) {
                    TLRPC.Chat chat = m92Var.x0;
                    if (chat.forum != m92Var.F0 || chat.forum_tabs != m92Var.H0 || chat.forum_sidebar != m92Var.I0) {
                        if (!fd2.T(chat) && m92Var.F0) {
                            Context parentActivity = m92Var.getParentActivity();
                            if (parentActivity == null) {
                                parentActivity = LaunchActivity.H1;
                            }
                            if (parentActivity == null) {
                                parentActivity = a.b;
                            }
                            if (parentActivity != null) {
                                hd hdVar = new hd(3, null, parentActivity);
                                m92Var.O0 = true;
                                hdVar.q(250L);
                                m92Var.getMessagesController().R(m92Var.getParentActivity(), m92Var.w0, m92Var, new w72(m92Var, hdVar, (byte) 1), null);
                                return;
                            }
                            return;
                        }
                        TLRPC.Chat chat2 = m92Var.x0;
                        if (chat2.forum_tabs != m92Var.H0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (chat2.forum_sidebar == m92Var.I0) {
                            z2 = false;
                        }
                        m92Var.getMessagesController().o5(m92Var.w0, m92Var.F0, m92Var.H0, m92Var.I0);
                        TLRPC.Chat chat3 = m92Var.x0;
                        chat3.forum = m92Var.F0;
                        chat3.forum_tabs = m92Var.H0;
                        chat3.forum_sidebar = m92Var.I0;
                        if (z || z2) {
                            m92Var.t0(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                final c cVar = (c) this.b;
                zec zecVar2 = (zec) this.c;
                TL_wallet.secretPhraseParts secretphraseparts = (TL_wallet.secretPhraseParts) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) obj3;
                if (secretphraseparts == null) {
                    c.m("getSecretPhrase: no secret parts: ".concat((tL_error == null || (r1 = tL_error.text) == null) ? "NULL_ERROR" : "NULL_ERROR"));
                    if (tL_error != null && (str = tL_error.text) != null) {
                        str2 = str;
                    }
                    zecVar2.a(null, str2);
                    return;
                }
                final g35 g35Var = new g35(zecVar2, (byte) 0);
                ArrayList<Integer> arrayList = secretphraseparts.dcs;
                if (arrayList.size() <= 0) {
                    c.m("getSecretPhrase: no secret parts, zero dcs");
                    g35Var.a(null, "WALLET_SECRET_PARTS_EMPTY");
                    return;
                }
                final hd hdVar2 = new hd(3, null, c.B());
                hdVar2.q(500L);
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
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(fetchencryptedsecretphrasepart, new hc((byte) 0), new zec() {
                        @Override
                        public final void a(Object obj4, Object obj5) {
                            c cVar2 = c.this;
                            boolean[] zArr2 = zArr;
                            int i2 = i;
                            TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr2 = encryptedsecretphrasepartArr;
                            TLRPC.TL_error[] tL_errorArr2 = tL_errorArr;
                            int i3 = intValue;
                            long j4 = key_generate_temporary_private_key;
                            g35 g35Var2 = g35Var;
                            hd hdVar3 = hdVar2;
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
                            p pVar = new p(cVar2, hdVar3, g35Var2, (byte) 19);
                            for (int i5 = 0; i5 < encryptedsecretphrasepartArr2.length; i5++) {
                                TL_wallet.encryptedSecretPhrasePart encryptedsecretphrasepart = encryptedsecretphrasepartArr2[i5];
                                if (encryptedsecretphrasepart == null) {
                                    TLRPC.TL_error tL_error2 = tL_errorArr2[i5];
                                    StringBuilder m = ck9.m(i5, "getSecretPhrase: part ", ": ");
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
                                    StringBuilder m2 = ck9.m(i5, "getSecretPhrase: part ", " length < 33 (len=");
                                    m2.append(encryptedsecretphrasepartArr2[i5].data.length);
                                    m2.append(")");
                                    c.m(m2.toString());
                                    pVar.a(null, "WALLET_PART_" + i5 + "_INVALID");
                                    return;
                                }
                            }
                            Utilities.d.c(new jb7(cVar2, encryptedsecretphrasepartArr2, j4, pVar, (byte) 8));
                        }
                    }, intValue, 0);
                }
                return;
            case 3:
                c cVar2 = (c) this.b;
                zvc zvcVar = (zvc) this.c;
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
                    zvcVar.a(str2);
                    return;
                }
                cVar2.z0(walletState);
                zvcVar.a(null);
                return;
            case 4:
                c cVar3 = (c) this.b;
                tw9 tw9Var = (tw9) this.c;
                TL_wallet.WalletState walletState2 = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP3 = (TLRPC.InputCheckPasswordSRP) obj3;
                if (tL_error3 != null) {
                    String str7 = tL_error3.text;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    tw9Var.a(str2);
                    return;
                }
                cVar3.z0(walletState2);
                cVar3.Z();
                tw9Var.a(null);
                return;
            case 5:
                a78 a78Var = (a78) this.b;
                qa6 qa6Var = (qa6) this.c;
                Boolean bool2 = (Boolean) obj;
                Boolean bool3 = (Boolean) obj3;
                int i2 = a78Var.O;
                if (((Boolean) obj2).booleanValue()) {
                    TL_phone.deleteGroupCallParticipantMessages deletegroupcallparticipantmessages = new TL_phone.deleteGroupCallParticipantMessages();
                    deletegroupcallparticipantmessages.call = a78Var.P;
                    deletegroupcallparticipantmessages.participant = ce7.s1(i2).j1(qa6Var.c);
                    deletegroupcallparticipantmessages.report_spam = bool2.booleanValue();
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallparticipantmessages, null);
                    long j4 = qa6Var.c;
                    ArrayList arrayList2 = a78Var.r;
                    ArrayList arrayList3 = a78Var.s;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < arrayList2.size()) {
                        if (((qa6) arrayList2.get(i3)).c == j4) {
                            qa6 qa6Var2 = (qa6) arrayList2.get(i3);
                            j2 = j3;
                            int i4 = 0;
                            while (true) {
                                if (i4 < arrayList3.size()) {
                                    if (((ra6) arrayList3.get(i4)).f.contains(qa6Var2)) {
                                        ((ra6) arrayList3.get(i4)).f.remove(qa6Var2);
                                        if (((ra6) arrayList3.get(i4)).f.isEmpty()) {
                                            arrayList3.remove(i4);
                                            z3 = true;
                                        } else {
                                            a78Var.l();
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            arrayList2.remove(i3);
                            a78Var.e.O(true);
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
                        Collections.sort(arrayList3, new o03(a78Var, (byte) 25));
                        a78Var.n.O(true);
                        a78Var.s();
                    }
                } else {
                    j = 0;
                    TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                    deletegroupcallmessages.call = a78Var.P;
                    deletegroupcallmessages.messages.add(Integer.valueOf(qa6Var.a));
                    ConnectionsManager.getInstance(i2).sendRequest(deletegroupcallmessages, null);
                    a78Var.b(qa6Var.a);
                }
                if (bool3.booleanValue()) {
                    if (a78Var.N >= j) {
                        ce7.s1(i2).u(a78Var.N);
                        return;
                    } else {
                        ce7.s1(i2).c0(-a78Var.N, ce7.s1(i2).j1(qa6Var.c), true, null);
                        return;
                    }
                }
                return;
            default:
                zdb zdbVar = (zdb) this.b;
                zb1 zb1Var = (zb1) this.c;
                File file = (File) obj;
                String str8 = (String) obj2;
                Long l = (Long) obj3;
                jeb jebVar = zdbVar.S1;
                ydb ydbVar = jebVar.Y0;
                if (ydbVar != null) {
                    ydbVar.P = false;
                    ydbVar.b();
                    ydb ydbVar2 = jebVar.Y0;
                    ydbVar2.m(0L);
                    avb avbVar = ydbVar2.G;
                    if (avbVar != null) {
                        avbVar.setProgress(0L);
                    }
                }
                rab rabVar = jebVar.L1;
                if (rabVar != null) {
                    rabVar.o0 = file;
                    rabVar.p0 = str8;
                    rabVar.q0 = l.longValue();
                    rab rabVar2 = jebVar.L1;
                    rabVar2.s0 = 0.0f;
                    rabVar2.t0 = 1.0f;
                    rabVar2.r0 = 0L;
                    rabVar2.u0 = 1.0f;
                    jebVar.t();
                    if (jebVar.Y0 != null && (ndbVar = jebVar.w1) != null) {
                        zr9 j0 = ndbVar.j0(jebVar.L1.p0, true);
                        zdbVar.setHasRoundVideo(true);
                        jebVar.Y0.s(jebVar.L1, j0, true);
                        gl.r(zb1Var.h);
                        zb1Var.a.destroy(true, null);
                        j0.setDraw(false);
                        zb1Var.post(new ep9(zb1Var, j0, (byte) 7));
                        return;
                    }
                    zb1Var.a(false);
                    return;
                }
                return;
        }
    }
}
