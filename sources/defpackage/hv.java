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
public final class hv implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public hv(long j, Object obj, byte b) {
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
        krd krdVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                qy qyVar = (qy) obj;
                if (qyVar != null) {
                    qyVar.a(true);
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new rx1(qz6.j(j, "user_id")));
                    return;
                }
                return;
            case 1:
                y50 y50Var = (y50) ((c50) obj).c;
                if (j == y50Var.o && (i = y50Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    y50Var.w = false;
                    y50Var.u(3);
                    y50Var.i.removeCallbacks(y50Var.D);
                    y50Var.h.b("recording started: retainedDurationMs=" + y50.t(y50Var.p));
                    return;
                }
                return;
            case 2:
                String str = ghe.a;
                ff3 ff3Var = ((nd4) ((f60) ((sa7) obj).c)).a.s;
                nl U = ff3Var.U();
                ff3Var.V(U, 1010, new ef3(U, j));
                return;
            case 3:
                ((ix0) obj).presentFragment(rx1.ra(j));
                return;
            case 4:
                ((w11) obj).a(j);
                return;
            case 5:
                x91 x91Var = (x91) obj;
                x91Var.getClass();
                q51 Q = x51.b0(x91Var).Q(2131624068, 36, qo6.a0(null, null, 2131752588, an.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((i12) obj).presentFragment(rx1.ra(j));
                return;
            case 7:
                m72 m72Var = (m72) obj;
                t42 t42Var = m72Var.d;
                if (!m72Var.c0 && m72Var.Z0 && m72Var.isShown()) {
                    c42 c42Var = t42Var.B2;
                    e eVar = t42Var.n1;
                    if ((c42Var.J() <= an.M(20.0f) || m72Var.P0 || m72Var.Y0) && SystemClock.uptimeMillis() < j) {
                        m72Var.postDelayed(m72Var.c1, 32L);
                        return;
                    }
                    m72Var.c1 = null;
                    krd krdVar2 = m72Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = m72Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, context);
                        String M0 = qo6.M0(2131742649, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        k72 k72Var = new k72(m72Var, context);
                        k72Var.setTextSize(1, 18.0f);
                        qsd.X(k72Var, ord.d5, krdVar2);
                        qsd.D(k72Var, ord.n5, krdVar2);
                        k72Var.setHint(qo6.M0(2131742612, null));
                        k72Var.setText(m72Var.H0);
                        k72Var.setSelection(k72Var.length());
                        k72Var.setInputType(147457);
                        k72Var.setMaxLines(5);
                        k72Var.setImeOptions(6);
                        qsd.F(k72Var, ord.e6, ord.f6, ord.j7, krdVar2);
                        k72Var.setBackground(null);
                        k72Var.setPadding(0, an.M(10.0f), an.M(48.0f), an.M(10.0f));
                        al2 al2Var = new al2(1, krdVar2, context);
                        int i6 = ord.c6;
                        e4a d0 = ord.d0(ord.u0(i6, krdVar2), 7, an.M(12.0f));
                        msd M2 = qsd.M(i6);
                        al2Var.setBackground(d0);
                        qsd.j(al2Var, d0, null, M2, krdVar2);
                        String M02 = qo6.M0(2131742519, null);
                        if (m72Var.I0 && m72Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        al2Var.e(M02, "", z, false, false);
                        al2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) al2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (qo6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        al2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (qo6.a0) {
                            i3 = an.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = an.M(12.0f);
                        if (qo6.a0) {
                            M = 0;
                        } else {
                            M = an.M(4.0f);
                        }
                        al2Var.setPadding(i3, M3, M, an.M(12.0f));
                        if (m72Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        al2Var.setEnabled(z2);
                        al2Var.setOnClickListener(new mf(al2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(k72Var, tzg.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(al2Var, tzg.t(-1, -2, 83, 8, 0, 8, 0));
                        dfVar.K = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        dfVar.a = an.M(292.0f);
                        alertDialog$Builder.g(qo6.M0(2131752532, null), new uz1((byte) 9));
                        alertDialog$Builder.j(qo6.M0(2131754479, null), new dg(m72Var, k72Var, al2Var, (byte) 22));
                        m72Var.h1 = dfVar;
                        dfVar.n0 = false;
                        dfVar.setOnShowListener(new ci(k72Var, (byte) 3));
                        dfVar.setOnDismissListener(new n1(m72Var, (byte) 15));
                        dfVar.create();
                        Window window = dfVar.getWindow();
                        int i7 = t42Var.j0;
                        int i8 = t42Var.k0;
                        l00 l00Var = t42Var.W;
                        int max = (i8 - l00Var.c) - Math.max(l00Var.g, l00Var.e);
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
                        dfVar.show();
                        View d = dfVar.d(-1);
                        if ((d instanceof TextView) && !TextUtils.isEmpty(m72Var.H0)) {
                            k72Var.addTextChangedListener(new l72(k72Var, (TextView) d));
                            return;
                        }
                        return;
                    }
                    return;
                }
                m72Var.c1 = null;
                return;
            case 8:
                ib2 ib2Var = (ib2) obj;
                dl.I(ib2Var.d.n1.getParentActivity(), j, new mgf(ib2Var, (byte) 20), ib2Var.c);
                return;
            case 9:
                an.h3(new ce2((hw0) obj, hbh.b(hbh.c(j)), (byte) 14));
                return;
            case 10:
                it2 it2Var = (it2) obj;
                kq7.w1(it2Var.a).d3(this.b, it2Var.n1, true, false, new xs2(it2Var, (byte) 1));
                return;
            case 11:
                qt2 qt2Var = (qt2) obj;
                qt2Var.i = null;
                qt2Var.g.l(j);
                qt2Var.l++;
                qt2Var.a();
                pt2 pt2Var = qt2Var.h;
                if (pt2Var != null) {
                    pt2Var.T();
                    return;
                }
                return;
            case 12:
                ((xm3) obj).s.g0(j, false);
                return;
            case 13:
                zp3 zp3Var = (zp3) obj;
                zp3Var.c5(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(zs7.a(j, 0L));
                zp3Var.H2.s(zp3Var, arrayList, null, false, zp3Var.O2, zp3Var.P2, zp3Var.Q2, null);
                return;
            case 14:
                dfa dfaVar = (dfa) obj;
                dfaVar.getClass();
                try {
                    at7.b0(dfaVar.w0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 15:
                wz4 wz4Var = (wz4) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    wz4Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 16:
                ((pl5) obj).a1(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((dj6) obj).presentFragment(rx1.ra(j));
                return;
            case 19:
                lq6 lq6Var = (lq6) obj;
                ArrayList arrayList2 = lq6Var.b;
                fv6 fv6Var = lq6Var.a;
                kq6 kq6Var = (kq6) fv6Var.f(j);
                fv6Var.l(j);
                if (kq6Var != null) {
                    a5d a5dVar = new a5d();
                    a5dVar.peer = lq6Var.getMessagesController().n1(kq6Var.a);
                    a5dVar.id = kq6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    a5dVar.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    lq6Var.getConnectionsManager().sendRequest(a5dVar, new dq6(lq6Var, (byte) 1));
                    arrayList2.remove(kq6Var);
                    lq6Var.l(kq6Var, 1);
                    an.h3(new gq6(lq6Var, kq6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        lq6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                rx1 rx1Var = ((ms1) obj).f;
                rx1Var.T5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == rx1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                rx1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((c18) obj).a(Long.valueOf(j));
                return;
            case 22:
                f78 f78Var = (f78) obj;
                f78Var.e = w50.k(new StringBuilder("cleared "), an.j0(j, false, false), ", restart the screen");
                f78Var.k0();
                return;
            case 23:
                b98.b.add(Long.valueOf(j));
                b98.j(j, 60000L);
                ((rn7) obj).run();
                q51 Q2 = b98.h().Q(2131623990, 36, qo6.M0(2131749408, null));
                Q2.u = true;
                Q2.j();
                return;
            case 24:
                fn8 fn8Var = ((am8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                fn8Var.U(z3);
                return;
            case 25:
                an.i3((rm8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 26:
                ku8 ku8Var = (ku8) obj;
                ku8Var.getClass();
                ku8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                an.i3(new gu8(ku8Var, (byte) 1), 100L);
                return;
            case 27:
                lv8 lv8Var = (lv8) obj;
                x25 x25Var = qv8.b;
                if (lv8Var != null) {
                    x25Var.put(Long.valueOf(j), lv8Var);
                }
                if (x25Var.get(Long.valueOf(j)) == null) {
                    qv8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                qv8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) qv8.d.remove(Long.valueOf(j));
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
                k09 k09Var = (k09) obj;
                Activity v0 = an.v0();
                e T3 = LaunchActivity.T();
                if (!PhotoViewer.s0().W0()) {
                    if (T3 != null) {
                        if (!T3.hasShownSheet()) {
                            krdVar = T3.getResourceProvider();
                        }
                    }
                    new lib(v0, krdVar, this.b, 15, "", new h09(k09Var, (byte) 0), 0L).show();
                    return;
                }
                krdVar = new ua3();
                new lib(v0, krdVar, this.b, 15, "", new h09(k09Var, (byte) 0), 0L).show();
                return;
            default:
                ey9 ey9Var = (ey9) obj;
                dl.I(ey9Var.getParentActivity(), j, new c89(ey9Var, (byte) 7), ey9Var.getResourceProvider());
                return;
        }
    }

    public hv(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
