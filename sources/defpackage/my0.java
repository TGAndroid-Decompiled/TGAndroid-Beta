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
public final class my0 extends lc9 {
    public final byte c;
    public final Object d;

    public my0(Context context) {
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

    public final u87 E(int i) {
        l1a l1aVar = (l1a) this.d;
        int i2 = l1aVar.w;
        if (i >= i2 && i < l1aVar.x) {
            return (u87) l1aVar.e.get(i - i2);
        }
        int i3 = l1aVar.E;
        if (i >= i3 && i < l1aVar.F) {
            return (u87) l1aVar.f.get(i - i3);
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
                if (((ch3) obj).X1.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((nb4) obj).d.size();
            case 3:
                return ((mk4) obj).f3.size();
            case 4:
                return ((ea7) obj).c.size();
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
                u87 E = E(i);
                if (E != null && E.J3()) {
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
        int f1;
        boolean z5;
        int f12;
        boolean z6;
        String M04;
        String M05;
        boolean z7;
        y1a y1aVar;
        b03 b03Var;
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
                ea7 ea7Var = (ea7) this.d;
                ((da7) pd9Var.a).a((TLObject) ea7Var.c.get(i), ((Integer) ea7Var.b.get(i)).intValue(), false);
                return;
            case 5:
                yu7 yu7Var = (yu7) this.d;
                stb stbVar = yu7Var.f;
                int i3 = pd9Var.f;
                View view = pd9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            d43 d43Var = (d43) view;
                            Drawable drawable = d43Var.getContext().getResources().getDrawable(2131232579);
                            Drawable drawable2 = d43Var.getContext().getResources().getDrawable(2131232580);
                            int i4 = wtb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            uub.x(d43Var, drawable, i4, stbVar, mode);
                            uub.x(d43Var, drawable2, wtb.k7, stbVar, mode);
                            qo2 qo2Var = new qo2(drawable, drawable2);
                            d43Var.a.l(qf6.M0(2131743442, null), false);
                            d43Var.b.setImageDrawable(qo2Var);
                            d43Var.c = false;
                            return;
                        }
                        return;
                    }
                    hj5 hj5Var = (hj5) view;
                    if (i == 0) {
                        hj5Var.setText(qf6.M0(2131743848, null));
                        return;
                    } else if (i == yu7Var.y) {
                        hj5Var.setText(qf6.M0(2131743926, null));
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
                    hj5 hj5Var2 = (hj5) pd9Var.a;
                    if (i == 0) {
                        M03 = qf6.M0(2131745700, null);
                    } else {
                        M03 = qf6.M0(2131745704, null);
                    }
                    hj5Var2.setText(M03);
                    return;
                }
                View view3 = pd9Var.a;
                if (i8 == 1) {
                    String M06 = qf6.M0(2131745703, null);
                    gn0 gn0Var = kod.h;
                    gn0Var.a();
                    ((uqb) view3).f(M06, gn0Var.d, false);
                    return;
                } else if (i8 == 2) {
                    osb osbVar = (osb) view3;
                    if (i == 1) {
                        osbVar.c(qf6.M0(2131745698, null), ep9.k(new StringBuilder(), ((ru9) kod.d.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = qf6.M0(2131745708, null);
                        nu9 nu9Var = (nu9) kod.e.a();
                        if (nu9Var == nu9.a) {
                            M02 = qf6.M0(2131745707, null);
                        } else if (nu9Var == nu9.b) {
                            M02 = qf6.M0(2131745705, null);
                        } else {
                            M02 = qf6.M0(2131745706, null);
                        }
                        osbVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        osbVar.c(qf6.M0(2131745701, null), ep9.k(new StringBuilder(), ((ou9) kod.f.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        osbVar.c(qf6.M0(2131745709, null), uu9.b0(kod.g.a()), false, false);
                        return;
                    }
                } else {
                    grb grbVar = (grb) view3;
                    if (i == 5) {
                        M0 = qf6.M0(2131745699, null);
                    } else {
                        M0 = qf6.M0(2131745702, null);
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
                    i95 i95Var = (i95) view4;
                    if (i == l1aVar.s) {
                        String M08 = qf6.M0(2131751301, null);
                        boolean equals = i95Var.getText().equals(M08);
                        boolean z9 = l1aVar.I;
                        if (equals) {
                            if (z9) {
                                M05 = qf6.M0(2131747147, null);
                            } else {
                                M05 = qf6.M0(2131745765, null);
                            }
                            boolean z10 = l1aVar.I;
                            aj ajVar = i95Var.b;
                            ajVar.c(M05, true, z10);
                            ajVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = qf6.M0(2131747147, null);
                        } else {
                            M04 = qf6.M0(2131745765, null);
                        }
                        i95Var.b(M08, M04, new k1a(this));
                        return;
                    } else if (i == l1aVar.y) {
                        i95Var.b(qf6.M0(2131746076, null), qf6.M0(2131745208, null), new xs8(this, (byte) 15));
                        return;
                    } else {
                        return;
                    }
                }
                u87 E = E(i);
                if (E != null) {
                    if (l1aVar.J.x0() && i >= l1aVar.w && i < l1aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        i1a i1aVar = (i1a) view4;
                        uub.h(wtb.d6, null, i1aVar);
                        oka okaVar = i1aVar.a;
                        if (okaVar.getMessage() == null) {
                            f12 = 0;
                        } else {
                            f12 = okaVar.getMessage().f1();
                        }
                        okaVar.c(E, true);
                        int f13 = okaVar.getMessage().f1();
                        mj4Var.a = u87.B0(okaVar.getMessage().k);
                        mj4Var.b = f13;
                        boolean f2 = l1aVar.J.f(mj4Var);
                        if (f12 == E.f1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        okaVar.b(f2, z6);
                        if (f12 != E.f1()) {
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
                            f1 = 0;
                        } else {
                            f1 = kkaVar.getMessage().f1();
                        }
                        kkaVar.f(E, true);
                        int f14 = kkaVar.getMessage().f1();
                        mj4Var.a = u87.B0(kkaVar.getMessage().k);
                        mj4Var.b = f14;
                        boolean f3 = l1aVar.J.f(mj4Var);
                        if (f1 == E.f1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        kkaVar.e(f3, z5);
                        if (f1 != E.f1()) {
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
                    ga9 ga9Var = z1aVar.d;
                    if (ga9Var != null && ga9Var.equals(x1aVar.a)) {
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
                        y1aVar2.E.d(pl.M(29.0f), pl.M(100.0f));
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
                    y1aVar.z = pl.M(44.33f);
                    z1aVar.a.t = !TextUtils.isEmpty(x1aVar.c);
                    y1a y1aVar3 = z1aVar.a;
                    boolean z11 = y1aVar3.t;
                    un unVar = y1aVar3.F;
                    if (z11) {
                        unVar.t(tx3.m(x1aVar.c, unVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (unVar != null) {
                        unVar.t("", !z7, true);
                    }
                    z1aVar.a.getClass();
                    z1aVar.a.E.c(x1aVar.b, !z7);
                    y1a y1aVar4 = z1aVar.a;
                    if (y1aVar4.E != null && (y1aVar4.v > 0 || y1aVar4.t)) {
                        float f4 = y1aVar4.z;
                        int ceil = (int) Math.ceil(b03Var.m);
                        if (z1aVar.a.t) {
                            f = 4.0f;
                        }
                        y1a y1aVar5 = z1aVar.a;
                        y1aVar4.z = (int) (pl.M(f) + ceil + y1aVar5.F.d + f4);
                        y1aVar4 = y1aVar5;
                    }
                    if (z7) {
                        y1aVar4.e = y1aVar4.z;
                    }
                    y1aVar4.A = pl.M(28.0f);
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
                ny0 ny0Var = (ny0) pd9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (ny0Var.a != i10) {
                    ny0Var.a = i10;
                    ny0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                j6c j6cVar = (j6c) pd9Var.a;
                i6c i6cVar = (i6c) ((l6c) this.d).U.get(i);
                l6c l6cVar = j6cVar.s;
                bf0 bf0Var = j6cVar.a;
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
                    bf0Var.setAnimatedEmojiDrawable(null);
                    j6cVar.h = null;
                    j6cVar.n = 0;
                    if (i6cVar.a != 0) {
                        j6cVar.f = null;
                        bf0Var.setVisibility(0);
                        em emVar = new em(3, l6cVar.a, i6cVar.a);
                        j6cVar.h = emVar;
                        bf0Var.setAnimatedEmojiDrawable(emVar);
                    } else {
                        if (i6cVar.b.booleanValue()) {
                            i2 = 2131743630;
                        } else {
                            i2 = 2131743629;
                        }
                        j6cVar.f = qf6.M0(i2, null);
                        bf0Var.setVisibility(8);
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
        hj5 hj5Var;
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
                return new pd9(((oy0) obj).O1);
            case 1:
                ch3 ch3Var = (ch3) obj;
                if (i == 0) {
                    linearLayout = ch3Var.U1;
                } else if (i == 2) {
                    View view2 = ch3Var.V1;
                    bd9 bd9Var = new bd9(-1, -2);
                    int i11 = ch3Var.s0;
                    ((ViewGroup.MarginLayoutParams) bd9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) bd9Var).rightMargin = i11;
                    view2.setLayoutParams(bd9Var);
                    linearLayout = view2;
                } else {
                    grb grbVar = new grb(viewGroup.getContext());
                    grbVar.setFixedSize(12);
                    int i12 = wtb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(wtb.w0(null, i12, false));
                    uub.x(grbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    qo2 qo2Var = new qo2(colorDrawable, wtb.W0(viewGroup.getContext(), 2131231236, wtb.b7));
                    qo2Var.x = true;
                    grbVar.setBackgroundDrawable(qo2Var);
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
                    frameLayout2.addView(imageView, sye.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(pl.o());
                    uub.X(textView, wtb.G6, stbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, sye.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    uub.X(textView2, wtb.y6, stbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, sye.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return x07.h(view, view, -1, -2);
            case 3:
                jk4 jk4Var = new jk4(viewGroup.getContext(), ((mk4) obj).o2);
                ?? pd9Var = new pd9(jk4Var);
                pd9Var.v = jk4Var;
                jk4Var.setLayoutParams(new bd9(-2, pl.M(30.0f)));
                return pd9Var;
            case 4:
                da7 da7Var = new da7(viewGroup.getContext());
                da7Var.setLayoutParams(new bd9(-1, pl.M(50.0f)));
                return new pd9(da7Var);
            case 5:
                stb stbVar2 = ((yu7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            hj5 hj5Var2 = new hj5(context2, stbVar2);
                            uub.h(wtb.d6, stbVar2, hj5Var2);
                            hj5Var = hj5Var2;
                        } else {
                            hj5Var = new fia(context2, (ep9) null);
                        }
                    } else {
                        d43 d43Var = new d43(70, stbVar2, context2);
                        d43Var.d = (byte) 61;
                        uub.h(wtb.d6, stbVar2, d43Var);
                        hj5Var = d43Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(pl.M(20.0f));
                    uub.O(radioButton, wtb.g7, wtb.h7, stbVar2);
                    boolean z = qf6.a0;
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
                    frameLayout3.addView(radioButton, sye.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    ei2 ei2Var = new ei2(24, stbVar2, context2);
                    frameLayout3.c = ei2Var;
                    int i15 = wtb.d6;
                    ei2Var.b(-1, i15, wtb.k7);
                    ei2Var.setDrawUnchecked(false);
                    ei2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = qf6.a0;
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
                    frameLayout3.addView(ei2Var, sye.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    ei2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    uub.X(textView3, wtb.G6, stbVar2);
                    op8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (qf6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = qf6.a0;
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
                    frameLayout3.addView(textView3, sye.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    uub.h(i15, stbVar2, frameLayout3);
                    hj5Var = frameLayout3;
                }
                return x07.h(hj5Var, hj5Var, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                qq8 qq8Var = (qq8) obj;
                View X0 = qq8Var.X0(context3, i);
                if (X0 != null) {
                    return x07.h(X0, X0, -1, -2);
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
                                    String M0 = qf6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = wtb.Xc;
                                    frbVar.setText(pl.I2(pl.P2(M0, i19, 0, new Runnable(this) {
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
                                                    l11.u(((qq8) my0Var.d).k2.getParentActivity(), qf6.M0(2131743833, null));
                                                    return;
                                                default:
                                                    l11.u(((qq8) my0Var.d).k2.getParentActivity(), qf6.M0(2131746497, null));
                                                    return;
                                            }
                                        }
                                    }, null), pl.P2(qf6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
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
                                                    l11.u(((qq8) my0Var.d).k2.getParentActivity(), qf6.M0(2131743833, null));
                                                    return;
                                                default:
                                                    l11.u(((qq8) my0Var.d).k2.getParentActivity(), qf6.M0(2131746497, null));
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
                            pq8Var = new i82(context3, (byte) 20);
                        }
                    } else {
                        int i20 = wtb.a7;
                        fia fiaVar = new fia(context3, wtb.v0(i20, qq8Var.H0), 0);
                        uub.h(i20, qq8Var.H0, fiaVar);
                        pq8Var = fiaVar;
                    }
                } else {
                    kub kubVar = new kub((byte) 10, context3, this);
                    qq8Var.j2 = kubVar;
                    kubVar.setOrientation(1);
                    View view3 = qq8Var.s2;
                    if (view3 == null) {
                        qq8Var.i2 = new jb4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = wtb.Dk;
                        canvas.drawColor(mo2.f(0.5f, wtb.v0(i21, qq8Var.H0), wtb.v0(wtb.h5, qq8Var.H0)));
                        qq8Var.i2.setBackgroundBitmap(createBitmap);
                        rv4 rv4Var = qq8Var.i2.b;
                        rv4Var.z = i21;
                        rv4Var.A = wtb.Ck;
                        rv4Var.b();
                        kubVar.addView(qq8Var.i2, sye.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) qq8Var.s2.getParent()).removeView(qq8Var.s2);
                        }
                        qq8Var.U0(kubVar);
                    }
                    if (qq8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        qq8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = qq8Var.l2;
                        if (num == null) {
                            intValue = wtb.v0(wtb.v6, qq8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        qq8Var.F2 = new oa6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            qq8Var.F2[i22] = new a31(context3, qq8Var.H0, (byte) 5);
                            oa6 oa6Var = qq8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            oa6Var.setVisibility(i8);
                            qq8Var.F2[i22].setTextSize(1, 16.0f);
                            qq8Var.F2[i22].setTypeface(pl.o());
                            qq8Var.F2[i22].setGravity(1);
                            uub.X(qq8Var.F2[i22], wtb.G6, qq8Var.H0);
                            uub.G(qq8Var.F2[i22], wtb.J6, qq8Var.H0);
                            qq8Var.E2.addView(qq8Var.F2[i22], sye.c(-2.0f, -1));
                        }
                    }
                    if (qq8Var.E2.getParent() != null) {
                        ((ViewGroup) qq8Var.E2.getParent()).removeView(qq8Var.E2);
                    }
                    kubVar.addView(qq8Var.E2, sye.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (qq8Var.G2 == null) {
                        oa6 oa6Var2 = new oa6(qq8Var.getContext(), qq8Var.H0);
                        qq8Var.G2 = oa6Var2;
                        oa6Var2.setTextSize(1, 14.0f);
                        qq8Var.G2.setGravity(1);
                        uub.X(qq8Var.G2, wtb.G6, qq8Var.H0);
                        uub.G(qq8Var.G2, wtb.J6, qq8Var.H0);
                    }
                    if (qq8Var.G2.getParent() != null) {
                        ((ViewGroup) qq8Var.G2.getParent()).removeView(qq8Var.G2);
                    }
                    kubVar.addView(qq8Var.G2, sye.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    qq8Var.Z0(false);
                    qq8Var.h2 = new vb(context3, (byte) 5);
                    b66 b66Var = new b66((byte) 14, context3, this);
                    b66Var.setClipChildren(false);
                    b66Var.addView(qq8Var.h2);
                    b66Var.addView(kubVar);
                    jb4 jb4Var = qq8Var.i2;
                    pq8Var = b66Var;
                    if (jb4Var != null) {
                        jb4Var.setStarParticlesView(qq8Var.h2);
                        pq8Var = b66Var;
                    }
                }
                pq8Var.setLayoutParams(new bd9(-1, -2));
                qq8Var.T0(i, pq8Var);
                return new pd9(pq8Var);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    osbVar = new hj5(context4);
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
                    frameLayout = new i95(viewGroup.getContext(), null);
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

    public my0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(pd9 pd9Var, int i) {
    }

    private final void G(pd9 pd9Var, int i) {
    }
}
