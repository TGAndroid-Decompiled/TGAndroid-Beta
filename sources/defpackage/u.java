package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.p;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.ProfileActivity;
public final class u implements i99 {
    public final byte a;
    public final Object b;

    public u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        ig4 ig4Var;
        rg4 rg4Var = (rg4) this.b;
        if (rg4Var.getParentActivity() != null && (ig4Var = (ig4) rg4Var.Q.get(i)) != null) {
            View.OnClickListener onClickListener = ig4Var.c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return;
            }
            int i2 = ig4Var.a;
            if (i2 == 1) {
                xdc xdcVar = (xdc) view;
                rg4Var.B0(ig4Var, xdcVar.getName(), xdcVar.getCurrentObject(), ig4Var.g);
            } else if (i2 == 7) {
                lx3 lx3Var = new lx3(rg4Var, ig4Var, (byte) 27);
                if (rg4Var.c.x.f) {
                    rg4Var.y0(lx3Var, false);
                } else {
                    lx3Var.run();
                }
            } else if (i2 == 8 || (i2 == 4 && ig4Var.k == 2131232036)) {
                ee7 ee7Var = rg4Var.r;
                boolean z = rg4Var.s;
                xx0 xx0Var = xx0.APP_ERROR;
                if (z && rg4Var.c.x.f) {
                    float f = -rg4Var.R;
                    rg4Var.R = f;
                    hm.A3(f, view, null);
                    xx0Var.a();
                    rg4Var.w = true;
                    ei5 ei5Var = rg4Var.S;
                    if ((ei5Var != null && ei5Var.W) || !(rg4Var.fragmentView instanceof FrameLayout)) {
                        return;
                    }
                    ei5 ei5Var2 = new ei5(rg4Var.getParentActivity(), 1);
                    ei5Var2.q(true);
                    ei5Var2.d = 2300L;
                    ei5Var2.U = true;
                    ei5Var2.e = true;
                    ei5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                    ei5Var2.v0 = -hm.L(10.0f);
                    rg4Var.S = ei5Var2;
                    ei5Var2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                    ei5Var2.l(rg4Var.getBaseSimpleGlass().c);
                    ei5Var2.u(nd6.M0(2131750708, null));
                    ei5Var2.r0 = new uh(ei5Var2, (byte) 2);
                    ((FrameLayout) rg4Var.fragmentView).addView(ei5Var2, dve.e(-1, 150, 55));
                    ei5Var2.y(rg4Var.c, true);
                    return;
                }
                if (!TextUtils.isEmpty(rg4Var.x) || !TextUtils.isEmpty(ee7Var.b)) {
                    int i3 = rg4Var.E;
                    int i4 = ye7.t5;
                    if ((i3 & (-1537)) == 0 && rg4Var.H.isEmpty() && !rg4Var.G.isEmpty()) {
                        rg4Var.y0(new sf4(rg4Var, (byte) 1), false);
                        return;
                    }
                }
                float f2 = -rg4Var.R;
                rg4Var.R = f2;
                hm.A3(f2, view, null);
                xx0Var.a();
                if (TextUtils.isEmpty(rg4Var.x) && TextUtils.isEmpty(ee7Var.b)) {
                    yqb.x(null, 2131750695, d41.b0(rg4Var), null);
                    return;
                }
                int i5 = rg4Var.E;
                int i6 = ye7.t5;
                if ((i5 & (-1537)) != 0) {
                    if (!rg4Var.H.isEmpty()) {
                        yqb.x(null, 2131750692, d41.b0(rg4Var), null);
                    } else {
                        yqb.x(null, 2131750693, d41.b0(rg4Var), null);
                    }
                } else if (rg4Var.G.isEmpty()) {
                    yqb.x(null, 2131750696, d41.b0(rg4Var), null);
                } else {
                    yqb.x(null, 2131750694, d41.b0(rg4Var), null);
                }
            }
        }
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        jc0 jc0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        bab babVar;
        pz2 pz2Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        wm wmVar;
        wqb resourceProvider;
        TLRPC.StickerSet stickerSet2;
        int i2 = 3;
        int i3 = 4;
        int i4 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r14 = null;
        r14 = null;
        mz2 O = null;
        obj = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                ((b1) this.b).Q2.G(i - 1);
                return;
            case 1:
                ((f0) this.b).b2.G(i - 1);
                return;
            case 2:
                ((cc) this.b).H0(i);
                return;
            case 3:
                bd bdVar = ((xc) this.b).s;
                xc xcVar = bdVar.E;
                if (i >= 0) {
                    ArrayList arrayList = bdVar.S;
                    if (i < arrayList.size() && ((yc) arrayList.get(i)).b != null) {
                        TL_agent.agentModel agentmodel = ((yc) arrayList.get(i)).b;
                        nc ncVar = bdVar.y;
                        ooa ooaVar = bdVar.c;
                        if (ooaVar.I) {
                            TL_agent.settings settingsVar = ncVar.d;
                            int i6 = ncVar.a;
                            String str = bdVar.F;
                            if (!TextUtils.isEmpty(str) && agentmodel != null && !TextUtils.isEmpty(agentmodel.id)) {
                                ArrayList e = ncVar.e(str);
                                for (int size = e.size() - 1; size >= 0; size--) {
                                    if (TextUtils.equals(((TL_agent.agentModel) e.get(size)).id, agentmodel.id)) {
                                        e.remove(size);
                                    }
                                }
                                e.add(0, agentmodel);
                                while (e.size() > 4) {
                                    te4.v(1, e);
                                }
                                int size2 = e.size();
                                int i7 = 0;
                                while (i7 < size2) {
                                    Object obj2 = e.get(i7);
                                    i7++;
                                    i3 += ((TL_agent.agentModel) obj2).getObjectSize();
                                }
                                SerializedData serializedData = new SerializedData(i3);
                                serializedData.writeInt32(e.size());
                                int size3 = e.size();
                                int i8 = 0;
                                while (i8 < size3) {
                                    Object obj3 = e.get(i8);
                                    i8++;
                                    ((TL_agent.agentModel) obj3).serializeToStream(serializedData);
                                }
                                String f = Utilities.f(serializedData.toByteArray());
                                serializedData.cleanup();
                                ye7.t1(i6).Y3.edit().putString("agentRecentModels_" + str, f).apply();
                            }
                            if (settingsVar == null || !TextUtils.equals(settingsVar.model, agentmodel.id)) {
                                bdVar.M = agentmodel.id;
                                xcVar.c.f();
                                TL_agent.settings settingsVar2 = ncVar.d;
                                if (settingsVar2 != null) {
                                    settingsVar2.model = agentmodel.id;
                                    settingsVar2.model_name = agentmodel.name;
                                    settingsVar2.effort_supported = agentmodel.effort_supported;
                                    ncVar.i();
                                }
                                TL_agent.setModel setmodel = new TL_agent.setModel();
                                setmodel.model = agentmodel.id;
                                ConnectionsManager.getInstance(i6).sendRequestTyped(setmodel, new lc((byte) 0), new mc(ncVar, (byte) 5));
                            }
                            if (xcVar.a.isFocused()) {
                                hm.t1(xcVar.a);
                            }
                            ooaVar.a(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ct ctVar = (ct) this.b;
                if (i >= 0 && i < ctVar.h.size()) {
                    byte b = ((at) ctVar.h.get(i)).d;
                    if (b == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = ctVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((xnb) view).setChecked(z);
                        ctVar.c = true;
                        return;
                    } else if (b == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = ctVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((xnb) view).setChecked(z2);
                        ctVar.c = true;
                        return;
                    } else if (b == 7) {
                        if (!ctVar.getUserConfig().p() && !ctVar.getMessagesController().m4.T0.f && !ctVar.d.archive_and_mute_new_noncontact_peers) {
                            n31 n31Var = new n31(ctVar.getParentActivity(), ctVar.getResourceProvider());
                            n31Var.b.setText(hm.N2(nd6.M0(2131743489, null), brb.xj, 0, new c1(ctVar, (byte) 20), null));
                            n31Var.b.setSingleLine(false);
                            n31Var.b.setPadding(0, hm.L(4.0f), 0, hm.L(4.0f));
                            n31Var.a.setImageResource(2131232368);
                            v31.g(ctVar, n31Var, 3500).j();
                            int i9 = -ctVar.e;
                            ctVar.e = i9;
                            hm.A3(i9, view, null);
                            xx0.APP_ERROR.a();
                            return;
                        }
                        TLRPC.GlobalPrivacySettings globalPrivacySettings3 = ctVar.d;
                        boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                        globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                        ((xnb) view).setChecked(z3);
                        ctVar.c = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                ht htVar = (ht) this.b;
                if (i >= htVar.y && i < htVar.E && htVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) htVar.h.get(i - htVar.y);
                    if (stickerSetCovered.set.id != 0) {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetID();
                        stickerSet = stickerSetCovered.set;
                        tL_inputStickerSetShortName.id = stickerSet.id;
                    } else {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        stickerSet = stickerSetCovered.set;
                        tL_inputStickerSetShortName.short_name = stickerSet.short_name;
                    }
                    TLRPC.InputStickerSet inputStickerSet = tL_inputStickerSetShortName;
                    inputStickerSet.access_hash = stickerSet.access_hash;
                    p7b p7bVar = new p7b(htVar.getParentActivity(), htVar, inputStickerSet, null, null, null);
                    p7bVar.W1 = new ft(htVar, view, stickerSetCovered);
                    htVar.showDialog(p7bVar);
                    return;
                }
                return;
            case 6:
                ((cs9) this.b).c0(i);
                return;
            case 7:
                kc0 kc0Var = (kc0) this.b;
                js jsVar = kc0Var.i3;
                oc0 oc0Var = kc0Var.k3;
                if (view instanceof lc0) {
                    lc0 lc0Var = (lc0) view;
                    if (!lc0Var.d) {
                        jc0 jc0Var2 = lc0Var.a;
                        kc0Var.h3 = jc0Var2.a;
                        oc0Var.a.b(jc0Var2, false);
                        if (jsVar != null) {
                            jsVar.f();
                        }
                        oc0Var.s0();
                        return;
                    }
                }
                if (kc0Var.h3 != 1 && (jc0Var = kc0Var.j3) != null) {
                    kc0Var.h3 = 1;
                    oc0Var.a.b(jc0Var, true);
                    if (jsVar != null) {
                        jsVar.f();
                    }
                    oc0Var.s0();
                    return;
                } else if (oc0Var.T == null) {
                    if (!oc0Var.a.w) {
                        oc0Var.l0(true, true, true);
                    }
                    jc0 jc0Var3 = oc0Var.a.h;
                    boolean[] zArr2 = {false};
                    hm.U2(oc0Var.getParentActivity(), oc0Var.getClassGuid());
                    ac0 ac0Var = new ac0(oc0Var, oc0Var.getParentActivity());
                    oc0Var.T = ac0Var;
                    ac0Var.J();
                    oc0Var.T.L0 = false;
                    oc0Var.h = true;
                    oc0Var.e.setBackground(new BitmapDrawable(oc0Var.getParentActivity().getResources(), hm.h2(12.0f, 10, oc0Var.fragmentView)));
                    oc0Var.h = false;
                    oc0Var.e.setVisibility(0);
                    oc0Var.e.setAlpha(0.0f);
                    oc0Var.f = true;
                    oc0Var.fragmentView.invalidate();
                    oc0Var.e.animate().setListener(new bc0(oc0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    oc0Var.Z = new Object();
                    p pVar = new p(oc0Var.getParentActivity(), false, new zb0(oc0Var, (byte) 2));
                    jc0 jc0Var4 = oc0Var.a.h;
                    if (jc0Var4 != null) {
                        jc0 jc0Var5 = oc0Var.Z;
                        int i10 = jc0Var4.f;
                        jc0Var5.f = i10;
                        pVar.e(i10, 3);
                        jc0 jc0Var6 = oc0Var.Z;
                        int i11 = oc0Var.a.h.e;
                        jc0Var6.e = i11;
                        pVar.e(i11, 2);
                        jc0 jc0Var7 = oc0Var.Z;
                        int i12 = oc0Var.a.h.d;
                        jc0Var7.d = i12;
                        pVar.e(i12, 1);
                        jc0 jc0Var8 = oc0Var.Z;
                        int i13 = oc0Var.a.h.c;
                        jc0Var8.c = i13;
                        pVar.e(i13, 0);
                    }
                    jc0 jc0Var9 = oc0Var.Z;
                    if (jc0Var9.f != 0) {
                        i2 = 4;
                    } else if (jc0Var9.e == 0) {
                        if (jc0Var9.d != 0) {
                            i2 = 2;
                        } else {
                            i2 = 1;
                        }
                    }
                    pVar.f(-1, 4, i2, false);
                    oc0Var.a.b(oc0Var.Z, true);
                    oc0Var.s0();
                    LinearLayout linearLayout = new LinearLayout(oc0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, hm.L(8.0f), 0, 0);
                    linearLayout.addView(pVar);
                    FrameLayout frameLayout = new FrameLayout(oc0Var.getParentActivity());
                    frameLayout.setBackground(sqb.f(brb.Fi, 8.0f));
                    TextView textView = new TextView(oc0Var.getParentActivity());
                    ht2.r(14.0f, 1, 2131745234, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(hm.o());
                    asb.X(textView, brb.Ji, null);
                    frameLayout.addView(textView, dve.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, dve.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(oc0Var, zArr2, (byte) 22));
                    ac0 ac0Var2 = oc0Var.T;
                    ac0Var2.O = linearLayout;
                    ac0Var2.Q0 = true;
                    ac0Var2.p0 = false;
                    ac0Var2.show();
                    oc0Var.isLightStatusBar();
                    return;
                } else {
                    return;
                }
            case 8:
                gs0 gs0Var = (gs0) this.b;
                wia wiaVar = gs0Var.a0;
                e eVar = wiaVar.a;
                if (view instanceof dma) {
                    s67 messageObject = ((dma) view).getMessageObject();
                    if (wiaVar.H.F1) {
                        if (wiaVar.c(messageObject)) {
                            wiaVar.g(messageObject);
                            return;
                        } else {
                            wiaVar.e(messageObject);
                            return;
                        }
                    }
                    lfb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = gs0Var.getContext();
                    int e1 = messageObject.e1();
                    m8b m8bVar = gs0Var.a;
                    i9b a = i9b.a(gs0Var.f);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i5 = hm.L(68.0f);
                    }
                    a.s += i5;
                    orCreateStoryViewer.G(context, e1, m8bVar, a);
                    return;
                }
                return;
            case 9:
                ui1 ui1Var = (ui1) this.b;
                ArrayList arrayList2 = ui1Var.c;
                srb srbVar = ui1Var.d;
                if (i >= 0 && i < arrayList2.size()) {
                    tf2 tf2Var = (tf2) arrayList2.get(i);
                    ui1Var.a(tf2Var.a(), true);
                    if (view.getLeft() < hm.L(24.0f) + srbVar.getPaddingLeft()) {
                        srbVar.y0(-((hm.L(48.0f) + srbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (srbVar.getMeasuredWidth() - srbVar.getPaddingRight()) - hm.L(24.0f)) {
                        srbVar.y0(mk9.f(48.0f, srbVar.getMeasuredWidth() - srbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    rfc rfcVar = ui1Var.r;
                    if (rfcVar != null) {
                        rfcVar.a(tf2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 10:
                i82 i82Var = (i82) this.b;
                f82 f82Var = i82Var.y;
                o22 o22Var = i82Var.b;
                aa9 adapter = i82Var.s.getAdapter();
                g82 g82Var = i82Var.E;
                if (adapter == g82Var) {
                    ArrayList arrayList3 = g82Var.d;
                    int i14 = i - 1;
                    if (i14 >= 0 && i14 < arrayList3.size()) {
                        obj = arrayList3.get(i14);
                    }
                } else {
                    int S = f82Var.S(i);
                    int Q = f82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = f82Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof p39) {
                    if (!aec.h(o22Var.G3).p()) {
                        if (o22Var.Z1 != null) {
                            new jn8(o22Var.Z1, i82Var.getContext(), o22Var.G3, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    p39 p39Var = (p39) obj;
                    jk.X(o22Var.G3, o22Var.W0(), p39Var.a(), new ox1(i82Var, p39Var, (byte) 6));
                    return;
                }
                return;
            case 11:
                rb2 rb2Var = (rb2) this.b;
                boolean z4 = rb2Var.s;
                if (rb2Var.getParentActivity() != null) {
                    aa9 adapter2 = rb2Var.b.getAdapter();
                    qb2 qb2Var = rb2Var.e;
                    if (adapter2 == qb2Var) {
                        chat = (TLRPC.Chat) qb2Var.d.get(i);
                    } else {
                        int i15 = rb2Var.H;
                        if (i >= i15 && i < rb2Var.I) {
                            chat = (TLRPC.Chat) rb2Var.w.get(i - i15);
                        } else {
                            chat = null;
                        }
                    }
                    if (chat != null) {
                        if (z4 && rb2Var.h.linked_chat_id == 0) {
                            rb2Var.f0(chat, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", chat.id);
                        rb2Var.presentFragment(new zv1(bundle));
                        return;
                    } else if (i == rb2Var.G) {
                        if (z4 && rb2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{rb2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat2 = rb2Var.f;
                            if (chat2 != null) {
                                bundle2.putString("title", nd6.a0("GroupCreateDiscussionDefaultName", null, 2131749176, chat2.title));
                            }
                            re5 re5Var = new re5(bundle2);
                            re5Var.Z = new jb2(rb2Var);
                            rb2Var.presentFragment(re5Var);
                            return;
                        } else if (!rb2Var.w.isEmpty()) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) rb2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rb2Var.getParentActivity());
                            if (z4) {
                                M0 = nd6.M0(2131751304, null);
                                a0 = nd6.a0("DiscussionUnlinkChannelAlert", null, 2131751305, chat3.title);
                            } else {
                                M0 = nd6.M0(2131751306, null);
                                a0 = nd6.a0("DiscussionUnlinkGroupAlert", null, 2131751303, chat3.title);
                            }
                            alertDialog$Builder.a.S = M0;
                            alertDialog$Builder.a.U = hm.S2(a0);
                            alertDialog$Builder.j(nd6.M0(2131751307, null), new yc1(rb2Var, (byte) 25));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            ie ieVar = alertDialog$Builder.a;
                            rb2Var.showDialog(ieVar);
                            TextView textView2 = (TextView) ieVar.c(-1);
                            if (textView2 != null) {
                                asb.X(textView2, brb.q7, null);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            case 12:
                ke2 ke2Var = (ke2) this.b;
                ArrayList arrayList4 = ke2Var.n;
                if (i > 2) {
                    xb0 xb0Var = (xb0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList4.get(i - 3);
                    boolean contains = ke2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList5 = ke2Var.d;
                    String str2 = tL_availableReaction.reaction;
                    if (!contains) {
                        arrayList5.add(str2);
                    } else {
                        arrayList5.remove(str2);
                        if (ke2Var.d.isEmpty()) {
                            je2 je2Var = ke2Var.h;
                            if (je2Var != null) {
                                je2Var.q(2, arrayList4.size() + 1);
                            }
                            ke2Var.a0(2, true);
                        }
                    }
                    Switch r0 = xb0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    vh2 vh2Var = xb0Var.d;
                    if (vh2Var != null) {
                        vh2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                uf2 uf2Var = (uf2) this.b;
                u99 u99Var = uf2Var.v1;
                sf2 sf2Var = uf2Var.q1;
                if (sf2Var.d.get(i) != uf2Var.F1 && uf2Var.K1 == null) {
                    uf2Var.F1 = (tf2) sf2Var.d.get(i);
                    uf2Var.N0();
                    sf2Var.E(i);
                    uf2Var.b.postDelayed(new gg0(uf2Var, i, (byte) 2), 100L);
                    while (i5 < u99Var.getChildCount()) {
                        cub cubVar = (cub) u99Var.getChildAt(i5);
                        if (cubVar != view && (babVar = cubVar.K) != null) {
                            hm.r(babVar);
                            cubVar.K.run();
                        }
                        i5++;
                    }
                    if (!((tf2) sf2Var.d.get(i)).a.a) {
                        ((cub) view).e();
                    }
                    uf2Var.V0(true);
                    return;
                }
                return;
            case 14:
                jh2 jh2Var = (jh2) this.b;
                ebc G = jh2Var.Z1.G(i - 1);
                if (G != null) {
                    u51 u51Var = jh2Var.U1;
                    if (!u51Var.h(G)) {
                        int i16 = G.d;
                        if (i16 == -1) {
                            jh2Var.a2 = true;
                            u51Var.h = true;
                            jh2Var.Z1.O(true);
                            jh2Var.Z0(true);
                            return;
                        }
                        int i17 = jh2.f2;
                        if (i16 == -2) {
                            jh2Var.a2 = false;
                            u51Var.h = false;
                            jh2Var.Z1.O(true);
                            jh2Var.Z0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 15:
                rfc rfcVar2 = ((lm2) this.b).c;
                if (rfcVar2 != null) {
                    rfcVar2.a((hm2) hm2.a().get(i));
                    return;
                }
                return;
            case 16:
                qo2 qo2Var = (qo2) this.b;
                int i18 = qo2Var.S1.G(i - 1).d;
                if (i18 == 151) {
                    qo2Var.a1(false);
                    return;
                } else if (i18 == 150) {
                    qo2Var.a1(true);
                    return;
                } else {
                    return;
                }
            case 17:
                tx2 tx2Var = (tx2) this.b;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((wx2) view).d;
                xx2 xx2Var = tx2Var.a;
                l63 reactionsWindow = xx2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    u7b.c(null, xx2Var.c0, xx2Var.z.getContext(), new q92(tx2Var, (byte) 12));
                    return;
                }
                vx2 vx2Var = xx2Var.l;
                if (vx2Var != null) {
                    vx2Var.u(stickerSetCovered2.set, TextUtils.join("", xx2Var.o));
                }
                xx2Var.d();
                return;
            case 18:
                qz2 qz2Var = (qz2) this.b;
                if (qz2Var.f && qz2Var.e) {
                    n42 n42Var = qz2Var.d;
                    ArrayList arrayList6 = n42Var.e;
                    if (arrayList6 != null && i >= 0 && i < arrayList6.size()) {
                        O = (mz2) n42Var.e.get(i);
                    }
                } else {
                    int S2 = qz2Var.c.S(i);
                    int Q2 = qz2Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = qz2Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    qz2Var.finishFragment();
                    if (O != null && (pz2Var = qz2Var.r) != null) {
                        pz2Var.E(O);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                n23 n23Var = (n23) this.b;
                u99 u99Var2 = n23Var.n1;
                if (i > 3) {
                    n23Var.Y1 = (TLRPC.Peer) n23Var.T1.get(i - 4);
                    if (view instanceof ue5) {
                        ((ue5) view).c(true, true);
                    }
                    for (int i19 = 0; i19 < u99Var2.getChildCount(); i19++) {
                        View childAt = u99Var2.getChildAt(i19);
                        if (childAt != view && (childAt instanceof ue5)) {
                            ((ue5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 20:
                fa3 fa3Var = (fa3) this.b;
                ArrayList arrayList7 = fa3Var.k3;
                ia3 ia3Var = fa3Var.w3;
                if ((view instanceof y93) && i >= 0 && i < arrayList7.size()) {
                    aa3 aa3Var = (aa3) arrayList7.get(i);
                    if (aa3Var != null) {
                        int i20 = aa3Var.h;
                        if (i20 >= 0) {
                            fa3Var.q3[i20] = !zArr[i20];
                            fa3Var.F1(true);
                            return;
                        } else if (i20 == -2) {
                            ia3Var.presentFragment(new DataAutoDownloadActivity(fa3Var.g3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof tnb) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ia3Var.getParentActivity());
                    alertDialog$Builder2.a.S = nd6.M0(2131745784, null);
                    alertDialog$Builder2.a.U = nd6.M0(2131745785, null);
                    alertDialog$Builder2.j(nd6.M0(2131745813, null), new ba3(fa3Var));
                    alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                    ie ieVar2 = alertDialog$Builder2.a;
                    ia3Var.showDialog(ieVar2);
                    TextView textView3 = (TextView) ieVar2.c(-1);
                    if (textView3 != null) {
                        asb.X(textView3, brb.q7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 21:
                ((pj3) this.b).i((xh3) view, false);
                return;
            case 22:
                an3 an3Var = (an3) this.b;
                if (view instanceof yh5) {
                    yh5 yh5Var = (yh5) view;
                    if (yh5Var.F) {
                        jk3 jk3Var = an3Var.V;
                        if (jk3Var != null) {
                            jk3Var.a.i5(yh5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                jk3 jk3Var2 = an3Var.V;
                if (jk3Var2 != null) {
                    bl3 bl3Var = jk3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (bl3Var.n2) {
                        if (bl3Var.H5(longValue2)) {
                            if (!bl3Var.K2.isEmpty()) {
                                bl3Var.m3(longValue2, bl3Var.A2(longValue2, null));
                                bl3Var.y5();
                                aVar = ((e) bl3Var).actionBar;
                                aVar.p(true);
                                return;
                            }
                            bl3Var.k3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (fh3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    bl3Var.f3();
                    if (hm.O1() && bl3Var.f0 != null) {
                        int i21 = 0;
                        while (true) {
                            al3[] al3VarArr = bl3Var.f0;
                            if (i21 < al3VarArr.length) {
                                fj3 fj3Var = al3VarArr[i21].d;
                                bl3Var.r2.a = longValue2;
                                fj3Var.s = longValue2;
                                i21++;
                            } else {
                                int i22 = ye7.t5;
                                bl3Var.G5(512, true);
                            }
                        }
                    }
                    if (bl3Var.p2 != null) {
                        if (bl3Var.getMessagesController().C(bundle3, bl3Var, null, null)) {
                            bl3Var.getNotificationCenter().k(4, new Object[0]);
                            bl3Var.presentFragment(new zv1(bundle3));
                            return;
                        }
                        return;
                    } else if (bl3Var.getMessagesController().C(bundle3, bl3Var, null, null)) {
                        bl3Var.presentFragment(new zv1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 23:
                ox3 ox3Var = (ox3) this.b;
                fy3 fy3Var = ox3Var.r;
                Object E = ox3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                nfc nfcVar = fy3Var.y1;
                if (nfcVar != null) {
                    nfcVar.h(botInlineResult, document, Boolean.TRUE);
                }
                fy3Var.dismiss();
                return;
            case 24:
                ux3 ux3Var = (ux3) this.b;
                fy3 fy3Var2 = ux3Var.s;
                tx3 tx3Var = ux3Var.c;
                if (i >= 0) {
                    ux3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList8 = tx3Var.s;
                        ArrayList arrayList9 = tx3Var.w;
                        if (i < arrayList8.size()) {
                            document2 = (TLRPC.Document) tx3Var.s.get(i);
                        }
                        if (document2 == fy3Var2.o1) {
                            z41 z41Var = fy3Var2.z1;
                            if (z41Var != null) {
                                z41Var.run();
                            }
                            fy3Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList9.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList9.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof ix3) && (wmVar = ((ix3) view).d) != null) {
                            document2 = wmVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = wm.e(fy3Var2.a, longValue);
                        }
                        if (document2 != null) {
                            nfc nfcVar2 = fy3Var2.y1;
                            if (nfcVar2 != null) {
                                nfcVar2.h(tx3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            fy3Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                t34 t34Var = ((d24) this.b).G;
                int i23 = t34Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList10 = new ArrayList();
                    e eVar2 = t34Var.Z1;
                    ArrayList arrayList11 = iu6.d0(i23).t0[1];
                    while (i5 < arrayList11.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered4 = (TLRPC.StickerSetCovered) arrayList11.get(i5);
                        if (stickerSetCovered4 != null && stickerSetCovered4.set != null) {
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet3 = stickerSetCovered4.set;
                            tL_inputStickerSetID.id = stickerSet3.id;
                            tL_inputStickerSetID.access_hash = stickerSet3.access_hash;
                            arrayList10.add(tL_inputStickerSetID);
                            if (stickerSetCovered3 != null && (stickerSet2 = stickerSetCovered3.set) != null && stickerSet2.id == stickerSetCovered4.set.id) {
                                i4 = i5;
                            }
                        }
                        i5++;
                    }
                    iu6.d0(i23).f1(true, true);
                    Context context2 = t34Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = t34Var.a2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    qz3 qz3Var = new qz3(eVar2, context2, resourceProvider, arrayList10);
                    if (i4 >= 0) {
                        qz3Var.I1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(qz3Var);
                        return;
                    } else {
                        qz3Var.show();
                        return;
                    }
                }
                return;
            case 26:
                t34 t34Var2 = ((l34) this.b).w;
                t34Var2.u1.g(new e9c(t34Var2.getContext(), new o14(t34Var2), t34Var2.y1, t34Var2.z1, t34Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), t34Var2.a2));
                return;
            case 27:
                ((nf4) this.b).f0(i, view);
                return;
            case 28:
                a(i, view);
                return;
            default:
                eg4 eg4Var = (eg4) this.b;
                ArrayList arrayList12 = eg4Var.Z1;
                int i24 = i - 1;
                if (i24 >= 0 && i24 < arrayList12.size()) {
                    ig4 ig4Var = (ig4) arrayList12.get(i24);
                    int i25 = ig4Var.a;
                    if (i25 == 7) {
                        eg4Var.dismiss();
                        eg4Var.r1.presentFragment(new nf4(eg4Var.T1, ig4Var.m));
                        return;
                    } else if (i25 == 8) {
                        eg4Var.Z0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
