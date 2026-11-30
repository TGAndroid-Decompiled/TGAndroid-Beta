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
public final class u implements z89 {
    public final byte a;
    public final Object b;

    public u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void e(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        int i2;
        jb0 jb0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        ibb ibbVar;
        sy2 sy2Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        vl vlVar;
        kqb resourceProvider;
        TLRPC.StickerSet stickerSet2;
        bg4 bg4Var;
        e31 b0;
        int i3;
        byte b = this.a;
        int i4 = 2;
        int i5 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r11 = null;
        r11 = null;
        py2 O = null;
        obj = null;
        int i6 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((b1) obj2).Q2.G(i - 1);
                return;
            case 1:
                ((f0) obj2).b2.G(i - 1);
                return;
            case 2:
                ((bc) obj2).G0(i);
                return;
            case 3:
                cs csVar = (cs) obj2;
                if (i >= 0 && i < csVar.h.size()) {
                    byte b2 = ((as) csVar.h.get(i)).d;
                    if (b2 == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = csVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((lnb) view).setChecked(z);
                        csVar.c = true;
                        return;
                    } else if (b2 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = csVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((lnb) view).setChecked(z2);
                        csVar.c = true;
                        return;
                    } else if (b2 == 7) {
                        if (!csVar.getUserConfig().p() && !csVar.getMessagesController().l4.T0.f && !csVar.d.archive_and_mute_new_noncontact_peers) {
                            o21 o21Var = new o21(csVar.getParentActivity(), csVar.getResourceProvider());
                            o21Var.b.setText(gl.O2(sc6.M0(2131743513, null), pqb.xj, 0, new c1(csVar, (byte) 18), null));
                            o21Var.b.setSingleLine(false);
                            o21Var.b.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
                            o21Var.a.setImageResource(2131232370);
                            w21.g(csVar, o21Var, 3500).j();
                            int i7 = -csVar.e;
                            csVar.e = i7;
                            gl.B3(i7, view, null);
                            yw0.APP_ERROR.a();
                            return;
                        }
                        TLRPC.GlobalPrivacySettings globalPrivacySettings3 = csVar.d;
                        boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                        globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                        ((lnb) view).setChecked(z3);
                        csVar.c = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                hs hsVar = (hs) obj2;
                if (i >= hsVar.y && i < hsVar.E && hsVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) hsVar.h.get(i - hsVar.y);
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
                    i7b i7bVar = new i7b(hsVar.getParentActivity(), hsVar, inputStickerSet, null, null, null);
                    i7bVar.W1 = new fs(hsVar, view, stickerSetCovered);
                    hsVar.showDialog(i7bVar);
                    return;
                }
                return;
            case 5:
                ((ur9) obj2).a0(i);
                return;
            case 6:
                kb0 kb0Var = (kb0) obj2;
                jr jrVar = kb0Var.i3;
                ob0 ob0Var = kb0Var.k3;
                if (view instanceof lb0) {
                    lb0 lb0Var = (lb0) view;
                    if (!lb0Var.d) {
                        jb0 jb0Var2 = lb0Var.a;
                        kb0Var.h3 = jb0Var2.a;
                        ob0Var.a.b(jb0Var2, false);
                        if (jrVar != null) {
                            jrVar.f();
                        }
                        ob0Var.q0();
                        return;
                    }
                }
                if (kb0Var.h3 != 1 && (jb0Var = kb0Var.j3) != null) {
                    kb0Var.h3 = 1;
                    ob0Var.a.b(jb0Var, true);
                    if (jrVar != null) {
                        jrVar.f();
                    }
                    ob0Var.q0();
                    return;
                } else if (ob0Var.T == null) {
                    if (!ob0Var.a.w) {
                        ob0Var.j0(true, true, true);
                    }
                    jb0 jb0Var3 = ob0Var.a.h;
                    boolean[] zArr2 = {false};
                    gl.V2(ob0Var.getParentActivity(), ob0Var.getClassGuid());
                    ab0 ab0Var = new ab0(ob0Var, ob0Var.getParentActivity());
                    ob0Var.T = ab0Var;
                    ab0Var.J();
                    ob0Var.T.L0 = false;
                    ob0Var.h = true;
                    ob0Var.e.setBackground(new BitmapDrawable(ob0Var.getParentActivity().getResources(), gl.i2(12.0f, 10, ob0Var.fragmentView)));
                    ob0Var.h = false;
                    ob0Var.e.setVisibility(0);
                    ob0Var.e.setAlpha(0.0f);
                    ob0Var.f = true;
                    ob0Var.fragmentView.invalidate();
                    ob0Var.e.animate().setListener(new bb0(ob0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    ob0Var.Z = new Object();
                    p pVar = new p(ob0Var.getParentActivity(), false, new za0(ob0Var, (byte) 2));
                    jb0 jb0Var4 = ob0Var.a.h;
                    if (jb0Var4 != null) {
                        jb0 jb0Var5 = ob0Var.Z;
                        int i8 = jb0Var4.f;
                        jb0Var5.f = i8;
                        i2 = 3;
                        pVar.e(i8, 3);
                        jb0 jb0Var6 = ob0Var.Z;
                        int i9 = ob0Var.a.h.e;
                        jb0Var6.e = i9;
                        pVar.e(i9, 2);
                        jb0 jb0Var7 = ob0Var.Z;
                        int i10 = ob0Var.a.h.d;
                        jb0Var7.d = i10;
                        pVar.e(i10, 1);
                        jb0 jb0Var8 = ob0Var.Z;
                        int i11 = ob0Var.a.h.c;
                        jb0Var8.c = i11;
                        pVar.e(i11, 0);
                    } else {
                        i2 = 3;
                    }
                    jb0 jb0Var9 = ob0Var.Z;
                    if (jb0Var9.f != 0) {
                        i4 = 4;
                    } else if (jb0Var9.e != 0) {
                        i4 = i2;
                    } else if (jb0Var9.d == 0) {
                        i4 = 1;
                    }
                    pVar.f(-1, 4, i4, false);
                    ob0Var.a.b(ob0Var.Z, true);
                    ob0Var.q0();
                    LinearLayout linearLayout = new LinearLayout(ob0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, gl.M(8.0f), 0, 0);
                    linearLayout.addView(pVar);
                    FrameLayout frameLayout = new FrameLayout(ob0Var.getParentActivity());
                    frameLayout.setBackground(gqb.f(pqb.Fi, 8.0f));
                    TextView textView = new TextView(ob0Var.getParentActivity());
                    ks2.r(14.0f, 1, 2131745258, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(gl.o());
                    nrb.X(textView, pqb.Ji, null);
                    frameLayout.addView(textView, que.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, que.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(ob0Var, zArr2, (byte) 22));
                    ab0 ab0Var2 = ob0Var.T;
                    ab0Var2.O = linearLayout;
                    ab0Var2.Q0 = true;
                    ab0Var2.p0 = false;
                    ab0Var2.show();
                    ob0Var.isLightStatusBar();
                    return;
                } else {
                    return;
                }
            case 7:
                gr0 gr0Var = (gr0) obj2;
                oia oiaVar = gr0Var.a0;
                e eVar = oiaVar.a;
                if (view instanceof vla) {
                    y57 messageObject = ((vla) view).getMessageObject();
                    if (oiaVar.H.F1) {
                        if (oiaVar.c(messageObject)) {
                            oiaVar.g(messageObject);
                            return;
                        } else {
                            oiaVar.e(messageObject);
                            return;
                        }
                    }
                    cfb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = gr0Var.getContext();
                    int e1 = messageObject.e1();
                    f8b f8bVar = gr0Var.a;
                    a9b a = a9b.a(gr0Var.f);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                        i6 = gl.M(68.0f);
                    }
                    a.s += i6;
                    orCreateStoryViewer.G(context, e1, f8bVar, a);
                    return;
                }
                return;
            case 8:
                wh1 wh1Var = (wh1) obj2;
                ArrayList arrayList = wh1Var.c;
                frb frbVar = wh1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    we2 we2Var = (we2) arrayList.get(i);
                    wh1Var.a(we2Var.a(), true);
                    if (view.getLeft() < gl.M(24.0f) + frbVar.getPaddingLeft()) {
                        frbVar.z0(-((gl.M(48.0f) + frbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (frbVar.getMeasuredWidth() - frbVar.getPaddingRight()) - gl.M(24.0f)) {
                        frbVar.z0(ck9.f(48.0f, frbVar.getMeasuredWidth() - frbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    gfc gfcVar = wh1Var.r;
                    if (gfcVar != null) {
                        gfcVar.a(we2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 9:
                l72 l72Var = (l72) obj2;
                i72 i72Var = l72Var.y;
                s12 s12Var = l72Var.b;
                r99 adapter = l72Var.s.getAdapter();
                j72 j72Var = l72Var.E;
                if (adapter == j72Var) {
                    ArrayList arrayList2 = j72Var.d;
                    int i12 = i - 1;
                    if (i12 >= 0 && i12 < arrayList2.size()) {
                        obj = arrayList2.get(i12);
                    }
                } else {
                    int S = i72Var.S(i);
                    int Q = i72Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = i72Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof i39) {
                    if (!pdc.h(s12Var.G3).p()) {
                        if (s12Var.Z1 != null) {
                            new an8(s12Var.Z1, l72Var.getContext(), s12Var.G3, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    i39 i39Var = (i39) obj;
                    ij.X(s12Var.G3, s12Var.W0(), i39Var.a(), new ux1(l72Var, i39Var, (byte) 5));
                    return;
                }
                return;
            case 10:
                ua2 ua2Var = (ua2) obj2;
                boolean z4 = ua2Var.s;
                if (ua2Var.getParentActivity() != null) {
                    r99 adapter2 = ua2Var.b.getAdapter();
                    ta2 ta2Var = ua2Var.e;
                    if (adapter2 == ta2Var) {
                        chat = (TLRPC.Chat) ta2Var.d.get(i);
                    } else {
                        int i13 = ua2Var.H;
                        if (i >= i13 && i < ua2Var.I) {
                            chat = (TLRPC.Chat) ua2Var.w.get(i - i13);
                        } else {
                            chat = null;
                        }
                    }
                    if (chat != null) {
                        if (z4 && ua2Var.h.linked_chat_id == 0) {
                            ua2Var.d0(chat, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", chat.id);
                        ua2Var.presentFragment(new cv1(bundle));
                        return;
                    } else if (i == ua2Var.G) {
                        if (z4 && ua2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{ua2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat2 = ua2Var.f;
                            if (chat2 != null) {
                                bundle2.putString("title", sc6.a0("GroupCreateDiscussionDefaultName", null, 2131749200, chat2.title));
                            }
                            vd5 vd5Var = new vd5(bundle2);
                            vd5Var.Z = new ma2(ua2Var);
                            ua2Var.presentFragment(vd5Var);
                            return;
                        } else if (!ua2Var.w.isEmpty()) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) ua2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ua2Var.getParentActivity());
                            if (z4) {
                                M0 = sc6.M0(2131751328, null);
                                a0 = sc6.a0("DiscussionUnlinkChannelAlert", null, 2131751329, chat3.title);
                            } else {
                                M0 = sc6.M0(2131751330, null);
                                a0 = sc6.a0("DiscussionUnlinkGroupAlert", null, 2131751327, chat3.title);
                            }
                            alertDialog$Builder.a.S = M0;
                            alertDialog$Builder.a.U = gl.T2(a0);
                            alertDialog$Builder.j(sc6.M0(2131751331, null), new td1(ua2Var, (byte) 23));
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            hd hdVar = alertDialog$Builder.a;
                            ua2Var.showDialog(hdVar);
                            TextView textView2 = (TextView) hdVar.c(-1);
                            if (textView2 != null) {
                                nrb.X(textView2, pqb.q7, null);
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
                md2 md2Var = (md2) obj2;
                ArrayList arrayList3 = md2Var.n;
                if (i > 2) {
                    xa0 xa0Var = (xa0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = md2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = md2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (!contains) {
                        arrayList4.add(str);
                    } else {
                        arrayList4.remove(str);
                        if (md2Var.d.isEmpty()) {
                            ld2 ld2Var = md2Var.h;
                            if (ld2Var != null) {
                                ld2Var.q(2, arrayList3.size() + 1);
                            }
                            md2Var.Y(2, true);
                        }
                    }
                    Switch r0 = xa0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    xg2 xg2Var = xa0Var.d;
                    if (xg2Var != null) {
                        xg2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                xe2 xe2Var = (xe2) obj2;
                l99 l99Var = xe2Var.v1;
                ve2 ve2Var = xe2Var.q1;
                if (ve2Var.d.get(i) != xe2Var.F1 && xe2Var.K1 == null) {
                    xe2Var.F1 = (we2) ve2Var.d.get(i);
                    xe2Var.N0();
                    ve2Var.E(i);
                    xe2Var.b.postDelayed(new gf0(xe2Var, i, (byte) 2), 100L);
                    while (i6 < l99Var.getChildCount()) {
                        ptb ptbVar = (ptb) l99Var.getChildAt(i6);
                        if (ptbVar != view && (ibbVar = ptbVar.K) != null) {
                            gl.r(ibbVar);
                            ptbVar.K.run();
                        }
                        i6++;
                    }
                    if (!((we2) ve2Var.d.get(i)).a.a) {
                        ((ptb) view).e();
                    }
                    xe2Var.V0(true);
                    return;
                }
                return;
            case 13:
                mg2 mg2Var = (mg2) obj2;
                tac G = mg2Var.Z1.G(i - 1);
                if (G != null) {
                    v41 v41Var = mg2Var.U1;
                    if (!v41Var.h(G)) {
                        int i14 = G.d;
                        if (i14 == -1) {
                            mg2Var.a2 = true;
                            v41Var.h = true;
                            mg2Var.Z1.O(true);
                            mg2Var.Z0(true);
                            return;
                        }
                        int i15 = mg2.f2;
                        if (i14 == -2) {
                            mg2Var.a2 = false;
                            v41Var.h = false;
                            mg2Var.Z1.O(true);
                            mg2Var.Z0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 14:
                gfc gfcVar2 = ((nl2) obj2).c;
                if (gfcVar2 != null) {
                    gfcVar2.a((jl2) jl2.a().get(i));
                    return;
                }
                return;
            case 15:
                tn2 tn2Var = (tn2) obj2;
                int i16 = tn2Var.S1.G(i - 1).d;
                if (i16 == 151) {
                    tn2Var.a1(false);
                    return;
                } else if (i16 == 150) {
                    tn2Var.a1(true);
                    return;
                } else {
                    return;
                }
            case 16:
                ww2 ww2Var = (ww2) obj2;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((zw2) view).d;
                ax2 ax2Var = ww2Var.a;
                n53 reactionsWindow = ax2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    n7b.c(null, ax2Var.c0, ax2Var.z.getContext(), new t82(ww2Var, (byte) 12));
                    return;
                }
                yw2 yw2Var = ax2Var.l;
                if (yw2Var != null) {
                    yw2Var.t(stickerSetCovered2.set, TextUtils.join("", ax2Var.o));
                }
                ax2Var.d();
                return;
            case 17:
                ty2 ty2Var = (ty2) obj2;
                if (ty2Var.f && ty2Var.e) {
                    r32 r32Var = ty2Var.d;
                    ArrayList arrayList5 = r32Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (py2) r32Var.e.get(i);
                    }
                } else {
                    int S2 = ty2Var.c.S(i);
                    int Q2 = ty2Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = ty2Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    ty2Var.finishFragment();
                    if (O != null && (sy2Var = ty2Var.r) != null) {
                        sy2Var.B(O);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                q13 q13Var = (q13) obj2;
                l99 l99Var2 = q13Var.n1;
                if (i > 3) {
                    q13Var.Y1 = (TLRPC.Peer) q13Var.T1.get(i - 4);
                    if (view instanceof zd5) {
                        ((zd5) view).c(true, true);
                    }
                    for (int i17 = 0; i17 < l99Var2.getChildCount(); i17++) {
                        View childAt = l99Var2.getChildAt(i17);
                        if (childAt != view && (childAt instanceof zd5)) {
                            ((zd5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 19:
                g93 g93Var = (g93) obj2;
                ArrayList arrayList6 = g93Var.k3;
                j93 j93Var = g93Var.w3;
                if ((view instanceof z83) && i >= 0 && i < arrayList6.size()) {
                    b93 b93Var = (b93) arrayList6.get(i);
                    if (b93Var != null) {
                        int i18 = b93Var.h;
                        if (i18 >= 0) {
                            g93Var.q3[i18] = !zArr[i18];
                            g93Var.G1(true);
                            return;
                        } else if (i18 == -2) {
                            j93Var.presentFragment(new DataAutoDownloadActivity(g93Var.g3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof hnb) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(j93Var.getParentActivity());
                    alertDialog$Builder2.a.S = sc6.M0(2131745808, null);
                    alertDialog$Builder2.a.U = sc6.M0(2131745809, null);
                    alertDialog$Builder2.j(sc6.M0(2131745837, null), new c93(g93Var));
                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    j93Var.showDialog(hdVar2);
                    TextView textView3 = (TextView) hdVar2.c(-1);
                    if (textView3 != null) {
                        nrb.X(textView3, pqb.q7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 20:
                ((ri3) obj2).i((xg3) view, false);
                return;
            case 21:
                dm3 dm3Var = (dm3) obj2;
                if (view instanceof dh5) {
                    dh5 dh5Var = (dh5) view;
                    if (dh5Var.F) {
                        mj3 mj3Var = dm3Var.V;
                        if (mj3Var != null) {
                            mj3Var.a.h5(dh5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                mj3 mj3Var2 = dm3Var.V;
                if (mj3Var2 != null) {
                    dk3 dk3Var = mj3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (dk3Var.n2) {
                        if (dk3Var.G5(longValue2)) {
                            if (!dk3Var.K2.isEmpty()) {
                                dk3Var.l3(longValue2, dk3Var.z2(longValue2, null));
                                dk3Var.x5();
                                aVar = ((e) dk3Var).actionBar;
                                aVar.o(true);
                                return;
                            }
                            dk3Var.j3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (fg3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    dk3Var.e3();
                    if (gl.P1() && dk3Var.f0 != null) {
                        int i19 = 0;
                        while (true) {
                            ck3[] ck3VarArr = dk3Var.f0;
                            if (i19 < ck3VarArr.length) {
                                hi3 hi3Var = ck3VarArr[i19].d;
                                dk3Var.r2.a = longValue2;
                                hi3Var.s = longValue2;
                                i19++;
                            } else {
                                int i20 = ce7.s5;
                                dk3Var.F5(512, true);
                            }
                        }
                    }
                    if (dk3Var.p2 != null) {
                        if (dk3Var.getMessagesController().C(bundle3, dk3Var, null, null)) {
                            dk3Var.getNotificationCenter().k(4, new Object[0]);
                            dk3Var.presentFragment(new cv1(bundle3));
                            return;
                        }
                        return;
                    } else if (dk3Var.getMessagesController().C(bundle3, dk3Var, null, null)) {
                        dk3Var.presentFragment(new cv1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 22:
                qw3 qw3Var = (qw3) obj2;
                ix3 ix3Var = qw3Var.r;
                Object E = qw3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                cfc cfcVar = ix3Var.y1;
                if (cfcVar != null) {
                    cfcVar.g(botInlineResult, document, Boolean.TRUE);
                }
                ix3Var.dismiss();
                return;
            case 23:
                xw3 xw3Var = (xw3) obj2;
                ix3 ix3Var2 = xw3Var.s;
                ww3 ww3Var = xw3Var.c;
                if (i >= 0) {
                    xw3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList7 = ww3Var.s;
                        ArrayList arrayList8 = ww3Var.w;
                        if (i < arrayList7.size()) {
                            document2 = (TLRPC.Document) ww3Var.s.get(i);
                        }
                        if (document2 == ix3Var2.o1) {
                            a41 a41Var = ix3Var2.z1;
                            if (a41Var != null) {
                                a41Var.run();
                            }
                            ix3Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList8.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList8.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof lw3) && (vlVar = ((lw3) view).d) != null) {
                            document2 = vlVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = vl.e(ix3Var2.a, longValue);
                        }
                        if (document2 != null) {
                            cfc cfcVar2 = ix3Var2.y1;
                            if (cfcVar2 != null) {
                                cfcVar2.g(ww3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            ix3Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 24:
                x24 x24Var = ((h14) obj2).G;
                int i21 = x24Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = x24Var.Z1;
                    ArrayList arrayList10 = ot6.d0(i21).t0[1];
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
                    ot6.d0(i21).f1(true, true);
                    Context context2 = x24Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = x24Var.a2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    uy3 uy3Var = new uy3(eVar2, context2, resourceProvider, arrayList9);
                    if (i5 >= 0) {
                        uy3Var.I1 = i5;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(uy3Var);
                        return;
                    } else {
                        uy3Var.show();
                        return;
                    }
                }
                return;
            case 25:
                x24 x24Var2 = ((p24) obj2).w;
                x24Var2.u1.g(new t8c(x24Var2.getContext(), new s04(x24Var2), x24Var2.y1, x24Var2.z1, x24Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), x24Var2.a2));
                return;
            case 26:
                ((gf4) obj2).d0(i, view);
                return;
            case 27:
                kg4 kg4Var = (kg4) obj2;
                if (kg4Var.getParentActivity() != null && (bg4Var = (bg4) kg4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = bg4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        return;
                    }
                    int i22 = bg4Var.a;
                    if (i22 == 1) {
                        mdc mdcVar = (mdc) view;
                        kg4Var.A0(bg4Var, mdcVar.getName(), mdcVar.getCurrentObject(), bg4Var.g);
                        return;
                    } else if (i22 == 7) {
                        ey3 ey3Var = new ey3(kg4Var, bg4Var, (byte) 26);
                        if (kg4Var.c.x.f) {
                            kg4Var.x0(ey3Var, false);
                            return;
                        } else {
                            ey3Var.run();
                            return;
                        }
                    } else if (i22 == 8 || (i22 == 4 && bg4Var.k == 2131232038)) {
                        id7 id7Var = kg4Var.r;
                        yw0 yw0Var = yw0.APP_ERROR;
                        if (kg4Var.s && kg4Var.c.x.f) {
                            float f = -kg4Var.R;
                            kg4Var.R = f;
                            gl.B3(f, view, null);
                            yw0Var.a();
                            kg4Var.w = true;
                            jh5 jh5Var = kg4Var.S;
                            if ((jh5Var == null || !jh5Var.W) && (kg4Var.fragmentView instanceof FrameLayout)) {
                                jh5 jh5Var2 = new jh5(kg4Var.getParentActivity(), 1);
                                jh5Var2.q(true);
                                jh5Var2.d = 2300L;
                                jh5Var2.U = true;
                                jh5Var2.e = true;
                                jh5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                jh5Var2.v0 = -gl.M(10.0f);
                                kg4Var.S = jh5Var2;
                                jh5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                                jh5Var2.l(kg4Var.getBaseSimpleGlass().c);
                                jh5Var2.u(sc6.M0(2131750732, null));
                                jh5Var2.r0 = new tg(jh5Var2, (byte) 2);
                                ((FrameLayout) kg4Var.fragmentView).addView(jh5Var2, que.e(-1, 150, 55));
                                jh5Var2.y(kg4Var.c, true);
                                return;
                            }
                            return;
                        }
                        if (!TextUtils.isEmpty(kg4Var.x) || !TextUtils.isEmpty(id7Var.b)) {
                            int i23 = kg4Var.E;
                            int i24 = ce7.s5;
                            if ((i23 & (-1537)) == 0 && kg4Var.H.isEmpty() && !kg4Var.G.isEmpty()) {
                                kg4Var.x0(new lf4(kg4Var, (byte) 1), false);
                                return;
                            }
                        }
                        float f2 = -kg4Var.R;
                        kg4Var.R = f2;
                        gl.B3(f2, view, null);
                        yw0Var.a();
                        if (TextUtils.isEmpty(kg4Var.x) && TextUtils.isEmpty(id7Var.b)) {
                            b0 = e31.b0(kg4Var);
                            i3 = 2131750719;
                        } else {
                            int i25 = kg4Var.E;
                            int i26 = ce7.s5;
                            if ((i25 & (-1537)) != 0) {
                                if (!kg4Var.H.isEmpty()) {
                                    b0 = e31.b0(kg4Var);
                                    i3 = 2131750716;
                                } else {
                                    b0 = e31.b0(kg4Var);
                                    i3 = 2131750717;
                                }
                            } else if (kg4Var.G.isEmpty()) {
                                b0 = e31.b0(kg4Var);
                                i3 = 2131750720;
                            } else {
                                b0 = e31.b0(kg4Var);
                                i3 = 2131750718;
                            }
                        }
                        mqb.x(null, i3, b0, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                xf4 xf4Var = (xf4) obj2;
                ArrayList arrayList11 = xf4Var.Z1;
                int i27 = i - 1;
                if (i27 >= 0 && i27 < arrayList11.size()) {
                    bg4 bg4Var2 = (bg4) arrayList11.get(i27);
                    int i28 = bg4Var2.a;
                    if (i28 == 7) {
                        xf4Var.dismiss();
                        xf4Var.r1.presentFragment(new gf4(xf4Var.T1, bg4Var2.m));
                        return;
                    } else if (i28 == 8) {
                        xf4Var.Z0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
