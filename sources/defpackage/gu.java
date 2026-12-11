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
public final class gu implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public gu(long j, Object obj, byte b) {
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
        ewb ewbVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ox oxVar = (ox) obj;
                if (oxVar != null) {
                    oxVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new hw1(xz6.k(j, "user_id")));
                    return;
                }
                return;
            case 1:
                p40 p40Var = (p40) ((t30) obj).c;
                if (j == p40Var.o && (i = p40Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    p40Var.w = false;
                    p40Var.u(3);
                    p40Var.i.removeCallbacks(p40Var.D);
                    p40Var.h.b("recording started: retainedDurationMs=" + p40.t(p40Var.p));
                    return;
                }
                return;
            case 2:
                String str = nkc.a;
                lc3 lc3Var = ((v84) ((w40) ((jj2) obj).c)).a.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1010, new kc3(U, j));
                return;
            case 3:
                ((aw0) obj).presentFragment(hw1.ha(j));
                return;
            case 4:
                ((m01) obj).a(j);
                return;
            case 5:
                i81 i81Var = (i81) obj;
                i81Var.getClass();
                e41 Q = m41.b0(i81Var).Q(2131624053, 36, jh6.a0(null, null, 2131752620, am.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((sz1) obj).presentFragment(hw1.ha(j));
                return;
            case 7:
                u52 u52Var = (u52) obj;
                b32 b32Var = u52Var.d;
                if (!u52Var.W && u52Var.W0 && u52Var.isShown()) {
                    k22 k22Var = b32Var.y2;
                    e eVar = b32Var.k1;
                    if ((k22Var.J() <= am.M(20.0f) || u52Var.M0 || u52Var.V0) && SystemClock.uptimeMillis() < j) {
                        u52Var.postDelayed(u52Var.Z0, 32L);
                        return;
                    }
                    u52Var.Z0 = null;
                    ewb ewbVar2 = u52Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = u52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, context);
                        String M0 = jh6.M0(2131742775, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        s52 s52Var = new s52(u52Var, context);
                        s52Var.setTextSize(1, 18.0f);
                        hxb.X(s52Var, jwb.j5, ewbVar2);
                        hxb.D(s52Var, jwb.t5, ewbVar2);
                        s52Var.setHint(jh6.M0(2131742739, null));
                        s52Var.setText(u52Var.E0);
                        s52Var.setSelection(s52Var.length());
                        s52Var.setInputType(147457);
                        s52Var.setMaxLines(5);
                        s52Var.setImeOptions(6);
                        hxb.F(s52Var, jwb.k6, jwb.l6, jwb.p7, ewbVar2);
                        s52Var.setBackground(null);
                        s52Var.setPadding(0, am.M(10.0f), am.M(48.0f), am.M(10.0f));
                        ri2 ri2Var = new ri2(1, ewbVar2, context);
                        int i6 = jwb.i6;
                        pg0 f0 = jwb.f0(jwb.w0(i6, ewbVar2), 7, am.M(12.0f));
                        dxb M2 = hxb.M(i6);
                        ri2Var.setBackground(f0);
                        hxb.j(ri2Var, f0, null, M2, ewbVar2);
                        String M02 = jh6.M0(2131742646, null);
                        if (u52Var.F0 && u52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ri2Var.e(M02, "", z, false, false);
                        ri2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ri2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (jh6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        ri2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (jh6.a0) {
                            i3 = am.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = am.M(12.0f);
                        if (jh6.a0) {
                            M = 0;
                        } else {
                            M = am.M(4.0f);
                        }
                        ri2Var.setPadding(i3, M3, M, am.M(12.0f));
                        if (u52Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ri2Var.setEnabled(z2);
                        ri2Var.setOnClickListener(new ke(ri2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(s52Var, b1f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(ri2Var, b1f.t(-1, -2, 83, 8, 0, 8, 0));
                        ceVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        ceVar.a = am.M(292.0f);
                        alertDialog$Builder.g(jh6.M0(2131752564, null), new p32((byte) 6));
                        alertDialog$Builder.j(jh6.M0(2131754479, null), new bf(u52Var, s52Var, ri2Var, (byte) 22));
                        u52Var.e1 = ceVar;
                        ceVar.k0 = false;
                        ceVar.setOnShowListener(new bh(s52Var, (byte) 3));
                        ceVar.setOnDismissListener(new o1(u52Var, (byte) 15));
                        ceVar.create();
                        Window window = ceVar.getWindow();
                        int i7 = b32Var.g0;
                        int i8 = b32Var.h0;
                        fz fzVar = b32Var.T;
                        int max = (i8 - fzVar.c) - Math.max(fzVar.g, fzVar.e);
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
                        ceVar.show();
                        View d = ceVar.d(-1);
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
                ck.I(q92Var.d.k1.getParentActivity(), j, new ou9(q92Var, (byte) 23), q92Var.c);
                return;
            case 9:
                am.f3(new bc2((zu0) obj, ccf.b(ccf.c(j)), (byte) 14));
                return;
            case 10:
                wq2 wq2Var = (wq2) obj;
                li7.s1(wq2Var.a).Z2(this.b, wq2Var.k1, true, false, new kq2(wq2Var, (byte) 1));
                return;
            case 11:
                er2 er2Var = (er2) obj;
                er2Var.i = null;
                er2Var.g.l(j);
                er2Var.l++;
                er2Var.a();
                dr2 dr2Var = er2Var.h;
                if (dr2Var != null) {
                    dr2Var.Z();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((yi3) obj).s.g0(j, false);
                return;
            case 14:
                am3 am3Var = (am3) obj;
                am3Var.V4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(yk7.a(j, 0L));
                am3Var.E2.t(am3Var, arrayList, null, false, am3Var.L2, am3Var.M2, am3Var.N2, null);
                return;
            case 15:
                v4a v4aVar = (v4a) obj;
                v4aVar.getClass();
                try {
                    zk7.a0(v4aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 16:
                ((xe5) obj).Z0(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((vb6) obj).presentFragment(hw1.ha(j));
                return;
            case 19:
                dj6 dj6Var = (dj6) obj;
                ArrayList arrayList2 = dj6Var.b;
                vn6 vn6Var = dj6Var.a;
                cj6 cj6Var = (cj6) vn6Var.f(j);
                vn6Var.l(j);
                if (cj6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = dj6Var.getMessagesController().j1(cj6Var.a);
                    tL_messages_editMessage.id = cj6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    dj6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new vi6(dj6Var, (byte) 1));
                    arrayList2.remove(cj6Var);
                    dj6Var.l(cj6Var, 1);
                    am.f3(new yi6(dj6Var, cj6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        dj6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                hw1 hw1Var = ((yq1) obj).f;
                hw1Var.N5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == hw1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                hw1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((qs7) obj).a(Long.valueOf(j));
                return;
            case 22:
                b08.b.add(Long.valueOf(j));
                b08.j(j, 60000L);
                ((fi7) obj).run();
                e41 Q2 = b08.h().Q(2131623990, 36, jh6.M0(2131749484, null));
                Q2.u = true;
                Q2.j();
                return;
            case 23:
                zd8 zd8Var = ((tc8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                zd8Var.U(z3);
                return;
            case 24:
                am.g3((kd8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 25:
                gl8 gl8Var = (gl8) obj;
                gl8Var.getClass();
                gl8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                am.g3(new cl8(gl8Var, (byte) 1), 100L);
                return;
            case 26:
                hm8 hm8Var = (hm8) obj;
                fx4 fx4Var = mm8.b;
                if (hm8Var != null) {
                    fx4Var.put(Long.valueOf(j), hm8Var);
                }
                if (fx4Var.get(Long.valueOf(j)) == null) {
                    mm8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                mm8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) mm8.d.remove(Long.valueOf(j));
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
                dr8 dr8Var = (dr8) obj;
                Activity v0 = am.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            ewbVar = S2.getResourceProvider();
                        }
                    }
                    new i7b(v0, ewbVar, this.b, 15, "", new ar8(dr8Var, (byte) 0), 0L).show();
                    return;
                }
                ewbVar = new e83();
                new i7b(v0, ewbVar, this.b, 15, "", new ar8(dr8Var, (byte) 0), 0L).show();
                return;
            case 28:
                ko9 ko9Var = (ko9) obj;
                ck.I(ko9Var.getParentActivity(), j, new q79(ko9Var, (byte) 5), ko9Var.getResourceProvider());
                return;
            default:
                jaa jaaVar = (jaa) obj;
                HashSet hashSet = jaaVar.V1;
                hashSet.remove(Long.valueOf(j));
                jaaVar.P1.b(true, hashSet, new eaa(jaaVar, (byte) 4), null);
                jaaVar.d1(true, false);
                return;
        }
    }

    public gu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
