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
public final class u implements ib9 {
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
        tb0 tb0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        pbb pbbVar;
        nz2 nz2Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        vl vlVar;
        atb resourceProvider;
        TLRPC.StickerSet stickerSet2;
        bh4 bh4Var;
        p31 b0;
        int i3;
        byte b = this.a;
        int i4 = 2;
        int i5 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r11 = null;
        r11 = null;
        kz2 O = null;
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
                ((bc) obj2).H0(i);
                return;
            case 3:
                bs bsVar = (bs) obj2;
                if (i >= 0 && i < bsVar.h.size()) {
                    byte b2 = ((zr) bsVar.h.get(i)).d;
                    if (b2 == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = bsVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((bqb) view).setChecked(z);
                        bsVar.c = true;
                        return;
                    } else if (b2 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = bsVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((bqb) view).setChecked(z2);
                        bsVar.c = true;
                        return;
                    } else if (b2 == 7) {
                        if (!bsVar.getUserConfig().p() && !bsVar.getMessagesController().l4.U0.f && !bsVar.d.archive_and_mute_new_noncontact_peers) {
                            z21 z21Var = new z21(bsVar.getParentActivity(), bsVar.getResourceProvider());
                            z21Var.b.setText(gl.O2(ue6.M0(2131743508, null), etb.xj, 0, new c1(bsVar, (byte) 18), null));
                            z21Var.b.setSingleLine(false);
                            z21Var.b.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
                            z21Var.a.setImageResource(2131232370);
                            h31.g(bsVar, z21Var, 3500).j();
                            int i7 = -bsVar.e;
                            bsVar.e = i7;
                            gl.B3(i7, view, null);
                            jx0.APP_ERROR.a();
                            return;
                        }
                        TLRPC.GlobalPrivacySettings globalPrivacySettings3 = bsVar.d;
                        boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                        globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                        ((bqb) view).setChecked(z3);
                        bsVar.c = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                gs gsVar = (gs) obj2;
                if (i >= gsVar.y && i < gsVar.E && gsVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) gsVar.h.get(i - gsVar.y);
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
                    u9b u9bVar = new u9b(gsVar.getParentActivity(), gsVar, inputStickerSet, null, null, null);
                    u9bVar.S1 = new es(gsVar, view, stickerSetCovered);
                    gsVar.showDialog(u9bVar);
                    return;
                }
                return;
            case 5:
                ((eu9) obj2).c0(i);
                return;
            case 6:
                ub0 ub0Var = (ub0) obj2;
                ir irVar = ub0Var.i3;
                yb0 yb0Var = ub0Var.k3;
                if (view instanceof vb0) {
                    vb0 vb0Var = (vb0) view;
                    if (!vb0Var.d) {
                        tb0 tb0Var2 = vb0Var.a;
                        ub0Var.h3 = tb0Var2.a;
                        yb0Var.a.b(tb0Var2, false);
                        if (irVar != null) {
                            irVar.f();
                        }
                        yb0Var.s0();
                        return;
                    }
                }
                if (ub0Var.h3 != 1 && (tb0Var = ub0Var.j3) != null) {
                    ub0Var.h3 = 1;
                    yb0Var.a.b(tb0Var, true);
                    if (irVar != null) {
                        irVar.f();
                    }
                    yb0Var.s0();
                    return;
                } else if (yb0Var.T == null) {
                    if (!yb0Var.a.w) {
                        yb0Var.l0(true, true, true);
                    }
                    tb0 tb0Var3 = yb0Var.a.h;
                    boolean[] zArr2 = {false};
                    gl.V2(yb0Var.getParentActivity(), yb0Var.getClassGuid());
                    kb0 kb0Var = new kb0(yb0Var, yb0Var.getParentActivity());
                    yb0Var.T = kb0Var;
                    kb0Var.G();
                    yb0Var.T.J0 = false;
                    yb0Var.h = true;
                    yb0Var.e.setBackground(new BitmapDrawable(yb0Var.getParentActivity().getResources(), gl.i2(12.0f, 10, yb0Var.fragmentView)));
                    yb0Var.h = false;
                    yb0Var.e.setVisibility(0);
                    yb0Var.e.setAlpha(0.0f);
                    yb0Var.f = true;
                    yb0Var.fragmentView.invalidate();
                    yb0Var.e.animate().setListener(new lb0(yb0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    yb0Var.Z = new Object();
                    p pVar = new p(yb0Var.getParentActivity(), false, new jb0(yb0Var, (byte) 2));
                    tb0 tb0Var4 = yb0Var.a.h;
                    if (tb0Var4 != null) {
                        tb0 tb0Var5 = yb0Var.Z;
                        int i8 = tb0Var4.f;
                        tb0Var5.f = i8;
                        i2 = 3;
                        pVar.e(i8, 3);
                        tb0 tb0Var6 = yb0Var.Z;
                        int i9 = yb0Var.a.h.e;
                        tb0Var6.e = i9;
                        pVar.e(i9, 2);
                        tb0 tb0Var7 = yb0Var.Z;
                        int i10 = yb0Var.a.h.d;
                        tb0Var7.d = i10;
                        pVar.e(i10, 1);
                        tb0 tb0Var8 = yb0Var.Z;
                        int i11 = yb0Var.a.h.c;
                        tb0Var8.c = i11;
                        pVar.e(i11, 0);
                    } else {
                        i2 = 3;
                    }
                    tb0 tb0Var9 = yb0Var.Z;
                    if (tb0Var9.f != 0) {
                        i4 = 4;
                    } else if (tb0Var9.e != 0) {
                        i4 = i2;
                    } else if (tb0Var9.d == 0) {
                        i4 = 1;
                    }
                    pVar.f(-1, 4, i4, false);
                    yb0Var.a.b(yb0Var.Z, true);
                    yb0Var.s0();
                    LinearLayout linearLayout = new LinearLayout(yb0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, gl.M(8.0f), 0, 0);
                    linearLayout.addView(pVar);
                    FrameLayout frameLayout = new FrameLayout(yb0Var.getParentActivity());
                    frameLayout.setBackground(wsb.f(etb.Fi, 8.0f));
                    TextView textView = new TextView(yb0Var.getParentActivity());
                    et2.q(14.0f, 1, 2131745253, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(gl.o());
                    cub.X(textView, etb.Ji, null);
                    frameLayout.addView(textView, vxe.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, vxe.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(yb0Var, zArr2, (byte) 22));
                    kb0 kb0Var2 = yb0Var.T;
                    kb0Var2.N = linearLayout;
                    kb0Var2.O0 = true;
                    kb0Var2.n0 = false;
                    kb0Var2.show();
                    yb0Var.isLightStatusBar();
                    return;
                } else {
                    return;
                }
            case 7:
                rr0 rr0Var = (rr0) obj2;
                bla blaVar = rr0Var.a0;
                e eVar = blaVar.a;
                if (view instanceof joa) {
                    z77 messageObject = ((joa) view).getMessageObject();
                    if (blaVar.H.F1) {
                        if (blaVar.c(messageObject)) {
                            blaVar.g(messageObject);
                            return;
                        } else {
                            blaVar.e(messageObject);
                            return;
                        }
                    }
                    ohb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = rr0Var.getContext();
                    int e1 = messageObject.e1();
                    rab rabVar = rr0Var.a;
                    mbb a = mbb.a(rr0Var.f);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i6 = gl.M(68.0f);
                    }
                    a.s += i6;
                    orCreateStoryViewer.G(context, e1, rabVar, a);
                    return;
                }
                return;
            case 8:
                ii1 ii1Var = (ii1) obj2;
                ArrayList arrayList = ii1Var.c;
                utb utbVar = ii1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    qf2 qf2Var = (qf2) arrayList.get(i);
                    ii1Var.a(qf2Var.a(), true);
                    if (view.getLeft() < gl.M(24.0f) + utbVar.getPaddingLeft()) {
                        utbVar.A0(-((gl.M(48.0f) + utbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (utbVar.getMeasuredWidth() - utbVar.getPaddingRight()) - gl.M(24.0f)) {
                        utbVar.A0(nm9.f(48.0f, utbVar.getMeasuredWidth() - utbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    vhc vhcVar = ii1Var.r;
                    if (vhcVar != null) {
                        vhcVar.a(qf2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 9:
                g82 g82Var = (g82) obj2;
                d82 d82Var = g82Var.O;
                j22 j22Var = g82Var.d;
                cc9 adapter = g82Var.L.getAdapter();
                e82 e82Var = g82Var.P;
                if (adapter == e82Var) {
                    ArrayList arrayList2 = e82Var.d;
                    int i12 = i - 1;
                    if (i12 >= 0 && i12 < arrayList2.size()) {
                        obj = arrayList2.get(i12);
                    }
                } else {
                    int S = d82Var.S(i);
                    int Q = d82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = d82Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof s59) {
                    if (!dgc.h(j22Var.N2).p()) {
                        if (j22Var.k1 != null) {
                            new op8(j22Var.k1, g82Var.getContext(), j22Var.N2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    s59 s59Var = (s59) obj;
                    ij.X(j22Var.N2, j22Var.k0(), s59Var.a(), new gy1(g82Var, s59Var, (byte) 5));
                    return;
                }
                return;
            case 10:
                pb2 pb2Var = (pb2) obj2;
                boolean z4 = pb2Var.s;
                if (pb2Var.getParentActivity() != null) {
                    cc9 adapter2 = pb2Var.b.getAdapter();
                    ob2 ob2Var = pb2Var.e;
                    if (adapter2 == ob2Var) {
                        chat = (TLRPC.Chat) ob2Var.d.get(i);
                    } else {
                        int i13 = pb2Var.H;
                        if (i >= i13 && i < pb2Var.I) {
                            chat = (TLRPC.Chat) pb2Var.w.get(i - i13);
                        } else {
                            chat = null;
                        }
                    }
                    if (chat != null) {
                        if (z4 && pb2Var.h.linked_chat_id == 0) {
                            pb2Var.f0(chat, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", chat.id);
                        pb2Var.presentFragment(new ov1(bundle));
                        return;
                    } else if (i == pb2Var.G) {
                        if (z4 && pb2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{pb2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat2 = pb2Var.f;
                            if (chat2 != null) {
                                bundle2.putString("title", ue6.a0("GroupCreateDiscussionDefaultName", null, 2131749200, chat2.title));
                            }
                            xf5 xf5Var = new xf5(bundle2);
                            xf5Var.Z = new gb2(pb2Var);
                            pb2Var.presentFragment(xf5Var);
                            return;
                        } else if (!pb2Var.w.isEmpty()) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) pb2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pb2Var.getParentActivity());
                            if (z4) {
                                M0 = ue6.M0(2131751328, null);
                                a0 = ue6.a0("DiscussionUnlinkChannelAlert", null, 2131751329, chat3.title);
                            } else {
                                M0 = ue6.M0(2131751330, null);
                                a0 = ue6.a0("DiscussionUnlinkGroupAlert", null, 2131751327, chat3.title);
                            }
                            alertDialog$Builder.a.S = M0;
                            alertDialog$Builder.a.U = gl.T2(a0);
                            alertDialog$Builder.j(ue6.M0(2131751331, null), new fe1(pb2Var, (byte) 23));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            hd hdVar = alertDialog$Builder.a;
                            pb2Var.showDialog(hdVar);
                            TextView textView2 = (TextView) hdVar.c(-1);
                            if (textView2 != null) {
                                cub.X(textView2, etb.q7, null);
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
                he2 he2Var = (he2) obj2;
                ArrayList arrayList3 = he2Var.n;
                if (i > 2) {
                    hb0 hb0Var = (hb0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = he2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = he2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (!contains) {
                        arrayList4.add(str);
                    } else {
                        arrayList4.remove(str);
                        if (he2Var.d.isEmpty()) {
                            ge2 ge2Var = he2Var.h;
                            if (ge2Var != null) {
                                ge2Var.q(2, arrayList3.size() + 1);
                            }
                            he2Var.a0(2, true);
                        }
                    }
                    Switch r0 = hb0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    qh2 qh2Var = hb0Var.d;
                    if (qh2Var != null) {
                        qh2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                rf2 rf2Var = (rf2) obj2;
                ub9 ub9Var = rf2Var.r1;
                pf2 pf2Var = rf2Var.m1;
                if (pf2Var.d.get(i) != rf2Var.B1 && rf2Var.G1 == null) {
                    rf2Var.B1 = (qf2) pf2Var.d.get(i);
                    rf2Var.H0();
                    pf2Var.E(i);
                    rf2Var.b.postDelayed(new qf0(rf2Var, i, (byte) 2), 100L);
                    while (i6 < ub9Var.getChildCount()) {
                        ewb ewbVar = (ewb) ub9Var.getChildAt(i6);
                        if (ewbVar != view && (pbbVar = ewbVar.K) != null) {
                            gl.r(pbbVar);
                            ewbVar.K.run();
                        }
                        i6++;
                    }
                    if (!((qf2) pf2Var.d.get(i)).a.a) {
                        ((ewb) view).e();
                    }
                    rf2Var.P0(true);
                    return;
                }
                return;
            case 13:
                gh2 gh2Var = (gh2) obj2;
                hdc G = gh2Var.V1.G(i - 1);
                if (G != null) {
                    g51 g51Var = gh2Var.Q1;
                    if (!g51Var.h(G)) {
                        int i14 = G.d;
                        if (i14 == -1) {
                            gh2Var.W1 = true;
                            g51Var.h = true;
                            gh2Var.V1.O(true);
                            gh2Var.T0(true);
                            return;
                        }
                        int i15 = gh2.b2;
                        if (i14 == -2) {
                            gh2Var.W1 = false;
                            g51Var.h = false;
                            gh2Var.V1.O(true);
                            gh2Var.T0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                vhc vhcVar2 = ((hm2) obj2).c;
                if (vhcVar2 != null) {
                    vhcVar2.a((dm2) dm2.a().get(i));
                    return;
                }
                return;
            case 15:
                mo2 mo2Var = (mo2) obj2;
                int i16 = mo2Var.O1.G(i - 1).d;
                if (i16 == 151) {
                    mo2Var.U0(false);
                    return;
                } else if (i16 == 150) {
                    mo2Var.U0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                rx2 rx2Var = (rx2) obj2;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((ux2) view).d;
                vx2 vx2Var = rx2Var.a;
                k63 reactionsWindow = vx2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    z9b.c(null, vx2Var.c0, vx2Var.z.getContext(), new o92(rx2Var, (byte) 12));
                    return;
                }
                tx2 tx2Var = vx2Var.l;
                if (tx2Var != null) {
                    tx2Var.s(stickerSetCovered2.set, TextUtils.join("", vx2Var.o));
                }
                vx2Var.d();
                return;
            case 17:
                oz2 oz2Var = (oz2) obj2;
                if (oz2Var.f && oz2Var.e) {
                    h42 h42Var = oz2Var.d;
                    ArrayList arrayList5 = h42Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (kz2) h42Var.e.get(i);
                    }
                } else {
                    int S2 = oz2Var.c.S(i);
                    int Q2 = oz2Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = oz2Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    oz2Var.finishFragment();
                    if (O != null && (nz2Var = oz2Var.r) != null) {
                        nz2Var.l(O);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                l23 l23Var = (l23) obj2;
                ub9 ub9Var2 = l23Var.j1;
                if (i > 3) {
                    l23Var.U1 = (TLRPC.Peer) l23Var.P1.get(i - 4);
                    if (view instanceof ag5) {
                        ((ag5) view).c(true, true);
                    }
                    for (int i17 = 0; i17 < ub9Var2.getChildCount(); i17++) {
                        View childAt = ub9Var2.getChildAt(i17);
                        if (childAt != view && (childAt instanceof ag5)) {
                            ((ag5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 19:
                da3 da3Var = (da3) obj2;
                ArrayList arrayList6 = da3Var.k3;
                ga3 ga3Var = da3Var.w3;
                if ((view instanceof w93) && i >= 0 && i < arrayList6.size()) {
                    y93 y93Var = (y93) arrayList6.get(i);
                    if (y93Var != null) {
                        int i18 = y93Var.h;
                        if (i18 >= 0) {
                            da3Var.q3[i18] = !zArr[i18];
                            da3Var.J1(true);
                            return;
                        } else if (i18 == -2) {
                            ga3Var.presentFragment(new DataAutoDownloadActivity(da3Var.g3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof xpb) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ga3Var.getParentActivity());
                    alertDialog$Builder2.a.S = ue6.M0(2131745803, null);
                    alertDialog$Builder2.a.U = ue6.M0(2131745804, null);
                    alertDialog$Builder2.j(ue6.M0(2131745832, null), new z93(da3Var));
                    alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    ga3Var.showDialog(hdVar2);
                    TextView textView3 = (TextView) hdVar2.c(-1);
                    if (textView3 != null) {
                        cub.X(textView3, etb.q7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                ((nj3) obj2).i((th3) view, false);
                return;
            case 21:
                xm3 xm3Var = (xm3) obj2;
                if (view instanceof ej5) {
                    ej5 ej5Var = (ej5) view;
                    if (ej5Var.F) {
                        hk3 hk3Var = xm3Var.V;
                        if (hk3Var != null) {
                            hk3Var.a.i5(ej5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                hk3 hk3Var2 = xm3Var.V;
                if (hk3Var2 != null) {
                    yk3 yk3Var = hk3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (yk3Var.n2) {
                        if (yk3Var.H5(longValue2)) {
                            if (!yk3Var.K2.isEmpty()) {
                                yk3Var.m3(longValue2, yk3Var.A2(longValue2, null));
                                yk3Var.y5();
                                aVar = ((e) yk3Var).actionBar;
                                aVar.r(true);
                                return;
                            }
                            yk3Var.k3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (bh3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    yk3Var.f3();
                    if (gl.P1() && yk3Var.f0 != null) {
                        int i19 = 0;
                        while (true) {
                            xk3[] xk3VarArr = yk3Var.f0;
                            if (i19 < xk3VarArr.length) {
                                dj3 dj3Var = xk3VarArr[i19].d;
                                yk3Var.r2.a = longValue2;
                                dj3Var.s = longValue2;
                                i19++;
                            } else {
                                int i20 = fg7.s5;
                                yk3Var.G5(512, true);
                            }
                        }
                    }
                    if (yk3Var.p2 != null) {
                        if (yk3Var.getMessagesController().C(bundle3, yk3Var, null, null)) {
                            yk3Var.getNotificationCenter().k(4, new Object[0]);
                            yk3Var.presentFragment(new ov1(bundle3));
                            return;
                        }
                        return;
                    } else if (yk3Var.getMessagesController().C(bundle3, yk3Var, null, null)) {
                        yk3Var.presentFragment(new ov1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 22:
                rx3 rx3Var = (rx3) obj2;
                iy3 iy3Var = rx3Var.r;
                Object E = rx3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                rhc rhcVar = iy3Var.u1;
                if (rhcVar != null) {
                    rhcVar.g(botInlineResult, document, Boolean.TRUE);
                }
                iy3Var.dismiss();
                return;
            case 23:
                xx3 xx3Var = (xx3) obj2;
                iy3 iy3Var2 = xx3Var.s;
                wx3 wx3Var = xx3Var.c;
                if (i >= 0) {
                    xx3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList7 = wx3Var.s;
                        ArrayList arrayList8 = wx3Var.w;
                        if (i < arrayList7.size()) {
                            document2 = (TLRPC.Document) wx3Var.s.get(i);
                        }
                        if (document2 == iy3Var2.k1) {
                            l41 l41Var = iy3Var2.v1;
                            if (l41Var != null) {
                                l41Var.run();
                            }
                            iy3Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList8.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList8.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof mx3) && (vlVar = ((mx3) view).d) != null) {
                            document2 = vlVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = vl.e(iy3Var2.a, longValue);
                        }
                        if (document2 != null) {
                            rhc rhcVar2 = iy3Var2.u1;
                            if (rhcVar2 != null) {
                                rhcVar2.g(wx3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            iy3Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 24:
                w34 w34Var = ((g24) obj2).G;
                int i21 = w34Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = w34Var.Z1;
                    ArrayList arrayList10 = nv6.d0(i21).t0[1];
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
                    nv6.d0(i21).f1(true, true);
                    Context context2 = w34Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = w34Var.a2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    tz3 tz3Var = new tz3(eVar2, context2, resourceProvider, arrayList9);
                    if (i5 >= 0) {
                        tz3Var.E1 = i5;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(tz3Var);
                        return;
                    } else {
                        tz3Var.show();
                        return;
                    }
                }
                return;
            case 25:
                w34 w34Var2 = ((o34) obj2).w;
                w34Var2.u1.g(new ibc(w34Var2.getContext(), new r14(w34Var2), w34Var2.y1, w34Var2.z1, w34Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), w34Var2.a2));
                return;
            case 26:
                ((hg4) obj2).f0(i, view);
                return;
            case 27:
                lh4 lh4Var = (lh4) obj2;
                if (lh4Var.getParentActivity() != null && (bh4Var = (bh4) lh4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = bh4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        return;
                    }
                    int i22 = bh4Var.a;
                    if (i22 == 1) {
                        agc agcVar = (agc) view;
                        lh4Var.B0(bh4Var, agcVar.getName(), agcVar.getCurrentObject(), bh4Var.g);
                        return;
                    } else if (i22 == 7) {
                        h14 h14Var = new h14(lh4Var, bh4Var, (byte) 25);
                        if (lh4Var.c.x.f) {
                            lh4Var.y0(h14Var, false);
                            return;
                        } else {
                            h14Var.run();
                            return;
                        }
                    } else if (i22 == 8 || (i22 == 4 && bh4Var.k == 2131232038)) {
                        lf7 lf7Var = lh4Var.r;
                        jx0 jx0Var = jx0.APP_ERROR;
                        if (lh4Var.s && lh4Var.c.x.f) {
                            float f = -lh4Var.R;
                            lh4Var.R = f;
                            gl.B3(f, view, null);
                            jx0Var.a();
                            lh4Var.w = true;
                            kj5 kj5Var = lh4Var.S;
                            if ((kj5Var == null || !kj5Var.W) && (lh4Var.fragmentView instanceof FrameLayout)) {
                                kj5 kj5Var2 = new kj5(lh4Var.getParentActivity(), 1);
                                kj5Var2.q(true);
                                kj5Var2.d = 2300L;
                                kj5Var2.U = true;
                                kj5Var2.e = true;
                                kj5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                kj5Var2.v0 = -gl.M(10.0f);
                                lh4Var.S = kj5Var2;
                                kj5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                                kj5Var2.l(lh4Var.getBaseSimpleGlass().c);
                                kj5Var2.u(ue6.M0(2131750732, null));
                                kj5Var2.r0 = new tg(kj5Var2, (byte) 2);
                                ((FrameLayout) lh4Var.fragmentView).addView(kj5Var2, vxe.e(-1, 150, 55));
                                kj5Var2.y(lh4Var.c, true);
                                return;
                            }
                            return;
                        }
                        if (!TextUtils.isEmpty(lh4Var.x) || !TextUtils.isEmpty(lf7Var.b)) {
                            int i23 = lh4Var.E;
                            int i24 = fg7.s5;
                            if ((i23 & (-1537)) == 0 && lh4Var.H.isEmpty() && !lh4Var.G.isEmpty()) {
                                lh4Var.y0(new mg4(lh4Var, (byte) 1), false);
                                return;
                            }
                        }
                        float f2 = -lh4Var.R;
                        lh4Var.R = f2;
                        gl.B3(f2, view, null);
                        jx0Var.a();
                        if (TextUtils.isEmpty(lh4Var.x) && TextUtils.isEmpty(lf7Var.b)) {
                            b0 = p31.b0(lh4Var);
                            i3 = 2131750719;
                        } else {
                            int i25 = lh4Var.E;
                            int i26 = fg7.s5;
                            if ((i25 & (-1537)) != 0) {
                                if (!lh4Var.H.isEmpty()) {
                                    b0 = p31.b0(lh4Var);
                                    i3 = 2131750716;
                                } else {
                                    b0 = p31.b0(lh4Var);
                                    i3 = 2131750717;
                                }
                            } else if (lh4Var.G.isEmpty()) {
                                b0 = p31.b0(lh4Var);
                                i3 = 2131750720;
                            } else {
                                b0 = p31.b0(lh4Var);
                                i3 = 2131750718;
                            }
                        }
                        psb.y(null, i3, b0, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                xg4 xg4Var = (xg4) obj2;
                ArrayList arrayList11 = xg4Var.V1;
                int i27 = i - 1;
                if (i27 >= 0 && i27 < arrayList11.size()) {
                    bh4 bh4Var2 = (bh4) arrayList11.get(i27);
                    int i28 = bh4Var2.a;
                    if (i28 == 7) {
                        xg4Var.dismiss();
                        xg4Var.n1.presentFragment(new hg4(xg4Var.P1, bh4Var2.m));
                        return;
                    } else if (i28 == 8) {
                        xg4Var.T0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
