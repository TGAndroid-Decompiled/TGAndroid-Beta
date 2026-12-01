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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Wallet.c;
public final class az4 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public az4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(View view) {
        px0 px0Var;
        yk3 yk3Var;
        yx0 yx0Var;
        View view2;
        String M0;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                ysb ysbVar = (ysb) this.d;
                if (((dz4) this.b).w1.a == oj.a) {
                    new c4b(context, ysbVar).show();
                    return;
                }
                return;
            case 1:
                n05 n05Var = (n05) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                lh9 lh9Var = (lh9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    ix5 I = ix5.I(frameLayout, n05Var.H0, lh9Var);
                    lh9Var.b(I, new vz4(Q, (byte) 0), new ug4(n05Var, lh9Var, I, (byte) 10));
                    return;
                }
                return;
            case 2:
                q05 q05Var = (q05) this.b;
                q05Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = ve6.M0(2131749324, null);
                alertDialog$Builder.a.U = gl.T2(ve6.M0(2131749325, null));
                alertDialog$Builder.j(ve6.M0(2131749326, null), new pv3(q05Var, (byte) 29));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                ((e) this.d).showDialog(alertDialog$Builder.a);
                return;
            case 3:
                fo7 fo7Var = (fo7) this.c;
                ysb ysbVar2 = (ysb) this.d;
                if (gl.g(((JSONObject) this.b).optString("text"))) {
                    new p31(fo7Var.E, ysbVar2).i(ve6.M0(2131742632, null)).j();
                    return;
                }
                return;
            case 4:
                ((j98) this.b).a(Long.valueOf(((long[]) this.c)[0]));
                ((yx0) this.d).dismiss();
                return;
            case 5:
                tg8 tg8Var = (tg8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (tg8Var.B1) {
                    vn2 vn2Var = new vn2(context2, tg8Var.G1);
                    vn2Var.z0(tg8Var.A1.a, 2);
                    vn2Var.n1 = new px(tg8Var, bitmap, (byte) 6);
                    vn2Var.m1 = new c16(tg8Var, (byte) 1);
                    vn2Var.show();
                    return;
                }
                Runnable runnable = tg8Var.K1;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                m86 m86Var = (m86) this.b;
                yx0 yx0Var2 = (yx0) this.c;
                e eVar = (e) this.d;
                try {
                    if (m86Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", m86Var.b));
                        if (yx0Var2 != null && (px0Var = yx0Var2.c) != null) {
                            new p31(px0Var, null).k(false).j();
                        } else {
                            p31.j(eVar).j();
                        }
                    }
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 7:
                mm6 mm6Var = (mm6) this.b;
                mm6Var.getClass();
                ((ix5) this.c).v();
                int i = ((lf7) this.d).a;
                if (mm6Var.c.getCurrentPosition() == mm6Var.w && (yk3Var = mm6Var.N) != null) {
                    yk3Var.P4(i);
                    return;
                }
                if (mm6Var.N == null) {
                    mm6Var.s0(null);
                }
                mm6Var.M = Integer.valueOf(i);
                mm6Var.t0(mm6Var.w ? 1 : 0, true);
                mm6Var.c.E(mm6Var.w ? 1 : 0);
                return;
            case 8:
                w87 w87Var = (w87) this.b;
                b97 b97Var = (b97) this.c;
                b97 b97Var2 = (b97) this.d;
                c97 c97Var = w87Var.d0;
                e87 e87Var = c97Var.d;
                boolean z = e87Var.l;
                boolean z2 = !z;
                e87Var.l = z2;
                if (!z) {
                    if (!e87Var.k) {
                        e87Var.k = true;
                        c97Var.y = true;
                    }
                } else {
                    if (c97Var.y) {
                        e87Var.k = false;
                    }
                    c97Var.y = false;
                }
                b97Var.a(z2, true);
                b97Var2.a(e87Var.k, true);
                w87Var.i();
                w87Var.l(true);
                return;
            case 9:
                ka7 ka7Var = (ka7) this.b;
                ij.Q((Context) this.c, ka7Var.s1, new hp6(ka7Var, (byte) 12), (ysb) this.d, 0).W0();
                return;
            case 10:
                yx0[] yx0VarArr = (yx0[]) this.b;
                shc shcVar = (shc) this.c;
                String str = (String) this.d;
                yx0 yx0Var3 = yx0VarArr[0];
                if (yx0Var3 != null) {
                    yx0Var3.dismiss();
                    yx0VarArr[0] = null;
                    shcVar.a(str);
                    return;
                }
                return;
            case 11:
                yx0[] yx0VarArr2 = (yx0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!((o51) this.b).R && (yx0Var = yx0VarArr2[0]) != null) {
                    yx0Var.dismiss();
                    yx0VarArr2[0] = null;
                    runnable2.run();
                    return;
                }
                return;
            case 12:
                yfb yfbVar = (yfb) this.b;
                Context context3 = (Context) this.c;
                jb8 jb8Var = (jb8) this.d;
                if (yfbVar.r1) {
                    vn2 vn2Var2 = new vn2(context3, yfbVar.w1);
                    yfbVar.J1 = vn2Var2;
                    vn2Var2.z0(yfbVar.q1.a, 2);
                    vn2Var2.n1 = new px(yfbVar, jb8Var, (byte) 7);
                    vn2Var2.m1 = new mc0(yfbVar, jb8Var, (byte) 3);
                    vn2Var2.show();
                    return;
                }
                Runnable runnable3 = yfbVar.A1;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            case 13:
                xa8 xa8Var = ((ra8) this.b).x;
                xa8Var.x0((web) this.c, (TL_stories.StoryItem) this.d);
                ra8 ra8Var = xa8Var.j1;
                if (ra8Var != null) {
                    ra8Var.a();
                    return;
                }
                return;
            case 14:
                ra8 ra8Var2 = (ra8) this.b;
                nhb nhbVar = (nhb) this.d;
                ((a8) this.c).performHapticFeedback(3);
                p31 Y = p31.Y();
                if (Y != null) {
                    Y.Q(2131624056, 36, gl.O2(ve6.M0(2131745653, null), -1, 0, new l68(ra8Var2, nhbVar, (byte) 5), null)).j();
                    return;
                }
                return;
            case 15:
                ((fb8) this.b).z0((TLRPC.ChatFull) this.c, (sf5) this.d);
                return;
            case 16:
                xh8 xh8Var = (xh8) this.b;
                Context context4 = (Context) this.c;
                ysb ysbVar3 = (ysb) this.d;
                hw4 hw4Var = xh8Var.h;
                if (hw4Var == null) {
                    hw4 hw4Var2 = new hw4(context4, ysbVar3, ve6.M0(2131743254, null), xh8Var.f);
                    xh8Var.h = hw4Var2;
                    hw4Var2.n(new a78(xh8Var, (byte) 23));
                    hw4Var = xh8Var.h;
                    hw4Var.l1 = xh8Var.n;
                }
                hw4Var.show();
                return;
            case 17:
                sy8 sy8Var = (sy8) this.b;
                ((ix5) this.c).v();
                bla blaVar = sy8Var.a;
                ly8 ly8Var = new ly8(sy8Var, (TL_stars.SavedStarGift) this.d, (byte) 0);
                HashMap hashMap = wy8.V;
                blaVar.h(ly8Var, null);
                return;
            case 18:
                ((t2c) this.b).a();
                ((dr9) this.c).C((ek9) this.d);
                return;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                ((m8) this.c).d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(((by9) this.d).d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.d0();
                return;
            case 20:
                ((w7a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                return;
            case 21:
                g8a g8aVar = (g8a) this.b;
                cv0 cv0Var = new cv0(g8aVar, (byte) 11);
                u8a u8aVar = g8aVar.b;
                new uz3(cv0Var, u8aVar.getContext(), u8aVar.s, (ArrayList) this.c).show();
                ((ix5) this.d).v();
                return;
            case 22:
                final yx0 yx0Var4 = (yx0) this.c;
                final o51 o51Var = (o51) this.d;
                yx0Var4.b0 = false;
                o51Var.setLoading(true);
                ((u1b) this.b).a(new shc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final o51 o51Var2 = o51Var;
                        final yx0 yx0Var5 = yx0Var4;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    yx0Var5.dismiss();
                                    return;
                                } else {
                                    gl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o51 o51Var3 = o51Var2;
                                            yx0 yx0Var6 = yx0Var5;
                                            switch (b2) {
                                                case 0:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    yx0Var5.dismiss();
                                    return;
                                } else {
                                    gl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o51 o51Var3 = o51Var2;
                                            yx0 yx0Var6 = yx0Var5;
                                            switch (b2) {
                                                case 0:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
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
                final yx0 yx0Var5 = (yx0) this.c;
                final o51 o51Var2 = (o51) this.d;
                yx0Var5.b0 = false;
                o51Var2.setLoading(true);
                ((r1b) this.b).a(new shc() {
                    @Override
                    public final void a(Object obj) {
                        byte b = r3;
                        final o51 o51Var22 = o51Var2;
                        final yx0 yx0Var52 = yx0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                if (bool.booleanValue()) {
                                    yx0Var52.dismiss();
                                    return;
                                } else {
                                    gl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o51 o51Var3 = o51Var22;
                                            yx0 yx0Var6 = yx0Var52;
                                            switch (b2) {
                                                case 0:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                            }
                                        }
                                    }, 400L);
                                    return;
                                }
                            default:
                                if (bool.booleanValue()) {
                                    yx0Var52.dismiss();
                                    return;
                                } else {
                                    gl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            o51 o51Var3 = o51Var22;
                                            yx0 yx0Var6 = yx0Var52;
                                            switch (b2) {
                                                case 0:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
                                                    return;
                                                default:
                                                    yx0Var6.b0 = false;
                                                    o51Var3.setLoading(false);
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
                r8c r8cVar = (r8c) this.b;
                se6 se6Var = (se6) this.d;
                u8c u8cVar = r8cVar.n;
                Runnable runnable4 = ((Runnable[]) this.c)[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = u8cVar.q1;
                t8c t8cVar = u8cVar.D1;
                if (!TextUtils.equals(str2, se6Var.f)) {
                    View view3 = t8cVar.d;
                    if (view3 == u8cVar.u1 || view3 == u8cVar.o1) {
                        u8cVar.r1 = u8cVar.q1;
                    }
                    p8c p8cVar = r8cVar.e;
                    String str3 = se6Var.f;
                    u8cVar.q1 = str3;
                    p8cVar.setText(u8c.z0(u8c.E0(str3, null, null)));
                    if (u8cVar.m1 != null) {
                        view2 = u8cVar.n1;
                    } else {
                        view2 = u8cVar.t1;
                    }
                    t8cVar.D(view2);
                    u8c.J0(u8cVar.q1);
                    u8cVar.N0();
                    return;
                }
                return;
            case 25:
                ns1 ns1Var = (ns1) this.b;
                dac dacVar = (dac) this.c;
                m8 m8Var = (m8) this.d;
                long j = ns1Var.b;
                dacVar.J(j, true, false);
                TLRPC.Chat M02 = fg7.s1(ns1Var.a).M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (ae2.V(M02)) {
                        M0 = ve6.M0(2131743597, null);
                    } else {
                        M0 = ve6.M0(2131743595, null);
                    }
                } else {
                    M0 = ve6.M0(2131743596, null);
                }
                p31.b0(ns1Var.c).K(2131624104, gl.T2(M0), ve6.M0(2131743532, null), new sdb(ns1Var, dacVar, (byte) 29)).j();
                m8Var.d(true);
                return;
            case 26:
                ((cwc) this.b).x0((Context) this.c, (rqa) this.d, view);
                return;
            case 27:
                ix5 ix5Var = (ix5) this.d;
                y53 y53Var = ((c) this.b).h;
                String str4 = ((TL_wallet.currencyRate) this.c).currency;
                if (!TextUtils.equals(y53Var.f, str4)) {
                    y53Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", y53Var.g()).apply();
                    } catch (Exception e2) {
                        ae4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    y53Var.b.W();
                }
                ix5Var.v();
                return;
            default:
                ((hd[]) this.c)[0].dismiss();
                gl.g(((vyc) this.b).s);
                ((Runnable) this.d).run();
                return;
        }
    }
}
