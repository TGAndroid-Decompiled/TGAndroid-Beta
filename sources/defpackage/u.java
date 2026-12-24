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
public final class u implements ph9 {
    public final byte a;
    public final Object b;

    public u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        yi4 yi4Var = (yi4) this.b;
        ArrayList arrayList = yi4Var.V1;
        int i2 = i - 1;
        if (i2 >= 0 && i2 < arrayList.size()) {
            cj4 cj4Var = (cj4) arrayList.get(i2);
            int i3 = cj4Var.a;
            if (i3 == 7) {
                yi4Var.dismiss();
                yi4Var.n1.presentFragment(new hi4(yi4Var.P1, cj4Var.m));
            } else if (i3 == 8) {
                yi4Var.U0();
            }
        }
    }

    @Override
    public final void e(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        sc0 sc0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        eyb eybVar;
        x03 x03Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        qm qmVar;
        k0c resourceProvider;
        TLRPC.StickerSet stickerSet2;
        cj4 cj4Var;
        j41 b0;
        int i2;
        int i3 = 3;
        int i4 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r7 = null;
        r7 = null;
        u03 O = null;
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
                        ((kxb) view).setChecked(z);
                        btVar.c = true;
                        return;
                    } else if (b == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = btVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((kxb) view).setChecked(z2);
                        btVar.c = true;
                        return;
                    } else if (b == 7) {
                        if (!btVar.getUserConfig().p() && !btVar.getMessagesController().n4.a1.f && !btVar.d.archive_and_mute_new_noncontact_peers) {
                            t31 t31Var = new t31(btVar.getParentActivity(), btVar.getResourceProvider());
                            t31Var.b.setText(bm.R2(wi6.M0(2131743343, null), p0c.pj, 0, new c1(btVar, (byte) 19), null));
                            t31Var.b.setSingleLine(false);
                            t31Var.b.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
                            t31Var.a.setImageResource(2131232376);
                            b41.g(btVar, t31Var, 3500).j();
                            int i6 = -btVar.e;
                            btVar.e = i6;
                            bm.E3(i6, view, null);
                            cy0.APP_ERROR.a();
                            return;
                        }
                        TLRPC.GlobalPrivacySettings globalPrivacySettings3 = btVar.d;
                        boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                        globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                        ((kxb) view).setChecked(z3);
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
                    ngb ngbVar = new ngb(gtVar.getParentActivity(), gtVar, inputStickerSet, null, null, null);
                    ngbVar.S1 = new et(gtVar, view, stickerSetCovered);
                    gtVar.showDialog(ngbVar);
                    return;
                }
                return;
            case 5:
                f0a f0aVar = (f0a) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(f0aVar.getParentActivity());
                    alertDialog$Builder.a.S = wi6.M0(2131753907, null);
                    alertDialog$Builder.e(new CharSequence[]{wi6.M0(2131753906, null), wi6.M0(2131753905, null)}, new y30(f0aVar, (byte) 0));
                    f0aVar.showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            case 6:
                tc0 tc0Var = (tc0) this.b;
                js jsVar = tc0Var.i3;
                xc0 xc0Var = tc0Var.k3;
                if (view instanceof uc0) {
                    uc0 uc0Var = (uc0) view;
                    if (!uc0Var.d) {
                        sc0 sc0Var2 = uc0Var.a;
                        tc0Var.h3 = sc0Var2.a;
                        xc0Var.a.b(sc0Var2, false);
                        if (jsVar != null) {
                            jsVar.f();
                        }
                        xc0Var.u0();
                        return;
                    }
                }
                if (tc0Var.h3 != 1 && (sc0Var = tc0Var.j3) != null) {
                    tc0Var.h3 = 1;
                    xc0Var.a.b(sc0Var, true);
                    if (jsVar != null) {
                        jsVar.f();
                    }
                    xc0Var.u0();
                    return;
                } else if (xc0Var.R == null) {
                    if (!xc0Var.a.w) {
                        xc0Var.n0(true, true, true);
                    }
                    sc0 sc0Var3 = xc0Var.a.h;
                    boolean[] zArr2 = {false};
                    bm.Y2(xc0Var.getParentActivity(), xc0Var.getClassGuid());
                    kc0 kc0Var = new kc0(xc0Var, xc0Var.getParentActivity());
                    xc0Var.R = kc0Var;
                    kc0Var.F();
                    xc0Var.R.J0 = false;
                    xc0Var.h = true;
                    xc0Var.e.setBackground(new BitmapDrawable(xc0Var.getParentActivity().getResources(), bm.l2(12.0f, 10, xc0Var.fragmentView)));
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
                    frameLayout.setBackground(g0c.f(p0c.xi, 8.0f));
                    TextView textView = new TextView(xc0Var.getParentActivity());
                    xu2.p(14.0f, 1, 2131745122, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(bm.o());
                    r1c.X(textView, p0c.Bi, null);
                    frameLayout.addView(textView, n6f.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, n6f.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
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
                ls0 ls0Var = (ls0) this.b;
                lra lraVar = ls0Var.G;
                e eVar = lraVar.a;
                if (view instanceof nua) {
                    fc7 messageObject = ((nua) view).getMessageObject();
                    if (lraVar.I.o1) {
                        if (lraVar.c(messageObject)) {
                            lraVar.g(messageObject);
                            return;
                        } else {
                            lraVar.e(messageObject);
                            return;
                        }
                    }
                    qob orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = ls0Var.getContext();
                    int i1 = messageObject.i1();
                    lhb lhbVar = ls0Var.a;
                    gib a = gib.a(ls0Var.c);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i5 = bm.M(68.0f);
                    }
                    a.s += i5;
                    orCreateStoryViewer.G(context, i1, lhbVar, a);
                    return;
                }
                return;
            case 8:
                dj1 dj1Var = (dj1) this.b;
                ArrayList arrayList = dj1Var.c;
                f1c f1cVar = dj1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    ug2 ug2Var = (ug2) arrayList.get(i);
                    dj1Var.a(ug2Var.a(), true);
                    if (view.getLeft() < bm.M(24.0f) + f1cVar.getPaddingLeft()) {
                        f1cVar.C0(-((bm.M(48.0f) + f1cVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (f1cVar.getMeasuredWidth() - f1cVar.getPaddingRight()) - bm.M(24.0f)) {
                        f1cVar.C0(nu9.f(48.0f, f1cVar.getMeasuredWidth() - f1cVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    cqc cqcVar = dj1Var.r;
                    if (cqcVar != null) {
                        cqcVar.a(ug2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 9:
                v82 v82Var = (v82) this.b;
                s82 s82Var = v82Var.O;
                u22 u22Var = v82Var.d;
                gi9 adapter = v82Var.L.getAdapter();
                t82 t82Var = v82Var.P;
                if (adapter == t82Var) {
                    ArrayList arrayList2 = t82Var.d;
                    int i11 = i - 1;
                    if (i11 >= 0 && i11 < arrayList2.size()) {
                        obj = arrayList2.get(i11);
                    }
                } else {
                    int S = s82Var.S(i);
                    int Q = s82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = s82Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof ac9) {
                    if (!znc.h(u22Var.N2).p()) {
                        if (u22Var.k1 != null) {
                            new lv8(u22Var.k1, v82Var.getContext(), u22Var.N2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    ac9 ac9Var = (ac9) obj;
                    dk.X(u22Var.N2, u22Var.j0(), ac9Var.a(), new nx1(v82Var, ac9Var, (byte) 6));
                    return;
                }
                return;
            case 10:
                oc2 oc2Var = (oc2) this.b;
                boolean z4 = oc2Var.s;
                if (oc2Var.getParentActivity() != null) {
                    gi9 adapter2 = oc2Var.b.getAdapter();
                    nc2 nc2Var = oc2Var.e;
                    if (adapter2 == nc2Var) {
                        chat = (TLRPC.Chat) nc2Var.d.get(i);
                    } else {
                        int i12 = oc2Var.H;
                        if (i >= i12 && i < oc2Var.I) {
                            chat = (TLRPC.Chat) oc2Var.w.get(i - i12);
                        } else {
                            chat = null;
                        }
                    }
                    if (chat != null) {
                        if (z4 && oc2Var.h.linked_chat_id == 0) {
                            oc2Var.f0(chat, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", chat.id);
                        oc2Var.presentFragment(new zv1(bundle));
                        return;
                    } else if (i == oc2Var.G) {
                        if (z4 && oc2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{oc2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat2 = oc2Var.f;
                            if (chat2 != null) {
                                bundle2.putString("title", wi6.a0("GroupCreateDiscussionDefaultName", null, 2131749126, chat2.title));
                            }
                            uj5 uj5Var = new uj5(bundle2);
                            uj5Var.X = new fc2(oc2Var);
                            oc2Var.presentFragment(uj5Var);
                            return;
                        } else if (!oc2Var.w.isEmpty()) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) oc2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(oc2Var.getParentActivity());
                            if (z4) {
                                M0 = wi6.M0(2131751327, null);
                                a0 = wi6.a0("DiscussionUnlinkChannelAlert", null, 2131751328, chat3.title);
                            } else {
                                M0 = wi6.M0(2131751329, null);
                                a0 = wi6.a0("DiscussionUnlinkGroupAlert", null, 2131751326, chat3.title);
                            }
                            alertDialog$Builder2.a.S = M0;
                            alertDialog$Builder2.a.U = bm.W2(a0);
                            alertDialog$Builder2.j(wi6.M0(2131751330, null), new bf1(oc2Var, (byte) 23));
                            alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                            de deVar = alertDialog$Builder2.a;
                            oc2Var.showDialog(deVar);
                            TextView textView2 = (TextView) deVar.d(-1);
                            if (textView2 != null) {
                                r1c.X(textView2, p0c.k7, null);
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
                            lf2Var.a0(2, true);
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
                bi9 bi9Var = vg2Var.r1;
                tg2 tg2Var = vg2Var.m1;
                if (tg2Var.d.get(i) != vg2Var.B1 && vg2Var.G1 == null) {
                    vg2Var.B1 = (ug2) tg2Var.d.get(i);
                    vg2Var.I0();
                    tg2Var.E(i);
                    vg2Var.b.postDelayed(new pg0(vg2Var, i, (byte) 2), 100L);
                    while (i5 < bi9Var.getChildCount()) {
                        v3c v3cVar = (v3c) bi9Var.getChildAt(i5);
                        if (v3cVar != view && (eybVar = v3cVar.K) != null) {
                            bm.r(eybVar);
                            v3cVar.K.run();
                        }
                        i5++;
                    }
                    if (!((ug2) tg2Var.d.get(i)).a.a) {
                        ((v3c) view).e();
                    }
                    vg2Var.Q0(true);
                    return;
                }
                return;
            case 13:
                ni2 ni2Var = (ni2) this.b;
                ykc G = ni2Var.V1.G(i - 1);
                if (G != null) {
                    a61 a61Var = ni2Var.Q1;
                    if (!a61Var.h(G)) {
                        int i13 = G.d;
                        if (i13 == -1) {
                            ni2Var.W1 = true;
                            a61Var.h = true;
                            ni2Var.V1.O(true);
                            ni2Var.U0(true);
                            return;
                        }
                        int i14 = ni2.b2;
                        if (i13 == -2) {
                            ni2Var.W1 = false;
                            a61Var.h = false;
                            ni2Var.V1.O(true);
                            ni2Var.U0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                cqc cqcVar2 = ((on2) this.b).c;
                if (cqcVar2 != null) {
                    cqcVar2.a((kn2) kn2.a().get(i));
                    return;
                }
                return;
            case 15:
                tp2 tp2Var = (tp2) this.b;
                int i15 = tp2Var.O1.G(i - 1).d;
                if (i15 == 151) {
                    tp2Var.V0(false);
                    return;
                } else if (i15 == 150) {
                    tp2Var.V0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                bz2 bz2Var = (bz2) this.b;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((ez2) view).d;
                fz2 fz2Var = bz2Var.a;
                u73 reactionsWindow = fz2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    sgb.c(null, fz2Var.c0, fz2Var.z.getContext(), new ka2(bz2Var, (byte) 12));
                    return;
                }
                dz2 dz2Var = fz2Var.l;
                if (dz2Var != null) {
                    dz2Var.t(stickerSetCovered2.set, TextUtils.join("", fz2Var.o));
                }
                fz2Var.d();
                return;
            case 17:
                y03 y03Var = (y03) this.b;
                if (y03Var.f && y03Var.e) {
                    t42 t42Var = y03Var.d;
                    ArrayList arrayList5 = t42Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (u03) t42Var.e.get(i);
                    }
                } else {
                    int S2 = y03Var.c.S(i);
                    int Q2 = y03Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = y03Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    y03Var.finishFragment();
                    if (O != null && (x03Var = y03Var.r) != null) {
                        x03Var.t(O);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                w33 w33Var = (w33) this.b;
                bi9 bi9Var2 = w33Var.j1;
                if (i > 3) {
                    w33Var.U1 = (TLRPC.Peer) w33Var.P1.get(i - 4);
                    if (view instanceof xj5) {
                        ((xj5) view).c(true, true);
                    }
                    for (int i16 = 0; i16 < bi9Var2.getChildCount(); i16++) {
                        View childAt = bi9Var2.getChildAt(i16);
                        if (childAt != view && (childAt instanceof xj5)) {
                            ((xj5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 19:
                nb3 nb3Var = (nb3) this.b;
                ArrayList arrayList6 = nb3Var.k3;
                qb3 qb3Var = nb3Var.w3;
                if ((view instanceof gb3) && i >= 0 && i < arrayList6.size()) {
                    ib3 ib3Var = (ib3) arrayList6.get(i);
                    if (ib3Var != null) {
                        int i17 = ib3Var.h;
                        if (i17 >= 0) {
                            nb3Var.q3[i17] = !zArr[i17];
                            nb3Var.L1(true);
                            return;
                        } else if (i17 == -2) {
                            qb3Var.presentFragment(new DataAutoDownloadActivity(nb3Var.g3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof gxb) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(qb3Var.getParentActivity());
                    alertDialog$Builder3.a.S = wi6.M0(2131745678, null);
                    alertDialog$Builder3.a.U = wi6.M0(2131745679, null);
                    alertDialog$Builder3.j(wi6.M0(2131745707, null), new jb3(nb3Var));
                    alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
                    de deVar2 = alertDialog$Builder3.a;
                    qb3Var.showDialog(deVar2);
                    TextView textView3 = (TextView) deVar2.d(-1);
                    if (textView3 != null) {
                        r1c.X(textView3, p0c.k7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                ((cl3) this.b).i((jj3) view, false);
                return;
            case 21:
                mo3 mo3Var = (mo3) this.b;
                if (view instanceof cn5) {
                    cn5 cn5Var = (cn5) view;
                    if (cn5Var.F) {
                        wl3 wl3Var = mo3Var.V;
                        if (wl3Var != null) {
                            wl3Var.a.j5(cn5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                wl3 wl3Var2 = mo3Var.V;
                if (wl3Var2 != null) {
                    om3 om3Var = wl3Var2.a;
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
                    if (qi3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    om3Var.f3();
                    if (bm.S1() && om3Var.f0 != null) {
                        int i18 = 0;
                        while (true) {
                            nm3[] nm3VarArr = om3Var.f0;
                            if (i18 < nm3VarArr.length) {
                                sk3 sk3Var = nm3VarArr[i18].d;
                                om3Var.r2.a = longValue2;
                                sk3Var.s = longValue2;
                                i18++;
                            } else {
                                int i19 = pk7.w5;
                                om3Var.H5(512, true);
                            }
                        }
                    }
                    if (om3Var.p2 != null) {
                        if (om3Var.getMessagesController().C(bundle3, om3Var, null, null)) {
                            om3Var.getNotificationCenter().k(4, new Object[0]);
                            om3Var.presentFragment(new zv1(bundle3));
                            return;
                        }
                        return;
                    } else if (om3Var.getMessagesController().C(bundle3, om3Var, null, null)) {
                        om3Var.presentFragment(new zv1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 22:
                jz3 jz3Var = (jz3) this.b;
                b04 b04Var = jz3Var.r;
                Object E = jz3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                ypc ypcVar = b04Var.u1;
                if (ypcVar != null) {
                    ypcVar.g(botInlineResult, document, Boolean.TRUE);
                }
                b04Var.dismiss();
                return;
            case 23:
                qz3 qz3Var = (qz3) this.b;
                b04 b04Var2 = qz3Var.s;
                pz3 pz3Var = qz3Var.c;
                if (i >= 0) {
                    qz3Var.d.getClass();
                    if (RecyclerView.X(view).f != 4) {
                        ArrayList arrayList7 = pz3Var.s;
                        ArrayList arrayList8 = pz3Var.w;
                        if (i < arrayList7.size()) {
                            document2 = (TLRPC.Document) pz3Var.s.get(i);
                        }
                        if (document2 == b04Var2.k1) {
                            f51 f51Var = b04Var2.v1;
                            if (f51Var != null) {
                                f51Var.run();
                            }
                            b04Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList8.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList8.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof ez3) && (qmVar = ((ez3) view).d) != null) {
                            document2 = qmVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = qm.e(b04Var2.a, longValue);
                        }
                        if (document2 != null) {
                            ypc ypcVar2 = b04Var2.u1;
                            if (ypcVar2 != null) {
                                ypcVar2.g(pz3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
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
                n54 n54Var = ((y34) this.b).G;
                int i20 = n54Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = n54Var.Z1;
                    ArrayList arrayList10 = uz6.e0(i20).t0[1];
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
                    uz6.e0(i20).g1(true, true);
                    Context context2 = n54Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = n54Var.a2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    l14 l14Var = new l14(eVar2, context2, resourceProvider, arrayList9);
                    if (i4 >= 0) {
                        l14Var.E1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(l14Var);
                        return;
                    } else {
                        l14Var.show();
                        return;
                    }
                }
                return;
            case 25:
                n54 n54Var2 = ((f54) this.b).w;
                n54Var2.u1.g(new djc(n54Var2.getContext(), new j34(n54Var2), n54Var2.y1, n54Var2.z1, n54Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), n54Var2.a2));
                return;
            case 26:
                ((hi4) this.b).f0(i, view);
                return;
            case 27:
                kj4 kj4Var = (kj4) this.b;
                if (kj4Var.getParentActivity() != null && (cj4Var = (cj4) kj4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = cj4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        return;
                    }
                    int i21 = cj4Var.a;
                    if (i21 == 1) {
                        wnc wncVar = (wnc) view;
                        kj4Var.C0(cj4Var, wncVar.getName(), wncVar.getCurrentObject(), cj4Var.g);
                        return;
                    } else if (i21 == 7) {
                        z24 z24Var = new z24(kj4Var, cj4Var, (byte) 26);
                        if (kj4Var.c.x.f) {
                            kj4Var.z0(z24Var, false);
                            return;
                        } else {
                            z24Var.run();
                            return;
                        }
                    } else if (i21 == 8 || (i21 == 4 && cj4Var.k == 2131232044)) {
                        vj7 vj7Var = kj4Var.r;
                        cy0 cy0Var = cy0.APP_ERROR;
                        if (kj4Var.s && kj4Var.c.x.f) {
                            float f = -kj4Var.R;
                            kj4Var.R = f;
                            bm.E3(f, view, null);
                            cy0Var.a();
                            kj4Var.w = true;
                            in5 in5Var = kj4Var.S;
                            if ((in5Var == null || !in5Var.W) && (kj4Var.fragmentView instanceof FrameLayout)) {
                                in5 in5Var2 = new in5(kj4Var.getParentActivity(), 1);
                                in5Var2.q(true);
                                in5Var2.d = 2300L;
                                in5Var2.U = true;
                                in5Var2.e = true;
                                in5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                in5Var2.v0 = -bm.M(10.0f);
                                kj4Var.S = in5Var2;
                                in5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                                in5Var2.l(kj4Var.getBaseSimpleGlass().c);
                                in5Var2.u(wi6.M0(2131750731, null));
                                in5Var2.r0 = new oh(in5Var2, (byte) 2);
                                ((FrameLayout) kj4Var.fragmentView).addView(in5Var2, n6f.e(-1, 150, 55));
                                in5Var2.z(kj4Var.c, true);
                                return;
                            }
                            return;
                        }
                        if (!TextUtils.isEmpty(kj4Var.x) || !TextUtils.isEmpty(vj7Var.b)) {
                            int i22 = kj4Var.E;
                            int i23 = pk7.w5;
                            if ((i22 & (-1537)) == 0 && kj4Var.H.isEmpty() && !kj4Var.G.isEmpty()) {
                                kj4Var.z0(new mi4(kj4Var, (byte) 1), false);
                                return;
                            }
                        }
                        float f2 = -kj4Var.R;
                        kj4Var.R = f2;
                        bm.E3(f2, view, null);
                        cy0Var.a();
                        if (TextUtils.isEmpty(kj4Var.x) && TextUtils.isEmpty(vj7Var.b)) {
                            b0 = j41.b0(kj4Var);
                            i2 = 2131750718;
                        } else {
                            int i24 = kj4Var.E;
                            int i25 = pk7.w5;
                            if ((i24 & (-1537)) != 0) {
                                if (!kj4Var.H.isEmpty()) {
                                    b0 = j41.b0(kj4Var);
                                    i2 = 2131750715;
                                } else {
                                    b0 = j41.b0(kj4Var);
                                    i2 = 2131750716;
                                }
                            } else if (kj4Var.G.isEmpty()) {
                                b0 = j41.b0(kj4Var);
                                i2 = 2131750719;
                            } else {
                                b0 = j41.b0(kj4Var);
                                i2 = 2131750717;
                            }
                        }
                        m0c.x(null, i2, b0, null);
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
                vk4 vk4Var = (vk4) this.b;
                if (view instanceof jqa) {
                    vk4Var.e(i, view, ((jqa) view).getMessage(), 0);
                    return;
                } else if (view instanceof mqa) {
                    vk4Var.e(i, view, ((mqa) view).getMessage(), 0);
                    return;
                } else if (view instanceof fqa) {
                    vk4Var.e(i, view, ((fqa) view).getMessage(), 0);
                    return;
                } else if (view instanceof jz2) {
                    vk4Var.e(i, view, ((jz2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof ii3) {
                    vk4Var.e(i, view, ((ii3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
        }
    }
}
