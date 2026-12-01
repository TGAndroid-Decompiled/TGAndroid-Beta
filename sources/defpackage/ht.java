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
public final class ht implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public ht(long j, Object obj, byte b) {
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
        vsb vsbVar = null;
        boolean z3 = false;
        int i5 = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                rw rwVar = (rw) obj;
                if (rwVar != null) {
                    rwVar.a(true);
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new ov1(rw6.k(j, "user_id")));
                    return;
                }
                return;
            case 1:
                r30 r30Var = (r30) ((w20) obj).c;
                if (j == r30Var.o && (i = r30Var.G) != 9 && i != 10 && i != 8) {
                    SystemClock.elapsedRealtime();
                    r30Var.w = false;
                    r30Var.s(3);
                    r30Var.i.removeCallbacks(r30Var.D);
                    r30Var.h.b("recording started: retainedDurationMs=" + r30.r(r30Var.p));
                    return;
                }
                return;
            case 2:
                String str = ghc.a;
                kb3 kb3Var = ((t74) ((y30) ((ni2) obj).c)).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1010, new jb3(U, j));
                return;
            case 3:
                ((dv0) obj).presentFragment(ov1.fa(j));
                return;
            case 4:
                ((pz0) obj).a(j);
                return;
            case 5:
                l71 l71Var = (l71) obj;
                l71Var.getClass();
                h31 Q = p31.b0(l71Var).Q(2131624052, 36, ue6.a0(null, null, 2131752618, gl.j0(j, false, false)));
                Q.s = false;
                Q.j();
                return;
            case 6:
                ((az1) obj).presentFragment(ov1.fa(j));
                return;
            case 7:
                c52 c52Var = (c52) obj;
                j22 j22Var = c52Var.d;
                if (!c52Var.W && c52Var.W0 && c52Var.isShown()) {
                    s12 s12Var = j22Var.y2;
                    e eVar = j22Var.k1;
                    if ((s12Var.Q() <= gl.M(20.0f) || c52Var.M0 || c52Var.V0) && SystemClock.uptimeMillis() < j) {
                        c52Var.postDelayed(c52Var.Z0, 32L);
                        return;
                    }
                    c52Var.Z0 = null;
                    vsb vsbVar2 = c52Var.c;
                    if (eVar != null && eVar.getParentActivity() != null) {
                        context = eVar.getParentActivity();
                    } else {
                        context = c52Var.getContext();
                    }
                    if (context != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vsbVar2, context);
                        String M0 = ue6.M0(2131742848, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        a52 a52Var = new a52(c52Var, context);
                        a52Var.setTextSize(1, 18.0f);
                        xtb.X(a52Var, zsb.j5, vsbVar2);
                        xtb.D(a52Var, zsb.t5, vsbVar2);
                        a52Var.setHint(ue6.M0(2131742812, null));
                        a52Var.setText(c52Var.E0);
                        a52Var.setSelection(a52Var.length());
                        a52Var.setInputType(147457);
                        a52Var.setMaxLines(5);
                        a52Var.setImeOptions(6);
                        xtb.F(a52Var, zsb.k6, zsb.l6, zsb.p7, vsbVar2);
                        a52Var.setBackground(null);
                        a52Var.setPadding(0, gl.M(10.0f), gl.M(48.0f), gl.M(10.0f));
                        vh2 vh2Var = new vh2(1, vsbVar2, context);
                        int i6 = zsb.i6;
                        rf0 f0 = zsb.f0(zsb.v0(i6, vsbVar2), 7, gl.M(12.0f));
                        ttb M2 = xtb.M(i6);
                        vh2Var.setBackground(f0);
                        xtb.j(vh2Var, f0, null, M2, vsbVar2);
                        String M02 = ue6.M0(2131742719, null);
                        if (c52Var.F0 && c52Var.getPublicKey() != null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        vh2Var.e(M02, "", z, false, false);
                        vh2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vh2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        if (ue6.a0) {
                            i2 = 5;
                        } else {
                            i2 = 3;
                        }
                        layoutParams.gravity = i2 | 16;
                        vh2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        if (ue6.a0) {
                            i3 = gl.M(4.0f);
                        } else {
                            i3 = 0;
                        }
                        int M3 = gl.M(12.0f);
                        if (ue6.a0) {
                            M = 0;
                        } else {
                            M = gl.M(4.0f);
                        }
                        vh2Var.setPadding(i3, M3, M, gl.M(12.0f));
                        if (c52Var.getPublicKey() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        vh2Var.setEnabled(z2);
                        vh2Var.setOnClickListener(new pd(vh2Var, (byte) 1));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(a52Var, rxe.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        linearLayout.addView(vh2Var, rxe.t(-1, -2, 83, 8, 0, 8, 0));
                        hdVar.H = (byte) 6;
                        alertDialog$Builder.n(linearLayout);
                        hdVar.a = gl.M(292.0f);
                        alertDialog$Builder.g(ue6.M0(2131752562, null), new x22((byte) 6));
                        alertDialog$Builder.j(ue6.M0(2131754479, null), new he(c52Var, a52Var, vh2Var, (byte) 22));
                        c52Var.e1 = hdVar;
                        hdVar.k0 = false;
                        hdVar.setOnShowListener(new hg(a52Var, (byte) 3));
                        hdVar.setOnDismissListener(new o1(c52Var, (byte) 15));
                        hdVar.create();
                        Window window = hdVar.getWindow();
                        int i7 = j22Var.g0;
                        int i8 = j22Var.h0;
                        iy iyVar = j22Var.T;
                        int max = (i8 - iyVar.c) - Math.max(iyVar.g, iyVar.e);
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
                        hdVar.show();
                        View c = hdVar.c(-1);
                        if ((c instanceof TextView) && !TextUtils.isEmpty(c52Var.E0)) {
                            a52Var.addTextChangedListener(new b52(a52Var, (TextView) c));
                            return;
                        }
                        return;
                    }
                    return;
                }
                c52Var.Z0 = null;
                return;
            case 8:
                w82 w82Var = (w82) obj;
                ij.I(w82Var.d.k1.getParentActivity(), j, new qr9(w82Var, (byte) 20), w82Var.c);
                return;
            case 9:
                gl.d3(new kb2((cu0) obj, p8f.b(p8f.c(j)), (byte) 13));
                return;
            case 10:
                aq2 aq2Var = (aq2) obj;
                fg7.s1(aq2Var.a).Z2(this.b, aq2Var.k1, true, false, new op2(aq2Var, (byte) 1));
                return;
            case 11:
                iq2 iq2Var = (iq2) obj;
                iq2Var.i = null;
                iq2Var.g.l(j);
                iq2Var.l++;
                iq2Var.a();
                hq2 hq2Var = iq2Var.h;
                if (hq2Var != null) {
                    hq2Var.e();
                    return;
                }
                return;
            case 12:
                ConnectionsManager.lambda$getHostByName$20((String) obj, j);
                return;
            case 13:
                ((uh3) obj).s.g0(j, false);
                return;
            case 14:
                yk3 yk3Var = (yk3) obj;
                yk3Var.T4(true, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(ti7.a(j, 0L));
                yk3Var.E2.q(yk3Var, arrayList, null, false, yk3Var.L2, yk3Var.M2, yk3Var.N2, null);
                return;
            case 15:
                y1a y1aVar = (y1a) obj;
                y1aVar.getClass();
                try {
                    ui7.a0(y1aVar.t0).b.executeFast("DELETE FROM search_recent WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 16:
                ((jc5) obj).Z0(j, false);
                return;
            case 17:
                ((GroupCallMessagesController) obj).lambda$pushMessageToList$7(j);
                return;
            case 18:
                ((h96) obj).presentFragment(ov1.fa(j));
                return;
            case 19:
                og6 og6Var = (og6) obj;
                ArrayList arrayList2 = og6Var.b;
                fl6 fl6Var = og6Var.a;
                ng6 ng6Var = (ng6) fl6Var.f(j);
                fl6Var.l(j);
                if (ng6Var != null) {
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = og6Var.getMessagesController().j1(ng6Var.a);
                    tL_messages_editMessage.id = ng6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    og6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new gg6(og6Var, (byte) 1));
                    arrayList2.remove(ng6Var);
                    og6Var.l(ng6Var, 1);
                    gl.d3(new jg6(og6Var, ng6Var, (byte) 0));
                    if (arrayList2.isEmpty()) {
                        og6Var.r(true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                ov1 ov1Var = ((cq1) obj).f;
                ov1Var.L5(true);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", j);
                if (j == ov1Var.getUserConfig().e()) {
                    bundle.putBoolean("my_profile", true);
                }
                ov1Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 21:
                ((qx7) obj).a(Long.valueOf(j));
                return;
            case 22:
                zw7.b.add(Long.valueOf(j));
                zw7.j(j, 60000L);
                ((yg7) obj).run();
                h31 Q2 = zw7.h().Q(2131623990, 36, ue6.M0(2131749500, null));
                Q2.u = true;
                Q2.j();
                return;
            case 23:
                ua8 ua8Var = ((n98) obj).a;
                if (j <= 0) {
                    z3 = true;
                }
                ua8Var.a0(z3);
                return;
            case 24:
                gl.e3((ea8) obj, Math.max(0L, 500 - (System.currentTimeMillis() - j)));
                return;
            case 25:
                zh8 zh8Var = (zh8) obj;
                zh8Var.getClass();
                zh8Var.h("seekTo(" + Math.round(((float) j) / 1000.0f) + ", true);");
                gl.e3(new vh8(zh8Var, (byte) 1), 100L);
                return;
            case 26:
                cj8 cj8Var = (cj8) obj;
                tv4 tv4Var = hj8.b;
                if (cj8Var != null) {
                    tv4Var.put(Long.valueOf(j), cj8Var);
                }
                if (tv4Var.get(Long.valueOf(j)) == null) {
                    hj8.c.put(Long.valueOf(j), Boolean.TRUE);
                }
                ArrayList arrayList3 = (ArrayList) hj8.d.remove(Long.valueOf(j));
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
                zn8 zn8Var = (zn8) obj;
                Activity v0 = gl.v0();
                e S2 = LaunchActivity.S();
                if (!PhotoViewer.r0().V0()) {
                    if (S2 != null) {
                        if (!S2.hasShownSheet()) {
                            vsbVar = S2.getResourceProvider();
                        }
                    }
                    new y3b(v0, vsbVar, this.b, 15, "", new wn8(zn8Var, (byte) 0), 0L).show();
                    return;
                }
                vsbVar = new d73();
                new y3b(v0, vsbVar, this.b, 15, "", new wn8(zn8Var, (byte) 0), 0L).show();
                return;
            case 28:
                nl9 nl9Var = (nl9) obj;
                ij.I(nl9Var.getParentActivity(), j, new fc9(nl9Var, (byte) 3), nl9Var.getResourceProvider());
                return;
            default:
                l7a l7aVar = (l7a) obj;
                HashSet hashSet = l7aVar.V1;
                hashSet.remove(Long.valueOf(j));
                l7aVar.P1.b(true, hashSet, new g7a(l7aVar, (byte) 4), null);
                l7aVar.d1(true, false);
                return;
        }
    }

    public ht(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
