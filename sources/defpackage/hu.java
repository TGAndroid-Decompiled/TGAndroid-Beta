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
        k0c k0cVar = null;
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
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new zv1(j47.k(j, "user_id")));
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
                String str = spc.a;
                uc3 uc3Var = ((j94) ((x40) ((vj2) obj).c)).a.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 1010, new tc3(U, j));
                return;
            case 3:
                ((wv0) obj).presentFragment(zv1.fa(j));
                return;
            case 4:
                ((j01) obj).a(j);
                return;
            case 5:
                i81 i81Var = (i81) obj;
                i81Var.getClass();
                b41 Q = j41.b0(i81Var).Q(2131624054, 36, wi6.a0(null, null, 2131752620, bm.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((lz1) obj).presentFragment(zv1.fa(j));
                return;
            case 7:
                o52 o52Var = (o52) obj;
                u22 u22Var = o52Var.d;
                if (!o52Var.W && o52Var.W0 && o52Var.isShown()) {
                    d22 d22Var = u22Var.y2;
                    e eVar = u22Var.k1;
                    if ((d22Var.J() <= bm.M(20.0f) || o52Var.M0 || o52Var.V0) && SystemClock.uptimeMillis() < j) {
                        o52Var.postDelayed(o52Var.Z0, 32L);
                        return;
                    }
                    o52Var.Z0 = null;
                    k0c k0cVar2 = o52Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = o52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, context);
                        String M0 = wi6.M0(2131742677, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        m52 m52Var = new m52(o52Var, context);
                        m52Var.setTextSize(1, 18.0f);
                        r1c.X(m52Var, p0c.d5, k0cVar2);
                        r1c.D(m52Var, p0c.n5, k0cVar2);
                        m52Var.setHint(wi6.M0(2131742640, null));
                        m52Var.setText(o52Var.E0);
                        m52Var.setSelection(m52Var.length());
                        m52Var.setInputType(147457);
                        m52Var.setMaxLines(5);
                        m52Var.setImeOptions(6);
                        r1c.F(m52Var, p0c.e6, p0c.f6, p0c.j7, k0cVar2);
                        m52Var.setBackground(null);
                        m52Var.setPadding(0, bm.M(10.0f), bm.M(48.0f), bm.M(10.0f));
                        dj2 dj2Var = new dj2(1, k0cVar2, context);
                        int i6 = p0c.c6;
                        tx9 d0 = p0c.d0(p0c.u0(i6, k0cVar2), 7, bm.M(12.0f));
                        n1c M2 = r1c.M(i6);
                        dj2Var.setBackground(d0);
                        r1c.j(dj2Var, d0, null, M2, k0cVar2);
                        String M02 = wi6.M0(2131742547, null);
                        if (o52Var.F0 && o52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        dj2Var.e(M02, "", z, false, false);
                        dj2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (wi6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        dj2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (wi6.a0) {
                            i3 = bm.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = bm.M(12.0f);
                        if (wi6.a0) {
                            M = 0;
                        } else {
                            M = bm.M(4.0f);
                        }
                        dj2Var.setPadding(i3, M3, M, bm.M(12.0f));
                        if (o52Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        dj2Var.setEnabled(z2);
                        dj2Var.setOnClickListener(new le(dj2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(m52Var, o6f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(dj2Var, o6f.t(-1, -2, 83, 8, 0, 8, 0));
                        deVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        deVar.a = bm.M(292.0f);
                        alertDialog$Builder.g(wi6.M0(2131752564, null), new i32((byte) 6));
                        alertDialog$Builder.j(wi6.M0(2131754479, null), new cf(o52Var, m52Var, dj2Var, (byte) 22));
                        o52Var.e1 = deVar;
                        deVar.k0 = false;
                        deVar.setOnShowListener(new ch(m52Var, (byte) 3));
                        deVar.setOnDismissListener(new o1(o52Var, (byte) 15));
                        deVar.create();
                        Window window = deVar.getWindow();
                        int i7 = u22Var.g0;
                        int i8 = u22Var.h0;
                        gz gzVar = u22Var.T;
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
                        if ((d instanceof TextView) && !TextUtils.isEmpty(o52Var.E0)) {
                            m52Var.addTextChangedListener(new n52(m52Var, (TextView) d));
                            return;
                        }
                        return;
                    }
                    return;
                }
                o52Var.Z0 = null;
                return;
            case 8:
                l92 l92Var = (l92) obj;
                dk.I(l92Var.d.k1.getParentActivity(), j, new cq6(l92Var, (byte) 16), l92Var.c);
                return;
            case 9:
                bm.g3(new jc2((vu0) obj, qhf.b(qhf.c(j)), (byte) 12));
                return;
            case 10:
                gr2 gr2Var = (gr2) obj;
                pk7.u1(gr2Var.a).a3(this.b, gr2Var.k1, true, false, new uq2(gr2Var, (byte) 1));
                return;
            case 11:
                or2 or2Var = (or2) obj;
                or2Var.i = null;
                or2Var.g.l(j);
                or2Var.l++;
                or2Var.a();
                nr2 nr2Var = or2Var.h;
                if (nr2Var != null) {
                    nr2Var.C();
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
                om3 om3Var = (om3) obj;
                om3Var.V4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(dn7.a(j, 0L));
                om3Var.E2.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, null);
                return;
            case 15:
                b8a b8aVar = (b8a) obj;
                b8aVar.getClass();
                try {
                    en7.a0(b8aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 16:
                cv4 cv4Var = (cv4) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    cv4Var.dismiss();
                    T2.presentFragment(ProfileActivity.d3(j));
                    return;
                }
                return;
            case 17:
                ((jg5) obj).a1(j, false);
                return;
            case 18:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 19:
                ((id6) obj).presentFragment(zv1.fa(j));
                return;
            case 20:
                qk6 qk6Var = (qk6) obj;
                ArrayList arrayList2 = qk6Var.b;
                kp6 kp6Var = qk6Var.a;
                pk6 pk6Var = (pk6) kp6Var.f(j);
                kp6Var.l(j);
                if (pk6Var != null) {
                    TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                    tLMethod_messages_editMessage.peer = qk6Var.getMessagesController().l1(pk6Var.a);
                    tLMethod_messages_editMessage.id = pk6Var.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    qk6Var.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new ik6(qk6Var, (byte) 1));
                    arrayList2.remove(pk6Var);
                    qk6Var.l(pk6Var, 1);
                    bm.g3(new lk6(qk6Var, pk6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        qk6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                zv1 zv1Var = ((uq1) obj).f;
                zv1Var.L5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == zv1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                zv1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 22:
                ((wu7) obj).a(Long.valueOf(j));
                return;
            case 23:
                y08 y08Var = (y08) obj;
                y08Var.e = o40.l(new StringBuilder("cleared "), bm.j0(j, false, false), ", restart the screen");
                y08Var.c0();
                return;
            case 24:
                t28.b.add(Long.valueOf(j));
                t28.j(j, 60000L);
                ((ki7) obj).run();
                b41 Q2 = t28.h().Q(2131623990, 36, wi6.M0(2131749438, null));
                Q2.u = true;
                Q2.j();
                return;
            case 25:
                vg8 vg8Var = ((qf8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                vg8Var.U(z3);
                return;
            case 26:
                bm.h3((hg8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 27:
                co8 co8Var = (co8) obj;
                co8Var.getClass();
                co8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                bm.h3(new yn8(co8Var, (byte) 1), 100L);
                return;
            case 28:
                dp8 dp8Var = (dp8) obj;
                cy4 cy4Var = ip8.b;
                if (dp8Var != null) {
                    cy4Var.put(Long.valueOf(j), dp8Var);
                }
                if (cy4Var.get(Long.valueOf(j)) == null) {
                    ip8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                ip8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) ip8.d.remove(Long.valueOf(j));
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
                zt8 zt8Var = (zt8) obj;
                Activity v0 = bm.v0();
                e T3 = LaunchActivity.T();
                if (!PhotoViewer.s0().W0()) {
                    if (T3 != null) {
                        if (!T3.hasShownSheet()) {
                            k0cVar = T3.getResourceProvider();
                        }
                    }
                    new uab(v0, k0cVar, this.b, 15, "", new wt8(zt8Var, (byte) 0), 0L).show();
                    return;
                }
                k0cVar = new n83();
                new uab(v0, k0cVar, this.b, 15, "", new wt8(zt8Var, (byte) 0), 0L).show();
                return;
        }
    }

    public hu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
