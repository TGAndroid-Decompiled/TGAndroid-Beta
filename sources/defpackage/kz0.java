package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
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
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;
public final class kz0 extends an9 {
    public final byte c;
    public final Object d;

    public kz0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final boolean D(co9 co9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = co9Var.f;
                if (i != 1 && (i != 0 || ((c55) this.d).q1 != Integer.MAX_VALUE)) {
                    return false;
                }
                return true;
            case 5:
                return true;
            case 6:
                int i2 = co9Var.f;
                if (i2 != 0 && i2 != 2) {
                    return false;
                }
                return true;
            case 7:
                if (co9Var.f != 1) {
                    return false;
                }
                return true;
            case 8:
                int i3 = co9Var.f;
                if (i3 != 1 && i3 != 2) {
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

    public final ug7 E(int i) {
        rca rcaVar = (rca) this.d;
        int i2 = rcaVar.w;
        if (i >= i2 && i < rcaVar.x) {
            return (ug7) rcaVar.e.get(i - i2);
        }
        int i3 = rcaVar.H;
        if (i >= i3 && i < rcaVar.I) {
            return (ug7) rcaVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((pcb) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override
    public final int b() {
        int size;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                if (((nk3) obj).a2.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((xf4) obj).d.size();
            case 3:
                return ((jp4) obj).j3.size();
            case 4:
                ArrayList arrayList = ((c55) obj).m1;
                if (arrayList.isEmpty()) {
                    size = 0;
                } else {
                    size = arrayList.size() + 1;
                }
                return size + 1;
            case 5:
                return ((di7) obj).c.size();
            case 6:
                return ((l48) obj).h;
            case 7:
                return ((z09) obj).Z1;
            case 8:
                return ((rca) obj).r;
            case 9:
                return ((fda) obj).r.size();
            case 10:
                return ((pcb) obj).R2.length;
            case 11:
                return ((fjc) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        j48 j48Var;
        switch (this.c) {
            case 6:
                l48 l48Var = (l48) this.d;
                int i2 = l48Var.H;
                if (i >= i2 && i < l48Var.I) {
                    j48Var = (j48) l48Var.b.get(i - i2);
                } else {
                    int i3 = l48Var.n;
                    if (i >= i3 && i < l48Var.r) {
                        j48Var = (j48) l48Var.a.get(i - i3);
                    } else {
                        j48Var = null;
                    }
                }
                if (j48Var != null) {
                    return j48Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == l48Var.y) {
                    return 2L;
                }
                if (i == l48Var.s) {
                    return 3L;
                }
                if (i == l48Var.w) {
                    return 4L;
                }
                if (i == l48Var.x) {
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
                return ((vf4) ((xf4) obj).d.get(i)).a;
            case 3:
            case 5:
            default:
                return super.d(i);
            case 4:
                if (i == b() - 1) {
                    return 2;
                }
                if (i == 0) {
                    return 0;
                }
                return 1;
            case 6:
                l48 l48Var = (l48) obj;
                if (i < l48Var.H || i >= l48Var.I) {
                    if (i == 0 || i == l48Var.y) {
                        return 1;
                    }
                    if (i == l48Var.s) {
                        return 2;
                    }
                    if (i == l48Var.w || i == l48Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                z09 z09Var = (z09) obj;
                if (i != z09Var.a2) {
                    if (i >= z09Var.b2 && i < z09Var.c2) {
                        return z09Var.V0();
                    }
                    if (i >= z09Var.d2 && i < z09Var.e2) {
                        return 1;
                    }
                    if (i == z09Var.f2) {
                        return 2;
                    }
                    if (i == z09Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == z09Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                rca rcaVar = (rca) obj;
                if (i == rcaVar.s || i == rcaVar.y) {
                    return 0;
                }
                ug7 E = E(i);
                if (E != null && E.N3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(co9 co9Var, int i) {
        TextView textView;
        byte b;
        int u0;
        float f;
        String d;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int f1;
        boolean z5;
        float f2;
        int f12;
        boolean z6;
        float f3;
        String M0;
        String M02;
        boolean z7;
        dda ddaVar;
        z13 z13Var;
        float f4;
        int i2;
        byte b2 = this.c;
        j48 j48Var = null;
        boolean z8 = true;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                return;
            case 2:
                xf4 xf4Var = (xf4) obj;
                ArrayList arrayList = xf4Var.d;
                if (((vf4) arrayList.get(i)).a == 1) {
                    wf4 wf4Var = (wf4) co9Var.a;
                    wf4Var.c.setColorFilter(new PorterDuffColorFilter(xf4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    wf4Var.c.setImageDrawable(xf4Var.getContext().getDrawable(((vf4) arrayList.get(i)).b));
                    wf4Var.a.setText(((vf4) arrayList.get(i)).c);
                    wf4Var.b.setText(((vf4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((ip4) co9Var).v.setData((hp4) ((jp4) obj).j3.get(i));
                return;
            case 4:
                c55 c55Var = (c55) obj;
                HashSet hashSet = c55Var.s1;
                int i3 = co9Var.f;
                View view = co9Var.a;
                if (i3 == 2) {
                    view.requestLayout();
                    return;
                } else if (i == 0) {
                    a55 a55Var = (a55) view;
                    u45 u45Var = a55Var.a;
                    c55 c55Var2 = a55Var.c;
                    Object obj2 = c55.Q1;
                    u45Var.setChecked(c55Var2.x0());
                    return;
                } else {
                    y45 y45Var = (y45) c55Var.m1.get(i - 1);
                    z45 z45Var = (z45) view;
                    xf0 xf0Var = z45Var.b;
                    TextView textView2 = z45Var.f;
                    TextView textView3 = z45Var.e;
                    u45 u45Var2 = z45Var.a;
                    c55 c55Var3 = z45Var.h;
                    HashSet hashSet2 = c55Var3.n1;
                    byte b3 = c55Var3.k1;
                    u45Var2.setChecked(hashSet2.contains(Long.valueOf(y45Var.a)));
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = y45Var.e;
                    b55 b55Var = z45Var.c;
                    if (stargiftattributebackdrop != null) {
                        b55Var.setVisibility(0);
                        xf0Var.setVisibility(8);
                        b55Var.c = y45Var.e;
                        b55Var.a.setShader(null);
                        b55Var.invalidate();
                        textView = textView3;
                    } else {
                        b55Var.setVisibility(8);
                        xf0Var.setVisibility(0);
                        TLRPC.Document document = y45Var.d;
                        if (document != null) {
                            textView = textView3;
                            xf0Var.k(qy5.b(document), "56_56_firstframe", qy5.c(kj4.x(document.thumbs, cm.M(56.0f), false, null, false), document), "56_56", av3.f(document, j6c.U6, 0.3f, null), document);
                        } else {
                            textView = textView3;
                            xf0Var.c();
                        }
                    }
                    String str = y45Var.b;
                    if (str == null) {
                        str = "";
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    if (y45Var.c >= 0 && b3 != 0) {
                        b = b3;
                        if (b != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(y45Var.c));
                            spannableStringBuilder.setSpan(new wqc(cm.o()), length, spannableStringBuilder.length(), 33);
                        }
                    } else {
                        b = b3;
                    }
                    z45Var.d.setText(spannableStringBuilder);
                    if (b == 0 && y45Var.j) {
                        textView.setVisibility(0);
                        textView.setText(on6.M0(2131750019, null).toUpperCase());
                        textView.setTypeface(cm.o());
                        textView.setTextColor(j6c.u0(j6c.Bi, c55Var3.K0));
                        textView.setBackground(j6c.Y(cm.M(4.4f), j6c.u0(j6c.xi, c55Var3.K0)));
                        textView.setTranslationY(cm.M(1.0f));
                    } else if (b == 1 && !TextUtils.isEmpty(y45Var.f)) {
                        textView.setTypeface(null);
                        textView.setTranslationY(0.0f);
                        textView.setVisibility(0);
                        textView.setText(y45Var.f);
                        Integer num = y45Var.g;
                        if (num != null) {
                            u0 = num.intValue();
                        } else {
                            u0 = j6c.u0(j6c.C6, c55Var3.K0);
                        }
                        textView.setTextColor(u0);
                        int M = cm.M(7.0f);
                        if (y45Var.g != null) {
                            f = 0.15f;
                        } else {
                            f = 0.13f;
                        }
                        textView.setBackground(j6c.Y(M, j6c.p1(f, u0)));
                    } else {
                        textView.setVisibility(8);
                    }
                    if (c55Var3.B0()) {
                        textView2.setVisibility(0);
                        double d2 = y45Var.h;
                        if (d2 >= 0.0d) {
                            if (d2 >= 100.0d) {
                                d = on6.E(Math.round(d2), ',');
                            } else {
                                double round = Math.round(d2 * 10.0d) / 10.0d;
                                if (round == Math.floor(round)) {
                                    d = Long.toString((long) round);
                                } else {
                                    d = Double.toString(round);
                                }
                            }
                            textView2.setText(d);
                            textView2.setAlpha(1.0f);
                        } else if (d2 == -2.0d) {
                            textView2.setText("—");
                            textView2.setAlpha(0.5f);
                        } else {
                            textView2.setText("…");
                            textView2.setAlpha(0.5f);
                        }
                    } else {
                        textView2.setVisibility(8);
                    }
                    if (c55Var.B0() && y45Var.h < 0.0d && c55Var.o1 != null && !hashSet.contains(Long.valueOf(y45Var.a))) {
                        hashSet.add(Long.valueOf(y45Var.a));
                        tq1 tq1Var = c55Var.o1;
                        it9 it9Var = (it9) tq1Var.c;
                        c55 c55Var4 = (c55) tq1Var.e;
                        long j = tq1Var.b;
                        HashMap hashMap = (HashMap) tq1Var.f;
                        it9Var.getClass();
                        if (!((boolean[]) tq1Var.d)[0]) {
                            c55Var4.s1.remove(Long.valueOf(y45Var.a));
                            return;
                        }
                        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                        getresalestargifts.gift_id = j;
                        getresalestargifts.offset = "";
                        getresalestargifts.limit = 1;
                        getresalestargifts.sort_by_price = true;
                        it9Var.d.x(getresalestargifts);
                        getresalestargifts.flags |= 8;
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = y45Var.a;
                        getresalestargifts.attributes.add(stargiftattributeidmodel);
                        it9Var.O.add(Integer.valueOf(it9Var.getConnectionsManager().sendRequest(getresalestargifts, new nh8(hashMap, y45Var, c55Var4, (byte) 10))));
                        return;
                    }
                    return;
                }
            case 5:
                di7 di7Var = (di7) obj;
                ((ci7) co9Var.a).a((TLObject) di7Var.c.get(i), ((Integer) di7Var.b.get(i)).intValue(), false);
                return;
            case 6:
                l48 l48Var = (l48) obj;
                f6c f6cVar = l48Var.f;
                int i4 = co9Var.f;
                View view2 = co9Var.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            c63 c63Var = (c63) view2;
                            Drawable drawable = c63Var.getContext().getResources().getDrawable(2131232589);
                            Drawable drawable2 = c63Var.getContext().getResources().getDrawable(2131232590);
                            int i5 = j6c.H6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            m7c.x(c63Var, drawable, i5, f6cVar, mode);
                            m7c.x(c63Var, drawable2, j6c.e7, f6cVar, mode);
                            pq2 pq2Var = new pq2(drawable, drawable2);
                            c63Var.a.l(on6.M0(2131743325, null), false);
                            c63Var.b.setImageDrawable(pq2Var);
                            c63Var.c = false;
                            return;
                        }
                        return;
                    }
                    qq5 qq5Var = (qq5) view2;
                    if (i == 0) {
                        qq5Var.setText(on6.M0(2131743731, null));
                        return;
                    } else if (i == l48Var.y) {
                        qq5Var.setText(on6.M0(2131743809, null));
                        return;
                    } else {
                        return;
                    }
                }
                k48 k48Var = (k48) view2;
                int i6 = l48Var.H;
                if (i >= i6 && i < l48Var.I) {
                    j48Var = (j48) l48Var.b.get(i - i6);
                }
                int i7 = l48Var.n;
                if (i >= i7 && i < l48Var.r) {
                    j48Var = (j48) l48Var.a.get(i - i7);
                }
                if (j48Var != null) {
                    if (k48Var.e == j48Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (j48Var == l48Var.K) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (l48Var.M.get(j48Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    k48Var.e = j48Var;
                    k48Var.a.setText(j48Var.f);
                    if (i == l48Var.I - 1) {
                        z8 = false;
                    }
                    k48Var.d = z8;
                    k48Var.b.a(z2, z);
                    k48Var.c.a(z3, z);
                    return;
                }
                return;
            case 7:
                View view3 = co9Var.a;
                z09 z09Var = (z09) obj;
                int i8 = z09Var.d2;
                if (i >= i8 && i < z09Var.e2) {
                    n09 n09Var = (n09) view3;
                    j19 j19Var = (j19) z09Var.R1.get(i - i8);
                    if (i == z09Var.e2 - 1) {
                        z8 = false;
                    }
                    n09Var.a(j19Var, z8);
                    return;
                } else if (i >= z09Var.b2 && i < z09Var.c2) {
                    z09Var.W0(view3);
                    return;
                } else {
                    return;
                }
            case 8:
                rca rcaVar = (rca) obj;
                ho4 ho4Var = rcaVar.N;
                int i9 = co9Var.f;
                View view4 = co9Var.a;
                if (i9 == 0) {
                    og5 og5Var = (og5) view4;
                    if (i == rcaVar.s) {
                        String M03 = on6.M0(2131751303, null);
                        boolean equals = og5Var.getText().equals(M03);
                        boolean z9 = rcaVar.L;
                        if (equals) {
                            if (z9) {
                                M02 = on6.M0(2131747039, null);
                            } else {
                                M02 = on6.M0(2131745656, null);
                            }
                            boolean z10 = rcaVar.L;
                            nj njVar = og5Var.b;
                            njVar.c(M02, true, z10);
                            njVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M0 = on6.M0(2131747039, null);
                        } else {
                            M0 = on6.M0(2131745656, null);
                        }
                        og5Var.b(M03, M0, new qca(this));
                        return;
                    } else if (i == rcaVar.y) {
                        og5Var.b(on6.M0(2131745968, null), on6.M0(2131745093, null), new b19(this, (byte) 19));
                        return;
                    } else {
                        return;
                    }
                }
                ug7 E = E(i);
                if (E != null) {
                    if (rcaVar.M.k() && i >= rcaVar.w && i < rcaVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        oca ocaVar = (oca) view4;
                        m7c.h(j6c.X5, null, ocaVar);
                        jwa jwaVar = ocaVar.a;
                        if (jwaVar.getMessage() == null) {
                            f12 = 0;
                        } else {
                            f12 = jwaVar.getMessage().f1();
                        }
                        jwaVar.c(E, true);
                        int f13 = jwaVar.getMessage().f1();
                        ho4Var.a = ug7.B0(jwaVar.getMessage().k);
                        ho4Var.b = f13;
                        boolean b4 = rcaVar.M.b(ho4Var);
                        if (f12 == E.f1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        jwaVar.b(b4, z6);
                        if (f12 != E.f1()) {
                            z8 = false;
                        }
                        if (jwaVar.S != z4) {
                            jwaVar.S = z4;
                            if (!z8) {
                                if (z4) {
                                    f3 = 1.0f;
                                } else {
                                    f3 = 0.0f;
                                }
                                jwaVar.T = f3;
                            }
                            jwaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        fwa fwaVar = (fwa) view4;
                        if (fwaVar.getMessage() == null) {
                            f1 = 0;
                        } else {
                            f1 = fwaVar.getMessage().f1();
                        }
                        fwaVar.f(E, true);
                        int f14 = fwaVar.getMessage().f1();
                        ho4Var.a = ug7.B0(fwaVar.getMessage().k);
                        ho4Var.b = f14;
                        boolean b5 = rcaVar.M.b(ho4Var);
                        if (f1 == E.f1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        fwaVar.e(b5, z5);
                        if (f1 != E.f1()) {
                            z8 = false;
                        }
                        if (fwaVar.h0 != z4) {
                            fwaVar.h0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                fwaVar.i0 = f2;
                            }
                            fwaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = co9Var.a;
                fda fdaVar = (fda) obj;
                ArrayList arrayList2 = fdaVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    cda cdaVar = (cda) arrayList2.get(i);
                    eda edaVar = (eda) view5;
                    vk9 vk9Var = edaVar.d;
                    if (vk9Var != null && vk9Var.equals(cdaVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = cdaVar.a.g();
                        tL_reactionCount.count = cdaVar.b;
                        fda fdaVar2 = edaVar.s;
                        dda ddaVar2 = new dda(edaVar, fdaVar2.a, edaVar, tL_reactionCount, fdaVar2.c);
                        edaVar.a = ddaVar2;
                        ddaVar2.E.d(cm.M(29.0f), cm.M(100.0f));
                        ddaVar = edaVar.a;
                        ddaVar.p = true;
                        ddaVar.R = true;
                    } else {
                        ddaVar = edaVar.a;
                        ddaVar.v = cdaVar.b;
                    }
                    edaVar.d = cdaVar.a;
                    if (!z7) {
                        ddaVar.e = ddaVar.z;
                    }
                    ddaVar.z = cm.M(44.33f);
                    edaVar.a.t = !TextUtils.isEmpty(cdaVar.c);
                    dda ddaVar3 = edaVar.a;
                    boolean z11 = ddaVar3.t;
                    jo joVar = ddaVar3.F;
                    if (z11) {
                        joVar.t(m14.m(cdaVar.c, joVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (joVar != null) {
                        joVar.t("", !z7, true);
                    }
                    edaVar.a.getClass();
                    edaVar.a.E.c(cdaVar.b, !z7);
                    dda ddaVar4 = edaVar.a;
                    if (ddaVar4.E != null && (ddaVar4.v > 0 || ddaVar4.t)) {
                        float f5 = ddaVar4.z;
                        int ceil = (int) Math.ceil(z13Var.l);
                        if (edaVar.a.t) {
                            f4 = 4.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        float M2 = cm.M(f4) + ceil;
                        dda ddaVar5 = edaVar.a;
                        ddaVar4.z = (int) (M2 + ddaVar5.F.d + f5);
                        ddaVar4 = ddaVar5;
                    }
                    if (z7) {
                        ddaVar4.e = ddaVar4.z;
                    }
                    ddaVar4.A = cm.M(28.0f);
                    dda ddaVar6 = edaVar.a;
                    ddaVar6.o = edaVar.e;
                    if (edaVar.r) {
                        ddaVar6.a();
                    }
                    if (!z7) {
                        edaVar.requestLayout();
                    }
                    eda edaVar2 = (eda) view5;
                    if (cdaVar.a.h != fdaVar.h) {
                        z8 = false;
                    }
                    edaVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((pcb) obj).R2;
                lz0 lz0Var = (lz0) co9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (lz0Var.a != i10) {
                    lz0Var.a = i10;
                    lz0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                djc djcVar = (djc) co9Var.a;
                cjc cjcVar = (cjc) ((fjc) obj).a0.get(i);
                fjc fjcVar = djcVar.s;
                xf0 xf0Var2 = djcVar.a;
                cjc cjcVar2 = djcVar.e;
                if (cjcVar2 == null || cjcVar2.a != cjcVar.a || !Objects.equals(cjcVar2.b, cjcVar.b)) {
                    z8 = false;
                }
                if (fjcVar.d0 >= 1.0f && fjcVar.n0 == null) {
                    djcVar.setScaleX(1.0f);
                    djcVar.setScaleY(1.0f);
                    djcVar.setAlpha(1.0f);
                }
                djcVar.e = cjcVar;
                if (!z8) {
                    xf0Var2.setAnimatedEmojiDrawable(null);
                    djcVar.h = null;
                    djcVar.n = 0;
                    if (cjcVar.a != 0) {
                        djcVar.f = null;
                        xf0Var2.setVisibility(0);
                        rm rmVar = new rm(3, fjcVar.a, cjcVar.a);
                        djcVar.h = rmVar;
                        xf0Var2.setAnimatedEmojiDrawable(rmVar);
                    } else {
                        if (cjcVar.b.booleanValue()) {
                            i2 = 2131743513;
                        } else {
                            i2 = 2131743512;
                        }
                        djcVar.f = on6.M0(i2, null);
                        xf0Var2.setVisibility(8);
                    }
                    djcVar.setContentDescription(djcVar.f);
                }
                djcVar.a(z8);
                djcVar.requestLayout();
                djcVar.invalidate();
                return;
            default:
                ((khd) co9Var.a).a = WallpapersListActivity.m0[i];
                return;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        View z45Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        qq5 qq5Var;
        int intValue;
        int i8;
        y09 y09Var;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new co9(((mz0) obj).R1);
            case 1:
                nk3 nk3Var = (nk3) obj;
                if (i == 0) {
                    linearLayout = nk3Var.X1;
                } else if (i == 2) {
                    View view2 = nk3Var.Y1;
                    on9 on9Var = new on9(-1, -2);
                    int i11 = nk3Var.v0;
                    ((ViewGroup.MarginLayoutParams) on9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) on9Var).rightMargin = i11;
                    view2.setLayoutParams(on9Var);
                    linearLayout = view2;
                } else {
                    r3c r3cVar = new r3c(viewGroup.getContext());
                    r3cVar.setFixedSize(12);
                    int i12 = j6c.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(j6c.v0(null, i12, false));
                    m7c.x(r3cVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    pq2 pq2Var = new pq2(colorDrawable, j6c.W0(viewGroup.getContext(), 2131231238, j6c.V6));
                    pq2Var.x = true;
                    r3cVar.setBackgroundDrawable(pq2Var);
                    linearLayout = r3cVar;
                }
                return new co9(linearLayout);
            case 2:
                xf4 xf4Var = (xf4) obj;
                f6c f6cVar = xf4Var.a;
                if (i == 0) {
                    view = new uf4(xf4Var, xf4Var.getContext());
                } else if (i == 2) {
                    view = new qr4(xf4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = xf4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, zdf.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(cm.o());
                    m7c.X(textView, j6c.A6, f6cVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, zdf.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    m7c.X(textView2, j6c.s6, f6cVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, zdf.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return ny6.g(view, view, -1, -2);
            case 3:
                gp4 gp4Var = new gp4(viewGroup.getContext(), ((jp4) obj).r2);
                ?? co9Var = new co9(gp4Var);
                co9Var.v = gp4Var;
                gp4Var.setLayoutParams(new on9(-2, cm.M(30.0f)));
                return co9Var;
            case 4:
                c55 c55Var = (c55) obj;
                if (i == 2) {
                    x45 x45Var = new x45(c55Var, viewGroup.getContext());
                    x45Var.setLayoutParams(new on9(-1, -2));
                    return new co9(x45Var);
                }
                if (i == 0) {
                    z45Var = new a55(c55Var, viewGroup.getContext());
                } else {
                    z45Var = new z45(c55Var, viewGroup.getContext());
                }
                z45Var.setLayoutParams(new on9(-1, cm.M(44.0f)));
                return new co9(z45Var);
            case 5:
                ci7 ci7Var = new ci7(viewGroup.getContext());
                ci7Var.setLayoutParams(new on9(-1, cm.M(50.0f)));
                return new co9(ci7Var);
            case 6:
                f6c f6cVar2 = ((l48) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            qq5 qq5Var2 = new qq5(context2, f6cVar2);
                            m7c.h(j6c.X5, f6cVar2, qq5Var2);
                            qq5Var = qq5Var2;
                        } else {
                            qq5Var = new aua(context2, (le9) null);
                        }
                    } else {
                        c63 c63Var = new c63(70, f6cVar2, context2);
                        c63Var.d = (byte) 61;
                        m7c.h(j6c.X5, f6cVar2, c63Var);
                        qq5Var = c63Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(cm.M(20.0f));
                    m7c.O(radioButton, j6c.a7, j6c.b7, f6cVar2);
                    boolean z = on6.a0;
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
                    frameLayout3.addView(radioButton, zdf.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    ck2 ck2Var = new ck2(24, f6cVar2, context2);
                    frameLayout3.c = ck2Var;
                    int i15 = j6c.X5;
                    ck2Var.b(-1, i15, j6c.e7);
                    ck2Var.setDrawUnchecked(false);
                    ck2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = on6.a0;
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
                    frameLayout3.addView(ck2Var, zdf.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    ck2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    m7c.X(textView3, j6c.A6, f6cVar2);
                    wz8.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (on6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = on6.a0;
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
                    frameLayout3.addView(textView3, zdf.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    m7c.h(i15, f6cVar2, frameLayout3);
                    qq5Var = frameLayout3;
                }
                return ny6.g(qq5Var, qq5Var, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                z09 z09Var = (z09) obj;
                View X0 = z09Var.X0(context3, i);
                if (X0 != null) {
                    return ny6.g(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    y09Var = new y09(this, context3, z09Var.K0);
                                } else {
                                    q3c q3cVar = new q3c(context3, z09Var.K0);
                                    q3cVar.setBackground(true);
                                    String M0 = on6.M0(2131749394, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = j6c.Rc;
                                    q3cVar.setText(cm.J2(cm.Q2(M0, i19, 0, new Runnable(this) {
                                        public final kz0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            kz0 kz0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    l21.u(((z09) kz0Var.d).n2.getParentActivity(), on6.M0(2131743716, null));
                                                    return;
                                                default:
                                                    l21.u(((z09) kz0Var.d).n2.getParentActivity(), on6.M0(2131746389, null));
                                                    return;
                                            }
                                        }
                                    }, null), cm.Q2(on6.M0(2131749395, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final kz0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            kz0 kz0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    l21.u(((z09) kz0Var.d).n2.getParentActivity(), on6.M0(2131743716, null));
                                                    return;
                                                default:
                                                    l21.u(((z09) kz0Var.d).n2.getParentActivity(), on6.M0(2131746389, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    y09Var = q3cVar;
                                }
                            } else {
                                y09Var = new t1(context3, (byte) 0);
                            }
                        } else {
                            y09Var = new q92(context3, (byte) 20);
                        }
                    } else {
                        int i20 = j6c.U6;
                        aua auaVar = new aua(context3, j6c.u0(i20, z09Var.K0), 0);
                        m7c.h(i20, z09Var.K0, auaVar);
                        y09Var = auaVar;
                    }
                } else {
                    y6c y6cVar = new y6c((byte) 10, context3, this);
                    z09Var.m2 = y6cVar;
                    y6cVar.setOrientation(1);
                    View view3 = z09Var.v2;
                    if (view3 == null) {
                        z09Var.l2 = new tf4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = j6c.vk;
                        canvas.drawColor(lq2.f(0.5f, j6c.u0(i21, z09Var.K0), j6c.u0(j6c.b5, z09Var.K0)));
                        z09Var.l2.setBackgroundBitmap(createBitmap);
                        b15 b15Var = z09Var.l2.b;
                        b15Var.z = i21;
                        b15Var.A = j6c.uk;
                        b15Var.b();
                        y6cVar.addView(z09Var.l2, zdf.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) z09Var.v2.getParent()).removeView(z09Var.v2);
                        }
                        z09Var.U0(y6cVar);
                    }
                    if (z09Var.H2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        z09Var.H2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = z09Var.o2;
                        if (num == null) {
                            intValue = j6c.u0(j6c.p6, z09Var.K0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        z09Var.I2 = new mi6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            z09Var.I2[i22] = new c41(context3, z09Var.K0, (byte) 5);
                            mi6 mi6Var = z09Var.I2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            mi6Var.setVisibility(i8);
                            z09Var.I2[i22].setTextSize(1, 16.0f);
                            z09Var.I2[i22].setTypeface(cm.o());
                            z09Var.I2[i22].setGravity(1);
                            m7c.X(z09Var.I2[i22], j6c.A6, z09Var.K0);
                            m7c.G(z09Var.I2[i22], j6c.D6, z09Var.K0);
                            z09Var.H2.addView(z09Var.I2[i22], zdf.c(-2.0f, -1));
                        }
                    }
                    if (z09Var.H2.getParent() != null) {
                        ((ViewGroup) z09Var.H2.getParent()).removeView(z09Var.H2);
                    }
                    y6cVar.addView(z09Var.H2, zdf.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (z09Var.J2 == null) {
                        mi6 mi6Var2 = new mi6(z09Var.getContext(), z09Var.K0);
                        z09Var.J2 = mi6Var2;
                        mi6Var2.setTextSize(1, 14.0f);
                        z09Var.J2.setGravity(1);
                        m7c.X(z09Var.J2, j6c.A6, z09Var.K0);
                        m7c.G(z09Var.J2, j6c.D6, z09Var.K0);
                    }
                    if (z09Var.J2.getParent() != null) {
                        ((ViewGroup) z09Var.J2.getParent()).removeView(z09Var.J2);
                    }
                    y6cVar.addView(z09Var.J2, zdf.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    z09Var.Z0(false);
                    z09Var.k2 = new yb(context3, (byte) 5);
                    la6 la6Var = new la6((byte) 15, context3, this);
                    la6Var.setClipChildren(false);
                    la6Var.addView(z09Var.k2);
                    la6Var.addView(y6cVar);
                    tf4 tf4Var = z09Var.l2;
                    y09Var = la6Var;
                    if (tf4Var != null) {
                        tf4Var.setStarParticlesView(z09Var.k2);
                        y09Var = la6Var;
                    }
                }
                y09Var.setLayoutParams(new on9(-1, -2));
                z09Var.T0(i, y09Var);
                return new co9(y09Var);
            case 8:
                if (i == 0) {
                    frameLayout = new og5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context4);
                    jwa jwaVar = new jwa(2, null, context4);
                    frameLayout5.a = jwaVar;
                    jwaVar.r.setVisibility(8);
                    frameLayout5.addView(jwaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new fwa(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new on9(-1, -2));
                return new co9(frameLayout);
            case 9:
                fda fdaVar = (fda) obj;
                return new co9(new eda(fdaVar, fdaVar.getContext()));
            case 10:
                ?? view4 = new View(((pcb) obj).getContext());
                view4.a = 0;
                return new co9(view4);
            case 11:
                djc djcVar = new djc((fjc) obj, viewGroup.getContext());
                djcVar.setLayoutParams(new on9(-2, -1));
                return new co9(djcVar);
            default:
                ohd ohdVar = (ohd) obj;
                return new co9(new khd(ohdVar.I, ohdVar.c));
        }
    }

    @Override
    public final void y(co9 co9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                fda fdaVar = (fda) this.d;
                ArrayList arrayList = fdaVar.r;
                int b = co9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    eda edaVar = (eda) co9Var.a;
                    if (((cda) arrayList.get(b)).a.h == fdaVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    edaVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(co9 co9Var, int i) {
    }

    private final void G(co9 co9Var, int i) {
    }
}
