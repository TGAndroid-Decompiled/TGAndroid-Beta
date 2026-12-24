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
import org.telegram.tlgen.TLMethod_agent_setModel;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.q;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.ProfileActivity;
public final class t implements io9 {
    public final byte a;
    public final Object b;

    public t(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        yn4 yn4Var;
        go4 go4Var = (go4) this.b;
        if (go4Var.getParentActivity() != null && (yn4Var = (yn4) go4Var.T.get(i)) != null) {
            View.OnClickListener onClickListener = yn4Var.c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return;
            }
            int i2 = yn4Var.a;
            if (i2 == 1) {
                ewc ewcVar = (ewc) view;
                go4Var.J0(yn4Var, ewcVar.getName(), ewcVar.getCurrentObject(), yn4Var.g);
            } else if (i2 == 7) {
                ln4 ln4Var = new ln4(go4Var, yn4Var, (byte) 0);
                if (go4Var.c.x.f) {
                    go4Var.G0(ln4Var, false);
                } else {
                    ln4Var.run();
                }
            } else if (i2 == 8 || (i2 == 4 && yn4Var.k == 2131232045)) {
                vp7 vp7Var = go4Var.r;
                boolean z = go4Var.s;
                tz0 tz0Var = tz0.APP_ERROR;
                if (z && go4Var.c.x.f) {
                    float f = -go4Var.U;
                    go4Var.U = f;
                    cn.E3(f, view, null);
                    tz0Var.a();
                    go4Var.w = true;
                    ws5 ws5Var = go4Var.V;
                    if ((ws5Var != null && ws5Var.c0) || !(go4Var.fragmentView instanceof FrameLayout)) {
                        return;
                    }
                    ws5 ws5Var2 = new ws5(go4Var.getParentActivity(), 1);
                    ws5Var2.r(true);
                    ws5Var2.d = 2300L;
                    ws5Var2.a0 = true;
                    ws5Var2.e = true;
                    ws5Var2.o(11.0f, 6.0f, 11.0f, 7.0f);
                    ws5Var2.y0 = -cn.M(10.0f);
                    go4Var.V = ws5Var2;
                    ws5Var2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                    ws5Var2.l(go4Var.getBaseSimpleGlass().c, null);
                    ws5Var2.v(xo6.M0(2131750698, null));
                    ws5Var2.u0 = new pi(ws5Var2, (byte) 2);
                    ((FrameLayout) go4Var.fragmentView).addView(ws5Var2, mgf.e(-1, 150, 55));
                    ws5Var2.A(go4Var.c, true);
                    return;
                }
                if (!TextUtils.isEmpty(go4Var.x) || !TextUtils.isEmpty(vp7Var.b)) {
                    int i3 = go4Var.H;
                    int i4 = pq7.A5;
                    if ((i3 & (-1537)) == 0 && go4Var.K.isEmpty() && !go4Var.J.isEmpty()) {
                        go4Var.G0(new in4(go4Var, (byte) 1), false);
                        return;
                    }
                }
                float f2 = -go4Var.U;
                go4Var.U = f2;
                cn.E3(f2, view, null);
                tz0Var.a();
                if (TextUtils.isEmpty(go4Var.x) && TextUtils.isEmpty(vp7Var.b)) {
                    xyb.v(null, 2131750685, d61.b0(go4Var), null);
                    return;
                }
                int i5 = go4Var.H;
                int i6 = pq7.A5;
                if ((i5 & (-1537)) != 0) {
                    if (!go4Var.K.isEmpty()) {
                        xyb.v(null, 2131750682, d61.b0(go4Var), null);
                    } else {
                        xyb.v(null, 2131750683, d61.b0(go4Var), null);
                    }
                } else if (go4Var.J.isEmpty()) {
                    xyb.v(null, 2131750686, d61.b0(go4Var), null);
                } else {
                    xyb.v(null, 2131750684, d61.b0(go4Var), null);
                }
            }
        }
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        de0 de0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        vub vubVar;
        h33 h33Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        rn rnVar;
        h8c resourceProvider;
        TLRPC.StickerSet stickerSet2;
        int i2 = 3;
        int i3 = 4;
        int i4 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r14 = null;
        r14 = null;
        e33 O = null;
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
                fd fdVar = ((bd) this.b).w;
                bd bdVar = fdVar.H;
                if (i >= 0) {
                    ArrayList arrayList = fdVar.V;
                    if (i < arrayList.size() && ((cd) arrayList.get(i)).b != null) {
                        TL_agent.agentModel agentmodel = ((cd) arrayList.get(i)).b;
                        qc qcVar = fdVar.y;
                        e5b e5bVar = fdVar.c;
                        if (e5bVar.L) {
                            TL_agent.settings settingsVar = qcVar.d;
                            int i6 = qcVar.a;
                            String str = fdVar.I;
                            if (!TextUtils.isEmpty(str) && agentmodel != null && !TextUtils.isEmpty(agentmodel.id)) {
                                ArrayList e = qcVar.e(str);
                                for (int size = e.size() - 1; size >= 0; size--) {
                                    if (TextUtils.equals(((TL_agent.agentModel) e.get(size)).id, agentmodel.id)) {
                                        e.remove(size);
                                    }
                                }
                                e.add(0, agentmodel);
                                while (e.size() > 4) {
                                    rl4.v(1, e);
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
                                pq7.v1(i6).d4.edit().putString("agentRecentModels_" + str, f).apply();
                            }
                            if (settingsVar == null || !TextUtils.equals(settingsVar.model, agentmodel.id)) {
                                fdVar.P = agentmodel.id;
                                bdVar.c.f();
                                TL_agent.settings settingsVar2 = qcVar.d;
                                if (settingsVar2 != null) {
                                    settingsVar2.model = agentmodel.id;
                                    settingsVar2.model_name = agentmodel.name;
                                    settingsVar2.effort_supported = agentmodel.effort_supported;
                                    qcVar.i();
                                }
                                TLMethod_agent_setModel tLMethod_agent_setModel = new TLMethod_agent_setModel();
                                tLMethod_agent_setModel.model = agentmodel.id;
                                ConnectionsManager.getInstance(i6).sendRequestTyped(tLMethod_agent_setModel, new oc((byte) 0), new pc(qcVar, (byte) 5));
                            }
                            if (bdVar.a.isFocused()) {
                                cn.x1(bdVar.a);
                            }
                            e5bVar.a(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                du duVar = (du) this.b;
                if (i >= 0 && i < duVar.h.size()) {
                    byte b = ((bu) duVar.h.get(i)).d;
                    if (b == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = duVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((g5c) view).setChecked(z);
                        duVar.c = true;
                        return;
                    } else if (b == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = duVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((g5c) view).setChecked(z2);
                        duVar.c = true;
                        return;
                    } else if (b == 7) {
                        if (!duVar.getUserConfig().p() && !duVar.getMessagesController().r4.a1.f && !duVar.d.archive_and_mute_new_noncontact_peers) {
                            o51 o51Var = new o51(duVar.getParentActivity(), duVar.getResourceProvider());
                            o51Var.b.setText(cn.R2(xo6.M0(2131743312, null), l8c.pj, 0, new b1(duVar, (byte) 21), null));
                            o51Var.b.setSingleLine(false);
                            o51Var.b.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
                            o51Var.a.setImageResource(2131232377);
                            w51.g(duVar, o51Var, 3500).j();
                            int i9 = -duVar.e;
                            duVar.e = i9;
                            cn.E3(i9, view, null);
                            tz0.APP_ERROR.a();
                            return;
                        }
                        TLRPC.GlobalPrivacySettings globalPrivacySettings3 = duVar.d;
                        boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                        globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                        ((g5c) view).setChecked(z3);
                        duVar.c = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                iu iuVar = (iu) this.b;
                if (i >= iuVar.y && i < iuVar.H && iuVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) iuVar.h.get(i - iuVar.y);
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
                    iob iobVar = new iob(iuVar.getParentActivity(), iuVar, inputStickerSet, null, null, null);
                    iobVar.V1 = new gu(iuVar, view, stickerSetCovered);
                    iuVar.showDialog(iobVar);
                    return;
                }
                return;
            case 6:
                g7a g7aVar = (g7a) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(g7aVar.getParentActivity());
                    alertDialog$Builder.a.V = xo6.M0(2131753875, null);
                    alertDialog$Builder.e(new CharSequence[]{xo6.M0(2131753874, null), xo6.M0(2131753873, null)}, new j50(g7aVar, (byte) 0));
                    g7aVar.showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            case 7:
                ee0 ee0Var = (ee0) this.b;
                lt ltVar = ee0Var.l3;
                ie0 ie0Var = ee0Var.n3;
                if (view instanceof fe0) {
                    fe0 fe0Var = (fe0) view;
                    if (!fe0Var.d) {
                        de0 de0Var2 = fe0Var.a;
                        ee0Var.k3 = de0Var2.a;
                        ie0Var.a.b(de0Var2, false);
                        if (ltVar != null) {
                            ltVar.f();
                        }
                        ie0Var.B0();
                        return;
                    }
                }
                if (ee0Var.k3 != 1 && (de0Var = ee0Var.m3) != null) {
                    ee0Var.k3 = 1;
                    ie0Var.a.b(de0Var, true);
                    if (ltVar != null) {
                        ltVar.f();
                    }
                    ie0Var.B0();
                    return;
                } else if (ie0Var.U == null) {
                    if (!ie0Var.a.w) {
                        ie0Var.u0(true, true, true);
                    }
                    de0 de0Var3 = ie0Var.a.h;
                    boolean[] zArr2 = {false};
                    cn.Y2(ie0Var.getParentActivity(), ie0Var.getClassGuid());
                    vd0 vd0Var = new vd0(ie0Var, ie0Var.getParentActivity());
                    ie0Var.U = vd0Var;
                    vd0Var.E();
                    ie0Var.U.M0 = false;
                    ie0Var.h = true;
                    ie0Var.e.setBackground(new BitmapDrawable(ie0Var.getParentActivity().getResources(), cn.l2(12.0f, 10, ie0Var.fragmentView)));
                    ie0Var.h = false;
                    ie0Var.e.setVisibility(0);
                    ie0Var.e.setAlpha(0.0f);
                    ie0Var.f = true;
                    ie0Var.fragmentView.invalidate();
                    ie0Var.e.animate().setListener(new wd0(ie0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    ie0Var.h0 = new Object();
                    q qVar = new q(ie0Var.getParentActivity(), false, new td0(ie0Var, (byte) 2));
                    de0 de0Var4 = ie0Var.a.h;
                    if (de0Var4 != null) {
                        de0 de0Var5 = ie0Var.h0;
                        int i10 = de0Var4.f;
                        de0Var5.f = i10;
                        qVar.e(i10, 3);
                        de0 de0Var6 = ie0Var.h0;
                        int i11 = ie0Var.a.h.e;
                        de0Var6.e = i11;
                        qVar.e(i11, 2);
                        de0 de0Var7 = ie0Var.h0;
                        int i12 = ie0Var.a.h.d;
                        de0Var7.d = i12;
                        qVar.e(i12, 1);
                        de0 de0Var8 = ie0Var.h0;
                        int i13 = ie0Var.a.h.c;
                        de0Var8.c = i13;
                        qVar.e(i13, 0);
                    }
                    de0 de0Var9 = ie0Var.h0;
                    if (de0Var9.f != 0) {
                        i2 = 4;
                    } else if (de0Var9.e == 0) {
                        if (de0Var9.d != 0) {
                            i2 = 2;
                        } else {
                            i2 = 1;
                        }
                    }
                    qVar.f(-1, 4, i2, false);
                    ie0Var.a.b(ie0Var.h0, true);
                    ie0Var.B0();
                    LinearLayout linearLayout = new LinearLayout(ie0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, cn.M(8.0f), 0, 0);
                    linearLayout.addView(qVar);
                    FrameLayout frameLayout = new FrameLayout(ie0Var.getParentActivity());
                    frameLayout.setBackground(d8c.f(l8c.xi, 8.0f));
                    TextView textView = new TextView(ie0Var.getParentActivity());
                    ax2.q(14.0f, 1, 2131745091, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(cn.o());
                    n9c.X(textView, l8c.Bi, null);
                    frameLayout.addView(textView, mgf.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, mgf.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new s(ie0Var, zArr2, (byte) 22));
                    vd0 vd0Var2 = ie0Var.U;
                    vd0Var2.Q = linearLayout;
                    vd0Var2.R0 = true;
                    vd0Var2.q0 = false;
                    vd0Var2.show();
                    ie0Var.isLightStatusBar();
                    return;
                } else {
                    return;
                }
            case 8:
                du0 du0Var = (du0) this.b;
                cza czaVar = du0Var.J;
                e eVar = czaVar.a;
                if (view instanceof d2b) {
                    fi7 messageObject = ((d2b) view).getMessageObject();
                    if (czaVar.L.r1) {
                        if (czaVar.c(messageObject)) {
                            czaVar.g(messageObject);
                            return;
                        } else {
                            czaVar.e(messageObject);
                            return;
                        }
                    }
                    lwb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = du0Var.getContext();
                    int i1 = messageObject.i1();
                    gpb gpbVar = du0Var.a;
                    cqb a = cqb.a(du0Var.c);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                        i5 = cn.M(68.0f);
                    }
                    a.s += i5;
                    orCreateStoryViewer.G(context, i1, gpbVar, a);
                    return;
                }
                return;
            case 9:
                yk1 yk1Var = (yk1) this.b;
                ArrayList arrayList2 = yk1Var.c;
                b9c b9cVar = yk1Var.d;
                if (i >= 0 && i < arrayList2.size()) {
                    bj2 bj2Var = (bj2) arrayList2.get(i);
                    yk1Var.a(bj2Var.a(), true);
                    if (view.getLeft() < cn.M(24.0f) + b9cVar.getPaddingLeft()) {
                        b9cVar.C0(-((cn.M(48.0f) + b9cVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (b9cVar.getMeasuredWidth() - b9cVar.getPaddingRight()) - cn.M(24.0f)) {
                        b9cVar.C0(dg9.f(48.0f, b9cVar.getMeasuredWidth() - b9cVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    kyc kycVar = yk1Var.r;
                    if (kycVar != null) {
                        kycVar.a(bj2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ab2 ab2Var = (ab2) this.b;
                xa2 xa2Var = ab2Var.R;
                a52 a52Var = ab2Var.d;
                zo9 adapter = ab2Var.O.getAdapter();
                ya2 ya2Var = ab2Var.S;
                if (adapter == ya2Var) {
                    ArrayList arrayList3 = ya2Var.d;
                    int i14 = i - 1;
                    if (i14 >= 0 && i14 < arrayList3.size()) {
                        obj = arrayList3.get(i14);
                    }
                } else {
                    int S = xa2Var.S(i);
                    int Q = xa2Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = xa2Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof ui9) {
                    if (!hwc.h(a52Var.Q2).p()) {
                        if (a52Var.n1 != null) {
                            new z19(a52Var.n1, ab2Var.getContext(), a52Var.Q2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    ui9 ui9Var = (ui9) obj;
                    el.X(a52Var.Q2, a52Var.j0(), ui9Var.a(), new ww1(ab2Var, ui9Var, (byte) 7));
                    return;
                }
                return;
            case 11:
                te2 te2Var = (te2) this.b;
                boolean z4 = te2Var.s;
                if (te2Var.getParentActivity() != null) {
                    zo9 adapter2 = te2Var.b.getAdapter();
                    se2 se2Var = te2Var.e;
                    if (adapter2 == se2Var) {
                        chat = (TLRPC.Chat) se2Var.d.get(i);
                    } else {
                        int i15 = te2Var.K;
                        if (i >= i15 && i < te2Var.L) {
                            chat = (TLRPC.Chat) te2Var.w.get(i - i15);
                        } else {
                            chat = null;
                        }
                    }
                    if (chat != null) {
                        if (z4 && te2Var.h.linked_chat_id == 0) {
                            te2Var.m0(chat, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", chat.id);
                        te2Var.presentFragment(new yx1(bundle));
                        return;
                    } else if (i == te2Var.J) {
                        if (z4 && te2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{te2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat2 = te2Var.f;
                            if (chat2 != null) {
                                bundle2.putString("title", xo6.a0("GroupCreateDiscussionDefaultName", null, 2131749093, chat2.title));
                            }
                            jp5 jp5Var = new jp5(bundle2);
                            jp5Var.a0 = new le2(te2Var);
                            te2Var.presentFragment(jp5Var);
                            return;
                        } else if (!te2Var.w.isEmpty()) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) te2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(te2Var.getParentActivity());
                            if (z4) {
                                M0 = xo6.M0(2131751294, null);
                                a0 = xo6.a0("DiscussionUnlinkChannelAlert", null, 2131751295, chat3.title);
                            } else {
                                M0 = xo6.M0(2131751296, null);
                                a0 = xo6.a0("DiscussionUnlinkGroupAlert", null, 2131751293, chat3.title);
                            }
                            alertDialog$Builder2.a.V = M0;
                            alertDialog$Builder2.a.X = cn.W2(a0);
                            alertDialog$Builder2.j(xo6.M0(2131751297, null), new af1(te2Var, (byte) 25));
                            alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                            ef efVar = alertDialog$Builder2.a;
                            te2Var.showDialog(efVar);
                            TextView textView2 = (TextView) efVar.d(-1);
                            if (textView2 != null) {
                                n9c.X(textView2, l8c.k7, null);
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
                rh2 rh2Var = (rh2) this.b;
                ArrayList arrayList4 = rh2Var.n;
                if (i > 2) {
                    rd0 rd0Var = (rd0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList4.get(i - 3);
                    boolean contains = rh2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList5 = rh2Var.d;
                    String str2 = tL_availableReaction.reaction;
                    if (!contains) {
                        arrayList5.add(str2);
                    } else {
                        arrayList5.remove(str2);
                        if (rh2Var.d.isEmpty()) {
                            qh2 qh2Var = rh2Var.h;
                            if (qh2Var != null) {
                                qh2Var.q(2, arrayList4.size() + 1);
                            }
                            rh2Var.h0(2, true);
                        }
                    }
                    Switch r0 = rd0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    fl2 fl2Var = rd0Var.d;
                    if (fl2Var != null) {
                        fl2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                cj2 cj2Var = (cj2) this.b;
                uo9 uo9Var = cj2Var.u1;
                aj2 aj2Var = cj2Var.p1;
                if (aj2Var.d.get(i) != cj2Var.E1 && cj2Var.J1 == null) {
                    cj2Var.E1 = (bj2) aj2Var.d.get(i);
                    cj2Var.I0();
                    aj2Var.E(i);
                    cj2Var.b.postDelayed(new bi0(cj2Var, i, (byte) 2), 100L);
                    while (i5 < uo9Var.getChildCount()) {
                        sbc sbcVar = (sbc) uo9Var.getChildAt(i5);
                        if (sbcVar != view && (vubVar = sbcVar.N) != null) {
                            cn.r(vubVar);
                            sbcVar.N.run();
                        }
                        i5++;
                    }
                    if (!((bj2) aj2Var.d.get(i)).a.a) {
                        ((sbc) view).e();
                    }
                    cj2Var.Q0(true);
                    return;
                }
                return;
            case 14:
                uk2 uk2Var = (uk2) this.b;
                htc G = uk2Var.Y1.G(i - 1);
                if (G != null) {
                    u71 u71Var = uk2Var.T1;
                    if (!u71Var.h(G)) {
                        int i16 = G.d;
                        if (i16 == -1) {
                            uk2Var.Z1 = true;
                            u71Var.h = true;
                            uk2Var.Y1.O(true);
                            uk2Var.U0(true);
                            return;
                        }
                        int i17 = uk2.e2;
                        if (i16 == -2) {
                            uk2Var.Z1 = false;
                            u71Var.h = false;
                            uk2Var.Y1.O(true);
                            uk2Var.U0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 15:
                kyc kycVar2 = ((vp2) this.b).c;
                if (kycVar2 != null) {
                    kycVar2.a((rp2) rp2.a().get(i));
                    return;
                }
                return;
            case 16:
                cs2 cs2Var = (cs2) this.b;
                int i18 = cs2Var.R1.G(i - 1).d;
                if (i18 == 151) {
                    cs2Var.V0(false);
                    return;
                } else if (i18 == 150) {
                    cs2Var.V0(true);
                    return;
                } else {
                    return;
                }
            case 17:
                l13 l13Var = (l13) this.b;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((o13) view).d;
                p13 p13Var = l13Var.a;
                ga3 reactionsWindow = p13Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    nob.c(null, p13Var.c0, p13Var.z.getContext(), new pc2(l13Var, (byte) 12));
                    return;
                }
                n13 n13Var = p13Var.l;
                if (n13Var != null) {
                    n13Var.x(stickerSetCovered2.set, TextUtils.join("", p13Var.o));
                }
                p13Var.d();
                return;
            case 18:
                i33 i33Var = (i33) this.b;
                if (i33Var.f && i33Var.e) {
                    y62 y62Var = i33Var.d;
                    ArrayList arrayList6 = y62Var.e;
                    if (arrayList6 != null && i >= 0 && i < arrayList6.size()) {
                        O = (e33) y62Var.e.get(i);
                    }
                } else {
                    int S2 = i33Var.c.S(i);
                    int Q2 = i33Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = i33Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    i33Var.finishFragment();
                    if (O != null && (h33Var = i33Var.r) != null) {
                        h33Var.n0(O);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                h63 h63Var = (h63) this.b;
                uo9 uo9Var2 = h63Var.m1;
                if (i > 3) {
                    h63Var.X1 = (TLRPC.Peer) h63Var.S1.get(i - 4);
                    if (view instanceof mp5) {
                        ((mp5) view).c(true, true);
                    }
                    for (int i19 = 0; i19 < uo9Var2.getChildCount(); i19++) {
                        View childAt = uo9Var2.getChildAt(i19);
                        if (childAt != view && (childAt instanceof mp5)) {
                            ((mp5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 20:
                ce3 ce3Var = (ce3) this.b;
                ArrayList arrayList7 = ce3Var.n3;
                fe3 fe3Var = ce3Var.z3;
                if ((view instanceof vd3) && i >= 0 && i < arrayList7.size()) {
                    xd3 xd3Var = (xd3) arrayList7.get(i);
                    if (xd3Var != null) {
                        int i20 = xd3Var.h;
                        if (i20 >= 0) {
                            ce3Var.t3[i20] = !zArr[i20];
                            ce3Var.L1(true);
                            return;
                        } else if (i20 == -2) {
                            fe3Var.presentFragment(new DataAutoDownloadActivity(ce3Var.j3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof c5c) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(fe3Var.getParentActivity());
                    alertDialog$Builder3.a.V = xo6.M0(2131745647, null);
                    alertDialog$Builder3.a.X = xo6.M0(2131745648, null);
                    alertDialog$Builder3.j(xo6.M0(2131745676, null), new yd3(ce3Var));
                    alertDialog$Builder3.g(xo6.M0(2131752532, null), null);
                    ef efVar2 = alertDialog$Builder3.a;
                    fe3Var.showDialog(efVar2);
                    TextView textView3 = (TextView) efVar2.d(-1);
                    if (textView3 != null) {
                        n9c.X(textView3, l8c.k7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 21:
                ((vo3) this.b).i((dn3) view, false);
                return;
            case 22:
                es3 es3Var = (es3) this.b;
                if (view instanceof qs5) {
                    qs5 qs5Var = (qs5) view;
                    if (qs5Var.I) {
                        pp3 pp3Var = es3Var.Y;
                        if (pp3Var != null) {
                            pp3Var.a.q5(qs5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                pp3 pp3Var2 = es3Var.Y;
                if (pp3Var2 != null) {
                    gq3 gq3Var = pp3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (gq3Var.q2) {
                        if (gq3Var.P5(longValue2)) {
                            if (!gq3Var.N2.isEmpty()) {
                                gq3Var.t3(longValue2, gq3Var.H2(longValue2, null));
                                gq3Var.G5();
                                aVar = ((e) gq3Var).actionBar;
                                aVar.s(true);
                                return;
                            }
                            gq3Var.r3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (km3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    gq3Var.m3();
                    if (cn.S1() && gq3Var.i0 != null) {
                        int i21 = 0;
                        while (true) {
                            fq3[] fq3VarArr = gq3Var.i0;
                            if (i21 < fq3VarArr.length) {
                                lo3 lo3Var = fq3VarArr[i21].d;
                                gq3Var.u2.a = longValue2;
                                lo3Var.s = longValue2;
                                i21++;
                            } else {
                                int i22 = pq7.A5;
                                gq3Var.O5(512, true);
                            }
                        }
                    }
                    if (gq3Var.s2 != null) {
                        if (gq3Var.getMessagesController().C(bundle3, gq3Var, null, null)) {
                            gq3Var.getNotificationCenter().k(4, new Object[0]);
                            gq3Var.presentFragment(new yx1(bundle3));
                            return;
                        }
                        return;
                    } else if (gq3Var.getMessagesController().C(bundle3, gq3Var, null, null)) {
                        gq3Var.presentFragment(new yx1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 23:
                m34 m34Var = (m34) this.b;
                d44 d44Var = m34Var.r;
                Object E = m34Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                gyc gycVar = d44Var.x1;
                if (gycVar != null) {
                    gycVar.g(botInlineResult, document, Boolean.TRUE);
                }
                d44Var.dismiss();
                return;
            case 24:
                s34 s34Var = (s34) this.b;
                d44 d44Var2 = s34Var.s;
                r34 r34Var = s34Var.c;
                if (i >= 0) {
                    s34Var.d.getClass();
                    if (RecyclerView.X(view).f != 4) {
                        ArrayList arrayList8 = r34Var.s;
                        ArrayList arrayList9 = r34Var.w;
                        if (i < arrayList8.size()) {
                            document2 = (TLRPC.Document) r34Var.s.get(i);
                        }
                        if (document2 == d44Var2.n1) {
                            z61 z61Var = d44Var2.y1;
                            if (z61Var != null) {
                                z61Var.run();
                            }
                            d44Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList9.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList9.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof g34) && (rnVar = ((g34) view).d) != null) {
                            document2 = rnVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = rn.e(d44Var2.a, longValue);
                        }
                        if (document2 != null) {
                            gyc gycVar2 = d44Var2.x1;
                            if (gycVar2 != null) {
                                gycVar2.g(r34Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            d44Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                p94 p94Var = ((a84) this.b).J;
                int i23 = p94Var.g1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList10 = new ArrayList();
                    e eVar2 = p94Var.c2;
                    ArrayList arrayList11 = x57.e0(i23).w0[1];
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
                    x57.e0(i23).g1(true, true);
                    Context context2 = p94Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = p94Var.d2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    o54 o54Var = new o54(eVar2, context2, resourceProvider, arrayList10);
                    if (i4 >= 0) {
                        o54Var.H1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(o54Var);
                        return;
                    } else {
                        o54Var.show();
                        return;
                    }
                }
                return;
            case 26:
                p94 p94Var2 = ((h94) this.b).w;
                p94Var2.x1.g(new jrc(p94Var2.getContext(), new l74(p94Var2), p94Var2.B1, p94Var2.C1, p94Var2.D1, (TLRPC.StickerSetCovered) view.getTag(), p94Var2.d2));
                return;
            case 27:
                ((dn4) this.b).m0(i, view);
                return;
            case 28:
                a(i, view);
                return;
            default:
                un4 un4Var = (un4) this.b;
                ArrayList arrayList12 = un4Var.Y1;
                int i24 = i - 1;
                if (i24 >= 0 && i24 < arrayList12.size()) {
                    yn4 yn4Var = (yn4) arrayList12.get(i24);
                    int i25 = yn4Var.a;
                    if (i25 == 7) {
                        un4Var.dismiss();
                        un4Var.q1.presentFragment(new dn4(un4Var.S1, yn4Var.m));
                        return;
                    } else if (i25 == 8) {
                        un4Var.U0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
