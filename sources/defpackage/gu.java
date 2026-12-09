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
        iwb iwbVar = null;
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
                    S.presentFragment(new kw1(j07.k(j, "user_id")));
                    return;
                }
                return;
            case 1:
                p40 p40Var = (p40) ((u30) obj).c;
                if (j == p40Var.o && (i = p40Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    p40Var.w = false;
                    p40Var.s(3);
                    p40Var.i.removeCallbacks(p40Var.D);
                    p40Var.h.b("recording started: retainedDurationMs=" + p40.r(p40Var.p));
                    return;
                }
                return;
            case 2:
                String str = wkc.a;
                nc3 nc3Var = ((w84) ((w40) ((jj2) obj).c)).a.s;
                ok U = nc3Var.U();
                nc3Var.V(U, 1010, new mc3(U, j));
                return;
            case 3:
                ((aw0) obj).presentFragment(kw1.ga(j));
                return;
            case 4:
                ((m01) obj).a(j);
                return;
            case 5:
                i81 i81Var = (i81) obj;
                i81Var.getClass();
                e41 Q = m41.b0(i81Var).Q(2131624053, 36, kh6.a0(null, null, 2131752619, bm.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((wz1) obj).presentFragment(kw1.ga(j));
                return;
            case 7:
                y52 y52Var = (y52) obj;
                f32 f32Var = y52Var.d;
                if (!y52Var.W && y52Var.W0 && y52Var.isShown()) {
                    o22 o22Var = f32Var.y2;
                    e eVar = f32Var.k1;
                    if ((o22Var.J() <= bm.M(20.0f) || y52Var.M0 || y52Var.V0) && SystemClock.uptimeMillis() < j) {
                        y52Var.postDelayed(y52Var.Z0, 32L);
                        return;
                    }
                    y52Var.Z0 = null;
                    iwb iwbVar2 = y52Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = y52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar2, context);
                        String M0 = kh6.M0(2131742789, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        w52 w52Var = new w52(y52Var, context);
                        w52Var.setTextSize(1, 18.0f);
                        lxb.X(w52Var, nwb.j5, iwbVar2);
                        lxb.D(w52Var, nwb.t5, iwbVar2);
                        w52Var.setHint(kh6.M0(2131742753, null));
                        w52Var.setText(y52Var.E0);
                        w52Var.setSelection(w52Var.length());
                        w52Var.setInputType(147457);
                        w52Var.setMaxLines(5);
                        w52Var.setImeOptions(6);
                        lxb.F(w52Var, nwb.k6, nwb.l6, nwb.p7, iwbVar2);
                        w52Var.setBackground(null);
                        w52Var.setPadding(0, bm.M(10.0f), bm.M(48.0f), bm.M(10.0f));
                        ri2 ri2Var = new ri2(1, iwbVar2, context);
                        int i6 = nwb.i6;
                        pg0 f0 = nwb.f0(nwb.w0(i6, iwbVar2), 7, bm.M(12.0f));
                        hxb M2 = lxb.M(i6);
                        ri2Var.setBackground(f0);
                        lxb.j(ri2Var, f0, null, M2, iwbVar2);
                        String M02 = kh6.M0(2131742660, null);
                        if (y52Var.F0 && y52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ri2Var.e(M02, "", z, false, false);
                        ri2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ri2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (kh6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        ri2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (kh6.a0) {
                            i3 = bm.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = bm.M(12.0f);
                        if (kh6.a0) {
                            M = 0;
                        } else {
                            M = bm.M(4.0f);
                        }
                        ri2Var.setPadding(i3, M3, M, bm.M(12.0f));
                        if (y52Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ri2Var.setEnabled(z2);
                        ri2Var.setOnClickListener(new le(ri2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(w52Var, k1f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(ri2Var, k1f.t(-1, -2, 83, 8, 0, 8, 0));
                        deVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        deVar.a = bm.M(292.0f);
                        alertDialog$Builder.g(kh6.M0(2131752563, null), new t32((byte) 6));
                        alertDialog$Builder.j(kh6.M0(2131754479, null), new cf(y52Var, w52Var, ri2Var, (byte) 22));
                        y52Var.e1 = deVar;
                        deVar.k0 = false;
                        deVar.setOnShowListener(new ch(w52Var, (byte) 3));
                        deVar.setOnDismissListener(new o1(y52Var, (byte) 15));
                        deVar.create();
                        Window window = deVar.getWindow();
                        int i7 = f32Var.g0;
                        int i8 = f32Var.h0;
                        hz hzVar = f32Var.T;
                        int max = (i8 - hzVar.c) - Math.max(hzVar.g, hzVar.e);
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
                        if ((d instanceof TextView) && !TextUtils.isEmpty(y52Var.E0)) {
                            w52Var.addTextChangedListener(new x52(w52Var, (TextView) d));
                            return;
                        }
                        return;
                    }
                    return;
                }
                y52Var.Z0 = null;
                return;
            case 8:
                s92 s92Var = (s92) obj;
                dk.I(s92Var.d.k1.getParentActivity(), j, new fid(s92Var, (byte) 21), s92Var.c);
                return;
            case 9:
                bm.f3(new dc2((zu0) obj, kcf.b(kcf.c(j)), (byte) 14));
                return;
            case 10:
                xq2 xq2Var = (xq2) obj;
                xi7.s1(xq2Var.a).Z2(this.b, xq2Var.k1, true, false, new lq2(xq2Var, (byte) 1));
                return;
            case 11:
                fr2 fr2Var = (fr2) obj;
                fr2Var.i = null;
                fr2Var.g.l(j);
                fr2Var.l++;
                fr2Var.a();
                er2 er2Var = fr2Var.h;
                if (er2Var != null) {
                    er2Var.b0();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((zi3) obj).s.g0(j, false);
                return;
            case 14:
                bm3 bm3Var = (bm3) obj;
                bm3Var.U4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ll7.a(j, 0L));
                bm3Var.E2.r(bm3Var, arrayList, null, false, bm3Var.L2, bm3Var.M2, bm3Var.N2, null);
                return;
            case 15:
                d5a d5aVar = (d5a) obj;
                d5aVar.getClass();
                try {
                    ml7.a0(d5aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 16:
                ((xe5) obj).Z0(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((wb6) obj).presentFragment(kw1.ga(j));
                return;
            case 19:
                ej6 ej6Var = (ej6) obj;
                ArrayList arrayList2 = ej6Var.b;
                wn6 wn6Var = ej6Var.a;
                dj6 dj6Var = (dj6) wn6Var.f(j);
                wn6Var.l(j);
                if (dj6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = ej6Var.getMessagesController().j1(dj6Var.a);
                    tL_messages_editMessage.id = dj6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    ej6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new wi6(ej6Var, (byte) 1));
                    arrayList2.remove(dj6Var);
                    ej6Var.l(dj6Var, 1);
                    bm.f3(new zi6(ej6Var, dj6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        ej6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                kw1 kw1Var = ((ar1) obj).f;
                kw1Var.M5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == kw1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                kw1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((dt7) obj).a(Long.valueOf(j));
                return;
            case 22:
                o08.b.add(Long.valueOf(j));
                o08.j(j, 60000L);
                ((sj7) obj).run();
                e41 Q2 = o08.h().Q(2131623990, 36, kh6.M0(2131749492, null));
                Q2.u = true;
                Q2.j();
                return;
            case 23:
                ie8 ie8Var = ((cd8) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                ie8Var.U(z3);
                return;
            case 24:
                bm.g3((td8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 25:
                pl8 pl8Var = (pl8) obj;
                pl8Var.getClass();
                pl8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                bm.g3(new ll8(pl8Var, (byte) 1), 100L);
                return;
            case 26:
                rm8 rm8Var = (rm8) obj;
                hx4 hx4Var = wm8.b;
                if (rm8Var != null) {
                    hx4Var.put(Long.valueOf(j), rm8Var);
                }
                if (hx4Var.get(Long.valueOf(j)) == null) {
                    wm8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                wm8.e.remove(Long.valueOf(j));
                ArrayList arrayList3 = (ArrayList) wm8.d.remove(Long.valueOf(j));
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
                nr8 nr8Var = (nr8) obj;
                Activity v0 = bm.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            iwbVar = S2.getResourceProvider();
                        }
                    }
                    new m7b(v0, iwbVar, this.b, 15, "", new kr8(nr8Var, (byte) 0), 0L).show();
                    return;
                }
                iwbVar = new g83();
                new m7b(v0, iwbVar, this.b, 15, "", new kr8(nr8Var, (byte) 0), 0L).show();
                return;
            case 28:
                so9 so9Var = (so9) obj;
                dk.I(so9Var.getParentActivity(), j, new sm9(so9Var, (byte) 1), so9Var.getResourceProvider());
                return;
            default:
                raa raaVar = (raa) obj;
                HashSet hashSet = raaVar.V1;
                hashSet.remove(Long.valueOf(j));
                raaVar.P1.b(true, hashSet, new maa(raaVar, (byte) 4), null);
                raaVar.d1(true, false);
                return;
        }
    }

    public gu(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
