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
public final class gy1 implements shc {
    public final byte a;
    public final Object b;
    public final Object c;

    public gy1(c cVar, p55 p55Var, nyc nycVar) {
        this.a = (byte) 28;
        this.b = p55Var;
        this.c = nycVar;
    }

    @Override
    public final void a(Object obj) {
        a87 threadMessage;
        final boolean z;
        String str;
        String a;
        float f;
        boolean z2;
        ArrayList<TLRPC.Document> arrayList;
        int i;
        String G;
        byte b = this.a;
        x9a x9aVar = null;
        TLRPC.User user = null;
        boolean z3 = false;
        int i2 = 0;
        final boolean z4 = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView = ((hy1) obj3).a;
                long j = chatActivityEnterView.F3;
                a87 a87Var = chatActivityEnterView.I3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                lca b2 = lca.b((String) obj2, j, a87Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                ov1 ov1Var = chatActivityEnterView.E3;
                if (ov1Var != null) {
                    x9aVar = ov1Var.W6();
                }
                b2.K = x9aVar;
                b2.O = chatActivityEnterView.o7;
                b2.Q = l.longValue();
                b2.R = chatActivityEnterView.getSendMonoForumPeerId();
                b2.T = chatActivityEnterView.getSendMessageSuggestionParams();
                nca.B(chatActivityEnterView.R).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.n0.c();
                qx1 qx1Var = chatActivityEnterView.K0;
                chatActivityEnterView.o7 = 0L;
                qx1Var.setEffect(0L);
                return;
            case 1:
                j22 j22Var = (j22) obj3;
                y12 y12Var = (y12) obj2;
                Boolean bool = (Boolean) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i3 = j22Var.N2;
                tL_messages_toggleBotInAttachMenu.bot = fg7.s1(i3).o1(y12Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new pl(j22Var, y12Var, (byte) 18), 66);
                return;
            case 2:
                j22 j22Var2 = (j22) obj3;
                ((ov1) obj2).y5 = (la7) obj;
                boolean R0 = j22Var2.R0(true, 0, 0, j22Var2.W1, j22Var2.w0());
                dy1 dy1Var = j22Var2.m1;
                if (dy1Var != null) {
                    dy1Var.f(!R0);
                    j22Var2.m1 = null;
                    return;
                }
                return;
            case 3:
                ((e32) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 4:
                t22 t22Var = (t22) obj3;
                fg7 fg7Var = (fg7) obj2;
                Long l2 = (Long) obj;
                t22Var.u0 = false;
                if (l2 != null) {
                    user = fg7Var.X1(l2);
                }
                t22Var.t0 = user;
                if (user == null) {
                    z3 = true;
                }
                t22Var.v0 = z3;
                if (user != null) {
                    t22Var.f0();
                    return;
                }
                return;
            case 5:
                q59 q59Var = (q59) obj2;
                Long l3 = (Long) obj;
                j22 j22Var3 = ((g82) obj3).d;
                r59 f2 = r59.f(j22Var3.N2);
                long k0 = j22Var3.k0();
                int i4 = f2.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = fg7.s1(i4).j1(k0);
                tL_messages_sendQuickReplyMessages.shortcut_id = q59Var.a;
                vi7 a0 = vi7.a0(i4);
                a0.a.c(new du8(f2, a0, q59Var, tL_messages_sendQuickReplyMessages, (byte) 8));
                j22Var3.dismiss();
                return;
            case 6:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str2 = (String) obj;
                hn9 hn9Var = ((w82) obj3).K;
                if (pageblockmath != null) {
                    pageblockmath.source = str2;
                    hn9Var.g3.O(false);
                    return;
                }
                TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                pageblockmath2.source = str2;
                hn9Var.T1(pageblockmath2);
                return;
            case 7:
                h92 h92Var = (h92) obj3;
                tk7 tk7Var = h92Var.f;
                tk7Var.r(((TLRPC.WallPaper) obj2).settings.intensity, ((q0d) obj).a);
                tk7Var.s(tk7Var.f());
                View view = h92Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 8:
                to2 to2Var = (to2) obj3;
                to2Var.getClass();
                to2Var.Z(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 9:
                to2 to2Var2 = (to2) obj3;
                to2Var2.getClass();
                to2Var2.Y((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 10:
                aq2 aq2Var = (aq2) obj3;
                aq2Var.A0((TLRPC.Chat) obj2, aq2Var.k1, ((Boolean) obj).booleanValue());
                return;
            case 11:
                vx2 vx2Var = (vx2) obj3;
                e eVar = (e) obj2;
                Long l4 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l4.longValue() >= 0) {
                    bundle.putLong("user_id", l4.longValue());
                } else {
                    bundle.putLong("chat_id", -l4.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                vx2Var.d();
                return;
            case 12:
                rx2 rx2Var = (rx2) obj3;
                Boolean bool2 = (Boolean) obj;
                ((shc) obj2).a(bool2);
                if (bool2.booleanValue()) {
                    rx2Var.a.d();
                    return;
                }
                return;
            case 13:
                yk3 yk3Var = (yk3) obj3;
                Activity activity = (Activity) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    yk3Var.showDialog(new xs7(activity, !j1f.a(), new ii3(activity, (byte) 0)));
                    return;
                }
                return;
            case 14:
                final hp3 hp3Var = (hp3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                jp3 jp3Var = hp3Var.b;
                if (!jp3Var.h && !jp3Var.g) {
                    int i5 = jp3Var.v;
                    int[] iArr = jp3.F;
                    if (i5 >= 0 && i5 < 4 && num.intValue() >= iArr[jp3Var.v]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (num.intValue() < iArr[0] || num.intValue() - jp3Var.y >= 100 || num.intValue() - jp3Var.z < 100) {
                        z4 = false;
                    }
                    jp3Var.y = num.intValue();
                    if (!z && !z4) {
                        jp3Var.r = false;
                        return;
                    } else {
                        DictationLid.i(0, new so3() {
                            @Override
                            public final void a(float[] fArr, long j2, int i6) {
                                String str3;
                                vn3 vn3Var;
                                hp3 hp3Var2 = hp3.this;
                                boolean z5 = z4;
                                boolean z6 = z;
                                jp3 jp3Var2 = hp3Var2.b;
                                jp3Var2.r = false;
                                if (fArr != null) {
                                    jp3Var2.z = i6;
                                    int i7 = 0;
                                    while (true) {
                                        int[] iArr2 = jp3.F;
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
                                    jp3Var2.v = i7;
                                    StringBuilder sb = new StringBuilder("tinyasr: tinylid ");
                                    if (z5 && !z6) {
                                        str3 = "after a pause";
                                    } else {
                                        str3 = "at a step";
                                    }
                                    et2.w(sb, str3, "Dictation");
                                    if (!jp3Var2.h && !jp3Var2.g) {
                                        if (DictationAsr.E()) {
                                            jp3Var2.c.d(DictationLid.d, fArr, i6);
                                        }
                                        to3 l5 = DictationLid.l(DictationLid.h(i6), fArr);
                                        Log.d("Dictation", "tinyasr: tinylid " + i6 + " ms speech in " + j2 + " ms: " + l5 + " (route " + jp3Var2.l + ")");
                                        if (l5 != null) {
                                            String str4 = l5.a;
                                            if (l5.c) {
                                                vn3 vn3Var2 = jp3Var2.l;
                                                tn3 M = DictationAsr.M(str4, vn3Var2, false, false);
                                                if (M == null) {
                                                    vn3Var = null;
                                                } else {
                                                    vn3Var = new vn3(M, str4, (ArrayList) vn3Var2.d, (byte) 0);
                                                }
                                                if (vn3Var != null) {
                                                    tn3 tn3Var = (tn3) vn3Var.b;
                                                    vn3 vn3Var3 = jp3Var2.l;
                                                    if (tn3Var == ((tn3) vn3Var3.b) && ((String) vn3Var.c).equals((String) vn3Var3.c)) {
                                                        jp3Var2.s = true;
                                                        DictationLid.j(str4);
                                                        jp3Var2.k(str4);
                                                    } else if (!jp3Var2.s || l5.b >= 0.8f) {
                                                        jp3Var2.s = true;
                                                        DictationLid.j(str4);
                                                        jp3Var2.k(str4);
                                                        Log.d("Dictation", "tinyasr: switching to " + vn3Var);
                                                        jp3Var2.i(vn3Var);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }, jp3Var.a(), bArr);
                        return;
                    }
                }
                jp3Var.r = false;
                return;
            case 15:
                hy3 hy3Var = (hy3) obj3;
                j2d j2dVar = (j2d) obj;
                ey3 ey3Var = ((ey3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                if (j2dVar == null) {
                    str = "🌤";
                } else {
                    str = j2dVar.c;
                }
                sb.append(str);
                sb.append(" ");
                if (j2dVar == null) {
                    if (k2d.a()) {
                        a = "24°C";
                    } else {
                        a = "72°F";
                    }
                } else {
                    a = j2dVar.a();
                }
                sb.append(a);
                CharSequence m = zw3.m(sb.toString(), hy3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = ey3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, gl.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                ey3Var.k = staticLayout;
                float f3 = 0.0f;
                if (staticLayout.getLineCount() > 0) {
                    f = ey3Var.k.getLineWidth(0);
                } else {
                    f = 0.0f;
                }
                ey3Var.l = f;
                if (ey3Var.k.getLineCount() > 0) {
                    f3 = ey3Var.k.getLineLeft(0);
                }
                ey3Var.m = f3;
                ey3Var.b = gl.O(17.6f) + ey3Var.l;
                ey3Var.c = gl.O(36.0f);
                hy3Var.invalidate();
                hy3Var.requestLayout();
                return;
            case 16:
                sz3 sz3Var = (sz3) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) == null && !zArr[0]) {
                    zArr[0] = true;
                    gl.d3(new rz3(sz3Var, (byte) 1));
                    return;
                }
                return;
            case 17:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                i14 i14Var = (i14) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                i14Var.run();
                return;
            case 18:
                w24 w24Var = (w24) obj3;
                x24 x24Var = w24Var.a;
                x34 x34Var = x24Var.G;
                ov6 d0 = ov6.d0(x34Var.d1);
                String[] strArr = x34Var.X0;
                String str3 = x24Var.w;
                iv2 iv2Var = new iv2(w24Var, (String) obj2, (Runnable) obj, (byte) 9);
                if (!vja.E && !bgc.h(x34Var.d1).p()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                d0.X(strArr, str3, false, iv2Var, z2, false, true, false, 25);
                return;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                x24 x24Var2 = ((w24) obj3).a;
                if (ConnectionsManager.getInstance(x24Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    x24Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 20:
                r34 r34Var = (r34) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = ov6.d0(r34Var.x.R.d1).m0(ov6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        if (m0 != null) {
                            arrayList = m0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        r34Var.n.add(new q24(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 21:
                m88 m88Var = (m88) obj2;
                Integer num2 = (Integer) obj;
                mh4 mh4Var = ((jh4) obj3).e;
                if (!mh4Var.getUserConfig().p()) {
                    mh4Var.showDialog(new np8((e) mh4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                mh4Var.F = intValue;
                m88Var.a(intValue, true);
                ah4 ah4Var = mh4Var.J;
                if (ah4Var != null) {
                    if (!mh4Var.getUserConfig().p()) {
                        i = -1;
                    } else {
                        i = mh4Var.F;
                    }
                    ah4Var.d(i, true);
                }
                mh4Var.k0(true);
                return;
            case 22:
                pp4 pp4Var = (pp4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (pp4Var.R1 == null && !(pp4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    h31 I = p31.b0(eVar2).I(2131623990, gl.T2(ve6.a0(null, null, 2131750630, pp4Var.W1)), ve6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                }
                p31 b0 = p31.b0(eVar2);
                SpannableStringBuilder T2 = gl.T2(ve6.a0(null, null, 2131750578, pp4Var.W1));
                if (arrayList4.size() <= 0) {
                    G = ve6.G(pp4Var.Y1.size(), "FolderLinkUpdatedSubtitle", new Object[0]);
                } else {
                    G = ve6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]);
                }
                h31 I2 = b0.I(2131624026, T2, G);
                I2.j = 5000;
                I2.j();
                return;
            case 23:
                n05 n05Var = (n05) obj3;
                shc shcVar = (shc) obj2;
                Boolean bool3 = (Boolean) obj;
                if (shcVar != null) {
                    shcVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    n05Var.M0 = true;
                }
                n05Var.dismiss();
                return;
            case 24:
                od7 od7Var = (od7) obj2;
                if (((Object[]) obj)[1] == ((z1b) obj3)) {
                    od7Var.run();
                    return;
                }
                return;
            case 25:
                s55 s55Var = (s55) obj3;
                try {
                    ((shc) obj2).a((String) obj);
                    s55Var.close();
                    return;
                } catch (Throwable th) {
                    s55Var.close();
                    throw th;
                }
            case 26:
                ((s55) obj3).close();
                ((myc) obj2).a((String) obj);
                return;
            case 27:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (shc) obj2);
                return;
            case 28:
                p55 p55Var = (p55) obj3;
                nyc nycVar = (nyc) obj2;
                String str4 = (String) obj;
                if (str4 != null) {
                    p55Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str4));
                    nycVar.a(null, str4);
                    return;
                }
                c.S("prepare disable backup: done!");
                nycVar.a(p55Var, null);
                return;
            default:
                c cVar = (c) obj3;
                oyc oycVar = (oyc) obj2;
                String str5 = (String) obj;
                if (str5 != null) {
                    c.m("disableBackupWithoutUpdatingPhrase: ".concat(str5));
                    oycVar.a(str5);
                    return;
                }
                c.S("sending disableBackup to server");
                q58.a(cVar.a, new rb((byte) 6), null, null, null, new bp0(cVar, oycVar, (byte) 3), true, true, new l44((ql4) null, (w45) null));
                return;
        }
    }

    public gy1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
