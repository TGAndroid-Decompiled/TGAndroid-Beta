package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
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
public final class ox1 implements rfc {
    public final byte a;
    public final Object b;
    public final Object c;

    public ox1(c cVar, s45 s45Var, iwc iwcVar) {
        this.a = (byte) 29;
        this.b = s45Var;
        this.c = iwcVar;
    }

    @Override
    public final void a(Object obj) {
        Editable editable;
        s67 threadMessage;
        final boolean z;
        String str;
        String a;
        float f;
        boolean z2;
        ArrayList<TLRPC.Document> arrayList;
        int i;
        String G;
        byte b = this.a;
        String str2 = null;
        TLRPC.User user = null;
        u7a u7aVar = null;
        boolean z3 = false;
        int i2 = 0;
        final boolean z4 = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i3 = ChatActivityEnterView.f8;
                ((rfc) obj2).a((CharSequence) obj);
                ty1 ty1Var = chatActivityEnterView.F0;
                if (ty1Var != null) {
                    editable = ty1Var.getText();
                } else {
                    editable = null;
                }
                if (editable != null) {
                    str2 = editable.toString();
                }
                chatActivityEnterView.P6 = str2;
                return;
            case 1:
                Long l = (Long) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((sy1) obj3).a;
                long j = chatActivityEnterView2.F3;
                s67 s67Var = chatActivityEnterView2.I3;
                threadMessage = chatActivityEnterView2.getThreadMessage();
                haa b2 = haa.b((String) obj2, j, s67Var, threadMessage, null, false, null, null, null, true, 0, 0, null, false);
                zv1 zv1Var = chatActivityEnterView2.E3;
                if (zv1Var != null) {
                    u7aVar = zv1Var.X6();
                }
                b2.K = u7aVar;
                b2.O = chatActivityEnterView2.w7;
                b2.Q = l.longValue();
                b2.R = chatActivityEnterView2.getSendMonoForumPeerId();
                b2.T = chatActivityEnterView2.getSendMessageSuggestionParams();
                jaa.B(chatActivityEnterView2.R).q0(b2);
                chatActivityEnterView2.setFieldText("");
                chatActivityEnterView2.n0.c();
                cy1 cy1Var = chatActivityEnterView2.K0;
                chatActivityEnterView2.w7 = 0L;
                cy1Var.setEffect(0L);
                return;
            case 2:
                o22 o22Var = (o22) obj3;
                h22 h22Var = (h22) obj2;
                Boolean bool = (Boolean) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                int i4 = o22Var.G3;
                tL_messages_toggleBotInAttachMenu.bot = ye7.t1(i4).p1(h22Var.c.bot_id);
                tL_messages_toggleBotInAttachMenu.enabled = true;
                tL_messages_toggleBotInAttachMenu.write_allowed = true;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_toggleBotInAttachMenu, new qm(o22Var, h22Var, (byte) 18), 66);
                return;
            case 3:
                o22 o22Var2 = (o22) obj3;
                ((zv1) obj2).y5 = (e97) obj;
                boolean q1 = o22Var2.q1(true, 0, 0, o22Var2.K2, o22Var2.b1());
                py1 py1Var = o22Var2.b2;
                if (py1Var != null) {
                    py1Var.f(!q1);
                    o22Var2.b2 = null;
                    return;
                }
                return;
            case 4:
                ((k32) obj3).getWebViewContainer().D((String) obj2, (String) obj, false);
                return;
            case 5:
                y22 y22Var = (y22) obj3;
                ye7 ye7Var = (ye7) obj2;
                Long l2 = (Long) obj;
                y22Var.j0 = false;
                if (l2 != null) {
                    user = ye7Var.Y1(l2);
                }
                y22Var.i0 = user;
                if (user == null) {
                    z3 = true;
                }
                y22Var.k0 = z3;
                if (user != null) {
                    y22Var.R();
                    return;
                }
                return;
            case 6:
                p39 p39Var = (p39) obj2;
                Long l3 = (Long) obj;
                q39 f2 = q39.f(aec.t0);
                o22 o22Var3 = ((i82) obj3).b;
                long W0 = o22Var3.W0();
                int i5 = f2.a;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = ye7.t1(i5).k1(W0);
                tL_messages_sendQuickReplyMessages.shortcut_id = p39Var.a;
                nh7 a0 = nh7.a0(i5);
                a0.a.c(new as8(f2, a0, p39Var, tL_messages_sendQuickReplyMessages, (byte) 7));
                o22Var3.dismiss();
                return;
            case 7:
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str3 = (String) obj;
                hl9 hl9Var = ((y82) obj3).r;
                if (pageblockmath != null) {
                    pageblockmath.source = str3;
                    hl9Var.g3.O(false);
                    return;
                }
                TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                pageblockmath2.source = str3;
                hl9Var.P1(pageblockmath2);
                return;
            case 8:
                j92 j92Var = (j92) obj3;
                lj7 lj7Var = j92Var.f;
                lj7Var.r(((TLRPC.WallPaper) obj2).settings.intensity, ((fyc) obj).a);
                lj7Var.s(lj7Var.f());
                View view = j92Var.b;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                wo2 wo2Var = (wo2) obj3;
                wo2Var.getClass();
                wo2Var.a0(((TLRPC.Chat) obj2).id, ((Boolean) obj).booleanValue());
                return;
            case 10:
                wo2 wo2Var2 = (wo2) obj3;
                wo2Var2.getClass();
                wo2Var2.Z((String) obj2, ((Boolean) obj).booleanValue());
                return;
            case 11:
                dq2 dq2Var = (dq2) obj3;
                dq2Var.G0((TLRPC.Chat) obj2, dq2Var.o1, ((Boolean) obj).booleanValue());
                return;
            case 12:
                xx2 xx2Var = (xx2) obj3;
                e eVar = (e) obj2;
                Long l4 = (Long) obj;
                Bundle bundle = new Bundle();
                if (l4.longValue() >= 0) {
                    bundle.putLong("user_id", l4.longValue());
                } else {
                    bundle.putLong("chat_id", -l4.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                xx2Var.d();
                return;
            case 13:
                tx2 tx2Var = (tx2) obj3;
                Boolean bool2 = (Boolean) obj;
                ((rfc) obj2).a(bool2);
                if (bool2.booleanValue()) {
                    tx2Var.a.d();
                    return;
                }
                return;
            case 14:
                bl3 bl3Var = (bl3) obj3;
                Activity activity = (Activity) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    bl3Var.showDialog(new xq7(activity, !wye.a(), new li3(activity, (byte) 0)));
                    return;
                }
                return;
            case 15:
                final hp3 hp3Var = (hp3) obj3;
                byte[] bArr = (byte[]) obj2;
                Integer num = (Integer) obj;
                jp3 jp3Var = hp3Var.b;
                if (!jp3Var.h && !jp3Var.g) {
                    int i6 = jp3Var.v;
                    int[] iArr = jp3.F;
                    if (i6 >= 0 && i6 < 4 && num.intValue() >= iArr[jp3Var.v]) {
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
                            public final void a(float[] fArr, long j2, int i7) {
                                String str4;
                                wn3 wn3Var;
                                hp3 hp3Var2 = hp3.this;
                                boolean z5 = z4;
                                boolean z6 = z;
                                jp3 jp3Var2 = hp3Var2.b;
                                jp3Var2.r = false;
                                if (fArr != null) {
                                    jp3Var2.z = i7;
                                    int i8 = 0;
                                    while (true) {
                                        int[] iArr2 = jp3.F;
                                        if (i8 < 4) {
                                            if (iArr2[i8] > i7) {
                                                break;
                                            }
                                            i8++;
                                        } else {
                                            i8 = 4;
                                            break;
                                        }
                                    }
                                    jp3Var2.v = i8;
                                    StringBuilder sb = new StringBuilder("tinyasr: tinylid ");
                                    if (z5 && !z6) {
                                        str4 = "after a pause";
                                    } else {
                                        str4 = "at a step";
                                    }
                                    ht2.x(sb, str4, "Dictation");
                                    if (!jp3Var2.h && !jp3Var2.g) {
                                        if (DictationAsr.E()) {
                                            jp3Var2.c.d(DictationLid.d, fArr, i7);
                                        }
                                        to3 l5 = DictationLid.l(DictationLid.h(i7), fArr);
                                        Log.d("Dictation", "tinyasr: tinylid " + i7 + " ms speech in " + j2 + " ms: " + l5 + " (route " + jp3Var2.l + ")");
                                        if (l5 != null) {
                                            String str5 = l5.a;
                                            if (l5.c) {
                                                wn3 wn3Var2 = jp3Var2.l;
                                                un3 M = DictationAsr.M(str5, wn3Var2, false, false);
                                                if (M == null) {
                                                    wn3Var = null;
                                                } else {
                                                    wn3Var = new wn3(M, str5, (ArrayList) wn3Var2.d, (byte) 0);
                                                }
                                                if (wn3Var != null) {
                                                    un3 un3Var = (un3) wn3Var.b;
                                                    wn3 wn3Var3 = jp3Var2.l;
                                                    if (un3Var == ((un3) wn3Var3.b) && ((String) wn3Var.c).equals((String) wn3Var3.c)) {
                                                        jp3Var2.s = true;
                                                        DictationLid.j(str5);
                                                        jp3Var2.k(str5);
                                                    } else if (!jp3Var2.s || l5.b >= 0.8f) {
                                                        jp3Var2.s = true;
                                                        DictationLid.j(str5);
                                                        jp3Var2.k(str5);
                                                        Log.d("Dictation", "tinyasr: switching to " + wn3Var);
                                                        jp3Var2.i(wn3Var);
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
            case 16:
                dy3 dy3Var = (dy3) obj3;
                a0d a0dVar = (a0d) obj;
                ay3 ay3Var = ((ay3[]) obj2)[0];
                StringBuilder sb = new StringBuilder();
                if (a0dVar == null) {
                    str = "🌤";
                } else {
                    str = a0dVar.c;
                }
                sb.append(str);
                sb.append(" ");
                if (a0dVar == null) {
                    if (b0d.a()) {
                        a = "24°C";
                    } else {
                        a = "72°F";
                    }
                } else {
                    a = a0dVar.a();
                }
                sb.append(a);
                CharSequence m = uw3.m(sb.toString(), dy3Var.b.getFontMetricsInt(), false, null, 0);
                TextPaint textPaint = ay3Var.o.b;
                StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(m, textPaint, hm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                ay3Var.k = staticLayout;
                float f3 = 0.0f;
                if (staticLayout.getLineCount() > 0) {
                    f = ay3Var.k.getLineWidth(0);
                } else {
                    f = 0.0f;
                }
                ay3Var.l = f;
                if (ay3Var.k.getLineCount() > 0) {
                    f3 = ay3Var.k.getLineLeft(0);
                }
                ay3Var.m = f3;
                ay3Var.b = hm.N(17.6f) + ay3Var.l;
                ay3Var.c = hm.N(36.0f);
                dy3Var.invalidate();
                dy3Var.requestLayout();
                return;
            case 17:
                oz3 oz3Var = (oz3) obj3;
                boolean[] zArr = (boolean[]) obj2;
                if (((TLRPC.TL_messages_stickerSet) obj) == null && !zArr[0]) {
                    zArr[0] = true;
                    hm.c3(new nz3(oz3Var, (byte) 1));
                    return;
                }
                return;
            case 18:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                lx3 lx3Var = (lx3) obj2;
                TLRPC.TL_emojiList tL_emojiList = (TLRPC.TL_emojiList) obj;
                if (tL_emojiList != null) {
                    linkedHashSet.addAll(tL_emojiList.document_id);
                }
                lx3Var.run();
                return;
            case 19:
                s24 s24Var = (s24) obj3;
                t24 t24Var = s24Var.a;
                t34 t34Var = t24Var.G;
                iu6 d0 = iu6.d0(t34Var.d1);
                String[] strArr = t34Var.X0;
                String str4 = t24Var.w;
                kv2 kv2Var = new kv2(s24Var, (String) obj2, (Runnable) obj, (byte) 9);
                if (!rha.E && !aec.h(t34Var.d1).p()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                d0.X(strArr, str4, false, kv2Var, z2, false, true, false, 25);
                return;
            case 20:
                ArrayList arrayList2 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                t24 t24Var2 = ((s24) obj3).a;
                if (ConnectionsManager.getInstance(t24Var2.G.d1).getConnectionState() != 3) {
                    runnable.run();
                    return;
                } else {
                    t24Var2.F(runnable, arrayList2, false);
                    return;
                }
            case 21:
                n34 n34Var = (n34) obj3;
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
                        TLRPC.TL_messages_stickerSet m0 = iu6.d0(n34Var.x.R.d1).m0(iu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        if (m0 != null) {
                            arrayList = m0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        n34Var.n.add(new m24(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 22:
                l68 l68Var = (l68) obj2;
                Integer num2 = (Integer) obj;
                rg4 rg4Var = ((og4) obj3).e;
                if (!rg4Var.getUserConfig().p()) {
                    rg4Var.showDialog(new jn8((e) rg4Var, 35, true));
                    return;
                }
                int intValue = num2.intValue();
                rg4Var.F = intValue;
                l68Var.a(intValue, true);
                gg4 gg4Var = rg4Var.J;
                if (gg4Var != null) {
                    if (!rg4Var.getUserConfig().p()) {
                        i = -1;
                    } else {
                        i = rg4Var.F;
                    }
                    gg4Var.d(i, true);
                }
                rg4Var.l0(true);
                return;
            case 23:
                so4 so4Var = (so4) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                e eVar2 = (e) obj;
                if (so4Var.V1 == null && !(so4Var.U1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready)) {
                    v31 I = d41.b0(eVar2).I(2131623990, hm.S2(nd6.a0(null, null, 2131750606, so4Var.a2)), nd6.G(arrayList4.size(), "FolderLinkAddedSubtitle", new Object[0]));
                    I.j = 5000;
                    I.j();
                    return;
                }
                d41 b0 = d41.b0(eVar2);
                SpannableStringBuilder S2 = hm.S2(nd6.a0(null, null, 2131750554, so4Var.a2));
                if (arrayList4.size() <= 0) {
                    G = nd6.G(so4Var.c2.size(), "FolderLinkUpdatedSubtitle", new Object[0]);
                } else {
                    G = nd6.G(arrayList4.size(), "FolderLinkUpdatedJoinedSubtitle", new Object[0]);
                }
                v31 I2 = b0.I(2131624026, S2, G);
                I2.j = 5000;
                I2.j();
                return;
            case 24:
                rz4 rz4Var = (rz4) obj3;
                rfc rfcVar = (rfc) obj2;
                Boolean bool3 = (Boolean) obj;
                if (rfcVar != null) {
                    rfcVar.a(bool3);
                }
                if (bool3.booleanValue()) {
                    rz4Var.O0 = true;
                }
                rz4Var.dismiss();
                return;
            case 25:
                ic7 ic7Var = (ic7) obj2;
                if (((Object[]) obj)[1] == ((vza) obj3)) {
                    ic7Var.run();
                    return;
                }
                return;
            case 26:
                v45 v45Var = (v45) obj3;
                try {
                    ((rfc) obj2).a((String) obj);
                    v45Var.close();
                    return;
                } catch (Throwable th) {
                    v45Var.close();
                    throw th;
                }
            case 27:
                ((v45) obj3).close();
                ((hwc) obj2).a((String) obj);
                return;
            case 28:
                ((c) obj3).q.put((TL_wallet.walletTransaction) obj, (rfc) obj2);
                return;
            default:
                s45 s45Var = (s45) obj3;
                iwc iwcVar = (iwc) obj2;
                String str5 = (String) obj;
                if (str5 != null) {
                    s45Var.close();
                    c.m("prepare disable backup, failed to save secret phrase to local storage: ".concat(str5));
                    iwcVar.a(null, str5);
                    return;
                }
                c.P("prepare disable backup: done!");
                iwcVar.a(s45Var, null);
                return;
        }
    }

    public ox1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
