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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class jv implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public jv(long j, Object obj, byte b) {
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
        z6c z6cVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                sy syVar = (sy) obj;
                if (syVar != null) {
                    syVar.a(true);
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new wx1(jz6.j(j, "user_id")));
                    return;
                }
                return;
            case 1:
                a60 a60Var = (a60) ((e50) obj).c;
                if (j == a60Var.o && (i = a60Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    a60Var.w = false;
                    a60Var.u(3);
                    a60Var.i.removeCallbacks(a60Var.D);
                    a60Var.h.b("recording started: retainedDurationMs=" + a60.t(a60Var.p));
                    return;
                }
                return;
            case 2:
                String str = swc.a;
                lf3 lf3Var = ((sd4) ((h60) ((la7) obj).c)).a.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 1010, new kf3(U, j));
                return;
            case 3:
                ((mx0) obj).presentFragment(wx1.oa(j));
                return;
            case 4:
                ((a21) obj).a(j);
                return;
            case 5:
                ba1 ba1Var = (ba1) obj;
                ba1Var.getClass();
                u51 Q = b61.b0(ba1Var).Q(2131624068, 36, uo6.a0(null, null, 2131752588, cn.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((n12) obj).presentFragment(wx1.oa(j));
                return;
            case 7:
                r72 r72Var = (r72) obj;
                y42 y42Var = r72Var.d;
                if (!r72Var.c0 && r72Var.Z0 && r72Var.isShown()) {
                    h42 h42Var = y42Var.B2;
                    e eVar = y42Var.n1;
                    if ((h42Var.J() <= cn.M(20.0f) || r72Var.P0 || r72Var.Y0) && SystemClock.uptimeMillis() < j) {
                        r72Var.postDelayed(r72Var.c1, 32L);
                        return;
                    }
                    r72Var.c1 = null;
                    z6c z6cVar2 = r72Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = r72Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, context);
                        String M0 = uo6.M0(2131742649, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        p72 p72Var = new p72(r72Var, context);
                        p72Var.setTextSize(1, 18.0f);
                        f8c.X(p72Var, d7c.d5, z6cVar2);
                        f8c.D(p72Var, d7c.n5, z6cVar2);
                        p72Var.setHint(uo6.M0(2131742612, null));
                        p72Var.setText(r72Var.H0);
                        p72Var.setSelection(p72Var.length());
                        p72Var.setInputType(147457);
                        p72Var.setMaxLines(5);
                        p72Var.setImeOptions(6);
                        f8c.F(p72Var, d7c.e6, d7c.f6, d7c.j7, z6cVar2);
                        p72Var.setBackground(null);
                        p72Var.setPadding(0, cn.M(10.0f), cn.M(48.0f), cn.M(10.0f));
                        hl2 hl2Var = new hl2(1, z6cVar2, context);
                        int i6 = d7c.c6;
                        k3a d0 = d7c.d0(d7c.u0(i6, z6cVar2), 7, cn.M(12.0f));
                        b8c M2 = f8c.M(i6);
                        hl2Var.setBackground(d0);
                        f8c.j(hl2Var, d0, null, M2, z6cVar2);
                        String M02 = uo6.M0(2131742519, null);
                        if (r72Var.I0 && r72Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        hl2Var.e(M02, "", z, false, false);
                        hl2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hl2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (uo6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        hl2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (uo6.a0) {
                            i3 = cn.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = cn.M(12.0f);
                        if (uo6.a0) {
                            M = 0;
                        } else {
                            M = cn.M(4.0f);
                        }
                        hl2Var.setPadding(i3, M3, M, cn.M(12.0f));
                        if (r72Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        hl2Var.setEnabled(z2);
                        hl2Var.setOnClickListener(new nf(hl2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(p72Var, eff.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(hl2Var, eff.t(-1, -2, 83, 8, 0, 8, 0));
                        efVar.K = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        efVar.a = cn.M(292.0f);
                        alertDialog$Builder.g(uo6.M0(2131752532, null), new zz1((byte) 9));
                        alertDialog$Builder.j(uo6.M0(2131754479, null), new eg(r72Var, p72Var, hl2Var, (byte) 22));
                        r72Var.h1 = efVar;
                        efVar.n0 = false;
                        efVar.setOnShowListener(new di(p72Var, (byte) 3));
                        efVar.setOnDismissListener(new n1(r72Var, (byte) 15));
                        efVar.create();
                        Window window = efVar.getWindow();
                        int i7 = y42Var.j0;
                        int i8 = y42Var.k0;
                        n00 n00Var = y42Var.W;
                        int max = (i8 - n00Var.c) - Math.max(n00Var.g, n00Var.e);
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
                        efVar.show();
                        View d = efVar.d(-1);
                        if ((d instanceof TextView) && !TextUtils.isEmpty(r72Var.H0)) {
                            p72Var.addTextChangedListener(new q72(p72Var, (TextView) d));
                            return;
                        }
                        return;
                    }
                    return;
                }
                r72Var.c1 = null;
                return;
            case 8:
                ob2 ob2Var = (ob2) obj;
                el.I(ob2Var.d.n1.getParentActivity(), j, new bw6(ob2Var), ob2Var.c);
                return;
            case 9:
                cn.g3(new je2((lw0) obj, kqf.b(kqf.c(j)), (byte) 14));
                return;
            case 10:
                ot2 ot2Var = (ot2) obj;
                cq7.w1(ot2Var.a).d3(this.b, ot2Var.n1, true, false, new dt2(ot2Var, (byte) 1));
                return;
            case 11:
                wt2 wt2Var = (wt2) obj;
                wt2Var.i = null;
                wt2Var.g.l(j);
                wt2Var.l++;
                wt2Var.a();
                vt2 vt2Var = wt2Var.h;
                if (vt2Var != null) {
                    vt2Var.y();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((cn3) obj).s.g0(j, false);
                return;
            case 14:
                eq3 eq3Var = (eq3) obj;
                eq3Var.c5(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ps7.a(j, 0L));
                eq3Var.H2.t(eq3Var, arrayList, null, false, eq3Var.O2, eq3Var.P2, eq3Var.Q2, null);
                return;
            case 15:
                lea leaVar = (lea) obj;
                leaVar.getClass();
                try {
                    qs7.a0(leaVar.w0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 16:
                a05 a05Var = (a05) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    a05Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 17:
                ((ul5) obj).a1(j, false);
                return;
            case 18:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 19:
                ((hj6) obj).presentFragment(wx1.oa(j));
                return;
            case 20:
                pq6 pq6Var = (pq6) obj;
                ArrayList arrayList2 = pq6Var.b;
                jv6 jv6Var = pq6Var.a;
                oq6 oq6Var = (oq6) jv6Var.f(j);
                jv6Var.l(j);
                if (oq6Var != null) {
                    TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                    tLMethod_messages_editMessage.peer = pq6Var.getMessagesController().n1(oq6Var.a);
                    tLMethod_messages_editMessage.id = oq6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    pq6Var.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new hq6(pq6Var, (byte) 1));
                    arrayList2.remove(oq6Var);
                    pq6Var.l(oq6Var, 1);
                    cn.g3(new kq6(pq6Var, oq6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        pq6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                wx1 wx1Var = ((qs1) obj).f;
                wx1Var.S5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == wx1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                wx1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 22:
                ((s08) obj).a(Long.valueOf(j));
                return;
            case 23:
                j88.b.add(Long.valueOf(j));
                j88.j(j, 60000L);
                ((gn7) obj).run();
                u51 Q2 = j88.h().Q(2131623990, 36, uo6.M0(2131749408, null));
                Q2.u = true;
                Q2.j();
                return;
            case 24:
                jm8 jm8Var = ((el8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                jm8Var.U(z3);
                return;
            case 25:
                cn.h3((vl8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 26:
                ot8 ot8Var = (ot8) obj;
                ot8Var.getClass();
                ot8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                cn.h3(new kt8(ot8Var, (byte) 1), 100L);
                return;
            case 27:
                pu8 pu8Var = (pu8) obj;
                b35 b35Var = uu8.b;
                if (pu8Var != null) {
                    b35Var.put(Long.valueOf(j), pu8Var);
                }
                if (b35Var.get(Long.valueOf(j)) == null) {
                    uu8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                uu8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) uu8.d.remove(Long.valueOf(j));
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
                oz8 oz8Var = (oz8) obj;
                Activity v0 = cn.v0();
                e T3 = LaunchActivity.T();
                if (!PhotoViewer.r0().W0()) {
                    if (T3 != null) {
                        if (!T3.hasShownSheet()) {
                            z6cVar = T3.getResourceProvider();
                        }
                    }
                    new thb(v0, z6cVar, this.b, 15, "", new lz8(oz8Var, (byte) 0), 0L).show();
                    return;
                }
                z6cVar = new ab3();
                new thb(v0, z6cVar, this.b, 15, "", new lz8(oz8Var, (byte) 0), 0L).show();
                return;
            default:
                kx9 kx9Var = (kx9) obj;
                el.I(kx9Var.getParentActivity(), j, new dv8(kx9Var, (byte) 10), kx9Var.getResourceProvider());
                return;
        }
    }

    public jv(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
