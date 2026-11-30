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
public final class ox0 extends k99 {
    public final byte c;
    public final Object d;

    public ox0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = na9Var.f;
                if (i != 0 && i != 2) {
                    return false;
                }
                return true;
            case 6:
                if (na9Var.f != 1) {
                    return false;
                }
                return true;
            case 7:
                int b = na9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
            case 8:
                int i2 = na9Var.f;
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

    public final y57 E(int i) {
        ky9 ky9Var = (ky9) this.d;
        int i2 = ky9Var.w;
        if (i >= i2 && i < ky9Var.x) {
            return (y57) ky9Var.e.get(i - i2);
        }
        int i3 = ky9Var.E;
        if (i >= i3 && i < ky9Var.F) {
            return (y57) ky9Var.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((kxa) this.d).N2;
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
                if (((mf3) obj).b2.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((v94) obj).d.size();
            case 3:
                return ((oi4) obj).f3.size();
            case 4:
                return ((h77) obj).c.size();
            case 5:
                return ((vr7) obj).h;
            case 6:
                return ((on8) obj).a2;
            case 7:
                return 6;
            case 8:
                return ((ky9) obj).r;
            case 9:
                return ((zy9) obj).r.size();
            case 10:
                return ((kxa) obj).N2.length;
            case 11:
                return ((e3c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        tr7 tr7Var;
        switch (this.c) {
            case 5:
                vr7 vr7Var = (vr7) this.d;
                int i2 = vr7Var.E;
                if (i >= i2 && i < vr7Var.F) {
                    tr7Var = (tr7) vr7Var.b.get(i - i2);
                } else {
                    int i3 = vr7Var.n;
                    if (i >= i3 && i < vr7Var.r) {
                        tr7Var = (tr7) vr7Var.a.get(i - i3);
                    } else {
                        tr7Var = null;
                    }
                }
                if (tr7Var != null) {
                    return tr7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == vr7Var.y) {
                    return 2L;
                }
                if (i == vr7Var.s) {
                    return 3L;
                }
                if (i == vr7Var.w) {
                    return 4L;
                }
                if (i == vr7Var.x) {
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
                return ((t94) ((v94) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                vr7 vr7Var = (vr7) obj;
                if (i < vr7Var.E || i >= vr7Var.F) {
                    if (i == 0 || i == vr7Var.y) {
                        return 1;
                    }
                    if (i == vr7Var.s) {
                        return 2;
                    }
                    if (i == vr7Var.w || i == vr7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                on8 on8Var = (on8) obj;
                if (i != on8Var.b2) {
                    if (i >= on8Var.c2 && i < on8Var.d2) {
                        return on8Var.b1();
                    }
                    if (i >= on8Var.e2 && i < on8Var.f2) {
                        return 1;
                    }
                    if (i == on8Var.g2) {
                        return 2;
                    }
                    if (i == on8Var.h2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == on8Var.i2) {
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
                ky9 ky9Var = (ky9) obj;
                if (i == ky9Var.s || i == ky9Var.y) {
                    return 0;
                }
                y57 E = E(i);
                if (E != null && E.I3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(na9 na9Var, int i) {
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
        xy9 xy9Var;
        my2 my2Var;
        int i2;
        float f = 0.0f;
        tr7 tr7Var = null;
        boolean z8 = true;
        switch (this.c) {
            case 0:
            case 1:
                return;
            case 2:
                v94 v94Var = (v94) this.d;
                ArrayList arrayList = v94Var.d;
                if (((t94) arrayList.get(i)).a == 1) {
                    u94 u94Var = (u94) na9Var.a;
                    u94Var.c.setColorFilter(new PorterDuffColorFilter(v94Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    u94Var.c.setImageDrawable(v94Var.getContext().getDrawable(((t94) arrayList.get(i)).b));
                    u94Var.a.setText(((t94) arrayList.get(i)).c);
                    u94Var.b.setText(((t94) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((ni4) na9Var).v.setData((mi4) ((oi4) this.d).f3.get(i));
                return;
            case 4:
                h77 h77Var = (h77) this.d;
                ((g77) na9Var.a).a((TLObject) h77Var.c.get(i), ((Integer) h77Var.b.get(i)).intValue(), false);
                return;
            case 5:
                vr7 vr7Var = (vr7) this.d;
                kqb kqbVar = vr7Var.f;
                int i3 = na9Var.f;
                View view = na9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            o23 o23Var = (o23) view;
                            Drawable drawable = o23Var.getContext().getResources().getDrawable(2131232578);
                            Drawable drawable2 = o23Var.getContext().getResources().getDrawable(2131232579);
                            int i4 = pqb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            nrb.x(o23Var, drawable, i4, kqbVar, mode);
                            nrb.x(o23Var, drawable2, pqb.k7, kqbVar, mode);
                            in2 in2Var = new in2(drawable, drawable2);
                            o23Var.a.l(sc6.M0(2131743450, null), false);
                            o23Var.b.setImageDrawable(in2Var);
                            o23Var.c = false;
                            return;
                        }
                        return;
                    }
                    kg5 kg5Var = (kg5) view;
                    if (i == 0) {
                        kg5Var.setText(sc6.M0(2131743856, null));
                        return;
                    } else if (i == vr7Var.y) {
                        kg5Var.setText(sc6.M0(2131743934, null));
                        return;
                    } else {
                        return;
                    }
                }
                ur7 ur7Var = (ur7) view;
                int i5 = vr7Var.E;
                if (i >= i5 && i < vr7Var.F) {
                    tr7Var = (tr7) vr7Var.b.get(i - i5);
                }
                int i6 = vr7Var.n;
                if (i >= i6 && i < vr7Var.r) {
                    tr7Var = (tr7) vr7Var.a.get(i - i6);
                }
                if (tr7Var != null) {
                    if (ur7Var.e == tr7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (tr7Var == vr7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (vr7Var.J.get(tr7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ur7Var.e = tr7Var;
                    ur7Var.a.setText(tr7Var.f);
                    if (i == vr7Var.F - 1) {
                        z8 = false;
                    }
                    ur7Var.d = z8;
                    ur7Var.b.a(z2, z);
                    ur7Var.c.a(z3, z);
                    return;
                }
                return;
            case 6:
                View view2 = na9Var.a;
                on8 on8Var = (on8) this.d;
                int i7 = on8Var.e2;
                if (i >= i7 && i < on8Var.f2) {
                    bn8 bn8Var = (bn8) view2;
                    xn8 xn8Var = (xn8) on8Var.S1.get(i - i7);
                    if (i == on8Var.f2 - 1) {
                        z8 = false;
                    }
                    bn8Var.a(xn8Var, z8);
                    return;
                } else if (i >= on8Var.c2 && i < on8Var.d2) {
                    on8Var.c1(view2);
                    return;
                } else {
                    return;
                }
            case 7:
                int i8 = na9Var.f;
                if (i8 == 0) {
                    kg5 kg5Var2 = (kg5) na9Var.a;
                    if (i == 0) {
                        M03 = sc6.M0(2131745707, null);
                    } else {
                        M03 = sc6.M0(2131745711, null);
                    }
                    kg5Var2.setText(M03);
                    return;
                }
                View view3 = na9Var.a;
                if (i8 == 1) {
                    String M06 = sc6.M0(2131745710, null);
                    im0 im0Var = mkd.h;
                    im0Var.a();
                    ((lnb) view3).f(M06, im0Var.d, false);
                    return;
                } else if (i8 == 2) {
                    gpb gpbVar = (gpb) view3;
                    if (i == 1) {
                        gpbVar.c(sc6.M0(2131745705, null), ck9.l(new StringBuilder(), ((rr9) mkd.d.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = sc6.M0(2131745715, null);
                        nr9 nr9Var = (nr9) mkd.e.a();
                        if (nr9Var == nr9.a) {
                            M02 = sc6.M0(2131745714, null);
                        } else if (nr9Var == nr9.b) {
                            M02 = sc6.M0(2131745712, null);
                        } else {
                            M02 = sc6.M0(2131745713, null);
                        }
                        gpbVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        gpbVar.c(sc6.M0(2131745708, null), ck9.l(new StringBuilder(), ((or9) mkd.f.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        gpbVar.c(sc6.M0(2131745716, null), ur9.Z(mkd.g.a()), false, false);
                        return;
                    }
                } else {
                    xnb xnbVar = (xnb) view3;
                    if (i == 5) {
                        M0 = sc6.M0(2131745706, null);
                    } else {
                        M0 = sc6.M0(2131745709, null);
                    }
                    xnbVar.setText(M0);
                    return;
                }
            case 8:
                ky9 ky9Var = (ky9) this.d;
                nh4 nh4Var = ky9Var.K;
                int i9 = na9Var.f;
                View view4 = na9Var.a;
                if (i9 == 0) {
                    m65 m65Var = (m65) view4;
                    if (i == ky9Var.s) {
                        String M08 = sc6.M0(2131751301, null);
                        boolean equals = m65Var.getText().equals(M08);
                        boolean z9 = ky9Var.I;
                        if (equals) {
                            if (z9) {
                                M05 = sc6.M0(2131747152, null);
                            } else {
                                M05 = sc6.M0(2131745772, null);
                            }
                            boolean z10 = ky9Var.I;
                            ri riVar = m65Var.b;
                            riVar.c(M05, true, z10);
                            riVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = sc6.M0(2131747152, null);
                        } else {
                            M04 = sc6.M0(2131745772, null);
                        }
                        m65Var.b(M08, M04, new jy9(this));
                        return;
                    } else if (i == ky9Var.y) {
                        m65Var.b(sc6.M0(2131746081, null), sc6.M0(2131745215, null), new up8(this, (byte) 15));
                        return;
                    } else {
                        return;
                    }
                }
                y57 E = E(i);
                if (E != null) {
                    if (ky9Var.J.u() && i >= ky9Var.w && i < ky9Var.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        hy9 hy9Var = (hy9) view4;
                        nrb.h(pqb.d6, null, hy9Var);
                        mha mhaVar = hy9Var.a;
                        if (mhaVar.getMessage() == null) {
                            e12 = 0;
                        } else {
                            e12 = mhaVar.getMessage().e1();
                        }
                        mhaVar.c(E, true);
                        int e13 = mhaVar.getMessage().e1();
                        nh4Var.a = y57.B0(mhaVar.getMessage().k);
                        nh4Var.b = e13;
                        boolean d = ky9Var.J.d(nh4Var);
                        if (e12 == E.e1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        mhaVar.b(d, z6);
                        if (e12 != E.e1()) {
                            z8 = false;
                        }
                        if (mhaVar.P != z4) {
                            mhaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                mhaVar.Q = f;
                            }
                            mhaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        iha ihaVar = (iha) view4;
                        if (ihaVar.getMessage() == null) {
                            e1 = 0;
                        } else {
                            e1 = ihaVar.getMessage().e1();
                        }
                        ihaVar.f(E, true);
                        int e14 = ihaVar.getMessage().e1();
                        nh4Var.a = y57.B0(ihaVar.getMessage().k);
                        nh4Var.b = e14;
                        boolean d2 = ky9Var.J.d(nh4Var);
                        if (e1 == E.e1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ihaVar.e(d2, z5);
                        if (e1 != E.e1()) {
                            z8 = false;
                        }
                        if (ihaVar.e0 != z4) {
                            ihaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                ihaVar.f0 = f;
                            }
                            ihaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = na9Var.a;
                zy9 zy9Var = (zy9) this.d;
                ArrayList arrayList2 = zy9Var.r;
                if (i >= 0 && i < arrayList2.size()) {
                    wy9 wy9Var = (wy9) arrayList2.get(i);
                    yy9 yy9Var = (yy9) view5;
                    e79 e79Var = yy9Var.d;
                    if (e79Var != null && e79Var.equals(wy9Var.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = wy9Var.a.g();
                        tL_reactionCount.count = wy9Var.b;
                        zy9 zy9Var2 = yy9Var.s;
                        xy9 xy9Var2 = new xy9(yy9Var, zy9Var2.a, yy9Var, tL_reactionCount, zy9Var2.c);
                        yy9Var.a = xy9Var2;
                        xy9Var2.E.d(gl.M(29.0f), gl.M(100.0f));
                        xy9Var = yy9Var.a;
                        xy9Var.p = true;
                        xy9Var.R = true;
                    } else {
                        xy9Var = yy9Var.a;
                        xy9Var.v = wy9Var.b;
                    }
                    yy9Var.d = wy9Var.a;
                    if (!z7) {
                        xy9Var.e = xy9Var.z;
                    }
                    xy9Var.z = gl.M(44.33f);
                    yy9Var.a.t = !TextUtils.isEmpty(wy9Var.c);
                    xy9 xy9Var3 = yy9Var.a;
                    boolean z11 = xy9Var3.t;
                    gn gnVar = xy9Var3.F;
                    if (z11) {
                        gnVar.t(yv3.m(wy9Var.c, gnVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (gnVar != null) {
                        gnVar.t("", !z7, true);
                    }
                    yy9Var.a.getClass();
                    yy9Var.a.E.c(wy9Var.b, !z7);
                    xy9 xy9Var4 = yy9Var.a;
                    if (xy9Var4.E != null && (xy9Var4.v > 0 || xy9Var4.t)) {
                        float f2 = xy9Var4.z;
                        int ceil = (int) Math.ceil(my2Var.m);
                        if (yy9Var.a.t) {
                            f = 4.0f;
                        }
                        xy9 xy9Var5 = yy9Var.a;
                        xy9Var4.z = (int) (gl.M(f) + ceil + xy9Var5.F.d + f2);
                        xy9Var4 = xy9Var5;
                    }
                    if (z7) {
                        xy9Var4.e = xy9Var4.z;
                    }
                    xy9Var4.A = gl.M(28.0f);
                    xy9 xy9Var6 = yy9Var.a;
                    xy9Var6.o = yy9Var.e;
                    if (yy9Var.r) {
                        xy9Var6.a();
                    }
                    if (!z7) {
                        yy9Var.requestLayout();
                    }
                    yy9 yy9Var2 = (yy9) view5;
                    if (wy9Var.a.h != zy9Var.h) {
                        z8 = false;
                    }
                    yy9Var2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((kxa) this.d).N2;
                px0 px0Var = (px0) na9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (px0Var.a != i10) {
                    px0Var.a = i10;
                    px0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                c3c c3cVar = (c3c) na9Var.a;
                b3c b3cVar = (b3c) ((e3c) this.d).U.get(i);
                e3c e3cVar = c3cVar.s;
                de0 de0Var = c3cVar.a;
                b3c b3cVar2 = c3cVar.e;
                if (b3cVar2 == null || b3cVar2.a != b3cVar.a || !Objects.equals(b3cVar2.b, b3cVar.b)) {
                    z8 = false;
                }
                if (e3cVar.a0 >= 1.0f && e3cVar.k0 == null) {
                    c3cVar.setScaleX(1.0f);
                    c3cVar.setScaleY(1.0f);
                    c3cVar.setAlpha(1.0f);
                }
                c3cVar.e = b3cVar;
                if (!z8) {
                    de0Var.setAnimatedEmojiDrawable(null);
                    c3cVar.h = null;
                    c3cVar.n = 0;
                    if (b3cVar.a != 0) {
                        c3cVar.f = null;
                        de0Var.setVisibility(0);
                        vl vlVar = new vl(3, e3cVar.a, b3cVar.a);
                        c3cVar.h = vlVar;
                        de0Var.setAnimatedEmojiDrawable(vlVar);
                    } else {
                        if (b3cVar.b.booleanValue()) {
                            i2 = 2131743638;
                        } else {
                            i2 = 2131743637;
                        }
                        c3cVar.f = sc6.M0(i2, null);
                        de0Var.setVisibility(8);
                    }
                    c3cVar.setContentDescription(c3cVar.f);
                }
                c3cVar.a(z8);
                c3cVar.requestLayout();
                c3cVar.invalidate();
                return;
            default:
                ((tyc) na9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        kg5 kg5Var;
        int intValue;
        int i8;
        nn8 nn8Var;
        gpb gpbVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new na9(((qx0) obj).S1);
            case 1:
                mf3 mf3Var = (mf3) obj;
                if (i == 0) {
                    linearLayout = mf3Var.Y1;
                } else if (i == 2) {
                    View view2 = mf3Var.Z1;
                    z99 z99Var = new z99(-1, -2);
                    int i11 = mf3Var.u0;
                    ((ViewGroup.MarginLayoutParams) z99Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) z99Var).rightMargin = i11;
                    view2.setLayoutParams(z99Var);
                    linearLayout = view2;
                } else {
                    xnb xnbVar = new xnb(viewGroup.getContext());
                    xnbVar.setFixedSize(12);
                    int i12 = pqb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(pqb.w0(null, i12, false));
                    nrb.x(xnbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    in2 in2Var = new in2(colorDrawable, pqb.W0(viewGroup.getContext(), 2131231236, pqb.b7));
                    in2Var.x = true;
                    xnbVar.setBackgroundDrawable(in2Var);
                    linearLayout = xnbVar;
                }
                return new na9(linearLayout);
            case 2:
                v94 v94Var = (v94) obj;
                kqb kqbVar = v94Var.a;
                if (i == 0) {
                    view = new s94(v94Var, v94Var.getContext());
                } else if (i == 2) {
                    view = new wk4(v94Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = v94Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, que.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(gl.o());
                    nrb.X(textView, pqb.G6, kqbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, que.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    nrb.X(textView2, pqb.y6, kqbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, que.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return uv6.h(view, view, -1, -2);
            case 3:
                li4 li4Var = new li4(viewGroup.getContext(), ((oi4) obj).o2);
                ?? na9Var = new na9(li4Var);
                na9Var.v = li4Var;
                li4Var.setLayoutParams(new z99(-2, gl.M(30.0f)));
                return na9Var;
            case 4:
                g77 g77Var = new g77(viewGroup.getContext());
                g77Var.setLayoutParams(new z99(-1, gl.M(50.0f)));
                return new na9(g77Var);
            case 5:
                kqb kqbVar2 = ((vr7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            kg5 kg5Var2 = new kg5(context2, kqbVar2);
                            nrb.h(pqb.d6, kqbVar2, kg5Var2);
                            kg5Var = kg5Var2;
                        } else {
                            kg5Var = new efa(context2, (ck9) null);
                        }
                    } else {
                        o23 o23Var = new o23(70, kqbVar2, context2);
                        o23Var.d = (byte) 61;
                        nrb.h(pqb.d6, kqbVar2, o23Var);
                        kg5Var = o23Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    nrb.O(radioButton, pqb.g7, pqb.h7, kqbVar2);
                    boolean z = sc6.a0;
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
                    frameLayout3.addView(radioButton, que.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    xg2 xg2Var = new xg2(24, kqbVar2, context2);
                    frameLayout3.c = xg2Var;
                    int i15 = pqb.d6;
                    xg2Var.b(-1, i15, pqb.k7);
                    xg2Var.setDrawUnchecked(false);
                    xg2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = sc6.a0;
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
                    frameLayout3.addView(xg2Var, que.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    xg2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    nrb.X(textView3, pqb.G6, kqbVar2);
                    km8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (sc6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = sc6.a0;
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
                    frameLayout3.addView(textView3, que.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    nrb.h(i15, kqbVar2, frameLayout3);
                    kg5Var = frameLayout3;
                }
                return uv6.h(kg5Var, kg5Var, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                on8 on8Var = (on8) obj;
                View d1 = on8Var.d1(context3, i);
                if (d1 != null) {
                    return uv6.h(d1, d1, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    nn8Var = new nn8(this, context3, on8Var.J0);
                                } else {
                                    wnb wnbVar = new wnb(context3, on8Var.J0);
                                    wnbVar.setBackground(true);
                                    String M0 = sc6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = pqb.Xc;
                                    wnbVar.setText(gl.H2(gl.O2(M0, i19, 0, new Runnable(this) {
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
                                                    n01.u(((on8) ox0Var.d).o2.getParentActivity(), sc6.M0(2131743841, null));
                                                    return;
                                                default:
                                                    n01.u(((on8) ox0Var.d).o2.getParentActivity(), sc6.M0(2131746502, null));
                                                    return;
                                            }
                                        }
                                    }, null), gl.O2(sc6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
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
                                                    n01.u(((on8) ox0Var.d).o2.getParentActivity(), sc6.M0(2131743841, null));
                                                    return;
                                                default:
                                                    n01.u(((on8) ox0Var.d).o2.getParentActivity(), sc6.M0(2131746502, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    nn8Var = wnbVar;
                                }
                            } else {
                                nn8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            nn8Var = new z62(context3, (byte) 20);
                        }
                    } else {
                        int i20 = pqb.a7;
                        efa efaVar = new efa(context3, pqb.v0(i20, on8Var.J0), 0);
                        nrb.h(i20, on8Var.J0, efaVar);
                        nn8Var = efaVar;
                    }
                } else {
                    drb drbVar = new drb((byte) 10, context3, this);
                    on8Var.n2 = drbVar;
                    drbVar.setOrientation(1);
                    View view3 = on8Var.w2;
                    if (view3 == null) {
                        on8Var.m2 = new r94(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = pqb.Dk;
                        canvas.drawColor(en2.f(0.5f, pqb.v0(i21, on8Var.J0), pqb.v0(pqb.h5, on8Var.J0)));
                        on8Var.m2.setBackgroundBitmap(createBitmap);
                        vt4 vt4Var = on8Var.m2.b;
                        vt4Var.z = i21;
                        vt4Var.A = pqb.Ck;
                        vt4Var.b();
                        drbVar.addView(on8Var.m2, que.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) on8Var.w2.getParent()).removeView(on8Var.w2);
                        }
                        on8Var.a1(drbVar);
                    }
                    if (on8Var.I2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        on8Var.I2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = on8Var.p2;
                        if (num == null) {
                            intValue = pqb.v0(pqb.v6, on8Var.J0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        on8Var.J2 = new s76[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            on8Var.J2[i22] = new c21(context3, on8Var.J0, (byte) 5);
                            s76 s76Var = on8Var.J2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            s76Var.setVisibility(i8);
                            on8Var.J2[i22].setTextSize(1, 16.0f);
                            on8Var.J2[i22].setTypeface(gl.o());
                            on8Var.J2[i22].setGravity(1);
                            nrb.X(on8Var.J2[i22], pqb.G6, on8Var.J0);
                            nrb.G(on8Var.J2[i22], pqb.J6, on8Var.J0);
                            on8Var.I2.addView(on8Var.J2[i22], que.c(-2.0f, -1));
                        }
                    }
                    if (on8Var.I2.getParent() != null) {
                        ((ViewGroup) on8Var.I2.getParent()).removeView(on8Var.I2);
                    }
                    drbVar.addView(on8Var.I2, que.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (on8Var.K2 == null) {
                        s76 s76Var2 = new s76(on8Var.getContext(), on8Var.J0);
                        on8Var.K2 = s76Var2;
                        s76Var2.setTextSize(1, 14.0f);
                        on8Var.K2.setGravity(1);
                        nrb.X(on8Var.K2, pqb.G6, on8Var.J0);
                        nrb.G(on8Var.K2, pqb.J6, on8Var.J0);
                    }
                    if (on8Var.K2.getParent() != null) {
                        ((ViewGroup) on8Var.K2.getParent()).removeView(on8Var.K2);
                    }
                    drbVar.addView(on8Var.K2, que.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    on8Var.f1(false);
                    on8Var.l2 = new ub(context3, (byte) 5);
                    f36 f36Var = new f36((byte) 14, context3, this);
                    f36Var.setClipChildren(false);
                    f36Var.addView(on8Var.l2);
                    f36Var.addView(drbVar);
                    r94 r94Var = on8Var.m2;
                    nn8Var = f36Var;
                    if (r94Var != null) {
                        r94Var.setStarParticlesView(on8Var.l2);
                        nn8Var = f36Var;
                    }
                }
                nn8Var.setLayoutParams(new z99(-1, -2));
                on8Var.Z0(i, nn8Var);
                return new na9(nn8Var);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    gpbVar = new kg5(context4);
                } else if (i == 1) {
                    gpbVar = new lnb(context4);
                } else if (i == 2) {
                    gpb gpbVar2 = new gpb(context4);
                    gpbVar2.setCanDisable(true);
                    gpbVar = gpbVar2;
                } else {
                    gpbVar = new xnb(context4);
                }
                gpbVar.setLayoutParams(new z99(-1, -2));
                return new na9(gpbVar);
            case 8:
                if (i == 0) {
                    frameLayout = new m65(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    mha mhaVar = new mha(2, null, context5);
                    frameLayout5.a = mhaVar;
                    mhaVar.r.setVisibility(8);
                    frameLayout5.addView(mhaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new iha(viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new z99(-1, -2));
                return new na9(frameLayout);
            case 9:
                zy9 zy9Var = (zy9) obj;
                return new na9(new yy9(zy9Var, zy9Var.getContext()));
            case 10:
                ?? view4 = new View(((kxa) obj).getContext());
                view4.a = 0;
                return new na9(view4);
            case 11:
                c3c c3cVar = new c3c((e3c) obj, viewGroup.getContext());
                c3cVar.setLayoutParams(new z99(-2, -1));
                return new na9(c3cVar);
            default:
                yyc yycVar = (yyc) obj;
                return new na9(new tyc(yycVar.F, yycVar.c));
        }
    }

    @Override
    public final void y(na9 na9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                zy9 zy9Var = (zy9) this.d;
                ArrayList arrayList = zy9Var.r;
                int b = na9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    yy9 yy9Var = (yy9) na9Var.a;
                    if (((wy9) arrayList.get(b)).a.h == zy9Var.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yy9Var.a(z, false);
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

    private final void F(na9 na9Var, int i) {
    }

    private final void G(na9 na9Var, int i) {
    }
}
