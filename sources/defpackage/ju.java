package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ju implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public ju(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }

    @Override
    public final void run() {
        int i;
        Context context;
        boolean z;
        int i2;
        int i3;
        int L;
        boolean z2;
        int i4;
        byte b = this.a;
        wqb wqbVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                sx sxVar = (sx) obj;
                if (sxVar != null) {
                    sxVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new zv1(ow6.k(j, "user_id")));
                    return;
                }
                return;
            case 1:
                h40 h40Var = (h40) ((m30) obj).c;
                if (j == h40Var.o && (i = h40Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    h40Var.w = false;
                    h40Var.s(3);
                    h40Var.i.removeCallbacks(h40Var.D);
                    h40Var.h.b("recording started: retainedDurationMs=" + h40.r(h40Var.p));
                    return;
                }
                return;
            case 2:
                String str = ifc.a;
                mb3 mb3Var = ((q74) ((o40) ((nz6) obj).c)).a.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 1010, new lb3(U, j));
                return;
            case 3:
                ((rv0) obj).presentFragment(zv1.ha(j));
                return;
            case 4:
                ((d01) obj).a(j);
                return;
            case 5:
                z71 z71Var = (z71) obj;
                z71Var.getClass();
                v31 Q = d41.b0(z71Var).Q(2131624052, 36, nd6.a0(null, null, 2131752594, hm.i0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((lz1) obj).presentFragment(zv1.ha(j));
                return;
            case 7:
                i52 i52Var = (i52) obj;
                o22 o22Var = i52Var.b;
                if (!i52Var.L && i52Var.M0 && i52Var.isShown()) {
                    b22 b22Var = o22Var.o3;
                    e eVar = o22Var.Z1;
                    if ((b22Var.Q() <= hm.L(20.0f) || i52Var.C0 || i52Var.L0) && SystemClock.uptimeMillis() < j) {
                        i52Var.postDelayed(i52Var.P0, 32L);
                        return;
                    }
                    i52Var.P0 = null;
                    wqb wqbVar2 = i52Var.a;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = i52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, context);
                        String M0 = nd6.M0(2131742824, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        g52 g52Var = new g52(i52Var, context);
                        g52Var.setTextSize(1, 18.0f);
                        asb.X(g52Var, brb.j5, wqbVar2);
                        asb.D(g52Var, brb.t5, wqbVar2);
                        g52Var.setHint(nd6.M0(2131742788, null));
                        g52Var.setText(i52Var.t0);
                        g52Var.setSelection(g52Var.length());
                        g52Var.setInputType(147457);
                        g52Var.setMaxLines(5);
                        g52Var.setImeOptions(6);
                        asb.F(g52Var, brb.k6, brb.l6, brb.p7, wqbVar2);
                        g52Var.setBackground(null);
                        g52Var.setPadding(0, hm.L(10.0f), hm.L(48.0f), hm.L(10.0f));
                        ai2 ai2Var = new ai2(1, wqbVar2, context);
                        int i6 = brb.i6;
                        hg0 f0 = brb.f0(brb.v0(i6, wqbVar2), 7, hm.L(12.0f));
                        wrb M = asb.M(i6);
                        ai2Var.setBackground(f0);
                        asb.j(ai2Var, f0, null, M, wqbVar2);
                        String M02 = nd6.M0(2131742695, null);
                        if (i52Var.u0 && i52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ai2Var.e(M02, "", z, false, false);
                        ai2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ai2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (nd6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        ai2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (nd6.a0) {
                            i3 = hm.L(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int L2 = hm.L(12.0f);
                        if (nd6.a0) {
                            L = 0;
                        } else {
                            L = hm.L(4.0f);
                        }
                        ai2Var.setPadding(i3, L2, L, hm.L(12.0f));
                        if (i52Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ai2Var.setEnabled(z2);
                        ai2Var.setOnClickListener(new qe(ai2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(g52Var, dve.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(ai2Var, dve.t(-1, -2, 83, 8, 0, 8, 0));
                        ieVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        ieVar.a = hm.L(292.0f);
                        alertDialog$Builder.g(nd6.M0(2131752538, null), new d32((byte) 6));
                        alertDialog$Builder.j(nd6.M0(2131754479, null), new jf(i52Var, g52Var, ai2Var, (byte) 22));
                        i52Var.U0 = ieVar;
                        ieVar.k0 = false;
                        ieVar.setOnShowListener(new ih(g52Var, (byte) 3));
                        ieVar.setOnDismissListener(new o1(i52Var, (byte) 15));
                        ieVar.create();
                        Window window = ieVar.getWindow();
                        Rect rect = new Rect();
                        o22Var.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                        if (window != null && rect.height() > 0) {
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            View decorView = window.getDecorView();
                            int i7 = attributes.width;
                            if (i7 <= 0) {
                                i7 = rect.width();
                            }
                            if (attributes.width > 0) {
                                i4 = 1073741824;
                            } else {
                                i4 = Integer.MIN_VALUE;
                            }
                            decorView.measure(View.MeasureSpec.makeMeasureSpec(i7, i4), View.MeasureSpec.makeMeasureSpec(rect.height(), Integer.MIN_VALUE));
                            attributes.gravity = 49;
                            attributes.y = Math.max(0, (rect.height() - decorView.getMeasuredHeight()) / 2);
                            window.setAttributes(attributes);
                        }
                        ieVar.show();
                        View c = ieVar.c(-1);
                        if ((c instanceof TextView) && !TextUtils.isEmpty(i52Var.t0)) {
                            g52Var.addTextChangedListener(new h52(g52Var, (TextView) c));
                            return;
                        }
                        return;
                    }
                    return;
                }
                i52Var.P0 = null;
                return;
            case 8:
                y82 y82Var = (y82) obj;
                jk.J(y82Var.b.Z1.getParentActivity(), j, new rk6(y82Var, (byte) 17), y82Var.a);
                return;
            case 9:
                hm.c3(new hb2((qu0) obj, g6f.b(g6f.c(j)), (byte) 15));
                return;
            case 10:
                dq2 dq2Var = (dq2) obj;
                ye7.t1(dq2Var.a).a3(this.b, dq2Var.o1, true, false, new rp2(dq2Var, (byte) 1));
                return;
            case 11:
                lq2 lq2Var = (lq2) obj;
                lq2Var.i = null;
                lq2Var.g.l(j);
                lq2Var.l++;
                lq2Var.a();
                kq2 kq2Var = lq2Var.h;
                if (kq2Var != null) {
                    kq2Var.V();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((yh3) obj).s.g0(j, false);
                return;
            case 14:
                bl3 bl3Var = (bl3) obj;
                bl3Var.U4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(mh7.a(j, 0L));
                bl3Var.E2.q(bl3Var, arrayList, null, false, bl3Var.L2, bl3Var.M2, bl3Var.N2, null);
                return;
            case 15:
                a0a a0aVar = (a0a) obj;
                a0aVar.getClass();
                try {
                    nh7.a0(a0aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 16:
                ((db5) obj).f1(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((b86) obj).presentFragment(zv1.ha(j));
                return;
            case 19:
                hf6 hf6Var = (hf6) obj;
                ArrayList arrayList2 = hf6Var.b;
                zj6 zj6Var = hf6Var.a;
                gf6 gf6Var = (gf6) zj6Var.f(j);
                zj6Var.l(j);
                if (gf6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = hf6Var.getMessagesController().k1(gf6Var.a);
                    tL_messages_editMessage.id = gf6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    hf6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new ze6(hf6Var, (byte) 1));
                    arrayList2.remove(gf6Var);
                    hf6Var.l(gf6Var, 1);
                    hm.c3(new cf6(hf6Var, gf6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        hf6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                zv1 zv1Var = ((oq1) obj).f;
                zv1Var.M5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == zv1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                zv1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((rv7) obj).a(Long.valueOf(j));
                return;
            case 22:
                av7.b.add(Long.valueOf(j));
                av7.j(j, 60000L);
                ((kf7) obj).run();
                v31 Q2 = av7.h().Q(2131623990, 36, nd6.M0(2131749476, null));
                Q2.u = true;
                Q2.j();
                return;
            case 23:
                x88 x88Var = ((q78) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                x88Var.a0(z3);
                return;
            case 24:
                hm.d3((i88) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 25:
                ag8 ag8Var = (ag8) obj;
                ag8Var.getClass();
                ag8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                hm.d3(new wf8(ag8Var, (byte) 1), 100L);
                return;
            case 26:
                bh8 bh8Var = (bh8) obj;
                xu4 xu4Var = gh8.b;
                if (bh8Var != null) {
                    xu4Var.put(Long.valueOf(j), bh8Var);
                }
                if (xu4Var.get(Long.valueOf(j)) == null) {
                    gh8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                ArrayList arrayList3 = (ArrayList) gh8.d.remove(Long.valueOf(j));
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i5 < size) {
                        Object obj2 = arrayList3.get(i5);
                        i5++;
                        ((Runnable) obj2).run();
                    }
                    return;
                }
                return;
            case 27:
                yl8 yl8Var = (yl8) obj;
                Activity u0 = hm.u0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            wqbVar = S2.getResourceProvider();
                        }
                    }
                    new x1b(u0, wqbVar, this.b, 15, "", new vl8(yl8Var, (byte) 0), 0L).show();
                    return;
                }
                wqbVar = new f73();
                new x1b(u0, wqbVar, this.b, 15, "", new vl8(yl8Var, (byte) 0), 0L).show();
                return;
            case 28:
                qj9 qj9Var = (qj9) obj;
                jk.J(qj9Var.getParentActivity(), j, new dr8(qj9Var, (byte) 8), qj9Var.getResourceProvider());
                return;
            default:
                l5a l5aVar = (l5a) obj;
                HashSet hashSet = l5aVar.Z1;
                hashSet.remove(Long.valueOf(j));
                l5aVar.T1.b(true, hashSet, new g5a(l5aVar, (byte) 4), null);
                l5aVar.j1(true, false);
                return;
        }
    }

    public ju(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
