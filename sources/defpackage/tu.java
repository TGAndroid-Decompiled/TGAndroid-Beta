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
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class tu implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public tu(long j, Object obj, byte b) {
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
        ule uleVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ay ayVar = (ay) obj;
                if (ayVar != null) {
                    ayVar.a(true);
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new yv1(zt6.k(j, "user_id")));
                    return;
                }
                return;
            case 1:
                j50 j50Var = (j50) ((n40) obj).c;
                if (j == j50Var.o && (i = j50Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    j50Var.w = false;
                    j50Var.u(3);
                    j50Var.i.removeCallbacks(j50Var.D);
                    j50Var.h.b("recording started: retainedDurationMs=" + j50.t(j50Var.p));
                    return;
                }
                return;
            case 2:
                String str = lbf.a;
                jc3 jc3Var = ((z94) ((q50) ((c57) obj).c)).a.s;
                al U = jc3Var.U();
                jc3Var.V(U, 1010, new ic3(U, j));
                return;
            case 3:
                ((iw0) obj).presentFragment(yv1.ra(j));
                return;
            case 4:
                ((v01) obj).a(j);
                return;
            case 5:
                t81 t81Var = (t81) obj;
                t81Var.getClass();
                o41 Q = v41.b0(t81Var).Q(2131624068, 36, fj6.a0(null, null, 2131752588, nm.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((oz1) obj).presentFragment(yv1.ra(j));
                return;
            case 7:
                n52 n52Var = (n52) obj;
                w22 w22Var = n52Var.d;
                if (!n52Var.c0 && n52Var.Z0 && n52Var.isShown()) {
                    g22 g22Var = w22Var.B2;
                    e eVar = w22Var.n1;
                    if ((g22Var.J() <= nm.M(20.0f) || n52Var.P0 || n52Var.Y0) && SystemClock.uptimeMillis() < j) {
                        n52Var.postDelayed(n52Var.c1, 32L);
                        return;
                    }
                    n52Var.c1 = null;
                    ule uleVar2 = n52Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = n52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, context);
                        String M0 = fj6.M0(2131742614, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        l52 l52Var = new l52(n52Var, context);
                        l52Var.setTextSize(1, 18.0f);
                        ane.X(l52Var, yle.d5, uleVar2);
                        ane.D(l52Var, yle.n5, uleVar2);
                        l52Var.setHint(fj6.M0(2131742577, null));
                        l52Var.setText(n52Var.H0);
                        l52Var.setSelection(l52Var.length());
                        l52Var.setInputType(147457);
                        l52Var.setMaxLines(5);
                        l52Var.setImeOptions(6);
                        ane.F(l52Var, yle.e6, yle.f6, yle.j7, uleVar2);
                        l52Var.setBackground(null);
                        l52Var.setPadding(0, nm.M(10.0f), nm.M(48.0f), nm.M(10.0f));
                        oi2 oi2Var = new oi2(1, uleVar2, context);
                        int i6 = yle.c6;
                        qw9 d0 = yle.d0(yle.u0(i6, uleVar2), 7, nm.M(12.0f));
                        wme M2 = ane.M(i6);
                        oi2Var.setBackground(d0);
                        ane.j(oi2Var, d0, null, M2, uleVar2);
                        String M02 = fj6.M0(2131742484, null);
                        if (n52Var.I0 && n52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        oi2Var.e(M02, "", z, false, false);
                        oi2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) oi2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (fj6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        oi2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (fj6.a0) {
                            i3 = nm.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = nm.M(12.0f);
                        if (fj6.a0) {
                            M = 0;
                        } else {
                            M = nm.M(4.0f);
                        }
                        oi2Var.setPadding(i3, M3, M, nm.M(12.0f));
                        if (n52Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        oi2Var.setEnabled(z2);
                        oi2Var.setOnClickListener(new aj(oi2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(l52Var, euh.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(oi2Var, euh.t(-1, -2, 83, 8, 0, 8, 0));
                        zeVar.K = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        zeVar.a = nm.M(292.0f);
                        alertDialog$Builder.g(fj6.M0(2131752532, null), new ay1((byte) 9));
                        alertDialog$Builder.j(fj6.M0(2131754479, null), new ag(n52Var, l52Var, oi2Var, (byte) 22));
                        n52Var.h1 = zeVar;
                        zeVar.n0 = false;
                        zeVar.setOnShowListener(new ci(l52Var, (byte) 3));
                        zeVar.setOnDismissListener(new n1(n52Var, (byte) 15));
                        zeVar.create();
                        Window window = zeVar.getWindow();
                        int i7 = w22Var.j0;
                        int i8 = w22Var.k0;
                        wz wzVar = w22Var.W;
                        int max = (i8 - wzVar.c) - Math.max(wzVar.g, wzVar.e);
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
                        zeVar.show();
                        View d = zeVar.d(-1);
                        if ((d instanceof TextView) && !TextUtils.isEmpty(n52Var.H0)) {
                            l52Var.addTextChangedListener(new m52(l52Var, (TextView) d));
                            return;
                        }
                        return;
                    }
                    return;
                }
                n52Var.c1 = null;
                return;
            case 8:
                i92 i92Var = (i92) obj;
                qk.I(i92Var.d.n1.getParentActivity(), j, new oag(i92Var), i92Var.c);
                return;
            case 9:
                nm.h3(new ac2((hv0) obj, f6i.b(f6i.c(j)), (byte) 14));
                return;
            case 10:
                uq2 uq2Var = (uq2) obj;
                mk7.w1(uq2Var.a).b3(this.b, uq2Var.n1, true, false, new jq2(uq2Var, (byte) 1));
                return;
            case 11:
                cr2 cr2Var = (cr2) obj;
                cr2Var.i = null;
                cr2Var.g.l(j);
                cr2Var.l++;
                cr2Var.a();
                br2 br2Var = cr2Var.h;
                if (br2Var != null) {
                    br2Var.O();
                    return;
                }
                return;
            case 12:
                ((ak3) obj).s.g0(j, false);
                return;
            case 13:
                an3 an3Var = (an3) obj;
                an3Var.c5(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(bn7.a(j, 0L));
                an3Var.H2.t(an3Var, arrayList, null, false, an3Var.O2, an3Var.P2, an3Var.Q2, null);
                return;
            case 14:
                e7a e7aVar = (e7a) obj;
                e7aVar.getClass();
                try {
                    cn7.c0(e7aVar.w0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 15:
                xv4 xv4Var = (xv4) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    xv4Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 16:
                ((og5) obj).a1(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((iw0) obj).presentFragment(yv1.ra(j));
                return;
            case 19:
                zk6 zk6Var = (zk6) obj;
                ArrayList arrayList2 = zk6Var.b;
                sp6 sp6Var = zk6Var.a;
                yk6 yk6Var = (yk6) sp6Var.f(j);
                sp6Var.l(j);
                if (yk6Var != null) {
                    xzd xzdVar = new xzd();
                    xzdVar.peer = zk6Var.getMessagesController().n1(yk6Var.a);
                    xzdVar.id = yk6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    xzdVar.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new x6c((byte) 1);
                    zk6Var.getConnectionsManager().sendRequest(xzdVar, new rk6(zk6Var, (byte) 1));
                    arrayList2.remove(yk6Var);
                    zk6Var.l(yk6Var, 1);
                    nm.h3(new uk6(zk6Var, yk6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        zk6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                yv1 yv1Var = ((dr1) obj).f;
                yv1Var.T5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == yv1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                yv1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((bv7) obj).a(Long.valueOf(j));
                return;
            case 22:
                g18 g18Var = (g18) obj;
                g18Var.e = h50.k(new StringBuilder("cleared "), nm.j0(j, false, false), ", restart the screen");
                g18Var.k0();
                return;
            case 23:
                d38.b.add(Long.valueOf(j));
                d38.j(j, 60000L);
                ((s28) obj).run();
                o41 Q2 = d38.h().Q(2131623990, 36, fj6.M0(2131749408, null));
                Q2.u = true;
                Q2.j();
                return;
            case 24:
                tg8 tg8Var = ((of8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                tg8Var.U(z3);
                return;
            case 25:
                nm.i3((fg8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 26:
                rn8 rn8Var = (rn8) obj;
                rn8Var.getClass();
                rn8Var.g("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                nm.i3(new nn8(rn8Var, (byte) 1), 100L);
                return;
            case 27:
                to8 to8Var = (to8) obj;
                yy4 yy4Var = yo8.b;
                if (to8Var != null) {
                    yy4Var.put(Long.valueOf(j), to8Var);
                }
                if (yy4Var.get(Long.valueOf(j)) == null) {
                    yo8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                yo8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) yo8.d.remove(Long.valueOf(j));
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
            case 28:
                rt8 rt8Var = (rt8) obj;
                Activity v0 = nm.v0();
                e T3 = LaunchActivity.T();
                if (!PhotoViewer.s0().W0()) {
                    if (T3 != null) {
                        if (!T3.hasShownSheet()) {
                            uleVar = T3.getResourceProvider();
                        }
                    }
                    new a9b(v0, uleVar, this.b, 15, "", new ot8(rt8Var, (byte) 0), 0L).show();
                    return;
                }
                uleVar = new y73();
                new a9b(v0, uleVar, this.b, 15, "", new ot8(rt8Var, (byte) 0), 0L).show();
                return;
            default:
                qq9 qq9Var = (qq9) obj;
                qk.I(qq9Var.getParentActivity(), j, new xa8(qq9Var, (byte) 15), qq9Var.getResourceProvider());
                return;
        }
    }

    public tu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
