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
public final class ox0 extends qa9 {
    public final byte c;
    public final Object d;

    public ox0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = ub9Var.f;
                if (i != 0 && i != 2) {
                    return false;
                }
                return true;
            case 6:
                if (ub9Var.f != 1) {
                    return false;
                }
                return true;
            case 7:
                int b = ub9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
            case 8:
                int i2 = ub9Var.f;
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

    public final a77 E(int i) {
        rz9 rz9Var = (rz9) this.d;
        int i2 = rz9Var.w;
        if (i >= i2 && i < rz9Var.x) {
            return (a77) rz9Var.e.get(i - i2);
        }
        int i3 = rz9Var.E;
        if (i >= i3 && i < rz9Var.F) {
            return (a77) rz9Var.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((sya) this.d).N2;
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
                if (((pf3) obj).b2.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((x94) obj).d.size();
            case 3:
                return ((vi4) obj).f3.size();
            case 4:
                return ((j87) obj).c.size();
            case 5:
                return ((dt7) obj).h;
            case 6:
                return ((wo8) obj).a2;
            case 7:
                return 6;
            case 8:
                return ((rz9) obj).r;
            case 9:
                return ((g0a) obj).r.size();
            case 10:
                return ((sya) obj).N2.length;
            case 11:
                return ((l4c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        bt7 bt7Var;
        switch (this.c) {
            case 5:
                dt7 dt7Var = (dt7) this.d;
                int i2 = dt7Var.E;
                if (i >= i2 && i < dt7Var.F) {
                    bt7Var = (bt7) dt7Var.b.get(i - i2);
                } else {
                    int i3 = dt7Var.n;
                    if (i >= i3 && i < dt7Var.r) {
                        bt7Var = (bt7) dt7Var.a.get(i - i3);
                    } else {
                        bt7Var = null;
                    }
                }
                if (bt7Var != null) {
                    return bt7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == dt7Var.y) {
                    return 2L;
                }
                if (i == dt7Var.s) {
                    return 3L;
                }
                if (i == dt7Var.w) {
                    return 4L;
                }
                if (i == dt7Var.x) {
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
                return ((v94) ((x94) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                dt7 dt7Var = (dt7) obj;
                if (i < dt7Var.E || i >= dt7Var.F) {
                    if (i == 0 || i == dt7Var.y) {
                        return 1;
                    }
                    if (i == dt7Var.s) {
                        return 2;
                    }
                    if (i == dt7Var.w || i == dt7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                wo8 wo8Var = (wo8) obj;
                if (i != wo8Var.b2) {
                    if (i >= wo8Var.c2 && i < wo8Var.d2) {
                        return wo8Var.b1();
                    }
                    if (i >= wo8Var.e2 && i < wo8Var.f2) {
                        return 1;
                    }
                    if (i == wo8Var.g2) {
                        return 2;
                    }
                    if (i == wo8Var.h2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == wo8Var.i2) {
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
                rz9 rz9Var = (rz9) obj;
                if (i == rz9Var.s || i == rz9Var.y) {
                    return 0;
                }
                a77 E = E(i);
                if (E != null && E.I3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String M0;
        String M02;
        String M03;
        boolean z4;
        int e1;
        boolean z5;
        int e12;
        boolean z6;
        String M04;
        String M05;
        boolean z7;
        e0a e0aVar;
        oy2 oy2Var;
        int i2;
        float f = 0.0f;
        bt7 bt7Var = null;
        boolean z8 = true;
        switch (this.c) {
            case 0:
            case 1:
                return;
            case 2:
                x94 x94Var = (x94) this.d;
                ArrayList arrayList = x94Var.d;
                if (((v94) arrayList.get(i)).a == 1) {
                    w94 w94Var = (w94) ub9Var.a;
                    w94Var.c.setColorFilter(new PorterDuffColorFilter(x94Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    w94Var.c.setImageDrawable(x94Var.getContext().getDrawable(((v94) arrayList.get(i)).b));
                    w94Var.a.setText(((v94) arrayList.get(i)).c);
                    w94Var.b.setText(((v94) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((ui4) ub9Var).v.setData((ti4) ((vi4) this.d).f3.get(i));
                return;
            case 4:
                j87 j87Var = (j87) this.d;
                ((i87) ub9Var.a).a((TLObject) j87Var.c.get(i), ((Integer) j87Var.b.get(i)).intValue(), false);
                return;
            case 5:
                dt7 dt7Var = (dt7) this.d;
                trb trbVar = dt7Var.f;
                int i3 = ub9Var.f;
                View view = ub9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            p23 p23Var = (p23) view;
                            Drawable drawable = p23Var.getContext().getResources().getDrawable(2131232578);
                            Drawable drawable2 = p23Var.getContext().getResources().getDrawable(2131232579);
                            int i4 = xrb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            vsb.x(p23Var, drawable, i4, trbVar, mode);
                            vsb.x(p23Var, drawable2, xrb.k7, trbVar, mode);
                            jn2 jn2Var = new jn2(drawable, drawable2);
                            p23Var.a.l(xd6.M0(2131743450, null), false);
                            p23Var.b.setImageDrawable(jn2Var);
                            p23Var.c = false;
                            return;
                        }
                        return;
                    }
                    oh5 oh5Var = (oh5) view;
                    if (i == 0) {
                        oh5Var.setText(xd6.M0(2131743856, null));
                        return;
                    } else if (i == dt7Var.y) {
                        oh5Var.setText(xd6.M0(2131743934, null));
                        return;
                    } else {
                        return;
                    }
                }
                ct7 ct7Var = (ct7) view;
                int i5 = dt7Var.E;
                if (i >= i5 && i < dt7Var.F) {
                    bt7Var = (bt7) dt7Var.b.get(i - i5);
                }
                int i6 = dt7Var.n;
                if (i >= i6 && i < dt7Var.r) {
                    bt7Var = (bt7) dt7Var.a.get(i - i6);
                }
                if (bt7Var != null) {
                    if (ct7Var.e == bt7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (bt7Var == dt7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (dt7Var.J.get(bt7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ct7Var.e = bt7Var;
                    ct7Var.a.setText(bt7Var.f);
                    if (i == dt7Var.F - 1) {
                        z8 = false;
                    }
                    ct7Var.d = z8;
                    ct7Var.b.a(z2, z);
                    ct7Var.c.a(z3, z);
                    return;
                }
                return;
            case 6:
                View view2 = ub9Var.a;
                wo8 wo8Var = (wo8) this.d;
                int i7 = wo8Var.e2;
                if (i >= i7 && i < wo8Var.f2) {
                    jo8 jo8Var = (jo8) view2;
                    fp8 fp8Var = (fp8) wo8Var.S1.get(i - i7);
                    if (i == wo8Var.f2 - 1) {
                        z8 = false;
                    }
                    jo8Var.a(fp8Var, z8);
                    return;
                } else if (i >= wo8Var.c2 && i < wo8Var.d2) {
                    wo8Var.c1(view2);
                    return;
                } else {
                    return;
                }
            case 7:
                int i8 = ub9Var.f;
                if (i8 == 0) {
                    oh5 oh5Var2 = (oh5) ub9Var.a;
                    if (i == 0) {
                        M03 = xd6.M0(2131745707, null);
                    } else {
                        M03 = xd6.M0(2131745711, null);
                    }
                    oh5Var2.setText(M03);
                    return;
                }
                View view3 = ub9Var.a;
                if (i8 == 1) {
                    String M06 = xd6.M0(2131745710, null);
                    im0 im0Var = gmd.h;
                    im0Var.a();
                    ((tob) view3).f(M06, im0Var.e, false);
                    return;
                } else if (i8 == 2) {
                    oqb oqbVar = (oqb) view3;
                    if (i == 1) {
                        oqbVar.c(xd6.M0(2131745705, null), jl9.k(new StringBuilder(), ((ys9) gmd.d.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = xd6.M0(2131745715, null);
                        us9 us9Var = (us9) gmd.e.a();
                        if (us9Var == us9.a) {
                            M02 = xd6.M0(2131745714, null);
                        } else if (us9Var == us9.b) {
                            M02 = xd6.M0(2131745712, null);
                        } else {
                            M02 = xd6.M0(2131745713, null);
                        }
                        oqbVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        oqbVar.c(xd6.M0(2131745708, null), jl9.k(new StringBuilder(), ((vs9) gmd.f.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        oqbVar.c(xd6.M0(2131745716, null), bt9.a0(gmd.g.a()), false, false);
                        return;
                    }
                } else {
                    fpb fpbVar = (fpb) view3;
                    if (i == 5) {
                        M0 = xd6.M0(2131745706, null);
                    } else {
                        M0 = xd6.M0(2131745709, null);
                    }
                    fpbVar.setText(M0);
                    return;
                }
            case 8:
                rz9 rz9Var = (rz9) this.d;
                th4 th4Var = rz9Var.K;
                int i9 = ub9Var.f;
                View view4 = ub9Var.a;
                if (i9 == 0) {
                    p75 p75Var = (p75) view4;
                    if (i == rz9Var.s) {
                        String M08 = xd6.M0(2131751301, null);
                        boolean equals = p75Var.getText().equals(M08);
                        boolean z9 = rz9Var.I;
                        if (equals) {
                            if (z9) {
                                M05 = xd6.M0(2131747152, null);
                            } else {
                                M05 = xd6.M0(2131745772, null);
                            }
                            boolean z10 = rz9Var.I;
                            si siVar = p75Var.b;
                            siVar.c(M05, true, z10);
                            siVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = xd6.M0(2131747152, null);
                        } else {
                            M04 = xd6.M0(2131745772, null);
                        }
                        p75Var.b(M08, M04, new qz9(this));
                        return;
                    } else if (i == rz9Var.y) {
                        p75Var.b(xd6.M0(2131746081, null), xd6.M0(2131745215, null), new cr8(this, (byte) 15));
                        return;
                    } else {
                        return;
                    }
                }
                a77 E = E(i);
                if (E != null) {
                    if (rz9Var.J.u() && i >= rz9Var.w && i < rz9Var.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        oz9 oz9Var = (oz9) view4;
                        vsb.h(xrb.d6, null, oz9Var);
                        sia siaVar = oz9Var.a;
                        if (siaVar.getMessage() == null) {
                            e12 = 0;
                        } else {
                            e12 = siaVar.getMessage().e1();
                        }
                        siaVar.c(E, true);
                        int e13 = siaVar.getMessage().e1();
                        th4Var.a = a77.B0(siaVar.getMessage().k);
                        th4Var.b = e13;
                        boolean d = rz9Var.J.d(th4Var);
                        if (e12 == E.e1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        siaVar.b(d, z6);
                        if (e12 != E.e1()) {
                            z8 = false;
                        }
                        if (siaVar.P != z4) {
                            siaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                siaVar.Q = f;
                            }
                            siaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        oia oiaVar = (oia) view4;
                        if (oiaVar.getMessage() == null) {
                            e1 = 0;
                        } else {
                            e1 = oiaVar.getMessage().e1();
                        }
                        oiaVar.f(E, true);
                        int e14 = oiaVar.getMessage().e1();
                        th4Var.a = a77.B0(oiaVar.getMessage().k);
                        th4Var.b = e14;
                        boolean d2 = rz9Var.J.d(th4Var);
                        if (e1 == E.e1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        oiaVar.e(d2, z5);
                        if (e1 != E.e1()) {
                            z8 = false;
                        }
                        if (oiaVar.e0 != z4) {
                            oiaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                oiaVar.f0 = f;
                            }
                            oiaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = ub9Var.a;
                g0a g0aVar = (g0a) this.d;
                ArrayList arrayList2 = g0aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    d0a d0aVar = (d0a) arrayList2.get(i);
                    f0a f0aVar = (f0a) view5;
                    k89 k89Var = f0aVar.d;
                    if (k89Var != null && k89Var.equals(d0aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = d0aVar.a.g();
                        tL_reactionCount.count = d0aVar.b;
                        g0a g0aVar2 = f0aVar.s;
                        e0a e0aVar2 = new e0a(f0aVar, g0aVar2.a, f0aVar, tL_reactionCount, g0aVar2.c);
                        f0aVar.a = e0aVar2;
                        e0aVar2.E.d(hl.M(29.0f), hl.M(100.0f));
                        e0aVar = f0aVar.a;
                        e0aVar.p = true;
                        e0aVar.R = true;
                    } else {
                        e0aVar = f0aVar.a;
                        e0aVar.v = d0aVar.b;
                    }
                    f0aVar.d = d0aVar.a;
                    if (!z7) {
                        e0aVar.e = e0aVar.z;
                    }
                    e0aVar.z = hl.M(44.33f);
                    f0aVar.a.t = !TextUtils.isEmpty(d0aVar.c);
                    e0a e0aVar3 = f0aVar.a;
                    boolean z11 = e0aVar3.t;
                    hn hnVar = e0aVar3.F;
                    if (z11) {
                        hnVar.t(bw3.m(d0aVar.c, hnVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (hnVar != null) {
                        hnVar.t("", !z7, true);
                    }
                    f0aVar.a.getClass();
                    f0aVar.a.E.c(d0aVar.b, !z7);
                    e0a e0aVar4 = f0aVar.a;
                    if (e0aVar4.E != null && (e0aVar4.v > 0 || e0aVar4.t)) {
                        float f2 = e0aVar4.z;
                        int ceil = (int) Math.ceil(oy2Var.m);
                        if (f0aVar.a.t) {
                            f = 4.0f;
                        }
                        e0a e0aVar5 = f0aVar.a;
                        e0aVar4.z = (int) (hl.M(f) + ceil + e0aVar5.F.d + f2);
                        e0aVar4 = e0aVar5;
                    }
                    if (z7) {
                        e0aVar4.e = e0aVar4.z;
                    }
                    e0aVar4.A = hl.M(28.0f);
                    e0a e0aVar6 = f0aVar.a;
                    e0aVar6.o = f0aVar.e;
                    if (f0aVar.r) {
                        e0aVar6.a();
                    }
                    if (!z7) {
                        f0aVar.requestLayout();
                    }
                    f0a f0aVar2 = (f0a) view5;
                    if (d0aVar.a.h != g0aVar.h) {
                        z8 = false;
                    }
                    f0aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((sya) this.d).N2;
                px0 px0Var = (px0) ub9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (px0Var.a != i10) {
                    px0Var.a = i10;
                    px0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                j4c j4cVar = (j4c) ub9Var.a;
                i4c i4cVar = (i4c) ((l4c) this.d).U.get(i);
                l4c l4cVar = j4cVar.s;
                de0 de0Var = j4cVar.a;
                i4c i4cVar2 = j4cVar.e;
                if (i4cVar2 == null || i4cVar2.a != i4cVar.a || !Objects.equals(i4cVar2.b, i4cVar.b)) {
                    z8 = false;
                }
                if (l4cVar.a0 >= 1.0f && l4cVar.k0 == null) {
                    j4cVar.setScaleX(1.0f);
                    j4cVar.setScaleY(1.0f);
                    j4cVar.setAlpha(1.0f);
                }
                j4cVar.e = i4cVar;
                if (!z8) {
                    de0Var.setAnimatedEmojiDrawable(null);
                    j4cVar.h = null;
                    j4cVar.n = 0;
                    if (i4cVar.a != 0) {
                        j4cVar.f = null;
                        de0Var.setVisibility(0);
                        wl wlVar = new wl(3, l4cVar.a, i4cVar.a);
                        j4cVar.h = wlVar;
                        de0Var.setAnimatedEmojiDrawable(wlVar);
                    } else {
                        if (i4cVar.b.booleanValue()) {
                            i2 = 2131743638;
                        } else {
                            i2 = 2131743637;
                        }
                        j4cVar.f = xd6.M0(i2, null);
                        de0Var.setVisibility(8);
                    }
                    j4cVar.setContentDescription(j4cVar.f);
                }
                j4cVar.a(z8);
                j4cVar.requestLayout();
                j4cVar.invalidate();
                return;
            default:
                ((k0d) ub9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        oh5 oh5Var;
        int intValue;
        int i8;
        vo8 vo8Var;
        oqb oqbVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new ub9(((qx0) obj).S1);
            case 1:
                pf3 pf3Var = (pf3) obj;
                if (i == 0) {
                    linearLayout = pf3Var.Y1;
                } else if (i == 2) {
                    View view2 = pf3Var.Z1;
                    gb9 gb9Var = new gb9(-1, -2);
                    int i11 = pf3Var.u0;
                    ((ViewGroup.MarginLayoutParams) gb9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) gb9Var).rightMargin = i11;
                    view2.setLayoutParams(gb9Var);
                    linearLayout = view2;
                } else {
                    fpb fpbVar = new fpb(viewGroup.getContext());
                    fpbVar.setFixedSize(12);
                    int i12 = xrb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(xrb.w0(null, i12, false));
                    vsb.x(fpbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    jn2 jn2Var = new jn2(colorDrawable, xrb.W0(viewGroup.getContext(), 2131231236, xrb.b7));
                    jn2Var.x = true;
                    fpbVar.setBackgroundDrawable(jn2Var);
                    linearLayout = fpbVar;
                }
                return new ub9(linearLayout);
            case 2:
                x94 x94Var = (x94) obj;
                trb trbVar = x94Var.a;
                if (i == 0) {
                    view = new u94(x94Var, x94Var.getContext());
                } else if (i == 2) {
                    view = new bl4(x94Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = x94Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, rwe.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(hl.o());
                    vsb.X(textView, xrb.G6, trbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, rwe.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    vsb.X(textView2, xrb.y6, trbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, rwe.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return uv6.h(view, view, -1, -2);
            case 3:
                si4 si4Var = new si4(viewGroup.getContext(), ((vi4) obj).o2);
                ?? ub9Var = new ub9(si4Var);
                ub9Var.v = si4Var;
                si4Var.setLayoutParams(new gb9(-2, hl.M(30.0f)));
                return ub9Var;
            case 4:
                i87 i87Var = new i87(viewGroup.getContext());
                i87Var.setLayoutParams(new gb9(-1, hl.M(50.0f)));
                return new ub9(i87Var);
            case 5:
                trb trbVar2 = ((dt7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            oh5 oh5Var2 = new oh5(context2, trbVar2);
                            vsb.h(xrb.d6, trbVar2, oh5Var2);
                            oh5Var = oh5Var2;
                        } else {
                            oh5Var = new kga(context2, (jl9) null);
                        }
                    } else {
                        p23 p23Var = new p23(70, trbVar2, context2);
                        p23Var.d = (byte) 61;
                        vsb.h(xrb.d6, trbVar2, p23Var);
                        oh5Var = p23Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(hl.M(20.0f));
                    vsb.O(radioButton, xrb.g7, xrb.h7, trbVar2);
                    boolean z = xd6.a0;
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
                    frameLayout3.addView(radioButton, rwe.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    yg2 yg2Var = new yg2(24, trbVar2, context2);
                    frameLayout3.c = yg2Var;
                    int i15 = xrb.d6;
                    yg2Var.b(-1, i15, xrb.k7);
                    yg2Var.setDrawUnchecked(false);
                    yg2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = xd6.a0;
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
                    frameLayout3.addView(yg2Var, rwe.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    yg2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    vsb.X(textView3, xrb.G6, trbVar2);
                    tn8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (xd6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = xd6.a0;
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
                    frameLayout3.addView(textView3, rwe.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    vsb.h(i15, trbVar2, frameLayout3);
                    oh5Var = frameLayout3;
                }
                return uv6.h(oh5Var, oh5Var, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                wo8 wo8Var = (wo8) obj;
                View d1 = wo8Var.d1(context3, i);
                if (d1 != null) {
                    return uv6.h(d1, d1, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    vo8Var = new vo8(this, context3, wo8Var.J0);
                                } else {
                                    epb epbVar = new epb(context3, wo8Var.J0);
                                    epbVar.setBackground(true);
                                    String M0 = xd6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = xrb.Xc;
                                    epbVar.setText(hl.H2(hl.O2(M0, i19, 0, new Runnable(this) {
                                        public final ox0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            ox0 ox0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    n01.u(((wo8) ox0Var.d).o2.getParentActivity(), xd6.M0(2131743841, null));
                                                    return;
                                                default:
                                                    n01.u(((wo8) ox0Var.d).o2.getParentActivity(), xd6.M0(2131746502, null));
                                                    return;
                                            }
                                        }
                                    }, null), hl.O2(xd6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final ox0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            ox0 ox0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    n01.u(((wo8) ox0Var.d).o2.getParentActivity(), xd6.M0(2131743841, null));
                                                    return;
                                                default:
                                                    n01.u(((wo8) ox0Var.d).o2.getParentActivity(), xd6.M0(2131746502, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    vo8Var = epbVar;
                                }
                            } else {
                                vo8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            vo8Var = new a72(context3, (byte) 20);
                        }
                    } else {
                        int i20 = xrb.a7;
                        kga kgaVar = new kga(context3, xrb.v0(i20, wo8Var.J0), 0);
                        vsb.h(i20, wo8Var.J0, kgaVar);
                        vo8Var = kgaVar;
                    }
                } else {
                    lsb lsbVar = new lsb((byte) 10, context3, this);
                    wo8Var.n2 = lsbVar;
                    lsbVar.setOrientation(1);
                    View view3 = wo8Var.w2;
                    if (view3 == null) {
                        wo8Var.m2 = new t94(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = xrb.Dk;
                        canvas.drawColor(fn2.f(0.5f, xrb.v0(i21, wo8Var.J0), xrb.v0(xrb.h5, wo8Var.J0)));
                        wo8Var.m2.setBackgroundBitmap(createBitmap);
                        au4 au4Var = wo8Var.m2.b;
                        au4Var.z = i21;
                        au4Var.A = xrb.Ck;
                        au4Var.b();
                        lsbVar.addView(wo8Var.m2, rwe.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) wo8Var.w2.getParent()).removeView(wo8Var.w2);
                        }
                        wo8Var.a1(lsbVar);
                    }
                    if (wo8Var.I2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        wo8Var.I2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = wo8Var.p2;
                        if (num == null) {
                            intValue = xrb.v0(xrb.v6, wo8Var.J0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        wo8Var.J2 = new v86[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            wo8Var.J2[i22] = new c21(context3, wo8Var.J0, (byte) 5);
                            v86 v86Var = wo8Var.J2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            v86Var.setVisibility(i8);
                            wo8Var.J2[i22].setTextSize(1, 16.0f);
                            wo8Var.J2[i22].setTypeface(hl.o());
                            wo8Var.J2[i22].setGravity(1);
                            vsb.X(wo8Var.J2[i22], xrb.G6, wo8Var.J0);
                            vsb.G(wo8Var.J2[i22], xrb.J6, wo8Var.J0);
                            wo8Var.I2.addView(wo8Var.J2[i22], rwe.c(-2.0f, -1));
                        }
                    }
                    if (wo8Var.I2.getParent() != null) {
                        ((ViewGroup) wo8Var.I2.getParent()).removeView(wo8Var.I2);
                    }
                    lsbVar.addView(wo8Var.I2, rwe.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (wo8Var.K2 == null) {
                        v86 v86Var2 = new v86(wo8Var.getContext(), wo8Var.J0);
                        wo8Var.K2 = v86Var2;
                        v86Var2.setTextSize(1, 14.0f);
                        wo8Var.K2.setGravity(1);
                        vsb.X(wo8Var.K2, xrb.G6, wo8Var.J0);
                        vsb.G(wo8Var.K2, xrb.J6, wo8Var.J0);
                    }
                    if (wo8Var.K2.getParent() != null) {
                        ((ViewGroup) wo8Var.K2.getParent()).removeView(wo8Var.K2);
                    }
                    lsbVar.addView(wo8Var.K2, rwe.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    wo8Var.f1(false);
                    wo8Var.l2 = new vb(context3, (byte) 5);
                    i46 i46Var = new i46((byte) 14, context3, this);
                    i46Var.setClipChildren(false);
                    i46Var.addView(wo8Var.l2);
                    i46Var.addView(lsbVar);
                    t94 t94Var = wo8Var.m2;
                    vo8Var = i46Var;
                    if (t94Var != null) {
                        t94Var.setStarParticlesView(wo8Var.l2);
                        vo8Var = i46Var;
                    }
                }
                vo8Var.setLayoutParams(new gb9(-1, -2));
                wo8Var.Z0(i, vo8Var);
                return new ub9(vo8Var);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    oqbVar = new oh5(context4);
                } else if (i == 1) {
                    oqbVar = new tob(context4);
                } else if (i == 2) {
                    oqb oqbVar2 = new oqb(context4);
                    oqbVar2.setCanDisable(true);
                    oqbVar = oqbVar2;
                } else {
                    oqbVar = new fpb(context4);
                }
                oqbVar.setLayoutParams(new gb9(-1, -2));
                return new ub9(oqbVar);
            case 8:
                if (i == 0) {
                    frameLayout = new p75(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    sia siaVar = new sia(2, null, context5);
                    frameLayout5.a = siaVar;
                    siaVar.r.setVisibility(8);
                    frameLayout5.addView(siaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new oia(viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new gb9(-1, -2));
                return new ub9(frameLayout);
            case 9:
                g0a g0aVar = (g0a) obj;
                return new ub9(new f0a(g0aVar, g0aVar.getContext()));
            case 10:
                ?? view4 = new View(((sya) obj).getContext());
                view4.a = 0;
                return new ub9(view4);
            case 11:
                j4c j4cVar = new j4c((l4c) obj, viewGroup.getContext());
                j4cVar.setLayoutParams(new gb9(-2, -1));
                return new ub9(j4cVar);
            default:
                p0d p0dVar = (p0d) obj;
                return new ub9(new k0d(p0dVar.F, p0dVar.c));
        }
    }

    @Override
    public final void y(ub9 ub9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                g0a g0aVar = (g0a) this.d;
                ArrayList arrayList = g0aVar.r;
                int b = ub9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    f0a f0aVar = (f0a) ub9Var.a;
                    if (((d0a) arrayList.get(b)).a.h == g0aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f0aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ox0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(ub9 ub9Var, int i) {
    }

    private final void G(ub9 ub9Var, int i) {
    }
}
