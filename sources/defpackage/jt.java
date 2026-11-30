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
public final class jt implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public jt(long j, Object obj, byte b) {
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
        kqb kqbVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                sw swVar = (sw) obj;
                if (swVar != null) {
                    swVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new cv1(uv6.k(j, "user_id")));
                    return;
                }
                return;
            case 1:
                h30 h30Var = (h30) ((m20) obj).c;
                if (j == h30Var.o && (i = h30Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    h30Var.w = false;
                    h30Var.s(3);
                    h30Var.i.removeCallbacks(h30Var.D);
                    h30Var.h.b("recording started: retainedDurationMs=" + h30.r(h30Var.p));
                    return;
                }
                return;
            case 2:
                String str = xec.a;
                na3 na3Var = ((w64) ((o30) ((th2) obj).c)).a.s;
                tj U = na3Var.U();
                na3Var.V(U, 1010, new ma3(U, j));
                return;
            case 3:
                ((ru0) obj).presentFragment(cv1.ga(j));
                return;
            case 4:
                ((ez0) obj).a(j);
                return;
            case 5:
                a71 a71Var = (a71) obj;
                a71Var.getClass();
                w21 Q = e31.b0(a71Var).Q(2131624052, 36, sc6.a0(null, null, 2131752618, gl.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((oy1) obj).presentFragment(cv1.ga(j));
                return;
            case 7:
                m42 m42Var = (m42) obj;
                s12 s12Var = m42Var.b;
                if (!m42Var.L && m42Var.M0 && m42Var.isShown()) {
                    f12 f12Var = s12Var.o3;
                    e eVar = s12Var.Z1;
                    if ((f12Var.Q() <= gl.M(20.0f) || m42Var.C0 || m42Var.L0) && SystemClock.uptimeMillis() < j) {
                        m42Var.postDelayed(m42Var.P0, 32L);
                        return;
                    }
                    m42Var.P0 = null;
                    kqb kqbVar2 = m42Var.a;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = m42Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar2, context);
                        String M0 = sc6.M0(2131742848, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        k42 k42Var = new k42(m42Var, context);
                        k42Var.setTextSize(1, 18.0f);
                        nrb.X(k42Var, pqb.j5, kqbVar2);
                        nrb.D(k42Var, pqb.t5, kqbVar2);
                        k42Var.setHint(sc6.M0(2131742812, null));
                        k42Var.setText(m42Var.t0);
                        k42Var.setSelection(k42Var.length());
                        k42Var.setInputType(147457);
                        k42Var.setMaxLines(5);
                        k42Var.setImeOptions(6);
                        nrb.F(k42Var, pqb.k6, pqb.l6, pqb.p7, kqbVar2);
                        k42Var.setBackground(null);
                        k42Var.setPadding(0, gl.M(10.0f), gl.M(48.0f), gl.M(10.0f));
                        bh2 bh2Var = new bh2(1, kqbVar2, context);
                        int i6 = pqb.i6;
                        hf0 f0 = pqb.f0(pqb.v0(i6, kqbVar2), 7, gl.M(12.0f));
                        jrb M2 = nrb.M(i6);
                        bh2Var.setBackground(f0);
                        nrb.j(bh2Var, f0, null, M2, kqbVar2);
                        String M02 = sc6.M0(2131742719, null);
                        if (m42Var.u0 && m42Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        bh2Var.e(M02, "", z, false, false);
                        bh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (sc6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        bh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (sc6.a0) {
                            i3 = gl.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = gl.M(12.0f);
                        if (sc6.a0) {
                            M = 0;
                        } else {
                            M = gl.M(4.0f);
                        }
                        bh2Var.setPadding(i3, M3, M, gl.M(12.0f));
                        if (m42Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        bh2Var.setEnabled(z2);
                        bh2Var.setOnClickListener(new pd(bh2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(k42Var, que.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(bh2Var, que.t(-1, -2, 83, 8, 0, 8, 0));
                        hdVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        hdVar.a = gl.M(292.0f);
                        alertDialog$Builder.g(sc6.M0(2131752562, null), new h22((byte) 5));
                        alertDialog$Builder.j(sc6.M0(2131754479, null), new he(m42Var, k42Var, bh2Var, (byte) 22));
                        m42Var.U0 = hdVar;
                        hdVar.k0 = false;
                        hdVar.setOnShowListener(new hg(k42Var, (byte) 3));
                        hdVar.setOnDismissListener(new o1(m42Var, (byte) 15));
                        hdVar.create();
                        Window window = hdVar.getWindow();
                        Rect rect = new Rect();
                        s12Var.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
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
                        hdVar.show();
                        View c = hdVar.c(-1);
                        if ((c instanceof TextView) && !TextUtils.isEmpty(m42Var.t0)) {
                            k42Var.addTextChangedListener(new l42(k42Var, (TextView) c));
                            return;
                        }
                        return;
                    }
                    return;
                }
                m42Var.P0 = null;
                return;
            case 8:
                b82 b82Var = (b82) obj;
                ij.J(b82Var.b.Z1.getParentActivity(), j, new wj6(b82Var, (byte) 18), b82Var.a);
                return;
            case 9:
                gl.d3(new la2((qt0) obj, u5f.b(u5f.c(j)), (byte) 14));
                return;
            case 10:
                gp2 gp2Var = (gp2) obj;
                ce7.s1(gp2Var.a).Z2(this.b, gp2Var.o1, true, false, new uo2(gp2Var, (byte) 1));
                return;
            case 11:
                op2 op2Var = (op2) obj;
                op2Var.i = null;
                op2Var.g.l(j);
                op2Var.l++;
                op2Var.a();
                np2 np2Var = op2Var.h;
                if (np2Var != null) {
                    np2Var.W();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((yg3) obj).s.g0(j, false);
                return;
            case 14:
                dk3 dk3Var = (dk3) obj;
                dk3Var.T4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(qg7.a(j, 0L));
                dk3Var.E2.q(dk3Var, arrayList, null, false, dk3Var.L2, dk3Var.M2, dk3Var.N2, null);
                return;
            case 15:
                sz9 sz9Var = (sz9) obj;
                sz9Var.getClass();
                try {
                    rg7.a0(sz9Var.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 16:
                ((ha5) obj).f1(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((g76) obj).presentFragment(cv1.ga(j));
                return;
            case 19:
                me6 me6Var = (me6) obj;
                ArrayList arrayList2 = me6Var.b;
                ej6 ej6Var = me6Var.a;
                le6 le6Var = (le6) ej6Var.f(j);
                ej6Var.l(j);
                if (le6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = me6Var.getMessagesController().j1(le6Var.a);
                    tL_messages_editMessage.id = le6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    me6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new ee6(me6Var, (byte) 1));
                    arrayList2.remove(le6Var);
                    me6Var.l(le6Var, 1);
                    gl.d3(new he6(me6Var, le6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        me6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                cv1 cv1Var = ((qp1) obj).f;
                cv1Var.L5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == cv1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                cv1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((iv7) obj).a(Long.valueOf(j));
                return;
            case 22:
                qu7.b.add(Long.valueOf(j));
                qu7.j(j, 60000L);
                ((oe7) obj).run();
                w21 Q2 = qu7.h().Q(2131623990, 36, sc6.M0(2131749500, null));
                Q2.u = true;
                Q2.j();
                return;
            case 23:
                m88 m88Var = ((g78) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                m88Var.a0(z3);
                return;
            case 24:
                gl.e3((x78) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 25:
                qf8 qf8Var = (qf8) obj;
                qf8Var.getClass();
                qf8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                gl.e3(new mf8(qf8Var, (byte) 1), 100L);
                return;
            case 26:
                sg8 sg8Var = (sg8) obj;
                ou4 ou4Var = xg8.b;
                if (sg8Var != null) {
                    ou4Var.put(Long.valueOf(j), sg8Var);
                }
                if (ou4Var.get(Long.valueOf(j)) == null) {
                    xg8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                ArrayList arrayList3 = (ArrayList) xg8.d.remove(Long.valueOf(j));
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
                ol8 ol8Var = (ol8) obj;
                Activity v0 = gl.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.q0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            kqbVar = S2.getResourceProvider();
                        }
                    }
                    new r1b(v0, kqbVar, this.b, 15, "", new ll8(ol8Var, (byte) 0), 0L).show();
                    return;
                }
                kqbVar = new g63();
                new r1b(v0, kqbVar, this.b, 15, "", new ll8(ol8Var, (byte) 0), 0L).show();
                return;
            case 28:
                gj9 gj9Var = (gj9) obj;
                ij.J(gj9Var.getParentActivity(), j, new gh9(gj9Var, (byte) 1), gj9Var.getResourceProvider());
                return;
            default:
                e5a e5aVar = (e5a) obj;
                HashSet hashSet = e5aVar.Z1;
                hashSet.remove(Long.valueOf(j));
                e5aVar.T1.b(true, hashSet, new z4a(e5aVar, (byte) 4), null);
                e5aVar.j1(true, false);
                return;
        }
    }

    public jt(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
