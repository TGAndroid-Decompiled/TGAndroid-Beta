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
        int M;
        boolean z2;
        int i4;
        byte b = this.a;
        f6c f6cVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                rx rxVar = (rx) obj;
                if (rxVar != null) {
                    rxVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new zw1(ny6.i(j, "user_id")));
                    return;
                }
                return;
            case 1:
                a50 a50Var = (a50) ((d40) obj).c;
                if (j == a50Var.o && (i = a50Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    a50Var.w = false;
                    a50Var.u(3);
                    a50Var.i.removeCallbacks(a50Var.D);
                    a50Var.h.b("recording started: retainedDurationMs=" + a50.t(a50Var.p));
                    return;
                }
                return;
            case 2:
                String str = ovc.a;
                je3 je3Var = ((pc4) ((h50) ((yk2) obj).c)).a.s;
                pk U = je3Var.U();
                je3Var.V(U, 1010, new ie3(U, j));
                return;
            case 3:
                ((ow0) obj).presentFragment(zw1.ka(j));
                return;
            case 4:
                ((c11) obj).a(j);
                return;
            case 5:
                c91 c91Var = (c91) obj;
                c91Var.getClass();
                w41 Q = d51.b0(c91Var).Q(2131624067, 36, on6.a0(null, null, 2131752620, cm.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((r02) obj).presentFragment(zw1.ka(j));
                return;
            case 7:
                w62 w62Var = (w62) obj;
                d42 d42Var = w62Var.d;
                if (!w62Var.c0 && w62Var.Z0 && w62Var.isShown()) {
                    m32 m32Var = d42Var.B2;
                    e eVar = d42Var.n1;
                    if ((m32Var.J() <= cm.M(20.0f) || w62Var.P0 || w62Var.Y0) && SystemClock.uptimeMillis() < j) {
                        w62Var.postDelayed(w62Var.c1, 32L);
                        return;
                    }
                    w62Var.c1 = null;
                    f6c f6cVar2 = w62Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = w62Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, context);
                        String M0 = on6.M0(2131742722, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        u62 u62Var = new u62(w62Var, context);
                        u62Var.setTextSize(1, 18.0f);
                        m7c.X(u62Var, j6c.d5, f6cVar2);
                        m7c.D(u62Var, j6c.n5, f6cVar2);
                        u62Var.setHint(on6.M0(2131742685, null));
                        u62Var.setText(w62Var.H0);
                        u62Var.setSelection(u62Var.length());
                        u62Var.setInputType(147457);
                        u62Var.setMaxLines(5);
                        u62Var.setImeOptions(6);
                        m7c.F(u62Var, j6c.e6, j6c.f6, j6c.j7, f6cVar2);
                        u62Var.setBackground(null);
                        u62Var.setPadding(0, cm.M(10.0f), cm.M(48.0f), cm.M(10.0f));
                        gk2 gk2Var = new gk2(1, f6cVar2, context);
                        int i6 = j6c.c6;
                        w2a c0 = j6c.c0(j6c.u0(i6, f6cVar2), 7, cm.M(12.0f));
                        i7c M2 = m7c.M(i6);
                        gk2Var.setBackground(c0);
                        m7c.j(gk2Var, c0, null, M2, f6cVar2);
                        String M02 = on6.M0(2131742592, null);
                        if (w62Var.I0 && w62Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        gk2Var.e(M02, "", z, false, false);
                        gk2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gk2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (on6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        gk2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (on6.a0) {
                            i3 = cm.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = cm.M(12.0f);
                        if (on6.a0) {
                            M = 0;
                        } else {
                            M = cm.M(4.0f);
                        }
                        gk2Var.setPadding(i3, M3, M, cm.M(12.0f));
                        if (w62Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        gk2Var.setEnabled(z2);
                        gk2Var.setOnClickListener(new me(gk2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(u62Var, zdf.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(gk2Var, zdf.t(-1, -2, 83, 8, 0, 8, 0));
                        eeVar.K = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        eeVar.a = cm.M(292.0f);
                        alertDialog$Builder.g(on6.M0(2131752564, null), new dz1((byte) 9));
                        alertDialog$Builder.j(on6.M0(2131754479, null), new df(w62Var, u62Var, gk2Var, (byte) 22));
                        w62Var.h1 = eeVar;
                        eeVar.n0 = false;
                        eeVar.setOnShowListener(new dh(u62Var, (byte) 3));
                        eeVar.setOnDismissListener(new n1(w62Var, (byte) 15));
                        eeVar.create();
                        Window window = eeVar.getWindow();
                        int i7 = d42Var.j0;
                        int i8 = d42Var.k0;
                        lz lzVar = d42Var.W;
                        int max = (i8 - lzVar.c) - Math.max(lzVar.g, lzVar.e);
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
                        eeVar.show();
                        View d = eeVar.d(-1);
                        if ((d instanceof TextView) && !TextUtils.isEmpty(w62Var.H0)) {
                            u62Var.addTextChangedListener(new v62(u62Var, (TextView) d));
                            return;
                        }
                        return;
                    }
                    return;
                }
                w62Var.c1 = null;
                return;
            case 8:
                ta2 ta2Var = (ta2) obj;
                ek.I(ta2Var.d.n1.getParentActivity(), j, new uu6(ta2Var), ta2Var.c);
                return;
            case 9:
                cm.f3(new nd2((nv0) obj, fpf.b(fpf.c(j)), (byte) 13));
                return;
            case 10:
                ns2 ns2Var = (ns2) obj;
                ep7.s1(ns2Var.a).Z2(this.b, ns2Var.n1, true, false, new bs2(ns2Var, (byte) 1));
                return;
            case 11:
                vs2 vs2Var = (vs2) obj;
                vs2Var.i = null;
                vs2Var.g.l(j);
                vs2Var.l++;
                vs2Var.a();
                us2 us2Var = vs2Var.h;
                if (us2Var != null) {
                    us2Var.y();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((zl3) obj).s.g0(j, false);
                return;
            case 14:
                bp3 bp3Var = (bp3) obj;
                bp3Var.c5(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(rr7.a(j, 0L));
                bp3Var.H2.t(bp3Var, arrayList, null, false, bp3Var.O2, bp3Var.P2, bp3Var.Q2, null);
                return;
            case 15:
                wda wdaVar = (wda) obj;
                wdaVar.getClass();
                try {
                    sr7.a0(wdaVar.w0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 16:
                jz0 jz0Var = (jz0) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    jz0Var.dismiss();
                    S2.presentFragment(ProfileActivity.i3(j));
                    return;
                }
                return;
            case 17:
                ((rk5) obj).Z0(j, false);
                return;
            case 18:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 19:
                ((ai6) obj).presentFragment(zw1.ka(j));
                return;
            case 20:
                jp6 jp6Var = (jp6) obj;
                ArrayList arrayList2 = jp6Var.b;
                cu6 cu6Var = jp6Var.a;
                ip6 ip6Var = (ip6) cu6Var.f(j);
                cu6Var.l(j);
                if (ip6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = jp6Var.getMessagesController().j1(ip6Var.a);
                    tL_messages_editMessage.id = ip6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    jp6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new bp6(jp6Var, (byte) 1));
                    arrayList2.remove(ip6Var);
                    jp6Var.l(ip6Var, 1);
                    cm.f3(new ep6(jp6Var, ip6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        jp6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                zw1 zw1Var = ((tr1) obj).f;
                zw1Var.S5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == zw1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                zw1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 22:
                ((tz7) obj).a(Long.valueOf(j));
                return;
            case 23:
                v58 v58Var = (v58) obj;
                v58Var.e = y40.k(new StringBuilder("cleared "), cm.j0(j, false, false), ", restart the screen");
                v58Var.j0();
                return;
            case 24:
                r78.b.add(Long.valueOf(j));
                r78.j(j, 60000L);
                ((ln7) obj).run();
                w41 Q2 = r78.h().Q(2131623990, 36, on6.M0(2131749451, null));
                Q2.u = true;
                Q2.j();
                return;
            case 25:
                xl8 xl8Var = ((sk8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                xl8Var.U(z3);
                return;
            case 26:
                cm.g3((jl8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 27:
                bt8 bt8Var = (bt8) obj;
                bt8Var.getClass();
                bt8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                cm.g3(new xs8(bt8Var, (byte) 1), 100L);
                return;
            case 28:
                du8 du8Var = (du8) obj;
                z15 z15Var = iu8.b;
                if (du8Var != null) {
                    z15Var.put(Long.valueOf(j), du8Var);
                }
                if (z15Var.get(Long.valueOf(j)) == null) {
                    iu8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                iu8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) iu8.d.remove(Long.valueOf(j));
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
            default:
                az8 az8Var = (az8) obj;
                Activity v0 = cm.v0();
                e S3 = LaunchActivity.S();
                if (!PhotoViewer.q0().V0()) {
                    if (S3 != null) {
                        if (!S3.hasShownSheet()) {
                            f6cVar = S3.getResourceProvider();
                        }
                    }
                    new ugb(v0, f6cVar, this.b, 15, "", new xy8(az8Var, (byte) 0), 0L).show();
                    return;
                }
                f6cVar = new y93();
                new ugb(v0, f6cVar, this.b, 15, "", new xy8(az8Var, (byte) 0), 0L).show();
                return;
        }
    }

    public ju(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
