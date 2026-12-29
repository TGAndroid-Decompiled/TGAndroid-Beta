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
public final class t implements qg9 {
    public final byte a;
    public final Object b;

    public t(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        ak4 ak4Var;
        ik4 ik4Var = (ik4) this.b;
        if (ik4Var.getParentActivity() != null && (ak4Var = (ak4) ik4Var.T.get(i)) != null) {
            View.OnClickListener onClickListener = ak4Var.c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return;
            }
            int i2 = ak4Var.a;
            if (i2 == 1) {
                q9f q9fVar = (q9f) view;
                ik4Var.J0(ak4Var, q9fVar.getName(), q9fVar.getCurrentObject(), ak4Var.g);
            } else if (i2 == 7) {
                nj4 nj4Var = new nj4(ik4Var, ak4Var, (byte) 0);
                if (ik4Var.c.x.f) {
                    ik4Var.G0(nj4Var, false);
                } else {
                    nj4Var.run();
                }
            } else if (i2 == 8 || (i2 == 4 && ak4Var.k == 2131232045)) {
                sj7 sj7Var = ik4Var.r;
                boolean z = ik4Var.s;
                oy0 oy0Var = oy0.APP_ERROR;
                if (z && ik4Var.c.x.f) {
                    float f = -ik4Var.U;
                    ik4Var.U = f;
                    nm.F3(f, view, null);
                    oy0Var.a();
                    ik4Var.w = true;
                    an5 an5Var = ik4Var.V;
                    if ((an5Var != null && an5Var.c0) || !(ik4Var.fragmentView instanceof FrameLayout)) {
                        return;
                    }
                    an5 an5Var2 = new an5(ik4Var.getParentActivity(), 1);
                    an5Var2.r(true);
                    an5Var2.d = 2300L;
                    an5Var2.a0 = true;
                    an5Var2.e = true;
                    an5Var2.o(11.0f, 6.0f, 11.0f, 7.0f);
                    an5Var2.y0 = -nm.M(10.0f);
                    ik4Var.V = an5Var2;
                    an5Var2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                    an5Var2.l(ik4Var.getBaseSimpleGlass().c, null);
                    an5Var2.v(fj6.M0(2131750698, null));
                    an5Var2.u0 = new ni(an5Var2, (byte) 2);
                    ((FrameLayout) ik4Var.fragmentView).addView(an5Var2, euh.e(-1, 150, 55));
                    an5Var2.A(ik4Var.c, true);
                    return;
                }
                if (!TextUtils.isEmpty(ik4Var.x) || !TextUtils.isEmpty(sj7Var.b)) {
                    int i3 = ik4Var.H;
                    int i4 = mk7.A5;
                    if ((i3 & (-1537)) == 0 && ik4Var.K.isEmpty() && !ik4Var.J.isEmpty()) {
                        ik4Var.G0(new kj4(ik4Var, (byte) 1), false);
                        return;
                    }
                }
                float f2 = -ik4Var.U;
                ik4Var.U = f2;
                nm.F3(f2, view, null);
                oy0Var.a();
                if (TextUtils.isEmpty(ik4Var.x) && TextUtils.isEmpty(sj7Var.b)) {
                    mob.w(null, 2131750685, v41.b0(ik4Var), null);
                    return;
                }
                int i5 = ik4Var.H;
                int i6 = mk7.A5;
                if ((i5 & (-1537)) != 0) {
                    if (!ik4Var.K.isEmpty()) {
                        mob.w(null, 2131750682, v41.b0(ik4Var), null);
                    } else {
                        mob.w(null, 2131750683, v41.b0(ik4Var), null);
                    }
                } else if (ik4Var.J.isEmpty()) {
                    mob.w(null, 2131750686, v41.b0(ik4Var), null);
                } else {
                    mob.w(null, 2131750684, v41.b0(ik4Var), null);
                }
            }
        }
    }

    @Override
    public final void f(int i, View view) {
        TLRPC.StickerSet stickerSet;
        oac oacVar;
        ld0 ld0Var;
        bxb bxbVar;
        String M0;
        String a0;
        vib vibVar;
        g03 g03Var;
        boolean[] zArr;
        a aVar;
        TLRPC.Document document;
        long longValue;
        cn cnVar;
        ule resourceProvider;
        TLRPC.StickerSet stickerSet2;
        int i2 = 3;
        int i3 = 4;
        int i4 = -1;
        Object obj = null;
        TLRPC.Document document2 = null;
        ntb ntbVar = null;
        r15 = null;
        r15 = null;
        d03 O = null;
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
                        r7d r7dVar = ((yc) arrayList.get(i)).b;
                        nc ncVar = bdVar.y;
                        pva pvaVar = bdVar.c;
                        if (pvaVar.L) {
                            y7d y7dVar = ncVar.d;
                            int i6 = ncVar.a;
                            String str = bdVar.I;
                            if (!TextUtils.isEmpty(str) && r7dVar != null && !TextUtils.isEmpty(r7dVar.id)) {
                                ArrayList e = ncVar.e(str);
                                for (int size = e.size() - 1; size >= 0; size--) {
                                    if (TextUtils.equals(((r7d) e.get(size)).id, r7dVar.id)) {
                                        e.remove(size);
                                    }
                                }
                                e.add(0, r7dVar);
                                while (e.size() > 4) {
                                    sh4.v(1, e);
                                }
                                int size2 = e.size();
                                int i7 = 0;
                                while (i7 < size2) {
                                    Object obj2 = e.get(i7);
                                    i7++;
                                    i3 += ((r7d) obj2).getObjectSize();
                                }
                                SerializedData serializedData = new SerializedData(i3);
                                serializedData.writeInt32(e.size());
                                int size3 = e.size();
                                int i8 = 0;
                                while (i8 < size3) {
                                    Object obj3 = e.get(i8);
                                    i8++;
                                    ((r7d) obj3).serializeToStream(serializedData);
                                }
                                String f = Utilities.f(serializedData.toByteArray());
                                serializedData.cleanup();
                                mk7.w1(i6).d4.edit().putString("agentRecentModels_" + str, f).apply();
                            }
                            if (y7dVar == null || !TextUtils.equals(y7dVar.model, r7dVar.id)) {
                                bdVar.P = r7dVar.id;
                                xcVar.c.f();
                                y7d y7dVar2 = ncVar.d;
                                if (y7dVar2 != null) {
                                    y7dVar2.model = r7dVar.id;
                                    y7dVar2.model_name = r7dVar.name;
                                    y7dVar2.effort_supported = r7dVar.effort_supported;
                                    ncVar.i();
                                }
                                ?? tLMethod = new TLMethod();
                                tLMethod.model = r7dVar.id;
                                ConnectionsManager.getInstance(i6).sendRequestTyped(tLMethod, new lc((byte) 0), new mc(ncVar, (byte) 2));
                            }
                            if (xcVar.a.isFocused()) {
                                nm.x1(xcVar.a);
                            }
                            pvaVar.a(true);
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
                        o3c o3cVar = ntVar.d;
                        boolean z = !o3cVar.keep_archived_unmuted;
                        o3cVar.keep_archived_unmuted = z;
                        ((tie) view).setChecked(z);
                        ntVar.c = true;
                        return;
                    } else if (b == 4) {
                        o3c o3cVar2 = ntVar.d;
                        boolean z2 = !o3cVar2.keep_archived_folders;
                        o3cVar2.keep_archived_folders = z2;
                        ((tie) view).setChecked(z2);
                        ntVar.c = true;
                        return;
                    } else if (b == 7) {
                        if (!ntVar.getUserConfig().p() && !ntVar.getMessagesController().r4.d1.f && !ntVar.d.archive_and_mute_new_noncontact_peers) {
                            g41 g41Var = new g41(ntVar.getParentActivity(), ntVar.getResourceProvider());
                            g41Var.b.setText(nm.S2(fj6.M0(2131743281, null), yle.pj, 0, new b1(ntVar, (byte) 21), null));
                            g41Var.b.setSingleLine(false);
                            g41Var.b.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
                            g41Var.a.setImageResource(2131232377);
                            o41.g(ntVar, g41Var, 3500).j();
                            int i9 = -ntVar.e;
                            ntVar.e = i9;
                            nm.F3(i9, view, null);
                            oy0.APP_ERROR.a();
                            return;
                        }
                        o3c o3cVar3 = ntVar.d;
                        boolean z3 = !o3cVar3.archive_and_mute_new_noncontact_peers;
                        o3cVar3.archive_and_mute_new_noncontact_peers = z3;
                        ((tie) view).setChecked(z3);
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
                    juc jucVar = (juc) stVar.h.get(i - stVar.y);
                    if (jucVar.set.id != 0) {
                        ?? tLObject = new TLObject();
                        stickerSet = jucVar.set;
                        tLObject.id = stickerSet.id;
                        oacVar = tLObject;
                    } else {
                        ?? tLObject2 = new TLObject();
                        stickerSet = jucVar.set;
                        tLObject2.short_name = stickerSet.short_name;
                        oacVar = tLObject2;
                    }
                    oac oacVar2 = oacVar;
                    oacVar2.access_hash = stickerSet.access_hash;
                    meb mebVar = new meb(stVar.getParentActivity(), stVar, oacVar2, null, null, null);
                    mebVar.V1 = new qt(stVar, view, jucVar);
                    stVar.showDialog(mebVar);
                    return;
                }
                return;
            case 6:
                jz9 jz9Var = (jz9) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jz9Var.getParentActivity());
                    alertDialog$Builder.a.V = fj6.M0(2131753875, null);
                    alertDialog$Builder.e(new CharSequence[]{fj6.M0(2131753874, null), fj6.M0(2131753873, null)}, new s40(jz9Var, (byte) 0));
                    jz9Var.showDialog(alertDialog$Builder.a);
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
                    frameLayout.setBackground(qle.f(yle.xi, 8.0f));
                    TextView textView = new TextView(qd0Var.getParentActivity());
                    eu2.q(14.0f, 1, 2131745061, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(nm.o());
                    ane.X(textView, yle.Bi, null);
                    frameLayout.addView(textView, euh.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, euh.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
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
                dqa dqaVar = bt0Var.J;
                e eVar = dqaVar.a;
                if (view instanceof qsa) {
                    dc7 messageObject = ((qsa) view).getMessageObject();
                    if (dqaVar.L.r1) {
                        if (dqaVar.c(messageObject)) {
                            dqaVar.g(messageObject);
                            return;
                        } else {
                            dqaVar.e(messageObject);
                            return;
                        }
                    }
                    lmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                    Context context = bt0Var.getContext();
                    int j1 = messageObject.j1();
                    jfb jfbVar = bt0Var.a;
                    fgb a = fgb.a(bt0Var.c);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                        i5 = nm.M(68.0f);
                    }
                    a.s += i5;
                    orCreateStoryViewer.G(context, j1, jfbVar, a);
                    return;
                }
                return;
            case 9:
                ij1 ij1Var = (ij1) this.b;
                ArrayList arrayList2 = ij1Var.c;
                ome omeVar = ij1Var.d;
                if (i >= 0 && i < arrayList2.size()) {
                    hg2 hg2Var = (hg2) arrayList2.get(i);
                    ij1Var.a(hg2Var.a(), true);
                    if (view.getLeft() < nm.M(24.0f) + omeVar.getPaddingLeft()) {
                        omeVar.C0(-((nm.M(48.0f) + omeVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (omeVar.getMeasuredWidth() - omeVar.getPaddingRight()) - nm.M(24.0f)) {
                        omeVar.C0(y69.f(48.0f, omeVar.getMeasuredWidth() - omeVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    ubf ubfVar = ij1Var.r;
                    if (ubfVar != null) {
                        ubfVar.a(hg2Var.a());
                        return;
                    }
                    return;
                }
                return;
            case 10:
                u82 u82Var = (u82) this.b;
                r82 r82Var = u82Var.R;
                w22 w22Var = u82Var.d;
                gh9 adapter = u82Var.O.getAdapter();
                s82 s82Var = u82Var.S;
                if (adapter == s82Var) {
                    ArrayList arrayList3 = (ArrayList) s82Var.e;
                    int i14 = i - 1;
                    if (i14 >= 0 && i14 < arrayList3.size()) {
                        obj = arrayList3.get(i14);
                    }
                } else {
                    int S = r82Var.S(i);
                    int Q = r82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = r82Var.O(S, Q);
                    } else {
                        return;
                    }
                }
                if (obj instanceof ib9) {
                    if (!t9f.h(w22Var.Q2).p()) {
                        if (w22Var.n1 != null) {
                            new dv8(w22Var.n1, u82Var.getContext(), w22Var.Q2, true, 31, false, null).show();
                            return;
                        }
                        return;
                    }
                    ib9 ib9Var = (ib9) obj;
                    qk.X(w22Var.Q2, w22Var.k0(), ib9Var.a(), new ox1(u82Var, ib9Var, (byte) 6));
                    return;
                }
                return;
            case 11:
                ec2 ec2Var = (ec2) this.b;
                boolean z4 = ec2Var.s;
                if (ec2Var.getParentActivity() != null) {
                    gh9 adapter2 = ec2Var.b.getAdapter();
                    u42 u42Var = ec2Var.e;
                    if (adapter2 == u42Var) {
                        bxbVar = (bxb) u42Var.e.get(i);
                    } else {
                        int i15 = ec2Var.K;
                        if (i >= i15 && i < ec2Var.L) {
                            bxbVar = (bxb) ec2Var.w.get(i - i15);
                        } else {
                            bxbVar = null;
                        }
                    }
                    if (bxbVar != null) {
                        if (z4 && ec2Var.h.linked_chat_id == 0) {
                            ec2Var.n0(bxbVar, true);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", bxbVar.id);
                        ec2Var.presentFragment(new yv1(bundle));
                        return;
                    } else if (i == ec2Var.J) {
                        if (z4 && ec2Var.h.linked_chat_id == 0) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{ec2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            bxb bxbVar2 = ec2Var.f;
                            if (bxbVar2 != null) {
                                bundle2.putString("title", fj6.a0("GroupCreateDiscussionDefaultName", null, 2131749096, bxbVar2.title));
                            }
                            pj5 pj5Var = new pj5(bundle2);
                            pj5Var.a0 = new j75(ec2Var, (byte) 22);
                            ec2Var.presentFragment(pj5Var);
                            return;
                        } else if (!ec2Var.w.isEmpty()) {
                            bxb bxbVar3 = (bxb) ec2Var.w.get(0);
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ec2Var.getParentActivity());
                            if (z4) {
                                M0 = fj6.M0(2131751294, null);
                                a0 = fj6.a0("DiscussionUnlinkChannelAlert", null, 2131751295, bxbVar3.title);
                            } else {
                                M0 = fj6.M0(2131751296, null);
                                a0 = fj6.a0("DiscussionUnlinkGroupAlert", null, 2131751293, bxbVar3.title);
                            }
                            alertDialog$Builder2.a.V = M0;
                            alertDialog$Builder2.a.X = nm.X2(a0);
                            alertDialog$Builder2.j(fj6.M0(2131751297, null), new md1(ec2Var, (byte) 25));
                            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                            ze zeVar = alertDialog$Builder2.a;
                            ec2Var.showDialog(zeVar);
                            TextView textView2 = (TextView) zeVar.d(-1);
                            if (textView2 != null) {
                                ane.X(textView2, yle.k7, null);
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
                af2 af2Var = (af2) this.b;
                ArrayList arrayList4 = af2Var.n;
                if (i > 2) {
                    zc0 zc0Var = (zc0) view;
                    lsb lsbVar = (lsb) arrayList4.get(i - 3);
                    boolean contains = af2Var.d.contains(lsbVar.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList5 = af2Var.d;
                    String str2 = lsbVar.reaction;
                    if (!contains) {
                        arrayList5.add(str2);
                    } else {
                        arrayList5.remove(str2);
                        if (af2Var.d.isEmpty()) {
                            ze2 ze2Var = af2Var.h;
                            if (ze2Var != null) {
                                ze2Var.q(2, arrayList4.size() + 1);
                            }
                            af2Var.i0(2, true);
                        }
                    }
                    Switch r0 = zc0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    ki2 ki2Var = zc0Var.d;
                    if (ki2Var != null) {
                        ki2Var.a(z5, true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ig2 ig2Var = (ig2) this.b;
                ch9 ch9Var = ig2Var.u1;
                gg2 gg2Var = ig2Var.p1;
                if (gg2Var.d.get(i) != ig2Var.E1 && ig2Var.J1 == null) {
                    ig2Var.E1 = (hg2) gg2Var.d.get(i);
                    ig2Var.I0();
                    gg2Var.E(i);
                    ig2Var.b.postDelayed(new fh0(ig2Var, i, (byte) 2), 100L);
                    while (i5 < ch9Var.getChildCount()) {
                        zoe zoeVar = (zoe) ch9Var.getChildAt(i5);
                        if (zoeVar != view && (vibVar = zoeVar.N) != null) {
                            nm.r(vibVar);
                            zoeVar.N.run();
                        }
                        i5++;
                    }
                    if (!((hg2) gg2Var.d.get(i)).a.a) {
                        ((zoe) view).e();
                    }
                    ig2Var.Q0(true);
                    return;
                }
                return;
            case 14:
                zh2 zh2Var = (zh2) this.b;
                v6f G = zh2Var.Y1.G(i - 1);
                if (G != null) {
                    l61 l61Var = zh2Var.T1;
                    if (!l61Var.h(G)) {
                        int i16 = G.d;
                        if (i16 == -1) {
                            zh2Var.Z1 = true;
                            l61Var.h = true;
                            zh2Var.Y1.O(true);
                            zh2Var.U0(true);
                            return;
                        }
                        int i17 = zh2.e2;
                        if (i16 == -2) {
                            zh2Var.Z1 = false;
                            l61Var.h = false;
                            zh2Var.Y1.O(true);
                            zh2Var.U0(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ubf ubfVar2 = ((zm2) this.b).c;
                if (ubfVar2 != null) {
                    ubfVar2.a((vm2) vm2.a().get(i));
                    return;
                }
                return;
            case 16:
                gp2 gp2Var = (gp2) this.b;
                int i18 = gp2Var.R1.G(i - 1).d;
                if (i18 == 151) {
                    gp2Var.V0(false);
                    return;
                } else if (i18 == 150) {
                    gp2Var.V0(true);
                    return;
                } else {
                    return;
                }
            case 17:
                ly2 ly2Var = (ly2) this.b;
                juc jucVar2 = ((ny2) view).d;
                oy2 oy2Var = ly2Var.a;
                c73 reactionsWindow = oy2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (jucVar2 instanceof nuc) {
                    qeb.c(null, oy2Var.c0, oy2Var.z.getContext(), new ga2(ly2Var, (byte) 12));
                    return;
                }
                my2 my2Var = oy2Var.l;
                if (my2Var != null) {
                    my2Var.i0(jucVar2.set, TextUtils.join("", oy2Var.o));
                }
                oy2Var.d();
                return;
            case 18:
                h03 h03Var = (h03) this.b;
                if (h03Var.f && h03Var.e) {
                    u42 u42Var2 = h03Var.d;
                    ArrayList arrayList6 = u42Var2.e;
                    if (arrayList6 != null && i >= 0 && i < arrayList6.size()) {
                        O = (d03) u42Var2.e.get(i);
                    }
                } else {
                    int S2 = h03Var.c.S(i);
                    int Q2 = h03Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = h03Var.c.O(S2, Q2);
                    } else {
                        return;
                    }
                }
                if (i >= 0) {
                    h03Var.finishFragment();
                    if (O != null && (g03Var = h03Var.r) != null) {
                        g03Var.z0(O);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                d33 d33Var = (d33) this.b;
                ch9 ch9Var2 = d33Var.m1;
                if (i > 3) {
                    d33Var.X1 = (ukc) d33Var.S1.get(i - 4);
                    if (view instanceof sj5) {
                        ((sj5) view).c(true, true);
                    }
                    for (int i19 = 0; i19 < ch9Var2.getChildCount(); i19++) {
                        View childAt = ch9Var2.getChildAt(i19);
                        if (childAt != view && (childAt instanceof sj5)) {
                            ((sj5) childAt).c(false, true);
                        }
                    }
                    return;
                }
                return;
            case 20:
                ya3 ya3Var = (ya3) this.b;
                ArrayList arrayList7 = ya3Var.n3;
                bb3 bb3Var = ya3Var.z3;
                if ((view instanceof ra3) && i >= 0 && i < arrayList7.size()) {
                    ta3 ta3Var = (ta3) arrayList7.get(i);
                    if (ta3Var != null) {
                        int i20 = ta3Var.h;
                        if (i20 >= 0) {
                            ya3Var.t3[i20] = !zArr[i20];
                            ya3Var.M1(true);
                            return;
                        } else if (i20 == -2) {
                            bb3Var.presentFragment(new DataAutoDownloadActivity(ya3Var.j3 - 1));
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (view instanceof pie) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(bb3Var.getParentActivity());
                    alertDialog$Builder3.a.V = fj6.M0(2131745617, null);
                    alertDialog$Builder3.a.X = fj6.M0(2131745618, null);
                    alertDialog$Builder3.j(fj6.M0(2131745646, null), new ua3(ya3Var));
                    alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
                    ze zeVar2 = alertDialog$Builder3.a;
                    bb3Var.showDialog(zeVar2);
                    TextView textView3 = (TextView) zeVar2.d(-1);
                    if (textView3 != null) {
                        ane.X(textView3, yle.k7, null);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 21:
                ((rl3) this.b).i((zj3) view, false);
                return;
            case 22:
                yo3 yo3Var = (yo3) this.b;
                if (view instanceof um5) {
                    um5 um5Var = (um5) view;
                    if (um5Var.I) {
                        el3 el3Var = yo3Var.Y;
                        if (el3Var != null) {
                            el3Var.a.q5(um5Var.getDialogId(), view);
                            return;
                        }
                        return;
                    }
                }
                el3 el3Var2 = yo3Var.Y;
                if (el3Var2 != null) {
                    an3 an3Var = el3Var2.a;
                    long longValue2 = ((Long) view.getTag()).longValue();
                    if (an3Var.q2) {
                        if (an3Var.P5(longValue2)) {
                            if (!an3Var.N2.isEmpty()) {
                                an3Var.t3(longValue2, an3Var.H2(longValue2, null));
                                an3Var.G5();
                                aVar = ((e) an3Var).actionBar;
                                aVar.t(true);
                                return;
                            }
                            an3Var.r3(longValue2, 0L, true, null);
                            return;
                        }
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (gj3.D(longValue2)) {
                        bundle3.putLong("user_id", longValue2);
                    } else {
                        bundle3.putLong("chat_id", -longValue2);
                    }
                    an3Var.m3();
                    if (nm.S1() && an3Var.i0 != null) {
                        int i21 = 0;
                        while (true) {
                            zm3[] zm3VarArr = an3Var.i0;
                            if (i21 < zm3VarArr.length) {
                                hl3 hl3Var = zm3VarArr[i21].d;
                                an3Var.u2.a = longValue2;
                                hl3Var.s = longValue2;
                                i21++;
                            } else {
                                int i22 = mk7.A5;
                                an3Var.O5(512, true);
                            }
                        }
                    }
                    if (an3Var.s2 != null) {
                        if (an3Var.getMessagesController().C(bundle3, an3Var, null, null)) {
                            an3Var.getNotificationCenter().k(4, new Object[0]);
                            an3Var.presentFragment(new yv1(bundle3));
                            return;
                        }
                        return;
                    } else if (an3Var.getMessagesController().C(bundle3, an3Var, null, null)) {
                        an3Var.presentFragment(new yv1(bundle3));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 23:
                f04 f04Var = (f04) this.b;
                w04 w04Var = f04Var.r;
                Object E = f04Var.c.E(i);
                if (E instanceof ntb) {
                    ntbVar = (ntb) E;
                    document = ntbVar.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                } else {
                    return;
                }
                qbf qbfVar = w04Var.x1;
                if (qbfVar != null) {
                    qbfVar.i(ntbVar, document, Boolean.TRUE);
                }
                w04Var.dismiss();
                return;
            case 24:
                l04 l04Var = (l04) this.b;
                w04 w04Var2 = l04Var.s;
                k04 k04Var = l04Var.c;
                if (i >= 0) {
                    l04Var.d.getClass();
                    if (RecyclerView.X(view).f != 4) {
                        ArrayList arrayList8 = k04Var.s;
                        ArrayList arrayList9 = k04Var.w;
                        if (i < arrayList8.size()) {
                            document2 = (TLRPC.Document) k04Var.s.get(i);
                        }
                        if (document2 == w04Var2.n1) {
                            r51 r51Var = w04Var2.y1;
                            if (r51Var != null) {
                                r51Var.run();
                            }
                            w04Var2.dismiss();
                            return;
                        }
                        if (i >= arrayList9.size()) {
                            longValue = 0;
                        } else {
                            longValue = ((Long) arrayList9.get(i)).longValue();
                        }
                        if (document2 == null && (view instanceof a04) && (cnVar = ((a04) view).d) != null) {
                            document2 = cnVar.e;
                        }
                        if (document2 == null && longValue != 0) {
                            document2 = cn.e(w04Var2.a, longValue);
                        }
                        if (document2 != null) {
                            qbf qbfVar2 = w04Var2.x1;
                            if (qbfVar2 != null) {
                                qbfVar2.i(k04Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                            }
                            w04Var2.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 25:
                u54 u54Var = ((g44) this.b).J;
                int i23 = u54Var.g1;
                if (view.getTag() instanceof juc) {
                    juc jucVar3 = (juc) view.getTag();
                    ArrayList arrayList10 = new ArrayList();
                    e eVar2 = u54Var.c2;
                    ArrayList arrayList11 = zz6.e0(i23).w0[1];
                    while (i5 < arrayList11.size()) {
                        juc jucVar4 = (juc) arrayList11.get(i5);
                        if (jucVar4 != null && jucVar4.set != null) {
                            ?? tLObject3 = new TLObject();
                            TLRPC.StickerSet stickerSet3 = jucVar4.set;
                            tLObject3.id = stickerSet3.id;
                            tLObject3.access_hash = stickerSet3.access_hash;
                            arrayList10.add(tLObject3);
                            if (jucVar3 != null && (stickerSet2 = jucVar3.set) != null && stickerSet2.id == jucVar4.set.id) {
                                i4 = i5;
                            }
                        }
                        i5++;
                    }
                    zz6.e0(i23).g1(true, true);
                    Context context2 = u54Var.getContext();
                    if (eVar2 == null) {
                        resourceProvider = u54Var.d2;
                    } else {
                        resourceProvider = eVar2.getResourceProvider();
                    }
                    f24 f24Var = new f24(eVar2, context2, resourceProvider, arrayList10);
                    if (i4 >= 0) {
                        f24Var.H1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(f24Var);
                        return;
                    } else {
                        f24Var.show();
                        return;
                    }
                }
                return;
            case 26:
                u54 u54Var2 = ((m54) this.b).w;
                u54Var2.x1.f(new y4f(u54Var2.getContext(), new v34(u54Var2), u54Var2.B1, u54Var2.C1, u54Var2.D1, (juc) view.getTag(), u54Var2.d2));
                return;
            case 27:
                ((fj4) this.b).n0(i, view);
                return;
            case 28:
                a(i, view);
                return;
            default:
                wj4 wj4Var = (wj4) this.b;
                ArrayList arrayList12 = wj4Var.Y1;
                int i24 = i - 1;
                if (i24 >= 0 && i24 < arrayList12.size()) {
                    ak4 ak4Var = (ak4) arrayList12.get(i24);
                    int i25 = ak4Var.a;
                    if (i25 == 7) {
                        wj4Var.dismiss();
                        wj4Var.q1.presentFragment(new fj4(wj4Var.S1, ak4Var.m));
                        return;
                    } else if (i25 == 8) {
                        wj4Var.U0();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
