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
public final class ly0 extends lc9 {
    public final byte c;
    public final Object d;

    public ly0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = pd9Var.f;
                if (i != 0 && i != 2) {
                    return false;
                }
                return true;
            case 6:
                if (pd9Var.f != 1) {
                    return false;
                }
                return true;
            case 7:
                int b = pd9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
            case 8:
                int i2 = pd9Var.f;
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

    public final t87 E(int i) {
        l1a l1aVar = (l1a) this.d;
        int i2 = l1aVar.w;
        if (i >= i2 && i < l1aVar.x) {
            return (t87) l1aVar.e.get(i - i2);
        }
        int i3 = l1aVar.E;
        if (i >= i3 && i < l1aVar.F) {
            return (t87) l1aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((q0b) this.d).J2;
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
                return ((nb4) obj).d.size();
            case 3:
                return ((mk4) obj).f3.size();
            case 4:
                return ((da7) obj).c.size();
            case 5:
                return ((yu7) obj).h;
            case 6:
                return ((qq8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((l1a) obj).r;
            case 9:
                return ((a2a) obj).r.size();
            case 10:
                return ((q0b) obj).J2.length;
            case 11:
                return ((l6c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        wu7 wu7Var;
        switch (this.c) {
            case 5:
                yu7 yu7Var = (yu7) this.d;
                int i2 = yu7Var.E;
                if (i >= i2 && i < yu7Var.F) {
                    wu7Var = (wu7) yu7Var.b.get(i - i2);
                } else {
                    int i3 = yu7Var.n;
                    if (i >= i3 && i < yu7Var.r) {
                        wu7Var = (wu7) yu7Var.a.get(i - i3);
                    } else {
                        wu7Var = null;
                    }
                }
                if (wu7Var != null) {
                    return wu7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == yu7Var.y) {
                    return 2L;
                }
                if (i == yu7Var.s) {
                    return 3L;
                }
                if (i == yu7Var.w) {
                    return 4L;
                }
                if (i == yu7Var.x) {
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
                return ((lb4) ((nb4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                yu7 yu7Var = (yu7) obj;
                if (i < yu7Var.E || i >= yu7Var.F) {
                    if (i == 0 || i == yu7Var.y) {
                        return 1;
                    }
                    if (i == yu7Var.s) {
                        return 2;
                    }
                    if (i == yu7Var.w || i == yu7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                qq8 qq8Var = (qq8) obj;
                if (i != qq8Var.X1) {
                    if (i >= qq8Var.Y1 && i < qq8Var.Z1) {
                        return qq8Var.V0();
                    }
                    if (i >= qq8Var.a2 && i < qq8Var.b2) {
                        return 1;
                    }
                    if (i == qq8Var.c2) {
                        return 2;
                    }
                    if (i == qq8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == qq8Var.e2) {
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
                l1a l1aVar = (l1a) obj;
                if (i == l1aVar.s || i == l1aVar.y) {
                    return 0;
                }
                t87 E = E(i);
                if (E != null && E.I3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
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
        y1a y1aVar;
        a03 a03Var;
        int i2;
        float f = 0.0f;
        wu7 wu7Var = null;
        boolean z8 = true;
        switch (this.c) {
            case 0:
            case 1:
                return;
            case 2:
                nb4 nb4Var = (nb4) this.d;
                ArrayList arrayList = nb4Var.d;
                if (((lb4) arrayList.get(i)).a == 1) {
                    mb4 mb4Var = (mb4) pd9Var.a;
                    mb4Var.c.setColorFilter(new PorterDuffColorFilter(nb4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    mb4Var.c.setImageDrawable(nb4Var.getContext().getDrawable(((lb4) arrayList.get(i)).b));
                    mb4Var.a.setText(((lb4) arrayList.get(i)).c);
                    mb4Var.b.setText(((lb4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((lk4) pd9Var).v.setData((kk4) ((mk4) this.d).f3.get(i));
                return;
            case 4:
                da7 da7Var = (da7) this.d;
                ((ca7) pd9Var.a).a((TLObject) da7Var.c.get(i), ((Integer) da7Var.b.get(i)).intValue(), false);
                return;
            case 5:
                yu7 yu7Var = (yu7) this.d;
                stb stbVar = yu7Var.f;
                int i3 = pd9Var.f;
                View view = pd9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            c43 c43Var = (c43) view;
                            Drawable drawable = c43Var.getContext().getResources().getDrawable(2131232579);
                            Drawable drawable2 = c43Var.getContext().getResources().getDrawable(2131232580);
                            int i4 = xtb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            vub.x(c43Var, drawable, i4, stbVar, mode);
                            vub.x(c43Var, drawable2, xtb.k7, stbVar, mode);
                            po2 po2Var = new po2(drawable, drawable2);
                            c43Var.a.l(pf6.M0(2131743444, null), false);
                            c43Var.b.setImageDrawable(po2Var);
                            c43Var.c = false;
                            return;
                        }
                        return;
                    }
                    gj5 gj5Var = (gj5) view;
                    if (i == 0) {
                        gj5Var.setText(pf6.M0(2131743850, null));
                        return;
                    } else if (i == yu7Var.y) {
                        gj5Var.setText(pf6.M0(2131743928, null));
                        return;
                    } else {
                        return;
                    }
                }
                xu7 xu7Var = (xu7) view;
                int i5 = yu7Var.E;
                if (i >= i5 && i < yu7Var.F) {
                    wu7Var = (wu7) yu7Var.b.get(i - i5);
                }
                int i6 = yu7Var.n;
                if (i >= i6 && i < yu7Var.r) {
                    wu7Var = (wu7) yu7Var.a.get(i - i6);
                }
                if (wu7Var != null) {
                    if (xu7Var.e == wu7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wu7Var == yu7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (yu7Var.J.get(wu7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    xu7Var.e = wu7Var;
                    xu7Var.a.setText(wu7Var.f);
                    if (i == yu7Var.F - 1) {
                        z8 = false;
                    }
                    xu7Var.d = z8;
                    xu7Var.b.a(z2, z);
                    xu7Var.c.a(z3, z);
                    return;
                }
                return;
            case 6:
                View view2 = pd9Var.a;
                qq8 qq8Var = (qq8) this.d;
                int i7 = qq8Var.a2;
                if (i >= i7 && i < qq8Var.b2) {
                    eq8 eq8Var = (eq8) view2;
                    zq8 zq8Var = (zq8) qq8Var.O1.get(i - i7);
                    if (i == qq8Var.b2 - 1) {
                        z8 = false;
                    }
                    eq8Var.a(zq8Var, z8);
                    return;
                } else if (i >= qq8Var.Y1 && i < qq8Var.Z1) {
                    qq8Var.W0(view2);
                    return;
                } else {
                    return;
                }
            case 7:
                int i8 = pd9Var.f;
                if (i8 == 0) {
                    gj5 gj5Var2 = (gj5) pd9Var.a;
                    if (i == 0) {
                        M03 = pf6.M0(2131745702, null);
                    } else {
                        M03 = pf6.M0(2131745706, null);
                    }
                    gj5Var2.setText(M03);
                    return;
                }
                View view3 = pd9Var.a;
                if (i8 == 1) {
                    String M06 = pf6.M0(2131745705, null);
                    fn0 fn0Var = lod.h;
                    fn0Var.a();
                    ((uqb) view3).f(M06, fn0Var.e, false);
                    return;
                } else if (i8 == 2) {
                    osb osbVar = (osb) view3;
                    if (i == 1) {
                        osbVar.c(pf6.M0(2131745700, null), dn9.l(new StringBuilder(), ((ru9) lod.d.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = pf6.M0(2131745710, null);
                        nu9 nu9Var = (nu9) lod.e.a();
                        if (nu9Var == nu9.a) {
                            M02 = pf6.M0(2131745709, null);
                        } else if (nu9Var == nu9.b) {
                            M02 = pf6.M0(2131745707, null);
                        } else {
                            M02 = pf6.M0(2131745708, null);
                        }
                        osbVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        osbVar.c(pf6.M0(2131745703, null), dn9.l(new StringBuilder(), ((ou9) lod.f.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        osbVar.c(pf6.M0(2131745711, null), uu9.b0(lod.g.a()), false, false);
                        return;
                    }
                } else {
                    grb grbVar = (grb) view3;
                    if (i == 5) {
                        M0 = pf6.M0(2131745701, null);
                    } else {
                        M0 = pf6.M0(2131745704, null);
                    }
                    grbVar.setText(M0);
                    return;
                }
            case 8:
                l1a l1aVar = (l1a) this.d;
                mj4 mj4Var = l1aVar.K;
                int i9 = pd9Var.f;
                View view4 = pd9Var.a;
                if (i9 == 0) {
                    h95 h95Var = (h95) view4;
                    if (i == l1aVar.s) {
                        String M08 = pf6.M0(2131751301, null);
                        boolean equals = h95Var.getText().equals(M08);
                        boolean z9 = l1aVar.I;
                        if (equals) {
                            if (z9) {
                                M05 = pf6.M0(2131747147, null);
                            } else {
                                M05 = pf6.M0(2131745767, null);
                            }
                            boolean z10 = l1aVar.I;
                            zi ziVar = h95Var.b;
                            ziVar.c(M05, true, z10);
                            ziVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = pf6.M0(2131747147, null);
                        } else {
                            M04 = pf6.M0(2131745767, null);
                        }
                        h95Var.b(M08, M04, new k1a(this));
                        return;
                    } else if (i == l1aVar.y) {
                        h95Var.b(pf6.M0(2131746076, null), pf6.M0(2131745210, null), new xs8(this, (byte) 15));
                        return;
                    } else {
                        return;
                    }
                }
                t87 E = E(i);
                if (E != null) {
                    if (l1aVar.J.x0() && i >= l1aVar.w && i < l1aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        i1a i1aVar = (i1a) view4;
                        vub.h(xtb.d6, null, i1aVar);
                        oka okaVar = i1aVar.a;
                        if (okaVar.getMessage() == null) {
                            e12 = 0;
                        } else {
                            e12 = okaVar.getMessage().e1();
                        }
                        okaVar.c(E, true);
                        int e13 = okaVar.getMessage().e1();
                        mj4Var.a = t87.B0(okaVar.getMessage().k);
                        mj4Var.b = e13;
                        boolean f2 = l1aVar.J.f(mj4Var);
                        if (e12 == E.e1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        okaVar.b(f2, z6);
                        if (e12 != E.e1()) {
                            z8 = false;
                        }
                        if (okaVar.P != z4) {
                            okaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                okaVar.Q = f;
                            }
                            okaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        kka kkaVar = (kka) view4;
                        if (kkaVar.getMessage() == null) {
                            e1 = 0;
                        } else {
                            e1 = kkaVar.getMessage().e1();
                        }
                        kkaVar.f(E, true);
                        int e14 = kkaVar.getMessage().e1();
                        mj4Var.a = t87.B0(kkaVar.getMessage().k);
                        mj4Var.b = e14;
                        boolean f3 = l1aVar.J.f(mj4Var);
                        if (e1 == E.e1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        kkaVar.e(f3, z5);
                        if (e1 != E.e1()) {
                            z8 = false;
                        }
                        if (kkaVar.e0 != z4) {
                            kkaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                kkaVar.f0 = f;
                            }
                            kkaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = pd9Var.a;
                a2a a2aVar = (a2a) this.d;
                ArrayList arrayList2 = a2aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    x1a x1aVar = (x1a) arrayList2.get(i);
                    z1a z1aVar = (z1a) view5;
                    fa9 fa9Var = z1aVar.d;
                    if (fa9Var != null && fa9Var.equals(x1aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = x1aVar.a.g();
                        tL_reactionCount.count = x1aVar.b;
                        a2a a2aVar2 = z1aVar.s;
                        y1a y1aVar2 = new y1a(z1aVar, a2aVar2.a, z1aVar, tL_reactionCount, a2aVar2.c);
                        z1aVar.a = y1aVar2;
                        y1aVar2.E.d(ol.M(29.0f), ol.M(100.0f));
                        y1aVar = z1aVar.a;
                        y1aVar.p = true;
                        y1aVar.R = true;
                    } else {
                        y1aVar = z1aVar.a;
                        y1aVar.v = x1aVar.b;
                    }
                    z1aVar.d = x1aVar.a;
                    if (!z7) {
                        y1aVar.e = y1aVar.z;
                    }
                    y1aVar.z = ol.M(44.33f);
                    z1aVar.a.t = !TextUtils.isEmpty(x1aVar.c);
                    y1a y1aVar3 = z1aVar.a;
                    boolean z11 = y1aVar3.t;
                    tn tnVar = y1aVar3.F;
                    if (z11) {
                        tnVar.t(sx3.m(x1aVar.c, tnVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (tnVar != null) {
                        tnVar.t("", !z7, true);
                    }
                    z1aVar.a.getClass();
                    z1aVar.a.E.c(x1aVar.b, !z7);
                    y1a y1aVar4 = z1aVar.a;
                    if (y1aVar4.E != null && (y1aVar4.v > 0 || y1aVar4.t)) {
                        float f4 = y1aVar4.z;
                        int ceil = (int) Math.ceil(a03Var.m);
                        if (z1aVar.a.t) {
                            f = 4.0f;
                        }
                        y1a y1aVar5 = z1aVar.a;
                        y1aVar4.z = (int) (ol.M(f) + ceil + y1aVar5.F.d + f4);
                        y1aVar4 = y1aVar5;
                    }
                    if (z7) {
                        y1aVar4.e = y1aVar4.z;
                    }
                    y1aVar4.A = ol.M(28.0f);
                    y1a y1aVar6 = z1aVar.a;
                    y1aVar6.o = z1aVar.e;
                    if (z1aVar.r) {
                        y1aVar6.a();
                    }
                    if (!z7) {
                        z1aVar.requestLayout();
                    }
                    z1a z1aVar2 = (z1a) view5;
                    if (x1aVar.a.h != a2aVar.h) {
                        z8 = false;
                    }
                    z1aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((q0b) this.d).J2;
                my0 my0Var = (my0) pd9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (my0Var.a != i10) {
                    my0Var.a = i10;
                    my0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                j6c j6cVar = (j6c) pd9Var.a;
                i6c i6cVar = (i6c) ((l6c) this.d).U.get(i);
                l6c l6cVar = j6cVar.s;
                af0 af0Var = j6cVar.a;
                i6c i6cVar2 = j6cVar.e;
                if (i6cVar2 == null || i6cVar2.a != i6cVar.a || !Objects.equals(i6cVar2.b, i6cVar.b)) {
                    z8 = false;
                }
                if (l6cVar.a0 >= 1.0f && l6cVar.k0 == null) {
                    j6cVar.setScaleX(1.0f);
                    j6cVar.setScaleY(1.0f);
                    j6cVar.setAlpha(1.0f);
                }
                j6cVar.e = i6cVar;
                if (!z8) {
                    af0Var.setAnimatedEmojiDrawable(null);
                    j6cVar.h = null;
                    j6cVar.n = 0;
                    if (i6cVar.a != 0) {
                        j6cVar.f = null;
                        af0Var.setVisibility(0);
                        dm dmVar = new dm(3, l6cVar.a, i6cVar.a);
                        j6cVar.h = dmVar;
                        af0Var.setAnimatedEmojiDrawable(dmVar);
                    } else {
                        if (i6cVar.b.booleanValue()) {
                            i2 = 2131743632;
                        } else {
                            i2 = 2131743631;
                        }
                        j6cVar.f = pf6.M0(i2, null);
                        af0Var.setVisibility(8);
                    }
                    j6cVar.setContentDescription(j6cVar.f);
                }
                j6cVar.a(z8);
                j6cVar.requestLayout();
                j6cVar.invalidate();
                return;
            default:
                ((n2d) pd9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        gj5 gj5Var;
        int intValue;
        int i8;
        pq8 pq8Var;
        osb osbVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new pd9(((ny0) obj).O1);
            case 1:
                bh3 bh3Var = (bh3) obj;
                if (i == 0) {
                    linearLayout = bh3Var.U1;
                } else if (i == 2) {
                    View view2 = bh3Var.V1;
                    bd9 bd9Var = new bd9(-1, -2);
                    int i11 = bh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) bd9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) bd9Var).rightMargin = i11;
                    view2.setLayoutParams(bd9Var);
                    linearLayout = view2;
                } else {
                    grb grbVar = new grb(viewGroup.getContext());
                    grbVar.setFixedSize(12);
                    int i12 = xtb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(xtb.w0(null, i12, false));
                    vub.x(grbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    po2 po2Var = new po2(colorDrawable, xtb.W0(viewGroup.getContext(), 2131231236, xtb.b7));
                    po2Var.x = true;
                    grbVar.setBackgroundDrawable(po2Var);
                    linearLayout = grbVar;
                }
                return new pd9(linearLayout);
            case 2:
                nb4 nb4Var = (nb4) obj;
                stb stbVar = nb4Var.a;
                if (i == 0) {
                    view = new kb4(nb4Var, nb4Var.getContext());
                } else if (i == 2) {
                    view = new tm4(nb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = nb4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, tye.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(ol.o());
                    vub.X(textView, xtb.G6, stbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, tye.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    vub.X(textView2, xtb.y6, stbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, tye.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return ny6.h(view, view, -1, -2);
            case 3:
                jk4 jk4Var = new jk4(viewGroup.getContext(), ((mk4) obj).o2);
                ?? pd9Var = new pd9(jk4Var);
                pd9Var.v = jk4Var;
                jk4Var.setLayoutParams(new bd9(-2, ol.M(30.0f)));
                return pd9Var;
            case 4:
                ca7 ca7Var = new ca7(viewGroup.getContext());
                ca7Var.setLayoutParams(new bd9(-1, ol.M(50.0f)));
                return new pd9(ca7Var);
            case 5:
                stb stbVar2 = ((yu7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            gj5 gj5Var2 = new gj5(context2, stbVar2);
                            vub.h(xtb.d6, stbVar2, gj5Var2);
                            gj5Var = gj5Var2;
                        } else {
                            gj5Var = new fia(context2, (dn9) null);
                        }
                    } else {
                        c43 c43Var = new c43(70, stbVar2, context2);
                        c43Var.d = (byte) 61;
                        vub.h(xtb.d6, stbVar2, c43Var);
                        gj5Var = c43Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(ol.M(20.0f));
                    vub.O(radioButton, xtb.g7, xtb.h7, stbVar2);
                    boolean z = pf6.a0;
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
                    frameLayout3.addView(radioButton, tye.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    di2 di2Var = new di2(24, stbVar2, context2);
                    frameLayout3.c = di2Var;
                    int i15 = xtb.d6;
                    di2Var.b(-1, i15, xtb.k7);
                    di2Var.setDrawUnchecked(false);
                    di2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = pf6.a0;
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
                    frameLayout3.addView(di2Var, tye.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    di2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    vub.X(textView3, xtb.G6, stbVar2);
                    op8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (pf6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = pf6.a0;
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
                    frameLayout3.addView(textView3, tye.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    vub.h(i15, stbVar2, frameLayout3);
                    gj5Var = frameLayout3;
                }
                return ny6.h(gj5Var, gj5Var, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                qq8 qq8Var = (qq8) obj;
                View X0 = qq8Var.X0(context3, i);
                if (X0 != null) {
                    return ny6.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    pq8Var = new pq8(this, context3, qq8Var.H0);
                                } else {
                                    frb frbVar = new frb(context3, qq8Var.H0);
                                    frbVar.setBackground(true);
                                    String M0 = pf6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = xtb.Xc;
                                    frbVar.setText(ol.H2(ol.O2(M0, i19, 0, new Runnable(this) {
                                        public final ly0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            ly0 ly0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    k11.u(((qq8) ly0Var.d).k2.getParentActivity(), pf6.M0(2131743835, null));
                                                    return;
                                                default:
                                                    k11.u(((qq8) ly0Var.d).k2.getParentActivity(), pf6.M0(2131746497, null));
                                                    return;
                                            }
                                        }
                                    }, null), ol.O2(pf6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final ly0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            ly0 ly0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    k11.u(((qq8) ly0Var.d).k2.getParentActivity(), pf6.M0(2131743835, null));
                                                    return;
                                                default:
                                                    k11.u(((qq8) ly0Var.d).k2.getParentActivity(), pf6.M0(2131746497, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    pq8Var = frbVar;
                                }
                            } else {
                                pq8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            pq8Var = new h82(context3, (byte) 20);
                        }
                    } else {
                        int i20 = xtb.a7;
                        fia fiaVar = new fia(context3, xtb.v0(i20, qq8Var.H0), 0);
                        vub.h(i20, qq8Var.H0, fiaVar);
                        pq8Var = fiaVar;
                    }
                } else {
                    lub lubVar = new lub((byte) 10, context3, this);
                    qq8Var.j2 = lubVar;
                    lubVar.setOrientation(1);
                    View view3 = qq8Var.s2;
                    if (view3 == null) {
                        qq8Var.i2 = new jb4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = xtb.Dk;
                        canvas.drawColor(lo2.f(0.5f, xtb.v0(i21, qq8Var.H0), xtb.v0(xtb.h5, qq8Var.H0)));
                        qq8Var.i2.setBackgroundBitmap(createBitmap);
                        qv4 qv4Var = qq8Var.i2.b;
                        qv4Var.z = i21;
                        qv4Var.A = xtb.Ck;
                        qv4Var.b();
                        lubVar.addView(qq8Var.i2, tye.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) qq8Var.s2.getParent()).removeView(qq8Var.s2);
                        }
                        qq8Var.U0(lubVar);
                    }
                    if (qq8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        qq8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = qq8Var.l2;
                        if (num == null) {
                            intValue = xtb.v0(xtb.v6, qq8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        qq8Var.F2 = new na6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            qq8Var.F2[i22] = new z21(context3, qq8Var.H0, (byte) 5);
                            na6 na6Var = qq8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            na6Var.setVisibility(i8);
                            qq8Var.F2[i22].setTextSize(1, 16.0f);
                            qq8Var.F2[i22].setTypeface(ol.o());
                            qq8Var.F2[i22].setGravity(1);
                            vub.X(qq8Var.F2[i22], xtb.G6, qq8Var.H0);
                            vub.G(qq8Var.F2[i22], xtb.J6, qq8Var.H0);
                            qq8Var.E2.addView(qq8Var.F2[i22], tye.c(-2.0f, -1));
                        }
                    }
                    if (qq8Var.E2.getParent() != null) {
                        ((ViewGroup) qq8Var.E2.getParent()).removeView(qq8Var.E2);
                    }
                    lubVar.addView(qq8Var.E2, tye.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (qq8Var.G2 == null) {
                        na6 na6Var2 = new na6(qq8Var.getContext(), qq8Var.H0);
                        qq8Var.G2 = na6Var2;
                        na6Var2.setTextSize(1, 14.0f);
                        qq8Var.G2.setGravity(1);
                        vub.X(qq8Var.G2, xtb.G6, qq8Var.H0);
                        vub.G(qq8Var.G2, xtb.J6, qq8Var.H0);
                    }
                    if (qq8Var.G2.getParent() != null) {
                        ((ViewGroup) qq8Var.G2.getParent()).removeView(qq8Var.G2);
                    }
                    lubVar.addView(qq8Var.G2, tye.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    qq8Var.Z0(false);
                    qq8Var.h2 = new vb(context3, (byte) 5);
                    a66 a66Var = new a66((byte) 14, context3, this);
                    a66Var.setClipChildren(false);
                    a66Var.addView(qq8Var.h2);
                    a66Var.addView(lubVar);
                    jb4 jb4Var = qq8Var.i2;
                    pq8Var = a66Var;
                    if (jb4Var != null) {
                        jb4Var.setStarParticlesView(qq8Var.h2);
                        pq8Var = a66Var;
                    }
                }
                pq8Var.setLayoutParams(new bd9(-1, -2));
                qq8Var.T0(i, pq8Var);
                return new pd9(pq8Var);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    osbVar = new gj5(context4);
                } else if (i == 1) {
                    osbVar = new uqb(context4);
                } else if (i == 2) {
                    osb osbVar2 = new osb(context4);
                    osbVar2.setCanDisable(true);
                    osbVar = osbVar2;
                } else {
                    osbVar = new grb(context4);
                }
                osbVar.setLayoutParams(new bd9(-1, -2));
                return new pd9(osbVar);
            case 8:
                if (i == 0) {
                    frameLayout = new h95(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    oka okaVar = new oka(2, null, context5);
                    frameLayout5.a = okaVar;
                    okaVar.r.setVisibility(8);
                    frameLayout5.addView(okaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new kka(viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new bd9(-1, -2));
                return new pd9(frameLayout);
            case 9:
                a2a a2aVar = (a2a) obj;
                return new pd9(new z1a(a2aVar, a2aVar.getContext()));
            case 10:
                ?? view4 = new View(((q0b) obj).getContext());
                view4.a = 0;
                return new pd9(view4);
            case 11:
                j6c j6cVar = new j6c((l6c) obj, viewGroup.getContext());
                j6cVar.setLayoutParams(new bd9(-2, -1));
                return new pd9(j6cVar);
            default:
                s2d s2dVar = (s2d) obj;
                return new pd9(new n2d(s2dVar.F, s2dVar.c));
        }
    }

    @Override
    public final void y(pd9 pd9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                a2a a2aVar = (a2a) this.d;
                ArrayList arrayList = a2aVar.r;
                int b = pd9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    z1a z1aVar = (z1a) pd9Var.a;
                    if (((x1a) arrayList.get(b)).a.h == a2aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z1aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ly0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(pd9 pd9Var, int i) {
    }

    private final void G(pd9 pd9Var, int i) {
    }
}
