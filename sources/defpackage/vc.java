package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
public final class vc extends bh9 {
    public final byte c;
    public final Object d;

    public vc(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void H(ci9 ci9Var, int i) {
        boolean z;
        k6a k6aVar;
        a03 a03Var;
        float f;
        View view = ci9Var.a;
        m6a m6aVar = (m6a) this.d;
        ArrayList arrayList = m6aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            j6a j6aVar = (j6a) arrayList.get(i);
            l6a l6aVar = (l6a) view;
            af9 af9Var = l6aVar.d;
            boolean z2 = true;
            if (af9Var != null && af9Var.equals(j6aVar.a)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                tL_reactionCount.reaction = j6aVar.a.g();
                tL_reactionCount.count = j6aVar.b;
                m6a m6aVar2 = l6aVar.s;
                k6a k6aVar2 = new k6a(l6aVar, m6aVar2.a, l6aVar, tL_reactionCount, m6aVar2.c);
                l6aVar.a = k6aVar2;
                k6aVar2.E.d(nm.M(29.0f), nm.M(100.0f));
                k6aVar = l6aVar.a;
                k6aVar.p = true;
                k6aVar.R = true;
            } else {
                k6aVar = l6aVar.a;
                k6aVar.v = j6aVar.b;
            }
            l6aVar.d = j6aVar.a;
            if (!z) {
                k6aVar.e = k6aVar.z;
            }
            k6aVar.z = nm.M(44.33f);
            l6aVar.a.t = !TextUtils.isEmpty(j6aVar.c);
            k6a k6aVar3 = l6aVar.a;
            boolean z3 = k6aVar3.t;
            uo uoVar = k6aVar3.F;
            if (z3) {
                uoVar.t(oz3.m(j6aVar.c, uoVar.a.getFontMetricsInt(), false, null, 0), !z, true);
            } else if (uoVar != null) {
                uoVar.t("", !z, true);
            }
            l6aVar.a.getClass();
            l6aVar.a.E.c(j6aVar.b, !z);
            k6a k6aVar4 = l6aVar.a;
            if (k6aVar4.E != null && (k6aVar4.v > 0 || k6aVar4.t)) {
                float f2 = k6aVar4.z;
                int ceil = (int) Math.ceil(a03Var.l);
                if (l6aVar.a.t) {
                    f = 4.0f;
                } else {
                    f = 0.0f;
                }
                float M = nm.M(f) + ceil;
                k6a k6aVar5 = l6aVar.a;
                k6aVar4.z = (int) (M + k6aVar5.F.d + f2);
                k6aVar4 = k6aVar5;
            }
            if (z) {
                k6aVar4.e = k6aVar4.z;
            }
            k6aVar4.A = nm.M(28.0f);
            k6a k6aVar6 = l6aVar.a;
            k6aVar6.o = l6aVar.e;
            if (l6aVar.r) {
                k6aVar6.a();
            }
            if (!z) {
                l6aVar.requestLayout();
            }
            l6a l6aVar2 = (l6a) view;
            if (j6aVar.a.h != m6aVar.h) {
                z2 = false;
            }
            l6aVar2.a(z2, false);
        }
    }

    private final void I(defpackage.ci9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc.I(ci9, int):void");
    }

    private final void J(ci9 ci9Var, int i) {
        boolean z;
        int i2;
        pye pyeVar = (pye) ci9Var.a;
        oye oyeVar = (oye) ((rye) this.d).a0.get(i);
        rye ryeVar = pyeVar.s;
        cg0 cg0Var = pyeVar.a;
        oye oyeVar2 = pyeVar.e;
        if (oyeVar2 != null && oyeVar2.a == oyeVar.a && Objects.equals(oyeVar2.b, oyeVar.b)) {
            z = true;
        } else {
            z = false;
        }
        if (ryeVar.d0 >= 1.0f && ryeVar.n0 == null) {
            pyeVar.setScaleX(1.0f);
            pyeVar.setScaleY(1.0f);
            pyeVar.setAlpha(1.0f);
        }
        pyeVar.e = oyeVar;
        if (!z) {
            cg0Var.setAnimatedEmojiDrawable(null);
            pyeVar.h = null;
            pyeVar.n = 0;
            if (oyeVar.a != 0) {
                pyeVar.f = null;
                cg0Var.setVisibility(0);
                cn cnVar = new cn(3, ryeVar.a, oyeVar.a);
                pyeVar.h = cnVar;
                cg0Var.setAnimatedEmojiDrawable(cnVar);
            } else {
                if (oyeVar.b.booleanValue()) {
                    i2 = 2131743406;
                } else {
                    i2 = 2131743405;
                }
                pyeVar.f = fj6.M0(i2, null);
                cg0Var.setVisibility(8);
            }
            pyeVar.setContentDescription(pyeVar.f);
        }
        pyeVar.a(z);
        pyeVar.requestLayout();
        pyeVar.invalidate();
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (ci9Var.f != 0) {
                    return false;
                }
                return true;
            case 1:
                return false;
            case 2:
                if (ci9Var.f != 4) {
                    return false;
                }
                return true;
            case 3:
                if (ci9Var.f != 1) {
                    return false;
                }
                return true;
            case 4:
                if (ci9Var.f != 3) {
                    return false;
                }
                return true;
            case 5:
            case 6:
                return false;
            case 7:
                return true;
            case 8:
                js4 js4Var = (js4) obj;
                if (ci9Var.f != 2 || ci9Var.b() < js4Var.l2 || ci9Var.b() > js4Var.m2) {
                    return false;
                }
                return true;
            case 9:
                int i = ci9Var.f;
                if (i != 1) {
                    if (i != 0) {
                        return false;
                    }
                    c25 c25Var = (c25) obj;
                    if (c25Var.k1 != 0 && c25Var.o1 != Integer.MAX_VALUE) {
                        return false;
                    }
                }
                return true;
            case 10:
                kb6 kb6Var = (kb6) obj;
                int i2 = kb6Var.b2;
                if ((i2 == 11 || i2 == 34) && !kb6Var.S1) {
                    return false;
                }
                int i3 = ci9Var.f;
                if (i3 != 1 && i3 != 4) {
                    return false;
                }
                return true;
            case 11:
                if (ci9Var.f != 0) {
                    return false;
                }
                return true;
            case 12:
                return true;
            case 13:
                int i4 = ci9Var.f;
                if (i4 != 0 && i4 != 2) {
                    return false;
                }
                return true;
            case 14:
                if (ci9Var.f != 1) {
                    return false;
                }
                return true;
            case 15:
                if (ci9Var.f != 3) {
                    return false;
                }
                return true;
            case 16:
                int i5 = ci9Var.f;
                if (i5 != 1 && i5 != 2) {
                    return false;
                }
                return true;
            case 17:
                return true;
            case 18:
                return false;
            case 19:
                if (ci9Var.f != 2) {
                    return false;
                }
                return true;
            case 20:
            default:
                return true;
        }
    }

    public final dc7 E(int i) {
        z5a z5aVar = (z5a) this.d;
        int i2 = z5aVar.w;
        if (i >= i2 && i < z5aVar.x) {
            return (dc7) z5aVar.e.get(i - i2);
        }
        int i3 = z5aVar.H;
        if (i >= i3 && i < z5aVar.I) {
            return (dc7) z5aVar.f.get(i - i3);
        }
        return null;
    }

    public final void K(int i, int i2) {
        int[] iArr = ((v4b) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    public final void L(List list) {
        q87 q87Var = (q87) this.d;
        ArrayList arrayList = q87Var.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = 0;
        while (i < list.size()) {
            long j = ((myb) list.get(i)).user_id;
            int i2 = i + 1;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                } else if (((myb) list.get(i2)).user_id == j) {
                    list.remove(i);
                    i--;
                    break;
                } else {
                    i2++;
                }
            }
            i++;
        }
        arrayList.clear();
        arrayList.addAll(list);
        if (isEmpty) {
            p(!q87Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        int i = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((bd) obj).V.size();
            case 1:
                return 1;
            case 2:
                ng1 ng1Var = (ng1) obj;
                ch9 ch9Var = ng1Var.b;
                ArrayList arrayList = ng1Var.w;
                if (ch9Var != null) {
                    ArrayList arrayList2 = ch9Var.O2;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    } else {
                        ch9Var.O2 = new ArrayList();
                    }
                    if (arrayList.size() > 0) {
                        ng1Var.b.O2.add(Long.valueOf(nm.y2(3, arrayList.size() + 3)));
                    }
                }
                if (arrayList.size() > 0) {
                    i = arrayList.size() + 2;
                }
                return i + 3;
            case 3:
                return ((nb2) obj).l3.R.size() + 2;
            case 4:
                d33 d33Var = (d33) obj;
                if (d33Var.T1) {
                    return d33Var.S1.size() + 3;
                }
                if (d33Var.U1) {
                    return 2;
                }
                return 1;
            case 5:
                if (!((oi3) obj).a2.h()) {
                    return 3;
                }
                return 1;
            case 6:
                return ((cd4) obj).d.size();
            case 7:
                return ((nm4) obj).i3.size();
            case 8:
                return ((js4) obj).i2;
            case 9:
                ArrayList arrayList3 = ((c25) obj).m1;
                if (!arrayList3.isEmpty()) {
                    i = arrayList3.size() + 1;
                }
                return i + 1;
            case 10:
                return ((kb6) obj).e2;
            case 11:
                q87 q87Var = (q87) obj;
                int size = q87Var.c.size() + (!q87Var.B ? 1 : 0);
                if (!q87Var.c.isEmpty() && q87Var.x) {
                    i = 1;
                }
                return i + size;
            case 12:
                return ((kd7) obj).c.size();
            case 13:
                return ((vz7) obj).h;
            case 14:
                return ((pv8) obj).Z1;
            case 15:
                return ((kf9) obj).S1.size() + 3;
            case 16:
                return ((z5a) obj).r;
            case 17:
                return ((m6a) obj).r.size();
            case 18:
                return ((v4b) obj).R2.length;
            case 19:
                return ((ejb) obj).l1.size() + 2;
            case 20:
                return ((rye) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        tz7 tz7Var;
        switch (this.c) {
            case 13:
                vz7 vz7Var = (vz7) this.d;
                int i2 = vz7Var.H;
                if (i >= i2 && i < vz7Var.I) {
                    tz7Var = (tz7) vz7Var.b.get(i - i2);
                } else {
                    int i3 = vz7Var.n;
                    if (i >= i3 && i < vz7Var.r) {
                        tz7Var = (tz7) vz7Var.a.get(i - i3);
                    } else {
                        tz7Var = null;
                    }
                }
                if (tz7Var != null) {
                    return tz7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == vz7Var.y) {
                    return 2L;
                }
                if (i == vz7Var.s) {
                    return 3L;
                }
                if (i == vz7Var.w) {
                    return 4L;
                }
                if (i == vz7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((yc) ((bd) obj).V.get(i)).a;
            case 1:
                return i;
            case 2:
                if (i != 0) {
                    if (i == 1) {
                        return 3;
                    }
                    if (i == 2) {
                        return 1;
                    }
                    if (i != 3) {
                        if (i != b() - 1) {
                            return 4;
                        }
                        return 2;
                    }
                }
                return 0;
            case 3:
                if (i == 0) {
                    return 0;
                }
                if (i > ((nb2) obj).l3.R.size()) {
                    return 2;
                }
                return 1;
            case 4:
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 1;
                }
                if (i != 2) {
                    return 3;
                }
                return 2;
            case 5:
                return i;
            case 6:
                return ((ad4) ((cd4) obj).d.get(i)).a;
            case 7:
            case 12:
            case 17:
            case 18:
            default:
                return super.d(i);
            case 8:
                js4 js4Var = (js4) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == js4Var.j2 || i == js4Var.n2 || i == js4Var.r2) {
                    return 1;
                }
                if (i == js4Var.k2 || i == js4Var.o2) {
                    return 3;
                }
                return 2;
            case 9:
                if (i == b() - 1) {
                    return 2;
                }
                if (i == 0) {
                    return 0;
                }
                return 1;
            case 10:
                kb6 kb6Var = (kb6) obj;
                if (kb6Var.f2 == i) {
                    return 0;
                }
                if (kb6Var.g2 == i) {
                    return 2;
                }
                if (kb6Var.h2 == i) {
                    return 3;
                }
                if (kb6Var.k2 == i) {
                    return 5;
                }
                if (kb6Var.l2 == i) {
                    return 6;
                }
                if (kb6Var.T1 == i) {
                    return 7;
                }
                if (kb6Var.m2 == i) {
                    return 8;
                }
                ArrayList arrayList = kb6Var.o2;
                if (arrayList != null && i >= (i2 = kb6Var.n2) && i <= arrayList.size() + i2) {
                    return 9;
                }
                int i3 = kb6Var.b2;
                if (i3 == 5 || i3 == 11 || i3 == 34) {
                    return 4;
                }
                return 1;
            case 11:
                q87 q87Var = (q87) obj;
                if (i == 0 && !q87Var.B) {
                    return 2;
                }
                if (i == b() - 1 && !q87Var.c.isEmpty() && q87Var.x) {
                    return 4;
                }
                return 0;
            case 13:
                vz7 vz7Var = (vz7) obj;
                if (i < vz7Var.H || i >= vz7Var.I) {
                    if (i == 0 || i == vz7Var.y) {
                        return 1;
                    }
                    if (i == vz7Var.s) {
                        return 2;
                    }
                    if (i == vz7Var.w || i == vz7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 14:
                pv8 pv8Var = (pv8) obj;
                if (i != pv8Var.a2) {
                    if (i >= pv8Var.b2 && i < pv8Var.c2) {
                        return pv8Var.W0();
                    }
                    if (i >= pv8Var.d2 && i < pv8Var.e2) {
                        return 1;
                    }
                    if (i == pv8Var.f2) {
                        return 2;
                    }
                    if (i == pv8Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == pv8Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 15:
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 1;
                }
                if (i != 2) {
                    return 3;
                }
                return 2;
            case 16:
                z5a z5aVar = (z5a) obj;
                if (i == z5aVar.s || i == z5aVar.y) {
                    return 0;
                }
                dc7 E = E(i);
                if (E != null && E.W3()) {
                    return 2;
                }
                return 1;
            case 19:
                if (i == 0) {
                    return 0;
                }
                if (i != 1) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(defpackage.ci9 r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        FrameLayout frameLayout;
        ule uleVar;
        String a0;
        String a02;
        LinearLayout linearLayout;
        View view2;
        FrameLayout frameLayout2;
        FrameLayout gs4Var;
        boolean z;
        View a25Var;
        FrameLayout lbVar;
        float f;
        int i2;
        int i3;
        FrameLayout frameLayout3;
        int i4;
        FrameLayout frameLayout4;
        ib6 ib6Var;
        View view3;
        h82 h82Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        bm5 bm5Var;
        int intValue;
        int i11;
        ov8 ov8Var;
        View view4;
        FrameLayout frameLayout5;
        View view5;
        int M2;
        byte b = this.c;
        int i12 = 21;
        int i13 = 5;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                bd bdVar = (bd) obj;
                int q1 = yle.q1(0.5f, yle.u0(yle.y8, bdVar.d));
                int i14 = 55;
                if (i == 0) {
                    view = new ad(bdVar, context);
                } else if (i == 1) {
                    view = new zc(bdVar, context);
                } else if (i == 3) {
                    TextView k = y69.k(context, 1, 13.0f);
                    k.setTypeface(nm.o());
                    k.setTextColor(q1);
                    k.setSingleLine();
                    if (!fj6.a0) {
                        i13 = 3;
                    }
                    k.setGravity(i13 | 80);
                    k.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(3.0f));
                    i14 = 26;
                    view = k;
                } else {
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    textView.setTextColor(q1);
                    if (!fj6.a0) {
                        i13 = 3;
                    }
                    textView.setGravity(i13 | 16);
                    textView.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                    textView.setText(fj6.M0(2131754270, null));
                    i14 = 48;
                    view = textView;
                }
                if (i == 0) {
                    M = -2;
                } else {
                    M = nm.M(i14);
                }
                view.setLayoutParams(new oh9(-1, M));
                return new ci9(view);
            case 1:
                return new ci9(((fz0) obj).R1);
            case 2:
                ng1 ng1Var = (ng1) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    return null;
                                }
                                return new ci9(new gg1(this, ng1Var.getParentActivity(), ng1Var.getResourceProvider()));
                            }
                            return new ci9(new hg1(ng1Var, ng1Var.getParentActivity()));
                        }
                        return new ci9(new fje(ng1Var.getParentActivity()));
                    }
                    mg1 mg1Var = new mg1(ng1Var, ng1Var.getParentActivity());
                    mg1Var.setTag(-33024);
                    return new ci9(mg1Var);
                }
                return new ci9(new bm5(ng1Var.getParentActivity()));
            case 3:
                nb2 nb2Var = (nb2) obj;
                ule uleVar2 = nb2Var.r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return null;
                        }
                        return new ci9(new fje(12, uleVar2, nb2Var.getContext()));
                    }
                    return new ci9(new gg1(this, nb2Var.getContext(), uleVar2));
                }
                return new ci9(new bm5(nb2Var.getContext(), uleVar2));
            case 4:
                d33 d33Var = (d33) obj;
                Context context2 = viewGroup.getContext();
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            boolean z2 = d33Var.V1;
                            ?? t1Var = new t1((byte) 7, context2, false);
                            t1Var.setOrientation(1);
                            ?? imageView = new ImageView(context2);
                            imageView.setAutoRepeat(true);
                            imageView.f(2131624340, 112, 112, null);
                            imageView.d();
                            t1Var.addView(imageView, euh.t(112, 112, 49, 0, 24, 0, 0));
                            TextView textView2 = new TextView(context2);
                            textView2.setTypeface(nm.o());
                            if (z2) {
                                uleVar = null;
                                a0 = fj6.a0(null, null, 2131744323, new Object[0]);
                            } else {
                                uleVar = null;
                                a0 = fj6.a0(null, null, 2131744320, new Object[0]);
                            }
                            textView2.setText(a0);
                            textView2.setTextSize(1, 20.0f);
                            ane.X(textView2, yle.A6, uleVar);
                            t1Var.addView(textView2, euh.t(-2, -2, 1, 0, 14, 0, 7));
                            TextView textView3 = new TextView(context2);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setGravity(1);
                            ane.X(textView3, yle.d5, null);
                            if (z2) {
                                a02 = fj6.a0(null, null, 2131742868, new Object[0]);
                            } else {
                                a02 = fj6.a0(null, null, 2131742743, new Object[0]);
                            }
                            textView3.setText(a02);
                            textView3.setLineSpacing(textView3.getLineSpacingExtra(), textView3.getLineSpacingMultiplier() * 1.1f);
                            t1Var.addView(textView3, euh.t(-2, -2, 1, 28, 0, 28, 17));
                            frameLayout = t1Var;
                        } else {
                            frameLayout = new sj5(context2, 1, 0, false);
                        }
                    } else {
                        frameLayout = new bm5(context2, 22);
                    }
                } else {
                    fje fjeVar = new fje(context2);
                    ane.h(yle.U6, d33Var.K0, fjeVar);
                    fjeVar.setTopPadding(17);
                    fjeVar.setBottomPadding(17);
                    frameLayout = fjeVar;
                }
                frameLayout.setLayoutParams(new oh9(-1, -2));
                return new ci9(frameLayout);
            case 5:
                oi3 oi3Var = (oi3) obj;
                if (i == 0) {
                    linearLayout = oi3Var.X1;
                } else if (i == 2) {
                    View view6 = oi3Var.Y1;
                    oh9 oh9Var = new oh9(-1, -2);
                    int i15 = oi3Var.v0;
                    ((ViewGroup.MarginLayoutParams) oh9Var).leftMargin = i15;
                    ((ViewGroup.MarginLayoutParams) oh9Var).rightMargin = i15;
                    view6.setLayoutParams(oh9Var);
                    linearLayout = view6;
                } else {
                    ?? fjeVar2 = new fje(viewGroup.getContext());
                    fjeVar2.setFixedSize(12);
                    int i16 = yle.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(yle.v0(null, i16, false));
                    ane.x(fjeVar2, colorDrawable, i16, null, PorterDuff.Mode.SRC_IN);
                    wo2 wo2Var = new wo2(colorDrawable, yle.Y0(viewGroup.getContext(), 2131231239, yle.V6));
                    wo2Var.x = true;
                    fjeVar2.setBackgroundDrawable(wo2Var);
                    linearLayout = fjeVar2;
                }
                return new ci9(linearLayout);
            case 6:
                cd4 cd4Var = (cd4) obj;
                ule uleVar3 = cd4Var.a;
                if (i == 0) {
                    view2 = new u51(cd4Var, cd4Var.getContext());
                } else if (i == 2) {
                    view2 = new to4(cd4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context3 = cd4Var.getContext();
                    ?? frameLayout6 = new FrameLayout(context3);
                    ImageView imageView2 = new ImageView(context3);
                    frameLayout6.c = imageView2;
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout6.addView(imageView2, euh.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView4 = new TextView(context3);
                    frameLayout6.a = textView4;
                    textView4.setTypeface(nm.o());
                    ane.X(textView4, yle.A6, uleVar3);
                    textView4.setTextSize(1, 14.0f);
                    frameLayout6.addView(textView4, euh.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView5 = new TextView(context3);
                    frameLayout6.b = textView5;
                    ane.X(textView5, yle.s6, uleVar3);
                    textView5.setTextSize(1, 14.0f);
                    frameLayout6.addView(textView5, euh.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = frameLayout6;
                }
                return zt6.i(view2, view2, -1, -2);
            case 7:
                km4 km4Var = new km4(viewGroup.getContext(), ((nm4) obj).r2);
                ?? ci9Var = new ci9(km4Var);
                ci9Var.v = km4Var;
                km4Var.setLayoutParams(new oh9(-2, nm.M(30.0f)));
                return ci9Var;
            case 8:
                js4 js4Var = (js4) obj;
                if (i == 0) {
                    Context context4 = js4Var.getContext();
                    if (!(js4Var.T1 instanceof p9d) && js4Var.U1 == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    is4 is4Var = new is4(js4Var, context4, z, js4Var.Z1, js4Var.X1, js4Var.Y1);
                    js4Var.h2 = is4Var;
                    frameLayout2 = is4Var;
                } else {
                    if (i == 1) {
                        gs4Var = new fje(js4Var.getContext());
                        ane.h(yle.U6, null, gs4Var);
                    } else if (i == 2) {
                        gs4Var = new sj5(js4Var.getContext(), 1, 0, false);
                        ane.h(yle.X5, null, gs4Var);
                    } else if (i == 3) {
                        gs4Var = new gs4(js4Var.getContext());
                        ane.h(yle.X5, null, gs4Var);
                    } else {
                        frameLayout2 = null;
                    }
                    frameLayout2 = gs4Var;
                }
                return new ci9(frameLayout2);
            case 9:
                c25 c25Var = (c25) obj;
                if (i == 2) {
                    y15 y15Var = new y15(c25Var, viewGroup.getContext());
                    y15Var.setLayoutParams(new oh9(-1, -2));
                    return new ci9(y15Var);
                }
                if (i == 0) {
                    a25Var = new b25(c25Var, viewGroup.getContext());
                } else {
                    a25Var = new a25(c25Var, viewGroup.getContext());
                }
                a25Var.setLayoutParams(new oh9(-1, nm.M(44.0f)));
                return new ci9(a25Var);
            case 10:
                kb6 kb6Var = (kb6) obj;
                Context context5 = viewGroup.getContext();
                switch (i) {
                    case 1:
                        lbVar = new lb(context5, new g6(this, (byte) 8), true, 9);
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return zt6.i(frameLayout4, frameLayout4, i3, i2);
                    case 2:
                        int i17 = yle.U6;
                        View tmaVar = new tma(context5, yle.u0(i17, kb6Var.K0), 0);
                        ane.h(i17, kb6Var.K0, tmaVar);
                        lbVar = tmaVar;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return zt6.i(frameLayout4, frameLayout4, i3, i2);
                    case 3:
                        View bm5Var2 = new bm5(context5);
                        bm5Var2.setPadding(0, 0, 0, nm.M(8.0f));
                        lbVar = bm5Var2;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return zt6.i(frameLayout4, frameLayout4, i3, i2);
                    case 4:
                        View sj5Var = new sj5(1, 0, kb6Var.K0, context5, false, false);
                        int i18 = kb6Var.v0;
                        sj5Var.setPadding(i18, 0, i18, 0);
                        lbVar = sj5Var;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return zt6.i(frameLayout4, frameLayout4, i3, i2);
                    case 5:
                        lp4 lp4Var = new lp4(context5, null);
                        if (kb6Var.b2 == 2) {
                            i12 = 22;
                        }
                        lp4Var.setViewType(i12);
                        lp4Var.setIsSingleCell(true);
                        lp4Var.setIgnoreHeightCheck(true);
                        lp4Var.setItemsCount(10);
                        lbVar = lp4Var;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return zt6.i(frameLayout4, frameLayout4, i3, i2);
                    case 6:
                        lbVar = new h82(kb6Var.getContext(), (byte) 12);
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return zt6.i(frameLayout4, frameLayout4, i3, i2);
                    case 7:
                        FrameLayout frameLayout7 = new FrameLayout(kb6Var.getContext());
                        frameLayout7.setPadding(nm.M(6.0f) + kb6Var.v0, 0, nm.M(6.0f) + kb6Var.v0, 0);
                        TextView textView6 = new TextView(context5);
                        if (kb6Var.K2 == null && qe2.N(kb6Var.a1())) {
                            kb6Var.K2 = new yy5(this, (byte) 10);
                        }
                        int M3 = nm.M(18.0f);
                        int M4 = nm.M(13.0f);
                        if (kb6Var.K2 == null) {
                            f = 18.0f;
                        } else {
                            f = 50.0f;
                        }
                        textView6.setPadding(M3, M4, nm.M(f), nm.M(13.0f));
                        textView6.setTextSize(1, 16.0f);
                        textView6.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                        textView6.setSingleLine(true);
                        frameLayout7.addView(textView6, euh.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                        int M5 = nm.M(8.0f);
                        int i19 = yle.Y6;
                        int u0 = yle.u0(i19, kb6Var.K0);
                        int i20 = yle.c6;
                        int p = so2.p(yle.u0(i20, kb6Var.K0), 76);
                        qw9 h0 = yle.h0(M5, M5, M5, M5, u0, p, p);
                        wme M6 = ane.M(i19);
                        wme g = ane.g(i20, 76);
                        ule uleVar4 = kb6Var.K0;
                        textView6.setBackground(h0);
                        ane.j(textView6, h0, M6, g, uleVar4);
                        ane.X(textView6, yle.A6, kb6Var.K0);
                        textView6.setOnClickListener(new View.OnClickListener(this) {
                            public final vc b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view7) {
                                byte b2 = r2;
                                vc vcVar = this.b;
                                switch (b2) {
                                    case 0:
                                        kb6 kb6Var2 = (kb6) vcVar.d;
                                        bp0.z0(kb6Var2.q1, kb6Var2.K0, kb6Var2.U1, null);
                                        return;
                                    case 1:
                                        kb6 kb6Var3 = (kb6) vcVar.d;
                                        nm.g(kb6Var3.X0());
                                        kb6Var3.dismiss();
                                        return;
                                    case 2:
                                        nm.g(((kb6) vcVar.d).X0());
                                        return;
                                    default:
                                        kb6 kb6Var4 = (kb6) vcVar.d;
                                        kb6Var4.K2.run();
                                        kb6Var4.dismiss();
                                        return;
                                }
                            }
                        });
                        if (kb6Var.K2 != null) {
                            ImageView imageView3 = new ImageView(kb6Var.getContext());
                            imageView3.setImageResource(2131232393);
                            ane.s(imageView3, yle.d5, kb6Var.K0, PorterDuff.Mode.SRC_ATOP);
                            imageView3.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                            int M7 = nm.M(20.0f);
                            int p2 = so2.p(yle.u0(i20, kb6Var.K0), 76);
                            qw9 h02 = yle.h0(M7, M7, M7, M7, 0, p2, p2);
                            wme g2 = ane.g(i20, 76);
                            ule uleVar5 = kb6Var.K0;
                            imageView3.setBackground(h02);
                            ane.j(imageView3, h02, null, g2, uleVar5);
                            frameLayout7.addView(imageView3, euh.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                            imageView3.setOnClickListener(new View.OnClickListener(this) {
                                public final vc b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view7) {
                                    byte b2 = r2;
                                    vc vcVar = this.b;
                                    switch (b2) {
                                        case 0:
                                            kb6 kb6Var2 = (kb6) vcVar.d;
                                            bp0.z0(kb6Var2.q1, kb6Var2.K0, kb6Var2.U1, null);
                                            return;
                                        case 1:
                                            kb6 kb6Var3 = (kb6) vcVar.d;
                                            nm.g(kb6Var3.X0());
                                            kb6Var3.dismiss();
                                            return;
                                        case 2:
                                            nm.g(((kb6) vcVar.d).X0());
                                            return;
                                        default:
                                            kb6 kb6Var4 = (kb6) vcVar.d;
                                            kb6Var4.K2.run();
                                            kb6Var4.dismiss();
                                            return;
                                    }
                                }
                            });
                        }
                        textView6.setText(kb6Var.X0());
                        textView6.setGravity(17);
                        frameLayout3 = frameLayout7;
                        lbVar = frameLayout3;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return zt6.i(frameLayout4, frameLayout4, i3, i2);
                    case 8:
                        ?? linearLayout2 = new LinearLayout(context5);
                        linearLayout2.setPadding(nm.M(6.0f) + kb6Var.v0, 0, nm.M(6.0f) + kb6Var.v0, 0);
                        linearLayout2.setOrientation(1);
                        lp6 lp6Var = new lp6(context5);
                        od6 od6Var = new od6(context5, null);
                        if (kb6Var.e1()) {
                            i4 = 2131753144;
                        } else {
                            i4 = 2131753145;
                        }
                        SpannableStringBuilder X2 = nm.X2(fj6.M0(i4, null));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131753143, null));
                        spannableStringBuilder.setSpan(new s41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = kb6Var.getContext().getResources().getDrawable(2131232074).mutate();
                        int i21 = yle.Rc;
                        mutate.setColorFilter(new PorterDuffColorFilter(i21, PorterDuff.Mode.SRC_IN));
                        to2 to2Var = new to2(0, mutate);
                        to2Var.a(i21);
                        to2Var.c(nm.M(18.0f));
                        to2Var.I = nm.M(11.0f);
                        to2Var.r = -nm.M(5.0f);
                        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
                        od6Var.setText(TextUtils.concat(X2, " ", nm.L2(spannableStringBuilder, spannableString, ">")));
                        od6Var.setTextSize(1, 14.0f);
                        od6Var.setLineSpacing(nm.M(3.0f), 1.0f);
                        ule uleVar6 = kb6Var.K0;
                        if (uleVar6 instanceof y73) {
                            ane.X(od6Var, yle.s6, uleVar6);
                        } else {
                            ane.X(od6Var, yle.A6, uleVar6);
                        }
                        od6Var.setGravity(1);
                        od6Var.setOnClickListener(new View.OnClickListener(this) {
                            public final vc b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view7) {
                                byte b2 = r2;
                                vc vcVar = this.b;
                                switch (b2) {
                                    case 0:
                                        kb6 kb6Var2 = (kb6) vcVar.d;
                                        bp0.z0(kb6Var2.q1, kb6Var2.K0, kb6Var2.U1, null);
                                        return;
                                    case 1:
                                        kb6 kb6Var3 = (kb6) vcVar.d;
                                        nm.g(kb6Var3.X0());
                                        kb6Var3.dismiss();
                                        return;
                                    case 2:
                                        nm.g(((kb6) vcVar.d).X0());
                                        return;
                                    default:
                                        kb6 kb6Var4 = (kb6) vcVar.d;
                                        kb6Var4.K2.run();
                                        kb6Var4.dismiss();
                                        return;
                                }
                            }
                        });
                        lp6Var.setOnClickListener(new t35(od6Var, (byte) 23));
                        if (kb6Var.f1()) {
                            w61 w61Var = new w61(kb6Var.K0, context5, true);
                            w61Var.i(fj6.M0(2131751690, null), false, true);
                            w61Var.setOnClickListener(new View.OnClickListener(this) {
                                public final vc b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view7) {
                                    byte b2 = r2;
                                    vc vcVar = this.b;
                                    switch (b2) {
                                        case 0:
                                            kb6 kb6Var2 = (kb6) vcVar.d;
                                            bp0.z0(kb6Var2.q1, kb6Var2.K0, kb6Var2.U1, null);
                                            return;
                                        case 1:
                                            kb6 kb6Var3 = (kb6) vcVar.d;
                                            nm.g(kb6Var3.X0());
                                            kb6Var3.dismiss();
                                            return;
                                        case 2:
                                            nm.g(((kb6) vcVar.d).X0());
                                            return;
                                        default:
                                            kb6 kb6Var4 = (kb6) vcVar.d;
                                            kb6Var4.K2.run();
                                            kb6Var4.dismiss();
                                            return;
                                    }
                                }
                            });
                            LinearLayout linearLayout3 = new LinearLayout(context5);
                            linearLayout3.addView(kb6Var.A2, euh.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                            linearLayout3.addView(w61Var, euh.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                            linearLayout2.addView(linearLayout3, euh.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                        } else {
                            linearLayout2.addView(kb6Var.z2, euh.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                        }
                        linearLayout2.addView(lp6Var, euh.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                        linearLayout2.addView(od6Var, euh.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                        frameLayout3 = linearLayout2;
                        lbVar = frameLayout3;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return zt6.i(frameLayout4, frameLayout4, i3, i2);
                    case 9:
                        ib6Var = new fb6(kb6Var, context5, kb6Var.K0);
                        i3 = -1;
                        i2 = -2;
                        frameLayout4 = ib6Var;
                        return zt6.i(frameLayout4, frameLayout4, i3, i2);
                    default:
                        ib6 ib6Var2 = new ib6(kb6Var, context5);
                        kb6Var.X1 = ib6Var2;
                        ib6Var = ib6Var2;
                        i3 = -1;
                        i2 = -2;
                        frameLayout4 = ib6Var;
                        return zt6.i(frameLayout4, frameLayout4, i3, i2);
                }
            case 11:
                q87 q87Var = (q87) obj;
                boolean z3 = q87Var.a;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                view3 = new f87(viewGroup.getContext(), q87Var, z3);
                            } else {
                                e eVar = q87Var.g;
                                ?? mn2Var = new mn2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                                if (q87Var.B) {
                                    ane.h(yle.X5, eVar.getResourceProvider(), mn2Var);
                                }
                                mn2Var.e(yle.X5, yle.U6, -1);
                                mn2Var.setViewType(15);
                                mn2Var.setMemberRequestButton(z3);
                                mn2Var.setIsSingleCell(true);
                                mn2Var.setItemsCount(1);
                                mn2Var.setTag(-33024);
                                h82Var = mn2Var;
                            }
                        } else {
                            view3 = new View(viewGroup.getContext());
                        }
                    } else {
                        h82 h82Var2 = new h82(viewGroup.getContext(), (byte) 13);
                        h82Var2.setTag(-33024);
                        h82Var = h82Var2;
                    }
                    view3 = h82Var;
                } else {
                    view3 = new View(viewGroup.getContext());
                }
                return new ci9(view3);
            case 12:
                jd7 jd7Var = new jd7(viewGroup.getContext());
                jd7Var.setLayoutParams(new oh9(-1, nm.M(50.0f)));
                return new ci9(jd7Var);
            case 13:
                ule uleVar7 = ((vz7) obj).f;
                Context context6 = viewGroup.getContext();
                int i22 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            bm5 bm5Var3 = new bm5(context6, uleVar7);
                            ane.h(yle.X5, uleVar7, bm5Var3);
                            bm5Var = bm5Var3;
                        } else {
                            bm5Var = new tma(context6, (y69) null);
                        }
                    } else {
                        b43 b43Var = new b43(70, uleVar7, context6);
                        b43Var.d = (byte) 61;
                        ane.h(yle.X5, uleVar7, b43Var);
                        bm5Var = b43Var;
                    }
                } else {
                    ?? frameLayout8 = new FrameLayout(context6);
                    RadioButton radioButton = new RadioButton(context6);
                    frameLayout8.b = radioButton;
                    radioButton.setSize(nm.M(20.0f));
                    ane.O(radioButton, yle.a7, yle.b7, uleVar7);
                    boolean z4 = fj6.a0;
                    if (z4) {
                        i5 = 5;
                    } else {
                        i5 = 3;
                    }
                    int i23 = i5 | 16;
                    int i24 = 20;
                    if (z4) {
                        i6 = 0;
                    } else {
                        i6 = 20;
                    }
                    float f2 = i6;
                    if (!z4) {
                        i24 = 0;
                    }
                    frameLayout8.addView(radioButton, euh.d(22, 22.0f, i23, f2, 0.0f, i24, 0.0f));
                    ki2 ki2Var = new ki2(24, uleVar7, context6);
                    frameLayout8.c = ki2Var;
                    int i25 = yle.X5;
                    ki2Var.b(-1, i25, yle.e7);
                    ki2Var.setDrawUnchecked(false);
                    ki2Var.setDrawBackgroundAsArc(3);
                    boolean z5 = fj6.a0;
                    if (z5) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    int i26 = i7 | 16;
                    int i27 = 18;
                    if (z5) {
                        i8 = 0;
                    } else {
                        i8 = 18;
                    }
                    float f3 = i8;
                    if (!z5) {
                        i27 = 0;
                    }
                    frameLayout8.addView(ki2Var, euh.d(26, 26.0f, i26, f3, 0.0f, i27, 0.0f));
                    ki2Var.a(true, false);
                    TextView textView7 = new TextView(context6);
                    frameLayout8.a = textView7;
                    ane.X(textView7, yle.A6, uleVar7);
                    nu8.x(textView7, 1, 16.0f, 1, 1);
                    textView7.setSingleLine(true);
                    textView7.setEllipsize(TextUtils.TruncateAt.END);
                    if (fj6.a0) {
                        i9 = 5;
                    } else {
                        i9 = 3;
                    }
                    textView7.setGravity(i9 | 16);
                    boolean z6 = fj6.a0;
                    if (!z6) {
                        i13 = 3;
                    }
                    int i28 = i13 | 16;
                    if (z6) {
                        i10 = 23;
                    } else {
                        i10 = 61;
                    }
                    float f4 = i10;
                    if (!z6) {
                        i22 = 23;
                    }
                    frameLayout8.addView(textView7, euh.d(-2, -2.0f, i28, f4, 0.0f, i22, 0.0f));
                    ane.h(i25, uleVar7, frameLayout8);
                    bm5Var = frameLayout8;
                }
                return zt6.i(bm5Var, bm5Var, -1, -2);
            case 14:
                Context context7 = viewGroup.getContext();
                pv8 pv8Var = (pv8) obj;
                View Y0 = pv8Var.Y0(context7, i);
                if (Y0 != null) {
                    return zt6.i(Y0, Y0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    ov8Var = new ov8(this, context7, pv8Var.K0);
                                } else {
                                    eje ejeVar = new eje(context7, pv8Var.K0);
                                    ejeVar.setBackground(true);
                                    String M0 = fj6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i29 = yle.Rc;
                                    ejeVar.setText(nm.L2(nm.S2(M0, i29, 0, new Runnable(this) {
                                        public final vc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            vc vcVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    f21.u(((pv8) vcVar.d).n2.getParentActivity(), fj6.M0(2131743611, null));
                                                    return;
                                                default:
                                                    f21.u(((pv8) vcVar.d).n2.getParentActivity(), fj6.M0(2131746314, null));
                                                    return;
                                            }
                                        }
                                    }, null), nm.S2(fj6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i29, 0, new Runnable(this) {
                                        public final vc b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            vc vcVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    f21.u(((pv8) vcVar.d).n2.getParentActivity(), fj6.M0(2131743611, null));
                                                    return;
                                                default:
                                                    f21.u(((pv8) vcVar.d).n2.getParentActivity(), fj6.M0(2131746314, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    ov8Var = ejeVar;
                                }
                            } else {
                                ov8Var = new t1(context7, (byte) 0);
                            }
                        } else {
                            ov8Var = new h82(context7, (byte) 21);
                        }
                    } else {
                        int i30 = yle.U6;
                        tma tmaVar2 = new tma(context7, yle.u0(i30, pv8Var.K0), 0);
                        ane.h(i30, pv8Var.K0, tmaVar2);
                        ov8Var = tmaVar2;
                    }
                } else {
                    mme mmeVar = new mme((byte) 11, context7, this);
                    pv8Var.m2 = mmeVar;
                    mmeVar.setOrientation(1);
                    View view7 = pv8Var.v2;
                    if (view7 == null) {
                        pv8Var.l2 = new zc4(context7, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i31 = yle.vk;
                        canvas.drawColor(so2.f(0.5f, yle.u0(i31, pv8Var.K0), yle.u0(yle.b5, pv8Var.K0)));
                        pv8Var.l2.setBackgroundBitmap(createBitmap);
                        by4 by4Var = pv8Var.l2.b;
                        by4Var.z = i31;
                        by4Var.A = yle.uk;
                        by4Var.b();
                        mmeVar.addView(pv8Var.l2, euh.r(160, 160, 1));
                    } else {
                        if (view7.getParent() != null) {
                            ((ViewGroup) pv8Var.v2.getParent()).removeView(pv8Var.v2);
                        }
                        pv8Var.V0(mmeVar);
                    }
                    if (pv8Var.H2 == null) {
                        FrameLayout frameLayout9 = new FrameLayout(context7);
                        pv8Var.H2 = frameLayout9;
                        frameLayout9.setClipChildren(false);
                        Integer num = pv8Var.o2;
                        if (num == null) {
                            intValue = yle.u0(yle.p6, pv8Var.K0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        pv8Var.I2 = new od6[2];
                        for (int i32 = 0; i32 < 2; i32++) {
                            pv8Var.I2[i32] = new ik(context7, pv8Var.K0, (byte) 7);
                            od6 od6Var2 = pv8Var.I2[i32];
                            if (i32 == 0) {
                                i11 = 0;
                            } else {
                                i11 = 8;
                            }
                            od6Var2.setVisibility(i11);
                            pv8Var.I2[i32].setTextSize(1, 16.0f);
                            pv8Var.I2[i32].setTypeface(nm.o());
                            pv8Var.I2[i32].setGravity(1);
                            ane.X(pv8Var.I2[i32], yle.A6, pv8Var.K0);
                            ane.G(pv8Var.I2[i32], yle.D6, pv8Var.K0);
                            pv8Var.H2.addView(pv8Var.I2[i32], euh.c(-2.0f, -1));
                        }
                    }
                    if (pv8Var.H2.getParent() != null) {
                        ((ViewGroup) pv8Var.H2.getParent()).removeView(pv8Var.H2);
                    }
                    mmeVar.addView(pv8Var.H2, euh.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (pv8Var.J2 == null) {
                        od6 od6Var3 = new od6(pv8Var.getContext(), pv8Var.K0);
                        pv8Var.J2 = od6Var3;
                        od6Var3.setTextSize(1, 14.0f);
                        pv8Var.J2.setGravity(1);
                        ane.X(pv8Var.J2, yle.A6, pv8Var.K0);
                        ane.G(pv8Var.J2, yle.D6, pv8Var.K0);
                    }
                    if (pv8Var.J2.getParent() != null) {
                        ((ViewGroup) pv8Var.J2.getParent()).removeView(pv8Var.J2);
                    }
                    mmeVar.addView(pv8Var.J2, euh.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    pv8Var.a1(false);
                    pv8Var.k2 = new wb(context7, (byte) 5);
                    tx5 tx5Var = new tx5((byte) 17, context7, this);
                    tx5Var.setClipChildren(false);
                    tx5Var.addView(pv8Var.k2);
                    tx5Var.addView(mmeVar);
                    zc4 zc4Var = pv8Var.l2;
                    ov8Var = tx5Var;
                    if (zc4Var != null) {
                        zc4Var.setStarParticlesView(pv8Var.k2);
                        ov8Var = tx5Var;
                    }
                }
                ov8Var.setLayoutParams(new oh9(-1, -2));
                pv8Var.U0(i, ov8Var);
                return new ci9(ov8Var);
            case 15:
                kf9 kf9Var = (kf9) obj;
                Context context8 = viewGroup.getContext();
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                view4 = new View(context8);
                            } else {
                                view4 = new bda(context8, true, false, kf9Var.K0, true);
                            }
                        } else {
                            view4 = new bm5(context8, 22);
                        }
                    } else {
                        int i33 = yle.U6;
                        View tmaVar3 = new tma(context8, yle.v0(null, i33, false), 0);
                        ane.h(i33, null, tmaVar3);
                        view4 = tmaVar3;
                    }
                } else {
                    jf9 jf9Var = new jf9(context8);
                    jf9Var.a(kf9Var.T1, kf9Var.R1);
                    view4 = jf9Var;
                }
                return zt6.i(view4, view4, -1, -2);
            case 16:
                if (i == 0) {
                    frameLayout5 = new kd5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context9 = viewGroup.getContext();
                    ?? frameLayout10 = new FrameLayout(context9);
                    cpa cpaVar = new cpa(2, null, context9);
                    frameLayout10.a = cpaVar;
                    cpaVar.r.setVisibility(8);
                    frameLayout10.addView(cpaVar);
                    frameLayout5 = frameLayout10;
                } else {
                    frameLayout5 = new yoa(0, null, viewGroup.getContext());
                }
                frameLayout5.setLayoutParams(new oh9(-1, -2));
                return new ci9(frameLayout5);
            case 17:
                m6a m6aVar = (m6a) obj;
                return new ci9(new l6a(m6aVar, m6aVar.getContext()));
            case 18:
                ?? view8 = new View(((v4b) obj).getContext());
                view8.a = 0;
                return new ci9(view8);
            case 19:
                ejb ejbVar = (ejb) obj;
                if (i != 0 && i != 1) {
                    view5 = new wjb(ejbVar.getContext(), ejbVar.K0);
                } else {
                    view5 = new View(ejbVar.getContext());
                    if (i == 0) {
                        M2 = (nm.q.y + nm.m) - nm.M(306.0f);
                    } else {
                        M2 = nm.M(54.0f);
                    }
                    view5.setLayoutParams(new oh9(-1, M2));
                }
                return new ci9(view5);
            case 20:
                pye pyeVar = new pye((rye) obj, viewGroup.getContext());
                pyeVar.setLayoutParams(new oh9(-2, -1));
                return new ci9(pyeVar);
            default:
                pxf pxfVar = (pxf) obj;
                return new ci9(new lxf(pxfVar.I, pxfVar.c));
        }
    }

    @Override
    public final void y(ci9 ci9Var) {
        boolean z;
        switch (this.c) {
            case 17:
                m6a m6aVar = (m6a) this.d;
                ArrayList arrayList = m6aVar.r;
                int b = ci9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    l6a l6aVar = (l6a) ci9Var.a;
                    if (((j6a) arrayList.get(b)).a.h == m6aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    l6aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(ci9 ci9Var, int i) {
    }

    private final void G(ci9 ci9Var, int i) {
    }
}
