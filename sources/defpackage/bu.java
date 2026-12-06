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
public final class bu implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public bu(long j, Object obj, byte b) {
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
        nvb nvbVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                kx kxVar = (kx) obj;
                if (kxVar != null) {
                    kxVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new gw1(ez6.k(j, "user_id")));
                    return;
                }
                return;
            case 1:
                k40 k40Var = (k40) ((p30) obj).c;
                if (j == k40Var.o && (i = k40Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    k40Var.w = false;
                    k40Var.s(3);
                    k40Var.i.removeCallbacks(k40Var.D);
                    k40Var.h.b("recording started: retainedDurationMs=" + k40.r(k40Var.p));
                    return;
                }
                return;
            case 2:
                String str = dkc.a;
                ic3 ic3Var = ((s84) ((r40) ((fj2) obj).c)).a.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 1010, new hc3(U, j));
                return;
            case 3:
                ((vv0) obj).presentFragment(gw1.ga(j));
                return;
            case 4:
                ((h01) obj).a(j);
                return;
            case 5:
                d81 d81Var = (d81) obj;
                d81Var.getClass();
                z31 Q = h41.b0(d81Var).Q(2131624053, 36, fg6.a0(null, null, 2131752619, ul.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((sz1) obj).presentFragment(gw1.ga(j));
                return;
            case 7:
                u52 u52Var = (u52) obj;
                b32 b32Var = u52Var.d;
                if (!u52Var.W && u52Var.W0 && u52Var.isShown()) {
                    k22 k22Var = b32Var.y2;
                    e eVar = b32Var.k1;
                    if ((k22Var.J() <= ul.M(20.0f) || u52Var.M0 || u52Var.V0) && SystemClock.uptimeMillis() < j) {
                        u52Var.postDelayed(u52Var.Z0, 32L);
                        return;
                    }
                    u52Var.Z0 = null;
                    nvb nvbVar2 = u52Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = u52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, context);
                        String M0 = fg6.M0(2131742798, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M0;
                        s52 s52Var = new s52(u52Var, context);
                        s52Var.setTextSize(1, 18.0f);
                        qwb.X(s52Var, svb.j5, nvbVar2);
                        qwb.D(s52Var, svb.t5, nvbVar2);
                        s52Var.setHint(fg6.M0(2131742762, null));
                        s52Var.setText(u52Var.E0);
                        s52Var.setSelection(s52Var.length());
                        s52Var.setInputType(147457);
                        s52Var.setMaxLines(5);
                        s52Var.setImeOptions(6);
                        qwb.F(s52Var, svb.k6, svb.l6, svb.p7, nvbVar2);
                        s52Var.setBackground(null);
                        s52Var.setPadding(0, ul.M(10.0f), ul.M(48.0f), ul.M(10.0f));
                        ni2 ni2Var = new ni2(1, nvbVar2, context);
                        int i6 = svb.i6;
                        kg0 f0 = svb.f0(svb.w0(i6, nvbVar2), 7, ul.M(12.0f));
                        mwb M2 = qwb.M(i6);
                        ni2Var.setBackground(f0);
                        qwb.j(ni2Var, f0, null, M2, nvbVar2);
                        String M02 = fg6.M0(2131742669, null);
                        if (u52Var.F0 && u52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ni2Var.e(M02, "", z, false, false);
                        ni2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ni2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (fg6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        ni2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (fg6.a0) {
                            i3 = ul.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = ul.M(12.0f);
                        if (fg6.a0) {
                            M = 0;
                        } else {
                            M = ul.M(4.0f);
                        }
                        ni2Var.setPadding(i3, M3, M, ul.M(12.0f));
                        if (u52Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ni2Var.setEnabled(z2);
                        ni2Var.setOnClickListener(new ee(ni2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(s52Var, n0f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(ni2Var, n0f.t(-1, -2, 83, 8, 0, 8, 0));
                        wdVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        wdVar.a = ul.M(292.0f);
                        alertDialog$Builder.g(fg6.M0(2131752563, null), new p32((byte) 6));
                        alertDialog$Builder.j(fg6.M0(2131754479, null), new we(u52Var, s52Var, ni2Var, (byte) 22));
                        u52Var.e1 = wdVar;
                        wdVar.k0 = false;
                        wdVar.setOnShowListener(new wg(s52Var, (byte) 3));
                        wdVar.setOnDismissListener(new o1(u52Var, (byte) 15));
                        wdVar.create();
                        Window window = wdVar.getWindow();
                        int i7 = b32Var.g0;
                        int i8 = b32Var.h0;
                        bz bzVar = b32Var.T;
                        int max = (i8 - bzVar.c) - Math.max(bzVar.g, bzVar.e);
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
                        wdVar.show();
                        View f = wdVar.f(-1);
                        if ((f instanceof TextView) && !TextUtils.isEmpty(u52Var.E0)) {
                            s52Var.addTextChangedListener(new t52(s52Var, (TextView) f));
                            return;
                        }
                        return;
                    }
                    return;
                }
                u52Var.Z0 = null;
                return;
            case 8:
                o92 o92Var = (o92) obj;
                xj.I(o92Var.d.k1.getParentActivity(), j, new mhd(o92Var), o92Var.c);
                return;
            case 9:
                ul.e3(new cc2((uu0) obj, qbf.b(qbf.c(j)), (byte) 13));
                return;
            case 10:
                sq2 sq2Var = (sq2) obj;
                qh7.s1(sq2Var.a).Z2(this.b, sq2Var.k1, true, false, new gq2(sq2Var, (byte) 1));
                return;
            case 11:
                ar2 ar2Var = (ar2) obj;
                ar2Var.i = null;
                ar2Var.g.l(j);
                ar2Var.l++;
                ar2Var.a();
                zq2 zq2Var = ar2Var.h;
                if (zq2Var != null) {
                    zq2Var.b0();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((ti3) obj).s.g0(j, false);
                return;
            case 14:
                xl3 xl3Var = (xl3) obj;
                xl3Var.U4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(fk7.a(j, 0L));
                xl3Var.E2.s(xl3Var, arrayList, null, false, xl3Var.L2, xl3Var.M2, xl3Var.N2, null);
                return;
            case 15:
                j4a j4aVar = (j4a) obj;
                j4aVar.getClass();
                try {
                    gk7.a0(j4aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 16:
                ((td5) obj).Z0(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((ra6) obj).presentFragment(gw1.ga(j));
                return;
            case 19:
                zh6 zh6Var = (zh6) obj;
                ArrayList arrayList2 = zh6Var.b;
                qm6 qm6Var = zh6Var.a;
                yh6 yh6Var = (yh6) qm6Var.f(j);
                qm6Var.l(j);
                if (yh6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = zh6Var.getMessagesController().j1(yh6Var.a);
                    tL_messages_editMessage.id = yh6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    zh6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new rh6(zh6Var, (byte) 1));
                    arrayList2.remove(yh6Var);
                    zh6Var.l(yh6Var, 1);
                    ul.e3(new uh6(zh6Var, yh6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        zh6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                gw1 gw1Var = ((vq1) obj).f;
                gw1Var.M5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == gw1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                gw1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((vr7) obj).a(Long.valueOf(j));
                return;
            case 22:
                jz7.b.add(Long.valueOf(j));
                jz7.j(j, 60000L);
                ((ci7) obj).run();
                z31 Q2 = jz7.h().Q(2131623990, 36, fg6.M0(2131749501, null));
                Q2.u = true;
                Q2.j();
                return;
            case 23:
                dd8 dd8Var = ((xb8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                dd8Var.U(z3);
                return;
            case 24:
                ul.f3((pc8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 25:
                jk8 jk8Var = (jk8) obj;
                jk8Var.getClass();
                jk8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                ul.f3(new fk8(jk8Var, (byte) 1), 100L);
                return;
            case 26:
                kl8 kl8Var = (kl8) obj;
                cx4 cx4Var = pl8.b;
                if (kl8Var != null) {
                    cx4Var.put(Long.valueOf(j), kl8Var);
                }
                if (cx4Var.get(Long.valueOf(j)) == null) {
                    pl8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                pl8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) pl8.d.remove(Long.valueOf(j));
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
                iq8 iq8Var = (iq8) obj;
                Activity v0 = ul.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            nvbVar = S2.getResourceProvider();
                        }
                    }
                    new q6b(v0, nvbVar, this.b, 15, "", new fq8(iq8Var, (byte) 0), 0L).show();
                    return;
                }
                nvbVar = new b83();
                new q6b(v0, nvbVar, this.b, 15, "", new fq8(iq8Var, (byte) 0), 0L).show();
                return;
            case 28:
                yn9 yn9Var = (yn9) obj;
                xj.I(yn9Var.getParentActivity(), j, new cp8(yn9Var, (byte) 8), yn9Var.getResourceProvider());
                return;
            default:
                w9a w9aVar = (w9a) obj;
                HashSet hashSet = w9aVar.V1;
                hashSet.remove(Long.valueOf(j));
                w9aVar.P1.b(true, hashSet, new r9a(w9aVar, (byte) 4), null);
                w9aVar.d1(true, false);
                return;
        }
    }

    public bu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
