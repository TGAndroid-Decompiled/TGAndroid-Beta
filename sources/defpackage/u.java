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
public final class u implements sf9 {
    public final byte a;
    public final Object b;

    public u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        aj4 aj4Var = (aj4) this.b;
        ArrayList arrayList = aj4Var.V1;
        int i2 = i - 1;
        if (i2 >= 0 && i2 < arrayList.size()) {
            ej4 ej4Var = (ej4) arrayList.get(i2);
            int i3 = ej4Var.a;
            if (i3 == 7) {
                aj4Var.dismiss();
                aj4Var.n1.presentFragment(new ki4(aj4Var.P1, ej4Var.m));
            } else if (i3 == 8) {
                aj4Var.T0();
            }
        }
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        sc0 sc0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        fub fubVar;
        a13 a13Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        qm qmVar;
        ayb resourceProvider;
        TLRPC.StickerSet stickerSet2;
        ej4 ej4Var;
        m41 b0;
        int i2;
        int i3 = 3;
        int i4 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r12 = null;
        r12 = null;
        x03 O = null;
        obj = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                ((b1) this.b).M2.G(i - 1);
                return;
            case 1:
                ((f0) this.b).X1.G(i - 1);
                return;
            case 2:
                ((fc) this.b).I0(i);
                return;
            case 3:
                bt btVar = (bt) this.b;
                if (i >= 0 && i < btVar.h.size()) {
                    byte b = ((zs) btVar.h.get(i)).d;
                    if (b == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = btVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((cvb) view).setChecked(z);
                        btVar.c = true;
                        return;
                    } else if (b == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = btVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((cvb) view).setChecked(z2);
                        btVar.c = true;
                        return;
                    } else if (b == 7) {
                        if (!btVar.getUserConfig().p() && !btVar.getMessagesController().n4.U0.f && !btVar.d.archive_and_mute_new_noncontact_peers) {
                            w31 w31Var = new w31(btVar.getParentActivity(), btVar.getResourceProvider());
                            w31Var.b.setText(bm.Q2(ii6.M0(2131743424, null), eyb.pj, 0, new c1(btVar, (byte) 19), null));
                            w31Var.b.setSingleLine(false);
                            w31Var.b.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
                            w31Var.a.setImageResource(2131232372);
                            e41.g(btVar, w31Var, 3500).j();
                            int i6 = -btVar.e;
                            btVar.e = i6;
                            bm.D3(i6, view, null);
                            gy0.APP_ERROR.a();
                            return;
                        }
                        TLRPC.GlobalPrivacySettings globalPrivacySettings3 = btVar.d;
                        boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                        globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                        ((cvb) view).setChecked(z3);
                        btVar.c = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                gt gtVar = (gt) this.b;
                if (i >= gtVar.y && i < gtVar.E && gtVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) gtVar.h.get(i - gtVar.y);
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
                    qeb qebVar = new qeb(gtVar.getParentActivity(), gtVar, inputStickerSet, null, null, null);
                    qebVar.S1 = new et(gtVar, view, stickerSetCovered);
                    gtVar.showDialog(qebVar);
                    return;
                }
                return;
            case 5:
                jy9 jy9Var = (jy9) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jy9Var.getParentActivity());
                    alertDialog$Builder.a.S = ii6.M0(2131753907, null);
                    alertDialog$Builder.e(new CharSequence[]{ii6.M0(2131753906, null), ii6.M0(2131753905, null)}, new y30(jy9Var, (byte) 0));
                    jy9Var.showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            case 6:
                tc0 tc0Var = (tc0) this.b;
                js jsVar = tc0Var.j3;
                xc0 xc0Var = tc0Var.l3;
                if (view instanceof uc0) {
                    uc0 uc0Var = (uc0) view;
                    if (!uc0Var.d) {
                        sc0 sc0Var2 = uc0Var.a;
                        tc0Var.i3 = sc0Var2.a;
                        xc0Var.a.b(sc0Var2, false);
                        if (jsVar != null) {
                            jsVar.f();
                        }
                        xc0Var.u0();
                        return;
                    }
                }
                if (tc0Var.i3 != 1 && (sc0Var = tc0Var.k3) != null) {
                    tc0Var.i3 = 1;
                    xc0Var.a.b(sc0Var, true);
                    if (jsVar != null) {
                        jsVar.f();
                    }
                    xc0Var.u0();
                    return;
                } else if (xc0Var.R == null) {
                    if (!xc0Var.a.w) {
                        xc0Var.o0(true, true, true);
                    }
                    sc0 sc0Var3 = xc0Var.a.h;
                    boolean[] zArr2 = {false};
                    bm.X2(xc0Var.getParentActivity(), xc0Var.getClassGuid());
                    kc0 kc0Var = new kc0(xc0Var, xc0Var.getParentActivity());
                    xc0Var.R = kc0Var;
                    kc0Var.G();
                    xc0Var.R.J0 = false;
                    xc0Var.h = true;
                    xc0Var.e.setBackground(new BitmapDrawable(xc0Var.getParentActivity().getResources(), bm.k2(12.0f, 10, xc0Var.fragmentView)));
                    xc0Var.h = false;
                    xc0Var.e.setVisibility(0);
                    xc0Var.e.setAlpha(0.0f);
                    xc0Var.f = true;
                    xc0Var.fragmentView.invalidate();
                    xc0Var.e.animate().setListener(new lc0(xc0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    xc0Var.e0 = new Object();
                    p pVar = new p(xc0Var.getParentActivity(), false, new ic0(xc0Var, (byte) 2));
                    sc0 sc0Var4 = xc0Var.a.h;
                    if (sc0Var4 != null) {
                        sc0 sc0Var5 = xc0Var.e0;
                        int i7 = sc0Var4.f;
                        sc0Var5.f = i7;
                        pVar.e(i7, 3);
                        sc0 sc0Var6 = xc0Var.e0;
                        int i8 = xc0Var.a.h.e;
                        sc0Var6.e = i8;
                        pVar.e(i8, 2);
                        sc0 sc0Var7 = xc0Var.e0;
                        int i9 = xc0Var.a.h.d;
                        sc0Var7.d = i9;
                        pVar.e(i9, 1);
                        sc0 sc0Var8 = xc0Var.e0;
                        int i10 = xc0Var.a.h.c;
                        sc0Var8.c = i10;
                        pVar.e(i10, 0);
                    }
                    sc0 sc0Var9 = xc0Var.e0;
                    if (sc0Var9.f != 0) {
                        i3 = 4;
                    } else if (sc0Var9.e == 0) {
                        if (sc0Var9.d != 0) {
                            i3 = 2;
                        } else {
                            i3 = 1;
                        }
                    }
                    pVar.f(-1, 4, i3, false);
                    xc0Var.a.b(xc0Var.e0, true);
                    xc0Var.u0();
                    LinearLayout linearLayout = new LinearLayout(xc0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, bm.M(8.0f), 0, 0);
                    linearLayout.addView(pVar);
                    FrameLayout frameLayout = new FrameLayout(xc0Var.getParentActivity());
                    frameLayout.setBackground(wxb.f(eyb.xi, 8.0f));
                    TextView textView = new TextView(xc0Var.getParentActivity());
                    zu2.p(14.0f, 1, 2131745172, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(bm.o());
                    gzb.X(textView, eyb.Bi, null);
                    frameLayout.addView(textView, j3f.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, j3f.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(xc0Var, zArr2, (byte) 22));
                    kc0 kc0Var2 = xc0Var.R;
                    kc0Var2.N = linearLayout;
                    kc0Var2.O0 = true;
                    kc0Var2.n0 = false;
                    kc0Var2.show();
                    xc0Var.isLightStatusBar();
                    return;
                } else {
                    return;
                }
            case 7:
                ps0 ps0Var = (ps0) this.b;
                lpa lpaVar = ps0Var.a0;
                e eVar = lpaVar.a;
                if (view instanceof usa) {
                    bb7 messageObject = ((usa) view).getMessageObject();
                    if (lpaVar.H.F1) {
                        if (lpaVar.c(messageObject)) {
                            lpaVar.g(messageObject);
                            return;
                        } else {
                            lpaVar.e(messageObject);
                            return;
                        }
                    }
                    qmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = ps0Var.getContext();
                    int f1 = messageObject.f1();
                    pfb pfbVar = ps0Var.a;
                    kgb a = kgb.a(ps0Var.f);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i5 = bm.M(68.0f);
                    }
                    a.s += i5;
                    orCreateStoryViewer.G(context, f1, pfbVar, a);
                    return;
                }
                return;
            case 8:
                gj1 gj1Var = (gj1) this.b;
                ArrayList arrayList = gj1Var.c;
                uyb uybVar = gj1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    ug2 ug2Var = (ug2) arrayList.get(i);
                    gj1Var.a(ug2Var.a(), true);
                    if (view.getLeft() < bm.M(24.0f) + uybVar.getPaddingLeft()) {
                        uybVar.B0(-((bm.M(48.0f) + uybVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (uybVar.getMeasuredWidth() - uybVar.getPaddingRight()) - bm.M(24.0f)) {
                        uybVar.B0(qs9.f(48.0f, uybVar.getMeasuredWidth() - uybVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    zmc zmcVar = gj1Var.r;
                    if (zmcVar != null) {
                        zmcVar.a(ug2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 9:
                a92 a92Var = (a92) this.b;
                x82 x82Var = a92Var.O;
                b32 b32Var = a92Var.d;
                jg9 adapter = a92Var.L.getAdapter();
                y82 y82Var = a92Var.P;
                if (adapter == y82Var) {
                    ArrayList arrayList2 = y82Var.d;
                    int i11 = i - 1;
                    if (i11 >= 0 && i11 < arrayList2.size()) {
                        obj = arrayList2.get(i11);
                    }
                } else {
                    int S = x82Var.S(i);
                    int Q = x82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = x82Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof da9) {
                    if (!glc.h(b32Var.N2).p()) {
                        if (b32Var.k1 != null) {
                            new st8(b32Var.k1, a92Var.getContext(), b32Var.N2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    da9 da9Var = (da9) obj;
                    dk.X(b32Var.N2, b32Var.k0(), da9Var.a(), new ux1(a92Var, da9Var, (byte) 6));
                    return;
                }
                return;
            case 10:
                pc2 pc2Var = (pc2) this.b;
                boolean z4 = pc2Var.s;
                if (pc2Var.getParentActivity() != null) {
                    jg9 adapter2 = pc2Var.b.getAdapter();
                    oc2 oc2Var = pc2Var.e;
                    if (adapter2 == oc2Var) {
                        chat = (TLRPC.Chat) oc2Var.d.get(i);
                    } else {
                        int i12 = pc2Var.H;
                        if (i >= i12 && i < pc2Var.I) {
                            chat = (TLRPC.Chat) pc2Var.w.get(i - i12);
                        } else {
                            chat = null;
                        }
                    }
                    if (chat != null) {
                        if (z4 && pc2Var.h.linked_chat_id == 0) {
                            pc2Var.g0(chat, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", chat.id);
                        pc2Var.presentFragment(new gw1(bundle));
                        return;
                    } else if (i == pc2Var.G) {
                        if (z4 && pc2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{pc2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat2 = pc2Var.f;
                            if (chat2 != null) {
                                bundle2.putString("title", ii6.a0("GroupCreateDiscussionDefaultName", null, 2131749175, chat2.title));
                            }
                            hj5 hj5Var = new hj5(bundle2);
                            hj5Var.X = new gc2(pc2Var);
                            pc2Var.presentFragment(hj5Var);
                            return;
                        } else if (!pc2Var.w.isEmpty()) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) pc2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pc2Var.getParentActivity());
                            if (z4) {
                                M0 = ii6.M0(2131751330, null);
                                a0 = ii6.a0("DiscussionUnlinkChannelAlert", null, 2131751331, chat3.title);
                            } else {
                                M0 = ii6.M0(2131751332, null);
                                a0 = ii6.a0("DiscussionUnlinkGroupAlert", null, 2131751329, chat3.title);
                            }
                            alertDialog$Builder2.a.S = M0;
                            alertDialog$Builder2.a.U = bm.V2(a0);
                            alertDialog$Builder2.j(ii6.M0(2131751333, null), new ff1(pc2Var, (byte) 22));
                            alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                            de deVar = alertDialog$Builder2.a;
                            pc2Var.showDialog(deVar);
                            TextView textView2 = (TextView) deVar.d(-1);
                            if (textView2 != null) {
                                gzb.X(textView2, eyb.k7, null);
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
                lf2 lf2Var = (lf2) this.b;
                ArrayList arrayList3 = lf2Var.n;
                if (i > 2) {
                    gc0 gc0Var = (gc0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = lf2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = lf2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (!contains) {
                        arrayList4.add(str);
                    } else {
                        arrayList4.remove(str);
                        if (lf2Var.d.isEmpty()) {
                            kf2 kf2Var = lf2Var.h;
                            if (kf2Var != null) {
                                kf2Var.q(2, arrayList3.size() + 1);
                            }
                            lf2Var.b0(2, true);
                        }
                    }
                    Switch r0 = gc0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    yi2 yi2Var = gc0Var.d;
                    if (yi2Var != null) {
                        yi2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                vg2 vg2Var = (vg2) this.b;
                eg9 eg9Var = vg2Var.r1;
                tg2 tg2Var = vg2Var.m1;
                if (tg2Var.d.get(i) != vg2Var.B1 && vg2Var.G1 == null) {
                    vg2Var.B1 = (ug2) tg2Var.d.get(i);
                    vg2Var.H0();
                    tg2Var.E(i);
                    vg2Var.b.postDelayed(new pg0(vg2Var, i, (byte) 2), 100L);
                    while (i5 < eg9Var.getChildCount()) {
                        j1c j1cVar = (j1c) eg9Var.getChildAt(i5);
                        if (j1cVar != view && (fubVar = j1cVar.K) != null) {
                            bm.r(fubVar);
                            j1cVar.K.run();
                        }
                        i5++;
                    }
                    if (!((ug2) tg2Var.d.get(i)).a.a) {
                        ((j1c) view).e();
                    }
                    vg2Var.P0(true);
                    return;
                }
                return;
            case 13:
                ni2 ni2Var = (ni2) this.b;
                iic G = ni2Var.V1.G(i - 1);
                if (G != null) {
                    d61 d61Var = ni2Var.Q1;
                    if (!d61Var.h(G)) {
                        int i13 = G.d;
                        if (i13 == -1) {
                            ni2Var.W1 = true;
                            d61Var.h = true;
                            ni2Var.V1.O(true);
                            ni2Var.T0(true);
                            return;
                        }
                        int i14 = ni2.b2;
                        if (i13 == -2) {
                            ni2Var.W1 = false;
                            d61Var.h = false;
                            ni2Var.V1.O(true);
                            ni2Var.T0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                zmc zmcVar2 = ((qn2) this.b).c;
                if (zmcVar2 != null) {
                    zmcVar2.a((mn2) mn2.a().get(i));
                    return;
                }
                return;
            case 15:
                vp2 vp2Var = (vp2) this.b;
                int i15 = vp2Var.O1.G(i - 1).d;
                if (i15 == 151) {
                    vp2Var.U0(false);
                    return;
                } else if (i15 == 150) {
                    vp2Var.U0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                ez2 ez2Var = (ez2) this.b;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((hz2) view).d;
                iz2 iz2Var = ez2Var.a;
                z73 reactionsWindow = iz2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    web.c(null, iz2Var.c0, iz2Var.z.getContext(), new la2(ez2Var, (byte) 12));
                    return;
                }
                gz2 gz2Var = iz2Var.l;
                if (gz2Var != null) {
                    gz2Var.t(stickerSetCovered2.set, TextUtils.join("", iz2Var.o));
                }
                iz2Var.d();
                return;
            case 17:
                b13 b13Var = (b13) this.b;
                if (b13Var.f && b13Var.e) {
                    z42 z42Var = b13Var.d;
                    ArrayList arrayList5 = z42Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (x03) z42Var.e.get(i);
                    }
                } else {
                    int S2 = b13Var.c.S(i);
                    int Q2 = b13Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = b13Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    b13Var.finishFragment();
                    if (O != null && (a13Var = b13Var.r) != null) {
                        a13Var.m(O);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                a43 a43Var = (a43) this.b;
                eg9 eg9Var2 = a43Var.j1;
                if (i > 3) {
                    a43Var.U1 = (TLRPC.Peer) a43Var.P1.get(i - 4);
                    if (view instanceof kj5) {
                        ((kj5) view).c(true, true);
                    }
                    for (int i16 = 0; i16 < eg9Var2.getChildCount(); i16++) {
                        View childAt = eg9Var2.getChildAt(i16);
                        if (childAt != view && (childAt instanceof kj5)) {
                            ((kj5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 19:
                sb3 sb3Var = (sb3) this.b;
                ArrayList arrayList6 = sb3Var.l3;
                vb3 vb3Var = sb3Var.x3;
                if ((view instanceof lb3) && i >= 0 && i < arrayList6.size()) {
                    nb3 nb3Var = (nb3) arrayList6.get(i);
                    if (nb3Var != null) {
                        int i17 = nb3Var.h;
                        if (i17 >= 0) {
                            sb3Var.r3[i17] = !zArr[i17];
                            sb3Var.K1(true);
                            return;
                        } else if (i17 == -2) {
                            vb3Var.presentFragment(new DataAutoDownloadActivity(sb3Var.h3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof yub) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(vb3Var.getParentActivity());
                    alertDialog$Builder3.a.S = ii6.M0(2131745728, null);
                    alertDialog$Builder3.a.U = ii6.M0(2131745729, null);
                    alertDialog$Builder3.j(ii6.M0(2131745757, null), new ob3(sb3Var));
                    alertDialog$Builder3.g(ii6.M0(2131752564, null), null);
                    de deVar2 = alertDialog$Builder3.a;
                    vb3Var.showDialog(deVar2);
                    TextView textView3 = (TextView) deVar2.d(-1);
                    if (textView3 != null) {
                        gzb.X(textView3, eyb.k7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                ((dl3) this.b).i((kj3) view, false);
                return;
            case 21:
                lo3 lo3Var = (lo3) this.b;
                if (view instanceof pm5) {
                    pm5 pm5Var = (pm5) view;
                    if (pm5Var.F) {
                        xl3 xl3Var = lo3Var.V;
                        if (xl3Var != null) {
                            xl3Var.a.j5(pm5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                xl3 xl3Var2 = lo3Var.V;
                if (xl3Var2 != null) {
                    om3 om3Var = xl3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (om3Var.n2) {
                        if (om3Var.I5(longValue2)) {
                            if (!om3Var.K2.isEmpty()) {
                                om3Var.m3(longValue2, om3Var.A2(longValue2, null));
                                om3Var.z5();
                                aVar = ((e) om3Var).actionBar;
                                aVar.r(true);
                                return;
                            }
                            om3Var.k3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (si3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    om3Var.f3();
                    if (bm.R1() && om3Var.f0 != null) {
                        int i18 = 0;
                        while (true) {
                            nm3[] nm3VarArr = om3Var.f0;
                            if (i18 < nm3VarArr.length) {
                                tk3 tk3Var = nm3VarArr[i18].d;
                                om3Var.r2.a = longValue2;
                                tk3Var.s = longValue2;
                                i18++;
                            } else {
                                int i19 = mj7.w5;
                                om3Var.H5(512, true);
                            }
                        }
                    }
                    if (om3Var.p2 != null) {
                        if (om3Var.getMessagesController().C(bundle3, om3Var, null, null)) {
                            om3Var.getNotificationCenter().k(4, new Object[0]);
                            om3Var.presentFragment(new gw1(bundle3));
                            return;
                        }
                        return;
                    } else if (om3Var.getMessagesController().C(bundle3, om3Var, null, null)) {
                        om3Var.presentFragment(new gw1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 22:
                kz3 kz3Var = (kz3) this.b;
                b04 b04Var = kz3Var.r;
                Object E = kz3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                vmc vmcVar = b04Var.u1;
                if (vmcVar != null) {
                    vmcVar.h(botInlineResult, document, Boolean.TRUE);
                }
                b04Var.dismiss();
                return;
            case 23:
                qz3 qz3Var = (qz3) this.b;
                b04 b04Var2 = qz3Var.s;
                pz3 pz3Var = qz3Var.c;
                if (i >= 0) {
                    qz3Var.d.getClass();
                    if (RecyclerView.W(view).f != 4) {
                        ArrayList arrayList7 = pz3Var.s;
                        ArrayList arrayList8 = pz3Var.w;
                        if (i < arrayList7.size()) {
                            document2 = (TLRPC.Document) pz3Var.s.get(i);
                        }
                        if (document2 == b04Var2.k1) {
                            i51 i51Var = b04Var2.v1;
                            if (i51Var != null) {
                                i51Var.run();
                            }
                            b04Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList8.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList8.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof fz3) && (qmVar = ((fz3) view).d) != null) {
                            document2 = qmVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = qm.e(b04Var2.a, longValue);
                        }
                        if (document2 != null) {
                            vmc vmcVar2 = b04Var2.u1;
                            if (vmcVar2 != null) {
                                vmcVar2.h(pz3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            b04Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 24:
                p54 p54Var = ((z34) this.b).G;
                int i20 = p54Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = p54Var.Z1;
                    ArrayList arrayList10 = qy6.d0(i20).t0[1];
                    while (i5 < arrayList10.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered4 = (TLRPC.StickerSetCovered) arrayList10.get(i5);
                        if (stickerSetCovered4 != null && stickerSetCovered4.set != null) {
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet3 = stickerSetCovered4.set;
                            tL_inputStickerSetID.id = stickerSet3.id;
                            tL_inputStickerSetID.access_hash = stickerSet3.access_hash;
                            arrayList9.add(tL_inputStickerSetID);
                            if (stickerSetCovered3 != null && (stickerSet2 = stickerSetCovered3.set) != null && stickerSet2.id == stickerSetCovered4.set.id) {
                                i4 = i5;
                            }
                        }
                        i5++;
                    }
                    qy6.d0(i20).f1(true, true);
                    Context context2 = p54Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = p54Var.a2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    m14 m14Var = new m14(eVar2, context2, resourceProvider, arrayList9);
                    if (i4 >= 0) {
                        m14Var.E1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(m14Var);
                        return;
                    } else {
                        m14Var.show();
                        return;
                    }
                }
                return;
            case 25:
                p54 p54Var2 = ((h54) this.b).w;
                p54Var2.u1.g(new mgc(p54Var2.getContext(), new k34(p54Var2), p54Var2.y1, p54Var2.z1, p54Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), p54Var2.a2));
                return;
            case 26:
                ((ki4) this.b).g0(i, view);
                return;
            case 27:
                nj4 nj4Var = (nj4) this.b;
                if (nj4Var.getParentActivity() != null && (ej4Var = (ej4) nj4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = ej4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        return;
                    }
                    int i21 = ej4Var.a;
                    if (i21 == 1) {
                        clc clcVar = (clc) view;
                        nj4Var.C0(ej4Var, clcVar.getName(), clcVar.getCurrentObject(), ej4Var.g);
                        return;
                    } else if (i21 == 7) {
                        a34 a34Var = new a34(nj4Var, ej4Var, (byte) 26);
                        if (nj4Var.c.x.f) {
                            nj4Var.z0(a34Var, false);
                            return;
                        } else {
                            a34Var.run();
                            return;
                        }
                    } else if (i21 == 8 || (i21 == 4 && ej4Var.k == 2131232040)) {
                        ri7 ri7Var = nj4Var.r;
                        gy0 gy0Var = gy0.APP_ERROR;
                        if (nj4Var.s && nj4Var.c.x.f) {
                            float f = -nj4Var.R;
                            nj4Var.R = f;
                            bm.D3(f, view, null);
                            gy0Var.a();
                            nj4Var.w = true;
                            vm5 vm5Var = nj4Var.S;
                            if ((vm5Var == null || !vm5Var.W) && (nj4Var.fragmentView instanceof FrameLayout)) {
                                vm5 vm5Var2 = new vm5(nj4Var.getParentActivity(), 1);
                                vm5Var2.q(true);
                                vm5Var2.d = 2300L;
                                vm5Var2.U = true;
                                vm5Var2.e = true;
                                vm5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                vm5Var2.v0 = -bm.M(10.0f);
                                nj4Var.S = vm5Var2;
                                vm5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                                vm5Var2.l(nj4Var.getBaseSimpleGlass().c);
                                vm5Var2.u(ii6.M0(2131750734, null));
                                vm5Var2.r0 = new oh(vm5Var2, (byte) 2);
                                ((FrameLayout) nj4Var.fragmentView).addView(vm5Var2, j3f.e(-1, 150, 55));
                                vm5Var2.y(nj4Var.c, true);
                                return;
                            }
                            return;
                        }
                        if (!TextUtils.isEmpty(nj4Var.x) || !TextUtils.isEmpty(ri7Var.b)) {
                            int i22 = nj4Var.E;
                            int i23 = mj7.w5;
                            if ((i22 & (-1537)) == 0 && nj4Var.H.isEmpty() && !nj4Var.G.isEmpty()) {
                                nj4Var.z0(new pi4(nj4Var, (byte) 1), false);
                                return;
                            }
                        }
                        float f2 = -nj4Var.R;
                        nj4Var.R = f2;
                        bm.D3(f2, view, null);
                        gy0Var.a();
                        if (TextUtils.isEmpty(nj4Var.x) && TextUtils.isEmpty(ri7Var.b)) {
                            b0 = m41.b0(nj4Var);
                            i2 = 2131750721;
                        } else {
                            int i24 = nj4Var.E;
                            int i25 = mj7.w5;
                            if ((i24 & (-1537)) != 0) {
                                if (!nj4Var.H.isEmpty()) {
                                    b0 = m41.b0(nj4Var);
                                    i2 = 2131750718;
                                } else {
                                    b0 = m41.b0(nj4Var);
                                    i2 = 2131750719;
                                }
                            } else if (nj4Var.G.isEmpty()) {
                                b0 = m41.b0(nj4Var);
                                i2 = 2131750722;
                            } else {
                                b0 = m41.b0(nj4Var);
                                i2 = 2131750720;
                            }
                        }
                        l4c.x(null, i2, b0, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 28:
                a(i, view);
                return;
            default:
                zk4 zk4Var = (zk4) this.b;
                if (view instanceof joa) {
                    zk4Var.e(i, view, ((joa) view).getMessage(), 0);
                    return;
                } else if (view instanceof moa) {
                    zk4Var.e(i, view, ((moa) view).getMessage(), 0);
                    return;
                } else if (view instanceof foa) {
                    zk4Var.e(i, view, ((foa) view).getMessage(), 0);
                    return;
                } else if (view instanceof mz2) {
                    zk4Var.e(i, view, ((mz2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof ki3) {
                    zk4Var.e(i, view, ((ki3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
        }
    }
}
