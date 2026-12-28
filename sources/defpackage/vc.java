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
public final class vc extends jf9 {
    public final byte c;
    public final Object d;

    public vc(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void H(kg9 kg9Var, int i) {
        boolean z;
        p4a p4aVar;
        yz2 yz2Var;
        float f;
        View view = kg9Var.a;
        r4a r4aVar = (r4a) this.d;
        ArrayList arrayList = r4aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            o4a o4aVar = (o4a) arrayList.get(i);
            q4a q4aVar = (q4a) view;
            id9 id9Var = q4aVar.d;
            boolean z2 = true;
            if (id9Var != null && id9Var.equals(o4aVar.a)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                tL_reactionCount.reaction = o4aVar.a.g();
                tL_reactionCount.count = o4aVar.b;
                r4a r4aVar2 = q4aVar.s;
                p4a p4aVar2 = new p4a(q4aVar, r4aVar2.a, q4aVar, tL_reactionCount, r4aVar2.c);
                q4aVar.a = p4aVar2;
                p4aVar2.E.d(nm.M(29.0f), nm.M(100.0f));
                p4aVar = q4aVar.a;
                p4aVar.p = true;
                p4aVar.R = true;
            } else {
                p4aVar = q4aVar.a;
                p4aVar.v = o4aVar.b;
            }
            q4aVar.d = o4aVar.a;
            if (!z) {
                p4aVar.e = p4aVar.z;
            }
            p4aVar.z = nm.M(44.33f);
            q4aVar.a.t = !TextUtils.isEmpty(o4aVar.c);
            p4a p4aVar3 = q4aVar.a;
            boolean z3 = p4aVar3.t;
            uo uoVar = p4aVar3.F;
            if (z3) {
                uoVar.t(nz3.m(o4aVar.c, uoVar.a.getFontMetricsInt(), false, null, 0), !z, true);
            } else if (uoVar != null) {
                uoVar.t("", !z, true);
            }
            q4aVar.a.getClass();
            q4aVar.a.E.c(o4aVar.b, !z);
            p4a p4aVar4 = q4aVar.a;
            if (p4aVar4.E != null && (p4aVar4.v > 0 || p4aVar4.t)) {
                float f2 = p4aVar4.z;
                int ceil = (int) Math.ceil(yz2Var.l);
                if (q4aVar.a.t) {
                    f = 4.0f;
                } else {
                    f = 0.0f;
                }
                float M = nm.M(f) + ceil;
                p4a p4aVar5 = q4aVar.a;
                p4aVar4.z = (int) (M + p4aVar5.F.d + f2);
                p4aVar4 = p4aVar5;
            }
            if (z) {
                p4aVar4.e = p4aVar4.z;
            }
            p4aVar4.A = nm.M(28.0f);
            p4a p4aVar6 = q4aVar.a;
            p4aVar6.o = q4aVar.e;
            if (q4aVar.r) {
                p4aVar6.a();
            }
            if (!z) {
                q4aVar.requestLayout();
            }
            q4a q4aVar2 = (q4a) view;
            if (o4aVar.a.h != r4aVar.h) {
                z2 = false;
            }
            q4aVar2.a(z2, false);
        }
    }

    private final void I(defpackage.kg9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc.I(kg9, int):void");
    }

    private final void J(kg9 kg9Var, int i) {
        boolean z;
        int i2;
        lve lveVar = (lve) kg9Var.a;
        kve kveVar = (kve) ((nve) this.d).a0.get(i);
        nve nveVar = lveVar.s;
        cg0 cg0Var = lveVar.a;
        kve kveVar2 = lveVar.e;
        if (kveVar2 != null && kveVar2.a == kveVar.a && Objects.equals(kveVar2.b, kveVar.b)) {
            z = true;
        } else {
            z = false;
        }
        if (nveVar.d0 >= 1.0f && nveVar.n0 == null) {
            lveVar.setScaleX(1.0f);
            lveVar.setScaleY(1.0f);
            lveVar.setAlpha(1.0f);
        }
        lveVar.e = kveVar;
        if (!z) {
            cg0Var.setAnimatedEmojiDrawable(null);
            lveVar.h = null;
            lveVar.n = 0;
            if (kveVar.a != 0) {
                lveVar.f = null;
                cg0Var.setVisibility(0);
                cn cnVar = new cn(3, nveVar.a, kveVar.a);
                lveVar.h = cnVar;
                cg0Var.setAnimatedEmojiDrawable(cnVar);
            } else {
                if (kveVar.b.booleanValue()) {
                    i2 = 2131743440;
                } else {
                    i2 = 2131743439;
                }
                lveVar.f = ki6.M0(i2, null);
                cg0Var.setVisibility(8);
            }
            lveVar.setContentDescription(lveVar.f);
        }
        lveVar.a(z);
        lveVar.requestLayout();
        lveVar.invalidate();
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (kg9Var.f != 0) {
                    return false;
                }
                return true;
            case 1:
                return false;
            case 2:
                if (kg9Var.f != 4) {
                    return false;
                }
                return true;
            case 3:
                if (kg9Var.f != 1) {
                    return false;
                }
                return true;
            case 4:
                if (kg9Var.f != 3) {
                    return false;
                }
                return true;
            case 5:
            case 6:
                return false;
            case 7:
                return true;
            case 8:
                is4 is4Var = (is4) obj;
                if (kg9Var.f != 2 || kg9Var.b() < is4Var.l2 || kg9Var.b() > is4Var.m2) {
                    return false;
                }
                return true;
            case 9:
                int i = kg9Var.f;
                if (i != 1) {
                    if (i != 0) {
                        return false;
                    }
                    b25 b25Var = (b25) obj;
                    if (b25Var.k1 != 0 && b25Var.o1 != Integer.MAX_VALUE) {
                        return false;
                    }
                }
                return true;
            case 10:
                gb6 gb6Var = (gb6) obj;
                int i2 = gb6Var.b2;
                if ((i2 == 11 || i2 == 34) && !gb6Var.S1) {
                    return false;
                }
                int i3 = kg9Var.f;
                if (i3 != 1 && i3 != 4) {
                    return false;
                }
                return true;
            case 11:
                if (kg9Var.f != 0) {
                    return false;
                }
                return true;
            case 12:
                return true;
            case 13:
                int i4 = kg9Var.f;
                if (i4 != 0 && i4 != 2) {
                    return false;
                }
                return true;
            case 14:
                if (kg9Var.f != 1) {
                    return false;
                }
                return true;
            case 15:
                if (kg9Var.f != 3) {
                    return false;
                }
                return true;
            case 16:
                int i5 = kg9Var.f;
                if (i5 != 1 && i5 != 2) {
                    return false;
                }
                return true;
            case 17:
                return true;
            case 18:
                return false;
            case 19:
                if (kg9Var.f != 2) {
                    return false;
                }
                return true;
            case 20:
            default:
                return true;
        }
    }

    public final xa7 E(int i) {
        e4a e4aVar = (e4a) this.d;
        int i2 = e4aVar.w;
        if (i >= i2 && i < e4aVar.x) {
            return (xa7) e4aVar.e.get(i - i2);
        }
        int i3 = e4aVar.H;
        if (i >= i3 && i < e4aVar.I) {
            return (xa7) e4aVar.f.get(i - i3);
        }
        return null;
    }

    public final void K(int i, int i2) {
        int[] iArr = ((c3b) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    public final void L(List list) {
        k77 k77Var = (k77) this.d;
        ArrayList arrayList = k77Var.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = 0;
        while (i < list.size()) {
            long j = ((ewb) list.get(i)).user_id;
            int i2 = i + 1;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                } else if (((ewb) list.get(i2)).user_id == j) {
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
            p(!k77Var.B ? 1 : 0, arrayList.size());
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
                mg1 mg1Var = (mg1) obj;
                kf9 kf9Var = mg1Var.b;
                ArrayList arrayList = mg1Var.w;
                if (kf9Var != null) {
                    ArrayList arrayList2 = kf9Var.O2;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    } else {
                        kf9Var.O2 = new ArrayList();
                    }
                    if (arrayList.size() > 0) {
                        mg1Var.b.O2.add(Long.valueOf(nm.y2(3, arrayList.size() + 3)));
                    }
                }
                if (arrayList.size() > 0) {
                    i = arrayList.size() + 2;
                }
                return i + 3;
            case 3:
                return ((mb2) obj).l3.R.size() + 2;
            case 4:
                c33 c33Var = (c33) obj;
                if (c33Var.T1) {
                    return c33Var.S1.size() + 3;
                }
                if (c33Var.U1) {
                    return 2;
                }
                return 1;
            case 5:
                if (!((ni3) obj).a2.h()) {
                    return 3;
                }
                return 1;
            case 6:
                return ((bd4) obj).d.size();
            case 7:
                return ((mm4) obj).i3.size();
            case 8:
                return ((is4) obj).i2;
            case 9:
                ArrayList arrayList3 = ((b25) obj).m1;
                if (!arrayList3.isEmpty()) {
                    i = arrayList3.size() + 1;
                }
                return i + 1;
            case 10:
                return ((gb6) obj).e2;
            case 11:
                k77 k77Var = (k77) obj;
                int size = k77Var.c.size() + (!k77Var.B ? 1 : 0);
                if (!k77Var.c.isEmpty() && k77Var.x) {
                    i = 1;
                }
                return i + size;
            case 12:
                return ((ec7) obj).c.size();
            case 13:
                return ((py7) obj).h;
            case 14:
                return ((xt8) obj).Z1;
            case 15:
                return ((sd9) obj).S1.size() + 3;
            case 16:
                return ((e4a) obj).r;
            case 17:
                return ((r4a) obj).r.size();
            case 18:
                return ((c3b) obj).R2.length;
            case 19:
                return ((jhb) obj).l1.size() + 2;
            case 20:
                return ((nve) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        ny7 ny7Var;
        switch (this.c) {
            case 13:
                py7 py7Var = (py7) this.d;
                int i2 = py7Var.H;
                if (i >= i2 && i < py7Var.I) {
                    ny7Var = (ny7) py7Var.b.get(i - i2);
                } else {
                    int i3 = py7Var.n;
                    if (i >= i3 && i < py7Var.r) {
                        ny7Var = (ny7) py7Var.a.get(i - i3);
                    } else {
                        ny7Var = null;
                    }
                }
                if (ny7Var != null) {
                    return ny7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == py7Var.y) {
                    return 2L;
                }
                if (i == py7Var.s) {
                    return 3L;
                }
                if (i == py7Var.w) {
                    return 4L;
                }
                if (i == py7Var.x) {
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
                if (i > ((mb2) obj).l3.R.size()) {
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
                return ((zc4) ((bd4) obj).d.get(i)).a;
            case 7:
            case 12:
            case 17:
            case 18:
            default:
                return super.d(i);
            case 8:
                is4 is4Var = (is4) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == is4Var.j2 || i == is4Var.n2 || i == is4Var.r2) {
                    return 1;
                }
                if (i == is4Var.k2 || i == is4Var.o2) {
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
                gb6 gb6Var = (gb6) obj;
                if (gb6Var.f2 == i) {
                    return 0;
                }
                if (gb6Var.g2 == i) {
                    return 2;
                }
                if (gb6Var.h2 == i) {
                    return 3;
                }
                if (gb6Var.k2 == i) {
                    return 5;
                }
                if (gb6Var.l2 == i) {
                    return 6;
                }
                if (gb6Var.T1 == i) {
                    return 7;
                }
                if (gb6Var.m2 == i) {
                    return 8;
                }
                ArrayList arrayList = gb6Var.o2;
                if (arrayList != null && i >= (i2 = gb6Var.n2) && i <= arrayList.size() + i2) {
                    return 9;
                }
                int i3 = gb6Var.b2;
                if (i3 == 5 || i3 == 11 || i3 == 34) {
                    return 4;
                }
                return 1;
            case 11:
                k77 k77Var = (k77) obj;
                if (i == 0 && !k77Var.B) {
                    return 2;
                }
                if (i == b() - 1 && !k77Var.c.isEmpty() && k77Var.x) {
                    return 4;
                }
                return 0;
            case 13:
                py7 py7Var = (py7) obj;
                if (i < py7Var.H || i >= py7Var.I) {
                    if (i == 0 || i == py7Var.y) {
                        return 1;
                    }
                    if (i == py7Var.s) {
                        return 2;
                    }
                    if (i == py7Var.w || i == py7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 14:
                xt8 xt8Var = (xt8) obj;
                if (i != xt8Var.a2) {
                    if (i >= xt8Var.b2 && i < xt8Var.c2) {
                        return xt8Var.W0();
                    }
                    if (i >= xt8Var.d2 && i < xt8Var.e2) {
                        return 1;
                    }
                    if (i == xt8Var.f2) {
                        return 2;
                    }
                    if (i == xt8Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == xt8Var.h2) {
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
                e4a e4aVar = (e4a) obj;
                if (i == e4aVar.s || i == e4aVar.y) {
                    return 0;
                }
                xa7 E = E(i);
                if (E != null && E.V3()) {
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
    public final void t(defpackage.kg9 r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        int M;
        FrameLayout frameLayout;
        wie wieVar;
        String a0;
        String a02;
        LinearLayout linearLayout;
        View view2;
        FrameLayout frameLayout2;
        FrameLayout fs4Var;
        boolean z;
        View z15Var;
        FrameLayout lbVar;
        float f;
        int i2;
        int i3;
        FrameLayout frameLayout3;
        int i4;
        FrameLayout frameLayout4;
        eb6 eb6Var;
        View view3;
        g82 g82Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        zl5 zl5Var;
        int intValue;
        int i11;
        wt8 wt8Var;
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
                int q1 = aje.q1(0.5f, aje.u0(aje.y8, bdVar.d));
                int i14 = 55;
                if (i == 0) {
                    view = new ad(bdVar, context);
                } else if (i == 1) {
                    view = new zc(bdVar, context);
                } else if (i == 3) {
                    TextView k = g59.k(context, 1, 13.0f);
                    k.setTypeface(nm.o());
                    k.setTextColor(q1);
                    k.setSingleLine();
                    if (!ki6.a0) {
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
                    if (!ki6.a0) {
                        i13 = 3;
                    }
                    textView.setGravity(i13 | 16);
                    textView.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                    textView.setText(ki6.M0(2131754270, null));
                    i14 = 48;
                    view = textView;
                }
                if (i == 0) {
                    M = -2;
                } else {
                    M = nm.M(i14);
                }
                view.setLayoutParams(new wf9(-1, M));
                return new kg9(view);
            case 1:
                return new kg9(((fz0) obj).R1);
            case 2:
                mg1 mg1Var = (mg1) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    return null;
                                }
                                return new kg9(new fg1(this, mg1Var.getParentActivity(), mg1Var.getResourceProvider()));
                            }
                            return new kg9(new gg1(mg1Var, mg1Var.getParentActivity()));
                        }
                        return new kg9(new jge(mg1Var.getParentActivity()));
                    }
                    lg1 lg1Var = new lg1(mg1Var, mg1Var.getParentActivity());
                    lg1Var.setTag(-33024);
                    return new kg9(lg1Var);
                }
                return new kg9(new zl5(mg1Var.getParentActivity()));
            case 3:
                mb2 mb2Var = (mb2) obj;
                wie wieVar2 = mb2Var.r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return null;
                        }
                        return new kg9(new jge(12, wieVar2, mb2Var.getContext()));
                    }
                    return new kg9(new fg1(this, mb2Var.getContext(), wieVar2));
                }
                return new kg9(new zl5(mb2Var.getContext(), wieVar2));
            case 4:
                c33 c33Var = (c33) obj;
                Context context2 = viewGroup.getContext();
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            boolean z2 = c33Var.V1;
                            ?? t1Var = new t1((byte) 7, context2, false);
                            t1Var.setOrientation(1);
                            ?? imageView = new ImageView(context2);
                            imageView.setAutoRepeat(true);
                            imageView.f(2131624340, 112, 112, null);
                            imageView.d();
                            t1Var.addView(imageView, nqh.t(112, 112, 49, 0, 24, 0, 0));
                            TextView textView2 = new TextView(context2);
                            textView2.setTypeface(nm.o());
                            if (z2) {
                                wieVar = null;
                                a0 = ki6.a0(null, null, 2131744356, new Object[0]);
                            } else {
                                wieVar = null;
                                a0 = ki6.a0(null, null, 2131744353, new Object[0]);
                            }
                            textView2.setText(a0);
                            textView2.setTextSize(1, 20.0f);
                            cke.X(textView2, aje.A6, wieVar);
                            t1Var.addView(textView2, nqh.t(-2, -2, 1, 0, 14, 0, 7));
                            TextView textView3 = new TextView(context2);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setGravity(1);
                            cke.X(textView3, aje.d5, null);
                            if (z2) {
                                a02 = ki6.a0(null, null, 2131742903, new Object[0]);
                            } else {
                                a02 = ki6.a0(null, null, 2131742778, new Object[0]);
                            }
                            textView3.setText(a02);
                            textView3.setLineSpacing(textView3.getLineSpacingExtra(), textView3.getLineSpacingMultiplier() * 1.1f);
                            t1Var.addView(textView3, nqh.t(-2, -2, 1, 28, 0, 28, 17));
                            frameLayout = t1Var;
                        } else {
                            frameLayout = new qj5(context2, 1, 0, false);
                        }
                    } else {
                        frameLayout = new zl5(context2, 22);
                    }
                } else {
                    jge jgeVar = new jge(context2);
                    cke.h(aje.U6, c33Var.K0, jgeVar);
                    jgeVar.setTopPadding(17);
                    jgeVar.setBottomPadding(17);
                    frameLayout = jgeVar;
                }
                frameLayout.setLayoutParams(new wf9(-1, -2));
                return new kg9(frameLayout);
            case 5:
                ni3 ni3Var = (ni3) obj;
                if (i == 0) {
                    linearLayout = ni3Var.X1;
                } else if (i == 2) {
                    View view6 = ni3Var.Y1;
                    wf9 wf9Var = new wf9(-1, -2);
                    int i15 = ni3Var.v0;
                    ((ViewGroup.MarginLayoutParams) wf9Var).leftMargin = i15;
                    ((ViewGroup.MarginLayoutParams) wf9Var).rightMargin = i15;
                    view6.setLayoutParams(wf9Var);
                    linearLayout = view6;
                } else {
                    ?? jgeVar2 = new jge(viewGroup.getContext());
                    jgeVar2.setFixedSize(12);
                    int i16 = aje.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(aje.v0(null, i16, false));
                    cke.x(jgeVar2, colorDrawable, i16, null, PorterDuff.Mode.SRC_IN);
                    vo2 vo2Var = new vo2(colorDrawable, aje.Y0(viewGroup.getContext(), 2131231239, aje.V6));
                    vo2Var.x = true;
                    jgeVar2.setBackgroundDrawable(vo2Var);
                    linearLayout = jgeVar2;
                }
                return new kg9(linearLayout);
            case 6:
                bd4 bd4Var = (bd4) obj;
                wie wieVar3 = bd4Var.a;
                if (i == 0) {
                    view2 = new t51(bd4Var, bd4Var.getContext());
                } else if (i == 2) {
                    view2 = new so4(bd4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context3 = bd4Var.getContext();
                    ?? frameLayout6 = new FrameLayout(context3);
                    ImageView imageView2 = new ImageView(context3);
                    frameLayout6.c = imageView2;
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout6.addView(imageView2, nqh.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView4 = new TextView(context3);
                    frameLayout6.a = textView4;
                    textView4.setTypeface(nm.o());
                    cke.X(textView4, aje.A6, wieVar3);
                    textView4.setTextSize(1, 14.0f);
                    frameLayout6.addView(textView4, nqh.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView5 = new TextView(context3);
                    frameLayout6.b = textView5;
                    cke.X(textView5, aje.s6, wieVar3);
                    textView5.setTextSize(1, 14.0f);
                    frameLayout6.addView(textView5, nqh.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = frameLayout6;
                }
                return ss6.i(view2, view2, -1, -2);
            case 7:
                jm4 jm4Var = new jm4(viewGroup.getContext(), ((mm4) obj).r2);
                ?? kg9Var = new kg9(jm4Var);
                kg9Var.v = jm4Var;
                jm4Var.setLayoutParams(new wf9(-2, nm.M(30.0f)));
                return kg9Var;
            case 8:
                is4 is4Var = (is4) obj;
                if (i == 0) {
                    Context context4 = is4Var.getContext();
                    if (!(is4Var.T1 instanceof v6d) && is4Var.U1 == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    hs4 hs4Var = new hs4(is4Var, context4, z, is4Var.Z1, is4Var.X1, is4Var.Y1);
                    is4Var.h2 = hs4Var;
                    frameLayout2 = hs4Var;
                } else {
                    if (i == 1) {
                        fs4Var = new jge(is4Var.getContext());
                        cke.h(aje.U6, null, fs4Var);
                    } else if (i == 2) {
                        fs4Var = new qj5(is4Var.getContext(), 1, 0, false);
                        cke.h(aje.X5, null, fs4Var);
                    } else if (i == 3) {
                        fs4Var = new fs4(is4Var.getContext());
                        cke.h(aje.X5, null, fs4Var);
                    } else {
                        frameLayout2 = null;
                    }
                    frameLayout2 = fs4Var;
                }
                return new kg9(frameLayout2);
            case 9:
                b25 b25Var = (b25) obj;
                if (i == 2) {
                    x15 x15Var = new x15(b25Var, viewGroup.getContext());
                    x15Var.setLayoutParams(new wf9(-1, -2));
                    return new kg9(x15Var);
                }
                if (i == 0) {
                    z15Var = new a25(b25Var, viewGroup.getContext());
                } else {
                    z15Var = new z15(b25Var, viewGroup.getContext());
                }
                z15Var.setLayoutParams(new wf9(-1, nm.M(44.0f)));
                return new kg9(z15Var);
            case 10:
                gb6 gb6Var = (gb6) obj;
                Context context5 = viewGroup.getContext();
                switch (i) {
                    case 1:
                        lbVar = new lb(context5, new g6(this, (byte) 8), true, 9);
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return ss6.i(frameLayout4, frameLayout4, i3, i2);
                    case 2:
                        int i17 = aje.U6;
                        View ykaVar = new yka(context5, aje.u0(i17, gb6Var.K0), 0);
                        cke.h(i17, gb6Var.K0, ykaVar);
                        lbVar = ykaVar;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return ss6.i(frameLayout4, frameLayout4, i3, i2);
                    case 3:
                        View zl5Var2 = new zl5(context5);
                        zl5Var2.setPadding(0, 0, 0, nm.M(8.0f));
                        lbVar = zl5Var2;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return ss6.i(frameLayout4, frameLayout4, i3, i2);
                    case 4:
                        View qj5Var = new qj5(1, 0, gb6Var.K0, context5, false, false);
                        int i18 = gb6Var.v0;
                        qj5Var.setPadding(i18, 0, i18, 0);
                        lbVar = qj5Var;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return ss6.i(frameLayout4, frameLayout4, i3, i2);
                    case 5:
                        kp4 kp4Var = new kp4(context5, null);
                        if (gb6Var.b2 == 2) {
                            i12 = 22;
                        }
                        kp4Var.setViewType(i12);
                        kp4Var.setIsSingleCell(true);
                        kp4Var.setIgnoreHeightCheck(true);
                        kp4Var.setItemsCount(10);
                        lbVar = kp4Var;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return ss6.i(frameLayout4, frameLayout4, i3, i2);
                    case 6:
                        lbVar = new g82(gb6Var.getContext(), (byte) 12);
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return ss6.i(frameLayout4, frameLayout4, i3, i2);
                    case 7:
                        FrameLayout frameLayout7 = new FrameLayout(gb6Var.getContext());
                        frameLayout7.setPadding(nm.M(6.0f) + gb6Var.v0, 0, nm.M(6.0f) + gb6Var.v0, 0);
                        TextView textView6 = new TextView(context5);
                        if (gb6Var.K2 == null && pe2.N(gb6Var.a1())) {
                            gb6Var.K2 = new xy5(this, (byte) 10);
                        }
                        int M3 = nm.M(18.0f);
                        int M4 = nm.M(13.0f);
                        if (gb6Var.K2 == null) {
                            f = 18.0f;
                        } else {
                            f = 50.0f;
                        }
                        textView6.setPadding(M3, M4, nm.M(f), nm.M(13.0f));
                        textView6.setTextSize(1, 16.0f);
                        textView6.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                        textView6.setSingleLine(true);
                        frameLayout7.addView(textView6, nqh.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                        int M5 = nm.M(8.0f);
                        int i19 = aje.Y6;
                        int u0 = aje.u0(i19, gb6Var.K0);
                        int i20 = aje.c6;
                        int p = ro2.p(aje.u0(i20, gb6Var.K0), 76);
                        wu9 h0 = aje.h0(M5, M5, M5, M5, u0, p, p);
                        yje M6 = cke.M(i19);
                        yje g = cke.g(i20, 76);
                        wie wieVar4 = gb6Var.K0;
                        textView6.setBackground(h0);
                        cke.j(textView6, h0, M6, g, wieVar4);
                        cke.X(textView6, aje.A6, gb6Var.K0);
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
                                        gb6 gb6Var2 = (gb6) vcVar.d;
                                        bp0.z0(gb6Var2.q1, gb6Var2.K0, gb6Var2.U1, null);
                                        return;
                                    case 1:
                                        gb6 gb6Var3 = (gb6) vcVar.d;
                                        nm.g(gb6Var3.X0());
                                        gb6Var3.dismiss();
                                        return;
                                    case 2:
                                        nm.g(((gb6) vcVar.d).X0());
                                        return;
                                    default:
                                        gb6 gb6Var4 = (gb6) vcVar.d;
                                        gb6Var4.K2.run();
                                        gb6Var4.dismiss();
                                        return;
                                }
                            }
                        });
                        if (gb6Var.K2 != null) {
                            ImageView imageView3 = new ImageView(gb6Var.getContext());
                            imageView3.setImageResource(2131232393);
                            cke.s(imageView3, aje.d5, gb6Var.K0, PorterDuff.Mode.SRC_ATOP);
                            imageView3.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                            int M7 = nm.M(20.0f);
                            int p2 = ro2.p(aje.u0(i20, gb6Var.K0), 76);
                            wu9 h02 = aje.h0(M7, M7, M7, M7, 0, p2, p2);
                            yje g2 = cke.g(i20, 76);
                            wie wieVar5 = gb6Var.K0;
                            imageView3.setBackground(h02);
                            cke.j(imageView3, h02, null, g2, wieVar5);
                            frameLayout7.addView(imageView3, nqh.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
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
                                            gb6 gb6Var2 = (gb6) vcVar.d;
                                            bp0.z0(gb6Var2.q1, gb6Var2.K0, gb6Var2.U1, null);
                                            return;
                                        case 1:
                                            gb6 gb6Var3 = (gb6) vcVar.d;
                                            nm.g(gb6Var3.X0());
                                            gb6Var3.dismiss();
                                            return;
                                        case 2:
                                            nm.g(((gb6) vcVar.d).X0());
                                            return;
                                        default:
                                            gb6 gb6Var4 = (gb6) vcVar.d;
                                            gb6Var4.K2.run();
                                            gb6Var4.dismiss();
                                            return;
                                    }
                                }
                            });
                        }
                        textView6.setText(gb6Var.X0());
                        textView6.setGravity(17);
                        frameLayout3 = frameLayout7;
                        lbVar = frameLayout3;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return ss6.i(frameLayout4, frameLayout4, i3, i2);
                    case 8:
                        ?? linearLayout2 = new LinearLayout(context5);
                        linearLayout2.setPadding(nm.M(6.0f) + gb6Var.v0, 0, nm.M(6.0f) + gb6Var.v0, 0);
                        linearLayout2.setOrientation(1);
                        qo6 qo6Var = new qo6(context5);
                        kd6 kd6Var = new kd6(context5, null);
                        if (gb6Var.e1()) {
                            i4 = 2131753144;
                        } else {
                            i4 = 2131753145;
                        }
                        SpannableStringBuilder X2 = nm.X2(ki6.M0(i4, null));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753143, null));
                        spannableStringBuilder.setSpan(new r41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = gb6Var.getContext().getResources().getDrawable(2131232074).mutate();
                        int i21 = aje.Rc;
                        mutate.setColorFilter(new PorterDuffColorFilter(i21, PorterDuff.Mode.SRC_IN));
                        so2 so2Var = new so2(0, mutate);
                        so2Var.a(i21);
                        so2Var.c(nm.M(18.0f));
                        so2Var.I = nm.M(11.0f);
                        so2Var.r = -nm.M(5.0f);
                        spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
                        kd6Var.setText(TextUtils.concat(X2, " ", nm.L2(spannableStringBuilder, spannableString, ">")));
                        kd6Var.setTextSize(1, 14.0f);
                        kd6Var.setLineSpacing(nm.M(3.0f), 1.0f);
                        wie wieVar6 = gb6Var.K0;
                        if (wieVar6 instanceof x73) {
                            cke.X(kd6Var, aje.s6, wieVar6);
                        } else {
                            cke.X(kd6Var, aje.A6, wieVar6);
                        }
                        kd6Var.setGravity(1);
                        kd6Var.setOnClickListener(new View.OnClickListener(this) {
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
                                        gb6 gb6Var2 = (gb6) vcVar.d;
                                        bp0.z0(gb6Var2.q1, gb6Var2.K0, gb6Var2.U1, null);
                                        return;
                                    case 1:
                                        gb6 gb6Var3 = (gb6) vcVar.d;
                                        nm.g(gb6Var3.X0());
                                        gb6Var3.dismiss();
                                        return;
                                    case 2:
                                        nm.g(((gb6) vcVar.d).X0());
                                        return;
                                    default:
                                        gb6 gb6Var4 = (gb6) vcVar.d;
                                        gb6Var4.K2.run();
                                        gb6Var4.dismiss();
                                        return;
                                }
                            }
                        });
                        qo6Var.setOnClickListener(new s35(kd6Var, (byte) 23));
                        if (gb6Var.f1()) {
                            v61 v61Var = new v61(gb6Var.K0, context5, true);
                            v61Var.i(ki6.M0(2131751690, null), false, true);
                            v61Var.setOnClickListener(new View.OnClickListener(this) {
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
                                            gb6 gb6Var2 = (gb6) vcVar.d;
                                            bp0.z0(gb6Var2.q1, gb6Var2.K0, gb6Var2.U1, null);
                                            return;
                                        case 1:
                                            gb6 gb6Var3 = (gb6) vcVar.d;
                                            nm.g(gb6Var3.X0());
                                            gb6Var3.dismiss();
                                            return;
                                        case 2:
                                            nm.g(((gb6) vcVar.d).X0());
                                            return;
                                        default:
                                            gb6 gb6Var4 = (gb6) vcVar.d;
                                            gb6Var4.K2.run();
                                            gb6Var4.dismiss();
                                            return;
                                    }
                                }
                            });
                            LinearLayout linearLayout3 = new LinearLayout(context5);
                            linearLayout3.addView(gb6Var.A2, nqh.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                            linearLayout3.addView(v61Var, nqh.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                            linearLayout2.addView(linearLayout3, nqh.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                        } else {
                            linearLayout2.addView(gb6Var.z2, nqh.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                        }
                        linearLayout2.addView(qo6Var, nqh.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                        linearLayout2.addView(kd6Var, nqh.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                        frameLayout3 = linearLayout2;
                        lbVar = frameLayout3;
                        i2 = -2;
                        i3 = -1;
                        frameLayout4 = lbVar;
                        return ss6.i(frameLayout4, frameLayout4, i3, i2);
                    case 9:
                        eb6Var = new bb6(gb6Var, context5, gb6Var.K0);
                        i3 = -1;
                        i2 = -2;
                        frameLayout4 = eb6Var;
                        return ss6.i(frameLayout4, frameLayout4, i3, i2);
                    default:
                        eb6 eb6Var2 = new eb6(gb6Var, context5);
                        gb6Var.X1 = eb6Var2;
                        eb6Var = eb6Var2;
                        i3 = -1;
                        i2 = -2;
                        frameLayout4 = eb6Var;
                        return ss6.i(frameLayout4, frameLayout4, i3, i2);
                }
            case 11:
                k77 k77Var = (k77) obj;
                boolean z3 = k77Var.a;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                view3 = new y67(viewGroup.getContext(), k77Var, z3);
                            } else {
                                e eVar = k77Var.g;
                                ?? ln2Var = new ln2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                                if (k77Var.B) {
                                    cke.h(aje.X5, eVar.getResourceProvider(), ln2Var);
                                }
                                ln2Var.e(aje.X5, aje.U6, -1);
                                ln2Var.setViewType(15);
                                ln2Var.setMemberRequestButton(z3);
                                ln2Var.setIsSingleCell(true);
                                ln2Var.setItemsCount(1);
                                ln2Var.setTag(-33024);
                                g82Var = ln2Var;
                            }
                        } else {
                            view3 = new View(viewGroup.getContext());
                        }
                    } else {
                        g82 g82Var2 = new g82(viewGroup.getContext(), (byte) 13);
                        g82Var2.setTag(-33024);
                        g82Var = g82Var2;
                    }
                    view3 = g82Var;
                } else {
                    view3 = new View(viewGroup.getContext());
                }
                return new kg9(view3);
            case 12:
                dc7 dc7Var = new dc7(viewGroup.getContext());
                dc7Var.setLayoutParams(new wf9(-1, nm.M(50.0f)));
                return new kg9(dc7Var);
            case 13:
                wie wieVar7 = ((py7) obj).f;
                Context context6 = viewGroup.getContext();
                int i22 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            zl5 zl5Var3 = new zl5(context6, wieVar7);
                            cke.h(aje.X5, wieVar7, zl5Var3);
                            zl5Var = zl5Var3;
                        } else {
                            zl5Var = new yka(context6, (g59) null);
                        }
                    } else {
                        a43 a43Var = new a43(70, wieVar7, context6);
                        a43Var.d = (byte) 61;
                        cke.h(aje.X5, wieVar7, a43Var);
                        zl5Var = a43Var;
                    }
                } else {
                    ?? frameLayout8 = new FrameLayout(context6);
                    RadioButton radioButton = new RadioButton(context6);
                    frameLayout8.b = radioButton;
                    radioButton.setSize(nm.M(20.0f));
                    cke.O(radioButton, aje.a7, aje.b7, wieVar7);
                    boolean z4 = ki6.a0;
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
                    frameLayout8.addView(radioButton, nqh.d(22, 22.0f, i23, f2, 0.0f, i24, 0.0f));
                    ji2 ji2Var = new ji2(24, wieVar7, context6);
                    frameLayout8.c = ji2Var;
                    int i25 = aje.X5;
                    ji2Var.b(-1, i25, aje.e7);
                    ji2Var.setDrawUnchecked(false);
                    ji2Var.setDrawBackgroundAsArc(3);
                    boolean z5 = ki6.a0;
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
                    frameLayout8.addView(ji2Var, nqh.d(26, 26.0f, i26, f3, 0.0f, i27, 0.0f));
                    ji2Var.a(true, false);
                    TextView textView7 = new TextView(context6);
                    frameLayout8.a = textView7;
                    cke.X(textView7, aje.A6, wieVar7);
                    vs8.x(textView7, 1, 16.0f, 1, 1);
                    textView7.setSingleLine(true);
                    textView7.setEllipsize(TextUtils.TruncateAt.END);
                    if (ki6.a0) {
                        i9 = 5;
                    } else {
                        i9 = 3;
                    }
                    textView7.setGravity(i9 | 16);
                    boolean z6 = ki6.a0;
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
                    frameLayout8.addView(textView7, nqh.d(-2, -2.0f, i28, f4, 0.0f, i22, 0.0f));
                    cke.h(i25, wieVar7, frameLayout8);
                    zl5Var = frameLayout8;
                }
                return ss6.i(zl5Var, zl5Var, -1, -2);
            case 14:
                Context context7 = viewGroup.getContext();
                xt8 xt8Var = (xt8) obj;
                View Y0 = xt8Var.Y0(context7, i);
                if (Y0 != null) {
                    return ss6.i(Y0, Y0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    wt8Var = new wt8(this, context7, xt8Var.K0);
                                } else {
                                    ige igeVar = new ige(context7, xt8Var.K0);
                                    igeVar.setBackground(true);
                                    String M0 = ki6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i29 = aje.Rc;
                                    igeVar.setText(nm.L2(nm.S2(M0, i29, 0, new Runnable(this) {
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
                                                    e21.u(((xt8) vcVar.d).n2.getParentActivity(), ki6.M0(2131743645, null));
                                                    return;
                                                default:
                                                    e21.u(((xt8) vcVar.d).n2.getParentActivity(), ki6.M0(2131746347, null));
                                                    return;
                                            }
                                        }
                                    }, null), nm.S2(ki6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i29, 0, new Runnable(this) {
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
                                                    e21.u(((xt8) vcVar.d).n2.getParentActivity(), ki6.M0(2131743645, null));
                                                    return;
                                                default:
                                                    e21.u(((xt8) vcVar.d).n2.getParentActivity(), ki6.M0(2131746347, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    wt8Var = igeVar;
                                }
                            } else {
                                wt8Var = new t1(context7, (byte) 0);
                            }
                        } else {
                            wt8Var = new g82(context7, (byte) 21);
                        }
                    } else {
                        int i30 = aje.U6;
                        yka ykaVar2 = new yka(context7, aje.u0(i30, xt8Var.K0), 0);
                        cke.h(i30, xt8Var.K0, ykaVar2);
                        wt8Var = ykaVar2;
                    }
                } else {
                    oje ojeVar = new oje((byte) 11, context7, this);
                    xt8Var.m2 = ojeVar;
                    ojeVar.setOrientation(1);
                    View view7 = xt8Var.v2;
                    if (view7 == null) {
                        xt8Var.l2 = new yc4(context7, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i31 = aje.vk;
                        canvas.drawColor(ro2.f(0.5f, aje.u0(i31, xt8Var.K0), aje.u0(aje.b5, xt8Var.K0)));
                        xt8Var.l2.setBackgroundBitmap(createBitmap);
                        ay4 ay4Var = xt8Var.l2.b;
                        ay4Var.z = i31;
                        ay4Var.A = aje.uk;
                        ay4Var.b();
                        ojeVar.addView(xt8Var.l2, nqh.r(160, 160, 1));
                    } else {
                        if (view7.getParent() != null) {
                            ((ViewGroup) xt8Var.v2.getParent()).removeView(xt8Var.v2);
                        }
                        xt8Var.V0(ojeVar);
                    }
                    if (xt8Var.H2 == null) {
                        FrameLayout frameLayout9 = new FrameLayout(context7);
                        xt8Var.H2 = frameLayout9;
                        frameLayout9.setClipChildren(false);
                        Integer num = xt8Var.o2;
                        if (num == null) {
                            intValue = aje.u0(aje.p6, xt8Var.K0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        xt8Var.I2 = new kd6[2];
                        for (int i32 = 0; i32 < 2; i32++) {
                            xt8Var.I2[i32] = new ik(context7, xt8Var.K0, (byte) 7);
                            kd6 kd6Var2 = xt8Var.I2[i32];
                            if (i32 == 0) {
                                i11 = 0;
                            } else {
                                i11 = 8;
                            }
                            kd6Var2.setVisibility(i11);
                            xt8Var.I2[i32].setTextSize(1, 16.0f);
                            xt8Var.I2[i32].setTypeface(nm.o());
                            xt8Var.I2[i32].setGravity(1);
                            cke.X(xt8Var.I2[i32], aje.A6, xt8Var.K0);
                            cke.G(xt8Var.I2[i32], aje.D6, xt8Var.K0);
                            xt8Var.H2.addView(xt8Var.I2[i32], nqh.c(-2.0f, -1));
                        }
                    }
                    if (xt8Var.H2.getParent() != null) {
                        ((ViewGroup) xt8Var.H2.getParent()).removeView(xt8Var.H2);
                    }
                    ojeVar.addView(xt8Var.H2, nqh.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (xt8Var.J2 == null) {
                        kd6 kd6Var3 = new kd6(xt8Var.getContext(), xt8Var.K0);
                        xt8Var.J2 = kd6Var3;
                        kd6Var3.setTextSize(1, 14.0f);
                        xt8Var.J2.setGravity(1);
                        cke.X(xt8Var.J2, aje.A6, xt8Var.K0);
                        cke.G(xt8Var.J2, aje.D6, xt8Var.K0);
                    }
                    if (xt8Var.J2.getParent() != null) {
                        ((ViewGroup) xt8Var.J2.getParent()).removeView(xt8Var.J2);
                    }
                    ojeVar.addView(xt8Var.J2, nqh.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    xt8Var.a1(false);
                    xt8Var.k2 = new wb(context7, (byte) 5);
                    sx5 sx5Var = new sx5((byte) 17, context7, this);
                    sx5Var.setClipChildren(false);
                    sx5Var.addView(xt8Var.k2);
                    sx5Var.addView(ojeVar);
                    yc4 yc4Var = xt8Var.l2;
                    wt8Var = sx5Var;
                    if (yc4Var != null) {
                        yc4Var.setStarParticlesView(xt8Var.k2);
                        wt8Var = sx5Var;
                    }
                }
                wt8Var.setLayoutParams(new wf9(-1, -2));
                xt8Var.U0(i, wt8Var);
                return new kg9(wt8Var);
            case 15:
                sd9 sd9Var = (sd9) obj;
                Context context8 = viewGroup.getContext();
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                view4 = new View(context8);
                            } else {
                                view4 = new hba(context8, true, false, sd9Var.K0, true);
                            }
                        } else {
                            view4 = new zl5(context8, 22);
                        }
                    } else {
                        int i33 = aje.U6;
                        View ykaVar3 = new yka(context8, aje.v0(null, i33, false), 0);
                        cke.h(i33, null, ykaVar3);
                        view4 = ykaVar3;
                    }
                } else {
                    rd9 rd9Var = new rd9(context8);
                    rd9Var.a(sd9Var.T1, sd9Var.R1);
                    view4 = rd9Var;
                }
                return ss6.i(view4, view4, -1, -2);
            case 16:
                if (i == 0) {
                    frameLayout5 = new id5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context9 = viewGroup.getContext();
                    ?? frameLayout10 = new FrameLayout(context9);
                    hna hnaVar = new hna(2, null, context9);
                    frameLayout10.a = hnaVar;
                    hnaVar.r.setVisibility(8);
                    frameLayout10.addView(hnaVar);
                    frameLayout5 = frameLayout10;
                } else {
                    frameLayout5 = new dna(0, null, viewGroup.getContext());
                }
                frameLayout5.setLayoutParams(new wf9(-1, -2));
                return new kg9(frameLayout5);
            case 17:
                r4a r4aVar = (r4a) obj;
                return new kg9(new q4a(r4aVar, r4aVar.getContext()));
            case 18:
                ?? view8 = new View(((c3b) obj).getContext());
                view8.a = 0;
                return new kg9(view8);
            case 19:
                jhb jhbVar = (jhb) obj;
                if (i != 0 && i != 1) {
                    view5 = new bib(jhbVar.getContext(), jhbVar.K0);
                } else {
                    view5 = new View(jhbVar.getContext());
                    if (i == 0) {
                        M2 = (nm.q.y + nm.m) - nm.M(306.0f);
                    } else {
                        M2 = nm.M(54.0f);
                    }
                    view5.setLayoutParams(new wf9(-1, M2));
                }
                return new kg9(view5);
            case 20:
                lve lveVar = new lve((nve) obj, viewGroup.getContext());
                lveVar.setLayoutParams(new wf9(-2, -1));
                return new kg9(lveVar);
            default:
                ttf ttfVar = (ttf) obj;
                return new kg9(new ptf(ttfVar.I, ttfVar.c));
        }
    }

    @Override
    public final void y(kg9 kg9Var) {
        boolean z;
        switch (this.c) {
            case 17:
                r4a r4aVar = (r4a) this.d;
                ArrayList arrayList = r4aVar.r;
                int b = kg9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    q4a q4aVar = (q4a) kg9Var.a;
                    if (((o4a) arrayList.get(b)).a.h == r4aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q4aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(kg9 kg9Var, int i) {
    }

    private final void G(kg9 kg9Var, int i) {
    }
}
