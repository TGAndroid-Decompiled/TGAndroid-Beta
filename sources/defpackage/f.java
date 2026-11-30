package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;
public final class f implements zec {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;

    public f(int i, e eVar, m01 m01Var, hd hdVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = m01Var;
        this.e = hdVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        int i;
        ViewGroup j0;
        ArrayList arrayList;
        byte b = this.a;
        TLRPC.WebPage webPage = null;
        int i2 = this.d;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj5;
                qoa qoaVar = (qoa) obj4;
                TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = (TLRPC.TL_messages_composeMessageWithAI) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = b1Var.D2;
                b1Var.W2 = -1;
                b1Var.X2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        km8.u(frameLayout, b1Var.J0, tL_error, false);
                        qoaVar.i(null);
                        b1Var.G2 = true;
                        b1Var.H2 = false;
                        b1Var.u1(true);
                        return;
                    }
                    new e31(frameLayout, b1Var.J0).I(2131624213, sc6.M0(2131754986, null), gl.T2(sc6.M0(2131754987, null))).j();
                    b1Var.H2 = true;
                    b1Var.u1(true);
                    return;
                } else if (tL_composedMessageWithAI == null) {
                    qoaVar.i(null);
                    b1Var.G2 = true;
                    b1Var.H2 = false;
                    b1Var.u1(true);
                    return;
                } else {
                    qoaVar.i(null);
                    b1Var.H2 = false;
                    b1Var.u1(true);
                    b1Var.Y2[i2] = tL_messages_composeMessageWithAI;
                    if (i2 == 0) {
                        b1Var.U1 = false;
                        b1Var.V1 = y57.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i2 == 1) {
                        b1Var.X1 = false;
                        b1Var.Y1 = y57.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i2 == 2) {
                        b1Var.a2 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_composedMessageWithAI.diff_text;
                        if (tL_textWithEntities != null) {
                            b1Var.b2 = y57.h0(tL_textWithEntities, false);
                            b1Var.d2 = y57.h0(tL_composedMessageWithAI.result_text, false);
                        } else {
                            CharSequence h0 = y57.h0(tL_composedMessageWithAI.result_text, false);
                            b1Var.d2 = h0;
                            b1Var.b2 = h0;
                        }
                    }
                    b1Var.Q2.O(true);
                    return;
                }
            case 1:
                b1 b1Var2 = (b1) obj5;
                qoa qoaVar2 = (qoa) obj4;
                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = (TLRPC.TL_messages_composeRichMessageWithAI) obj3;
                TLRPC.TL_composedRichMessageWithAI tL_composedRichMessageWithAI = (TLRPC.TL_composedRichMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = b1Var2.D2;
                b1Var2.W2 = -1;
                b1Var2.X2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        km8.u(frameLayout2, b1Var2.J0, tL_error2, false);
                        qoaVar2.i(null);
                        b1Var2.G2 = true;
                        b1Var2.H2 = false;
                        b1Var2.u1(true);
                        return;
                    }
                    new e31(frameLayout2, b1Var2.J0).I(2131624213, sc6.M0(2131754986, null), gl.T2(sc6.M0(2131754987, null))).j();
                    b1Var2.H2 = true;
                    b1Var2.u1(true);
                    return;
                } else if (tL_composedRichMessageWithAI == null) {
                    qoaVar2.i(null);
                    b1Var2.G2 = true;
                    b1Var2.H2 = false;
                    b1Var2.u1(true);
                    return;
                } else {
                    qoaVar2.i(null);
                    b1Var2.H2 = false;
                    b1Var2.u1(true);
                    b1Var2.Z2[i2] = tL_messages_composeRichMessageWithAI;
                    if (i2 == 0) {
                        b1Var2.U1 = false;
                        b1Var2.W1 = tL_composedRichMessageWithAI.result;
                    } else if (i2 == 1) {
                        b1Var2.X1 = false;
                        b1Var2.Z1 = tL_composedRichMessageWithAI.result;
                    } else if (i2 == 2) {
                        b1Var2.a2 = false;
                        b1Var2.c2 = tL_composedRichMessageWithAI.result;
                    }
                    b1Var2.Q2.O(true);
                    return;
                }
            case 2:
                eu euVar = (eu) obj5;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i3 = this.d;
                if (tL_error3 != null) {
                    gl.d3(new kq6(euVar, i3, tL_error3, tL_channels_joinChannel, (byte) 3));
                    return;
                }
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    TLRPC.Updates updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    int i4 = 0;
                    while (true) {
                        if (i4 < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i4);
                            if ((update instanceof TL_update.TL_updateNewChannelMessage) && (((TL_update.TL_updateNewChannelMessage) update).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                                z = true;
                            } else {
                                i4++;
                            }
                        } else {
                            z = false;
                        }
                    }
                    ce7.s1(i3).Y3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    gl.d3(new ig7(i3, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, chat, (byte) 4));
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    ce7.s1(i3).B0(chat.id, true);
                }
                gl.d3(new c1(euVar, (byte) 19));
                gl.e3(new yd(i3, chat, (byte) 2), 1000L);
                rg7 a0 = rg7.a0(i3);
                long j = chat.id;
                a0.T1(-j, j, new ArrayList(), null);
                return;
            case 3:
                bs0 bs0Var = (bs0) obj4;
                ap7[] ap7VarArr = (ap7[]) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((TL_account.webPagePreview) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    TLRPC.WebPage webPage2 = messageMedia.webpage;
                    if (!(webPage2 instanceof TLRPC.TL_webPageEmpty)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (webPage2 instanceof TLRPC.TL_webPagePending) {
                                long j2 = webPage2.id;
                                int i5 = this.d;
                                es0 es0Var = new es0(j2, ap7VarArr, i5, bs0Var);
                                ap7VarArr[0] = es0Var;
                                ep7.f(i5).a(es0Var, 60);
                                return;
                            }
                            if (webPage2 instanceof TLRPC.TL_webPage) {
                                webPage = webPage2;
                            }
                            bs0Var.a(webPage);
                            return;
                        }
                        bs0Var.a(null);
                        return;
                    }
                }
                bs0Var.a(null);
                return;
            case 4:
                c71 c71Var = (c71) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (c71Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && c71Var.b(obj6)) {
                        c71Var.a(pair, obj2);
                        kg kgVar = new kg((Object) c71Var, (Object) pair, obj2, false, (byte) 2);
                        c71Var = c71Var;
                        pair = pair;
                        gl.d3(kgVar);
                    }
                    long longValue = l.longValue();
                    int i6 = this.d;
                    c71Var.f(i6, obj6, longValue, new b71(c71Var, pair, obj2, i6, obj6));
                    return;
                }
                c71Var.a(pair, obj2);
                gl.d3(new kg((Object) c71Var, (Object) pair, obj2, true, (byte) 2));
                return;
            case 5:
                hd[] hdVarArr = (hd[]) obj5;
                e eVar = (e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.dismiss();
                    hdVarArr[0] = null;
                }
                if (tL_error5 != null) {
                    e31.b0(eVar).g0(tL_error5, false);
                    return;
                } else if (arrayList2 != null) {
                    if (arrayList2.isEmpty()) {
                        ks2.v(null, 2131751862, e31.b0(eVar), 2131624068, 36);
                        return;
                    } else if (!arrayList2.isEmpty()) {
                        eVar.showDialog(new gp2(eVar, 0L, arrayList2, new j61(eVar, chat2, i2, (byte) 1)));
                        return;
                    } else {
                        e31.b0(eVar).Q(2131624068, 36, "").j();
                        return;
                    }
                } else {
                    return;
                }
            case 6:
                e eVar2 = (e) obj5;
                m01 m01Var = (m01) obj4;
                hd hdVar2 = (hd) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error6 == null) {
                    ce7.s1(i2).Y3(updates2, false);
                }
                gl.d3(new co1(eVar2, tL_error6, m01Var, hdVar2, false, (byte) 22));
                return;
            case 7:
                zn7 zn7Var = (zn7) obj5;
                wn7 wn7Var = (wn7) obj4;
                Context context = (Context) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                ArrayList arrayList4 = zn7Var.c;
                if (i2 == 2) {
                    if (TextUtils.isEmpty(zn7Var.Q)) {
                        return;
                    }
                } else {
                    int i7 = ao7.a;
                }
                int i8 = ao7.a;
                ArrayList arrayList5 = wn7Var.a;
                int size = arrayList5.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj7 = arrayList5.get(i9);
                    i9++;
                    if (obj7 instanceof y57) {
                        y57 y57Var = (y57) obj7;
                        ArrayList arrayList6 = (ArrayList) wn7Var.c.get(y57Var);
                        int i10 = ga4.b;
                        tac K = tac.K(ga4.class);
                        K.H = y57Var;
                        if (arrayList6 == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(arrayList6);
                        }
                        K.I = arrayList;
                        K.d = y57Var.e1();
                        K.C = y57.B0(y57Var.k);
                        arrayList3.add(K);
                    } else if (!arrayList4.isEmpty()) {
                        HashSet hashSet = zn7Var.d;
                        sj7 sj7Var = new sj7(zn7Var, (byte) 4);
                        int i11 = x94.b;
                        tac K2 = tac.K(x94.class);
                        K2.H = new y94(arrayList4, hashSet, sj7Var);
                        arrayList3.add(K2);
                    } else if (zn7Var.r) {
                        arrayList3.add(tac.e(-2, sc6.M0(2131745771, null)));
                    }
                }
                if ((i2 != 2 && wn7Var.p) || (!wn7Var.k && wn7Var.l)) {
                    if (wn7Var.n) {
                        ViewGroup viewGroup = wn7Var.i;
                        if (viewGroup == null) {
                            if (i2 == 2) {
                                viewGroup = zn7Var.k0(context);
                            } else {
                                viewGroup = zn7Var.j0(context, wn7Var.j);
                            }
                            wn7Var.i = viewGroup;
                        }
                        tac tacVar = new tac(-3);
                        tacVar.c = viewGroup;
                        tacVar.A = 0;
                        tacVar.z = 1;
                        arrayList3.add(tacVar);
                    } else if (!wn7Var.k && wn7Var.l && (arrayList3.isEmpty() || (wn7Var.m && i2 != 2))) {
                        if (wn7Var.i == null) {
                            if (i2 == 2) {
                                j0 = zn7Var.k0(context);
                            } else {
                                j0 = zn7Var.j0(context, wn7Var.j);
                            }
                            wn7Var.i = j0;
                        }
                        if (arrayList3.isEmpty()) {
                            ViewGroup viewGroup2 = wn7Var.i;
                            tac tacVar2 = new tac(-3);
                            tacVar2.c = viewGroup2;
                            tacVar2.A = 0;
                            tacVar2.z = 1;
                            arrayList3.add(tacVar2);
                        } else {
                            ((tac) b00.g(1, arrayList3)).j = true;
                            ViewGroup viewGroup3 = wn7Var.i;
                            tac tacVar3 = new tac(-1);
                            tacVar3.c = viewGroup3;
                            tacVar3.A = -2;
                            arrayList3.add(tacVar3);
                        }
                    }
                } else {
                    int i12 = 0;
                    while (true) {
                        if (!wn7Var.a.isEmpty() && i2 != 2) {
                            i = 1;
                        } else {
                            i = 3;
                        }
                        if (i12 < i) {
                            arrayList3.add(tac.q((-10) - i12, 39));
                            i12++;
                        }
                    }
                }
                if (!arrayList3.isEmpty()) {
                    ((tac) b00.g(1, arrayList3)).j = true;
                    return;
                }
                return;
            case 8:
                Context context2 = (Context) obj4;
                nx0 nx0Var = (nx0) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                String str = (String) obj2;
                ((d51) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context2);
                        String M0 = sc6.M0(2131747351, null);
                        hd hdVar3 = alertDialog$Builder.a;
                        hdVar3.S = M0;
                        hdVar3.U = sc6.M0(2131747352, null);
                        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                        hdVar3.setOnDismissListener(new o1(nx0Var, (byte) 27));
                        alertDialog$Builder.o();
                        return;
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (str != null) {
                            new e31(nx0Var.F, nx0Var.J0).f0(str, false);
                            return;
                        } else if (passkey != null) {
                            ce7.s1(i2).v4(0L, "SETUP_PASSKEY");
                            if (S instanceof PasskeysActivity) {
                                nx0Var.dismiss();
                                ((PasskeysActivity) S).X(passkey);
                                return;
                            } else if (S instanceof PrivacySettingsActivity) {
                                nx0Var.dismiss();
                                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) S;
                                ArrayList arrayList7 = privacySettingsActivity.e;
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                }
                                arrayList7.add(passkey);
                                privacySettingsActivity.E0(true);
                                S.presentFragment(new PasskeysActivity(arrayList7));
                                return;
                            } else {
                                ConnectionsManager.getInstance(i2).sendRequestTyped(new TL_account.getPasskeys(), new hc((byte) 0), new p(nx0Var, passkey, str, (byte) 25));
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 9:
                boolean[] zArr = (boolean[]) obj5;
                Context context3 = (Context) obj4;
                kqb kqbVar = (kqb) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i13 = this.d;
                    lw4.c(i13).j(l2.longValue(), new m26(zArr, context3, kqbVar, i13, str2, (byte) 1));
                    return;
                }
                zArr[0] = false;
                return;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList8 = (ArrayList) obj4;
                zec zecVar = (zec) obj3;
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (!zArr2[0]) {
                    if (str3 != null) {
                        arrayList8.set(i2, str3);
                        for (int i14 = 0; i14 < arrayList8.size(); i14++) {
                            if (arrayList8.get(i14) == null) {
                                return;
                            }
                        }
                        zArr2[0] = true;
                        zecVar.a(TextUtils.join("", arrayList8), Boolean.FALSE);
                        return;
                    }
                    zArr2[0] = true;
                    zecVar.a(null, bool);
                    return;
                }
                return;
            default:
                kqb kqbVar2 = (kqb) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(otc.n0(i2, j3, kqbVar2));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public f(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = i;
        this.c = obj2;
        this.e = obj3;
    }

    public f(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public f(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }
}
