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
public final class t implements in9 {
    public final byte a;
    public final Object b;

    public t(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        wn4 wn4Var;
        eo4 eo4Var = (eo4) this.b;
        if (eo4Var.getParentActivity() != null && (wn4Var = (wn4) eo4Var.T.get(i)) != null) {
            View.OnClickListener onClickListener = wn4Var.c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return;
            }
            int i2 = wn4Var.a;
            if (i2 == 1) {
                vuc vucVar = (vuc) view;
                eo4Var.J0(wn4Var, vucVar.getName(), vucVar.getCurrentObject(), wn4Var.g);
            } else if (i2 == 7) {
                jn4 jn4Var = new jn4(eo4Var, wn4Var, (byte) 0);
                if (eo4Var.c.x.f) {
                    eo4Var.G0(jn4Var, false);
                } else {
                    jn4Var.run();
                }
            } else if (i2 == 8 || (i2 == 4 && wn4Var.k == 2131232045)) {
                ip7 ip7Var = eo4Var.r;
                boolean z = eo4Var.s;
                sz0 sz0Var = sz0.APP_ERROR;
                if (z && eo4Var.c.x.f) {
                    float f = -eo4Var.U;
                    eo4Var.U = f;
                    cn.E3(f, view, null);
                    sz0Var.a();
                    eo4Var.w = true;
                    ss5 ss5Var = eo4Var.V;
                    if ((ss5Var != null && ss5Var.c0) || !(eo4Var.fragmentView instanceof FrameLayout)) {
                        return;
                    }
                    ss5 ss5Var2 = new ss5(eo4Var.getParentActivity(), 1);
                    ss5Var2.r(true);
                    ss5Var2.d = 2300L;
                    ss5Var2.a0 = true;
                    ss5Var2.e = true;
                    ss5Var2.o(11.0f, 6.0f, 11.0f, 7.0f);
                    ss5Var2.y0 = -cn.M(10.0f);
                    eo4Var.V = ss5Var2;
                    ss5Var2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                    ss5Var2.l(eo4Var.getBaseSimpleGlass().c, null);
                    ss5Var2.v(uo6.M0(2131750698, null));
                    ss5Var2.u0 = new pi(ss5Var2, (byte) 2);
                    ((FrameLayout) eo4Var.fragmentView).addView(ss5Var2, eff.e(-1, 150, 55));
                    ss5Var2.A(eo4Var.c, true);
                    return;
                }
                if (!TextUtils.isEmpty(eo4Var.x) || !TextUtils.isEmpty(ip7Var.b)) {
                    int i3 = eo4Var.H;
                    int i4 = cq7.A5;
                    if ((i3 & (-1537)) == 0 && eo4Var.K.isEmpty() && !eo4Var.J.isEmpty()) {
                        eo4Var.G0(new gn4(eo4Var, (byte) 1), false);
                        return;
                    }
                }
                float f2 = -eo4Var.U;
                eo4Var.U = f2;
                cn.E3(f2, view, null);
                sz0Var.a();
                if (TextUtils.isEmpty(eo4Var.x) && TextUtils.isEmpty(ip7Var.b)) {
                    bxb.v(null, 2131750685, b61.b0(eo4Var), null);
                    return;
                }
                int i5 = eo4Var.H;
                int i6 = cq7.A5;
                if ((i5 & (-1537)) != 0) {
                    if (!eo4Var.K.isEmpty()) {
                        bxb.v(null, 2131750682, b61.b0(eo4Var), null);
                    } else {
                        bxb.v(null, 2131750683, b61.b0(eo4Var), null);
                    }
                } else if (eo4Var.J.isEmpty()) {
                    bxb.v(null, 2131750686, b61.b0(eo4Var), null);
                } else {
                    bxb.v(null, 2131750684, b61.b0(eo4Var), null);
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
        tsb tsbVar;
        f33 f33Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        rn rnVar;
        z6c resourceProvider;
        TLRPC.StickerSet stickerSet2;
        int i2 = 3;
        int i3 = 4;
        int i4 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r14 = null;
        r14 = null;
        c33 O = null;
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
                        e4b e4bVar = fdVar.c;
                        if (e4bVar.L) {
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
                                    pl4.v(1, e);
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
                                cq7.w1(i6).d4.edit().putString("agentRecentModels_" + str, f).apply();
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
                            e4bVar.a(true);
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
                        ((a4c) view).setChecked(z);
                        duVar.c = true;
                        return;
                    } else if (b == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = duVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((a4c) view).setChecked(z2);
                        duVar.c = true;
                        return;
                    } else if (b == 7) {
                        if (!duVar.getUserConfig().p() && !duVar.getMessagesController().r4.a1.f && !duVar.d.archive_and_mute_new_noncontact_peers) {
                            m51 m51Var = new m51(duVar.getParentActivity(), duVar.getResourceProvider());
                            m51Var.b.setText(cn.R2(uo6.M0(2131743315, null), d7c.pj, 0, new b1(duVar, (byte) 21), null));
                            m51Var.b.setSingleLine(false);
                            m51Var.b.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
                            m51Var.a.setImageResource(2131232377);
                            u51.g(duVar, m51Var, 3500).j();
                            int i9 = -duVar.e;
                            duVar.e = i9;
                            cn.E3(i9, view, null);
                            sz0.APP_ERROR.a();
                            return;
                        }
                        TLRPC.GlobalPrivacySettings globalPrivacySettings3 = duVar.d;
                        boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                        globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                        ((a4c) view).setChecked(z3);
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
                    jnb jnbVar = new jnb(iuVar.getParentActivity(), iuVar, inputStickerSet, null, null, null);
                    jnbVar.V1 = new gu(iuVar, view, stickerSetCovered);
                    iuVar.showDialog(jnbVar);
                    return;
                }
                return;
            case 6:
                g6a g6aVar = (g6a) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(g6aVar.getParentActivity());
                    alertDialog$Builder.a.V = uo6.M0(2131753875, null);
                    alertDialog$Builder.e(new CharSequence[]{uo6.M0(2131753874, null), uo6.M0(2131753873, null)}, new j50(g6aVar, (byte) 0));
                    g6aVar.showDialog(alertDialog$Builder.a);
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
                        ie0Var.v0(true, true, true);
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
                    frameLayout.setBackground(v6c.f(d7c.xi, 8.0f));
                    TextView textView = new TextView(ie0Var.getParentActivity());
                    yw2.q(14.0f, 1, 2131745094, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(cn.o());
                    f8c.X(textView, d7c.Bi, null);
                    frameLayout.addView(textView, eff.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, eff.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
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
                cu0 cu0Var = (cu0) this.b;
                cya cyaVar = cu0Var.J;
                e eVar = cyaVar.a;
                if (view instanceof d1b) {
                    qh7 messageObject = ((d1b) view).getMessageObject();
                    if (cyaVar.L.r1) {
                        if (cyaVar.c(messageObject)) {
                            cyaVar.g(messageObject);
                            return;
                        } else {
                            cyaVar.e(messageObject);
                            return;
                        }
                    }
                    nvb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = cu0Var.getContext();
                    int i1 = messageObject.i1();
                    hob hobVar = cu0Var.a;
                    cpb a = cpb.a(cu0Var.c);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                        i5 = cn.M(68.0f);
                    }
                    a.s += i5;
                    orCreateStoryViewer.G(context, i1, hobVar, a);
                    return;
                }
                return;
            case 9:
                wk1 wk1Var = (wk1) this.b;
                ArrayList arrayList2 = wk1Var.c;
                t7c t7cVar = wk1Var.d;
                if (i >= 0 && i < arrayList2.size()) {
                    zi2 zi2Var = (zi2) arrayList2.get(i);
                    wk1Var.a(zi2Var.a(), true);
                    if (view.getLeft() < cn.M(24.0f) + t7cVar.getPaddingLeft()) {
                        t7cVar.C0(-((cn.M(48.0f) + t7cVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (t7cVar.getMeasuredWidth() - t7cVar.getPaddingRight()) - cn.M(24.0f)) {
                        t7cVar.C0(hd9.f(48.0f, t7cVar.getMeasuredWidth() - t7cVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    cxc cxcVar = wk1Var.r;
                    if (cxcVar != null) {
                        cxcVar.a(zi2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ya2 ya2Var = (ya2) this.b;
                va2 va2Var = ya2Var.R;
                y42 y42Var = ya2Var.d;
                zn9 adapter = ya2Var.O.getAdapter();
                wa2 wa2Var = ya2Var.S;
                if (adapter == wa2Var) {
                    ArrayList arrayList3 = wa2Var.d;
                    int i14 = i - 1;
                    if (i14 >= 0 && i14 < arrayList3.size()) {
                        obj = arrayList3.get(i14);
                    }
                } else {
                    int S = va2Var.S(i);
                    int Q = va2Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = va2Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof uh9) {
                    if (!yuc.h(y42Var.Q2).p()) {
                        if (y42Var.n1 != null) {
                            new a19(y42Var.n1, ya2Var.getContext(), y42Var.Q2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    uh9 uh9Var = (uh9) obj;
                    el.X(y42Var.Q2, y42Var.j0(), uh9Var.a(), new uw1(ya2Var, uh9Var, (byte) 7));
                    return;
                }
                return;
            case 11:
                se2 se2Var = (se2) this.b;
                boolean z4 = se2Var.s;
                if (se2Var.getParentActivity() != null) {
                    zn9 adapter2 = se2Var.b.getAdapter();
                    re2 re2Var = se2Var.e;
                    if (adapter2 == re2Var) {
                        chat = (TLRPC.Chat) re2Var.d.get(i);
                    } else {
                        int i15 = se2Var.K;
                        if (i >= i15 && i < se2Var.L) {
                            chat = (TLRPC.Chat) se2Var.w.get(i - i15);
                        } else {
                            chat = null;
                        }
                    }
                    if (chat != null) {
                        if (z4 && se2Var.h.linked_chat_id == 0) {
                            se2Var.m0(chat, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", chat.id);
                        se2Var.presentFragment(new wx1(bundle));
                        return;
                    } else if (i == se2Var.J) {
                        if (z4 && se2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{se2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat2 = se2Var.f;
                            if (chat2 != null) {
                                bundle2.putString("title", uo6.a0("GroupCreateDiscussionDefaultName", null, 2131749096, chat2.title));
                            }
                            fp5 fp5Var = new fp5(bundle2);
                            fp5Var.a0 = new ke2(se2Var);
                            se2Var.presentFragment(fp5Var);
                            return;
                        } else if (!se2Var.w.isEmpty()) {
                            TLRPC.Chat chat3 = (TLRPC.Chat) se2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(se2Var.getParentActivity());
                            if (z4) {
                                M0 = uo6.M0(2131751294, null);
                                a0 = uo6.a0("DiscussionUnlinkChannelAlert", null, 2131751295, chat3.title);
                            } else {
                                M0 = uo6.M0(2131751296, null);
                                a0 = uo6.a0("DiscussionUnlinkGroupAlert", null, 2131751293, chat3.title);
                            }
                            alertDialog$Builder2.a.V = M0;
                            alertDialog$Builder2.a.X = cn.W2(a0);
                            alertDialog$Builder2.j(uo6.M0(2131751297, null), new ye1(se2Var, (byte) 25));
                            alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                            ef efVar = alertDialog$Builder2.a;
                            se2Var.showDialog(efVar);
                            TextView textView2 = (TextView) efVar.d(-1);
                            if (textView2 != null) {
                                f8c.X(textView2, d7c.k7, null);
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
                ph2 ph2Var = (ph2) this.b;
                ArrayList arrayList4 = ph2Var.n;
                if (i > 2) {
                    rd0 rd0Var = (rd0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList4.get(i - 3);
                    boolean contains = ph2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList5 = ph2Var.d;
                    String str2 = tL_availableReaction.reaction;
                    if (!contains) {
                        arrayList5.add(str2);
                    } else {
                        arrayList5.remove(str2);
                        if (ph2Var.d.isEmpty()) {
                            oh2 oh2Var = ph2Var.h;
                            if (oh2Var != null) {
                                oh2Var.q(2, arrayList4.size() + 1);
                            }
                            ph2Var.h0(2, true);
                        }
                    }
                    Switch r0 = rd0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    dl2 dl2Var = rd0Var.d;
                    if (dl2Var != null) {
                        dl2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                aj2 aj2Var = (aj2) this.b;
                un9 un9Var = aj2Var.u1;
                yi2 yi2Var = aj2Var.p1;
                if (yi2Var.d.get(i) != aj2Var.E1 && aj2Var.J1 == null) {
                    aj2Var.E1 = (zi2) yi2Var.d.get(i);
                    aj2Var.I0();
                    yi2Var.E(i);
                    aj2Var.b.postDelayed(new bi0(aj2Var, i, (byte) 2), 100L);
                    while (i5 < un9Var.getChildCount()) {
                        jac jacVar = (jac) un9Var.getChildAt(i5);
                        if (jacVar != view && (tsbVar = jacVar.N) != null) {
                            cn.r(tsbVar);
                            jacVar.N.run();
                        }
                        i5++;
                    }
                    if (!((zi2) yi2Var.d.get(i)).a.a) {
                        ((jac) view).e();
                    }
                    aj2Var.Q0(true);
                    return;
                }
                return;
            case 14:
                sk2 sk2Var = (sk2) this.b;
                yrc G = sk2Var.Y1.G(i - 1);
                if (G != null) {
                    s71 s71Var = sk2Var.T1;
                    if (!s71Var.h(G)) {
                        int i16 = G.d;
                        if (i16 == -1) {
                            sk2Var.Z1 = true;
                            s71Var.h = true;
                            sk2Var.Y1.O(true);
                            sk2Var.U0(true);
                            return;
                        }
                        int i17 = sk2.e2;
                        if (i16 == -2) {
                            sk2Var.Z1 = false;
                            s71Var.h = false;
                            sk2Var.Y1.O(true);
                            sk2Var.U0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 15:
                cxc cxcVar2 = ((tp2) this.b).c;
                if (cxcVar2 != null) {
                    cxcVar2.a((pp2) pp2.a().get(i));
                    return;
                }
                return;
            case 16:
                as2 as2Var = (as2) this.b;
                int i18 = as2Var.R1.G(i - 1).d;
                if (i18 == 151) {
                    as2Var.V0(false);
                    return;
                } else if (i18 == 150) {
                    as2Var.V0(true);
                    return;
                } else {
                    return;
                }
            case 17:
                j13 j13Var = (j13) this.b;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((m13) view).d;
                n13 n13Var = j13Var.a;
                ea3 reactionsWindow = n13Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    onb.c(null, n13Var.c0, n13Var.z.getContext(), new nc2(j13Var, (byte) 12));
                    return;
                }
                l13 l13Var = n13Var.l;
                if (l13Var != null) {
                    l13Var.x(stickerSetCovered2.set, TextUtils.join("", n13Var.o));
                }
                n13Var.d();
                return;
            case 18:
                g33 g33Var = (g33) this.b;
                if (g33Var.f && g33Var.e) {
                    w62 w62Var = g33Var.d;
                    ArrayList arrayList6 = w62Var.e;
                    if (arrayList6 != null && i >= 0 && i < arrayList6.size()) {
                        O = (c33) w62Var.e.get(i);
                    }
                } else {
                    int S2 = g33Var.c.S(i);
                    int Q2 = g33Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = g33Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    g33Var.finishFragment();
                    if (O != null && (f33Var = g33Var.r) != null) {
                        f33Var.n0(O);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                f63 f63Var = (f63) this.b;
                un9 un9Var2 = f63Var.m1;
                if (i > 3) {
                    f63Var.X1 = (TLRPC.Peer) f63Var.S1.get(i - 4);
                    if (view instanceof ip5) {
                        ((ip5) view).c(true, true);
                    }
                    for (int i19 = 0; i19 < un9Var2.getChildCount(); i19++) {
                        View childAt = un9Var2.getChildAt(i19);
                        if (childAt != view && (childAt instanceof ip5)) {
                            ((ip5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 20:
                ae3 ae3Var = (ae3) this.b;
                ArrayList arrayList7 = ae3Var.n3;
                de3 de3Var = ae3Var.z3;
                if ((view instanceof td3) && i >= 0 && i < arrayList7.size()) {
                    vd3 vd3Var = (vd3) arrayList7.get(i);
                    if (vd3Var != null) {
                        int i20 = vd3Var.h;
                        if (i20 >= 0) {
                            ae3Var.t3[i20] = !zArr[i20];
                            ae3Var.M1(true);
                            return;
                        } else if (i20 == -2) {
                            de3Var.presentFragment(new DataAutoDownloadActivity(ae3Var.j3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof w3c) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(de3Var.getParentActivity());
                    alertDialog$Builder3.a.V = uo6.M0(2131745650, null);
                    alertDialog$Builder3.a.X = uo6.M0(2131745651, null);
                    alertDialog$Builder3.j(uo6.M0(2131745679, null), new wd3(ae3Var));
                    alertDialog$Builder3.g(uo6.M0(2131752532, null), null);
                    ef efVar2 = alertDialog$Builder3.a;
                    de3Var.showDialog(efVar2);
                    TextView textView3 = (TextView) efVar2.d(-1);
                    if (textView3 != null) {
                        f8c.X(textView3, d7c.k7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 21:
                ((to3) this.b).i((bn3) view, false);
                return;
            case 22:
                cs3 cs3Var = (cs3) this.b;
                if (view instanceof ms5) {
                    ms5 ms5Var = (ms5) view;
                    if (ms5Var.I) {
                        np3 np3Var = cs3Var.Y;
                        if (np3Var != null) {
                            np3Var.a.q5(ms5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                np3 np3Var2 = cs3Var.Y;
                if (np3Var2 != null) {
                    eq3 eq3Var = np3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (eq3Var.q2) {
                        if (eq3Var.P5(longValue2)) {
                            if (!eq3Var.N2.isEmpty()) {
                                eq3Var.t3(longValue2, eq3Var.H2(longValue2, null));
                                eq3Var.G5();
                                aVar = ((e) eq3Var).actionBar;
                                aVar.t(true);
                                return;
                            }
                            eq3Var.r3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (im3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    eq3Var.m3();
                    if (cn.S1() && eq3Var.i0 != null) {
                        int i21 = 0;
                        while (true) {
                            dq3[] dq3VarArr = eq3Var.i0;
                            if (i21 < dq3VarArr.length) {
                                jo3 jo3Var = dq3VarArr[i21].d;
                                eq3Var.u2.a = longValue2;
                                jo3Var.s = longValue2;
                                i21++;
                            } else {
                                int i22 = cq7.A5;
                                eq3Var.O5(512, true);
                            }
                        }
                    }
                    if (eq3Var.s2 != null) {
                        if (eq3Var.getMessagesController().C(bundle3, eq3Var, null, null)) {
                            eq3Var.getNotificationCenter().k(4, new Object[0]);
                            eq3Var.presentFragment(new wx1(bundle3));
                            return;
                        }
                        return;
                    } else if (eq3Var.getMessagesController().C(bundle3, eq3Var, null, null)) {
                        eq3Var.presentFragment(new wx1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 23:
                k34 k34Var = (k34) this.b;
                b44 b44Var = k34Var.r;
                Object E = k34Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                ywc ywcVar = b44Var.x1;
                if (ywcVar != null) {
                    ywcVar.g(botInlineResult, document, Boolean.TRUE);
                }
                b44Var.dismiss();
                return;
            case 24:
                q34 q34Var = (q34) this.b;
                b44 b44Var2 = q34Var.s;
                p34 p34Var = q34Var.c;
                if (i >= 0) {
                    q34Var.d.getClass();
                    if (RecyclerView.X(view).f != 4) {
                        ArrayList arrayList8 = p34Var.s;
                        ArrayList arrayList9 = p34Var.w;
                        if (i < arrayList8.size()) {
                            document2 = (TLRPC.Document) p34Var.s.get(i);
                        }
                        if (document2 == b44Var2.n1) {
                            x61 x61Var = b44Var2.y1;
                            if (x61Var != null) {
                                x61Var.run();
                            }
                            b44Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList9.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList9.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof e34) && (rnVar = ((e34) view).d) != null) {
                            document2 = rnVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = rn.e(b44Var2.a, longValue);
                        }
                        if (document2 != null) {
                            ywc ywcVar2 = b44Var2.x1;
                            if (ywcVar2 != null) {
                                ywcVar2.g(p34Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            b44Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                n94 n94Var = ((y74) this.b).J;
                int i23 = n94Var.g1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList10 = new ArrayList();
                    e eVar2 = n94Var.c2;
                    ArrayList arrayList11 = i57.e0(i23).w0[1];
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
                    i57.e0(i23).g1(true, true);
                    Context context2 = n94Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = n94Var.d2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    m54 m54Var = new m54(eVar2, context2, resourceProvider, arrayList10);
                    if (i4 >= 0) {
                        m54Var.H1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(m54Var);
                        return;
                    } else {
                        m54Var.show();
                        return;
                    }
                }
                return;
            case 26:
                n94 n94Var2 = ((f94) this.b).w;
                n94Var2.x1.g(new aqc(n94Var2.getContext(), new j74(n94Var2), n94Var2.B1, n94Var2.C1, n94Var2.D1, (TLRPC.StickerSetCovered) view.getTag(), n94Var2.d2));
                return;
            case 27:
                ((bn4) this.b).m0(i, view);
                return;
            case 28:
                a(i, view);
                return;
            default:
                sn4 sn4Var = (sn4) this.b;
                ArrayList arrayList12 = sn4Var.Y1;
                int i24 = i - 1;
                if (i24 >= 0 && i24 < arrayList12.size()) {
                    wn4 wn4Var = (wn4) arrayList12.get(i24);
                    int i25 = wn4Var.a;
                    if (i25 == 7) {
                        sn4Var.dismiss();
                        sn4Var.q1.presentFragment(new bn4(sn4Var.S1, wn4Var.m));
                        return;
                    } else if (i25 == 8) {
                        sn4Var.U0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
