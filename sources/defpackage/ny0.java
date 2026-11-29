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
public final class ny0 extends t99 {
    public final byte c;
    public final Object d;

    public ny0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = xa9Var.f;
                if (i != 0 && i != 2) {
                    return false;
                }
                return true;
            case 6:
                if (xa9Var.f != 1) {
                    return false;
                }
                return true;
            case 7:
                int b = xa9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
            case 8:
                int i2 = xa9Var.f;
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

    public final s67 E(int i) {
        sy9 sy9Var = (sy9) this.d;
        int i2 = sy9Var.w;
        if (i >= i2 && i < sy9Var.x) {
            return (s67) sy9Var.e.get(i - i2);
        }
        int i3 = sy9Var.E;
        if (i >= i3 && i < sy9Var.F) {
            return (s67) sy9Var.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((sxa) this.d).N2;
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
                if (((mg3) obj).b2.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((pa4) obj).d.size();
            case 3:
                return ((xi4) obj).f3.size();
            case 4:
                return ((b87) obj).c.size();
            case 5:
                return ((gs7) obj).h;
            case 6:
                return ((wn8) obj).a2;
            case 7:
                return 6;
            case 8:
                return ((sy9) obj).r;
            case 9:
                return ((iz9) obj).r.size();
            case 10:
                return ((sxa) obj).N2.length;
            case 11:
                return ((o3c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        es7 es7Var;
        switch (this.c) {
            case 5:
                gs7 gs7Var = (gs7) this.d;
                int i2 = gs7Var.E;
                if (i >= i2 && i < gs7Var.F) {
                    es7Var = (es7) gs7Var.b.get(i - i2);
                } else {
                    int i3 = gs7Var.n;
                    if (i >= i3 && i < gs7Var.r) {
                        es7Var = (es7) gs7Var.a.get(i - i3);
                    } else {
                        es7Var = null;
                    }
                }
                if (es7Var != null) {
                    return es7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == gs7Var.y) {
                    return 2L;
                }
                if (i == gs7Var.s) {
                    return 3L;
                }
                if (i == gs7Var.w) {
                    return 4L;
                }
                if (i == gs7Var.x) {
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
                return ((na4) ((pa4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                gs7 gs7Var = (gs7) obj;
                if (i < gs7Var.E || i >= gs7Var.F) {
                    if (i == 0 || i == gs7Var.y) {
                        return 1;
                    }
                    if (i == gs7Var.s) {
                        return 2;
                    }
                    if (i == gs7Var.w || i == gs7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                wn8 wn8Var = (wn8) obj;
                if (i != wn8Var.b2) {
                    if (i >= wn8Var.c2 && i < wn8Var.d2) {
                        return wn8Var.b1();
                    }
                    if (i >= wn8Var.e2 && i < wn8Var.f2) {
                        return 1;
                    }
                    if (i == wn8Var.g2) {
                        return 2;
                    }
                    if (i == wn8Var.h2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == wn8Var.i2) {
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
                sy9 sy9Var = (sy9) obj;
                if (i == sy9Var.s || i == sy9Var.y) {
                    return 0;
                }
                s67 E = E(i);
                if (E != null && E.I3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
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
        gz9 gz9Var;
        jz2 jz2Var;
        int i2;
        float f = 0.0f;
        es7 es7Var = null;
        boolean z8 = true;
        switch (this.c) {
            case 0:
            case 1:
                return;
            case 2:
                pa4 pa4Var = (pa4) this.d;
                ArrayList arrayList = pa4Var.d;
                if (((na4) arrayList.get(i)).a == 1) {
                    oa4 oa4Var = (oa4) xa9Var.a;
                    oa4Var.c.setColorFilter(new PorterDuffColorFilter(pa4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    oa4Var.c.setImageDrawable(pa4Var.getContext().getDrawable(((na4) arrayList.get(i)).b));
                    oa4Var.a.setText(((na4) arrayList.get(i)).c);
                    oa4Var.b.setText(((na4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((wi4) xa9Var).v.setData((vi4) ((xi4) this.d).f3.get(i));
                return;
            case 4:
                b87 b87Var = (b87) this.d;
                ((a87) xa9Var.a).a((TLObject) b87Var.c.get(i), ((Integer) b87Var.b.get(i)).intValue(), false);
                return;
            case 5:
                gs7 gs7Var = (gs7) this.d;
                wqb wqbVar = gs7Var.f;
                int i3 = xa9Var.f;
                View view = xa9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            l33 l33Var = (l33) view;
                            Drawable drawable = l33Var.getContext().getResources().getDrawable(2131232576);
                            Drawable drawable2 = l33Var.getContext().getResources().getDrawable(2131232577);
                            int i4 = brb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            asb.x(l33Var, drawable, i4, wqbVar, mode);
                            asb.x(l33Var, drawable2, brb.k7, wqbVar, mode);
                            go2 go2Var = new go2(drawable, drawable2);
                            l33Var.a.l(nd6.M0(2131743426, null), false);
                            l33Var.b.setImageDrawable(go2Var);
                            l33Var.c = false;
                            return;
                        }
                        return;
                    }
                    fh5 fh5Var = (fh5) view;
                    if (i == 0) {
                        fh5Var.setText(nd6.M0(2131743832, null));
                        return;
                    } else if (i == gs7Var.y) {
                        fh5Var.setText(nd6.M0(2131743910, null));
                        return;
                    } else {
                        return;
                    }
                }
                fs7 fs7Var = (fs7) view;
                int i5 = gs7Var.E;
                if (i >= i5 && i < gs7Var.F) {
                    es7Var = (es7) gs7Var.b.get(i - i5);
                }
                int i6 = gs7Var.n;
                if (i >= i6 && i < gs7Var.r) {
                    es7Var = (es7) gs7Var.a.get(i - i6);
                }
                if (es7Var != null) {
                    if (fs7Var.e == es7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (es7Var == gs7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (gs7Var.J.get(es7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    fs7Var.e = es7Var;
                    fs7Var.a.setText(es7Var.f);
                    if (i == gs7Var.F - 1) {
                        z8 = false;
                    }
                    fs7Var.d = z8;
                    fs7Var.b.a(z2, z);
                    fs7Var.c.a(z3, z);
                    return;
                }
                return;
            case 6:
                View view2 = xa9Var.a;
                wn8 wn8Var = (wn8) this.d;
                int i7 = wn8Var.e2;
                if (i >= i7 && i < wn8Var.f2) {
                    kn8 kn8Var = (kn8) view2;
                    fo8 fo8Var = (fo8) wn8Var.S1.get(i - i7);
                    if (i == wn8Var.f2 - 1) {
                        z8 = false;
                    }
                    kn8Var.a(fo8Var, z8);
                    return;
                } else if (i >= wn8Var.c2 && i < wn8Var.d2) {
                    wn8Var.c1(view2);
                    return;
                } else {
                    return;
                }
            case 7:
                int i8 = xa9Var.f;
                if (i8 == 0) {
                    fh5 fh5Var2 = (fh5) xa9Var.a;
                    if (i == 0) {
                        M03 = nd6.M0(2131745683, null);
                    } else {
                        M03 = nd6.M0(2131745687, null);
                    }
                    fh5Var2.setText(M03);
                    return;
                }
                View view3 = xa9Var.a;
                if (i8 == 1) {
                    String M06 = nd6.M0(2131745686, null);
                    in0 in0Var = zkd.h;
                    in0Var.a();
                    ((xnb) view3).f(M06, in0Var.e, false);
                    return;
                } else if (i8 == 2) {
                    rpb rpbVar = (rpb) view3;
                    if (i == 1) {
                        rpbVar.c(nd6.M0(2131745681, null), mk9.l(new StringBuilder(), ((zr9) zkd.d.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = nd6.M0(2131745691, null);
                        vr9 vr9Var = (vr9) zkd.e.a();
                        if (vr9Var == vr9.a) {
                            M02 = nd6.M0(2131745690, null);
                        } else if (vr9Var == vr9.b) {
                            M02 = nd6.M0(2131745688, null);
                        } else {
                            M02 = nd6.M0(2131745689, null);
                        }
                        rpbVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        rpbVar.c(nd6.M0(2131745684, null), mk9.l(new StringBuilder(), ((wr9) zkd.f.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        rpbVar.c(nd6.M0(2131745692, null), cs9.b0(zkd.g.a()), false, false);
                        return;
                    }
                } else {
                    job jobVar = (job) view3;
                    if (i == 5) {
                        M0 = nd6.M0(2131745682, null);
                    } else {
                        M0 = nd6.M0(2131745685, null);
                    }
                    jobVar.setText(M0);
                    return;
                }
            case 8:
                sy9 sy9Var = (sy9) this.d;
                wh4 wh4Var = sy9Var.K;
                int i9 = xa9Var.f;
                View view4 = xa9Var.a;
                if (i9 == 0) {
                    h75 h75Var = (h75) view4;
                    if (i == sy9Var.s) {
                        String M08 = nd6.M0(2131751277, null);
                        boolean equals = h75Var.getText().equals(M08);
                        boolean z9 = sy9Var.I;
                        if (equals) {
                            if (z9) {
                                M05 = nd6.M0(2131747128, null);
                            } else {
                                M05 = nd6.M0(2131745748, null);
                            }
                            boolean z10 = sy9Var.I;
                            sj sjVar = h75Var.b;
                            sjVar.c(M05, true, z10);
                            sjVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = nd6.M0(2131747128, null);
                        } else {
                            M04 = nd6.M0(2131745748, null);
                        }
                        h75Var.b(M08, M04, new ry9(this));
                        return;
                    } else if (i == sy9Var.y) {
                        h75Var.b(nd6.M0(2131746057, null), nd6.M0(2131745191, null), new uo8(this, (byte) 18));
                        return;
                    } else {
                        return;
                    }
                }
                s67 E = E(i);
                if (E != null) {
                    if (sy9Var.J.u() && i >= sy9Var.w && i < sy9Var.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        py9 py9Var = (py9) view4;
                        asb.h(brb.d6, null, py9Var);
                        tha thaVar = py9Var.a;
                        if (thaVar.getMessage() == null) {
                            e12 = 0;
                        } else {
                            e12 = thaVar.getMessage().e1();
                        }
                        thaVar.c(E, true);
                        int e13 = thaVar.getMessage().e1();
                        wh4Var.a = s67.B0(thaVar.getMessage().k);
                        wh4Var.b = e13;
                        boolean d = sy9Var.J.d(wh4Var);
                        if (e12 == E.e1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        thaVar.b(d, z6);
                        if (e12 != E.e1()) {
                            z8 = false;
                        }
                        if (thaVar.P != z4) {
                            thaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                thaVar.Q = f;
                            }
                            thaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        pha phaVar = (pha) view4;
                        if (phaVar.getMessage() == null) {
                            e1 = 0;
                        } else {
                            e1 = phaVar.getMessage().e1();
                        }
                        phaVar.f(E, true);
                        int e14 = phaVar.getMessage().e1();
                        wh4Var.a = s67.B0(phaVar.getMessage().k);
                        wh4Var.b = e14;
                        boolean d2 = sy9Var.J.d(wh4Var);
                        if (e1 == E.e1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        phaVar.e(d2, z5);
                        if (e1 != E.e1()) {
                            z8 = false;
                        }
                        if (phaVar.e0 != z4) {
                            phaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                phaVar.f0 = f;
                            }
                            phaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = xa9Var.a;
                iz9 iz9Var = (iz9) this.d;
                ArrayList arrayList2 = iz9Var.r;
                if (i >= 0 && i < arrayList2.size()) {
                    fz9 fz9Var = (fz9) arrayList2.get(i);
                    hz9 hz9Var = (hz9) view5;
                    l79 l79Var = hz9Var.d;
                    if (l79Var != null && l79Var.equals(fz9Var.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = fz9Var.a.g();
                        tL_reactionCount.count = fz9Var.b;
                        iz9 iz9Var2 = hz9Var.s;
                        gz9 gz9Var2 = new gz9(hz9Var, iz9Var2.a, hz9Var, tL_reactionCount, iz9Var2.c);
                        hz9Var.a = gz9Var2;
                        gz9Var2.E.d(hm.L(29.0f), hm.L(100.0f));
                        gz9Var = hz9Var.a;
                        gz9Var.p = true;
                        gz9Var.R = true;
                    } else {
                        gz9Var = hz9Var.a;
                        gz9Var.v = fz9Var.b;
                    }
                    hz9Var.d = fz9Var.a;
                    if (!z7) {
                        gz9Var.e = gz9Var.z;
                    }
                    gz9Var.z = hm.L(44.33f);
                    hz9Var.a.t = !TextUtils.isEmpty(fz9Var.c);
                    gz9 gz9Var3 = hz9Var.a;
                    boolean z11 = gz9Var3.t;
                    io ioVar = gz9Var3.F;
                    if (z11) {
                        ioVar.t(uw3.m(fz9Var.c, ioVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (ioVar != null) {
                        ioVar.t("", !z7, true);
                    }
                    hz9Var.a.getClass();
                    hz9Var.a.E.c(fz9Var.b, !z7);
                    gz9 gz9Var4 = hz9Var.a;
                    if (gz9Var4.E != null && (gz9Var4.v > 0 || gz9Var4.t)) {
                        float f2 = gz9Var4.z;
                        int ceil = (int) Math.ceil(jz2Var.m);
                        if (hz9Var.a.t) {
                            f = 4.0f;
                        }
                        gz9 gz9Var5 = hz9Var.a;
                        gz9Var4.z = (int) (hm.L(f) + ceil + gz9Var5.F.d + f2);
                        gz9Var4 = gz9Var5;
                    }
                    if (z7) {
                        gz9Var4.e = gz9Var4.z;
                    }
                    gz9Var4.A = hm.L(28.0f);
                    gz9 gz9Var6 = hz9Var.a;
                    gz9Var6.o = hz9Var.e;
                    if (hz9Var.r) {
                        gz9Var6.a();
                    }
                    if (!z7) {
                        hz9Var.requestLayout();
                    }
                    hz9 hz9Var2 = (hz9) view5;
                    if (fz9Var.a.h != iz9Var.h) {
                        z8 = false;
                    }
                    hz9Var2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((sxa) this.d).N2;
                oy0 oy0Var = (oy0) xa9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (oy0Var.a != i10) {
                    oy0Var.a = i10;
                    oy0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                m3c m3cVar = (m3c) xa9Var.a;
                l3c l3cVar = (l3c) ((o3c) this.d).U.get(i);
                o3c o3cVar = m3cVar.s;
                df0 df0Var = m3cVar.a;
                l3c l3cVar2 = m3cVar.e;
                if (l3cVar2 == null || l3cVar2.a != l3cVar.a || !Objects.equals(l3cVar2.b, l3cVar.b)) {
                    z8 = false;
                }
                if (o3cVar.a0 >= 1.0f && o3cVar.k0 == null) {
                    m3cVar.setScaleX(1.0f);
                    m3cVar.setScaleY(1.0f);
                    m3cVar.setAlpha(1.0f);
                }
                m3cVar.e = l3cVar;
                if (!z8) {
                    df0Var.setAnimatedEmojiDrawable(null);
                    m3cVar.h = null;
                    m3cVar.n = 0;
                    if (l3cVar.a != 0) {
                        m3cVar.f = null;
                        df0Var.setVisibility(0);
                        wm wmVar = new wm(3, o3cVar.a, l3cVar.a);
                        m3cVar.h = wmVar;
                        df0Var.setAnimatedEmojiDrawable(wmVar);
                    } else {
                        if (l3cVar.b.booleanValue()) {
                            i2 = 2131743614;
                        } else {
                            i2 = 2131743613;
                        }
                        m3cVar.f = nd6.M0(i2, null);
                        df0Var.setVisibility(8);
                    }
                    m3cVar.setContentDescription(m3cVar.f);
                }
                m3cVar.a(z8);
                m3cVar.requestLayout();
                m3cVar.invalidate();
                return;
            default:
                ((dzc) xa9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        fh5 fh5Var;
        int intValue;
        int i9;
        vn8 vn8Var;
        rpb rpbVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i10 = 20;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new xa9(((py0) obj).S1);
            case 1:
                mg3 mg3Var = (mg3) obj;
                if (i == 0) {
                    linearLayout = mg3Var.Y1;
                } else if (i == 2) {
                    View view2 = mg3Var.Z1;
                    ja9 ja9Var = new ja9(-1, -2);
                    int i11 = mg3Var.u0;
                    ((ViewGroup.MarginLayoutParams) ja9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) ja9Var).rightMargin = i11;
                    view2.setLayoutParams(ja9Var);
                    linearLayout = view2;
                } else {
                    job jobVar = new job(viewGroup.getContext());
                    jobVar.setFixedSize(12);
                    int i12 = brb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(brb.w0(null, i12, false));
                    asb.x(jobVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    go2 go2Var = new go2(colorDrawable, brb.W0(viewGroup.getContext(), 2131231234, brb.b7));
                    go2Var.x = true;
                    jobVar.setBackgroundDrawable(go2Var);
                    linearLayout = jobVar;
                }
                return new xa9(linearLayout);
            case 2:
                pa4 pa4Var = (pa4) obj;
                wqb wqbVar = pa4Var.a;
                if (i == 0) {
                    view = new ma4(pa4Var, pa4Var.getContext());
                } else if (i == 2) {
                    view = new el4(pa4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = pa4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, dve.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(hm.o());
                    asb.X(textView, brb.G6, wqbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, dve.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    asb.X(textView2, brb.y6, wqbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, dve.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return ow6.h(view, view, -1, -2);
            case 3:
                ui4 ui4Var = new ui4(viewGroup.getContext(), ((xi4) obj).o2);
                ?? xa9Var = new xa9(ui4Var);
                xa9Var.v = ui4Var;
                ui4Var.setLayoutParams(new ja9(-2, hm.L(30.0f)));
                return xa9Var;
            case 4:
                a87 a87Var = new a87(viewGroup.getContext());
                a87Var.setLayoutParams(new ja9(-1, hm.L(50.0f)));
                return new xa9(a87Var);
            case 5:
                wqb wqbVar2 = ((gs7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            fh5 fh5Var2 = new fh5(context2, wqbVar2);
                            asb.h(brb.d6, wqbVar2, fh5Var2);
                            fh5Var = fh5Var2;
                        } else {
                            fh5Var = new kfa(context2, (mk9) null);
                        }
                    } else {
                        l33 l33Var = new l33(70, wqbVar2, context2);
                        l33Var.d = (byte) 61;
                        asb.h(brb.d6, wqbVar2, l33Var);
                        fh5Var = l33Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(hm.L(20.0f));
                    asb.O(radioButton, brb.g7, brb.h7, wqbVar2);
                    boolean z = nd6.a0;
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
                        i10 = 0;
                    }
                    frameLayout3.addView(radioButton, dve.d(22, 22.0f, i14, f, 0.0f, i10, 0.0f));
                    vh2 vh2Var = new vh2(24, wqbVar2, context2);
                    frameLayout3.c = vh2Var;
                    int i15 = brb.d6;
                    vh2Var.b(-1, i15, brb.k7);
                    vh2Var.setDrawUnchecked(false);
                    vh2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = nd6.a0;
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
                    frameLayout3.addView(vh2Var, dve.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    vh2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    asb.X(textView3, brb.G6, wqbVar2);
                    um8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (nd6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = nd6.a0;
                    if (z3) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    int i18 = i7 | 16;
                    if (z3) {
                        i8 = 23;
                    } else {
                        i8 = 61;
                    }
                    float f3 = i8;
                    if (!z3) {
                        i13 = 23;
                    }
                    frameLayout3.addView(textView3, dve.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    asb.h(i15, wqbVar2, frameLayout3);
                    fh5Var = frameLayout3;
                }
                return ow6.h(fh5Var, fh5Var, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                wn8 wn8Var = (wn8) obj;
                View d1 = wn8Var.d1(context3, i);
                if (d1 != null) {
                    return ow6.h(d1, d1, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    vn8Var = new vn8(this, context3, wn8Var.J0);
                                } else {
                                    iob iobVar = new iob(context3, wn8Var.J0);
                                    iobVar.setBackground(true);
                                    String M0 = nd6.M0(2131749419, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = brb.Xc;
                                    iobVar.setText(hm.G2(hm.N2(M0, i19, 0, new Runnable(this) {
                                        public final ny0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            ny0 ny0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    m11.u(((wn8) ny0Var.d).o2.getParentActivity(), nd6.M0(2131743817, null));
                                                    return;
                                                default:
                                                    m11.u(((wn8) ny0Var.d).o2.getParentActivity(), nd6.M0(2131746478, null));
                                                    return;
                                            }
                                        }
                                    }, null), hm.N2(nd6.M0(2131749420, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final ny0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            ny0 ny0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    m11.u(((wn8) ny0Var.d).o2.getParentActivity(), nd6.M0(2131743817, null));
                                                    return;
                                                default:
                                                    m11.u(((wn8) ny0Var.d).o2.getParentActivity(), nd6.M0(2131746478, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    vn8Var = iobVar;
                                }
                            } else {
                                vn8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            vn8Var = new w72(context3, (byte) 20);
                        }
                    } else {
                        int i20 = brb.a7;
                        kfa kfaVar = new kfa(context3, brb.v0(i20, wn8Var.J0), 0);
                        asb.h(i20, wn8Var.J0, kfaVar);
                        vn8Var = kfaVar;
                    }
                } else {
                    qrb qrbVar = new qrb((byte) 10, context3, this);
                    wn8Var.n2 = qrbVar;
                    qrbVar.setOrientation(1);
                    View view3 = wn8Var.w2;
                    if (view3 == null) {
                        wn8Var.m2 = new la4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = brb.Dk;
                        canvas.drawColor(co2.f(0.5f, brb.v0(i21, wn8Var.J0), brb.v0(brb.h5, wn8Var.J0)));
                        wn8Var.m2.setBackgroundBitmap(createBitmap);
                        au4 au4Var = wn8Var.m2.b;
                        au4Var.z = i21;
                        au4Var.A = brb.Ck;
                        au4Var.b();
                        qrbVar.addView(wn8Var.m2, dve.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) wn8Var.w2.getParent()).removeView(wn8Var.w2);
                        }
                        wn8Var.a1(qrbVar);
                    }
                    if (wn8Var.I2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        wn8Var.I2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = wn8Var.p2;
                        if (num == null) {
                            intValue = brb.v0(brb.v6, wn8Var.J0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        wn8Var.J2 = new n86[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            wn8Var.J2[i22] = new b31(context3, wn8Var.J0, (byte) 6);
                            n86 n86Var = wn8Var.J2[i22];
                            if (i22 == 0) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            n86Var.setVisibility(i9);
                            wn8Var.J2[i22].setTextSize(1, 16.0f);
                            wn8Var.J2[i22].setTypeface(hm.o());
                            wn8Var.J2[i22].setGravity(1);
                            asb.X(wn8Var.J2[i22], brb.G6, wn8Var.J0);
                            asb.G(wn8Var.J2[i22], brb.J6, wn8Var.J0);
                            wn8Var.I2.addView(wn8Var.J2[i22], dve.c(-2.0f, -1));
                        }
                    }
                    if (wn8Var.I2.getParent() != null) {
                        ((ViewGroup) wn8Var.I2.getParent()).removeView(wn8Var.I2);
                    }
                    qrbVar.addView(wn8Var.I2, dve.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (wn8Var.K2 == null) {
                        n86 n86Var2 = new n86(wn8Var.getContext(), wn8Var.J0);
                        wn8Var.K2 = n86Var2;
                        n86Var2.setTextSize(1, 14.0f);
                        wn8Var.K2.setGravity(1);
                        asb.X(wn8Var.K2, brb.G6, wn8Var.J0);
                        asb.G(wn8Var.K2, brb.J6, wn8Var.J0);
                    }
                    if (wn8Var.K2.getParent() != null) {
                        ((ViewGroup) wn8Var.K2.getParent()).removeView(wn8Var.K2);
                    }
                    qrbVar.addView(wn8Var.K2, dve.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    wn8Var.f1(false);
                    wn8Var.l2 = new vb(context3, (byte) 5);
                    a46 a46Var = new a46((byte) 14, context3, this);
                    a46Var.setClipChildren(false);
                    a46Var.addView(wn8Var.l2);
                    a46Var.addView(qrbVar);
                    la4 la4Var = wn8Var.m2;
                    vn8Var = a46Var;
                    if (la4Var != null) {
                        la4Var.setStarParticlesView(wn8Var.l2);
                        vn8Var = a46Var;
                    }
                }
                vn8Var.setLayoutParams(new ja9(-1, -2));
                wn8Var.Z0(i, vn8Var);
                return new xa9(vn8Var);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    rpbVar = new fh5(context4);
                } else if (i == 1) {
                    rpbVar = new xnb(context4);
                } else if (i == 2) {
                    rpb rpbVar2 = new rpb(context4);
                    rpbVar2.setCanDisable(true);
                    rpbVar = rpbVar2;
                } else {
                    rpbVar = new job(context4);
                }
                rpbVar.setLayoutParams(new ja9(-1, -2));
                return new xa9(rpbVar);
            case 8:
                if (i == 0) {
                    frameLayout = new h75(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    tha thaVar = new tha(2, null, context5);
                    frameLayout5.a = thaVar;
                    thaVar.r.setVisibility(8);
                    frameLayout5.addView(thaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new pha(viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new ja9(-1, -2));
                return new xa9(frameLayout);
            case 9:
                iz9 iz9Var = (iz9) obj;
                return new xa9(new hz9(iz9Var, iz9Var.getContext()));
            case 10:
                ?? view4 = new View(((sxa) obj).getContext());
                view4.a = 0;
                return new xa9(view4);
            case 11:
                m3c m3cVar = new m3c((o3c) obj, viewGroup.getContext());
                m3cVar.setLayoutParams(new ja9(-2, -1));
                return new xa9(m3cVar);
            default:
                izc izcVar = (izc) obj;
                return new xa9(new dzc(izcVar.F, izcVar.c));
        }
    }

    @Override
    public final void y(xa9 xa9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                iz9 iz9Var = (iz9) this.d;
                ArrayList arrayList = iz9Var.r;
                int b = xa9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    hz9 hz9Var = (hz9) xa9Var.a;
                    if (((fz9) arrayList.get(b)).a.h == iz9Var.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hz9Var.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public ny0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(xa9 xa9Var, int i) {
    }

    private final void G(xa9 xa9Var, int i) {
    }
}
