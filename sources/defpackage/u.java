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
public final class u implements hd9 {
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
        hc0 hc0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        pub pubVar;
        g03 g03Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        em emVar;
        hvb resourceProvider;
        TLRPC.StickerSet stickerSet2;
        ii4 ii4Var;
        c41 b0;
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
                ps psVar = (ps) obj2;
                if (i >= 0 && i < psVar.h.size()) {
                    byte b2 = ((ns) psVar.h.get(i)).d;
                    if (b2 == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = psVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((hsb) view).setChecked(z);
                        psVar.c = true;
                        return;
                    } else if (b2 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = psVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((hsb) view).setChecked(z2);
                        psVar.c = true;
                        return;
                    } else if (b2 == 7) {
                        if (!psVar.getUserConfig().p() && !psVar.getMessagesController().n4.W0.f && !psVar.d.archive_and_mute_new_noncontact_peers) {
                            m31 m31Var = new m31(psVar.getParentActivity(), psVar.getResourceProvider());
                            m31Var.b.setText(pl.P2(ag6.M0(2131743462, null), lvb.xj, 0, new c1(psVar, (byte) 18), null));
                            m31Var.b.setSingleLine(false);
                            m31Var.b.setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
                            m31Var.a.setImageResource(2131232370);
                            u31.g(psVar, m31Var, 3500).j();
                            int i7 = -psVar.e;
                            psVar.e = i7;
                            pl.C3(i7, view, null);
                            wx0.APP_ERROR.a();
                            return;
                        }
                        TLRPC.GlobalPrivacySettings globalPrivacySettings3 = psVar.d;
                        boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                        globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                        ((hsb) view).setChecked(z3);
                        psVar.c = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                us usVar = (us) obj2;
                if (i >= usVar.y && i < usVar.E && usVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) usVar.h.get(i - usVar.y);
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
                    zbb zbbVar = new zbb(usVar.getParentActivity(), usVar, inputStickerSet, null, null, null);
                    zbbVar.S1 = new ss(usVar, view, stickerSetCovered);
                    usVar.showDialog(zbbVar);
                    return;
                }
                return;
            case 5:
                ((bw9) obj2).c0(i);
                return;
            case 6:
                ic0 ic0Var = (ic0) obj2;
                wr wrVar = ic0Var.i3;
                mc0 mc0Var = ic0Var.k3;
                if (view instanceof jc0) {
                    jc0 jc0Var = (jc0) view;
                    if (!jc0Var.d) {
                        hc0 hc0Var2 = jc0Var.a;
                        ic0Var.h3 = hc0Var2.a;
                        mc0Var.a.b(hc0Var2, false);
                        if (wrVar != null) {
                            wrVar.f();
                        }
                        mc0Var.s0();
                        return;
                    }
                }
                if (ic0Var.h3 != 1 && (hc0Var = ic0Var.j3) != null) {
                    ic0Var.h3 = 1;
                    mc0Var.a.b(hc0Var, true);
                    if (wrVar != null) {
                        wrVar.f();
                    }
                    mc0Var.s0();
                    return;
                } else if (mc0Var.T == null) {
                    if (!mc0Var.a.w) {
                        mc0Var.l0(true, true, true);
                    }
                    hc0 hc0Var3 = mc0Var.a.h;
                    boolean[] zArr2 = {false};
                    pl.W2(mc0Var.getParentActivity(), mc0Var.getClassGuid());
                    yb0 yb0Var = new yb0(mc0Var, mc0Var.getParentActivity());
                    mc0Var.T = yb0Var;
                    yb0Var.F();
                    mc0Var.T.J0 = false;
                    mc0Var.h = true;
                    mc0Var.e.setBackground(new BitmapDrawable(mc0Var.getParentActivity().getResources(), pl.j2(12.0f, 10, mc0Var.fragmentView)));
                    mc0Var.h = false;
                    mc0Var.e.setVisibility(0);
                    mc0Var.e.setAlpha(0.0f);
                    mc0Var.f = true;
                    mc0Var.fragmentView.invalidate();
                    mc0Var.e.animate().setListener(new zb0(mc0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    mc0Var.Z = new Object();
                    p pVar = new p(mc0Var.getParentActivity(), false, new xb0(mc0Var, (byte) 2));
                    hc0 hc0Var4 = mc0Var.a.h;
                    if (hc0Var4 != null) {
                        hc0 hc0Var5 = mc0Var.Z;
                        int i8 = hc0Var4.f;
                        hc0Var5.f = i8;
                        i2 = 3;
                        pVar.e(i8, 3);
                        hc0 hc0Var6 = mc0Var.Z;
                        int i9 = mc0Var.a.h.e;
                        hc0Var6.e = i9;
                        pVar.e(i9, 2);
                        hc0 hc0Var7 = mc0Var.Z;
                        int i10 = mc0Var.a.h.d;
                        hc0Var7.d = i10;
                        pVar.e(i10, 1);
                        hc0 hc0Var8 = mc0Var.Z;
                        int i11 = mc0Var.a.h.c;
                        hc0Var8.c = i11;
                        pVar.e(i11, 0);
                    } else {
                        i2 = 3;
                    }
                    hc0 hc0Var9 = mc0Var.Z;
                    if (hc0Var9.f != 0) {
                        i4 = 4;
                    } else if (hc0Var9.e != 0) {
                        i4 = i2;
                    } else if (hc0Var9.d == 0) {
                        i4 = 1;
                    }
                    pVar.f(-1, 4, i4, false);
                    mc0Var.a.b(mc0Var.Z, true);
                    mc0Var.s0();
                    LinearLayout linearLayout = new LinearLayout(mc0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, pl.M(8.0f), 0, 0);
                    linearLayout.addView(pVar);
                    FrameLayout frameLayout = new FrameLayout(mc0Var.getParentActivity());
                    frameLayout.setBackground(dvb.f(lvb.Fi, 8.0f));
                    TextView textView = new TextView(mc0Var.getParentActivity());
                    zt2.q(14.0f, 1, 2131745210, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(pl.o());
                    jwb.X(textView, lvb.Ji, null);
                    frameLayout.addView(textView, j0f.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, j0f.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(mc0Var, zArr2, (byte) 22));
                    yb0 yb0Var2 = mc0Var.T;
                    yb0Var2.N = linearLayout;
                    yb0Var2.O0 = true;
                    yb0Var2.n0 = false;
                    yb0Var2.show();
                    mc0Var.isLightStatusBar();
                    return;
                } else {
                    return;
                }
            case 7:
                es0 es0Var = (es0) obj2;
                zma zmaVar = es0Var.a0;
                e eVar = zmaVar.a;
                if (view instanceof fqa) {
                    e97 messageObject = ((fqa) view).getMessageObject();
                    if (zmaVar.H.F1) {
                        if (zmaVar.c(messageObject)) {
                            zmaVar.g(messageObject);
                            return;
                        } else {
                            zmaVar.e(messageObject);
                            return;
                        }
                    }
                    ujb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = es0Var.getContext();
                    int f1 = messageObject.f1();
                    zcb zcbVar = es0Var.a;
                    udb a = udb.a(es0Var.f);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i6 = pl.M(68.0f);
                    }
                    a.s += i6;
                    orCreateStoryViewer.G(context, f1, zcbVar, a);
                    return;
                }
                return;
            case 8:
                vi1 vi1Var = (vi1) obj2;
                ArrayList arrayList = vi1Var.c;
                bwb bwbVar = vi1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    dg2 dg2Var = (dg2) arrayList.get(i);
                    vi1Var.a(dg2Var.a(), true);
                    if (view.getLeft() < pl.M(24.0f) + bwbVar.getPaddingLeft()) {
                        bwbVar.A0(-((pl.M(48.0f) + bwbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (bwbVar.getMeasuredWidth() - bwbVar.getPaddingRight()) - pl.M(24.0f)) {
                        bwbVar.A0(io9.f(48.0f, bwbVar.getMeasuredWidth() - bwbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    fkc fkcVar = vi1Var.r;
                    if (fkcVar != null) {
                        fkcVar.a(dg2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 9:
                t82 t82Var = (t82) obj2;
                q82 q82Var = t82Var.O;
                w22 w22Var = t82Var.d;
                yd9 adapter = t82Var.L.getAdapter();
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
                if (obj instanceof t79) {
                    if (!nic.h(w22Var.N2).p()) {
                        if (w22Var.k1 != null) {
                            new mr8(w22Var.k1, t82Var.getContext(), w22Var.N2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    t79 t79Var = (t79) obj;
                    rj.X(w22Var.N2, w22Var.k0(), t79Var.a(), new ty1(t82Var, t79Var, (byte) 5));
                    return;
                }
                return;
            case 10:
                cc2 cc2Var = (cc2) obj2;
                boolean z4 = cc2Var.s;
                if (cc2Var.getParentActivity() != null) {
                    yd9 adapter2 = cc2Var.b.getAdapter();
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
                                bundle2.putString("title", ag6.a0("GroupCreateDiscussionDefaultName", null, 2131749200, chat2.title));
                            }
                            ah5 ah5Var = new ah5(bundle2);
                            ah5Var.Z = new tb2(cc2Var);
                            cc2Var.presentFragment(ah5Var);
                            return;
                        } else if (!cc2Var.w.isEmpty()) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) cc2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cc2Var.getParentActivity());
                            if (z4) {
                                M0 = ag6.M0(2131751328, null);
                                a0 = ag6.a0("DiscussionUnlinkChannelAlert", null, 2131751329, chat3.title);
                            } else {
                                M0 = ag6.M0(2131751330, null);
                                a0 = ag6.a0("DiscussionUnlinkGroupAlert", null, 2131751327, chat3.title);
                            }
                            alertDialog$Builder.a.S = M0;
                            alertDialog$Builder.a.U = pl.U2(a0);
                            alertDialog$Builder.j(ag6.M0(2131751331, null), new se1(cc2Var, (byte) 23));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            qd qdVar = alertDialog$Builder.a;
                            cc2Var.showDialog(qdVar);
                            TextView textView2 = (TextView) qdVar.c(-1);
                            if (textView2 != null) {
                                jwb.X(textView2, lvb.q7, null);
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
                    vb0 vb0Var = (vb0) view;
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
                    Switch r0 = vb0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    di2 di2Var = vb0Var.d;
                    if (di2Var != null) {
                        di2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                eg2 eg2Var = (eg2) obj2;
                td9 td9Var = eg2Var.r1;
                cg2 cg2Var = eg2Var.m1;
                if (cg2Var.d.get(i) != eg2Var.B1 && eg2Var.G1 == null) {
                    eg2Var.B1 = (dg2) cg2Var.d.get(i);
                    eg2Var.H0();
                    cg2Var.E(i);
                    eg2Var.b.postDelayed(new eg0(eg2Var, i, (byte) 2), 100L);
                    while (i6 < td9Var.getChildCount()) {
                        nyb nybVar = (nyb) td9Var.getChildAt(i6);
                        if (nybVar != view && (pubVar = nybVar.K) != null) {
                            pl.r(pubVar);
                            nybVar.K.run();
                        }
                        i6++;
                    }
                    if (!((dg2) cg2Var.d.get(i)).a.a) {
                        ((nyb) view).e();
                    }
                    eg2Var.P0(true);
                    return;
                }
                return;
            case 13:
                th2 th2Var = (th2) obj2;
                rfc G = th2Var.V1.G(i - 1);
                if (G != null) {
                    t51 t51Var = th2Var.Q1;
                    if (!t51Var.h(G)) {
                        int i14 = G.d;
                        if (i14 == -1) {
                            th2Var.W1 = true;
                            t51Var.h = true;
                            th2Var.V1.O(true);
                            th2Var.T0(true);
                            return;
                        }
                        int i15 = th2.b2;
                        if (i14 == -2) {
                            th2Var.W1 = false;
                            t51Var.h = false;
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
                fkc fkcVar2 = ((vm2) obj2).c;
                if (fkcVar2 != null) {
                    fkcVar2.a((rm2) rm2.a().get(i));
                    return;
                }
                return;
            case 15:
                ap2 ap2Var = (ap2) obj2;
                int i16 = ap2Var.O1.G(i - 1).d;
                if (i16 == 151) {
                    ap2Var.U0(false);
                    return;
                } else if (i16 == 150) {
                    ap2Var.U0(true);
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
                    ecb.c(null, oy2Var.c0, oy2Var.z.getContext(), new ba2(ky2Var, (byte) 12));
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
                        g03Var.F(O);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                e33 e33Var = (e33) obj2;
                td9 td9Var2 = e33Var.j1;
                if (i > 3) {
                    e33Var.U1 = (TLRPC.Peer) e33Var.P1.get(i - 4);
                    if (view instanceof dh5) {
                        ((dh5) view).c(true, true);
                    }
                    for (int i17 = 0; i17 < td9Var2.getChildCount(); i17++) {
                        View childAt = td9Var2.getChildAt(i17);
                        if (childAt != view && (childAt instanceof dh5)) {
                            ((dh5) childAt).c(false, true);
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
                            wa3Var.J1(true);
                            return;
                        } else if (i18 == -2) {
                            za3Var.presentFragment(new DataAutoDownloadActivity(wa3Var.g3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof dsb) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(za3Var.getParentActivity());
                    alertDialog$Builder2.a.S = ag6.M0(2131745760, null);
                    alertDialog$Builder2.a.U = ag6.M0(2131745761, null);
                    alertDialog$Builder2.j(ag6.M0(2131745789, null), new sa3(wa3Var));
                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    za3Var.showDialog(qdVar2);
                    TextView textView3 = (TextView) qdVar2.c(-1);
                    if (textView3 != null) {
                        jwb.X(textView3, lvb.q7, null);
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
                if (view instanceof ik5) {
                    ik5 ik5Var = (ik5) view;
                    if (ik5Var.F) {
                        al3 al3Var = qn3Var.V;
                        if (al3Var != null) {
                            al3Var.a.i5(ik5Var.getDialogId(), view);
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
                    if (pl.Q1() && rl3Var.f0 != null) {
                        int i19 = 0;
                        while (true) {
                            ql3[] ql3VarArr = rl3Var.f0;
                            if (i19 < ql3VarArr.length) {
                                wj3 wj3Var = ql3VarArr[i19].d;
                                rl3Var.r2.a = longValue2;
                                wj3Var.s = longValue2;
                                i19++;
                            } else {
                                int i20 = kh7.u5;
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
                ny3 ny3Var = (ny3) obj2;
                ez3 ez3Var = ny3Var.r;
                Object E = ny3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                bkc bkcVar = ez3Var.u1;
                if (bkcVar != null) {
                    bkcVar.h(botInlineResult, document, Boolean.TRUE);
                }
                ez3Var.dismiss();
                return;
            case 23:
                ty3 ty3Var = (ty3) obj2;
                ez3 ez3Var2 = ty3Var.s;
                sy3 sy3Var = ty3Var.c;
                if (i >= 0) {
                    ty3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList7 = sy3Var.s;
                        ArrayList arrayList8 = sy3Var.w;
                        if (i < arrayList7.size()) {
                            document2 = (TLRPC.Document) sy3Var.s.get(i);
                        }
                        if (document2 == ez3Var2.k1) {
                            y41 y41Var = ez3Var2.v1;
                            if (y41Var != null) {
                                y41Var.run();
                            }
                            ez3Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList8.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList8.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof iy3) && (emVar = ((iy3) view).d) != null) {
                            document2 = emVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = em.e(ez3Var2.a, longValue);
                        }
                        if (document2 != null) {
                            bkc bkcVar2 = ez3Var2.u1;
                            if (bkcVar2 != null) {
                                bkcVar2.h(sy3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            ez3Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 24:
                s44 s44Var = ((c34) obj2).G;
                int i21 = s44Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = s44Var.Z1;
                    ArrayList arrayList10 = sw6.d0(i21).t0[1];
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
                    sw6.d0(i21).f1(true, true);
                    Context context2 = s44Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = s44Var.a2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    p04 p04Var = new p04(eVar2, context2, resourceProvider, arrayList9);
                    if (i5 >= 0) {
                        p04Var.E1 = i5;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(p04Var);
                        return;
                    } else {
                        p04Var.show();
                        return;
                    }
                }
                return;
            case 25:
                s44 s44Var2 = ((k44) obj2).w;
                s44Var2.u1.g(new qdc(s44Var2.getContext(), new n24(s44Var2), s44Var2.y1, s44Var2.z1, s44Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), s44Var2.a2));
                return;
            case 26:
                ((nh4) obj2).f0(i, view);
                return;
            case 27:
                ri4 ri4Var = (ri4) obj2;
                if (ri4Var.getParentActivity() != null && (ii4Var = (ii4) ri4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = ii4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        return;
                    }
                    int i22 = ii4Var.a;
                    if (i22 == 1) {
                        kic kicVar = (kic) view;
                        ri4Var.B0(ii4Var, kicVar.getName(), kicVar.getCurrentObject(), ii4Var.g);
                        return;
                    } else if (i22 == 7) {
                        d24 d24Var = new d24(ri4Var, ii4Var, (byte) 27);
                        if (ri4Var.c.x.f) {
                            ri4Var.y0(d24Var, false);
                            return;
                        } else {
                            d24Var.run();
                            return;
                        }
                    } else if (i22 == 8 || (i22 == 4 && ii4Var.k == 2131232038)) {
                        qg7 qg7Var = ri4Var.r;
                        wx0 wx0Var = wx0.APP_ERROR;
                        if (ri4Var.s && ri4Var.c.x.f) {
                            float f = -ri4Var.R;
                            ri4Var.R = f;
                            pl.C3(f, view, null);
                            wx0Var.a();
                            ri4Var.w = true;
                            ok5 ok5Var = ri4Var.S;
                            if ((ok5Var == null || !ok5Var.W) && (ri4Var.fragmentView instanceof FrameLayout)) {
                                ok5 ok5Var2 = new ok5(ri4Var.getParentActivity(), 1);
                                ok5Var2.q(true);
                                ok5Var2.d = 2300L;
                                ok5Var2.U = true;
                                ok5Var2.e = true;
                                ok5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                ok5Var2.v0 = -pl.M(10.0f);
                                ri4Var.S = ok5Var2;
                                ok5Var2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                                ok5Var2.l(ri4Var.getBaseSimpleGlass().c);
                                ok5Var2.u(ag6.M0(2131750732, null));
                                ok5Var2.r0 = new ch(ok5Var2, (byte) 2);
                                ((FrameLayout) ri4Var.fragmentView).addView(ok5Var2, j0f.e(-1, 150, 55));
                                ok5Var2.y(ri4Var.c, true);
                                return;
                            }
                            return;
                        }
                        if (!TextUtils.isEmpty(ri4Var.x) || !TextUtils.isEmpty(qg7Var.b)) {
                            int i23 = ri4Var.E;
                            int i24 = kh7.u5;
                            if ((i23 & (-1537)) == 0 && ri4Var.H.isEmpty() && !ri4Var.G.isEmpty()) {
                                ri4Var.y0(new sh4(ri4Var, (byte) 1), false);
                                return;
                            }
                        }
                        float f2 = -ri4Var.R;
                        ri4Var.R = f2;
                        pl.C3(f2, view, null);
                        wx0Var.a();
                        if (TextUtils.isEmpty(ri4Var.x) && TextUtils.isEmpty(qg7Var.b)) {
                            b0 = c41.b0(ri4Var);
                            i3 = 2131750719;
                        } else {
                            int i25 = ri4Var.E;
                            int i26 = kh7.u5;
                            if ((i25 & (-1537)) != 0) {
                                if (!ri4Var.H.isEmpty()) {
                                    b0 = c41.b0(ri4Var);
                                    i3 = 2131750716;
                                } else {
                                    b0 = c41.b0(ri4Var);
                                    i3 = 2131750717;
                                }
                            } else if (ri4Var.G.isEmpty()) {
                                b0 = c41.b0(ri4Var);
                                i3 = 2131750720;
                            } else {
                                b0 = c41.b0(ri4Var);
                                i3 = 2131750718;
                            }
                        }
                        wub.y(null, i3, b0, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ei4 ei4Var = (ei4) obj2;
                ArrayList arrayList11 = ei4Var.V1;
                int i27 = i - 1;
                if (i27 >= 0 && i27 < arrayList11.size()) {
                    ii4 ii4Var2 = (ii4) arrayList11.get(i27);
                    int i28 = ii4Var2.a;
                    if (i28 == 7) {
                        ei4Var.dismiss();
                        ei4Var.n1.presentFragment(new nh4(ei4Var.P1, ii4Var2.m));
                        return;
                    } else if (i28 == 8) {
                        ei4Var.T0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
