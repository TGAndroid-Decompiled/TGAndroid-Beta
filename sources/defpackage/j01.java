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
import org.telegram.tlgen.TLMethod_payments_getResaleStarGifts;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;
public final class j01 extends to9 {
    public final byte c;
    public final Object d;

    public j01(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = vp9Var.f;
                if (i != 1 && (i != 0 || ((j65) this.d).q1 != Integer.MAX_VALUE)) {
                    return false;
                }
                return true;
            case 5:
                return true;
            case 6:
                int i2 = vp9Var.f;
                if (i2 != 0 && i2 != 2) {
                    return false;
                }
                return true;
            case 7:
                if (vp9Var.f != 1) {
                    return false;
                }
                return true;
            case 8:
                int i3 = vp9Var.f;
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

    public final fi7 E(int i) {
        gea geaVar = (gea) this.d;
        int i2 = geaVar.w;
        if (i >= i2 && i < geaVar.x) {
            return (fi7) geaVar.e.get(i - i2);
        }
        int i3 = geaVar.H;
        if (i >= i3 && i < geaVar.I) {
            return (fi7) geaVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((meb) this.d).R2;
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
                if (((rl3) obj).a2.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((bh4) obj).d.size();
            case 3:
                return ((pq4) obj).i3.size();
            case 4:
                ArrayList arrayList = ((j65) obj).m1;
                if (arrayList.isEmpty()) {
                    size = 0;
                } else {
                    size = arrayList.size() + 1;
                }
                return size + 1;
            case 5:
                return ((oj7) obj).c.size();
            case 6:
                return ((a68) obj).h;
            case 7:
                return ((n29) obj).Z1;
            case 8:
                return ((gea) obj).r;
            case 9:
                return ((uea) obj).r.size();
            case 10:
                return ((meb) obj).R2.length;
            case 11:
                return ((jlc) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        y58 y58Var;
        switch (this.c) {
            case 6:
                a68 a68Var = (a68) this.d;
                int i2 = a68Var.H;
                if (i >= i2 && i < a68Var.I) {
                    y58Var = (y58) a68Var.b.get(i - i2);
                } else {
                    int i3 = a68Var.n;
                    if (i >= i3 && i < a68Var.r) {
                        y58Var = (y58) a68Var.a.get(i - i3);
                    } else {
                        y58Var = null;
                    }
                }
                if (y58Var != null) {
                    return y58Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == a68Var.y) {
                    return 2L;
                }
                if (i == a68Var.s) {
                    return 3L;
                }
                if (i == a68Var.w) {
                    return 4L;
                }
                if (i == a68Var.x) {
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
                return ((zg4) ((bh4) obj).d.get(i)).a;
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
                a68 a68Var = (a68) obj;
                if (i < a68Var.H || i >= a68Var.I) {
                    if (i == 0 || i == a68Var.y) {
                        return 1;
                    }
                    if (i == a68Var.s) {
                        return 2;
                    }
                    if (i == a68Var.w || i == a68Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                n29 n29Var = (n29) obj;
                if (i != n29Var.a2) {
                    if (i >= n29Var.b2 && i < n29Var.c2) {
                        return n29Var.W0();
                    }
                    if (i >= n29Var.d2 && i < n29Var.e2) {
                        return 1;
                    }
                    if (i == n29Var.f2) {
                        return 2;
                    }
                    if (i == n29Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == n29Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                gea geaVar = (gea) obj;
                if (i == geaVar.s || i == geaVar.y) {
                    return 0;
                }
                fi7 E = E(i);
                if (E != null && E.U3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        TextView textView;
        byte b;
        int u0;
        float f;
        String d;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i1;
        boolean z5;
        float f2;
        int i12;
        boolean z6;
        float f3;
        String M0;
        String M02;
        boolean z7;
        sea seaVar;
        b33 b33Var;
        float f4;
        int i2;
        byte b2 = this.c;
        y58 y58Var = null;
        boolean z8 = true;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                return;
            case 2:
                bh4 bh4Var = (bh4) obj;
                ArrayList arrayList = bh4Var.d;
                if (((zg4) arrayList.get(i)).a == 1) {
                    ah4 ah4Var = (ah4) vp9Var.a;
                    ah4Var.c.setColorFilter(new PorterDuffColorFilter(bh4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    ah4Var.c.setImageDrawable(bh4Var.getContext().getDrawable(((zg4) arrayList.get(i)).b));
                    ah4Var.a.setText(((zg4) arrayList.get(i)).c);
                    ah4Var.b.setText(((zg4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((oq4) vp9Var).v.setData((nq4) ((pq4) obj).i3.get(i));
                return;
            case 4:
                j65 j65Var = (j65) obj;
                HashSet hashSet = j65Var.s1;
                int i3 = vp9Var.f;
                View view = vp9Var.a;
                if (i3 == 2) {
                    view.requestLayout();
                    return;
                } else if (i == 0) {
                    h65 h65Var = (h65) view;
                    b65 b65Var = h65Var.a;
                    j65 j65Var2 = h65Var.c;
                    Object obj2 = j65.Q1;
                    b65Var.setChecked(j65Var2.z0());
                    return;
                } else {
                    f65 f65Var = (f65) j65Var.m1.get(i - 1);
                    g65 g65Var = (g65) view;
                    yg0 yg0Var = g65Var.b;
                    TextView textView2 = g65Var.f;
                    TextView textView3 = g65Var.e;
                    b65 b65Var2 = g65Var.a;
                    j65 j65Var3 = g65Var.h;
                    HashSet hashSet2 = j65Var3.n1;
                    byte b3 = j65Var3.k1;
                    b65Var2.setChecked(hashSet2.contains(Long.valueOf(f65Var.a)));
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = f65Var.e;
                    i65 i65Var = g65Var.c;
                    if (stargiftattributebackdrop != null) {
                        i65Var.setVisibility(0);
                        yg0Var.setVisibility(8);
                        i65Var.c = f65Var.e;
                        i65Var.a.setShader(null);
                        i65Var.invalidate();
                        textView = textView3;
                    } else {
                        i65Var.setVisibility(8);
                        yg0Var.setVisibility(0);
                        TLRPC.Document document = f65Var.d;
                        if (document != null) {
                            textView = textView3;
                            yg0Var.k(xz5.b(document), "56_56_firstframe", xz5.c(ok4.y(document.thumbs, cn.M(56.0f), false, null, false), document), "56_56", hw3.f(document, l8c.U6, 0.3f, null), document);
                        } else {
                            textView = textView3;
                            yg0Var.c();
                        }
                    }
                    String str = f65Var.b;
                    if (str == null) {
                        str = "";
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    if (f65Var.c >= 0 && b3 != 0) {
                        b = b3;
                        if (b != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(f65Var.c));
                            spannableStringBuilder.setSpan(new etc(cn.o()), length, spannableStringBuilder.length(), 33);
                        }
                    } else {
                        b = b3;
                    }
                    g65Var.d.setText(spannableStringBuilder);
                    if (b == 0 && f65Var.j) {
                        textView.setVisibility(0);
                        textView.setText(xo6.M0(2131749973, null).toUpperCase());
                        textView.setTypeface(cn.o());
                        textView.setTextColor(l8c.u0(l8c.Bi, j65Var3.K0));
                        textView.setBackground(l8c.Z(cn.M(4.4f), l8c.u0(l8c.xi, j65Var3.K0)));
                        textView.setTranslationY(cn.M(1.0f));
                    } else if (b == 1 && !TextUtils.isEmpty(f65Var.f)) {
                        textView.setTypeface(null);
                        textView.setTranslationY(0.0f);
                        textView.setVisibility(0);
                        textView.setText(f65Var.f);
                        Integer num = f65Var.g;
                        if (num != null) {
                            u0 = num.intValue();
                        } else {
                            u0 = l8c.u0(l8c.C6, j65Var3.K0);
                        }
                        textView.setTextColor(u0);
                        int M = cn.M(7.0f);
                        if (f65Var.g != null) {
                            f = 0.15f;
                        } else {
                            f = 0.13f;
                        }
                        textView.setBackground(l8c.Z(M, l8c.q1(f, u0)));
                    } else {
                        textView.setVisibility(8);
                    }
                    if (j65Var3.C0()) {
                        textView2.setVisibility(0);
                        double d2 = f65Var.h;
                        if (d2 >= 0.0d) {
                            if (d2 >= 100.0d) {
                                d = xo6.E(Math.round(d2), ',');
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
                    if (j65Var.C0() && f65Var.h < 0.0d && j65Var.o1 != null && !hashSet.contains(Long.valueOf(f65Var.a))) {
                        hashSet.add(Long.valueOf(f65Var.a));
                        rr1 rr1Var = j65Var.o1;
                        zu9 zu9Var = (zu9) rr1Var.c;
                        j65 j65Var4 = (j65) rr1Var.e;
                        long j = rr1Var.b;
                        HashMap hashMap = (HashMap) rr1Var.f;
                        zu9Var.getClass();
                        if (!((boolean[]) rr1Var.d)[0]) {
                            j65Var4.s1.remove(Long.valueOf(f65Var.a));
                            return;
                        }
                        TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts = new TLMethod_payments_getResaleStarGifts();
                        tLMethod_payments_getResaleStarGifts.gift_id = j;
                        tLMethod_payments_getResaleStarGifts.offset = "";
                        tLMethod_payments_getResaleStarGifts.limit = 1;
                        tLMethod_payments_getResaleStarGifts.sort_by_price = true;
                        zu9Var.d.x(tLMethod_payments_getResaleStarGifts);
                        tLMethod_payments_getResaleStarGifts.flags |= 8;
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = f65Var.a;
                        tLMethod_payments_getResaleStarGifts.attributes.add(stargiftattributeidmodel);
                        zu9Var.O.add(Integer.valueOf(zu9Var.getConnectionsManager().sendRequest(tLMethod_payments_getResaleStarGifts, new zi8(hashMap, f65Var, j65Var4, (byte) 10))));
                        return;
                    }
                    return;
                }
            case 5:
                oj7 oj7Var = (oj7) obj;
                ((nj7) vp9Var.a).a((TLObject) oj7Var.c.get(i), ((Integer) oj7Var.b.get(i)).intValue(), false);
                return;
            case 6:
                a68 a68Var = (a68) obj;
                h8c h8cVar = a68Var.f;
                int i4 = vp9Var.f;
                View view2 = vp9Var.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            g73 g73Var = (g73) view2;
                            Drawable drawable = g73Var.getContext().getResources().getDrawable(2131232590);
                            Drawable drawable2 = g73Var.getContext().getResources().getDrawable(2131232591);
                            int i5 = l8c.H6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            n9c.x(g73Var, drawable, i5, h8cVar, mode);
                            n9c.x(g73Var, drawable2, l8c.e7, h8cVar, mode);
                            sr2 sr2Var = new sr2(drawable, drawable2);
                            g73Var.a.l(xo6.M0(2131743249, null), false);
                            g73Var.b.setImageDrawable(sr2Var);
                            g73Var.c = false;
                            return;
                        }
                        return;
                    }
                    xr5 xr5Var = (xr5) view2;
                    if (i == 0) {
                        xr5Var.setText(xo6.M0(2131743657, null));
                        return;
                    } else if (i == a68Var.y) {
                        xr5Var.setText(xo6.M0(2131743735, null));
                        return;
                    } else {
                        return;
                    }
                }
                z58 z58Var = (z58) view2;
                int i6 = a68Var.H;
                if (i >= i6 && i < a68Var.I) {
                    y58Var = (y58) a68Var.b.get(i - i6);
                }
                int i7 = a68Var.n;
                if (i >= i7 && i < a68Var.r) {
                    y58Var = (y58) a68Var.a.get(i - i7);
                }
                if (y58Var != null) {
                    if (z58Var.e == y58Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (y58Var == a68Var.K) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (a68Var.M.get(y58Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z58Var.e = y58Var;
                    z58Var.a.setText(y58Var.f);
                    if (i == a68Var.I - 1) {
                        z8 = false;
                    }
                    z58Var.d = z8;
                    z58Var.b.a(z2, z);
                    z58Var.c.a(z3, z);
                    return;
                }
                return;
            case 7:
                View view3 = vp9Var.a;
                n29 n29Var = (n29) obj;
                int i8 = n29Var.d2;
                if (i >= i8 && i < n29Var.e2) {
                    a29 a29Var = (a29) view3;
                    w29 w29Var = (w29) n29Var.R1.get(i - i8);
                    if (i == n29Var.e2 - 1) {
                        z8 = false;
                    }
                    a29Var.a(w29Var, z8);
                    return;
                } else if (i >= n29Var.b2 && i < n29Var.c2) {
                    n29Var.X0(view3);
                    return;
                } else {
                    return;
                }
            case 8:
                gea geaVar = (gea) obj;
                op4 op4Var = geaVar.N;
                int i9 = vp9Var.f;
                View view4 = vp9Var.a;
                if (i9 == 0) {
                    vh5 vh5Var = (vh5) view4;
                    if (i == geaVar.s) {
                        String M03 = xo6.M0(2131751267, null);
                        boolean equals = vh5Var.getText().equals(M03);
                        boolean z9 = geaVar.L;
                        if (equals) {
                            if (z9) {
                                M02 = xo6.M0(2131746995, null);
                            } else {
                                M02 = xo6.M0(2131745611, null);
                            }
                            boolean z10 = geaVar.L;
                            nk nkVar = vh5Var.b;
                            nkVar.c(M02, true, z10);
                            nkVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M0 = xo6.M0(2131746995, null);
                        } else {
                            M0 = xo6.M0(2131745611, null);
                        }
                        vh5Var.b(M03, M0, new fea(this));
                        return;
                    } else if (i == geaVar.y) {
                        vh5Var.b(xo6.M0(2131745923, null), xo6.M0(2131745048, null), new h29(this, (byte) 20));
                        return;
                    } else {
                        return;
                    }
                }
                fi7 E = E(i);
                if (E != null) {
                    if (geaVar.M.r() && i >= geaVar.w && i < geaVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        dea deaVar = (dea) view4;
                        n9c.h(l8c.X5, null, deaVar);
                        aya ayaVar = deaVar.a;
                        if (ayaVar.getMessage() == null) {
                            i12 = 0;
                        } else {
                            i12 = ayaVar.getMessage().i1();
                        }
                        ayaVar.c(E, true);
                        int i13 = ayaVar.getMessage().i1();
                        op4Var.a = fi7.E0(ayaVar.getMessage().k);
                        op4Var.b = i13;
                        boolean b4 = geaVar.M.b(op4Var);
                        if (i12 == E.i1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        ayaVar.b(b4, z6);
                        if (i12 != E.i1()) {
                            z8 = false;
                        }
                        if (ayaVar.S != z4) {
                            ayaVar.S = z4;
                            if (!z8) {
                                if (z4) {
                                    f3 = 1.0f;
                                } else {
                                    f3 = 0.0f;
                                }
                                ayaVar.T = f3;
                            }
                            ayaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        wxa wxaVar = (wxa) view4;
                        if (wxaVar.getMessage() == null) {
                            i1 = 0;
                        } else {
                            i1 = wxaVar.getMessage().i1();
                        }
                        wxaVar.f(E, true);
                        int i14 = wxaVar.getMessage().i1();
                        op4Var.a = fi7.E0(wxaVar.getMessage().k);
                        op4Var.b = i14;
                        boolean b5 = geaVar.M.b(op4Var);
                        if (i1 == E.i1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        wxaVar.e(b5, z5);
                        if (i1 != E.i1()) {
                            z8 = false;
                        }
                        if (wxaVar.h0 != z4) {
                            wxaVar.h0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                wxaVar.i0 = f2;
                            }
                            wxaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = vp9Var.a;
                uea ueaVar = (uea) obj;
                ArrayList arrayList2 = ueaVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    rea reaVar = (rea) arrayList2.get(i);
                    tea teaVar = (tea) view5;
                    pm9 pm9Var = teaVar.d;
                    if (pm9Var != null && pm9Var.equals(reaVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = reaVar.a.g();
                        tL_reactionCount.count = reaVar.b;
                        uea ueaVar2 = teaVar.s;
                        sea seaVar2 = new sea(teaVar, ueaVar2.a, teaVar, tL_reactionCount, ueaVar2.c);
                        teaVar.a = seaVar2;
                        seaVar2.E.d(cn.M(29.0f), cn.M(100.0f));
                        seaVar = teaVar.a;
                        seaVar.p = true;
                        seaVar.R = true;
                    } else {
                        seaVar = teaVar.a;
                        seaVar.v = reaVar.b;
                    }
                    teaVar.d = reaVar.a;
                    if (!z7) {
                        seaVar.e = seaVar.z;
                    }
                    seaVar.z = cn.M(44.33f);
                    teaVar.a.t = !TextUtils.isEmpty(reaVar.c);
                    sea seaVar3 = teaVar.a;
                    boolean z11 = seaVar3.t;
                    jp jpVar = seaVar3.F;
                    if (z11) {
                        jpVar.t(u24.m(reaVar.c, jpVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (jpVar != null) {
                        jpVar.t("", !z7, true);
                    }
                    teaVar.a.getClass();
                    teaVar.a.E.c(reaVar.b, !z7);
                    sea seaVar4 = teaVar.a;
                    if (seaVar4.E != null && (seaVar4.v > 0 || seaVar4.t)) {
                        float f5 = seaVar4.z;
                        int ceil = (int) Math.ceil(b33Var.l);
                        if (teaVar.a.t) {
                            f4 = 4.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        float M2 = cn.M(f4) + ceil;
                        sea seaVar5 = teaVar.a;
                        seaVar4.z = (int) (M2 + seaVar5.F.d + f5);
                        seaVar4 = seaVar5;
                    }
                    if (z7) {
                        seaVar4.e = seaVar4.z;
                    }
                    seaVar4.A = cn.M(28.0f);
                    sea seaVar6 = teaVar.a;
                    seaVar6.o = teaVar.e;
                    if (teaVar.r) {
                        seaVar6.a();
                    }
                    if (!z7) {
                        teaVar.requestLayout();
                    }
                    tea teaVar2 = (tea) view5;
                    if (reaVar.a.h != ueaVar.h) {
                        z8 = false;
                    }
                    teaVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((meb) obj).R2;
                k01 k01Var = (k01) vp9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (k01Var.a != i10) {
                    k01Var.a = i10;
                    k01Var.requestLayout();
                    return;
                }
                return;
            case 11:
                hlc hlcVar = (hlc) vp9Var.a;
                glc glcVar = (glc) ((jlc) obj).a0.get(i);
                jlc jlcVar = hlcVar.s;
                yg0 yg0Var2 = hlcVar.a;
                glc glcVar2 = hlcVar.e;
                if (glcVar2 == null || glcVar2.a != glcVar.a || !Objects.equals(glcVar2.b, glcVar.b)) {
                    z8 = false;
                }
                if (jlcVar.d0 >= 1.0f && jlcVar.n0 == null) {
                    hlcVar.setScaleX(1.0f);
                    hlcVar.setScaleY(1.0f);
                    hlcVar.setAlpha(1.0f);
                }
                hlcVar.e = glcVar;
                if (!z8) {
                    yg0Var2.setAnimatedEmojiDrawable(null);
                    hlcVar.h = null;
                    hlcVar.n = 0;
                    if (glcVar.a != 0) {
                        hlcVar.f = null;
                        yg0Var2.setVisibility(0);
                        rn rnVar = new rn(3, jlcVar.a, glcVar.a);
                        hlcVar.h = rnVar;
                        yg0Var2.setAnimatedEmojiDrawable(rnVar);
                    } else {
                        if (glcVar.b.booleanValue()) {
                            i2 = 2131743437;
                        } else {
                            i2 = 2131743436;
                        }
                        hlcVar.f = xo6.M0(i2, null);
                        yg0Var2.setVisibility(8);
                    }
                    hlcVar.setContentDescription(hlcVar.f);
                }
                hlcVar.a(z8);
                hlcVar.requestLayout();
                hlcVar.invalidate();
                return;
            default:
                ((yjd) vp9Var.a).a = WallpapersListActivity.m0[i];
                return;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        View g65Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        xr5 xr5Var;
        int intValue;
        int i8;
        m29 m29Var;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new vp9(((l01) obj).R1);
            case 1:
                rl3 rl3Var = (rl3) obj;
                if (i == 0) {
                    linearLayout = rl3Var.X1;
                } else if (i == 2) {
                    View view2 = rl3Var.Y1;
                    hp9 hp9Var = new hp9(-1, -2);
                    int i11 = rl3Var.v0;
                    ((ViewGroup.MarginLayoutParams) hp9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) hp9Var).rightMargin = i11;
                    view2.setLayoutParams(hp9Var);
                    linearLayout = view2;
                } else {
                    s5c s5cVar = new s5c(viewGroup.getContext());
                    s5cVar.setFixedSize(12);
                    int i12 = l8c.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(l8c.v0(null, i12, false));
                    n9c.x(s5cVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    sr2 sr2Var = new sr2(colorDrawable, l8c.Y0(viewGroup.getContext(), 2131231239, l8c.V6));
                    sr2Var.x = true;
                    s5cVar.setBackgroundDrawable(sr2Var);
                    linearLayout = s5cVar;
                }
                return new vp9(linearLayout);
            case 2:
                bh4 bh4Var = (bh4) obj;
                h8c h8cVar = bh4Var.a;
                if (i == 0) {
                    view = new yg4(bh4Var, bh4Var.getContext());
                } else if (i == 2) {
                    view = new ws4(bh4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = bh4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, mgf.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(cn.o());
                    n9c.X(textView, l8c.A6, h8cVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, mgf.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    n9c.X(textView2, l8c.s6, h8cVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, mgf.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return yz6.g(view, view, -1, -2);
            case 3:
                mq4 mq4Var = new mq4(viewGroup.getContext(), ((pq4) obj).r2);
                ?? vp9Var = new vp9(mq4Var);
                vp9Var.v = mq4Var;
                mq4Var.setLayoutParams(new hp9(-2, cn.M(30.0f)));
                return vp9Var;
            case 4:
                j65 j65Var = (j65) obj;
                if (i == 2) {
                    e65 e65Var = new e65(j65Var, viewGroup.getContext());
                    e65Var.setLayoutParams(new hp9(-1, -2));
                    return new vp9(e65Var);
                }
                if (i == 0) {
                    g65Var = new h65(j65Var, viewGroup.getContext());
                } else {
                    g65Var = new g65(j65Var, viewGroup.getContext());
                }
                g65Var.setLayoutParams(new hp9(-1, cn.M(44.0f)));
                return new vp9(g65Var);
            case 5:
                nj7 nj7Var = new nj7(viewGroup.getContext());
                nj7Var.setLayoutParams(new hp9(-1, cn.M(50.0f)));
                return new vp9(nj7Var);
            case 6:
                h8c h8cVar2 = ((a68) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            xr5 xr5Var2 = new xr5(context2, h8cVar2);
                            n9c.h(l8c.X5, h8cVar2, xr5Var2);
                            xr5Var = xr5Var2;
                        } else {
                            xr5Var = new qva(context2, (dg9) null);
                        }
                    } else {
                        g73 g73Var = new g73(70, h8cVar2, context2);
                        g73Var.d = (byte) 61;
                        n9c.h(l8c.X5, h8cVar2, g73Var);
                        xr5Var = g73Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(cn.M(20.0f));
                    n9c.O(radioButton, l8c.a7, l8c.b7, h8cVar2);
                    boolean z = xo6.a0;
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
                    frameLayout3.addView(radioButton, mgf.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    fl2 fl2Var = new fl2(24, h8cVar2, context2);
                    frameLayout3.c = fl2Var;
                    int i15 = l8c.X5;
                    fl2Var.b(-1, i15, l8c.e7);
                    fl2Var.setDrawUnchecked(false);
                    fl2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = xo6.a0;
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
                    frameLayout3.addView(fl2Var, mgf.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    fl2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    n9c.X(textView3, l8c.A6, h8cVar2);
                    j19.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (xo6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = xo6.a0;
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
                    frameLayout3.addView(textView3, mgf.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    n9c.h(i15, h8cVar2, frameLayout3);
                    xr5Var = frameLayout3;
                }
                return yz6.g(xr5Var, xr5Var, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                n29 n29Var = (n29) obj;
                View Y0 = n29Var.Y0(context3, i);
                if (Y0 != null) {
                    return yz6.g(Y0, Y0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    m29Var = new m29(this, context3, n29Var.K0);
                                } else {
                                    r5c r5cVar = new r5c(context3, n29Var.K0);
                                    r5cVar.setBackground(true);
                                    String M0 = xo6.M0(2131749348, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = l8c.Rc;
                                    r5cVar.setText(cn.K2(cn.R2(M0, i19, 0, new Runnable(this) {
                                        public final j01 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            j01 j01Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    m31.u(((n29) j01Var.d).n2.getParentActivity(), xo6.M0(2131743642, null));
                                                    return;
                                                default:
                                                    m31.u(((n29) j01Var.d).n2.getParentActivity(), xo6.M0(2131746344, null));
                                                    return;
                                            }
                                        }
                                    }, null), cn.R2(xo6.M0(2131749349, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final j01 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            j01 j01Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    m31.u(((n29) j01Var.d).n2.getParentActivity(), xo6.M0(2131743642, null));
                                                    return;
                                                default:
                                                    m31.u(((n29) j01Var.d).n2.getParentActivity(), xo6.M0(2131746344, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    m29Var = r5cVar;
                                }
                            } else {
                                m29Var = new t1(context3, (byte) 0);
                            }
                        } else {
                            m29Var = new na2(context3, (byte) 20);
                        }
                    } else {
                        int i20 = l8c.U6;
                        qva qvaVar = new qva(context3, l8c.u0(i20, n29Var.K0), 0);
                        n9c.h(i20, n29Var.K0, qvaVar);
                        m29Var = qvaVar;
                    }
                } else {
                    z8c z8cVar = new z8c((byte) 10, context3, this);
                    n29Var.m2 = z8cVar;
                    z8cVar.setOrientation(1);
                    View view3 = n29Var.v2;
                    if (view3 == null) {
                        n29Var.l2 = new xg4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = l8c.vk;
                        canvas.drawColor(or2.f(0.5f, l8c.u0(i21, n29Var.K0), l8c.u0(l8c.b5, n29Var.K0)));
                        n29Var.l2.setBackgroundBitmap(createBitmap);
                        g25 g25Var = n29Var.l2.b;
                        g25Var.z = i21;
                        g25Var.A = l8c.uk;
                        g25Var.b();
                        z8cVar.addView(n29Var.l2, mgf.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) n29Var.v2.getParent()).removeView(n29Var.v2);
                        }
                        n29Var.V0(z8cVar);
                    }
                    if (n29Var.H2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        n29Var.H2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = n29Var.o2;
                        if (num == null) {
                            intValue = l8c.u0(l8c.p6, n29Var.K0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        n29Var.I2 = new vj6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            n29Var.I2[i22] = new c51(context3, n29Var.K0, (byte) 5);
                            vj6 vj6Var = n29Var.I2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            vj6Var.setVisibility(i8);
                            n29Var.I2[i22].setTextSize(1, 16.0f);
                            n29Var.I2[i22].setTypeface(cn.o());
                            n29Var.I2[i22].setGravity(1);
                            n9c.X(n29Var.I2[i22], l8c.A6, n29Var.K0);
                            n9c.G(n29Var.I2[i22], l8c.D6, n29Var.K0);
                            n29Var.H2.addView(n29Var.I2[i22], mgf.c(-2.0f, -1));
                        }
                    }
                    if (n29Var.H2.getParent() != null) {
                        ((ViewGroup) n29Var.H2.getParent()).removeView(n29Var.H2);
                    }
                    z8cVar.addView(n29Var.H2, mgf.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (n29Var.J2 == null) {
                        vj6 vj6Var2 = new vj6(n29Var.getContext(), n29Var.K0);
                        n29Var.J2 = vj6Var2;
                        vj6Var2.setTextSize(1, 14.0f);
                        n29Var.J2.setGravity(1);
                        n9c.X(n29Var.J2, l8c.A6, n29Var.K0);
                        n9c.G(n29Var.J2, l8c.D6, n29Var.K0);
                    }
                    if (n29Var.J2.getParent() != null) {
                        ((ViewGroup) n29Var.J2.getParent()).removeView(n29Var.J2);
                    }
                    z8cVar.addView(n29Var.J2, mgf.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    n29Var.a1(false);
                    n29Var.k2 = new yb(context3, (byte) 5);
                    if6 if6Var = new if6((byte) 14, context3, this);
                    if6Var.setClipChildren(false);
                    if6Var.addView(n29Var.k2);
                    if6Var.addView(z8cVar);
                    xg4 xg4Var = n29Var.l2;
                    m29Var = if6Var;
                    if (xg4Var != null) {
                        xg4Var.setStarParticlesView(n29Var.k2);
                        m29Var = if6Var;
                    }
                }
                m29Var.setLayoutParams(new hp9(-1, -2));
                n29Var.U0(i, m29Var);
                return new vp9(m29Var);
            case 8:
                if (i == 0) {
                    frameLayout = new vh5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context4);
                    aya ayaVar = new aya(2, null, context4);
                    frameLayout5.a = ayaVar;
                    ayaVar.r.setVisibility(8);
                    frameLayout5.addView(ayaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new wxa(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new hp9(-1, -2));
                return new vp9(frameLayout);
            case 9:
                uea ueaVar = (uea) obj;
                return new vp9(new tea(ueaVar, ueaVar.getContext()));
            case 10:
                ?? view4 = new View(((meb) obj).getContext());
                view4.a = 0;
                return new vp9(view4);
            case 11:
                hlc hlcVar = new hlc((jlc) obj, viewGroup.getContext());
                hlcVar.setLayoutParams(new hp9(-2, -1));
                return new vp9(hlcVar);
            default:
                ckd ckdVar = (ckd) obj;
                return new vp9(new yjd(ckdVar.I, ckdVar.c));
        }
    }

    @Override
    public final void y(vp9 vp9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                uea ueaVar = (uea) this.d;
                ArrayList arrayList = ueaVar.r;
                int b = vp9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    tea teaVar = (tea) vp9Var.a;
                    if (((rea) arrayList.get(b)).a.h == ueaVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    teaVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(vp9 vp9Var, int i) {
    }

    private final void G(vp9 vp9Var, int i) {
    }
}
