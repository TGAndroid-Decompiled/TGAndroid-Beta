package defpackage;

import android.app.Activity;
import android.content.Context;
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
public final class hu implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public hu(long j, Object obj, byte b) {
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
        int M;
        boolean z2;
        int i4;
        byte b = this.a;
        rxb rxbVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                px pxVar = (px) obj;
                if (pxVar != null) {
                    pxVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new gw1(a37.k(j, "user_id")));
                    return;
                }
                return;
            case 1:
                q40 q40Var = (q40) ((t30) obj).c;
                if (j == q40Var.o && (i = q40Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    q40Var.w = false;
                    q40Var.u(3);
                    q40Var.i.removeCallbacks(q40Var.D);
                    q40Var.h.b("recording started: retainedDurationMs=" + q40.t(q40Var.p));
                    return;
                }
                return;
            case 2:
                String str = gmc.a;
                zc3 zc3Var = ((j94) ((x40) ((vj2) obj).c)).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1010, new yc3(U, j));
                return;
            case 3:
                ((aw0) obj).presentFragment(gw1.da(j));
                return;
            case 4:
                ((m01) obj).a(j);
                return;
            case 5:
                l81 l81Var = (l81) obj;
                l81Var.getClass();
                e41 Q = m41.b0(l81Var).Q(2131624053, 36, fi6.a0(null, null, 2131752620, bm.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((sz1) obj).presentFragment(gw1.da(j));
                return;
            case 7:
                u52 u52Var = (u52) obj;
                b32 b32Var = u52Var.d;
                if (!u52Var.W && u52Var.W0 && u52Var.isShown()) {
                    k22 k22Var = b32Var.y2;
                    e eVar = b32Var.k1;
                    if ((k22Var.J() <= bm.M(20.0f) || u52Var.M0 || u52Var.V0) && SystemClock.uptimeMillis() < j) {
                        u52Var.postDelayed(u52Var.Z0, 32L);
                        return;
                    }
                    u52Var.Z0 = null;
                    rxb rxbVar2 = u52Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = u52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, context);
                        String M0 = fi6.M0(2131742758, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        s52 s52Var = new s52(u52Var, context);
                        s52Var.setTextSize(1, 18.0f);
                        xyb.X(s52Var, vxb.d5, rxbVar2);
                        xyb.D(s52Var, vxb.n5, rxbVar2);
                        s52Var.setHint(fi6.M0(2131742722, null));
                        s52Var.setText(u52Var.E0);
                        s52Var.setSelection(s52Var.length());
                        s52Var.setInputType(147457);
                        s52Var.setMaxLines(5);
                        s52Var.setImeOptions(6);
                        xyb.F(s52Var, vxb.e6, vxb.f6, vxb.j7, rxbVar2);
                        s52Var.setBackground(null);
                        s52Var.setPadding(0, bm.M(10.0f), bm.M(48.0f), bm.M(10.0f));
                        dj2 dj2Var = new dj2(1, rxbVar2, context);
                        int i6 = vxb.c6;
                        tv9 c0 = vxb.c0(vxb.u0(i6, rxbVar2), 7, bm.M(12.0f));
                        tyb M2 = xyb.M(i6);
                        dj2Var.setBackground(c0);
                        xyb.j(dj2Var, c0, null, M2, rxbVar2);
                        String M02 = fi6.M0(2131742629, null);
                        if (u52Var.F0 && u52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        dj2Var.e(M02, "", z, false, false);
                        dj2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (fi6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (fi6.a0) {
                            i3 = bm.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = bm.M(12.0f);
                        if (fi6.a0) {
                            M = 0;
                        } else {
                            M = bm.M(4.0f);
                        }
                        dj2Var.setPadding(i3, M3, M, bm.M(12.0f));
                        if (u52Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        dj2Var.setEnabled(z2);
                        dj2Var.setOnClickListener(new le(dj2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(s52Var, x2f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(dj2Var, x2f.t(-1, -2, 83, 8, 0, 8, 0));
                        deVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        deVar.a = bm.M(292.0f);
                        alertDialog$Builder.g(fi6.M0(2131752564, null), new p32((byte) 6));
                        alertDialog$Builder.j(fi6.M0(2131754479, null), new cf(u52Var, s52Var, dj2Var, (byte) 22));
                        u52Var.e1 = deVar;
                        deVar.k0 = false;
                        deVar.setOnShowListener(new ch(s52Var, (byte) 3));
                        deVar.setOnDismissListener(new o1(u52Var, (byte) 15));
                        deVar.create();
                        Window window = deVar.getWindow();
                        int i7 = b32Var.g0;
                        int i8 = b32Var.h0;
                        gz gzVar = b32Var.T;
                        int max = (i8 - gzVar.c) - Math.max(gzVar.g, gzVar.e);
                        if (window != null && i7 > 0 && max > 0) {
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            View decorView = window.getDecorView();
                            int i9 = attributes.width;
                            if (i9 > 0) {
                                i4 = 1073741824;
                            } else {
                                i9 = i7;
                                i4 = Integer.MIN_VALUE;
                            }
                            decorView.measure(View.MeasureSpec.makeMeasureSpec(i9, i4), View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                            attributes.gravity = 49;
                            attributes.y = Math.max(0, (max - decorView.getMeasuredHeight()) / 2);
                            window.setAttributes(attributes);
                        }
                        deVar.show();
                        View d = deVar.d(-1);
                        if ((d instanceof TextView) && !TextUtils.isEmpty(u52Var.E0)) {
                            s52Var.addTextChangedListener(new t52(s52Var, (TextView) d));
                            return;
                        }
                        return;
                    }
                    return;
                }
                u52Var.Z0 = null;
                return;
            case 8:
                q92 q92Var = (q92) obj;
                dk.I(q92Var.d.k1.getParentActivity(), j, new pv2(q92Var), q92Var.c);
                return;
            case 9:
                bm.f3(new kc2((zu0) obj, wdf.b(wdf.c(j)), (byte) 12));
                return;
            case 10:
                ir2 ir2Var = (ir2) obj;
                ij7.s1(ir2Var.a).Z2(this.b, ir2Var.k1, true, false, new wq2(ir2Var, (byte) 1));
                return;
            case 11:
                qr2 qr2Var = (qr2) obj;
                qr2Var.i = null;
                qr2Var.g.l(j);
                qr2Var.l++;
                qr2Var.a();
                pr2 pr2Var = qr2Var.h;
                if (pr2Var != null) {
                    pr2Var.Y0();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((kj3) obj).s.g0(j, false);
                return;
            case 14:
                nm3 nm3Var = (nm3) obj;
                nm3Var.V4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(vl7.a(j, 0L));
                nm3Var.E2.r(nm3Var, arrayList, null, false, nm3Var.L2, nm3Var.M2, nm3Var.N2, null);
                return;
            case 15:
                z5a z5aVar = (z5a) obj;
                z5aVar.getClass();
                try {
                    wl7.a0(z5aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 16:
                ((sf5) obj).Z0(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((rc6) obj).presentFragment(gw1.da(j));
                return;
            case 19:
                zj6 zj6Var = (zj6) obj;
                ArrayList arrayList2 = zj6Var.b;
                ro6 ro6Var = zj6Var.a;
                yj6 yj6Var = (yj6) ro6Var.f(j);
                ro6Var.l(j);
                if (yj6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = zj6Var.getMessagesController().j1(yj6Var.a);
                    tL_messages_editMessage.id = yj6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    zj6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new rj6(zj6Var, (byte) 1));
                    arrayList2.remove(yj6Var);
                    zj6Var.l(yj6Var, 1);
                    bm.f3(new uj6(zj6Var, yj6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        zj6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                gw1 gw1Var = ((wq1) obj).f;
                gw1Var.L5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == gw1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                gw1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((nt7) obj).a(Long.valueOf(j));
                return;
            case 22:
                a18.b.add(Long.valueOf(j));
                a18.j(j, 60000L);
                ((cj7) obj).run();
                e41 Q2 = a18.h().Q(2131623990, 36, fi6.M0(2131749475, null));
                Q2.u = true;
                Q2.j();
                return;
            case 23:
                bf8 bf8Var = ((vd8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                bf8Var.U(z3);
                return;
            case 24:
                bm.g3((ne8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 25:
                gm8 gm8Var = (gm8) obj;
                gm8Var.getClass();
                gm8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                bm.g3(new cm8(gm8Var, (byte) 1), 100L);
                return;
            case 26:
                hn8 hn8Var = (hn8) obj;
                tx4 tx4Var = mn8.b;
                if (hn8Var != null) {
                    tx4Var.put(Long.valueOf(j), hn8Var);
                }
                if (tx4Var.get(Long.valueOf(j)) == null) {
                    mn8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                mn8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) mn8.d.remove(Long.valueOf(j));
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
                ds8 ds8Var = (ds8) obj;
                Activity v0 = bm.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            rxbVar = S2.getResourceProvider();
                        }
                    }
                    new v8b(v0, rxbVar, this.b, 15, "", new as8(ds8Var, (byte) 0), 0L).show();
                    return;
                }
                rxbVar = new s83();
                new v8b(v0, rxbVar, this.b, 15, "", new as8(ds8Var, (byte) 0), 0L).show();
                return;
            case 28:
                pp9 pp9Var = (pp9) obj;
                dk.I(pp9Var.getParentActivity(), j, new fv8(pp9Var, (byte) 7), pp9Var.getResourceProvider());
                return;
            default:
                oba obaVar = (oba) obj;
                HashSet hashSet = obaVar.V1;
                hashSet.remove(Long.valueOf(j));
                obaVar.P1.b(true, hashSet, new jba(obaVar, (byte) 4), null);
                obaVar.d1(true, false);
                return;
        }
    }

    public hu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
