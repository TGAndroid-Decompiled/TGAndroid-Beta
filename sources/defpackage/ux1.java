package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
public final class ux1 implements ngc {
    public final byte a;
    public final Object b;
    public final Object c;

    public ux1(c cVar, r45 r45Var, jxc jxcVar) {
        this.a = (byte) 28;
        this.b = r45Var;
        this.c = jxcVar;
    }

    @Override
    public final void a(Object obj) {
        a77 threadMessage;
        final boolean z;
        String str;
        String a;
        float f;
        boolean z2;
        ArrayList<TLRPC.Document> arrayList;
        int i;
        String G;
        byte b = this.a;
        u8a u8aVar = null;
        TLRPC.User user = null;
        boolean z3 = false;
        int i2 = 0;
        final boolean z4 = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView = ((vx1) obj3).a;
                long j = chatActivityEnterView.F3;
                a77 a77Var = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                iba b2 = iba.b((String) obj2, j, a77Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                cv1 cv1Var = chatActivityEnterView.E3;
                if (cv1Var != null) {
                    u8aVar = cv1Var.W6();
                }
                b2.K = u8aVar;
                b2.O = chatActivityEnterView.o7;
                b2.Q = l.longValue();
                b2.R = chatActivityEnterView.getSendMonoForumPeerId();
                b2.T = chatActivityEnterView.getSendMessageSuggestionParams();
                kba.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                ex1 ex1Var = chatActivityEnterView.K0;
                chatActivityEnterView.o7 = 0L;
                ex1Var.setEffect(0L);
                return;
            case 1:
                s12 s12Var = (s12) obj3;
                l12 l12Var = (l12) obj2;
                Boolean bool = (Boolean) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i3 = s12Var.G3;
                tL_messages_toggleBotInAttachMenu.bot = ef7.s1(i3).o1(l12Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new ql(s12Var, l12Var, (byte) 18), 66);
                return;
            case 2:
                s12 s12Var2 = (s12) obj3;
                ((cv1) obj2).y5 = (k97) obj;
                boolean q1 = s12Var2.q1(true, 0, 0, s12Var2.K2, s12Var2.b1());
                rx1 rx1Var = s12Var2.b2;
                if (rx1Var != null) {
                    rx1Var.f(!q1);
                    s12Var2.b2 = null;
                    return;
                }
                return;
            case 3:
                ((o22) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 4:
                c22 c22Var = (c22) obj3;
                ef7 ef7Var = (ef7) obj2;
                Long l2 = (Long) obj;
                c22Var.j0 = false;
                if (l2 != null) {
                    user = ef7Var.X1(l2);
                }
                c22Var.i0 = user;
                if (user == null) {
                    z3 = true;
                }
                c22Var.k0 = z3;
                if (user != null) {
                    c22Var.R();
                    return;
                }
                return;
            case 5:
                o49 o49Var = (o49) obj2;
                Long l3 = (Long) obj;
                p49 f2 = p49.f(wec.t0);
                s12 s12Var3 = ((m72) obj3).b;
                long W0 = s12Var3.W0();
                int i4 = f2.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = ef7.s1(i4).j1(W0);
                tL_messages_sendQuickReplyMessages.shortcut_id = o49Var.a;
                uh7 a0 = uh7.a0(i4);
                a0.a.c(new at8(f2, a0, o49Var, tL_messages_sendQuickReplyMessages, (byte) 8));
                s12Var3.dismiss();
                return;
            case 6:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                em9 em9Var = ((c82) obj3).r;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    em9Var.g3.O(false);
                    return;
                }
                TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                pageblockmath2.source = str2;
                em9Var.Q1(pageblockmath2);
                return;
            case 7:
                n82 n82Var = (n82) obj3;
                sj7 sj7Var = n82Var.f;
                sj7Var.r(((TLRPC.WallPaper) obj2).settings.intensity, ((nzc) obj).a);
                sj7Var.s(sj7Var.f());
                View view = n82Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                ao2 ao2Var = (ao2) obj3;
                ao2Var.getClass();
                ao2Var.Z(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 9:
                ao2 ao2Var2 = (ao2) obj3;
                ao2Var2.getClass();
                ao2Var2.Y((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 10:
                hp2 hp2Var = (hp2) obj3;
                hp2Var.G0((TLRPC.Chat) obj2, hp2Var.o1, ((Boolean) obj).booleanValue());
                return;
            case 11:
                cx2 cx2Var = (cx2) obj3;
                e eVar = (e) obj2;
                Long l4 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l4.longValue() >= 0) {
                    bundle.putLong("user_id", l4.longValue());
                } else {
                    bundle.putLong("chat_id", -l4.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                cx2Var.d();
                return;
            case 12:
                yw2 yw2Var = (yw2) obj3;
                Boolean bool2 = (Boolean) obj;
                ((ngc) obj2).a(bool2);
                if (bool2.booleanValue()) {
                    yw2Var.a.d();
                    return;
                }
                return;
            case 13:
                gk3 gk3Var = (gk3) obj3;
                Activity activity = (Activity) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    gk3Var.showDialog(new ur7(activity, !e0f.a(), new ph3(activity, (byte) 0)));
                    return;
                }
                return;
            case 14:
                final no3 no3Var = (no3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                po3 po3Var = no3Var.b;
                if (!po3Var.h && !po3Var.g) {
                    int i5 = po3Var.v;
                    int[] iArr = po3.F;
                    if (i5 >= 0 && i5 < 4 && num.intValue() >= iArr[po3Var.v]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (num.intValue() < iArr[0] || num.intValue() - po3Var.y >= 100 || num.intValue() - po3Var.z < 100) {
                        z4 = false;
                    }
                    po3Var.y = num.intValue();
                    if (!z && !z4) {
                        po3Var.r = false;
                        return;
                    } else {
                        DictationLid.i(0, new yn3() {
                            @Override
                            public final void a(float[] fArr, long j2, int i6) {
                                String str3;
                                cn3 cn3Var;
                                no3 no3Var2 = no3.this;
                                boolean z5 = z4;
                                boolean z6 = z;
                                po3 po3Var2 = no3Var2.b;
                                po3Var2.r = false;
                                if (fArr != null) {
                                    po3Var2.z = i6;
                                    int i7 = 0;
                                    while (true) {
                                        int[] iArr2 = po3.F;
                                        if (i7 < 4) {
                                            if (iArr2[i7] > i6) {
                                                break;
                                            }
                                            i7++;
                                        } else {
                                            i7 = 4;
                                            break;
                                        }
                                    }
                                    po3Var2.v = i7;
                                    StringBuilder sb = new StringBuilder("tinyasr: tinylid ");
                                    if (z5 && !z6) {
                                        str3 = "after a pause";
                                    } else {
                                        str3 = "at a step";
                                    }
                                    ls2.w(sb, str3, "Dictation");
                                    if (!po3Var2.h && !po3Var2.g) {
                                        if (DictationAsr.E()) {
                                            po3Var2.c.d(DictationLid.d, fArr, i6);
                                        }
                                        zn3 l5 = DictationLid.l(DictationLid.h(i6), fArr);
                                        Log.d("Dictation", "tinyasr: tinylid " + i6 + " ms speech in " + j2 + " ms: " + l5 + " (route " + po3Var2.l + ")");
                                        if (l5 != null) {
                                            String str4 = l5.a;
                                            if (l5.c) {
                                                cn3 cn3Var2 = po3Var2.l;
                                                an3 M = DictationAsr.M(str4, cn3Var2, false, false);
                                                if (M == null) {
                                                    cn3Var = null;
                                                } else {
                                                    cn3Var = new cn3(M, str4, (ArrayList) cn3Var2.d, (byte) 0);
                                                }
                                                if (cn3Var != null) {
                                                    an3 an3Var = (an3) cn3Var.b;
                                                    cn3 cn3Var3 = po3Var2.l;
                                                    if (an3Var == ((an3) cn3Var3.b) && ((String) cn3Var.c).equals((String) cn3Var3.c)) {
                                                        po3Var2.s = true;
                                                        DictationLid.j(str4);
                                                        po3Var2.k(str4);
                                                    } else if (!po3Var2.s || l5.b >= 0.8f) {
                                                        po3Var2.s = true;
                                                        DictationLid.j(str4);
                                                        po3Var2.k(str4);
                                                        Log.d("Dictation", "tinyasr: switching to " + cn3Var);
                                                        po3Var2.i(cn3Var);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }, po3Var.a(), bArr);
                        return;
                    }
                }
                po3Var.r = false;
                return;
            case 15:
                jx3 jx3Var = (jx3) obj3;
                g1d g1dVar = (g1d) obj;
                gx3 gx3Var = ((gx3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                if (g1dVar == null) {
                    str = "🌤";
                } else {
                    str = g1dVar.c;
                }
                sb.append(str);
                sb.append(" ");
                if (g1dVar == null) {
                    if (h1d.a()) {
                        a = "24°C";
                    } else {
                        a = "72°F";
                    }
                } else {
                    a = g1dVar.a();
                }
                sb.append(a);
                CharSequence m = bw3.m(sb.toString(), jx3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = gx3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, hl.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                gx3Var.k = staticLayout;
                float f3 = 0.0f;
                if (staticLayout.getLineCount() > 0) {
                    f = gx3Var.k.getLineWidth(0);
                } else {
                    f = 0.0f;
                }
                gx3Var.l = f;
                if (gx3Var.k.getLineCount() > 0) {
                    f3 = gx3Var.k.getLineLeft(0);
                }
                gx3Var.m = f3;
                gx3Var.b = hl.O(17.6f) + gx3Var.l;
                gx3Var.c = hl.O(36.0f);
                jx3Var.invalidate();
                jx3Var.requestLayout();
                return;
            case 16:
                vy3 vy3Var = (vy3) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) == null && !zArr[0]) {
                    zArr[0] = true;
                    hl.d3(new uy3(vy3Var, (byte) 1));
                    return;
                }
                return;
            case 17:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                hy3 hy3Var = (hy3) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                hy3Var.run();
                return;
            case 18:
                z14 z14Var = (z14) obj3;
                a24 a24Var = z14Var.a;
                a34 a34Var = a24Var.G;
                qu6 d0 = qu6.d0(a34Var.d1);
                String[] strArr = a34Var.X0;
                String str3 = a24Var.w;
                pu2 pu2Var = new pu2(z14Var, (String) obj2, (Runnable) obj, (byte) 9);
                if (!qia.E && !wec.h(a34Var.d1).p()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                d0.X(strArr, str3, false, pu2Var, z2, false, true, false, 25);
                return;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                a24 a24Var2 = ((z14) obj3).a;
                if (ConnectionsManager.getInstance(a24Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    a24Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 20:
                u24 u24Var = (u24) obj3;
                Runnable runnable2 = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                int size = arrayList3.size();
                while (i2 < size) {
                    Object obj4 = arrayList3.get(i2);
                    i2++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj4;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet m0 = qu6.d0(u24Var.x.R.d1).m0(qu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        if (m0 != null) {
                            arrayList = m0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        u24Var.n.add(new t14(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 21:
                j78 j78Var = (j78) obj2;
                Integer num2 = (Integer) obj;
                qg4 qg4Var = ((ng4) obj3).e;
                if (!qg4Var.getUserConfig().p()) {
                    qg4Var.showDialog(new io8((e) qg4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                qg4Var.F = intValue;
                j78Var.a(intValue, true);
                fg4 fg4Var = qg4Var.J;
                if (fg4Var != null) {
                    if (!qg4Var.getUserConfig().p()) {
                        i = -1;
                    } else {
                        i = qg4Var.F;
                    }
                    fg4Var.d(i, true);
                }
                qg4Var.k0(true);
                return;
            case 22:
                so4 so4Var = (so4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (so4Var.V1 == null && !(so4Var.U1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    w21 I = e31.b0(eVar2).I(2131623990, hl.T2(xd6.a0(null, null, 2131750630, so4Var.a2)), xd6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                }
                e31 b0 = e31.b0(eVar2);
                SpannableStringBuilder T2 = hl.T2(xd6.a0(null, null, 2131750578, so4Var.a2));
                if (arrayList4.size() <= 0) {
                    G = xd6.G(so4Var.c2.size(), "FolderLinkUpdatedSubtitle", new Object[0]);
                } else {
                    G = xd6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]);
                }
                w21 I2 = b0.I(2131624026, T2, G);
                I2.j = 5000;
                I2.j();
                return;
            case 23:
                qz4 qz4Var = (qz4) obj3;
                ngc ngcVar = (ngc) obj2;
                Boolean bool3 = (Boolean) obj;
                if (ngcVar != null) {
                    ngcVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    qz4Var.O0 = true;
                }
                qz4Var.dismiss();
                return;
            case 24:
                nc7 nc7Var = (nc7) obj2;
                if (((Object[]) obj)[1] == ((v0b) obj3)) {
                    nc7Var.run();
                    return;
                }
                return;
            case 25:
                u45 u45Var = (u45) obj3;
                try {
                    ((ngc) obj2).a((String) obj);
                    u45Var.close();
                    return;
                } catch (Throwable th) {
                    u45Var.close();
                    throw th;
                }
            case 26:
                ((u45) obj3).close();
                ((ixc) obj2).a((String) obj);
                return;
            case 27:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (ngc) obj2);
                return;
            case 28:
                r45 r45Var = (r45) obj3;
                jxc jxcVar = (jxc) obj2;
                String str4 = (String) obj;
                if (str4 != null) {
                    r45Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str4));
                    jxcVar.a(null, str4);
                    return;
                }
                c.S("prepare disable backup: done!");
                jxcVar.a(r45Var, null);
                return;
            default:
                c cVar = (c) obj3;
                kxc kxcVar = (kxc) obj2;
                String str5 = (String) obj;
                if (str5 != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str5));
                    kxcVar.a(str5);
                    return;
                }
                c.S("sending disableBackup to server");
                n48.a(cVar.a, new sb((byte) 6), null, null, null, new qo0(cVar, kxcVar, (byte) 3), true, true, new o34((qm4) null, (y35) null));
                return;
        }
    }

    public ux1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
