package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;
public final class my0 extends sd9 {
    public final byte c;
    public final Object d;

    public my0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = ue9Var.f;
                if (i != 0 && i != 2) {
                    return false;
                }
                return true;
            case 6:
                if (ue9Var.f != 1) {
                    return false;
                }
                return true;
            case 7:
                int b = ue9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
            case 8:
                int i2 = ue9Var.f;
                if (i2 != 1 && i2 != 2) {
                    return false;
                }
                return true;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
            default:
                return true;
        }
    }

    public final e97 E(int i) {
        r2a r2aVar = (r2a) this.d;
        int i2 = r2aVar.w;
        if (i >= i2 && i < r2aVar.x) {
            return (e97) r2aVar.e.get(i - i2);
        }
        int i3 = r2aVar.E;
        if (i >= i3 && i < r2aVar.F) {
            return (e97) r2aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((d2b) this.d).J2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                if (((bh3) obj).X1.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((mb4) obj).d.size();
            case 3:
                return ((xk4) obj).f3.size();
            case 4:
                return ((oa7) obj).c.size();
            case 5:
                return ((iw7) obj).h;
            case 6:
                return ((zr8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((r2a) obj).r;
            case 9:
                return ((g3a) obj).r.size();
            case 10:
                return ((d2b) obj).J2.length;
            case 11:
                return ((z7c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        gw7 gw7Var;
        switch (this.c) {
            case 5:
                iw7 iw7Var = (iw7) this.d;
                int i2 = iw7Var.E;
                if (i >= i2 && i < iw7Var.F) {
                    gw7Var = (gw7) iw7Var.b.get(i - i2);
                } else {
                    int i3 = iw7Var.n;
                    if (i >= i3 && i < iw7Var.r) {
                        gw7Var = (gw7) iw7Var.a.get(i - i3);
                    } else {
                        gw7Var = null;
                    }
                }
                if (gw7Var != null) {
                    return gw7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == iw7Var.y) {
                    return 2L;
                }
                if (i == iw7Var.s) {
                    return 3L;
                }
                if (i == iw7Var.w) {
                    return 4L;
                }
                if (i == iw7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((kb4) ((mb4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                iw7 iw7Var = (iw7) obj;
                if (i < iw7Var.E || i >= iw7Var.F) {
                    if (i == 0 || i == iw7Var.y) {
                        return 1;
                    }
                    if (i == iw7Var.s) {
                        return 2;
                    }
                    if (i == iw7Var.w || i == iw7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                zr8 zr8Var = (zr8) obj;
                if (i != zr8Var.X1) {
                    if (i >= zr8Var.Y1 && i < zr8Var.Z1) {
                        return zr8Var.V0();
                    }
                    if (i >= zr8Var.a2 && i < zr8Var.b2) {
                        return 1;
                    }
                    if (i == zr8Var.c2) {
                        return 2;
                    }
                    if (i == zr8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == zr8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 7:
                if (i == 0 || i == 6) {
                    return 0;
                }
                if (i == 7) {
                    return 1;
                }
                if (i == 5 || i == 8) {
                    return 3;
                }
                return 2;
            case 8:
                r2a r2aVar = (r2a) obj;
                if (i == r2aVar.s || i == r2aVar.y) {
                    return 0;
                }
                e97 E = E(i);
                if (E != null && E.J3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String M0;
        String M02;
        String M03;
        boolean z4;
        int f1;
        boolean z5;
        int f12;
        boolean z6;
        String M04;
        String M05;
        boolean z7;
        e3a e3aVar;
        a03 a03Var;
        int i2;
        float f = 0.0f;
        gw7 gw7Var = null;
        boolean z8 = true;
        switch (this.c) {
            case 0:
            case 1:
                return;
            case 2:
                mb4 mb4Var = (mb4) this.d;
                ArrayList arrayList = mb4Var.d;
                if (((kb4) arrayList.get(i)).a == 1) {
                    lb4 lb4Var = (lb4) ue9Var.a;
                    lb4Var.c.setColorFilter(new PorterDuffColorFilter(mb4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    lb4Var.c.setImageDrawable(mb4Var.getContext().getDrawable(((kb4) arrayList.get(i)).b));
                    lb4Var.a.setText(((kb4) arrayList.get(i)).c);
                    lb4Var.b.setText(((kb4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((wk4) ue9Var).v.setData((vk4) ((xk4) this.d).f3.get(i));
                return;
            case 4:
                oa7 oa7Var = (oa7) this.d;
                ((na7) ue9Var.a).a((TLObject) oa7Var.c.get(i), ((Integer) oa7Var.b.get(i)).intValue(), false);
                return;
            case 5:
                iw7 iw7Var = (iw7) this.d;
                hvb hvbVar = iw7Var.f;
                int i3 = ue9Var.f;
                View view = ue9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            c43 c43Var = (c43) view;
                            Drawable drawable = c43Var.getContext().getResources().getDrawable(2131232583);
                            Drawable drawable2 = c43Var.getContext().getResources().getDrawable(2131232584);
                            int i4 = lvb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            jwb.x(c43Var, drawable, i4, hvbVar, mode);
                            jwb.x(c43Var, drawable2, lvb.k7, hvbVar, mode);
                            qo2 qo2Var = new qo2(drawable, drawable2);
                            c43Var.a.l(ag6.M0(2131743399, null), false);
                            c43Var.b.setImageDrawable(qo2Var);
                            c43Var.c = false;
                            return;
                        }
                        return;
                    }
                    pj5 pj5Var = (pj5) view;
                    if (i == 0) {
                        pj5Var.setText(ag6.M0(2131743805, null));
                        return;
                    } else if (i == iw7Var.y) {
                        pj5Var.setText(ag6.M0(2131743883, null));
                        return;
                    } else {
                        return;
                    }
                }
                hw7 hw7Var = (hw7) view;
                int i5 = iw7Var.E;
                if (i >= i5 && i < iw7Var.F) {
                    gw7Var = (gw7) iw7Var.b.get(i - i5);
                }
                int i6 = iw7Var.n;
                if (i >= i6 && i < iw7Var.r) {
                    gw7Var = (gw7) iw7Var.a.get(i - i6);
                }
                if (gw7Var != null) {
                    if (hw7Var.e == gw7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (gw7Var == iw7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (iw7Var.J.get(gw7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    hw7Var.e = gw7Var;
                    hw7Var.a.setText(gw7Var.f);
                    if (i == iw7Var.F - 1) {
                        z8 = false;
                    }
                    hw7Var.d = z8;
                    hw7Var.b.a(z2, z);
                    hw7Var.c.a(z3, z);
                    return;
                }
                return;
            case 6:
                View view2 = ue9Var.a;
                zr8 zr8Var = (zr8) this.d;
                int i7 = zr8Var.a2;
                if (i >= i7 && i < zr8Var.b2) {
                    nr8 nr8Var = (nr8) view2;
                    is8 is8Var = (is8) zr8Var.O1.get(i - i7);
                    if (i == zr8Var.b2 - 1) {
                        z8 = false;
                    }
                    nr8Var.a(is8Var, z8);
                    return;
                } else if (i >= zr8Var.Y1 && i < zr8Var.Z1) {
                    zr8Var.W0(view2);
                    return;
                } else {
                    return;
                }
            case 7:
                int i8 = ue9Var.f;
                if (i8 == 0) {
                    pj5 pj5Var2 = (pj5) ue9Var.a;
                    if (i == 0) {
                        M03 = ag6.M0(2131745659, null);
                    } else {
                        M03 = ag6.M0(2131745663, null);
                    }
                    pj5Var2.setText(M03);
                    return;
                }
                View view3 = ue9Var.a;
                if (i8 == 1) {
                    String M06 = ag6.M0(2131745662, null);
                    gn0 gn0Var = aqd.h;
                    gn0Var.a();
                    ((hsb) view3).f(M06, gn0Var.d, false);
                    return;
                } else if (i8 == 2) {
                    bub bubVar = (bub) view3;
                    if (i == 1) {
                        bubVar.c(ag6.M0(2131745657, null), io9.k(new StringBuilder(), ((wv9) aqd.d.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = ag6.M0(2131745667, null);
                        sv9 sv9Var = (sv9) aqd.e.a();
                        if (sv9Var == sv9.a) {
                            M02 = ag6.M0(2131745666, null);
                        } else if (sv9Var == sv9.b) {
                            M02 = ag6.M0(2131745664, null);
                        } else {
                            M02 = ag6.M0(2131745665, null);
                        }
                        bubVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        bubVar.c(ag6.M0(2131745660, null), io9.k(new StringBuilder(), ((tv9) aqd.f.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        bubVar.c(ag6.M0(2131745668, null), bw9.b0(aqd.g.a()), false, false);
                        return;
                    }
                } else {
                    tsb tsbVar = (tsb) view3;
                    if (i == 5) {
                        M0 = ag6.M0(2131745658, null);
                    } else {
                        M0 = ag6.M0(2131745661, null);
                    }
                    tsbVar.setText(M0);
                    return;
                }
            case 8:
                r2a r2aVar = (r2a) this.d;
                wj4 wj4Var = r2aVar.K;
                int i9 = ue9Var.f;
                View view4 = ue9Var.a;
                if (i9 == 0) {
                    q95 q95Var = (q95) view4;
                    if (i == r2aVar.s) {
                        String M08 = ag6.M0(2131751301, null);
                        boolean equals = q95Var.getText().equals(M08);
                        boolean z9 = r2aVar.I;
                        if (equals) {
                            if (z9) {
                                M05 = ag6.M0(2131747107, null);
                            } else {
                                M05 = ag6.M0(2131745724, null);
                            }
                            boolean z10 = r2aVar.I;
                            aj ajVar = q95Var.b;
                            ajVar.c(M05, true, z10);
                            ajVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = ag6.M0(2131747107, null);
                        } else {
                            M04 = ag6.M0(2131745724, null);
                        }
                        q95Var.b(M08, M04, new q2a(this));
                        return;
                    } else if (i == r2aVar.y) {
                        q95Var.b(ag6.M0(2131746036, null), ag6.M0(2131745167, null), new au8(this, (byte) 16));
                        return;
                    } else {
                        return;
                    }
                }
                e97 E = E(i);
                if (E != null) {
                    if (r2aVar.J.A0() && i >= r2aVar.w && i < r2aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        o2a o2aVar = (o2a) view4;
                        jwb.h(lvb.d6, null, o2aVar);
                        vla vlaVar = o2aVar.a;
                        if (vlaVar.getMessage() == null) {
                            f12 = 0;
                        } else {
                            f12 = vlaVar.getMessage().f1();
                        }
                        vlaVar.c(E, true);
                        int f13 = vlaVar.getMessage().f1();
                        wj4Var.a = e97.B0(vlaVar.getMessage().k);
                        wj4Var.b = f13;
                        boolean f2 = r2aVar.J.f(wj4Var);
                        if (f12 == E.f1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        vlaVar.b(f2, z6);
                        if (f12 != E.f1()) {
                            z8 = false;
                        }
                        if (vlaVar.P != z4) {
                            vlaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                vlaVar.Q = f;
                            }
                            vlaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        qla qlaVar = (qla) view4;
                        if (qlaVar.getMessage() == null) {
                            f1 = 0;
                        } else {
                            f1 = qlaVar.getMessage().f1();
                        }
                        qlaVar.f(E, true);
                        int f14 = qlaVar.getMessage().f1();
                        wj4Var.a = e97.B0(qlaVar.getMessage().k);
                        wj4Var.b = f14;
                        boolean f3 = r2aVar.J.f(wj4Var);
                        if (f1 == E.f1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        qlaVar.e(f3, z5);
                        if (f1 != E.f1()) {
                            z8 = false;
                        }
                        if (qlaVar.e0 != z4) {
                            qlaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                qlaVar.f0 = f;
                            }
                            qlaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = ue9Var.a;
                g3a g3aVar = (g3a) this.d;
                ArrayList arrayList2 = g3aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    d3a d3aVar = (d3a) arrayList2.get(i);
                    f3a f3aVar = (f3a) view5;
                    nb9 nb9Var = f3aVar.d;
                    if (nb9Var != null && nb9Var.equals(d3aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = d3aVar.a.g();
                        tL_reactionCount.count = d3aVar.b;
                        g3a g3aVar2 = f3aVar.s;
                        e3a e3aVar2 = new e3a(f3aVar, g3aVar2.a, f3aVar, tL_reactionCount, g3aVar2.c);
                        f3aVar.a = e3aVar2;
                        e3aVar2.E.d(pl.M(29.0f), pl.M(100.0f));
                        e3aVar = f3aVar.a;
                        e3aVar.p = true;
                        e3aVar.R = true;
                    } else {
                        e3aVar = f3aVar.a;
                        e3aVar.v = d3aVar.b;
                    }
                    f3aVar.d = d3aVar.a;
                    if (!z7) {
                        e3aVar.e = e3aVar.z;
                    }
                    e3aVar.z = pl.M(44.33f);
                    f3aVar.a.t = !TextUtils.isEmpty(d3aVar.c);
                    e3a e3aVar3 = f3aVar.a;
                    boolean z11 = e3aVar3.t;
                    un unVar = e3aVar3.F;
                    if (z11) {
                        unVar.t(ux3.m(d3aVar.c, unVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (unVar != null) {
                        unVar.t("", !z7, true);
                    }
                    f3aVar.a.getClass();
                    f3aVar.a.E.c(d3aVar.b, !z7);
                    e3a e3aVar4 = f3aVar.a;
                    if (e3aVar4.E != null && (e3aVar4.v > 0 || e3aVar4.t)) {
                        float f4 = e3aVar4.z;
                        int ceil = (int) Math.ceil(a03Var.m);
                        if (f3aVar.a.t) {
                            f = 4.0f;
                        }
                        e3a e3aVar5 = f3aVar.a;
                        e3aVar4.z = (int) (pl.M(f) + ceil + e3aVar5.F.d + f4);
                        e3aVar4 = e3aVar5;
                    }
                    if (z7) {
                        e3aVar4.e = e3aVar4.z;
                    }
                    e3aVar4.A = pl.M(28.0f);
                    e3a e3aVar6 = f3aVar.a;
                    e3aVar6.o = f3aVar.e;
                    if (f3aVar.r) {
                        e3aVar6.a();
                    }
                    if (!z7) {
                        f3aVar.requestLayout();
                    }
                    f3a f3aVar2 = (f3a) view5;
                    if (d3aVar.a.h != g3aVar.h) {
                        z8 = false;
                    }
                    f3aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((d2b) this.d).J2;
                ny0 ny0Var = (ny0) ue9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (ny0Var.a != i10) {
                    ny0Var.a = i10;
                    ny0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                x7c x7cVar = (x7c) ue9Var.a;
                w7c w7cVar = (w7c) ((z7c) this.d).U.get(i);
                z7c z7cVar = x7cVar.s;
                bf0 bf0Var = x7cVar.a;
                w7c w7cVar2 = x7cVar.e;
                if (w7cVar2 == null || w7cVar2.a != w7cVar.a || !Objects.equals(w7cVar2.b, w7cVar.b)) {
                    z8 = false;
                }
                if (z7cVar.a0 >= 1.0f && z7cVar.k0 == null) {
                    x7cVar.setScaleX(1.0f);
                    x7cVar.setScaleY(1.0f);
                    x7cVar.setAlpha(1.0f);
                }
                x7cVar.e = w7cVar;
                if (!z8) {
                    bf0Var.setAnimatedEmojiDrawable(null);
                    x7cVar.h = null;
                    x7cVar.n = 0;
                    if (w7cVar.a != 0) {
                        x7cVar.f = null;
                        bf0Var.setVisibility(0);
                        em emVar = new em(3, z7cVar.a, w7cVar.a);
                        x7cVar.h = emVar;
                        bf0Var.setAnimatedEmojiDrawable(emVar);
                    } else {
                        if (w7cVar.b.booleanValue()) {
                            i2 = 2131743587;
                        } else {
                            i2 = 2131743586;
                        }
                        x7cVar.f = ag6.M0(i2, null);
                        bf0Var.setVisibility(8);
                    }
                    x7cVar.setContentDescription(x7cVar.f);
                }
                x7cVar.a(z8);
                x7cVar.requestLayout();
                x7cVar.invalidate();
                return;
            default:
                ((c4d) ue9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        pj5 pj5Var;
        int intValue;
        int i8;
        yr8 yr8Var;
        bub bubVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new ue9(((oy0) obj).O1);
            case 1:
                bh3 bh3Var = (bh3) obj;
                if (i == 0) {
                    linearLayout = bh3Var.U1;
                } else if (i == 2) {
                    View view2 = bh3Var.V1;
                    ge9 ge9Var = new ge9(-1, -2);
                    int i11 = bh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) ge9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) ge9Var).rightMargin = i11;
                    view2.setLayoutParams(ge9Var);
                    linearLayout = view2;
                } else {
                    tsb tsbVar = new tsb(viewGroup.getContext());
                    tsbVar.setFixedSize(12);
                    int i12 = lvb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(lvb.w0(null, i12, false));
                    jwb.x(tsbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    qo2 qo2Var = new qo2(colorDrawable, lvb.W0(viewGroup.getContext(), 2131231236, lvb.b7));
                    qo2Var.x = true;
                    tsbVar.setBackgroundDrawable(qo2Var);
                    linearLayout = tsbVar;
                }
                return new ue9(linearLayout);
            case 2:
                mb4 mb4Var = (mb4) obj;
                hvb hvbVar = mb4Var.a;
                if (i == 0) {
                    view = new jb4(mb4Var, mb4Var.getContext());
                } else if (i == 2) {
                    view = new cn4(mb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = mb4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, j0f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(pl.o());
                    jwb.X(textView, lvb.G6, hvbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, j0f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    jwb.X(textView2, lvb.y6, hvbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, j0f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return wx6.h(view, view, -1, -2);
            case 3:
                uk4 uk4Var = new uk4(viewGroup.getContext(), ((xk4) obj).o2);
                ?? ue9Var = new ue9(uk4Var);
                ue9Var.v = uk4Var;
                uk4Var.setLayoutParams(new ge9(-2, pl.M(30.0f)));
                return ue9Var;
            case 4:
                na7 na7Var = new na7(viewGroup.getContext());
                na7Var.setLayoutParams(new ge9(-1, pl.M(50.0f)));
                return new ue9(na7Var);
            case 5:
                hvb hvbVar2 = ((iw7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            pj5 pj5Var2 = new pj5(context2, hvbVar2);
                            jwb.h(lvb.d6, hvbVar2, pj5Var2);
                            pj5Var = pj5Var2;
                        } else {
                            pj5Var = new mja(context2, (io9) null);
                        }
                    } else {
                        c43 c43Var = new c43(70, hvbVar2, context2);
                        c43Var.d = (byte) 61;
                        jwb.h(lvb.d6, hvbVar2, c43Var);
                        pj5Var = c43Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(pl.M(20.0f));
                    jwb.O(radioButton, lvb.g7, lvb.h7, hvbVar2);
                    boolean z = ag6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    int i14 = i2 | 16;
                    if (z) {
                        i3 = 0;
                    } else {
                        i3 = 20;
                    }
                    float f = i3;
                    if (!z) {
                        i9 = 0;
                    }
                    frameLayout3.addView(radioButton, j0f.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    di2 di2Var = new di2(24, hvbVar2, context2);
                    frameLayout3.c = di2Var;
                    int i15 = lvb.d6;
                    di2Var.b(-1, i15, lvb.k7);
                    di2Var.setDrawUnchecked(false);
                    di2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = ag6.a0;
                    if (z2) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    int i16 = i4 | 16;
                    int i17 = 18;
                    if (z2) {
                        i5 = 0;
                    } else {
                        i5 = 18;
                    }
                    float f2 = i5;
                    if (!z2) {
                        i17 = 0;
                    }
                    frameLayout3.addView(di2Var, j0f.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    di2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    jwb.X(textView3, lvb.G6, hvbVar2);
                    xq8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (ag6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = ag6.a0;
                    if (z3) {
                        i10 = 5;
                    }
                    int i18 = i10 | 16;
                    if (z3) {
                        i7 = 23;
                    } else {
                        i7 = 61;
                    }
                    float f3 = i7;
                    if (!z3) {
                        i13 = 23;
                    }
                    frameLayout3.addView(textView3, j0f.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    jwb.h(i15, hvbVar2, frameLayout3);
                    pj5Var = frameLayout3;
                }
                return wx6.h(pj5Var, pj5Var, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                zr8 zr8Var = (zr8) obj;
                View X0 = zr8Var.X0(context3, i);
                if (X0 != null) {
                    return wx6.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    yr8Var = new yr8(this, context3, zr8Var.H0);
                                } else {
                                    ssb ssbVar = new ssb(context3, zr8Var.H0);
                                    ssbVar.setBackground(true);
                                    String M0 = ag6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = lvb.Xc;
                                    ssbVar.setText(pl.I2(pl.P2(M0, i19, 0, new Runnable(this) {
                                        public final my0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            my0 my0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    l11.u(((zr8) my0Var.d).k2.getParentActivity(), ag6.M0(2131743790, null));
                                                    return;
                                                default:
                                                    l11.u(((zr8) my0Var.d).k2.getParentActivity(), ag6.M0(2131746457, null));
                                                    return;
                                            }
                                        }
                                    }, null), pl.P2(ag6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final my0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            my0 my0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    l11.u(((zr8) my0Var.d).k2.getParentActivity(), ag6.M0(2131743790, null));
                                                    return;
                                                default:
                                                    l11.u(((zr8) my0Var.d).k2.getParentActivity(), ag6.M0(2131746457, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    yr8Var = ssbVar;
                                }
                            } else {
                                yr8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            yr8Var = new h82(context3, (byte) 20);
                        }
                    } else {
                        int i20 = lvb.a7;
                        mja mjaVar = new mja(context3, lvb.v0(i20, zr8Var.H0), 0);
                        jwb.h(i20, zr8Var.H0, mjaVar);
                        yr8Var = mjaVar;
                    }
                } else {
                    zvb zvbVar = new zvb((byte) 10, context3, this);
                    zr8Var.j2 = zvbVar;
                    zvbVar.setOrientation(1);
                    View view3 = zr8Var.s2;
                    if (view3 == null) {
                        zr8Var.i2 = new ib4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = lvb.Dk;
                        canvas.drawColor(mo2.f(0.5f, lvb.v0(i21, zr8Var.H0), lvb.v0(lvb.h5, zr8Var.H0)));
                        zr8Var.i2.setBackgroundBitmap(createBitmap);
                        zv4 zv4Var = zr8Var.i2.b;
                        zv4Var.z = i21;
                        zv4Var.A = lvb.Ck;
                        zv4Var.b();
                        zvbVar.addView(zr8Var.i2, j0f.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) zr8Var.s2.getParent()).removeView(zr8Var.s2);
                        }
                        zr8Var.U0(zvbVar);
                    }
                    if (zr8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        zr8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = zr8Var.l2;
                        if (num == null) {
                            intValue = lvb.v0(lvb.v6, zr8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        zr8Var.F2 = new ya6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            zr8Var.F2[i22] = new a31(context3, zr8Var.H0, (byte) 5);
                            ya6 ya6Var = zr8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            ya6Var.setVisibility(i8);
                            zr8Var.F2[i22].setTextSize(1, 16.0f);
                            zr8Var.F2[i22].setTypeface(pl.o());
                            zr8Var.F2[i22].setGravity(1);
                            jwb.X(zr8Var.F2[i22], lvb.G6, zr8Var.H0);
                            jwb.G(zr8Var.F2[i22], lvb.J6, zr8Var.H0);
                            zr8Var.E2.addView(zr8Var.F2[i22], j0f.c(-2.0f, -1));
                        }
                    }
                    if (zr8Var.E2.getParent() != null) {
                        ((ViewGroup) zr8Var.E2.getParent()).removeView(zr8Var.E2);
                    }
                    zvbVar.addView(zr8Var.E2, j0f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (zr8Var.G2 == null) {
                        ya6 ya6Var2 = new ya6(zr8Var.getContext(), zr8Var.H0);
                        zr8Var.G2 = ya6Var2;
                        ya6Var2.setTextSize(1, 14.0f);
                        zr8Var.G2.setGravity(1);
                        jwb.X(zr8Var.G2, lvb.G6, zr8Var.H0);
                        jwb.G(zr8Var.G2, lvb.J6, zr8Var.H0);
                    }
                    if (zr8Var.G2.getParent() != null) {
                        ((ViewGroup) zr8Var.G2.getParent()).removeView(zr8Var.G2);
                    }
                    zvbVar.addView(zr8Var.G2, j0f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    zr8Var.Z0(false);
                    zr8Var.h2 = new vb(context3, (byte) 5);
                    k66 k66Var = new k66((byte) 14, context3, this);
                    k66Var.setClipChildren(false);
                    k66Var.addView(zr8Var.h2);
                    k66Var.addView(zvbVar);
                    ib4 ib4Var = zr8Var.i2;
                    yr8Var = k66Var;
                    if (ib4Var != null) {
                        ib4Var.setStarParticlesView(zr8Var.h2);
                        yr8Var = k66Var;
                    }
                }
                yr8Var.setLayoutParams(new ge9(-1, -2));
                zr8Var.T0(i, yr8Var);
                return new ue9(yr8Var);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    bubVar = new pj5(context4);
                } else if (i == 1) {
                    bubVar = new hsb(context4);
                } else if (i == 2) {
                    bub bubVar2 = new bub(context4);
                    bubVar2.setCanDisable(true);
                    bubVar = bubVar2;
                } else {
                    bubVar = new tsb(context4);
                }
                bubVar.setLayoutParams(new ge9(-1, -2));
                return new ue9(bubVar);
            case 8:
                if (i == 0) {
                    frameLayout = new q95(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    vla vlaVar = new vla(2, null, context5);
                    frameLayout5.a = vlaVar;
                    vlaVar.r.setVisibility(8);
                    frameLayout5.addView(vlaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new qla(viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new ge9(-1, -2));
                return new ue9(frameLayout);
            case 9:
                g3a g3aVar = (g3a) obj;
                return new ue9(new f3a(g3aVar, g3aVar.getContext()));
            case 10:
                ?? view4 = new View(((d2b) obj).getContext());
                view4.a = 0;
                return new ue9(view4);
            case 11:
                x7c x7cVar = new x7c((z7c) obj, viewGroup.getContext());
                x7cVar.setLayoutParams(new ge9(-2, -1));
                return new ue9(x7cVar);
            default:
                h4d h4dVar = (h4d) obj;
                return new ue9(new c4d(h4dVar.F, h4dVar.c));
        }
    }

    @Override
    public final void y(ue9 ue9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                g3a g3aVar = (g3a) this.d;
                ArrayList arrayList = g3aVar.r;
                int b = ue9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    f3a f3aVar = (f3a) ue9Var.a;
                    if (((d3a) arrayList.get(b)).a.h == g3aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f3aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public my0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(ue9 ue9Var, int i) {
    }

    private final void G(ue9 ue9Var, int i) {
    }
}
