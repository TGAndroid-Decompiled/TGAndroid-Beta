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
import org.telegram.ui.Components.q;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.ProfileActivity;
public final class t implements pm9 {
    public final byte a;
    public final Object b;

    public t(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        pm4 pm4Var = (pm4) this.b;
        ArrayList arrayList = pm4Var.Y1;
        int i2 = i - 1;
        if (i2 >= 0 && i2 < arrayList.size()) {
            tm4 tm4Var = (tm4) arrayList.get(i2);
            int i3 = tm4Var.a;
            if (i3 == 7) {
                pm4Var.dismiss();
                pm4Var.q1.presentFragment(new zl4(pm4Var.S1, tm4Var.m));
            } else if (i3 == 8) {
                pm4Var.T0();
            }
        }
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        dd0 dd0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        stb stbVar;
        f23 f23Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        rm rmVar;
        f6c resourceProvider;
        TLRPC.StickerSet stickerSet2;
        tm4 tm4Var;
        d51 b0;
        int i2;
        int i3 = 3;
        int i4 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r12 = null;
        r12 = null;
        c23 O = null;
        obj = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                ((a1) this.b).P2.G(i - 1);
                return;
            case 1:
                ((e0) this.b).a2.G(i - 1);
                return;
            case 2:
                ((fc) this.b).P0(i);
                return;
            case 3:
                ct ctVar = (ct) this.b;
                if (i >= 0 && i < ctVar.h.size()) {
                    byte b = ((at) ctVar.h.get(i)).d;
                    if (b == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = ctVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((f3c) view).setChecked(z);
                        ctVar.c = true;
                        return;
                    } else if (b == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = ctVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((f3c) view).setChecked(z2);
                        ctVar.c = true;
                        return;
                    } else if (b == 7) {
                        if (!ctVar.getUserConfig().p() && !ctVar.getMessagesController().q4.V0.f && !ctVar.d.archive_and_mute_new_noncontact_peers) {
                            o41 o41Var = new o41(ctVar.getParentActivity(), ctVar.getResourceProvider());
                            o41Var.b.setText(cm.Q2(on6.M0(2131743388, null), j6c.pj, 0, new b1(ctVar, (byte) 19), null));
                            o41Var.b.setSingleLine(false);
                            o41Var.b.setPadding(0, cm.M(4.0f), 0, cm.M(4.0f));
                            o41Var.a.setImageResource(2131232376);
                            w41.g(ctVar, o41Var, 3500).j();
                            int i6 = -ctVar.e;
                            ctVar.e = i6;
                            cm.D3(i6, view, null);
                            uy0.APP_ERROR.a();
                            return;
                        }
                        TLRPC.GlobalPrivacySettings globalPrivacySettings3 = ctVar.d;
                        boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                        globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                        ((f3c) view).setChecked(z3);
                        ctVar.c = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ht htVar = (ht) this.b;
                if (i >= htVar.y && i < htVar.H && htVar.getParentActivity() != null) {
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
                    lmb lmbVar = new lmb(htVar.getParentActivity(), htVar, inputStickerSet, null, null, null);
                    lmbVar.V1 = new ft(htVar, view, stickerSetCovered);
                    htVar.showDialog(lmbVar);
                    return;
                }
                return;
            case 5:
                s5a s5aVar = (s5a) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(s5aVar.getParentActivity());
                    alertDialog$Builder.a.V = on6.M0(2131753907, null);
                    alertDialog$Builder.e(new CharSequence[]{on6.M0(2131753906, null), on6.M0(2131753905, null)}, new i40(s5aVar, (byte) 0));
                    s5aVar.showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            case 6:
                ed0 ed0Var = (ed0) this.b;
                ks ksVar = ed0Var.m3;
                id0 id0Var = ed0Var.o3;
                if (view instanceof fd0) {
                    fd0 fd0Var = (fd0) view;
                    if (!fd0Var.d) {
                        dd0 dd0Var2 = fd0Var.a;
                        ed0Var.l3 = dd0Var2.a;
                        id0Var.a.b(dd0Var2, false);
                        if (ksVar != null) {
                            ksVar.f();
                        }
                        id0Var.B0();
                        return;
                    }
                }
                if (ed0Var.l3 != 1 && (dd0Var = ed0Var.n3) != null) {
                    ed0Var.l3 = 1;
                    id0Var.a.b(dd0Var, true);
                    if (ksVar != null) {
                        ksVar.f();
                    }
                    id0Var.B0();
                    return;
                } else if (id0Var.U == null) {
                    if (!id0Var.a.w) {
                        id0Var.u0(true, true, true);
                    }
                    dd0 dd0Var3 = id0Var.a.h;
                    boolean[] zArr2 = {false};
                    cm.X2(id0Var.getParentActivity(), id0Var.getClassGuid());
                    vc0 vc0Var = new vc0(id0Var, id0Var.getParentActivity());
                    id0Var.U = vc0Var;
                    vc0Var.D();
                    id0Var.U.M0 = false;
                    id0Var.h = true;
                    id0Var.e.setBackground(new BitmapDrawable(id0Var.getParentActivity().getResources(), cm.k2(12.0f, 10, id0Var.fragmentView)));
                    id0Var.h = false;
                    id0Var.e.setVisibility(0);
                    id0Var.e.setAlpha(0.0f);
                    id0Var.f = true;
                    id0Var.fragmentView.invalidate();
                    id0Var.e.animate().setListener(new wc0(id0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    id0Var.h0 = new Object();
                    q qVar = new q(id0Var.getParentActivity(), false, new tc0(id0Var, (byte) 2));
                    dd0 dd0Var4 = id0Var.a.h;
                    if (dd0Var4 != null) {
                        dd0 dd0Var5 = id0Var.h0;
                        int i7 = dd0Var4.f;
                        dd0Var5.f = i7;
                        qVar.e(i7, 3);
                        dd0 dd0Var6 = id0Var.h0;
                        int i8 = id0Var.a.h.e;
                        dd0Var6.e = i8;
                        qVar.e(i8, 2);
                        dd0 dd0Var7 = id0Var.h0;
                        int i9 = id0Var.a.h.d;
                        dd0Var7.d = i9;
                        qVar.e(i9, 1);
                        dd0 dd0Var8 = id0Var.h0;
                        int i10 = id0Var.a.h.c;
                        dd0Var8.c = i10;
                        qVar.e(i10, 0);
                    }
                    dd0 dd0Var9 = id0Var.h0;
                    if (dd0Var9.f != 0) {
                        i3 = 4;
                    } else if (dd0Var9.e == 0) {
                        if (dd0Var9.d != 0) {
                            i3 = 2;
                        } else {
                            i3 = 1;
                        }
                    }
                    qVar.f(-1, 4, i3, false);
                    id0Var.a.b(id0Var.h0, true);
                    id0Var.B0();
                    LinearLayout linearLayout = new LinearLayout(id0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, cm.M(8.0f), 0, 0);
                    linearLayout.addView(qVar);
                    FrameLayout frameLayout = new FrameLayout(id0Var.getParentActivity());
                    frameLayout.setBackground(b6c.f(j6c.xi, 8.0f));
                    TextView textView = new TextView(id0Var.getParentActivity());
                    xv2.q(14.0f, 1, 2131745136, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(cm.o());
                    m7c.X(textView, j6c.Bi, null);
                    frameLayout.addView(textView, zdf.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, zdf.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new s(id0Var, zArr2, (byte) 22));
                    vc0 vc0Var2 = id0Var.U;
                    vc0Var2.Q = linearLayout;
                    vc0Var2.R0 = true;
                    vc0Var2.q0 = false;
                    vc0Var2.show();
                    id0Var.isLightStatusBar();
                    return;
                } else {
                    return;
                }
            case 7:
                dt0 dt0Var = (dt0) this.b;
                lxa lxaVar = dt0Var.J;
                e eVar = lxaVar.a;
                if (view instanceof p0b) {
                    ug7 messageObject = ((p0b) view).getMessageObject();
                    if (lxaVar.L.p1) {
                        if (lxaVar.c(messageObject)) {
                            lxaVar.g(messageObject);
                            return;
                        } else {
                            lxaVar.e(messageObject);
                            return;
                        }
                    }
                    kub orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = dt0Var.getContext();
                    int f1 = messageObject.f1();
                    inb inbVar = dt0Var.a;
                    dob a = dob.a(dt0Var.c);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                        i5 = cm.M(68.0f);
                    }
                    a.s += i5;
                    orCreateStoryViewer.G(context, f1, inbVar, a);
                    return;
                }
                return;
            case 8:
                ak1 ak1Var = (ak1) this.b;
                ArrayList arrayList = ak1Var.c;
                a7c a7cVar = ak1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    xh2 xh2Var = (xh2) arrayList.get(i);
                    ak1Var.a(xh2Var.a(), true);
                    if (view.getLeft() < cm.M(24.0f) + a7cVar.getPaddingLeft()) {
                        a7cVar.C0(-((cm.M(48.0f) + a7cVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (a7cVar.getMeasuredWidth() - a7cVar.getPaddingRight()) - cm.M(24.0f)) {
                        a7cVar.C0(le9.g(48.0f, a7cVar.getMeasuredWidth() - a7cVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    yvc yvcVar = ak1Var.r;
                    if (yvcVar != null) {
                        yvcVar.a(xh2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 9:
                da2 da2Var = (da2) this.b;
                aa2 aa2Var = da2Var.R;
                d42 d42Var = da2Var.d;
                gn9 adapter = da2Var.O.getAdapter();
                ba2 ba2Var = da2Var.S;
                if (adapter == ba2Var) {
                    ArrayList arrayList2 = ba2Var.d;
                    int i11 = i - 1;
                    if (i11 >= 0 && i11 < arrayList2.size()) {
                        obj = arrayList2.get(i11);
                    }
                } else {
                    int S = aa2Var.S(i);
                    int Q = aa2Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = aa2Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof ah9) {
                    if (!ztc.h(d42Var.Q2).p()) {
                        if (d42Var.n1 != null) {
                            new m09(d42Var.n1, da2Var.getContext(), d42Var.Q2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    ah9 ah9Var = (ah9) obj;
                    ek.X(d42Var.Q2, d42Var.j0(), ah9Var.a(), new py1(da2Var, ah9Var, (byte) 6));
                    return;
                }
                return;
            case 10:
                sd2 sd2Var = (sd2) this.b;
                boolean z4 = sd2Var.s;
                if (sd2Var.getParentActivity() != null) {
                    gn9 adapter2 = sd2Var.b.getAdapter();
                    rd2 rd2Var = sd2Var.e;
                    if (adapter2 == rd2Var) {
                        chat = (TLRPC.Chat) rd2Var.d.get(i);
                    } else {
                        int i12 = sd2Var.K;
                        if (i >= i12 && i < sd2Var.L) {
                            chat = (TLRPC.Chat) sd2Var.w.get(i - i12);
                        } else {
                            chat = null;
                        }
                    }
                    if (chat != null) {
                        if (z4 && sd2Var.h.linked_chat_id == 0) {
                            sd2Var.m0(chat, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", chat.id);
                        sd2Var.presentFragment(new zw1(bundle));
                        return;
                    } else if (i == sd2Var.J) {
                        if (z4 && sd2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{sd2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat2 = sd2Var.f;
                            if (chat2 != null) {
                                bundle2.putString("title", on6.a0("GroupCreateDiscussionDefaultName", null, 2131749139, chat2.title));
                            }
                            co5 co5Var = new co5(bundle2);
                            co5Var.a0 = new jd2(sd2Var);
                            sd2Var.presentFragment(co5Var);
                            return;
                        } else if (!sd2Var.w.isEmpty()) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) sd2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sd2Var.getParentActivity());
                            if (z4) {
                                M0 = on6.M0(2131751330, null);
                                a0 = on6.a0("DiscussionUnlinkChannelAlert", null, 2131751331, chat3.title);
                            } else {
                                M0 = on6.M0(2131751332, null);
                                a0 = on6.a0("DiscussionUnlinkGroupAlert", null, 2131751329, chat3.title);
                            }
                            alertDialog$Builder2.a.V = M0;
                            alertDialog$Builder2.a.X = cm.V2(a0);
                            alertDialog$Builder2.j(on6.M0(2131751333, null), new wf1(sd2Var, (byte) 22));
                            alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                            ee eeVar = alertDialog$Builder2.a;
                            sd2Var.showDialog(eeVar);
                            TextView textView2 = (TextView) eeVar.d(-1);
                            if (textView2 != null) {
                                m7c.X(textView2, j6c.k7, null);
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
                ng2 ng2Var = (ng2) this.b;
                ArrayList arrayList3 = ng2Var.n;
                if (i > 2) {
                    rc0 rc0Var = (rc0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = ng2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = ng2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (!contains) {
                        arrayList4.add(str);
                    } else {
                        arrayList4.remove(str);
                        if (ng2Var.d.isEmpty()) {
                            mg2 mg2Var = ng2Var.h;
                            if (mg2Var != null) {
                                mg2Var.q(2, arrayList3.size() + 1);
                            }
                            ng2Var.h0(2, true);
                        }
                    }
                    Switch r0 = rc0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    ck2 ck2Var = rc0Var.d;
                    if (ck2Var != null) {
                        ck2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                yh2 yh2Var = (yh2) this.b;
                bn9 bn9Var = yh2Var.u1;
                wh2 wh2Var = yh2Var.p1;
                if (wh2Var.d.get(i) != yh2Var.E1 && yh2Var.J1 == null) {
                    yh2Var.E1 = (xh2) wh2Var.d.get(i);
                    yh2Var.H0();
                    wh2Var.E(i);
                    yh2Var.b.postDelayed(new ah0(yh2Var, i, (byte) 2), 100L);
                    while (i5 < bn9Var.getChildCount()) {
                        q9c q9cVar = (q9c) bn9Var.getChildAt(i5);
                        if (q9cVar != view && (stbVar = q9cVar.N) != null) {
                            cm.r(stbVar);
                            q9cVar.N.run();
                        }
                        i5++;
                    }
                    if (!((xh2) wh2Var.d.get(i)).a.a) {
                        ((q9c) view).e();
                    }
                    yh2Var.P0(true);
                    return;
                }
                return;
            case 13:
                qj2 qj2Var = (qj2) this.b;
                zqc G = qj2Var.Y1.G(i - 1);
                if (G != null) {
                    u61 u61Var = qj2Var.T1;
                    if (!u61Var.h(G)) {
                        int i13 = G.d;
                        if (i13 == -1) {
                            qj2Var.Z1 = true;
                            u61Var.h = true;
                            qj2Var.Y1.O(true);
                            qj2Var.T0(true);
                            return;
                        }
                        int i14 = qj2.e2;
                        if (i13 == -2) {
                            qj2Var.Z1 = false;
                            u61Var.h = false;
                            qj2Var.Y1.O(true);
                            qj2Var.T0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                yvc yvcVar2 = ((to2) this.b).c;
                if (yvcVar2 != null) {
                    yvcVar2.a((po2) po2.a().get(i));
                    return;
                }
                return;
            case 15:
                zq2 zq2Var = (zq2) this.b;
                int i15 = zq2Var.R1.G(i - 1).d;
                if (i15 == 151) {
                    zq2Var.U0(false);
                    return;
                } else if (i15 == 150) {
                    zq2Var.U0(true);
                    return;
                } else {
                    return;
                }
            case 16:
                j03 j03Var = (j03) this.b;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((m03) view).d;
                n03 n03Var = j03Var.a;
                c93 reactionsWindow = n03Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    qmb.c(null, n03Var.c0, n03Var.z.getContext(), new ob2(j03Var, (byte) 12));
                    return;
                }
                l03 l03Var = n03Var.l;
                if (l03Var != null) {
                    l03Var.x(stickerSetCovered2.set, TextUtils.join("", n03Var.o));
                }
                n03Var.d();
                return;
            case 17:
                g23 g23Var = (g23) this.b;
                if (g23Var.f && g23Var.e) {
                    b62 b62Var = g23Var.d;
                    ArrayList arrayList5 = b62Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (c23) b62Var.e.get(i);
                    }
                } else {
                    int S2 = g23Var.c.S(i);
                    int Q2 = g23Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = g23Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    g23Var.finishFragment();
                    if (O != null && (f23Var = g23Var.r) != null) {
                        f23Var.q0(O);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                e53 e53Var = (e53) this.b;
                bn9 bn9Var2 = e53Var.m1;
                if (i > 3) {
                    e53Var.X1 = (TLRPC.Peer) e53Var.S1.get(i - 4);
                    if (view instanceof fo5) {
                        ((fo5) view).c(true, true);
                    }
                    for (int i16 = 0; i16 < bn9Var2.getChildCount(); i16++) {
                        View childAt = bn9Var2.getChildAt(i16);
                        if (childAt != view && (childAt instanceof fo5)) {
                            ((fo5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 19:
                yc3 yc3Var = (yc3) this.b;
                ArrayList arrayList6 = yc3Var.o3;
                bd3 bd3Var = yc3Var.A3;
                if ((view instanceof rc3) && i >= 0 && i < arrayList6.size()) {
                    tc3 tc3Var = (tc3) arrayList6.get(i);
                    if (tc3Var != null) {
                        int i17 = tc3Var.h;
                        if (i17 >= 0) {
                            yc3Var.u3[i17] = !zArr[i17];
                            yc3Var.K1(true);
                            return;
                        } else if (i17 == -2) {
                            bd3Var.presentFragment(new DataAutoDownloadActivity(yc3Var.k3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof b3c) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(bd3Var.getParentActivity());
                    alertDialog$Builder3.a.V = on6.M0(2131745692, null);
                    alertDialog$Builder3.a.X = on6.M0(2131745693, null);
                    alertDialog$Builder3.j(on6.M0(2131745721, null), new uc3(yc3Var));
                    alertDialog$Builder3.g(on6.M0(2131752564, null), null);
                    ee eeVar2 = alertDialog$Builder3.a;
                    bd3Var.showDialog(eeVar2);
                    TextView textView3 = (TextView) eeVar2.d(-1);
                    if (textView3 != null) {
                        m7c.X(textView3, j6c.k7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                ((qn3) this.b).i((yl3) view, false);
                return;
            case 21:
                ar3 ar3Var = (ar3) this.b;
                if (view instanceof jr5) {
                    jr5 jr5Var = (jr5) view;
                    if (jr5Var.I) {
                        ko3 ko3Var = ar3Var.Y;
                        if (ko3Var != null) {
                            ko3Var.a.q5(jr5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                ko3 ko3Var2 = ar3Var.Y;
                if (ko3Var2 != null) {
                    bp3 bp3Var = ko3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (bp3Var.q2) {
                        if (bp3Var.Q5(longValue2)) {
                            if (!bp3Var.N2.isEmpty()) {
                                bp3Var.t3(longValue2, bp3Var.H2(longValue2, null));
                                bp3Var.H5();
                                aVar = ((e) bp3Var).actionBar;
                                aVar.r(true);
                                return;
                            }
                            bp3Var.r3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (gl3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    bp3Var.m3();
                    if (cm.R1() && bp3Var.i0 != null) {
                        int i18 = 0;
                        while (true) {
                            ap3[] ap3VarArr = bp3Var.i0;
                            if (i18 < ap3VarArr.length) {
                                gn3 gn3Var = ap3VarArr[i18].d;
                                bp3Var.u2.a = longValue2;
                                gn3Var.s = longValue2;
                                i18++;
                            } else {
                                int i19 = ep7.z5;
                                bp3Var.P5(512, true);
                            }
                        }
                    }
                    if (bp3Var.s2 != null) {
                        if (bp3Var.getMessagesController().C(bundle3, bp3Var, null, null)) {
                            bp3Var.getNotificationCenter().k(4, new Object[0]);
                            bp3Var.presentFragment(new zw1(bundle3));
                            return;
                        }
                        return;
                    } else if (bp3Var.getMessagesController().C(bundle3, bp3Var, null, null)) {
                        bp3Var.presentFragment(new zw1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 22:
                e24 e24Var = (e24) this.b;
                v24 v24Var = e24Var.r;
                Object E = e24Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                uvc uvcVar = v24Var.x1;
                if (uvcVar != null) {
                    uvcVar.g(botInlineResult, document, Boolean.TRUE);
                }
                v24Var.dismiss();
                return;
            case 23:
                k24 k24Var = (k24) this.b;
                v24 v24Var2 = k24Var.s;
                j24 j24Var = k24Var.c;
                if (i >= 0) {
                    k24Var.d.getClass();
                    if (RecyclerView.X(view).f != 4) {
                        ArrayList arrayList7 = j24Var.s;
                        ArrayList arrayList8 = j24Var.w;
                        if (i < arrayList7.size()) {
                            document2 = (TLRPC.Document) j24Var.s.get(i);
                        }
                        if (document2 == v24Var2.n1) {
                            z51 z51Var = v24Var2.y1;
                            if (z51Var != null) {
                                z51Var.run();
                            }
                            v24Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList8.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList8.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof y14) && (rmVar = ((y14) view).d) != null) {
                            document2 = rmVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = rm.e(v24Var2.a, longValue);
                        }
                        if (document2 != null) {
                            uvc uvcVar2 = v24Var2.x1;
                            if (uvcVar2 != null) {
                                uvcVar2.g(j24Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            v24Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 24:
                i84 i84Var = ((t64) this.b).J;
                int i20 = i84Var.g1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = i84Var.c2;
                    ArrayList arrayList10 = l47.d0(i20).w0[1];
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
                    l47.d0(i20).f1(true, true);
                    Context context2 = i84Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = i84Var.d2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    h44 h44Var = new h44(eVar2, context2, resourceProvider, arrayList9);
                    if (i4 >= 0) {
                        h44Var.H1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(h44Var);
                        return;
                    } else {
                        h44Var.show();
                        return;
                    }
                }
                return;
            case 25:
                i84 i84Var2 = ((a84) this.b).w;
                i84Var2.x1.g(new epc(i84Var2.getContext(), new e64(i84Var2), i84Var2.B1, i84Var2.C1, i84Var2.D1, (TLRPC.StickerSetCovered) view.getTag(), i84Var2.d2));
                return;
            case 26:
                ((zl4) this.b).m0(i, view);
                return;
            case 27:
                bn4 bn4Var = (bn4) this.b;
                if (bn4Var.getParentActivity() != null && (tm4Var = (tm4) bn4Var.T.get(i)) != null) {
                    View.OnClickListener onClickListener = tm4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        return;
                    }
                    int i21 = tm4Var.a;
                    if (i21 == 1) {
                        wtc wtcVar = (wtc) view;
                        bn4Var.J0(tm4Var, wtcVar.getName(), wtcVar.getCurrentObject(), tm4Var.g);
                        return;
                    } else if (i21 == 7) {
                        s34 s34Var = new s34(bn4Var, tm4Var, (byte) 29);
                        if (bn4Var.c.x.f) {
                            bn4Var.G0(s34Var, false);
                            return;
                        } else {
                            s34Var.run();
                            return;
                        }
                    } else if (i21 == 8 || (i21 == 4 && tm4Var.k == 2131232044)) {
                        ko7 ko7Var = bn4Var.r;
                        uy0 uy0Var = uy0.APP_ERROR;
                        if (bn4Var.s && bn4Var.c.x.f) {
                            float f = -bn4Var.U;
                            bn4Var.U = f;
                            cm.D3(f, view, null);
                            uy0Var.a();
                            bn4Var.w = true;
                            pr5 pr5Var = bn4Var.V;
                            if ((pr5Var == null || !pr5Var.c0) && (bn4Var.fragmentView instanceof FrameLayout)) {
                                pr5 pr5Var2 = new pr5(bn4Var.getParentActivity(), 1);
                                pr5Var2.r(true);
                                pr5Var2.d = 2300L;
                                pr5Var2.a0 = true;
                                pr5Var2.e = true;
                                pr5Var2.o(11.0f, 6.0f, 11.0f, 7.0f);
                                pr5Var2.y0 = -cm.M(10.0f);
                                bn4Var.V = pr5Var2;
                                pr5Var2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                                pr5Var2.l(bn4Var.getBaseSimpleGlass().c, null);
                                pr5Var2.v(on6.M0(2131750734, null));
                                pr5Var2.u0 = new ph(pr5Var2, (byte) 2);
                                ((FrameLayout) bn4Var.fragmentView).addView(pr5Var2, zdf.e(-1, 150, 55));
                                pr5Var2.z(bn4Var.c, true);
                                return;
                            }
                            return;
                        }
                        if (!TextUtils.isEmpty(bn4Var.x) || !TextUtils.isEmpty(ko7Var.b)) {
                            int i22 = bn4Var.H;
                            int i23 = ep7.z5;
                            if ((i22 & (-1537)) == 0 && bn4Var.K.isEmpty() && !bn4Var.J.isEmpty()) {
                                bn4Var.G0(new em4(bn4Var, (byte) 1), false);
                                return;
                            }
                        }
                        float f2 = -bn4Var.U;
                        bn4Var.U = f2;
                        cm.D3(f2, view, null);
                        uy0Var.a();
                        if (TextUtils.isEmpty(bn4Var.x) && TextUtils.isEmpty(ko7Var.b)) {
                            b0 = d51.b0(bn4Var);
                            i2 = 2131750721;
                        } else {
                            int i24 = bn4Var.H;
                            int i25 = ep7.z5;
                            if ((i24 & (-1537)) != 0) {
                                if (!bn4Var.K.isEmpty()) {
                                    b0 = d51.b0(bn4Var);
                                    i2 = 2131750718;
                                } else {
                                    b0 = d51.b0(bn4Var);
                                    i2 = 2131750719;
                                }
                            } else if (bn4Var.J.isEmpty()) {
                                b0 = d51.b0(bn4Var);
                                i2 = 2131750722;
                            } else {
                                b0 = d51.b0(bn4Var);
                                i2 = 2131750720;
                            }
                        }
                        cyb.v(null, i2, b0, null);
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
                po4 po4Var = (po4) this.b;
                if (view instanceof jwa) {
                    po4Var.e(i, view, ((jwa) view).getMessage(), 0);
                    return;
                } else if (view instanceof mwa) {
                    po4Var.e(i, view, ((mwa) view).getMessage(), 0);
                    return;
                } else if (view instanceof fwa) {
                    po4Var.e(i, view, ((fwa) view).getMessage(), 0);
                    return;
                } else if (view instanceof r03) {
                    po4Var.e(i, view, ((r03) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof yk3) {
                    po4Var.e(i, view, ((yk3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
        }
    }
}
