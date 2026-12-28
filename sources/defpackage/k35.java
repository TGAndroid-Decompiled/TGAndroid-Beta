package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Wallet.c;
public final class k35 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public k35(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        uy0 uy0Var;
        zm3 zm3Var;
        dz0 dz0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                wie wieVar = (wie) this.d;
                if (((n35) this.b).z1.a == vk.a) {
                    new i7b(context, wieVar).show();
                    return;
                }
                return;
            case 1:
                w45 w45Var = (w45) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                rk9 rk9Var = (rk9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    g16 I = g16.I(frameLayout, w45Var.K0, rk9Var);
                    d45 d45Var = new d45(R, (byte) 0);
                    long j = rk9Var.r + rk9Var.s;
                    qy8 qy8Var = new qy8(d45Var, (byte) 27);
                    e89 e89Var = new e89(rk9Var, d45Var, (byte) 22);
                    if (rk9Var.n > 0 && j > 0) {
                        String M02 = ki6.M0(2131750167, null);
                        String E = ki6.E(rk9Var.n, ' ');
                        int i = aje.z8;
                        int i2 = aje.y8;
                        I.a(2131232750, null, M02, E, i, i2, qy8Var);
                        I.a(2131231842, null, ki6.M0(2131750168, null), uk.j(j, vk.b).o(2).d(), i, i2, e89Var);
                        l65 l65Var = w45Var.D2;
                        if (l65Var == null) {
                            w45Var.N();
                            l65Var = new l65(w45Var.a1, ksg.m(w45Var.K0), w45Var.K0, nm.M(6.0f));
                            w45Var.D2 = l65Var;
                        }
                        if (!l65Var.e(rk9Var, rk9Var.getContent(), w45Var.N(), I)) {
                            I.c0();
                            return;
                        }
                        return;
                    } else if (j > 0) {
                        e89Var.run();
                        return;
                    } else {
                        qy8Var.run();
                        return;
                    }
                }
                return;
            case 2:
                yt1 yt1Var = (yt1) this.b;
                yt1Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = ki6.M0(2131749220, null);
                alertDialog$Builder.a.X = nm.X2(ki6.M0(2131749221, null));
                alertDialog$Builder.j(ki6.M0(2131749222, null), new s15(yt1Var, (byte) 3));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                or7 or7Var = (or7) this.c;
                wie wieVar2 = (wie) this.d;
                if (nm.g(((JSONObject) this.b).optString("text"))) {
                    new u41(or7Var.H, wieVar2).i(ki6.M0(2131742431, null)).j();
                    return;
                }
                return;
            case 4:
                ((pd8) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((dz0) this.d).dismiss();
                return;
            case 5:
                rk8 rk8Var = (rk8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (rk8Var.q1) {
                    po2 po2Var = new po2(context2, rk8Var.v1);
                    po2Var.A0(rk8Var.p1.a, 2);
                    po2Var.q1 = new cz(rk8Var, bitmap, (byte) 6);
                    po2Var.p1 = new w46(rk8Var, (byte) 1);
                    po2Var.show();
                    return;
                }
                Runnable runnable = rk8Var.z1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                fc6 fc6Var = (fc6) this.b;
                dz0 dz0Var2 = (dz0) this.c;
                e eVar = (e) this.d;
                try {
                    if (fc6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fc6Var.b));
                        if (dz0Var2 != null && (uy0Var = dz0Var2.c) != null) {
                            new u41(uy0Var, null).k(false).j();
                        } else {
                            u41.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 7:
                dq6 dq6Var = (dq6) this.b;
                dq6Var.getClass();
                ((g16) this.c).v();
                int i3 = ((ni7) this.d).a;
                if (dq6Var.c.getCurrentPosition() == dq6Var.w && (zm3Var = dq6Var.Q) != null) {
                    zm3Var.Y4(i3);
                    return;
                }
                if (dq6Var.Q == null) {
                    dq6Var.B0(null);
                }
                dq6Var.P = Integer.valueOf(i3);
                dq6Var.C0(dq6Var.w ? 1 : 0, true);
                dq6Var.c.E(dq6Var.w ? 1 : 0);
                return;
            case 8:
                qb7 qb7Var = (qb7) this.b;
                vb7 vb7Var = (vb7) this.c;
                vb7 vb7Var2 = (vb7) this.d;
                wb7 wb7Var = qb7Var.g0;
                bb7 bb7Var = wb7Var.d;
                boolean z = bb7Var.l;
                boolean z2 = !z;
                bb7Var.l = z2;
                if (!z) {
                    if (!bb7Var.k) {
                        bb7Var.k = true;
                        wb7Var.y = true;
                    }
                } else {
                    if (wb7Var.y) {
                        bb7Var.k = false;
                    }
                    wb7Var.y = false;
                }
                vb7Var.a(z2, true);
                vb7Var2.a(bb7Var.k, true);
                qb7Var.i();
                qb7Var.l(true);
                return;
            case 9:
                gd7 gd7Var = (gd7) this.b;
                qk.Q((Context) this.c, gd7Var.v1, new vl6(gd7Var, (byte) 16), (wie) this.d, 0).P();
                return;
            case 10:
                dz0[] dz0VarArr = (dz0[]) this.b;
                d8f d8fVar = (d8f) this.c;
                String str = (String) this.d;
                dz0 dz0Var3 = dz0VarArr[0];
                if (dz0Var3 != null) {
                    dz0Var3.dismiss();
                    dz0VarArr[0] = null;
                    d8fVar.a(str);
                    return;
                }
                return;
            case 11:
                dz0[] dz0VarArr2 = (dz0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((v61) this.b).U && (dz0Var = dz0VarArr2[0]) != null) {
                    dz0Var.dismiss();
                    dz0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                bjb bjbVar = (bjb) this.b;
                Context context3 = (Context) this.c;
                nf8 nf8Var = (nf8) this.d;
                if (bjbVar.h1) {
                    po2 po2Var2 = new po2(context3, bjbVar.m1);
                    bjbVar.z1 = po2Var2;
                    po2Var2.A0(bjbVar.g1.a, 2);
                    po2Var2.q1 = new cz(bjbVar, nf8Var, (byte) 7);
                    po2Var2.p1 = new ce0(bjbVar, nf8Var, (byte) 3);
                    po2Var2.show();
                    return;
                }
                Runnable runnable3 = bjbVar.q1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                bf8 bf8Var = ((we8) this.b).x;
                bf8Var.r0((aib) this.c, (TL_stories.StoryItem) this.d);
                we8 we8Var = bf8Var.X0;
                if (we8Var != null) {
                    we8Var.a();
                    return;
                }
                return;
            case 14:
                we8 we8Var2 = (we8) this.b;
                qkb qkbVar = (qkb) this.d;
                ((a8) this.c).performHapticFeedback(3);
                u41 Y = u41.Y();
                if (Y != null) {
                    Y.Q(2131624072, 36, nm.S2(ki6.M0(2131745495, null), -1, 0, new nd8(we8Var2, qkbVar, (byte) 2), null)).j();
                    return;
                }
                return;
            case 15:
                ((jf8) this.b).A0((vub) this.c, (jj5) this.d);
                return;
            case 16:
                ul8 ul8Var = (ul8) this.b;
                Context context4 = (Context) this.c;
                wie wieVar3 = (wie) this.d;
                kz4 kz4Var = ul8Var.h;
                if (kz4Var == null) {
                    kz4 kz4Var2 = new kz4(context4, wieVar3, ki6.M0(2131743056, null), ul8Var.f);
                    ul8Var.h = kz4Var2;
                    kz4Var2.m(new hh8(ul8Var, (byte) 14));
                    kz4Var = ul8Var.h;
                    kz4Var.o1 = ul8Var.n;
                }
                kz4Var.show();
                return;
            case 17:
                q29 q29Var = (q29) this.b;
                ((g16) this.c).v();
                loa loaVar = q29Var.a;
                m29 m29Var = new m29(q29Var, (dmc) this.d, (byte) 0);
                HashMap hashMap = t29.d0;
                loaVar.i(m29Var, null);
                return;
            case 18:
                ((rse) this.b).b();
                ((hu9) this.c).C((ln9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((m8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((m1a) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.m0();
                return;
            case 20:
                ((eba) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                oba obaVar = (oba) this.b;
                hw0 hw0Var = new hw0(obaVar, (byte) 12);
                cca ccaVar = obaVar.b;
                new e24(hw0Var, ccaVar.getContext(), ccaVar.s, (ArrayList) this.c).show();
                ((g16) this.d).v();
                return;
            case 22:
                final dz0 dz0Var4 = (dz0) this.c;
                final v61 v61Var = (v61) this.d;
                dz0Var4.e0 = false;
                v61Var.setLoading(true);
                ((a5b) this.b).a(new d8f() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final v61 v61Var2 = v61Var;
                        final dz0 dz0Var5 = dz0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    dz0Var5.dismiss();
                                    return;
                                } else {
                                    nm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            v61 v61Var3 = v61Var2;
                                            dz0 dz0Var6 = dz0Var5;
                                            switch (b2) {
                                                case 0:
                                                    dz0Var6.e0 = false;
                                                    v61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    dz0Var6.e0 = false;
                                                    v61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    dz0Var5.dismiss();
                                    return;
                                } else {
                                    nm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            v61 v61Var3 = v61Var2;
                                            dz0 dz0Var6 = dz0Var5;
                                            switch (b2) {
                                                case 0:
                                                    dz0Var6.e0 = false;
                                                    v61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    dz0Var6.e0 = false;
                                                    v61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 23:
                final dz0 dz0Var5 = (dz0) this.c;
                final v61 v61Var2 = (v61) this.d;
                dz0Var5.e0 = false;
                v61Var2.setLoading(true);
                ((b5b) this.b).a(new d8f() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final v61 v61Var22 = v61Var2;
                        final dz0 dz0Var52 = dz0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    dz0Var52.dismiss();
                                    return;
                                } else {
                                    nm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            v61 v61Var3 = v61Var22;
                                            dz0 dz0Var6 = dz0Var52;
                                            switch (b2) {
                                                case 0:
                                                    dz0Var6.e0 = false;
                                                    v61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    dz0Var6.e0 = false;
                                                    v61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    dz0Var52.dismiss();
                                    return;
                                } else {
                                    nm.i3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            v61 v61Var3 = v61Var22;
                                            dz0 dz0Var6 = dz0Var52;
                                            switch (b2) {
                                                case 0:
                                                    dz0Var6.e0 = false;
                                                    v61Var3.setLoading(false);
                                                    return;
                                                default:
                                                    dz0Var6.e0 = false;
                                                    v61Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 24:
                wye wyeVar = (wye) this.b;
                hi6 hi6Var = (hi6) this.d;
                yye yyeVar = wyeVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = yyeVar.t1;
                xye xyeVar = yyeVar.G1;
                if (!TextUtils.equals(str2, hi6Var.f)) {
                    View view3 = xyeVar.d;
                    if (view3 == yyeVar.x1 || view3 == yyeVar.r1) {
                        yyeVar.u1 = yyeVar.t1;
                    }
                    uye uyeVar = wyeVar.e;
                    String str3 = hi6Var.f;
                    yyeVar.t1 = str3;
                    uyeVar.setText(yye.B0(yye.G0(str3, null, null)));
                    if (yyeVar.p1 != null) {
                        view2 = yyeVar.q1;
                    } else {
                        view2 = yyeVar.w1;
                    }
                    xyeVar.D(view2);
                    yye.L0(yyeVar.t1);
                    yyeVar.P0();
                    return;
                }
                return;
            case 25:
                ct1 ct1Var = (ct1) this.b;
                i0f i0fVar = (i0f) this.c;
                m8 m8Var = (m8) this.d;
                long j2 = ct1Var.b;
                i0fVar.L(j2, true, false);
                tub O0 = gj7.w1(ct1Var.a).O0(Long.valueOf(-j2));
                if (O0 != null) {
                    if (pe2.V(O0)) {
                        M0 = ki6.M0(2131743399, null);
                    } else {
                        M0 = ki6.M0(2131743397, null);
                    }
                } else {
                    M0 = ki6.M0(2131743398, null);
                }
                u41.b0(ct1Var.c).K(2131624122, nm.X2(M0), ki6.M0(2131743334, null), new joe(ct1Var, i0fVar, (byte) 13)).j();
                m8Var.d(true);
                return;
            case 26:
                g16 g16Var = (g16) this.d;
                p63 p63Var = ((c) this.b).h;
                String str4 = ((uxb) this.c).currency;
                if (!TextUtils.equals(p63Var.f, str4)) {
                    p63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", p63Var.g()).apply();
                    } catch (Exception e2) {
                        tg4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    p63Var.b.Z();
                }
                g16Var.v();
                return;
            case 27:
                ((cof) this.b).G0((Context) this.c, (tta) this.d, view);
                return;
            default:
                ((ze[]) this.c)[0].dismiss();
                nm.g(((wqf) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
