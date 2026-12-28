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
public final class t implements ye9 {
    public final byte a;
    public final Object b;

    public t(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        zj4 zj4Var;
        hk4 hk4Var = (hk4) this.b;
        if (hk4Var.getParentActivity() != null && (zj4Var = (zj4) hk4Var.T.get(i)) != null) {
            View.OnClickListener onClickListener = zj4Var.c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return;
            }
            int i2 = zj4Var.a;
            if (i2 == 1) {
                y5f y5fVar = (y5f) view;
                hk4Var.J0(zj4Var, y5fVar.getName(), y5fVar.getCurrentObject(), zj4Var.g);
            } else if (i2 == 7) {
                mj4 mj4Var = new mj4(hk4Var, zj4Var, (byte) 0);
                if (hk4Var.c.x.f) {
                    hk4Var.G0(mj4Var, false);
                } else {
                    mj4Var.run();
                }
            } else if (i2 == 8 || (i2 == 4 && zj4Var.k == 2131232045)) {
                ni7 ni7Var = hk4Var.r;
                boolean z = hk4Var.s;
                oy0 oy0Var = oy0.APP_ERROR;
                if (z && hk4Var.c.x.f) {
                    float f = -hk4Var.U;
                    hk4Var.U = f;
                    nm.F3(f, view, null);
                    oy0Var.a();
                    hk4Var.w = true;
                    ym5 ym5Var = hk4Var.V;
                    if ((ym5Var != null && ym5Var.c0) || !(hk4Var.fragmentView instanceof FrameLayout)) {
                        return;
                    }
                    ym5 ym5Var2 = new ym5(hk4Var.getParentActivity(), 1);
                    ym5Var2.r(true);
                    ym5Var2.d = 2300L;
                    ym5Var2.a0 = true;
                    ym5Var2.e = true;
                    ym5Var2.o(11.0f, 6.0f, 11.0f, 7.0f);
                    ym5Var2.y0 = -nm.M(10.0f);
                    hk4Var.V = ym5Var2;
                    ym5Var2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                    ym5Var2.l(hk4Var.getBaseSimpleGlass().c, null);
                    ym5Var2.v(ki6.M0(2131750698, null));
                    ym5Var2.u0 = new ni(ym5Var2, (byte) 2);
                    ((FrameLayout) hk4Var.fragmentView).addView(ym5Var2, nqh.e(-1, 150, 55));
                    ym5Var2.A(hk4Var.c, true);
                    return;
                }
                if (!TextUtils.isEmpty(hk4Var.x) || !TextUtils.isEmpty(ni7Var.b)) {
                    int i3 = hk4Var.H;
                    int i4 = gj7.A5;
                    if ((i3 & (-1537)) == 0 && hk4Var.K.isEmpty() && !hk4Var.J.isEmpty()) {
                        hk4Var.G0(new jj4(hk4Var, (byte) 1), false);
                        return;
                    }
                }
                float f2 = -hk4Var.U;
                hk4Var.U = f2;
                nm.F3(f2, view, null);
                oy0Var.a();
                if (TextUtils.isEmpty(hk4Var.x) && TextUtils.isEmpty(ni7Var.b)) {
                    emb.w(null, 2131750685, u41.b0(hk4Var), null);
                    return;
                }
                int i5 = hk4Var.H;
                int i6 = gj7.A5;
                if ((i5 & (-1537)) != 0) {
                    if (!hk4Var.K.isEmpty()) {
                        emb.w(null, 2131750682, u41.b0(hk4Var), null);
                    } else {
                        emb.w(null, 2131750683, u41.b0(hk4Var), null);
                    }
                } else if (hk4Var.J.isEmpty()) {
                    emb.w(null, 2131750686, u41.b0(hk4Var), null);
                } else {
                    emb.w(null, 2131750684, u41.b0(hk4Var), null);
                }
            }
        }
    }

    @Override
    public final void f(int i, View view) {
        TLRPC.StickerSet stickerSet;
        x7c x7cVar;
        ld0 ld0Var;
        tub tubVar;
        String M0;
        String a0;
        ghb ghbVar;
        e03 e03Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        cn cnVar;
        wie resourceProvider;
        TLRPC.StickerSet stickerSet2;
        int i2 = 3;
        int i3 = 4;
        int i4 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        frb frbVar = null;
        r15 = null;
        r15 = null;
        b03 O = null;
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
                ((dc) this.b).P0(i);
                return;
            case 3:
                bd bdVar = ((xc) this.b).w;
                xc xcVar = bdVar.H;
                if (i >= 0) {
                    ArrayList arrayList = bdVar.V;
                    if (i < arrayList.size() && ((yc) arrayList.get(i)).b != null) {
                        x4d x4dVar = ((yc) arrayList.get(i)).b;
                        nc ncVar = bdVar.y;
                        vta vtaVar = bdVar.c;
                        if (vtaVar.L) {
                            e5d e5dVar = ncVar.d;
                            int i6 = ncVar.a;
                            String str = bdVar.I;
                            if (!TextUtils.isEmpty(str) && x4dVar != null && !TextUtils.isEmpty(x4dVar.id)) {
                                ArrayList e = ncVar.e(str);
                                for (int size = e.size() - 1; size >= 0; size--) {
                                    if (TextUtils.equals(((x4d) e.get(size)).id, x4dVar.id)) {
                                        e.remove(size);
                                    }
                                }
                                e.add(0, x4dVar);
                                while (e.size() > 4) {
                                    rh4.v(1, e);
                                }
                                int size2 = e.size();
                                int i7 = 0;
                                while (i7 < size2) {
                                    Object obj2 = e.get(i7);
                                    i7++;
                                    i3 += ((x4d) obj2).getObjectSize();
                                }
                                SerializedData serializedData = new SerializedData(i3);
                                serializedData.writeInt32(e.size());
                                int size3 = e.size();
                                int i8 = 0;
                                while (i8 < size3) {
                                    Object obj3 = e.get(i8);
                                    i8++;
                                    ((x4d) obj3).serializeToStream(serializedData);
                                }
                                String f = Utilities.f(serializedData.toByteArray());
                                serializedData.cleanup();
                                gj7.w1(i6).d4.edit().putString("agentRecentModels_" + str, f).apply();
                            }
                            if (e5dVar == null || !TextUtils.equals(e5dVar.model, x4dVar.id)) {
                                bdVar.P = x4dVar.id;
                                xcVar.c.f();
                                e5d e5dVar2 = ncVar.d;
                                if (e5dVar2 != null) {
                                    e5dVar2.model = x4dVar.id;
                                    e5dVar2.model_name = x4dVar.name;
                                    e5dVar2.effort_supported = x4dVar.effort_supported;
                                    ncVar.i();
                                }
                                ?? tLMethod = new TLMethod();
                                tLMethod.model = x4dVar.id;
                                ConnectionsManager.getInstance(i6).sendRequestTyped(tLMethod, new lc((byte) 0), new mc(ncVar, (byte) 2));
                            }
                            if (xcVar.a.isFocused()) {
                                nm.x1(xcVar.a);
                            }
                            vtaVar.a(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                nt ntVar = (nt) this.b;
                if (i >= 0 && i < ntVar.h.size()) {
                    byte b = ((mt) ntVar.h.get(i)).d;
                    if (b == 1) {
                        x0c x0cVar = ntVar.d;
                        boolean z = !x0cVar.keep_archived_unmuted;
                        x0cVar.keep_archived_unmuted = z;
                        ((xfe) view).setChecked(z);
                        ntVar.c = true;
                        return;
                    } else if (b == 4) {
                        x0c x0cVar2 = ntVar.d;
                        boolean z2 = !x0cVar2.keep_archived_folders;
                        x0cVar2.keep_archived_folders = z2;
                        ((xfe) view).setChecked(z2);
                        ntVar.c = true;
                        return;
                    } else if (b == 7) {
                        if (!ntVar.getUserConfig().p() && !ntVar.getMessagesController().r4.b1.f && !ntVar.d.archive_and_mute_new_noncontact_peers) {
                            f41 f41Var = new f41(ntVar.getParentActivity(), ntVar.getResourceProvider());
                            f41Var.b.setText(nm.S2(ki6.M0(2131743315, null), aje.pj, 0, new b1(ntVar, (byte) 21), null));
                            f41Var.b.setSingleLine(false);
                            f41Var.b.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
                            f41Var.a.setImageResource(2131232377);
                            n41.g(ntVar, f41Var, 3500).j();
                            int i9 = -ntVar.e;
                            ntVar.e = i9;
                            nm.F3(i9, view, null);
                            oy0.APP_ERROR.a();
                            return;
                        }
                        x0c x0cVar3 = ntVar.d;
                        boolean z3 = !x0cVar3.archive_and_mute_new_noncontact_peers;
                        x0cVar3.archive_and_mute_new_noncontact_peers = z3;
                        ((xfe) view).setChecked(z3);
                        ntVar.c = true;
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                st stVar = (st) this.b;
                if (i >= stVar.y && i < stVar.H && stVar.getParentActivity() != null) {
                    rrc rrcVar = (rrc) stVar.h.get(i - stVar.y);
                    if (rrcVar.set.id != 0) {
                        ?? tLObject = new TLObject();
                        stickerSet = rrcVar.set;
                        tLObject.id = stickerSet.id;
                        x7cVar = tLObject;
                    } else {
                        ?? tLObject2 = new TLObject();
                        stickerSet = rrcVar.set;
                        tLObject2.short_name = stickerSet.short_name;
                        x7cVar = tLObject2;
                    }
                    x7c x7cVar2 = x7cVar;
                    x7cVar2.access_hash = stickerSet.access_hash;
                    tcb tcbVar = new tcb(stVar.getParentActivity(), stVar, x7cVar2, null, null, null);
                    tcbVar.V1 = new qt(stVar, view, rrcVar);
                    stVar.showDialog(tcbVar);
                    return;
                }
                return;
            case 6:
                px9 px9Var = (px9) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(px9Var.getParentActivity());
                    alertDialog$Builder.a.V = ki6.M0(2131753875, null);
                    alertDialog$Builder.e(new CharSequence[]{ki6.M0(2131753874, null), ki6.M0(2131753873, null)}, new s40(px9Var, (byte) 0));
                    px9Var.showDialog(alertDialog$Builder.a);
                    return;
                }
                return;
            case 7:
                md0 md0Var = (md0) this.b;
                vs vsVar = md0Var.l3;
                qd0 qd0Var = md0Var.n3;
                if (view instanceof nd0) {
                    nd0 nd0Var = (nd0) view;
                    if (!nd0Var.d) {
                        ld0 ld0Var2 = nd0Var.a;
                        md0Var.k3 = ld0Var2.a;
                        qd0Var.a.b(ld0Var2, false);
                        if (vsVar != null) {
                            vsVar.f();
                        }
                        qd0Var.B0();
                        return;
                    }
                }
                if (md0Var.k3 != 1 && (ld0Var = md0Var.m3) != null) {
                    md0Var.k3 = 1;
                    qd0Var.a.b(ld0Var, true);
                    if (vsVar != null) {
                        vsVar.f();
                    }
                    qd0Var.B0();
                    return;
                } else if (qd0Var.U == null) {
                    if (!qd0Var.a.w) {
                        qd0Var.v0(true, true, true);
                    }
                    ld0 ld0Var3 = qd0Var.a.h;
                    boolean[] zArr2 = {false};
                    nm.Z2(qd0Var.getParentActivity(), qd0Var.getClassGuid());
                    dd0 dd0Var = new dd0(qd0Var, qd0Var.getParentActivity());
                    qd0Var.U = dd0Var;
                    dd0Var.D();
                    qd0Var.U.M0 = false;
                    qd0Var.h = true;
                    qd0Var.e.setBackground(new BitmapDrawable(qd0Var.getParentActivity().getResources(), nm.l2(12.0f, 10, qd0Var.fragmentView)));
                    qd0Var.h = false;
                    qd0Var.e.setVisibility(0);
                    qd0Var.e.setAlpha(0.0f);
                    qd0Var.f = true;
                    qd0Var.fragmentView.invalidate();
                    qd0Var.e.animate().setListener(new ed0(qd0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    qd0Var.h0 = new Object();
                    q qVar = new q(qd0Var.getParentActivity(), false, new bd0(qd0Var, (byte) 2));
                    ld0 ld0Var4 = qd0Var.a.h;
                    if (ld0Var4 != null) {
                        ld0 ld0Var5 = qd0Var.h0;
                        int i10 = ld0Var4.f;
                        ld0Var5.f = i10;
                        qVar.e(i10, 3);
                        ld0 ld0Var6 = qd0Var.h0;
                        int i11 = qd0Var.a.h.e;
                        ld0Var6.e = i11;
                        qVar.e(i11, 2);
                        ld0 ld0Var7 = qd0Var.h0;
                        int i12 = qd0Var.a.h.d;
                        ld0Var7.d = i12;
                        qVar.e(i12, 1);
                        ld0 ld0Var8 = qd0Var.h0;
                        int i13 = qd0Var.a.h.c;
                        ld0Var8.c = i13;
                        qVar.e(i13, 0);
                    }
                    ld0 ld0Var9 = qd0Var.h0;
                    if (ld0Var9.f != 0) {
                        i2 = 4;
                    } else if (ld0Var9.e == 0) {
                        if (ld0Var9.d != 0) {
                            i2 = 2;
                        } else {
                            i2 = 1;
                        }
                    }
                    qVar.f(-1, 4, i2, false);
                    qd0Var.a.b(qd0Var.h0, true);
                    qd0Var.B0();
                    LinearLayout linearLayout = new LinearLayout(qd0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, nm.M(8.0f), 0, 0);
                    linearLayout.addView(qVar);
                    FrameLayout frameLayout = new FrameLayout(qd0Var.getParentActivity());
                    frameLayout.setBackground(sie.f(aje.xi, 8.0f));
                    TextView textView = new TextView(qd0Var.getParentActivity());
                    du2.q(14.0f, 1, 2131745094, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(nm.o());
                    cke.X(textView, aje.Bi, null);
                    frameLayout.addView(textView, nqh.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, nqh.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new s(qd0Var, zArr2, (byte) 22));
                    dd0 dd0Var2 = qd0Var.U;
                    dd0Var2.Q = linearLayout;
                    dd0Var2.R0 = true;
                    dd0Var2.q0 = false;
                    dd0Var2.show();
                    qd0Var.isLightStatusBar();
                    return;
                } else {
                    return;
                }
            case 8:
                bt0 bt0Var = (bt0) this.b;
                koa koaVar = bt0Var.J;
                e eVar = koaVar.a;
                if (view instanceof xqa) {
                    xa7 messageObject = ((xqa) view).getMessageObject();
                    if (koaVar.L.r1) {
                        if (koaVar.c(messageObject)) {
                            koaVar.g(messageObject);
                            return;
                        } else {
                            koaVar.e(messageObject);
                            return;
                        }
                    }
                    qkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = bt0Var.getContext();
                    int j1 = messageObject.j1();
                    qdb qdbVar = bt0Var.a;
                    leb a = leb.a(bt0Var.c);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                        i5 = nm.M(68.0f);
                    }
                    a.s += i5;
                    orCreateStoryViewer.G(context, j1, qdbVar, a);
                    return;
                }
                return;
            case 9:
                hj1 hj1Var = (hj1) this.b;
                ArrayList arrayList2 = hj1Var.c;
                qje qjeVar = hj1Var.d;
                if (i >= 0 && i < arrayList2.size()) {
                    gg2 gg2Var = (gg2) arrayList2.get(i);
                    hj1Var.a(gg2Var.a(), true);
                    if (view.getLeft() < nm.M(24.0f) + qjeVar.getPaddingLeft()) {
                        qjeVar.C0(-((nm.M(48.0f) + qjeVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (qjeVar.getMeasuredWidth() - qjeVar.getPaddingRight()) - nm.M(24.0f)) {
                        qjeVar.C0(g59.f(48.0f, qjeVar.getMeasuredWidth() - qjeVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    d8f d8fVar = hj1Var.r;
                    if (d8fVar != null) {
                        d8fVar.a(gg2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 10:
                t82 t82Var = (t82) this.b;
                q82 q82Var = t82Var.R;
                v22 v22Var = t82Var.d;
                of9 adapter = t82Var.O.getAdapter();
                r82 r82Var = t82Var.S;
                if (adapter == r82Var) {
                    ArrayList arrayList3 = (ArrayList) r82Var.e;
                    int i14 = i - 1;
                    if (i14 >= 0 && i14 < arrayList3.size()) {
                        obj = arrayList3.get(i14);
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
                if (obj instanceof p99) {
                    if (!b6f.h(v22Var.Q2).p()) {
                        if (v22Var.n1 != null) {
                            new lt8(v22Var.n1, t82Var.getContext(), v22Var.Q2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    p99 p99Var = (p99) obj;
                    qk.X(v22Var.Q2, v22Var.k0(), p99Var.a(), new av1(t82Var, p99Var, (byte) 7));
                    return;
                }
                return;
            case 11:
                dc2 dc2Var = (dc2) this.b;
                boolean z4 = dc2Var.s;
                if (dc2Var.getParentActivity() != null) {
                    of9 adapter2 = dc2Var.b.getAdapter();
                    t42 t42Var = dc2Var.e;
                    if (adapter2 == t42Var) {
                        tubVar = (tub) t42Var.e.get(i);
                    } else {
                        int i15 = dc2Var.K;
                        if (i >= i15 && i < dc2Var.L) {
                            tubVar = (tub) dc2Var.w.get(i - i15);
                        } else {
                            tubVar = null;
                        }
                    }
                    if (tubVar != null) {
                        if (z4 && dc2Var.h.linked_chat_id == 0) {
                            dc2Var.n0(tubVar, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", tubVar.id);
                        dc2Var.presentFragment(new yv1(bundle));
                        return;
                    } else if (i == dc2Var.J) {
                        if (z4 && dc2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{dc2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            tub tubVar2 = dc2Var.f;
                            if (tubVar2 != null) {
                                bundle2.putString("title", ki6.a0("GroupCreateDiscussionDefaultName", null, 2131749096, tubVar2.title));
                            }
                            nj5 nj5Var = new nj5(bundle2);
                            nj5Var.a0 = new i75(dc2Var, (byte) 22);
                            dc2Var.presentFragment(nj5Var);
                            return;
                        } else if (!dc2Var.w.isEmpty()) {
                            tub tubVar3 = (tub) dc2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dc2Var.getParentActivity());
                            if (z4) {
                                M0 = ki6.M0(2131751294, null);
                                a0 = ki6.a0("DiscussionUnlinkChannelAlert", null, 2131751295, tubVar3.title);
                            } else {
                                M0 = ki6.M0(2131751296, null);
                                a0 = ki6.a0("DiscussionUnlinkGroupAlert", null, 2131751293, tubVar3.title);
                            }
                            alertDialog$Builder2.a.V = M0;
                            alertDialog$Builder2.a.X = nm.X2(a0);
                            alertDialog$Builder2.j(ki6.M0(2131751297, null), new ld1(dc2Var, (byte) 25));
                            alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                            ze zeVar = alertDialog$Builder2.a;
                            dc2Var.showDialog(zeVar);
                            TextView textView2 = (TextView) zeVar.d(-1);
                            if (textView2 != null) {
                                cke.X(textView2, aje.k7, null);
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
                ze2 ze2Var = (ze2) this.b;
                ArrayList arrayList4 = ze2Var.n;
                if (i > 2) {
                    zc0 zc0Var = (zc0) view;
                    dqb dqbVar = (dqb) arrayList4.get(i - 3);
                    boolean contains = ze2Var.d.contains(dqbVar.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList5 = ze2Var.d;
                    String str2 = dqbVar.reaction;
                    if (!contains) {
                        arrayList5.add(str2);
                    } else {
                        arrayList5.remove(str2);
                        if (ze2Var.d.isEmpty()) {
                            ye2 ye2Var = ze2Var.h;
                            if (ye2Var != null) {
                                ye2Var.q(2, arrayList4.size() + 1);
                            }
                            ze2Var.i0(2, true);
                        }
                    }
                    Switch r0 = zc0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    ji2 ji2Var = zc0Var.d;
                    if (ji2Var != null) {
                        ji2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                hg2 hg2Var = (hg2) this.b;
                kf9 kf9Var = hg2Var.u1;
                fg2 fg2Var = hg2Var.p1;
                if (fg2Var.d.get(i) != hg2Var.E1 && hg2Var.J1 == null) {
                    hg2Var.E1 = (gg2) fg2Var.d.get(i);
                    hg2Var.I0();
                    fg2Var.E(i);
                    hg2Var.b.postDelayed(new fh0(hg2Var, i, (byte) 2), 100L);
                    while (i5 < kf9Var.getChildCount()) {
                        bme bmeVar = (bme) kf9Var.getChildAt(i5);
                        if (bmeVar != view && (ghbVar = bmeVar.N) != null) {
                            nm.r(ghbVar);
                            bmeVar.N.run();
                        }
                        i5++;
                    }
                    if (!((gg2) fg2Var.d.get(i)).a.a) {
                        ((bme) view).e();
                    }
                    hg2Var.Q0(true);
                    return;
                }
                return;
            case 14:
                yh2 yh2Var = (yh2) this.b;
                d3f G = yh2Var.Y1.G(i - 1);
                if (G != null) {
                    k61 k61Var = yh2Var.T1;
                    if (!k61Var.h(G)) {
                        int i16 = G.d;
                        if (i16 == -1) {
                            yh2Var.Z1 = true;
                            k61Var.h = true;
                            yh2Var.Y1.O(true);
                            yh2Var.U0(true);
                            return;
                        }
                        int i17 = yh2.e2;
                        if (i16 == -2) {
                            yh2Var.Z1 = false;
                            k61Var.h = false;
                            yh2Var.Y1.O(true);
                            yh2Var.U0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 15:
                d8f d8fVar2 = ((ym2) this.b).c;
                if (d8fVar2 != null) {
                    d8fVar2.a((um2) um2.a().get(i));
                    return;
                }
                return;
            case 16:
                fp2 fp2Var = (fp2) this.b;
                int i18 = fp2Var.R1.G(i - 1).d;
                if (i18 == 151) {
                    fp2Var.V0(false);
                    return;
                } else if (i18 == 150) {
                    fp2Var.V0(true);
                    return;
                } else {
                    return;
                }
            case 17:
                jy2 jy2Var = (jy2) this.b;
                rrc rrcVar2 = ((ly2) view).d;
                my2 my2Var = jy2Var.a;
                b73 reactionsWindow = my2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (rrcVar2 instanceof vrc) {
                    xcb.c(null, my2Var.c0, my2Var.z.getContext(), new fa2(jy2Var, (byte) 12));
                    return;
                }
                ky2 ky2Var = my2Var.l;
                if (ky2Var != null) {
                    ky2Var.j0(rrcVar2.set, TextUtils.join("", my2Var.o));
                }
                my2Var.d();
                return;
            case 18:
                f03 f03Var = (f03) this.b;
                if (f03Var.f && f03Var.e) {
                    t42 t42Var2 = f03Var.d;
                    ArrayList arrayList6 = t42Var2.e;
                    if (arrayList6 != null && i >= 0 && i < arrayList6.size()) {
                        O = (b03) t42Var2.e.get(i);
                    }
                } else {
                    int S2 = f03Var.c.S(i);
                    int Q2 = f03Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = f03Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    f03Var.finishFragment();
                    if (O != null && (e03Var = f03Var.r) != null) {
                        e03Var.B0(O);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                c33 c33Var = (c33) this.b;
                kf9 kf9Var2 = c33Var.m1;
                if (i > 3) {
                    c33Var.X1 = (cic) c33Var.S1.get(i - 4);
                    if (view instanceof qj5) {
                        ((qj5) view).c(true, true);
                    }
                    for (int i19 = 0; i19 < kf9Var2.getChildCount(); i19++) {
                        View childAt = kf9Var2.getChildAt(i19);
                        if (childAt != view && (childAt instanceof qj5)) {
                            ((qj5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 20:
                xa3 xa3Var = (xa3) this.b;
                ArrayList arrayList7 = xa3Var.n3;
                ab3 ab3Var = xa3Var.z3;
                if ((view instanceof qa3) && i >= 0 && i < arrayList7.size()) {
                    sa3 sa3Var = (sa3) arrayList7.get(i);
                    if (sa3Var != null) {
                        int i20 = sa3Var.h;
                        if (i20 >= 0) {
                            xa3Var.t3[i20] = !zArr[i20];
                            xa3Var.M1(true);
                            return;
                        } else if (i20 == -2) {
                            ab3Var.presentFragment(new DataAutoDownloadActivity(xa3Var.j3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof tfe) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ab3Var.getParentActivity());
                    alertDialog$Builder3.a.V = ki6.M0(2131745650, null);
                    alertDialog$Builder3.a.X = ki6.M0(2131745651, null);
                    alertDialog$Builder3.j(ki6.M0(2131745679, null), new ta3(xa3Var));
                    alertDialog$Builder3.g(ki6.M0(2131752532, null), null);
                    ze zeVar2 = alertDialog$Builder3.a;
                    ab3Var.showDialog(zeVar2);
                    TextView textView3 = (TextView) zeVar2.d(-1);
                    if (textView3 != null) {
                        cke.X(textView3, aje.k7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 21:
                ((ql3) this.b).i((yj3) view, false);
                return;
            case 22:
                xo3 xo3Var = (xo3) this.b;
                if (view instanceof sm5) {
                    sm5 sm5Var = (sm5) view;
                    if (sm5Var.I) {
                        dl3 dl3Var = xo3Var.Y;
                        if (dl3Var != null) {
                            dl3Var.a.q5(sm5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                dl3 dl3Var2 = xo3Var.Y;
                if (dl3Var2 != null) {
                    zm3 zm3Var = dl3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (zm3Var.q2) {
                        if (zm3Var.P5(longValue2)) {
                            if (!zm3Var.N2.isEmpty()) {
                                zm3Var.t3(longValue2, zm3Var.H2(longValue2, null));
                                zm3Var.G5();
                                aVar = ((e) zm3Var).actionBar;
                                aVar.t(true);
                                return;
                            }
                            zm3Var.r3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (fj3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    zm3Var.m3();
                    if (nm.S1() && zm3Var.i0 != null) {
                        int i21 = 0;
                        while (true) {
                            ym3[] ym3VarArr = zm3Var.i0;
                            if (i21 < ym3VarArr.length) {
                                gl3 gl3Var = ym3VarArr[i21].d;
                                zm3Var.u2.a = longValue2;
                                gl3Var.s = longValue2;
                                i21++;
                            } else {
                                int i22 = gj7.A5;
                                zm3Var.O5(512, true);
                            }
                        }
                    }
                    if (zm3Var.s2 != null) {
                        if (zm3Var.getMessagesController().C(bundle3, zm3Var, null, null)) {
                            zm3Var.getNotificationCenter().k(4, new Object[0]);
                            zm3Var.presentFragment(new yv1(bundle3));
                            return;
                        }
                        return;
                    } else if (zm3Var.getMessagesController().C(bundle3, zm3Var, null, null)) {
                        zm3Var.presentFragment(new yv1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 23:
                e04 e04Var = (e04) this.b;
                v04 v04Var = e04Var.r;
                Object E = e04Var.c.E(i);
                if (E instanceof frb) {
                    frbVar = (frb) E;
                    document = frbVar.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                z7f z7fVar = v04Var.x1;
                if (z7fVar != null) {
                    z7fVar.i(frbVar, document, Boolean.TRUE);
                }
                v04Var.dismiss();
                return;
            case 24:
                k04 k04Var = (k04) this.b;
                v04 v04Var2 = k04Var.s;
                j04 j04Var = k04Var.c;
                if (i >= 0) {
                    k04Var.d.getClass();
                    if (RecyclerView.X(view).f != 4) {
                        ArrayList arrayList8 = j04Var.s;
                        ArrayList arrayList9 = j04Var.w;
                        if (i < arrayList8.size()) {
                            document2 = (TLRPC.Document) j04Var.s.get(i);
                        }
                        if (document2 == v04Var2.n1) {
                            q51 q51Var = v04Var2.y1;
                            if (q51Var != null) {
                                q51Var.run();
                            }
                            v04Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList9.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList9.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof zz3) && (cnVar = ((zz3) view).d) != null) {
                            document2 = cnVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = cn.e(v04Var2.a, longValue);
                        }
                        if (document2 != null) {
                            z7f z7fVar2 = v04Var2.x1;
                            if (z7fVar2 != null) {
                                z7fVar2.i(j04Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            v04Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                t54 t54Var = ((f44) this.b).J;
                int i23 = t54Var.g1;
                if (view.getTag() instanceof rrc) {
                    rrc rrcVar3 = (rrc) view.getTag();
                    ArrayList arrayList10 = new ArrayList();
                    e eVar2 = t54Var.c2;
                    ArrayList arrayList11 = sy6.e0(i23).w0[1];
                    while (i5 < arrayList11.size()) {
                        rrc rrcVar4 = (rrc) arrayList11.get(i5);
                        if (rrcVar4 != null && rrcVar4.set != null) {
                            ?? tLObject3 = new TLObject();
                            TLRPC.StickerSet stickerSet3 = rrcVar4.set;
                            tLObject3.id = stickerSet3.id;
                            tLObject3.access_hash = stickerSet3.access_hash;
                            arrayList10.add(tLObject3);
                            if (rrcVar3 != null && (stickerSet2 = rrcVar3.set) != null && stickerSet2.id == rrcVar4.set.id) {
                                i4 = i5;
                            }
                        }
                        i5++;
                    }
                    sy6.e0(i23).g1(true, true);
                    Context context2 = t54Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = t54Var.d2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    e24 e24Var = new e24(eVar2, context2, resourceProvider, arrayList10);
                    if (i4 >= 0) {
                        e24Var.H1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(e24Var);
                        return;
                    } else {
                        e24Var.show();
                        return;
                    }
                }
                return;
            case 26:
                t54 t54Var2 = ((l54) this.b).w;
                t54Var2.x1.f(new g1f(t54Var2.getContext(), new u34(t54Var2), t54Var2.B1, t54Var2.C1, t54Var2.D1, (rrc) view.getTag(), t54Var2.d2));
                return;
            case 27:
                ((ej4) this.b).n0(i, view);
                return;
            case 28:
                a(i, view);
                return;
            default:
                vj4 vj4Var = (vj4) this.b;
                ArrayList arrayList12 = vj4Var.Y1;
                int i24 = i - 1;
                if (i24 >= 0 && i24 < arrayList12.size()) {
                    zj4 zj4Var = (zj4) arrayList12.get(i24);
                    int i25 = zj4Var.a;
                    if (i25 == 7) {
                        vj4Var.dismiss();
                        vj4Var.q1.presentFragment(new ej4(vj4Var.S1, zj4Var.m));
                        return;
                    } else if (i25 == 8) {
                        vj4Var.U0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
