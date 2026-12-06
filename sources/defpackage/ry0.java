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
public final class ry0 extends be9 {
    public final byte c;
    public final Object d;

    public ry0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = ef9Var.f;
                if (i != 0 && i != 2) {
                    return false;
                }
                return true;
            case 6:
                if (ef9Var.f != 1) {
                    return false;
                }
                return true;
            case 7:
                int b = ef9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
            case 8:
                int i2 = ef9Var.f;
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

    public final k97 E(int i) {
        c3a c3aVar = (c3a) this.d;
        int i2 = c3aVar.w;
        if (i >= i2 && i < c3aVar.x) {
            return (k97) c3aVar.e.get(i - i2);
        }
        int i3 = c3aVar.E;
        if (i >= i3 && i < c3aVar.F) {
            return (k97) c3aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((m2b) this.d).J2;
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
                if (((hh3) obj).X1.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((qb4) obj).d.size();
            case 3:
                return ((zk4) obj).g3.size();
            case 4:
                return ((ua7) obj).c.size();
            case 5:
                return ((pw7) obj).h;
            case 6:
                return ((gs8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((c3a) obj).r;
            case 9:
                return ((r3a) obj).r.size();
            case 10:
                return ((m2b) obj).J2.length;
            case 11:
                return ((f8c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        nw7 nw7Var;
        switch (this.c) {
            case 5:
                pw7 pw7Var = (pw7) this.d;
                int i2 = pw7Var.E;
                if (i >= i2 && i < pw7Var.F) {
                    nw7Var = (nw7) pw7Var.b.get(i - i2);
                } else {
                    int i3 = pw7Var.n;
                    if (i >= i3 && i < pw7Var.r) {
                        nw7Var = (nw7) pw7Var.a.get(i - i3);
                    } else {
                        nw7Var = null;
                    }
                }
                if (nw7Var != null) {
                    return nw7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == pw7Var.y) {
                    return 2L;
                }
                if (i == pw7Var.s) {
                    return 3L;
                }
                if (i == pw7Var.w) {
                    return 4L;
                }
                if (i == pw7Var.x) {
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
                return ((ob4) ((qb4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                pw7 pw7Var = (pw7) obj;
                if (i < pw7Var.E || i >= pw7Var.F) {
                    if (i == 0 || i == pw7Var.y) {
                        return 1;
                    }
                    if (i == pw7Var.s) {
                        return 2;
                    }
                    if (i == pw7Var.w || i == pw7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                gs8 gs8Var = (gs8) obj;
                if (i != gs8Var.X1) {
                    if (i >= gs8Var.Y1 && i < gs8Var.Z1) {
                        return gs8Var.V0();
                    }
                    if (i >= gs8Var.a2 && i < gs8Var.b2) {
                        return 1;
                    }
                    if (i == gs8Var.c2) {
                        return 2;
                    }
                    if (i == gs8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == gs8Var.e2) {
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
                c3a c3aVar = (c3a) obj;
                if (i == c3aVar.s || i == c3aVar.y) {
                    return 0;
                }
                k97 E = E(i);
                if (E != null && E.J3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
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
        p3a p3aVar;
        f03 f03Var;
        int i2;
        float f = 0.0f;
        nw7 nw7Var = null;
        boolean z8 = true;
        switch (this.c) {
            case 0:
            case 1:
                return;
            case 2:
                qb4 qb4Var = (qb4) this.d;
                ArrayList arrayList = qb4Var.d;
                if (((ob4) arrayList.get(i)).a == 1) {
                    pb4 pb4Var = (pb4) ef9Var.a;
                    pb4Var.c.setColorFilter(new PorterDuffColorFilter(qb4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    pb4Var.c.setImageDrawable(qb4Var.getContext().getDrawable(((ob4) arrayList.get(i)).b));
                    pb4Var.a.setText(((ob4) arrayList.get(i)).c);
                    pb4Var.b.setText(((ob4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((yk4) ef9Var).v.setData((xk4) ((zk4) this.d).g3.get(i));
                return;
            case 4:
                ua7 ua7Var = (ua7) this.d;
                ((ta7) ef9Var.a).a((TLObject) ua7Var.c.get(i), ((Integer) ua7Var.b.get(i)).intValue(), false);
                return;
            case 5:
                pw7 pw7Var = (pw7) this.d;
                nvb nvbVar = pw7Var.f;
                int i3 = ef9Var.f;
                View view = ef9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            h43 h43Var = (h43) view;
                            Drawable drawable = h43Var.getContext().getResources().getDrawable(2131232583);
                            Drawable drawable2 = h43Var.getContext().getResources().getDrawable(2131232584);
                            int i4 = svb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            qwb.x(h43Var, drawable, i4, nvbVar, mode);
                            qwb.x(h43Var, drawable2, svb.k7, nvbVar, mode);
                            uo2 uo2Var = new uo2(drawable, drawable2);
                            h43Var.a.l(fg6.M0(2131743400, null), false);
                            h43Var.b.setImageDrawable(uo2Var);
                            h43Var.c = false;
                            return;
                        }
                        return;
                    }
                    vj5 vj5Var = (vj5) view;
                    if (i == 0) {
                        vj5Var.setText(fg6.M0(2131743806, null));
                        return;
                    } else if (i == pw7Var.y) {
                        vj5Var.setText(fg6.M0(2131743884, null));
                        return;
                    } else {
                        return;
                    }
                }
                ow7 ow7Var = (ow7) view;
                int i5 = pw7Var.E;
                if (i >= i5 && i < pw7Var.F) {
                    nw7Var = (nw7) pw7Var.b.get(i - i5);
                }
                int i6 = pw7Var.n;
                if (i >= i6 && i < pw7Var.r) {
                    nw7Var = (nw7) pw7Var.a.get(i - i6);
                }
                if (nw7Var != null) {
                    if (ow7Var.e == nw7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (nw7Var == pw7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (pw7Var.J.get(nw7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ow7Var.e = nw7Var;
                    ow7Var.a.setText(nw7Var.f);
                    if (i == pw7Var.F - 1) {
                        z8 = false;
                    }
                    ow7Var.d = z8;
                    ow7Var.b.a(z2, z);
                    ow7Var.c.a(z3, z);
                    return;
                }
                return;
            case 6:
                View view2 = ef9Var.a;
                gs8 gs8Var = (gs8) this.d;
                int i7 = gs8Var.a2;
                if (i >= i7 && i < gs8Var.b2) {
                    ur8 ur8Var = (ur8) view2;
                    ps8 ps8Var = (ps8) gs8Var.O1.get(i - i7);
                    if (i == gs8Var.b2 - 1) {
                        z8 = false;
                    }
                    ur8Var.a(ps8Var, z8);
                    return;
                } else if (i >= gs8Var.Y1 && i < gs8Var.Z1) {
                    gs8Var.W0(view2);
                    return;
                } else {
                    return;
                }
            case 7:
                int i8 = ef9Var.f;
                if (i8 == 0) {
                    vj5 vj5Var2 = (vj5) ef9Var.a;
                    if (i == 0) {
                        M03 = fg6.M0(2131745660, null);
                    } else {
                        M03 = fg6.M0(2131745664, null);
                    }
                    vj5Var2.setText(M03);
                    return;
                }
                View view3 = ef9Var.a;
                if (i8 == 1) {
                    String M06 = fg6.M0(2131745663, null);
                    ln0 ln0Var = eqd.g;
                    ln0Var.a();
                    ((osb) view3).f(M06, ln0Var.d, false);
                    return;
                } else if (i8 == 2) {
                    iub iubVar = (iub) view3;
                    if (i == 1) {
                        iubVar.c(fg6.M0(2131745658, null), to9.l(new StringBuilder(), ((hw9) eqd.c.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = fg6.M0(2131745668, null);
                        dw9 dw9Var = (dw9) eqd.d.a();
                        if (dw9Var == dw9.a) {
                            M02 = fg6.M0(2131745667, null);
                        } else if (dw9Var == dw9.b) {
                            M02 = fg6.M0(2131745665, null);
                        } else {
                            M02 = fg6.M0(2131745666, null);
                        }
                        iubVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        iubVar.c(fg6.M0(2131745661, null), to9.l(new StringBuilder(), ((ew9) eqd.e.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        iubVar.c(fg6.M0(2131745669, null), mw9.b0(eqd.f.a()), false, false);
                        return;
                    }
                } else {
                    atb atbVar = (atb) view3;
                    if (i == 5) {
                        M0 = fg6.M0(2131745659, null);
                    } else {
                        M0 = fg6.M0(2131745662, null);
                    }
                    atbVar.setText(M0);
                    return;
                }
            case 8:
                c3a c3aVar = (c3a) this.d;
                yj4 yj4Var = c3aVar.K;
                int i9 = ef9Var.f;
                View view4 = ef9Var.a;
                if (i9 == 0) {
                    w95 w95Var = (w95) view4;
                    if (i == c3aVar.s) {
                        String M08 = fg6.M0(2131751302, null);
                        boolean equals = w95Var.getText().equals(M08);
                        boolean z9 = c3aVar.I;
                        if (equals) {
                            if (z9) {
                                M05 = fg6.M0(2131747108, null);
                            } else {
                                M05 = fg6.M0(2131745725, null);
                            }
                            boolean z10 = c3aVar.I;
                            gj gjVar = w95Var.b;
                            gjVar.c(M05, true, z10);
                            gjVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = fg6.M0(2131747108, null);
                        } else {
                            M04 = fg6.M0(2131745725, null);
                        }
                        w95Var.b(M08, M04, new b3a(this));
                        return;
                    } else if (i == c3aVar.y) {
                        w95Var.b(fg6.M0(2131746037, null), fg6.M0(2131745168, null), new gu8(this, (byte) 16));
                        return;
                    } else {
                        return;
                    }
                }
                k97 E = E(i);
                if (E != null) {
                    if (c3aVar.J.v() && i >= c3aVar.w && i < c3aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        z2a z2aVar = (z2a) view4;
                        qwb.h(svb.d6, null, z2aVar);
                        hma hmaVar = z2aVar.a;
                        if (hmaVar.getMessage() == null) {
                            f12 = 0;
                        } else {
                            f12 = hmaVar.getMessage().f1();
                        }
                        hmaVar.c(E, true);
                        int f13 = hmaVar.getMessage().f1();
                        yj4Var.a = k97.B0(hmaVar.getMessage().k);
                        yj4Var.b = f13;
                        boolean e = c3aVar.J.e(yj4Var);
                        if (f12 == E.f1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        hmaVar.b(e, z6);
                        if (f12 != E.f1()) {
                            z8 = false;
                        }
                        if (hmaVar.P != z4) {
                            hmaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                hmaVar.Q = f;
                            }
                            hmaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        cma cmaVar = (cma) view4;
                        if (cmaVar.getMessage() == null) {
                            f1 = 0;
                        } else {
                            f1 = cmaVar.getMessage().f1();
                        }
                        cmaVar.f(E, true);
                        int f14 = cmaVar.getMessage().f1();
                        yj4Var.a = k97.B0(cmaVar.getMessage().k);
                        yj4Var.b = f14;
                        boolean e2 = c3aVar.J.e(yj4Var);
                        if (f1 == E.f1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        cmaVar.e(e2, z5);
                        if (f1 != E.f1()) {
                            z8 = false;
                        }
                        if (cmaVar.e0 != z4) {
                            cmaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                cmaVar.f0 = f;
                            }
                            cmaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = ef9Var.a;
                r3a r3aVar = (r3a) this.d;
                ArrayList arrayList2 = r3aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    o3a o3aVar = (o3a) arrayList2.get(i);
                    q3a q3aVar = (q3a) view5;
                    wb9 wb9Var = q3aVar.d;
                    if (wb9Var != null && wb9Var.equals(o3aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = o3aVar.a.g();
                        tL_reactionCount.count = o3aVar.b;
                        r3a r3aVar2 = q3aVar.s;
                        p3a p3aVar2 = new p3a(q3aVar, r3aVar2.a, q3aVar, tL_reactionCount, r3aVar2.c);
                        q3aVar.a = p3aVar2;
                        p3aVar2.E.d(ul.M(29.0f), ul.M(100.0f));
                        p3aVar = q3aVar.a;
                        p3aVar.p = true;
                        p3aVar.R = true;
                    } else {
                        p3aVar = q3aVar.a;
                        p3aVar.v = o3aVar.b;
                    }
                    q3aVar.d = o3aVar.a;
                    if (!z7) {
                        p3aVar.e = p3aVar.z;
                    }
                    p3aVar.z = ul.M(44.33f);
                    q3aVar.a.t = !TextUtils.isEmpty(o3aVar.c);
                    p3a p3aVar3 = q3aVar.a;
                    boolean z11 = p3aVar3.t;
                    zn znVar = p3aVar3.F;
                    if (z11) {
                        znVar.t(yx3.m(o3aVar.c, znVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (znVar != null) {
                        znVar.t("", !z7, true);
                    }
                    q3aVar.a.getClass();
                    q3aVar.a.E.c(o3aVar.b, !z7);
                    p3a p3aVar4 = q3aVar.a;
                    if (p3aVar4.E != null && (p3aVar4.v > 0 || p3aVar4.t)) {
                        float f2 = p3aVar4.z;
                        int ceil = (int) Math.ceil(f03Var.m);
                        if (q3aVar.a.t) {
                            f = 4.0f;
                        }
                        p3a p3aVar5 = q3aVar.a;
                        p3aVar4.z = (int) (ul.M(f) + ceil + p3aVar5.F.d + f2);
                        p3aVar4 = p3aVar5;
                    }
                    if (z7) {
                        p3aVar4.e = p3aVar4.z;
                    }
                    p3aVar4.A = ul.M(28.0f);
                    p3a p3aVar6 = q3aVar.a;
                    p3aVar6.o = q3aVar.e;
                    if (q3aVar.r) {
                        p3aVar6.a();
                    }
                    if (!z7) {
                        q3aVar.requestLayout();
                    }
                    q3a q3aVar2 = (q3a) view5;
                    if (o3aVar.a.h != r3aVar.h) {
                        z8 = false;
                    }
                    q3aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((m2b) this.d).J2;
                sy0 sy0Var = (sy0) ef9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (sy0Var.a != i10) {
                    sy0Var.a = i10;
                    sy0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                d8c d8cVar = (d8c) ef9Var.a;
                c8c c8cVar = (c8c) ((f8c) this.d).U.get(i);
                f8c f8cVar = d8cVar.s;
                gf0 gf0Var = d8cVar.a;
                c8c c8cVar2 = d8cVar.e;
                if (c8cVar2 == null || c8cVar2.a != c8cVar.a || !Objects.equals(c8cVar2.b, c8cVar.b)) {
                    z8 = false;
                }
                if (f8cVar.a0 >= 1.0f && f8cVar.k0 == null) {
                    d8cVar.setScaleX(1.0f);
                    d8cVar.setScaleY(1.0f);
                    d8cVar.setAlpha(1.0f);
                }
                d8cVar.e = c8cVar;
                if (!z8) {
                    gf0Var.setAnimatedEmojiDrawable(null);
                    d8cVar.h = null;
                    d8cVar.n = 0;
                    if (c8cVar.a != 0) {
                        d8cVar.f = null;
                        gf0Var.setVisibility(0);
                        jm jmVar = new jm(3, f8cVar.a, c8cVar.a);
                        d8cVar.h = jmVar;
                        gf0Var.setAnimatedEmojiDrawable(jmVar);
                    } else {
                        if (c8cVar.b.booleanValue()) {
                            i2 = 2131743588;
                        } else {
                            i2 = 2131743587;
                        }
                        d8cVar.f = fg6.M0(i2, null);
                        gf0Var.setVisibility(8);
                    }
                    d8cVar.setContentDescription(d8cVar.f);
                }
                d8cVar.a(z8);
                d8cVar.requestLayout();
                d8cVar.invalidate();
                return;
            default:
                ((j4d) ef9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        vj5 vj5Var;
        int intValue;
        int i8;
        fs8 fs8Var;
        iub iubVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new ef9(((ty0) obj).O1);
            case 1:
                hh3 hh3Var = (hh3) obj;
                if (i == 0) {
                    linearLayout = hh3Var.U1;
                } else if (i == 2) {
                    View view2 = hh3Var.V1;
                    qe9 qe9Var = new qe9(-1, -2);
                    int i11 = hh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) qe9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) qe9Var).rightMargin = i11;
                    view2.setLayoutParams(qe9Var);
                    linearLayout = view2;
                } else {
                    atb atbVar = new atb(viewGroup.getContext());
                    atbVar.setFixedSize(12);
                    int i12 = svb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(svb.x0(null, i12, false));
                    qwb.x(atbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    uo2 uo2Var = new uo2(colorDrawable, svb.X0(viewGroup.getContext(), 2131231236, svb.b7));
                    uo2Var.x = true;
                    atbVar.setBackgroundDrawable(uo2Var);
                    linearLayout = atbVar;
                }
                return new ef9(linearLayout);
            case 2:
                qb4 qb4Var = (qb4) obj;
                nvb nvbVar = qb4Var.a;
                if (i == 0) {
                    view = new nb4(qb4Var, qb4Var.getContext());
                } else if (i == 2) {
                    view = new en4(qb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = qb4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, n0f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(ul.o());
                    qwb.X(textView, svb.G6, nvbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, n0f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    qwb.X(textView2, svb.y6, nvbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, n0f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return ez6.h(view, view, -1, -2);
            case 3:
                wk4 wk4Var = new wk4(viewGroup.getContext(), ((zk4) obj).o2);
                ?? ef9Var = new ef9(wk4Var);
                ef9Var.v = wk4Var;
                wk4Var.setLayoutParams(new qe9(-2, ul.M(30.0f)));
                return ef9Var;
            case 4:
                ta7 ta7Var = new ta7(viewGroup.getContext());
                ta7Var.setLayoutParams(new qe9(-1, ul.M(50.0f)));
                return new ef9(ta7Var);
            case 5:
                nvb nvbVar2 = ((pw7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            vj5 vj5Var2 = new vj5(context2, nvbVar2);
                            qwb.h(svb.d6, nvbVar2, vj5Var2);
                            vj5Var = vj5Var2;
                        } else {
                            vj5Var = new xja(context2, (to9) null);
                        }
                    } else {
                        h43 h43Var = new h43(70, nvbVar2, context2);
                        h43Var.d = (byte) 61;
                        qwb.h(svb.d6, nvbVar2, h43Var);
                        vj5Var = h43Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(ul.M(20.0f));
                    qwb.O(radioButton, svb.g7, svb.h7, nvbVar2);
                    boolean z = fg6.a0;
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
                    frameLayout3.addView(radioButton, n0f.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    ii2 ii2Var = new ii2(24, nvbVar2, context2);
                    frameLayout3.c = ii2Var;
                    int i15 = svb.d6;
                    ii2Var.b(-1, i15, svb.k7);
                    ii2Var.setDrawUnchecked(false);
                    ii2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = fg6.a0;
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
                    frameLayout3.addView(ii2Var, n0f.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    ii2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    qwb.X(textView3, svb.G6, nvbVar2);
                    er8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (fg6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = fg6.a0;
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
                    frameLayout3.addView(textView3, n0f.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    qwb.h(i15, nvbVar2, frameLayout3);
                    vj5Var = frameLayout3;
                }
                return ez6.h(vj5Var, vj5Var, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                gs8 gs8Var = (gs8) obj;
                View X0 = gs8Var.X0(context3, i);
                if (X0 != null) {
                    return ez6.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    fs8Var = new fs8(this, context3, gs8Var.H0);
                                } else {
                                    zsb zsbVar = new zsb(context3, gs8Var.H0);
                                    zsbVar.setBackground(true);
                                    String M0 = fg6.M0(2131749444, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = svb.Xc;
                                    zsbVar.setText(ul.I2(ul.P2(M0, i19, 0, new Runnable(this) {
                                        public final ry0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            ry0 ry0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    q11.u(((gs8) ry0Var.d).k2.getParentActivity(), fg6.M0(2131743791, null));
                                                    return;
                                                default:
                                                    q11.u(((gs8) ry0Var.d).k2.getParentActivity(), fg6.M0(2131746458, null));
                                                    return;
                                            }
                                        }
                                    }, null), ul.P2(fg6.M0(2131749445, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final ry0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            ry0 ry0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    q11.u(((gs8) ry0Var.d).k2.getParentActivity(), fg6.M0(2131743791, null));
                                                    return;
                                                default:
                                                    q11.u(((gs8) ry0Var.d).k2.getParentActivity(), fg6.M0(2131746458, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    fs8Var = zsbVar;
                                }
                            } else {
                                fs8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            fs8Var = new m82(context3, (byte) 20);
                        }
                    } else {
                        int i20 = svb.a7;
                        xja xjaVar = new xja(context3, svb.w0(i20, gs8Var.H0), 0);
                        qwb.h(i20, gs8Var.H0, xjaVar);
                        fs8Var = xjaVar;
                    }
                } else {
                    gwb gwbVar = new gwb((byte) 10, context3, this);
                    gs8Var.j2 = gwbVar;
                    gwbVar.setOrientation(1);
                    View view3 = gs8Var.s2;
                    if (view3 == null) {
                        gs8Var.i2 = new mb4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = svb.Bk;
                        canvas.drawColor(qo2.f(0.5f, svb.w0(i21, gs8Var.H0), svb.w0(svb.h5, gs8Var.H0)));
                        gs8Var.i2.setBackgroundBitmap(createBitmap);
                        ew4 ew4Var = gs8Var.i2.b;
                        ew4Var.z = i21;
                        ew4Var.A = svb.Ak;
                        ew4Var.b();
                        gwbVar.addView(gs8Var.i2, n0f.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) gs8Var.s2.getParent()).removeView(gs8Var.s2);
                        }
                        gs8Var.U0(gwbVar);
                    }
                    if (gs8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        gs8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = gs8Var.l2;
                        if (num == null) {
                            intValue = svb.w0(svb.v6, gs8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        gs8Var.F2 = new db6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            gs8Var.F2[i22] = new f31(context3, gs8Var.H0, (byte) 5);
                            db6 db6Var = gs8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            db6Var.setVisibility(i8);
                            gs8Var.F2[i22].setTextSize(1, 16.0f);
                            gs8Var.F2[i22].setTypeface(ul.o());
                            gs8Var.F2[i22].setGravity(1);
                            qwb.X(gs8Var.F2[i22], svb.G6, gs8Var.H0);
                            qwb.G(gs8Var.F2[i22], svb.J6, gs8Var.H0);
                            gs8Var.E2.addView(gs8Var.F2[i22], n0f.c(-2.0f, -1));
                        }
                    }
                    if (gs8Var.E2.getParent() != null) {
                        ((ViewGroup) gs8Var.E2.getParent()).removeView(gs8Var.E2);
                    }
                    gwbVar.addView(gs8Var.E2, n0f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (gs8Var.G2 == null) {
                        db6 db6Var2 = new db6(gs8Var.getContext(), gs8Var.H0);
                        gs8Var.G2 = db6Var2;
                        db6Var2.setTextSize(1, 14.0f);
                        gs8Var.G2.setGravity(1);
                        qwb.X(gs8Var.G2, svb.G6, gs8Var.H0);
                        qwb.G(gs8Var.G2, svb.J6, gs8Var.H0);
                    }
                    if (gs8Var.G2.getParent() != null) {
                        ((ViewGroup) gs8Var.G2.getParent()).removeView(gs8Var.G2);
                    }
                    gwbVar.addView(gs8Var.G2, n0f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    gs8Var.Z0(false);
                    gs8Var.h2 = new xb(context3, (byte) 5);
                    p66 p66Var = new p66((byte) 14, context3, this);
                    p66Var.setClipChildren(false);
                    p66Var.addView(gs8Var.h2);
                    p66Var.addView(gwbVar);
                    mb4 mb4Var = gs8Var.i2;
                    fs8Var = p66Var;
                    if (mb4Var != null) {
                        mb4Var.setStarParticlesView(gs8Var.h2);
                        fs8Var = p66Var;
                    }
                }
                fs8Var.setLayoutParams(new qe9(-1, -2));
                gs8Var.T0(i, fs8Var);
                return new ef9(fs8Var);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    iubVar = new vj5(context4);
                } else if (i == 1) {
                    iubVar = new osb(context4);
                } else if (i == 2) {
                    iub iubVar2 = new iub(context4);
                    iubVar2.setCanDisable(true);
                    iubVar = iubVar2;
                } else {
                    iubVar = new atb(context4);
                }
                iubVar.setLayoutParams(new qe9(-1, -2));
                return new ef9(iubVar);
            case 8:
                if (i == 0) {
                    frameLayout = new w95(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    hma hmaVar = new hma(2, null, context5);
                    frameLayout5.a = hmaVar;
                    hmaVar.r.setVisibility(8);
                    frameLayout5.addView(hmaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new cma(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new qe9(-1, -2));
                return new ef9(frameLayout);
            case 9:
                r3a r3aVar = (r3a) obj;
                return new ef9(new q3a(r3aVar, r3aVar.getContext()));
            case 10:
                ?? view4 = new View(((m2b) obj).getContext());
                view4.a = 0;
                return new ef9(view4);
            case 11:
                d8c d8cVar = new d8c((f8c) obj, viewGroup.getContext());
                d8cVar.setLayoutParams(new qe9(-2, -1));
                return new ef9(d8cVar);
            default:
                o4d o4dVar = (o4d) obj;
                return new ef9(new j4d(o4dVar.F, o4dVar.c));
        }
    }

    @Override
    public final void y(ef9 ef9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                r3a r3aVar = (r3a) this.d;
                ArrayList arrayList = r3aVar.r;
                int b = ef9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    q3a q3aVar = (q3a) ef9Var.a;
                    if (((o3a) arrayList.get(b)).a.h == r3aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q3aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ry0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(ef9 ef9Var, int i) {
    }

    private final void G(ef9 ef9Var, int i) {
    }
}
