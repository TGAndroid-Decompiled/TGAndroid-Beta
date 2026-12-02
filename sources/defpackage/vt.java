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
public final class vt implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public vt(long j, Object obj, byte b) {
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
        stb stbVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ex exVar = (ex) obj;
                if (exVar != null) {
                    exVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new bw1(ny6.k(j, "user_id")));
                    return;
                }
                return;
            case 1:
                e40 e40Var = (e40) ((j30) obj).c;
                if (j == e40Var.o && (i = e40Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    e40Var.w = false;
                    e40Var.s(3);
                    e40Var.i.removeCallbacks(e40Var.D);
                    e40Var.h.b("recording started: retainedDurationMs=" + e40.r(e40Var.p));
                    return;
                }
                return;
            case 2:
                String str = hic.a;
                dc3 dc3Var = ((o84) ((l40) ((aj2) obj).c)).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1010, new cc3(U, j));
                return;
            case 3:
                ((pv0) obj).presentFragment(bw1.ga(j));
                return;
            case 4:
                ((b01) obj).a(j);
                return;
            case 5:
                x71 x71Var = (x71) obj;
                x71Var.getClass();
                t31 Q = b41.b0(x71Var).Q(2131624052, 36, pf6.a0(null, null, 2131752618, ol.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((nz1) obj).presentFragment(bw1.ga(j));
                return;
            case 7:
                p52 p52Var = (p52) obj;
                w22 w22Var = p52Var.d;
                if (!p52Var.W && p52Var.W0 && p52Var.isShown()) {
                    f22 f22Var = w22Var.y2;
                    e eVar = w22Var.k1;
                    if ((f22Var.R() <= ol.M(20.0f) || p52Var.M0 || p52Var.V0) && SystemClock.uptimeMillis() < j) {
                        p52Var.postDelayed(p52Var.Z0, 32L);
                        return;
                    }
                    p52Var.Z0 = null;
                    stb stbVar2 = p52Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = p52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, context);
                        String M0 = pf6.M0(2131742842, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        n52 n52Var = new n52(p52Var, context);
                        n52Var.setTextSize(1, 18.0f);
                        vub.X(n52Var, xtb.j5, stbVar2);
                        vub.D(n52Var, xtb.t5, stbVar2);
                        n52Var.setHint(pf6.M0(2131742806, null));
                        n52Var.setText(p52Var.E0);
                        n52Var.setSelection(n52Var.length());
                        n52Var.setInputType(147457);
                        n52Var.setMaxLines(5);
                        n52Var.setImeOptions(6);
                        vub.F(n52Var, xtb.k6, xtb.l6, xtb.p7, stbVar2);
                        n52Var.setBackground(null);
                        n52Var.setPadding(0, ol.M(10.0f), ol.M(48.0f), ol.M(10.0f));
                        ii2 ii2Var = new ii2(1, stbVar2, context);
                        int i6 = xtb.i6;
                        eg0 f0 = xtb.f0(xtb.v0(i6, stbVar2), 7, ol.M(12.0f));
                        rub M2 = vub.M(i6);
                        ii2Var.setBackground(f0);
                        vub.j(ii2Var, f0, null, M2, stbVar2);
                        String M02 = pf6.M0(2131742713, null);
                        if (p52Var.F0 && p52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ii2Var.e(M02, "", z, false, false);
                        ii2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ii2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (pf6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        ii2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (pf6.a0) {
                            i3 = ol.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = ol.M(12.0f);
                        if (pf6.a0) {
                            M = 0;
                        } else {
                            M = ol.M(4.0f);
                        }
                        ii2Var.setPadding(i3, M3, M, ol.M(12.0f));
                        if (p52Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ii2Var.setEnabled(z2);
                        ii2Var.setOnClickListener(new xd(ii2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(n52Var, tye.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(ii2Var, tye.t(-1, -2, 83, 8, 0, 8, 0));
                        pdVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        pdVar.a = ol.M(292.0f);
                        alertDialog$Builder.g(pf6.M0(2131752562, null), new k32((byte) 6));
                        alertDialog$Builder.j(pf6.M0(2131754479, null), new pe(p52Var, n52Var, ii2Var, (byte) 22));
                        p52Var.e1 = pdVar;
                        pdVar.k0 = false;
                        pdVar.setOnShowListener(new pg(n52Var, (byte) 3));
                        pdVar.setOnDismissListener(new o1(p52Var, (byte) 15));
                        pdVar.create();
                        Window window = pdVar.getWindow();
                        int i7 = w22Var.g0;
                        int i8 = w22Var.h0;
                        vy vyVar = w22Var.T;
                        int max = (i8 - vyVar.c) - Math.max(vyVar.g, vyVar.e);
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
                        pdVar.show();
                        View c = pdVar.c(-1);
                        if ((c instanceof TextView) && !TextUtils.isEmpty(p52Var.E0)) {
                            n52Var.addTextChangedListener(new o52(n52Var, (TextView) c));
                            return;
                        }
                        return;
                    }
                    return;
                }
                p52Var.Z0 = null;
                return;
            case 8:
                j92 j92Var = (j92) obj;
                qj.I(j92Var.d.k1.getParentActivity(), j, new ls9(j92Var, (byte) 20), j92Var.c);
                return;
            case 9:
                ol.d3(new xb2((ou0) obj, t9f.b(t9f.c(j)), (byte) 13));
                return;
            case 10:
                nq2 nq2Var = (nq2) obj;
                zg7.s1(nq2Var.a).Y2(this.b, nq2Var.k1, true, false, new bq2(nq2Var, (byte) 1));
                return;
            case 11:
                vq2 vq2Var = (vq2) obj;
                vq2Var.i = null;
                vq2Var.g.l(j);
                vq2Var.l++;
                vq2Var.a();
                uq2 uq2Var = vq2Var.h;
                if (uq2Var != null) {
                    uq2Var.U();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((ni3) obj).s.g0(j, false);
                return;
            case 14:
                rl3 rl3Var = (rl3) obj;
                rl3Var.U4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(oj7.a(j, 0L));
                rl3Var.E2.r(rl3Var, arrayList, null, false, rl3Var.L2, rl3Var.M2, rl3Var.N2, null);
                return;
            case 15:
                s2a s2aVar = (s2a) obj;
                s2aVar.getClass();
                try {
                    pj7.a0(s2aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 16:
                ((ed5) obj).Z0(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((ba6) obj).presentFragment(bw1.ga(j));
                return;
            case 19:
                jh6 jh6Var = (jh6) obj;
                ArrayList arrayList2 = jh6Var.b;
                am6 am6Var = jh6Var.a;
                ih6 ih6Var = (ih6) am6Var.f(j);
                am6Var.l(j);
                if (ih6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = jh6Var.getMessagesController().j1(ih6Var.a);
                    tL_messages_editMessage.id = ih6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    jh6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new bh6(jh6Var, (byte) 1));
                    arrayList2.remove(ih6Var);
                    jh6Var.l(ih6Var, 1);
                    ol.d3(new eh6(jh6Var, ih6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        jh6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                bw1 bw1Var = ((pq1) obj).f;
                bw1Var.M5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == bw1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bw1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((ky7) obj).a(Long.valueOf(j));
                return;
            case 22:
                tx7.b.add(Long.valueOf(j));
                tx7.j(j, 60000L);
                ((uh7) obj).run();
                t31 Q2 = tx7.h().Q(2131623990, 36, pf6.M0(2131749500, null));
                Q2.u = true;
                Q2.j();
                return;
            case 23:
                ob8 ob8Var = ((ha8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                ob8Var.c0(z3);
                return;
            case 24:
                ol.e3((ya8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 25:
                ti8 ti8Var = (ti8) obj;
                ti8Var.getClass();
                ti8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                ol.e3(new pi8(ti8Var, (byte) 1), 100L);
                return;
            case 26:
                wj8 wj8Var = (wj8) obj;
                nw4 nw4Var = bk8.b;
                if (wj8Var != null) {
                    nw4Var.put(Long.valueOf(j), wj8Var);
                }
                if (nw4Var.get(Long.valueOf(j)) == null) {
                    bk8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                ArrayList arrayList3 = (ArrayList) bk8.d.remove(Long.valueOf(j));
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
                so8 so8Var = (so8) obj;
                Activity v0 = ol.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            stbVar = S2.getResourceProvider();
                        }
                    }
                    new v4b(v0, stbVar, this.b, 15, "", new po8(so8Var, (byte) 0), 0L).show();
                    return;
                }
                stbVar = new w73();
                new v4b(v0, stbVar, this.b, 15, "", new po8(so8Var, (byte) 0), 0L).show();
                return;
            case 28:
                hm9 hm9Var = (hm9) obj;
                qj.I(hm9Var.getParentActivity(), j, new yt8(hm9Var, (byte) 8), hm9Var.getResourceProvider());
                return;
            default:
                e8a e8aVar = (e8a) obj;
                HashSet hashSet = e8aVar.V1;
                hashSet.remove(Long.valueOf(j));
                e8aVar.P1.b(true, hashSet, new z7a(e8aVar, (byte) 4), null);
                e8aVar.d1(true, false);
                return;
        }
    }

    public vt(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
