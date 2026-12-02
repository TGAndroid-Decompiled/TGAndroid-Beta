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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.p;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.ProfileActivity;
public final class u implements ac9 {
    public final byte a;
    public final Object b;

    public u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        int i2;
        gc0 gc0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        ocb ocbVar;
        g03 g03Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        dm dmVar;
        stb resourceProvider;
        TLRPC.StickerSet stickerSet2;
        xh4 xh4Var;
        b41 b0;
        int i3;
        byte b = this.a;
        int i4 = 2;
        int i5 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r11 = null;
        r11 = null;
        d03 O = null;
        obj = null;
        int i6 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((b1) obj2).M2.G(i - 1);
                return;
            case 1:
                ((f0) obj2).X1.G(i - 1);
                return;
            case 2:
                ((cc) obj2).H0(i);
                return;
            case 3:
                os osVar = (os) obj2;
                if (i >= 0 && i < osVar.h.size()) {
                    byte b2 = ((ms) osVar.h.get(i)).d;
                    if (b2 == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = osVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((uqb) view).setChecked(z);
                        osVar.c = true;
                        return;
                    } else if (b2 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = osVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((uqb) view).setChecked(z2);
                        osVar.c = true;
                        return;
                    } else if (b2 == 7) {
                        if (!osVar.getUserConfig().p() && !osVar.getMessagesController().l4.U0.f && !osVar.d.archive_and_mute_new_noncontact_peers) {
                            l31 l31Var = new l31(osVar.getParentActivity(), osVar.getResourceProvider());
                            l31Var.b.setText(ol.O2(pf6.M0(2131743507, null), xtb.xj, 0, new c1(osVar, (byte) 18), null));
                            l31Var.b.setSingleLine(false);
                            l31Var.b.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
                            l31Var.a.setImageResource(2131232370);
                            t31.g(osVar, l31Var, 3500).j();
                            int i7 = -osVar.e;
                            osVar.e = i7;
                            ol.B3(i7, view, null);
                            vx0.APP_ERROR.a();
                            return;
                        }
                        TLRPC.GlobalPrivacySettings globalPrivacySettings3 = osVar.d;
                        boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                        globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                        ((uqb) view).setChecked(z3);
                        osVar.c = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ts tsVar = (ts) obj2;
                if (i >= tsVar.y && i < tsVar.E && tsVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) tsVar.h.get(i - tsVar.y);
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
                    nab nabVar = new nab(tsVar.getParentActivity(), tsVar, inputStickerSet, null, null, null);
                    nabVar.S1 = new rs(tsVar, view, stickerSetCovered);
                    tsVar.showDialog(nabVar);
                    return;
                }
                return;
            case 5:
                ((uu9) obj2).c0(i);
                return;
            case 6:
                hc0 hc0Var = (hc0) obj2;
                vr vrVar = hc0Var.i3;
                lc0 lc0Var = hc0Var.k3;
                if (view instanceof ic0) {
                    ic0 ic0Var = (ic0) view;
                    if (!ic0Var.d) {
                        gc0 gc0Var2 = ic0Var.a;
                        hc0Var.h3 = gc0Var2.a;
                        lc0Var.a.b(gc0Var2, false);
                        if (vrVar != null) {
                            vrVar.f();
                        }
                        lc0Var.s0();
                        return;
                    }
                }
                if (hc0Var.h3 != 1 && (gc0Var = hc0Var.j3) != null) {
                    hc0Var.h3 = 1;
                    lc0Var.a.b(gc0Var, true);
                    if (vrVar != null) {
                        vrVar.f();
                    }
                    lc0Var.s0();
                    return;
                } else if (lc0Var.T == null) {
                    if (!lc0Var.a.w) {
                        lc0Var.l0(true, true, true);
                    }
                    gc0 gc0Var3 = lc0Var.a.h;
                    boolean[] zArr2 = {false};
                    ol.V2(lc0Var.getParentActivity(), lc0Var.getClassGuid());
                    xb0 xb0Var = new xb0(lc0Var, lc0Var.getParentActivity());
                    lc0Var.T = xb0Var;
                    xb0Var.F();
                    lc0Var.T.J0 = false;
                    lc0Var.h = true;
                    lc0Var.e.setBackground(new BitmapDrawable(lc0Var.getParentActivity().getResources(), ol.i2(12.0f, 10, lc0Var.fragmentView)));
                    lc0Var.h = false;
                    lc0Var.e.setVisibility(0);
                    lc0Var.e.setAlpha(0.0f);
                    lc0Var.f = true;
                    lc0Var.fragmentView.invalidate();
                    lc0Var.e.animate().setListener(new yb0(lc0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    lc0Var.Z = new Object();
                    p pVar = new p(lc0Var.getParentActivity(), false, new wb0(lc0Var, (byte) 2));
                    gc0 gc0Var4 = lc0Var.a.h;
                    if (gc0Var4 != null) {
                        gc0 gc0Var5 = lc0Var.Z;
                        int i8 = gc0Var4.f;
                        gc0Var5.f = i8;
                        i2 = 3;
                        pVar.e(i8, 3);
                        gc0 gc0Var6 = lc0Var.Z;
                        int i9 = lc0Var.a.h.e;
                        gc0Var6.e = i9;
                        pVar.e(i9, 2);
                        gc0 gc0Var7 = lc0Var.Z;
                        int i10 = lc0Var.a.h.d;
                        gc0Var7.d = i10;
                        pVar.e(i10, 1);
                        gc0 gc0Var8 = lc0Var.Z;
                        int i11 = lc0Var.a.h.c;
                        gc0Var8.c = i11;
                        pVar.e(i11, 0);
                    } else {
                        i2 = 3;
                    }
                    gc0 gc0Var9 = lc0Var.Z;
                    if (gc0Var9.f != 0) {
                        i4 = 4;
                    } else if (gc0Var9.e != 0) {
                        i4 = i2;
                    } else if (gc0Var9.d == 0) {
                        i4 = 1;
                    }
                    pVar.f(-1, 4, i4, false);
                    lc0Var.a.b(lc0Var.Z, true);
                    lc0Var.s0();
                    LinearLayout linearLayout = new LinearLayout(lc0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, ol.M(8.0f), 0, 0);
                    linearLayout.addView(pVar);
                    FrameLayout frameLayout = new FrameLayout(lc0Var.getParentActivity());
                    frameLayout.setBackground(otb.f(xtb.Fi, 8.0f));
                    TextView textView = new TextView(lc0Var.getParentActivity());
                    wt2.r(14.0f, 1, 2131745253, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(ol.o());
                    vub.X(textView, xtb.Ji, null);
                    frameLayout.addView(textView, tye.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, tye.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(lc0Var, zArr2, (byte) 22));
                    xb0 xb0Var2 = lc0Var.T;
                    xb0Var2.N = linearLayout;
                    xb0Var2.O0 = true;
                    xb0Var2.n0 = false;
                    xb0Var2.show();
                    lc0Var.isLightStatusBar();
                    return;
                } else {
                    return;
                }
            case 7:
                ds0 ds0Var = (ds0) obj2;
                qla qlaVar = ds0Var.a0;
                e eVar = qlaVar.a;
                if (view instanceof yoa) {
                    t87 messageObject = ((yoa) view).getMessageObject();
                    if (qlaVar.H.F1) {
                        if (qlaVar.c(messageObject)) {
                            qlaVar.g(messageObject);
                            return;
                        } else {
                            qlaVar.e(messageObject);
                            return;
                        }
                    }
                    hib orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = ds0Var.getContext();
                    int e1 = messageObject.e1();
                    kbb kbbVar = ds0Var.a;
                    fcb a = fcb.a(ds0Var.f);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i6 = ol.M(68.0f);
                    }
                    a.s += i6;
                    orCreateStoryViewer.G(context, e1, kbbVar, a);
                    return;
                }
                return;
            case 8:
                vi1 vi1Var = (vi1) obj2;
                ArrayList arrayList = vi1Var.c;
                nub nubVar = vi1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    dg2 dg2Var = (dg2) arrayList.get(i);
                    vi1Var.a(dg2Var.a(), true);
                    if (view.getLeft() < ol.M(24.0f) + nubVar.getPaddingLeft()) {
                        nubVar.A0(-((ol.M(48.0f) + nubVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (nubVar.getMeasuredWidth() - nubVar.getPaddingRight()) - ol.M(24.0f)) {
                        nubVar.A0(dn9.f(48.0f, nubVar.getMeasuredWidth() - nubVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    qic qicVar = vi1Var.r;
                    if (qicVar != null) {
                        qicVar.a(dg2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 9:
                t82 t82Var = (t82) obj2;
                q82 q82Var = t82Var.O;
                w22 w22Var = t82Var.d;
                sc9 adapter = t82Var.L.getAdapter();
                r82 r82Var = t82Var.P;
                if (adapter == r82Var) {
                    ArrayList arrayList2 = r82Var.d;
                    int i12 = i - 1;
                    if (i12 >= 0 && i12 < arrayList2.size()) {
                        obj = arrayList2.get(i12);
                    }
                } else {
                    int S = q82Var.S(i);
                    int Q = q82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = q82Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof k69) {
                    if (!ygc.h(w22Var.N2).p()) {
                        if (w22Var.k1 != null) {
                            new dq8(w22Var.k1, t82Var.getContext(), w22Var.N2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    k69 k69Var = (k69) obj;
                    qj.X(w22Var.N2, w22Var.k0(), k69Var.a(), new ty1(t82Var, k69Var, (byte) 5));
                    return;
                }
                return;
            case 10:
                cc2 cc2Var = (cc2) obj2;
                boolean z4 = cc2Var.s;
                if (cc2Var.getParentActivity() != null) {
                    sc9 adapter2 = cc2Var.b.getAdapter();
                    bc2 bc2Var = cc2Var.e;
                    if (adapter2 == bc2Var) {
                        chat = (TLRPC.Chat) bc2Var.d.get(i);
                    } else {
                        int i13 = cc2Var.H;
                        if (i >= i13 && i < cc2Var.I) {
                            chat = (TLRPC.Chat) cc2Var.w.get(i - i13);
                        } else {
                            chat = null;
                        }
                    }
                    if (chat != null) {
                        if (z4 && cc2Var.h.linked_chat_id == 0) {
                            cc2Var.f0(chat, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", chat.id);
                        cc2Var.presentFragment(new bw1(bundle));
                        return;
                    } else if (i == cc2Var.G) {
                        if (z4 && cc2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{cc2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat2 = cc2Var.f;
                            if (chat2 != null) {
                                bundle2.putString("title", pf6.a0("GroupCreateDiscussionDefaultName", null, 2131749200, chat2.title));
                            }
                            sg5 sg5Var = new sg5(bundle2);
                            sg5Var.Z = new tb2(cc2Var);
                            cc2Var.presentFragment(sg5Var);
                            return;
                        } else if (!cc2Var.w.isEmpty()) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) cc2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cc2Var.getParentActivity());
                            if (z4) {
                                M0 = pf6.M0(2131751328, null);
                                a0 = pf6.a0("DiscussionUnlinkChannelAlert", null, 2131751329, chat3.title);
                            } else {
                                M0 = pf6.M0(2131751330, null);
                                a0 = pf6.a0("DiscussionUnlinkGroupAlert", null, 2131751327, chat3.title);
                            }
                            alertDialog$Builder.a.S = M0;
                            alertDialog$Builder.a.U = ol.T2(a0);
                            alertDialog$Builder.j(pf6.M0(2131751331, null), new re1(cc2Var, (byte) 23));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            pd pdVar = alertDialog$Builder.a;
                            cc2Var.showDialog(pdVar);
                            TextView textView2 = (TextView) pdVar.c(-1);
                            if (textView2 != null) {
                                vub.X(textView2, xtb.q7, null);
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
            case 11:
                ue2 ue2Var = (ue2) obj2;
                ArrayList arrayList3 = ue2Var.n;
                if (i > 2) {
                    ub0 ub0Var = (ub0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = ue2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = ue2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (!contains) {
                        arrayList4.add(str);
                    } else {
                        arrayList4.remove(str);
                        if (ue2Var.d.isEmpty()) {
                            te2 te2Var = ue2Var.h;
                            if (te2Var != null) {
                                te2Var.q(2, arrayList3.size() + 1);
                            }
                            ue2Var.a0(2, true);
                        }
                    }
                    Switch r0 = ub0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    di2 di2Var = ub0Var.d;
                    if (di2Var != null) {
                        di2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                eg2 eg2Var = (eg2) obj2;
                mc9 mc9Var = eg2Var.r1;
                cg2 cg2Var = eg2Var.m1;
                if (cg2Var.d.get(i) != eg2Var.B1 && eg2Var.G1 == null) {
                    eg2Var.B1 = (dg2) cg2Var.d.get(i);
                    eg2Var.H0();
                    cg2Var.E(i);
                    eg2Var.b.postDelayed(new dg0(eg2Var, i, (byte) 2), 100L);
                    while (i6 < mc9Var.getChildCount()) {
                        xwb xwbVar = (xwb) mc9Var.getChildAt(i6);
                        if (xwbVar != view && (ocbVar = xwbVar.K) != null) {
                            ol.r(ocbVar);
                            xwbVar.K.run();
                        }
                        i6++;
                    }
                    if (!((dg2) cg2Var.d.get(i)).a.a) {
                        ((xwb) view).e();
                    }
                    eg2Var.P0(true);
                    return;
                }
                return;
            case 13:
                th2 th2Var = (th2) obj2;
                cec G = th2Var.V1.G(i - 1);
                if (G != null) {
                    s51 s51Var = th2Var.Q1;
                    if (!s51Var.h(G)) {
                        int i14 = G.d;
                        if (i14 == -1) {
                            th2Var.W1 = true;
                            s51Var.h = true;
                            th2Var.V1.O(true);
                            th2Var.T0(true);
                            return;
                        }
                        int i15 = th2.b2;
                        if (i14 == -2) {
                            th2Var.W1 = false;
                            s51Var.h = false;
                            th2Var.V1.O(true);
                            th2Var.T0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                qic qicVar2 = ((vm2) obj2).c;
                if (qicVar2 != null) {
                    qicVar2.a((rm2) rm2.a().get(i));
                    return;
                }
                return;
            case 15:
                zo2 zo2Var = (zo2) obj2;
                int i16 = zo2Var.O1.G(i - 1).d;
                if (i16 == 151) {
                    zo2Var.U0(false);
                    return;
                } else if (i16 == 150) {
                    zo2Var.U0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                ky2 ky2Var = (ky2) obj2;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((ny2) view).d;
                oy2 oy2Var = ky2Var.a;
                d73 reactionsWindow = oy2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    sab.c(null, oy2Var.c0, oy2Var.z.getContext(), new ba2(ky2Var, (byte) 12));
                    return;
                }
                my2 my2Var = oy2Var.l;
                if (my2Var != null) {
                    my2Var.s(stickerSetCovered2.set, TextUtils.join("", oy2Var.o));
                }
                oy2Var.d();
                return;
            case 17:
                h03 h03Var = (h03) obj2;
                if (h03Var.f && h03Var.e) {
                    u42 u42Var = h03Var.d;
                    ArrayList arrayList5 = u42Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (d03) u42Var.e.get(i);
                    }
                } else {
                    int S2 = h03Var.c.S(i);
                    int Q2 = h03Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = h03Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    h03Var.finishFragment();
                    if (O != null && (g03Var = h03Var.r) != null) {
                        g03Var.k(O);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                e33 e33Var = (e33) obj2;
                mc9 mc9Var2 = e33Var.j1;
                if (i > 3) {
                    e33Var.U1 = (TLRPC.Peer) e33Var.P1.get(i - 4);
                    if (view instanceof vg5) {
                        ((vg5) view).c(true, true);
                    }
                    for (int i17 = 0; i17 < mc9Var2.getChildCount(); i17++) {
                        View childAt = mc9Var2.getChildAt(i17);
                        if (childAt != view && (childAt instanceof vg5)) {
                            ((vg5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 19:
                wa3 wa3Var = (wa3) obj2;
                ArrayList arrayList6 = wa3Var.k3;
                za3 za3Var = wa3Var.w3;
                if ((view instanceof pa3) && i >= 0 && i < arrayList6.size()) {
                    ra3 ra3Var = (ra3) arrayList6.get(i);
                    if (ra3Var != null) {
                        int i18 = ra3Var.h;
                        if (i18 >= 0) {
                            wa3Var.q3[i18] = !zArr[i18];
                            wa3Var.K1(true);
                            return;
                        } else if (i18 == -2) {
                            za3Var.presentFragment(new DataAutoDownloadActivity(wa3Var.g3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof qqb) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(za3Var.getParentActivity());
                    alertDialog$Builder2.a.S = pf6.M0(2131745803, null);
                    alertDialog$Builder2.a.U = pf6.M0(2131745804, null);
                    alertDialog$Builder2.j(pf6.M0(2131745832, null), new sa3(wa3Var));
                    alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                    pd pdVar2 = alertDialog$Builder2.a;
                    za3Var.showDialog(pdVar2);
                    TextView textView3 = (TextView) pdVar2.c(-1);
                    if (textView3 != null) {
                        vub.X(textView3, xtb.q7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                ((gk3) obj2).i((mi3) view, false);
                return;
            case 21:
                qn3 qn3Var = (qn3) obj2;
                if (view instanceof zj5) {
                    zj5 zj5Var = (zj5) view;
                    if (zj5Var.F) {
                        al3 al3Var = qn3Var.V;
                        if (al3Var != null) {
                            al3Var.a.i5(zj5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                al3 al3Var2 = qn3Var.V;
                if (al3Var2 != null) {
                    rl3 rl3Var = al3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (rl3Var.n2) {
                        if (rl3Var.H5(longValue2)) {
                            if (!rl3Var.K2.isEmpty()) {
                                rl3Var.m3(longValue2, rl3Var.A2(longValue2, null));
                                rl3Var.y5();
                                aVar = ((e) rl3Var).actionBar;
                                aVar.r(true);
                                return;
                            }
                            rl3Var.k3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (uh3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    rl3Var.f3();
                    if (ol.P1() && rl3Var.f0 != null) {
                        int i19 = 0;
                        while (true) {
                            ql3[] ql3VarArr = rl3Var.f0;
                            if (i19 < ql3VarArr.length) {
                                wj3 wj3Var = ql3VarArr[i19].d;
                                rl3Var.r2.a = longValue2;
                                wj3Var.s = longValue2;
                                i19++;
                            } else {
                                int i20 = zg7.s5;
                                rl3Var.G5(512, true);
                            }
                        }
                    }
                    if (rl3Var.p2 != null) {
                        if (rl3Var.getMessagesController().C(bundle3, rl3Var, null, null)) {
                            rl3Var.getNotificationCenter().k(4, new Object[0]);
                            rl3Var.presentFragment(new bw1(bundle3));
                            return;
                        }
                        return;
                    } else if (rl3Var.getMessagesController().C(bundle3, rl3Var, null, null)) {
                        rl3Var.presentFragment(new bw1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 22:
                ly3 ly3Var = (ly3) obj2;
                cz3 cz3Var = ly3Var.r;
                Object E = ly3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                mic micVar = cz3Var.u1;
                if (micVar != null) {
                    micVar.g(botInlineResult, document, Boolean.TRUE);
                }
                cz3Var.dismiss();
                return;
            case 23:
                ry3 ry3Var = (ry3) obj2;
                cz3 cz3Var2 = ry3Var.s;
                qy3 qy3Var = ry3Var.c;
                if (i >= 0) {
                    ry3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList7 = qy3Var.s;
                        ArrayList arrayList8 = qy3Var.w;
                        if (i < arrayList7.size()) {
                            document2 = (TLRPC.Document) qy3Var.s.get(i);
                        }
                        if (document2 == cz3Var2.k1) {
                            x41 x41Var = cz3Var2.v1;
                            if (x41Var != null) {
                                x41Var.run();
                            }
                            cz3Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList8.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList8.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof gy3) && (dmVar = ((gy3) view).d) != null) {
                            document2 = dmVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = dm.e(cz3Var2.a, longValue);
                        }
                        if (document2 != null) {
                            mic micVar2 = cz3Var2.u1;
                            if (micVar2 != null) {
                                micVar2.g(qy3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            cz3Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 24:
                r44 r44Var = ((b34) obj2).G;
                int i21 = r44Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = r44Var.Z1;
                    ArrayList arrayList10 = hw6.d0(i21).t0[1];
                    while (i6 < arrayList10.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered4 = (TLRPC.StickerSetCovered) arrayList10.get(i6);
                        if (stickerSetCovered4 != null && stickerSetCovered4.set != null) {
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet3 = stickerSetCovered4.set;
                            tL_inputStickerSetID.id = stickerSet3.id;
                            tL_inputStickerSetID.access_hash = stickerSet3.access_hash;
                            arrayList9.add(tL_inputStickerSetID);
                            if (stickerSetCovered3 != null && (stickerSet2 = stickerSetCovered3.set) != null && stickerSet2.id == stickerSetCovered4.set.id) {
                                i5 = i6;
                            }
                        }
                        i6++;
                    }
                    hw6.d0(i21).f1(true, true);
                    Context context2 = r44Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = r44Var.a2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    o04 o04Var = new o04(eVar2, context2, resourceProvider, arrayList9);
                    if (i5 >= 0) {
                        o04Var.E1 = i5;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(o04Var);
                        return;
                    } else {
                        o04Var.show();
                        return;
                    }
                }
                return;
            case 25:
                r44 r44Var2 = ((j44) obj2).w;
                r44Var2.u1.g(new bcc(r44Var2.getContext(), new m24(r44Var2), r44Var2.y1, r44Var2.z1, r44Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), r44Var2.a2));
                return;
            case 26:
                ((dh4) obj2).f0(i, view);
                return;
            case 27:
                hi4 hi4Var = (hi4) obj2;
                if (hi4Var.getParentActivity() != null && (xh4Var = (xh4) hi4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = xh4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        return;
                    }
                    int i22 = xh4Var.a;
                    if (i22 == 1) {
                        vgc vgcVar = (vgc) view;
                        hi4Var.B0(xh4Var, vgcVar.getName(), vgcVar.getCurrentObject(), xh4Var.g);
                        return;
                    } else if (i22 == 7) {
                        c24 c24Var = new c24(hi4Var, xh4Var, (byte) 25);
                        if (hi4Var.c.x.f) {
                            hi4Var.y0(c24Var, false);
                            return;
                        } else {
                            c24Var.run();
                            return;
                        }
                    } else if (i22 == 8 || (i22 == 4 && xh4Var.k == 2131232038)) {
                        fg7 fg7Var = hi4Var.r;
                        vx0 vx0Var = vx0.APP_ERROR;
                        if (hi4Var.s && hi4Var.c.x.f) {
                            float f = -hi4Var.R;
                            hi4Var.R = f;
                            ol.B3(f, view, null);
                            vx0Var.a();
                            hi4Var.w = true;
                            fk5 fk5Var = hi4Var.S;
                            if ((fk5Var == null || !fk5Var.W) && (hi4Var.fragmentView instanceof FrameLayout)) {
                                fk5 fk5Var2 = new fk5(hi4Var.getParentActivity(), 1);
                                fk5Var2.q(true);
                                fk5Var2.d = 2300L;
                                fk5Var2.U = true;
                                fk5Var2.e = true;
                                fk5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                fk5Var2.v0 = -ol.M(10.0f);
                                hi4Var.S = fk5Var2;
                                fk5Var2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                                fk5Var2.l(hi4Var.getBaseSimpleGlass().c);
                                fk5Var2.u(pf6.M0(2131750732, null));
                                fk5Var2.r0 = new bh(fk5Var2, (byte) 2);
                                ((FrameLayout) hi4Var.fragmentView).addView(fk5Var2, tye.e(-1, 150, 55));
                                fk5Var2.y(hi4Var.c, true);
                                return;
                            }
                            return;
                        }
                        if (!TextUtils.isEmpty(hi4Var.x) || !TextUtils.isEmpty(fg7Var.b)) {
                            int i23 = hi4Var.E;
                            int i24 = zg7.s5;
                            if ((i23 & (-1537)) == 0 && hi4Var.H.isEmpty() && !hi4Var.G.isEmpty()) {
                                hi4Var.y0(new ih4(hi4Var, (byte) 1), false);
                                return;
                            }
                        }
                        float f2 = -hi4Var.R;
                        hi4Var.R = f2;
                        ol.B3(f2, view, null);
                        vx0Var.a();
                        if (TextUtils.isEmpty(hi4Var.x) && TextUtils.isEmpty(fg7Var.b)) {
                            b0 = b41.b0(hi4Var);
                            i3 = 2131750719;
                        } else {
                            int i25 = hi4Var.E;
                            int i26 = zg7.s5;
                            if ((i25 & (-1537)) != 0) {
                                if (!hi4Var.H.isEmpty()) {
                                    b0 = b41.b0(hi4Var);
                                    i3 = 2131750716;
                                } else {
                                    b0 = b41.b0(hi4Var);
                                    i3 = 2131750717;
                                }
                            } else if (hi4Var.G.isEmpty()) {
                                b0 = b41.b0(hi4Var);
                                i3 = 2131750720;
                            } else {
                                b0 = b41.b0(hi4Var);
                                i3 = 2131750718;
                            }
                        }
                        utb.x(null, i3, b0, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                th4 th4Var = (th4) obj2;
                ArrayList arrayList11 = th4Var.V1;
                int i27 = i - 1;
                if (i27 >= 0 && i27 < arrayList11.size()) {
                    xh4 xh4Var2 = (xh4) arrayList11.get(i27);
                    int i28 = xh4Var2.a;
                    if (i28 == 7) {
                        th4Var.dismiss();
                        th4Var.n1.presentFragment(new dh4(th4Var.P1, xh4Var2.m));
                        return;
                    } else if (i28 == 8) {
                        th4Var.T0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
