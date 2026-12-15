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
        cyb cybVar = null;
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
                    S.presentFragment(new gw1(g37.k(j, "user_id")));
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
                String str = smc.a;
                zc3 zc3Var = ((m94) ((x40) ((vj2) obj).c)).a.s;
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
                e41 Q = m41.b0(l81Var).Q(2131624053, 36, ki6.a0(null, null, 2131752620, bm.j0(j, false, false)));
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
                    cyb cybVar2 = u52Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = u52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar2, context);
                        String M0 = ki6.M0(2131742758, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        s52 s52Var = new s52(u52Var, context);
                        s52Var.setTextSize(1, 18.0f);
                        izb.X(s52Var, gyb.d5, cybVar2);
                        izb.D(s52Var, gyb.n5, cybVar2);
                        s52Var.setHint(ki6.M0(2131742722, null));
                        s52Var.setText(u52Var.E0);
                        s52Var.setSelection(s52Var.length());
                        s52Var.setInputType(147457);
                        s52Var.setMaxLines(5);
                        s52Var.setImeOptions(6);
                        izb.F(s52Var, gyb.e6, gyb.f6, gyb.j7, cybVar2);
                        s52Var.setBackground(null);
                        s52Var.setPadding(0, bm.M(10.0f), bm.M(48.0f), bm.M(10.0f));
                        dj2 dj2Var = new dj2(1, cybVar2, context);
                        int i6 = gyb.c6;
                        zv9 c0 = gyb.c0(gyb.u0(i6, cybVar2), 7, bm.M(12.0f));
                        ezb M2 = izb.M(i6);
                        dj2Var.setBackground(c0);
                        izb.j(dj2Var, c0, null, M2, cybVar2);
                        String M02 = ki6.M0(2131742629, null);
                        if (u52Var.F0 && u52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        dj2Var.e(M02, "", z, false, false);
                        dj2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (ki6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (ki6.a0) {
                            i3 = bm.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = bm.M(12.0f);
                        if (ki6.a0) {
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
                        linearLayout.addView(s52Var, l3f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(dj2Var, l3f.t(-1, -2, 83, 8, 0, 8, 0));
                        deVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        deVar.a = bm.M(292.0f);
                        alertDialog$Builder.g(ki6.M0(2131752564, null), new p32((byte) 6));
                        alertDialog$Builder.j(ki6.M0(2131754479, null), new cf(u52Var, s52Var, dj2Var, (byte) 22));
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
                bm.f3(new kc2((zu0) obj, kef.b(kef.c(j)), (byte) 12));
                return;
            case 10:
                ir2 ir2Var = (ir2) obj;
                oj7.s1(ir2Var.a).Z2(this.b, ir2Var.k1, true, false, new wq2(ir2Var, (byte) 1));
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
                ((lj3) obj).s.g0(j, false);
                return;
            case 14:
                om3 om3Var = (om3) obj;
                om3Var.V4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(bm7.a(j, 0L));
                om3Var.E2.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, null);
                return;
            case 15:
                f6a f6aVar = (f6a) obj;
                f6aVar.getClass();
                try {
                    cm7.a0(f6aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 16:
                ((xf5) obj).Z0(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((wc6) obj).presentFragment(gw1.da(j));
                return;
            case 19:
                ek6 ek6Var = (ek6) obj;
                ArrayList arrayList2 = ek6Var.b;
                wo6 wo6Var = ek6Var.a;
                dk6 dk6Var = (dk6) wo6Var.f(j);
                wo6Var.l(j);
                if (dk6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = ek6Var.getMessagesController().j1(dk6Var.a);
                    tL_messages_editMessage.id = dk6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    ek6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new wj6(ek6Var, (byte) 1));
                    arrayList2.remove(dk6Var);
                    ek6Var.l(dk6Var, 1);
                    bm.f3(new zj6(ek6Var, dk6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        ek6Var.r(true);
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
                ((tt7) obj).a(Long.valueOf(j));
                return;
            case 22:
                g18.b.add(Long.valueOf(j));
                g18.j(j, 60000L);
                ((ij7) obj).run();
                e41 Q2 = g18.h().Q(2131623990, 36, ki6.M0(2131749475, null));
                Q2.u = true;
                Q2.j();
                return;
            case 23:
                hf8 hf8Var = ((be8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                hf8Var.U(z3);
                return;
            case 24:
                bm.g3((te8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 25:
                mm8 mm8Var = (mm8) obj;
                mm8Var.getClass();
                mm8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                bm.g3(new im8(mm8Var, (byte) 1), 100L);
                return;
            case 26:
                nn8 nn8Var = (nn8) obj;
                yx4 yx4Var = sn8.b;
                if (nn8Var != null) {
                    yx4Var.put(Long.valueOf(j), nn8Var);
                }
                if (yx4Var.get(Long.valueOf(j)) == null) {
                    sn8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                sn8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) sn8.d.remove(Long.valueOf(j));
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
                js8 js8Var = (js8) obj;
                Activity v0 = bm.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            cybVar = S2.getResourceProvider();
                        }
                    }
                    new b9b(v0, cybVar, this.b, 15, "", new gs8(js8Var, (byte) 0), 0L).show();
                    return;
                }
                cybVar = new s83();
                new b9b(v0, cybVar, this.b, 15, "", new gs8(js8Var, (byte) 0), 0L).show();
                return;
            case 28:
                wp9 wp9Var = (wp9) obj;
                dk.I(wp9Var.getParentActivity(), j, new lv8(wp9Var, (byte) 7), wp9Var.getResourceProvider());
                return;
            default:
                uba ubaVar = (uba) obj;
                HashSet hashSet = ubaVar.V1;
                hashSet.remove(Long.valueOf(j));
                ubaVar.P1.b(true, hashSet, new pba(ubaVar, (byte) 4), null);
                ubaVar.d1(true, false);
                return;
        }
    }

    public hu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
