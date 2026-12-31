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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.q;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.ProfileActivity;
public final class t implements fb9 {
    public final byte a;
    public final Object b;

    public t(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        th4 th4Var;
        yh4 yh4Var = (yh4) this.b;
        if (yh4Var.getParentActivity() != null && (th4Var = (th4) yh4Var.T.get(i)) != null) {
            View.OnClickListener onClickListener = th4Var.c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return;
            }
            int i2 = th4Var.a;
            if (i2 == 1) {
                whf whfVar = (whf) view;
                yh4Var.J0(th4Var, whfVar.getName(), whfVar.getCurrentObject(), th4Var.g);
            } else if (i2 == 7) {
                hh4 hh4Var = new hh4(yh4Var, th4Var, (byte) 0);
                if (yh4Var.c.x.f) {
                    yh4Var.F0(hh4Var, false);
                } else {
                    hh4Var.run();
                }
            } else if (i2 == 8 || (i2 == 4 && th4Var.k == 2131232045)) {
                mf7 mf7Var = yh4Var.r;
                boolean z = yh4Var.s;
                dy0 dy0Var = dy0.APP_ERROR;
                if (z && yh4Var.c.x.f) {
                    float f = -yh4Var.U;
                    yh4Var.U = f;
                    pm.F3(f, view, null);
                    dy0Var.a();
                    yh4Var.w = true;
                    wj5 wj5Var = yh4Var.V;
                    if ((wj5Var != null && wj5Var.c0) || !(yh4Var.fragmentView instanceof FrameLayout)) {
                        return;
                    }
                    wj5 wj5Var2 = new wj5(yh4Var.getParentActivity(), 1);
                    wj5Var2.r(true);
                    wj5Var2.d = 2300L;
                    wj5Var2.a0 = true;
                    wj5Var2.e = true;
                    wj5Var2.o(11.0f, 6.0f, 11.0f, 7.0f);
                    wj5Var2.y0 = -pm.M(10.0f);
                    yh4Var.V = wj5Var2;
                    wj5Var2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                    wj5Var2.l(yh4Var.getBaseSimpleGlass().c, null);
                    wj5Var2.v(rf6.M0(2131750698, null));
                    wj5Var2.u0 = new pi(wj5Var2, (byte) 2);
                    ((FrameLayout) yh4Var.fragmentView).addView(wj5Var2, g2i.e(-1, 150, 55));
                    wj5Var2.A(yh4Var.c, true);
                    return;
                }
                if (!TextUtils.isEmpty(yh4Var.x) || !TextUtils.isEmpty(mf7Var.b)) {
                    int i3 = yh4Var.H;
                    int i4 = gg7.A5;
                    if ((i3 & (-1537)) == 0 && yh4Var.K.isEmpty() && !yh4Var.J.isEmpty()) {
                        yh4Var.F0(new fh4(yh4Var, (byte) 1), false);
                        return;
                    }
                }
                float f2 = -yh4Var.U;
                yh4Var.U = f2;
                pm.F3(f2, view, null);
                dy0Var.a();
                if (TextUtils.isEmpty(yh4Var.x) && TextUtils.isEmpty(mf7Var.b)) {
                    loa.v(null, 2131750685, j41.b0(yh4Var), null);
                    return;
                }
                int i5 = yh4Var.H;
                int i6 = gg7.A5;
                if ((i5 & (-1537)) != 0) {
                    if (!yh4Var.K.isEmpty()) {
                        loa.v(null, 2131750682, j41.b0(yh4Var), null);
                    } else {
                        loa.v(null, 2131750683, j41.b0(yh4Var), null);
                    }
                } else if (yh4Var.J.isEmpty()) {
                    loa.v(null, 2131750686, j41.b0(yh4Var), null);
                } else {
                    loa.v(null, 2131750684, j41.b0(yh4Var), null);
                }
            }
        }
    }

    @Override
    public final void f(int i, View view) {
        rzc rzcVar;
        q6c q6cVar;
        gd0 gd0Var;
        iqb iqbVar;
        String M0;
        String a0;
        ocb ocbVar;
        ry2 ry2Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        en enVar;
        wue resourceProvider;
        rzc rzcVar2;
        int i2 = 3;
        int i3 = 4;
        int i4 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        pmb pmbVar = null;
        r15 = null;
        r15 = null;
        oy2 O = null;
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
                dd ddVar = ((zc) this.b).w;
                zc zcVar = ddVar.H;
                if (i >= 0) {
                    ArrayList arrayList = ddVar.V;
                    if (i < arrayList.size() && ((ad) arrayList.get(i)).b != null) {
                        tfd tfdVar = ((ad) arrayList.get(i)).b;
                        oc ocVar = ddVar.y;
                        yoa yoaVar = ddVar.c;
                        if (yoaVar.L) {
                            agd agdVar = (agd) ocVar.h;
                            int i6 = ocVar.a;
                            String str = ddVar.I;
                            if (!TextUtils.isEmpty(str) && tfdVar != null && !TextUtils.isEmpty(tfdVar.id)) {
                                ArrayList e = ocVar.e(str);
                                for (int size = e.size() - 1; size >= 0; size--) {
                                    if (TextUtils.equals(((tfd) e.get(size)).id, tfdVar.id)) {
                                        e.remove(size);
                                    }
                                }
                                e.add(0, tfdVar);
                                while (e.size() > 4) {
                                    of4.w(1, e);
                                }
                                int size2 = e.size();
                                int i7 = 0;
                                while (i7 < size2) {
                                    Object obj2 = e.get(i7);
                                    i7++;
                                    i3 += ((tfd) obj2).getObjectSize();
                                }
                                SerializedData serializedData = new SerializedData(i3);
                                serializedData.writeInt32(e.size());
                                int size3 = e.size();
                                int i8 = 0;
                                while (i8 < size3) {
                                    Object obj3 = e.get(i8);
                                    i8++;
                                    ((tfd) obj3).serializeToStream(serializedData);
                                }
                                String f = Utilities.f(serializedData.toByteArray());
                                serializedData.cleanup();
                                gg7.w1(i6).d4.edit().putString("agentRecentModels_" + str, f).apply();
                            }
                            if (agdVar == null || !TextUtils.equals(agdVar.model, tfdVar.id)) {
                                ddVar.P = tfdVar.id;
                                zcVar.c.f();
                                agd agdVar2 = (agd) ocVar.h;
                                if (agdVar2 != null) {
                                    agdVar2.model = tfdVar.id;
                                    agdVar2.model_name = tfdVar.name;
                                    agdVar2.effort_supported = tfdVar.effort_supported;
                                    ocVar.i();
                                }
                                ?? tLMethod = new TLMethod();
                                tLMethod.model = tfdVar.id;
                                ConnectionsManager.getInstance(i6).sendRequestTyped(tLMethod, new mc((byte) 0), new nc(ocVar, (byte) 2));
                            }
                            if (zcVar.a.isFocused()) {
                                pm.x1(zcVar.a);
                            }
                            yoaVar.a(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                pt ptVar = (pt) this.b;
                if (i >= 0 && i < ptVar.h.size()) {
                    byte b = ((ot) ptVar.h.get(i)).d;
                    if (b == 1) {
                        qyb qybVar = ptVar.d;
                        boolean z = !qybVar.keep_archived_unmuted;
                        qybVar.keep_archived_unmuted = z;
                        ((vre) view).setChecked(z);
                        ptVar.c = true;
                        return;
                    } else if (b == 4) {
                        qyb qybVar2 = ptVar.d;
                        boolean z2 = !qybVar2.keep_archived_folders;
                        qybVar2.keep_archived_folders = z2;
                        ((vre) view).setChecked(z2);
                        ptVar.c = true;
                        return;
                    } else if (b == 7) {
                        if (!ptVar.getUserConfig().p() && !ptVar.getMessagesController().r4.d1.f && !ptVar.d.archive_and_mute_new_noncontact_peers) {
                            u31 u31Var = new u31(ptVar.getParentActivity(), ptVar.getResourceProvider());
                            u31Var.b.setText(pm.S2(rf6.M0(2131743279, null), ave.pj, 0, new b1(ptVar, (byte) 21), null));
                            u31Var.b.setSingleLine(false);
                            u31Var.b.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
                            u31Var.a.setImageResource(2131232377);
                            c41.g(ptVar, u31Var, 3500).j();
                            int i9 = -ptVar.e;
                            ptVar.e = i9;
                            pm.F3(i9, view, null);
                            dy0.APP_ERROR.a();
                            return;
                        }
                        qyb qybVar3 = ptVar.d;
                        boolean z3 = !qybVar3.archive_and_mute_new_noncontact_peers;
                        qybVar3.archive_and_mute_new_noncontact_peers = z3;
                        ((vre) view).setChecked(z3);
                        ptVar.c = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                tt ttVar = (tt) this.b;
                if (i >= ttVar.y && i < ttVar.H && ttVar.getParentActivity() != null) {
                    szc szcVar = (szc) ttVar.h.get(i - ttVar.y);
                    if (szcVar.set.id != 0) {
                        ?? tLObject = new TLObject();
                        rzcVar = szcVar.set;
                        tLObject.id = rzcVar.id;
                        q6cVar = tLObject;
                    } else {
                        ?? tLObject2 = new TLObject();
                        rzcVar = szcVar.set;
                        tLObject2.short_name = rzcVar.short_name;
                        q6cVar = tLObject2;
                    }
                    q6c q6cVar2 = q6cVar;
                    q6cVar2.access_hash = rzcVar.access_hash;
                    l7b l7bVar = new l7b(ttVar.getParentActivity(), ttVar, q6cVar2, null, null, null);
                    l7bVar.V1 = new f17(ttVar, view, szcVar, (byte) 7);
                    ttVar.showDialog(l7bVar);
                    return;
                }
                return;
            case 6:
                lt9 lt9Var = (lt9) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lt9Var.getParentActivity());
                    alertDialog$Builder.a.V = rf6.M0(2131753875, null);
                    alertDialog$Builder.e(new CharSequence[]{rf6.M0(2131753874, null), rf6.M0(2131753873, null)}, new n40(lt9Var, (byte) 0));
                    lt9Var.showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            case 7:
                hd0 hd0Var = (hd0) this.b;
                xs xsVar = hd0Var.l3;
                ld0 ld0Var = hd0Var.n3;
                if (view instanceof id0) {
                    id0 id0Var = (id0) view;
                    if (!id0Var.d) {
                        gd0 gd0Var2 = id0Var.a;
                        hd0Var.k3 = gd0Var2.a;
                        ld0Var.a.b(gd0Var2, false);
                        if (xsVar != null) {
                            xsVar.f();
                        }
                        ld0Var.A0();
                        return;
                    }
                }
                if (hd0Var.k3 != 1 && (gd0Var = hd0Var.m3) != null) {
                    hd0Var.k3 = 1;
                    ld0Var.a.b(gd0Var, true);
                    if (xsVar != null) {
                        xsVar.f();
                    }
                    ld0Var.A0();
                    return;
                } else if (ld0Var.U == null) {
                    if (!ld0Var.a.w) {
                        ld0Var.u0(true, true, true);
                    }
                    gd0 gd0Var3 = ld0Var.a.h;
                    boolean[] zArr2 = {false};
                    pm.Z2(ld0Var.getParentActivity(), ld0Var.getClassGuid());
                    yc0 yc0Var = new yc0(ld0Var, ld0Var.getParentActivity());
                    ld0Var.U = yc0Var;
                    yc0Var.D();
                    ld0Var.U.M0 = false;
                    ld0Var.h = true;
                    ld0Var.e.setBackground(new BitmapDrawable(ld0Var.getParentActivity().getResources(), pm.l2(12.0f, 10, ld0Var.fragmentView)));
                    ld0Var.h = false;
                    ld0Var.e.setVisibility(0);
                    ld0Var.e.setAlpha(0.0f);
                    ld0Var.f = true;
                    ld0Var.fragmentView.invalidate();
                    ld0Var.e.animate().setListener(new zc0(ld0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    ld0Var.h0 = new Object();
                    q qVar = new q(ld0Var.getParentActivity(), false, new wc0(ld0Var, (byte) 2));
                    gd0 gd0Var4 = ld0Var.a.h;
                    if (gd0Var4 != null) {
                        gd0 gd0Var5 = ld0Var.h0;
                        int i10 = gd0Var4.f;
                        gd0Var5.f = i10;
                        qVar.e(i10, 3);
                        gd0 gd0Var6 = ld0Var.h0;
                        int i11 = ld0Var.a.h.e;
                        gd0Var6.e = i11;
                        qVar.e(i11, 2);
                        gd0 gd0Var7 = ld0Var.h0;
                        int i12 = ld0Var.a.h.d;
                        gd0Var7.d = i12;
                        qVar.e(i12, 1);
                        gd0 gd0Var8 = ld0Var.h0;
                        int i13 = ld0Var.a.h.c;
                        gd0Var8.c = i13;
                        qVar.e(i13, 0);
                    }
                    gd0 gd0Var9 = ld0Var.h0;
                    if (gd0Var9.f != 0) {
                        i2 = 4;
                    } else if (gd0Var9.e == 0) {
                        if (gd0Var9.d != 0) {
                            i2 = 2;
                        } else {
                            i2 = 1;
                        }
                    }
                    qVar.f(-1, 4, i2, false);
                    ld0Var.a.b(ld0Var.h0, true);
                    ld0Var.A0();
                    LinearLayout linearLayout = new LinearLayout(ld0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, pm.M(8.0f), 0, 0);
                    linearLayout.addView(qVar);
                    FrameLayout frameLayout = new FrameLayout(ld0Var.getParentActivity());
                    frameLayout.setBackground(sue.f(ave.xi, 8.0f));
                    TextView textView = new TextView(ld0Var.getParentActivity());
                    os2.q(14.0f, 1, 2131745061, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(pm.o());
                    bwe.X(textView, ave.Bi, null);
                    frameLayout.addView(textView, g2i.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, g2i.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new s(ld0Var, zArr2, (byte) 22));
                    yc0 yc0Var2 = ld0Var.U;
                    yc0Var2.Q = linearLayout;
                    yc0Var2.R0 = true;
                    yc0Var2.q0 = false;
                    yc0Var2.show();
                    ld0Var.isLightStatusBar();
                    return;
                } else {
                    return;
                }
            case 8:
                qs0 qs0Var = (qs0) this.b;
                rja rjaVar = qs0Var.J;
                e eVar = rjaVar.a;
                if (view instanceof wla) {
                    z77 messageObject = ((wla) view).getMessageObject();
                    if (rjaVar.L.r1) {
                        if (rjaVar.c(messageObject)) {
                            rjaVar.g(messageObject);
                            return;
                        } else {
                            rjaVar.e(messageObject);
                            return;
                        }
                    }
                    efb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = qs0Var.getContext();
                    int j1 = messageObject.j1();
                    f8b f8bVar = qs0Var.a;
                    b9b a = b9b.a(qs0Var.c);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                        i5 = pm.M(68.0f);
                    }
                    a.s += i5;
                    orCreateStoryViewer.G(context, j1, f8bVar, a);
                    return;
                }
                return;
            case 9:
                ri1 ri1Var = (ri1) this.b;
                ArrayList arrayList2 = ri1Var.c;
                pve pveVar = ri1Var.d;
                if (i >= 0 && i < arrayList2.size()) {
                    ve2 ve2Var = (ve2) arrayList2.get(i);
                    ri1Var.a(ve2Var.a(), true);
                    if (view.getLeft() < pm.M(24.0f) + pveVar.getPaddingLeft()) {
                        pveVar.C0(-((pm.M(48.0f) + pveVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (pveVar.getMeasuredWidth() - pveVar.getPaddingRight()) - pm.M(24.0f)) {
                        pveVar.C0(dd8.e(48.0f, pveVar.getMeasuredWidth() - pveVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    yjf yjfVar = ri1Var.r;
                    if (yjfVar != null) {
                        yjfVar.a(ve2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 10:
                n72 n72Var = (n72) this.b;
                k72 k72Var = n72Var.R;
                s12 s12Var = n72Var.d;
                vb9 adapter = n72Var.O.getAdapter();
                l72 l72Var = n72Var.S;
                if (adapter == l72Var) {
                    ArrayList arrayList3 = (ArrayList) l72Var.e;
                    int i14 = i - 1;
                    if (i14 >= 0 && i14 < arrayList3.size()) {
                        obj = arrayList3.get(i14);
                    }
                } else {
                    int S = k72Var.S(i);
                    int Q = k72Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = k72Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof b69) {
                    if (!zhf.h(s12Var.Q2).p()) {
                        if (s12Var.n1 != null) {
                            new gq8(s12Var.n1, n72Var.getContext(), s12Var.Q2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    b69 b69Var = (b69) obj;
                    sk.X(s12Var.Q2, s12Var.j0(), b69Var.a(), new mw1(n72Var, b69Var, (byte) 6));
                    return;
                }
                return;
            case 11:
                wa2 wa2Var = (wa2) this.b;
                boolean z4 = wa2Var.s;
                if (wa2Var.getParentActivity() != null) {
                    vb9 adapter2 = wa2Var.b.getAdapter();
                    q32 q32Var = wa2Var.e;
                    if (adapter2 == q32Var) {
                        iqbVar = (iqb) q32Var.e.get(i);
                    } else {
                        int i15 = wa2Var.K;
                        if (i >= i15 && i < wa2Var.L) {
                            iqbVar = (iqb) wa2Var.w.get(i - i15);
                        } else {
                            iqbVar = null;
                        }
                    }
                    if (iqbVar != null) {
                        if (z4 && wa2Var.h.linked_chat_id == 0) {
                            wa2Var.m0(true, iqbVar);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", iqbVar.id);
                        wa2Var.presentFragment(new wu1(bundle));
                        return;
                    } else if (i == wa2Var.J) {
                        if (z4 && wa2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{wa2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            iqb iqbVar2 = wa2Var.f;
                            if (iqbVar2 != null) {
                                bundle2.putString("title", rf6.a0("GroupCreateDiscussionDefaultName", null, 2131749096, iqbVar2.title));
                            }
                            qg5 qg5Var = new qg5(bundle2);
                            qg5Var.a0 = new tq9(wa2Var, (byte) 21);
                            wa2Var.presentFragment(qg5Var);
                            return;
                        } else if (!wa2Var.w.isEmpty()) {
                            iqb iqbVar3 = (iqb) wa2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wa2Var.getParentActivity());
                            if (z4) {
                                M0 = rf6.M0(2131751294, null);
                                a0 = rf6.a0("DiscussionUnlinkChannelAlert", null, 2131751295, iqbVar3.title);
                            } else {
                                M0 = rf6.M0(2131751296, null);
                                a0 = rf6.a0("DiscussionUnlinkGroupAlert", null, 2131751293, iqbVar3.title);
                            }
                            alertDialog$Builder2.a.V = M0;
                            alertDialog$Builder2.a.X = pm.X2(a0);
                            alertDialog$Builder2.j(rf6.M0(2131751297, null), new xc1(wa2Var, (byte) 25));
                            alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                            bf bfVar = alertDialog$Builder2.a;
                            wa2Var.showDialog(bfVar);
                            TextView textView2 = (TextView) bfVar.d(-1);
                            if (textView2 != null) {
                                bwe.X(textView2, ave.k7, null);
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
                qd2 qd2Var = (qd2) this.b;
                ArrayList arrayList4 = qd2Var.n;
                if (i > 2) {
                    uc0 uc0Var = (uc0) view;
                    blb blbVar = (blb) arrayList4.get(i - 3);
                    boolean contains = qd2Var.d.contains(blbVar.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList5 = qd2Var.d;
                    String str2 = blbVar.reaction;
                    if (!contains) {
                        arrayList5.add(str2);
                    } else {
                        arrayList5.remove(str2);
                        if (qd2Var.d.isEmpty()) {
                            pd2 pd2Var = qd2Var.h;
                            if (pd2Var != null) {
                                pd2Var.q(2, arrayList4.size() + 1);
                            }
                            qd2Var.f0(2, true);
                        }
                    }
                    Switch r0 = uc0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    xg2 xg2Var = uc0Var.d;
                    if (xg2Var != null) {
                        xg2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                we2 we2Var = (we2) this.b;
                rb9 rb9Var = we2Var.u1;
                ue2 ue2Var = we2Var.p1;
                if (ue2Var.d.get(i) != we2Var.E1 && we2Var.J1 == null) {
                    we2Var.E1 = (ve2) ue2Var.d.get(i);
                    we2Var.I0();
                    ue2Var.E(i);
                    we2Var.b.postDelayed(new zg0(we2Var, i, (byte) 2), 100L);
                    while (i5 < rb9Var.getChildCount()) {
                        vxe vxeVar = (vxe) rb9Var.getChildAt(i5);
                        if (vxeVar != view && (ocbVar = vxeVar.N) != null) {
                            pm.r(ocbVar);
                            vxeVar.N.run();
                        }
                        i5++;
                    }
                    if (!((ve2) ue2Var.d.get(i)).a.a) {
                        ((vxe) view).e();
                    }
                    we2Var.Q0(true);
                    return;
                }
                return;
            case 14:
                mg2 mg2Var = (mg2) this.b;
                aff G = mg2Var.Y1.G(i - 1);
                if (G != null) {
                    z51 z51Var = mg2Var.T1;
                    if (!z51Var.h(G)) {
                        int i16 = G.d;
                        if (i16 == -1) {
                            mg2Var.Z1 = true;
                            z51Var.h = true;
                            mg2Var.Y1.O(true);
                            mg2Var.U0(true);
                            return;
                        }
                        int i17 = mg2.e2;
                        if (i16 == -2) {
                            mg2Var.Z1 = false;
                            z51Var.h = false;
                            mg2Var.Y1.O(true);
                            mg2Var.U0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 15:
                yjf yjfVar2 = ((ml2) this.b).c;
                if (yjfVar2 != null) {
                    yjfVar2.a((il2) il2.a().get(i));
                    return;
                }
                return;
            case 16:
                sn2 sn2Var = (sn2) this.b;
                int i18 = sn2Var.R1.G(i - 1).d;
                if (i18 == 151) {
                    sn2Var.V0(false);
                    return;
                } else if (i18 == 150) {
                    sn2Var.V0(true);
                    return;
                } else {
                    return;
                }
            case 17:
                ww2 ww2Var = (ww2) this.b;
                szc szcVar2 = ((yw2) view).d;
                zw2 zw2Var = ww2Var.a;
                n53 reactionsWindow = zw2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (szcVar2 instanceof xzc) {
                    n7b.c(null, zw2Var.c0, zw2Var.z.getContext(), new z82(ww2Var, (byte) 12));
                    return;
                }
                xw2 xw2Var = zw2Var.l;
                if (xw2Var != null) {
                    xw2Var.J0(szcVar2.set, TextUtils.join("", zw2Var.o));
                }
                zw2Var.d();
                return;
            case 18:
                sy2 sy2Var = (sy2) this.b;
                if (sy2Var.f && sy2Var.e) {
                    q32 q32Var2 = sy2Var.d;
                    ArrayList arrayList6 = q32Var2.e;
                    if (arrayList6 != null && i >= 0 && i < arrayList6.size()) {
                        O = (oy2) q32Var2.e.get(i);
                    }
                } else {
                    int S2 = sy2Var.c.S(i);
                    int Q2 = sy2Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = sy2Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    sy2Var.finishFragment();
                    if (O != null && (ry2Var = sy2Var.r) != null) {
                        ry2Var.v(O);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                p13 p13Var = (p13) this.b;
                rb9 rb9Var2 = p13Var.m1;
                if (i > 3) {
                    p13Var.X1 = (bnc) p13Var.S1.get(i - 4);
                    if (view instanceof tg5) {
                        ((tg5) view).c(true, true);
                    }
                    for (int i19 = 0; i19 < rb9Var2.getChildCount(); i19++) {
                        View childAt = rb9Var2.getChildAt(i19);
                        if (childAt != view && (childAt instanceof tg5)) {
                            ((tg5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 20:
                k93 k93Var = (k93) this.b;
                ArrayList arrayList7 = k93Var.n3;
                n93 n93Var = k93Var.z3;
                if ((view instanceof d93) && i >= 0 && i < arrayList7.size()) {
                    f93 f93Var = (f93) arrayList7.get(i);
                    if (f93Var != null) {
                        int i20 = f93Var.h;
                        if (i20 >= 0) {
                            k93Var.t3[i20] = !zArr[i20];
                            k93Var.M1(true);
                            return;
                        } else if (i20 == -2) {
                            n93Var.presentFragment(new DataAutoDownloadActivity(k93Var.j3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof rre) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(n93Var.getParentActivity());
                    alertDialog$Builder3.a.V = rf6.M0(2131745617, null);
                    alertDialog$Builder3.a.X = rf6.M0(2131745618, null);
                    alertDialog$Builder3.j(rf6.M0(2131745646, null), new g93(k93Var));
                    alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                    bf bfVar2 = alertDialog$Builder3.a;
                    n93Var.showDialog(bfVar2);
                    TextView textView3 = (TextView) bfVar2.d(-1);
                    if (textView3 != null) {
                        bwe.X(textView3, ave.k7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 21:
                ((bk3) this.b).i((ii3) view, false);
                return;
            case 22:
                in3 in3Var = (in3) this.b;
                if (view instanceof qj5) {
                    qj5 qj5Var = (qj5) view;
                    if (qj5Var.I) {
                        nj3 nj3Var = in3Var.Y;
                        if (nj3Var != null) {
                            nj3Var.a.r5(qj5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                nj3 nj3Var2 = in3Var.Y;
                if (nj3Var2 != null) {
                    jl3 jl3Var = nj3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (jl3Var.q2) {
                        if (jl3Var.R5(longValue2)) {
                            if (!jl3Var.N2.isEmpty()) {
                                jl3Var.t3(longValue2, jl3Var.H2(longValue2, null));
                                jl3Var.I5();
                                aVar = ((e) jl3Var).actionBar;
                                aVar.t(true);
                                return;
                            }
                            jl3Var.r3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (nth.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    jl3Var.m3();
                    if (pm.S1() && jl3Var.i0 != null) {
                        int i21 = 0;
                        while (true) {
                            il3[] il3VarArr = jl3Var.i0;
                            if (i21 < il3VarArr.length) {
                                rj3 rj3Var = il3VarArr[i21].d;
                                jl3Var.u2.a = longValue2;
                                rj3Var.s = longValue2;
                                i21++;
                            } else {
                                int i22 = gg7.A5;
                                jl3Var.Q5(512, true);
                            }
                        }
                    }
                    if (jl3Var.s2 != null) {
                        if (jl3Var.getMessagesController().C(bundle3, jl3Var, null, null)) {
                            jl3Var.getNotificationCenter().k(4, new Object[0]);
                            jl3Var.presentFragment(new wu1(bundle3));
                            return;
                        }
                        return;
                    } else if (jl3Var.getMessagesController().C(bundle3, jl3Var, null, null)) {
                        jl3Var.presentFragment(new wu1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 23:
                oy3 oy3Var = (oy3) this.b;
                fz3 fz3Var = oy3Var.r;
                Object E = oy3Var.c.E(i);
                if (E instanceof pmb) {
                    pmbVar = (pmb) E;
                    document = pmbVar.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                ujf ujfVar = fz3Var.x1;
                if (ujfVar != null) {
                    ujfVar.e(pmbVar, document, Boolean.TRUE);
                }
                fz3Var.dismiss();
                return;
            case 24:
                uy3 uy3Var = (uy3) this.b;
                fz3 fz3Var2 = uy3Var.s;
                ty3 ty3Var = uy3Var.c;
                if (i >= 0) {
                    uy3Var.d.getClass();
                    if (RecyclerView.X(view).f != 4) {
                        ArrayList arrayList8 = ty3Var.s;
                        ArrayList arrayList9 = ty3Var.w;
                        if (i < arrayList8.size()) {
                            document2 = (TLRPC.Document) ty3Var.s.get(i);
                        }
                        if (document2 == fz3Var2.n1) {
                            f51 f51Var = fz3Var2.y1;
                            if (f51Var != null) {
                                f51Var.run();
                            }
                            fz3Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList9.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList9.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof jy3) && (enVar = ((jy3) view).d) != null) {
                            document2 = enVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = en.e(fz3Var2.a, longValue);
                        }
                        if (document2 != null) {
                            ujf ujfVar2 = fz3Var2.x1;
                            if (ujfVar2 != null) {
                                ujfVar2.e(ty3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            fz3Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                w34 w34Var = ((l24) this.b).J;
                int i23 = w34Var.g1;
                if (view.getTag() instanceof szc) {
                    szc szcVar3 = (szc) view.getTag();
                    ArrayList arrayList10 = new ArrayList();
                    e eVar2 = w34Var.c2;
                    ArrayList arrayList11 = cw6.e0(i23).w0[1];
                    while (i5 < arrayList11.size()) {
                        szc szcVar4 = (szc) arrayList11.get(i5);
                        if (szcVar4 != null && szcVar4.set != null) {
                            ?? tLObject3 = new TLObject();
                            rzc rzcVar3 = szcVar4.set;
                            tLObject3.id = rzcVar3.id;
                            tLObject3.access_hash = rzcVar3.access_hash;
                            arrayList10.add(tLObject3);
                            if (szcVar3 != null && (rzcVar2 = szcVar3.set) != null && rzcVar2.id == szcVar4.set.id) {
                                i4 = i5;
                            }
                        }
                        i5++;
                    }
                    cw6.e0(i23).g1(true, true);
                    Context context2 = w34Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = w34Var.d2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    l04 l04Var = new l04(eVar2, context2, resourceProvider, arrayList10);
                    if (i4 >= 0) {
                        l04Var.H1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(l04Var);
                        return;
                    } else {
                        l04Var.show();
                        return;
                    }
                }
                return;
            case 26:
                w34 w34Var2 = ((p34) this.b).w;
                w34Var2.x1.f(new edf(w34Var2.getContext(), new b24(w34Var2), w34Var2.B1, w34Var2.C1, w34Var2.D1, (szc) view.getTag(), w34Var2.d2));
                return;
            case 27:
                ((zg4) this.b).m0(i, view);
                return;
            case 28:
                a(i, view);
                return;
            default:
                ph4 ph4Var = (ph4) this.b;
                ArrayList arrayList12 = ph4Var.Y1;
                int i24 = i - 1;
                if (i24 >= 0 && i24 < arrayList12.size()) {
                    th4 th4Var = (th4) arrayList12.get(i24);
                    int i25 = th4Var.a;
                    if (i25 == 7) {
                        ph4Var.dismiss();
                        ph4Var.q1.presentFragment(new zg4(ph4Var.S1, th4Var.m));
                        return;
                    } else if (i25 == 8) {
                        ph4Var.U0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
