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
public final class u implements ve9 {
    public final byte a;
    public final Object b;

    public u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        mi4 mi4Var = (mi4) this.b;
        ArrayList arrayList = mi4Var.V1;
        int i2 = i - 1;
        if (i2 >= 0 && i2 < arrayList.size()) {
            qi4 qi4Var = (qi4) arrayList.get(i2);
            int i3 = qi4Var.a;
            if (i3 == 7) {
                mi4Var.dismiss();
                mi4Var.n1.presentFragment(new vh4(mi4Var.P1, qi4Var.m));
            } else if (i3 == 8) {
                mi4Var.T0();
            }
        }
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        rc0 rc0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        psb psbVar;
        q03 q03Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        qm qmVar;
        iwb resourceProvider;
        TLRPC.StickerSet stickerSet2;
        qi4 qi4Var;
        m41 b0;
        int i2;
        int i3 = 3;
        int i4 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r7 = null;
        r7 = null;
        n03 O = null;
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
                ((fc) this.b).H0(i);
                return;
            case 3:
                at atVar = (at) this.b;
                if (i >= 0 && i < atVar.h.size()) {
                    byte b = ((ys) atVar.h.get(i)).d;
                    if (b == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = atVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((ktb) view).setChecked(z);
                        atVar.c = true;
                        return;
                    } else if (b == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = atVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((ktb) view).setChecked(z2);
                        atVar.c = true;
                        return;
                    } else if (b == 7) {
                        if (!atVar.getUserConfig().p() && !atVar.getMessagesController().n4.W0.f && !atVar.d.archive_and_mute_new_noncontact_peers) {
                            w31 w31Var = new w31(atVar.getParentActivity(), atVar.getResourceProvider());
                            w31Var.b.setText(bm.Q2(kh6.M0(2131743454, null), nwb.vj, 0, new c1(atVar, (byte) 20), null));
                            w31Var.b.setSingleLine(false);
                            w31Var.b.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
                            w31Var.a.setImageResource(2131232372);
                            e41.g(atVar, w31Var, 3500).j();
                            int i6 = -atVar.e;
                            atVar.e = i6;
                            bm.D3(i6, view, null);
                            gy0.APP_ERROR.a();
                            return;
                        }
                        TLRPC.GlobalPrivacySettings globalPrivacySettings3 = atVar.d;
                        boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                        globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                        ((ktb) view).setChecked(z3);
                        atVar.c = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ft ftVar = (ft) this.b;
                if (i >= ftVar.y && i < ftVar.E && ftVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) ftVar.h.get(i - ftVar.y);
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
                    fdb fdbVar = new fdb(ftVar.getParentActivity(), ftVar, inputStickerSet, null, null, null);
                    fdbVar.S1 = new dt(ftVar, view, stickerSetCovered);
                    ftVar.showDialog(fdbVar);
                    return;
                }
                return;
            case 5:
                ((ix9) this.b).c0(i);
                return;
            case 6:
                sc0 sc0Var = (sc0) this.b;
                is isVar = sc0Var.j3;
                wc0 wc0Var = sc0Var.l3;
                if (view instanceof tc0) {
                    tc0 tc0Var = (tc0) view;
                    if (!tc0Var.d) {
                        rc0 rc0Var2 = tc0Var.a;
                        sc0Var.i3 = rc0Var2.a;
                        wc0Var.a.b(rc0Var2, false);
                        if (isVar != null) {
                            isVar.f();
                        }
                        wc0Var.s0();
                        return;
                    }
                }
                if (sc0Var.i3 != 1 && (rc0Var = sc0Var.k3) != null) {
                    sc0Var.i3 = 1;
                    wc0Var.a.b(rc0Var, true);
                    if (isVar != null) {
                        isVar.f();
                    }
                    wc0Var.s0();
                    return;
                } else if (wc0Var.T == null) {
                    if (!wc0Var.a.w) {
                        wc0Var.l0(true, true, true);
                    }
                    rc0 rc0Var3 = wc0Var.a.h;
                    boolean[] zArr2 = {false};
                    bm.X2(wc0Var.getParentActivity(), wc0Var.getClassGuid());
                    ic0 ic0Var = new ic0(wc0Var, wc0Var.getParentActivity());
                    wc0Var.T = ic0Var;
                    ic0Var.G();
                    wc0Var.T.J0 = false;
                    wc0Var.h = true;
                    wc0Var.e.setBackground(new BitmapDrawable(wc0Var.getParentActivity().getResources(), bm.k2(12.0f, 10, wc0Var.fragmentView)));
                    wc0Var.h = false;
                    wc0Var.e.setVisibility(0);
                    wc0Var.e.setAlpha(0.0f);
                    wc0Var.f = true;
                    wc0Var.fragmentView.invalidate();
                    wc0Var.e.animate().setListener(new jc0(wc0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    wc0Var.Z = new Object();
                    p pVar = new p(wc0Var.getParentActivity(), false, new hc0(wc0Var, (byte) 2));
                    rc0 rc0Var4 = wc0Var.a.h;
                    if (rc0Var4 != null) {
                        rc0 rc0Var5 = wc0Var.Z;
                        int i7 = rc0Var4.f;
                        rc0Var5.f = i7;
                        pVar.e(i7, 3);
                        rc0 rc0Var6 = wc0Var.Z;
                        int i8 = wc0Var.a.h.e;
                        rc0Var6.e = i8;
                        pVar.e(i8, 2);
                        rc0 rc0Var7 = wc0Var.Z;
                        int i9 = wc0Var.a.h.d;
                        rc0Var7.d = i9;
                        pVar.e(i9, 1);
                        rc0 rc0Var8 = wc0Var.Z;
                        int i10 = wc0Var.a.h.c;
                        rc0Var8.c = i10;
                        pVar.e(i10, 0);
                    }
                    rc0 rc0Var9 = wc0Var.Z;
                    if (rc0Var9.f != 0) {
                        i3 = 4;
                    } else if (rc0Var9.e == 0) {
                        if (rc0Var9.d != 0) {
                            i3 = 2;
                        } else {
                            i3 = 1;
                        }
                    }
                    pVar.f(-1, 4, i3, false);
                    wc0Var.a.b(wc0Var.Z, true);
                    wc0Var.s0();
                    LinearLayout linearLayout = new LinearLayout(wc0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, bm.M(8.0f), 0, 0);
                    linearLayout.addView(pVar);
                    FrameLayout frameLayout = new FrameLayout(wc0Var.getParentActivity());
                    frameLayout.setBackground(ewb.f(nwb.Di, 8.0f));
                    TextView textView = new TextView(wc0Var.getParentActivity());
                    lu2.q(14.0f, 1, 2131745202, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(bm.o());
                    lxb.X(textView, nwb.Hi, null);
                    frameLayout.addView(textView, k1f.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, k1f.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(wc0Var, zArr2, (byte) 22));
                    ic0 ic0Var2 = wc0Var.T;
                    ic0Var2.N = linearLayout;
                    ic0Var2.O0 = true;
                    ic0Var2.n0 = false;
                    ic0Var2.show();
                    wc0Var.isLightStatusBar();
                    return;
                } else {
                    return;
                }
            case 7:
                os0 os0Var = (os0) this.b;
                foa foaVar = os0Var.a0;
                e eVar = foaVar.a;
                if (view instanceof ora) {
                    pa7 messageObject = ((ora) view).getMessageObject();
                    if (foaVar.H.F1) {
                        if (foaVar.c(messageObject)) {
                            foaVar.g(messageObject);
                            return;
                        } else {
                            foaVar.e(messageObject);
                            return;
                        }
                    }
                    zkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = os0Var.getContext();
                    int f1 = messageObject.f1();
                    eeb eebVar = os0Var.a;
                    zeb a = zeb.a(os0Var.f);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i5 = bm.M(68.0f);
                    }
                    a.s += i5;
                    orCreateStoryViewer.G(context, f1, eebVar, a);
                    return;
                }
                return;
            case 8:
                fj1 fj1Var = (fj1) this.b;
                ArrayList arrayList = fj1Var.c;
                dxb dxbVar = fj1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    mg2 mg2Var = (mg2) arrayList.get(i);
                    fj1Var.a(mg2Var.a(), true);
                    if (view.getLeft() < bm.M(24.0f) + dxbVar.getPaddingLeft()) {
                        dxbVar.A0(-((bm.M(48.0f) + dxbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (dxbVar.getMeasuredWidth() - dxbVar.getPaddingRight()) - bm.M(24.0f)) {
                        dxbVar.A0(op9.f(48.0f, dxbVar.getMeasuredWidth() - dxbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    glc glcVar = fj1Var.r;
                    if (glcVar != null) {
                        glcVar.a(mg2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 9:
                c92 c92Var = (c92) this.b;
                z82 z82Var = c92Var.O;
                f32 f32Var = c92Var.d;
                mf9 adapter = c92Var.L.getAdapter();
                a92 a92Var = c92Var.P;
                if (adapter == a92Var) {
                    ArrayList arrayList2 = a92Var.d;
                    int i11 = i - 1;
                    if (i11 >= 0 && i11 < arrayList2.size()) {
                        obj = arrayList2.get(i11);
                    }
                } else {
                    int S = z82Var.S(i);
                    int Q = z82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = z82Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof h99) {
                    if (!njc.h(f32Var.N2).p()) {
                        if (f32Var.k1 != null) {
                            new ys8(f32Var.k1, c92Var.getContext(), f32Var.N2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    h99 h99Var = (h99) obj;
                    dk.X(f32Var.N2, f32Var.k0(), h99Var.a(), new xx1(c92Var, h99Var, (byte) 6));
                    return;
                }
                return;
            case 10:
                mc2 mc2Var = (mc2) this.b;
                boolean z4 = mc2Var.s;
                if (mc2Var.getParentActivity() != null) {
                    mf9 adapter2 = mc2Var.b.getAdapter();
                    lc2 lc2Var = mc2Var.e;
                    if (adapter2 == lc2Var) {
                        chat = (TLRPC.Chat) lc2Var.d.get(i);
                    } else {
                        int i12 = mc2Var.H;
                        if (i >= i12 && i < mc2Var.I) {
                            chat = (TLRPC.Chat) mc2Var.w.get(i - i12);
                        } else {
                            chat = null;
                        }
                    }
                    if (chat != null) {
                        if (z4 && mc2Var.h.linked_chat_id == 0) {
                            mc2Var.f0(chat, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", chat.id);
                        mc2Var.presentFragment(new kw1(bundle));
                        return;
                    } else if (i == mc2Var.G) {
                        if (z4 && mc2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{mc2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat2 = mc2Var.f;
                            if (chat2 != null) {
                                bundle2.putString("title", kh6.a0("GroupCreateDiscussionDefaultName", null, 2131749192, chat2.title));
                            }
                            ki5 ki5Var = new ki5(bundle2);
                            ki5Var.Z = new ec2(mc2Var);
                            mc2Var.presentFragment(ki5Var);
                            return;
                        } else if (!mc2Var.w.isEmpty()) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) mc2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mc2Var.getParentActivity());
                            if (z4) {
                                M0 = kh6.M0(2131751329, null);
                                a0 = kh6.a0("DiscussionUnlinkChannelAlert", null, 2131751330, chat3.title);
                            } else {
                                M0 = kh6.M0(2131751331, null);
                                a0 = kh6.a0("DiscussionUnlinkGroupAlert", null, 2131751328, chat3.title);
                            }
                            alertDialog$Builder.a.S = M0;
                            alertDialog$Builder.a.U = bm.V2(a0);
                            alertDialog$Builder.j(kh6.M0(2131751332, null), new cf1(mc2Var, (byte) 23));
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            de deVar = alertDialog$Builder.a;
                            mc2Var.showDialog(deVar);
                            TextView textView2 = (TextView) deVar.d(-1);
                            if (textView2 != null) {
                                lxb.X(textView2, nwb.q7, null);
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
                df2 df2Var = (df2) this.b;
                ArrayList arrayList3 = df2Var.n;
                if (i > 2) {
                    fc0 fc0Var = (fc0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = df2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = df2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (!contains) {
                        arrayList4.add(str);
                    } else {
                        arrayList4.remove(str);
                        if (df2Var.d.isEmpty()) {
                            cf2 cf2Var = df2Var.h;
                            if (cf2Var != null) {
                                cf2Var.q(2, arrayList3.size() + 1);
                            }
                            df2Var.a0(2, true);
                        }
                    }
                    Switch r0 = fc0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    mi2 mi2Var = fc0Var.d;
                    if (mi2Var != null) {
                        mi2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ng2 ng2Var = (ng2) this.b;
                hf9 hf9Var = ng2Var.r1;
                lg2 lg2Var = ng2Var.m1;
                if (lg2Var.d.get(i) != ng2Var.B1 && ng2Var.G1 == null) {
                    ng2Var.B1 = (mg2) lg2Var.d.get(i);
                    ng2Var.H0();
                    lg2Var.E(i);
                    ng2Var.b.postDelayed(new og0(ng2Var, i, (byte) 2), 100L);
                    while (i5 < hf9Var.getChildCount()) {
                        ozb ozbVar = (ozb) hf9Var.getChildAt(i5);
                        if (ozbVar != view && (psbVar = ozbVar.K) != null) {
                            bm.r(psbVar);
                            ozbVar.K.run();
                        }
                        i5++;
                    }
                    if (!((mg2) lg2Var.d.get(i)).a.a) {
                        ((ozb) view).e();
                    }
                    ng2Var.P0(true);
                    return;
                }
                return;
            case 13:
                ci2 ci2Var = (ci2) this.b;
                sgc G = ci2Var.V1.G(i - 1);
                if (G != null) {
                    d61 d61Var = ci2Var.Q1;
                    if (!d61Var.h(G)) {
                        int i13 = G.d;
                        if (i13 == -1) {
                            ci2Var.W1 = true;
                            d61Var.h = true;
                            ci2Var.V1.O(true);
                            ci2Var.T0(true);
                            return;
                        }
                        int i14 = ci2.b2;
                        if (i13 == -2) {
                            ci2Var.W1 = false;
                            d61Var.h = false;
                            ci2Var.V1.O(true);
                            ci2Var.T0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                glc glcVar2 = ((en2) this.b).c;
                if (glcVar2 != null) {
                    glcVar2.a((an2) an2.a().get(i));
                    return;
                }
                return;
            case 15:
                jp2 jp2Var = (jp2) this.b;
                int i15 = jp2Var.O1.G(i - 1).d;
                if (i15 == 151) {
                    jp2Var.U0(false);
                    return;
                } else if (i15 == 150) {
                    jp2Var.U0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                uy2 uy2Var = (uy2) this.b;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((xy2) view).d;
                yy2 yy2Var = uy2Var.a;
                n73 reactionsWindow = yy2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    kdb.c(null, yy2Var.c0, yy2Var.z.getContext(), new ka2(uy2Var, (byte) 12));
                    return;
                }
                wy2 wy2Var = yy2Var.l;
                if (wy2Var != null) {
                    wy2Var.s(stickerSetCovered2.set, TextUtils.join("", yy2Var.o));
                }
                yy2Var.d();
                return;
            case 17:
                r03 r03Var = (r03) this.b;
                if (r03Var.f && r03Var.e) {
                    d52 d52Var = r03Var.d;
                    ArrayList arrayList5 = d52Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (n03) d52Var.e.get(i);
                    }
                } else {
                    int S2 = r03Var.c.S(i);
                    int Q2 = r03Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = r03Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    r03Var.finishFragment();
                    if (O != null && (q03Var = r03Var.r) != null) {
                        q03Var.G(O);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                p33 p33Var = (p33) this.b;
                hf9 hf9Var2 = p33Var.j1;
                if (i > 3) {
                    p33Var.U1 = (TLRPC.Peer) p33Var.P1.get(i - 4);
                    if (view instanceof ni5) {
                        ((ni5) view).c(true, true);
                    }
                    for (int i16 = 0; i16 < hf9Var2.getChildCount(); i16++) {
                        View childAt = hf9Var2.getChildAt(i16);
                        if (childAt != view && (childAt instanceof ni5)) {
                            ((ni5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 19:
                gb3 gb3Var = (gb3) this.b;
                ArrayList arrayList6 = gb3Var.l3;
                jb3 jb3Var = gb3Var.x3;
                if ((view instanceof za3) && i >= 0 && i < arrayList6.size()) {
                    bb3 bb3Var = (bb3) arrayList6.get(i);
                    if (bb3Var != null) {
                        int i17 = bb3Var.h;
                        if (i17 >= 0) {
                            gb3Var.r3[i17] = !zArr[i17];
                            gb3Var.K1(true);
                            return;
                        } else if (i17 == -2) {
                            jb3Var.presentFragment(new DataAutoDownloadActivity(gb3Var.h3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof gtb) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jb3Var.getParentActivity());
                    alertDialog$Builder2.a.S = kh6.M0(2131745752, null);
                    alertDialog$Builder2.a.U = kh6.M0(2131745753, null);
                    alertDialog$Builder2.j(kh6.M0(2131745781, null), new cb3(gb3Var));
                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                    de deVar2 = alertDialog$Builder2.a;
                    jb3Var.showDialog(deVar2);
                    TextView textView3 = (TextView) deVar2.d(-1);
                    if (textView3 != null) {
                        lxb.X(textView3, nwb.q7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                ((qk3) this.b).i((yi3) view, false);
                return;
            case 21:
                zn3 zn3Var = (zn3) this.b;
                if (view instanceof sl5) {
                    sl5 sl5Var = (sl5) view;
                    if (sl5Var.F) {
                        kl3 kl3Var = zn3Var.V;
                        if (kl3Var != null) {
                            kl3Var.a.i5(sl5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                kl3 kl3Var2 = zn3Var.V;
                if (kl3Var2 != null) {
                    bm3 bm3Var = kl3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (bm3Var.n2) {
                        if (bm3Var.H5(longValue2)) {
                            if (!bm3Var.K2.isEmpty()) {
                                bm3Var.l3(longValue2, bm3Var.z2(longValue2, null));
                                bm3Var.y5();
                                aVar = ((e) bm3Var).actionBar;
                                aVar.r(true);
                                return;
                            }
                            bm3Var.j3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (gi3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    bm3Var.e3();
                    if (bm.R1() && bm3Var.f0 != null) {
                        int i18 = 0;
                        while (true) {
                            am3[] am3VarArr = bm3Var.f0;
                            if (i18 < am3VarArr.length) {
                                gk3 gk3Var = am3VarArr[i18].d;
                                bm3Var.r2.a = longValue2;
                                gk3Var.s = longValue2;
                                i18++;
                            } else {
                                int i19 = xi7.w5;
                                bm3Var.G5(512, true);
                            }
                        }
                    }
                    if (bm3Var.p2 != null) {
                        if (bm3Var.getMessagesController().C(bundle3, bm3Var, null, null)) {
                            bm3Var.getNotificationCenter().k(4, new Object[0]);
                            bm3Var.presentFragment(new kw1(bundle3));
                            return;
                        }
                        return;
                    } else if (bm3Var.getMessagesController().C(bundle3, bm3Var, null, null)) {
                        bm3Var.presentFragment(new kw1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 22:
                vy3 vy3Var = (vy3) this.b;
                mz3 mz3Var = vy3Var.r;
                Object E = vy3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                clc clcVar = mz3Var.u1;
                if (clcVar != null) {
                    clcVar.j(botInlineResult, document, Boolean.TRUE);
                }
                mz3Var.dismiss();
                return;
            case 23:
                bz3 bz3Var = (bz3) this.b;
                mz3 mz3Var2 = bz3Var.s;
                az3 az3Var = bz3Var.c;
                if (i >= 0) {
                    bz3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList7 = az3Var.s;
                        ArrayList arrayList8 = az3Var.w;
                        if (i < arrayList7.size()) {
                            document2 = (TLRPC.Document) az3Var.s.get(i);
                        }
                        if (document2 == mz3Var2.k1) {
                            i51 i51Var = mz3Var2.v1;
                            if (i51Var != null) {
                                i51Var.run();
                            }
                            mz3Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList8.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList8.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof qy3) && (qmVar = ((qy3) view).d) != null) {
                            document2 = qmVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = qm.e(mz3Var2.a, longValue);
                        }
                        if (document2 != null) {
                            clc clcVar2 = mz3Var2.u1;
                            if (clcVar2 != null) {
                                clcVar2.j(az3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            mz3Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 24:
                a54 a54Var = ((k34) this.b).G;
                int i20 = a54Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = a54Var.Z1;
                    ArrayList arrayList10 = dy6.d0(i20).t0[1];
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
                    dy6.d0(i20).f1(true, true);
                    Context context2 = a54Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = a54Var.a2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    y04 y04Var = new y04(eVar2, context2, resourceProvider, arrayList9);
                    if (i4 >= 0) {
                        y04Var.E1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(y04Var);
                        return;
                    } else {
                        y04Var.show();
                        return;
                    }
                }
                return;
            case 25:
                a54 a54Var2 = ((s44) this.b).w;
                a54Var2.u1.g(new pec(a54Var2.getContext(), new v24(a54Var2), a54Var2.y1, a54Var2.z1, a54Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), a54Var2.a2));
                return;
            case 26:
                ((vh4) this.b).f0(i, view);
                return;
            case 27:
                zi4 zi4Var = (zi4) this.b;
                if (zi4Var.getParentActivity() != null && (qi4Var = (qi4) zi4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = qi4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        return;
                    }
                    int i21 = qi4Var.a;
                    if (i21 == 1) {
                        kjc kjcVar = (kjc) view;
                        zi4Var.B0(qi4Var, kjcVar.getName(), kjcVar.getCurrentObject(), qi4Var.g);
                        return;
                    } else if (i21 == 7) {
                        i04 i04Var = new i04(zi4Var, qi4Var, (byte) 28);
                        if (zi4Var.c.x.f) {
                            zi4Var.y0(i04Var, false);
                            return;
                        } else {
                            i04Var.run();
                            return;
                        }
                    } else if (i21 == 8 || (i21 == 4 && qi4Var.k == 2131232040)) {
                        di7 di7Var = zi4Var.r;
                        gy0 gy0Var = gy0.APP_ERROR;
                        if (zi4Var.s && zi4Var.c.x.f) {
                            float f = -zi4Var.R;
                            zi4Var.R = f;
                            bm.D3(f, view, null);
                            gy0Var.a();
                            zi4Var.w = true;
                            yl5 yl5Var = zi4Var.S;
                            if ((yl5Var == null || !yl5Var.W) && (zi4Var.fragmentView instanceof FrameLayout)) {
                                yl5 yl5Var2 = new yl5(zi4Var.getParentActivity(), 1);
                                yl5Var2.q(true);
                                yl5Var2.d = 2300L;
                                yl5Var2.U = true;
                                yl5Var2.e = true;
                                yl5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                yl5Var2.v0 = -bm.M(10.0f);
                                zi4Var.S = yl5Var2;
                                yl5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                                yl5Var2.l(zi4Var.getBaseSimpleGlass().c);
                                yl5Var2.u(kh6.M0(2131750733, null));
                                yl5Var2.r0 = new oh(yl5Var2, (byte) 2);
                                ((FrameLayout) zi4Var.fragmentView).addView(yl5Var2, k1f.e(-1, 150, 55));
                                yl5Var2.y(zi4Var.c, true);
                                return;
                            }
                            return;
                        }
                        if (!TextUtils.isEmpty(zi4Var.x) || !TextUtils.isEmpty(di7Var.b)) {
                            int i22 = zi4Var.E;
                            int i23 = xi7.w5;
                            if ((i22 & (-1537)) == 0 && zi4Var.H.isEmpty() && !zi4Var.G.isEmpty()) {
                                zi4Var.y0(new ai4(zi4Var, (byte) 1), false);
                                return;
                            }
                        }
                        float f2 = -zi4Var.R;
                        zi4Var.R = f2;
                        bm.D3(f2, view, null);
                        gy0Var.a();
                        if (TextUtils.isEmpty(zi4Var.x) && TextUtils.isEmpty(di7Var.b)) {
                            b0 = m41.b0(zi4Var);
                            i2 = 2131750720;
                        } else {
                            int i24 = zi4Var.E;
                            int i25 = xi7.w5;
                            if ((i24 & (-1537)) != 0) {
                                if (!zi4Var.H.isEmpty()) {
                                    b0 = m41.b0(zi4Var);
                                    i2 = 2131750717;
                                } else {
                                    b0 = m41.b0(zi4Var);
                                    i2 = 2131750718;
                                }
                            } else if (zi4Var.G.isEmpty()) {
                                b0 = m41.b0(zi4Var);
                                i2 = 2131750721;
                            } else {
                                b0 = m41.b0(zi4Var);
                                i2 = 2131750719;
                            }
                        }
                        kwb.x(null, i2, b0, null);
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
                kk4 kk4Var = (kk4) this.b;
                if (view instanceof dna) {
                    kk4Var.e(i, view, ((dna) view).getMessage(), 0);
                    return;
                } else if (view instanceof gna) {
                    kk4Var.e(i, view, ((gna) view).getMessage(), 0);
                    return;
                } else if (view instanceof yma) {
                    kk4Var.e(i, view, ((yma) view).getMessage(), 0);
                    return;
                } else if (view instanceof cz2) {
                    kk4Var.e(i, view, ((cz2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof yh3) {
                    kk4Var.e(i, view, ((yh3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
        }
    }
}
