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
public final class sy0 extends ai9 {
    public final byte c;
    public final Object d;

    public sy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = cj9Var.f;
                if (i != 1 && (i != 0 || ((i15) this.d).n1 != Integer.MAX_VALUE)) {
                    return false;
                }
                return true;
            case 5:
                return true;
            case 6:
                int i2 = cj9Var.f;
                if (i2 != 0 && i2 != 2) {
                    return false;
                }
                return true;
            case 7:
                if (cj9Var.f != 1) {
                    return false;
                }
                return true;
            case 8:
                int i3 = cj9Var.f;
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

    public final fc7 E(int i) {
        w6a w6aVar = (w6a) this.d;
        int i2 = w6aVar.w;
        if (i >= i2 && i < w6aVar.x) {
            return (fc7) w6aVar.e.get(i - i2);
        }
        int i3 = w6aVar.E;
        if (i >= i3 && i < w6aVar.F) {
            return (fc7) w6aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((o6b) this.d).O2;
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
                if (((wh3) obj).X1.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((hc4) obj).d.size();
            case 3:
                return ((ol4) obj).f3.size();
            case 4:
                ArrayList arrayList = ((i15) obj).j1;
                if (arrayList.isEmpty()) {
                    size = 0;
                } else {
                    size = arrayList.size() + 1;
                }
                return size + 1;
            case 5:
                return ((pd7) obj).c.size();
            case 6:
                return ((nz7) obj).h;
            case 7:
                return ((yv8) obj).W1;
            case 8:
                return ((w6a) obj).r;
            case 9:
                return ((k7a) obj).r.size();
            case 10:
                return ((o6b) obj).O2.length;
            case 11:
                return ((ldc) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        lz7 lz7Var;
        switch (this.c) {
            case 6:
                nz7 nz7Var = (nz7) this.d;
                int i2 = nz7Var.E;
                if (i >= i2 && i < nz7Var.F) {
                    lz7Var = (lz7) nz7Var.b.get(i - i2);
                } else {
                    int i3 = nz7Var.n;
                    if (i >= i3 && i < nz7Var.r) {
                        lz7Var = (lz7) nz7Var.a.get(i - i3);
                    } else {
                        lz7Var = null;
                    }
                }
                if (lz7Var != null) {
                    return lz7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == nz7Var.y) {
                    return 2L;
                }
                if (i == nz7Var.s) {
                    return 3L;
                }
                if (i == nz7Var.w) {
                    return 4L;
                }
                if (i == nz7Var.x) {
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
                return ((fc4) ((hc4) obj).d.get(i)).a;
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
                nz7 nz7Var = (nz7) obj;
                if (i < nz7Var.E || i >= nz7Var.F) {
                    if (i == 0 || i == nz7Var.y) {
                        return 1;
                    }
                    if (i == nz7Var.s) {
                        return 2;
                    }
                    if (i == nz7Var.w || i == nz7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                yv8 yv8Var = (yv8) obj;
                if (i != yv8Var.X1) {
                    if (i >= yv8Var.Y1 && i < yv8Var.Z1) {
                        return yv8Var.W0();
                    }
                    if (i >= yv8Var.a2 && i < yv8Var.b2) {
                        return 1;
                    }
                    if (i == yv8Var.c2) {
                        return 2;
                    }
                    if (i == yv8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == yv8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                w6a w6aVar = (w6a) obj;
                if (i == w6aVar.s || i == w6aVar.y) {
                    return 0;
                }
                fc7 E = E(i);
                if (E != null && E.S3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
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
        i7a i7aVar;
        r03 r03Var;
        float f4;
        int i2;
        byte b2 = this.c;
        lz7 lz7Var = null;
        boolean z8 = true;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                return;
            case 2:
                hc4 hc4Var = (hc4) obj;
                ArrayList arrayList = hc4Var.d;
                if (((fc4) arrayList.get(i)).a == 1) {
                    gc4 gc4Var = (gc4) cj9Var.a;
                    gc4Var.c.setColorFilter(new PorterDuffColorFilter(hc4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    gc4Var.c.setImageDrawable(hc4Var.getContext().getDrawable(((fc4) arrayList.get(i)).b));
                    gc4Var.a.setText(((fc4) arrayList.get(i)).c);
                    gc4Var.b.setText(((fc4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((nl4) cj9Var).v.setData((ml4) ((ol4) obj).f3.get(i));
                return;
            case 4:
                i15 i15Var = (i15) obj;
                HashSet hashSet = i15Var.p1;
                int i3 = cj9Var.f;
                View view = cj9Var.a;
                if (i3 == 2) {
                    view.requestLayout();
                    return;
                } else if (i == 0) {
                    g15 g15Var = (g15) view;
                    a15 a15Var = g15Var.a;
                    i15 i15Var2 = g15Var.c;
                    Object obj2 = i15.N1;
                    a15Var.setChecked(i15Var2.z0());
                    return;
                } else {
                    e15 e15Var = (e15) i15Var.j1.get(i - 1);
                    f15 f15Var = (f15) view;
                    mf0 mf0Var = f15Var.b;
                    TextView textView2 = f15Var.f;
                    TextView textView3 = f15Var.e;
                    a15 a15Var2 = f15Var.a;
                    i15 i15Var3 = f15Var.h;
                    HashSet hashSet2 = i15Var3.k1;
                    byte b3 = i15Var3.h1;
                    a15Var2.setChecked(hashSet2.contains(Long.valueOf(e15Var.a)));
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = e15Var.e;
                    h15 h15Var = f15Var.c;
                    if (stargiftattributebackdrop != null) {
                        h15Var.setVisibility(0);
                        mf0Var.setVisibility(8);
                        h15Var.c = e15Var.e;
                        h15Var.a.setShader(null);
                        h15Var.invalidate();
                        textView = textView3;
                    } else {
                        h15Var.setVisibility(8);
                        mf0Var.setVisibility(0);
                        TLRPC.Document document = e15Var.d;
                        if (document != null) {
                            textView = textView3;
                            mf0Var.k(gu5.b(document), "56_56_firstframe", gu5.c(uf4.y(document.thumbs, bm.M(56.0f), false, null, false), document), "56_56", os3.f(document, p0c.U6, 0.3f, null), document);
                        } else {
                            textView = textView3;
                            mf0Var.c();
                        }
                    }
                    String str = e15Var.b;
                    if (str == null) {
                        str = "";
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    if (e15Var.c >= 0 && b3 != 0) {
                        b = b3;
                        if (b != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(e15Var.c));
                            spannableStringBuilder.setSpan(new vkc(bm.o()), length, spannableStringBuilder.length(), 33);
                        }
                    } else {
                        b = b3;
                    }
                    f15Var.d.setText(spannableStringBuilder);
                    if (b == 0 && e15Var.j) {
                        textView.setVisibility(0);
                        textView.setText(wi6.M0(2131750006, null).toUpperCase());
                        textView.setTypeface(bm.o());
                        textView.setTextColor(p0c.u0(p0c.Bi, i15Var3.H0));
                        textView.setBackground(p0c.Z(bm.M(4.4f), p0c.u0(p0c.xi, i15Var3.H0)));
                        textView.setTranslationY(bm.M(1.0f));
                    } else if (b == 1 && !TextUtils.isEmpty(e15Var.f)) {
                        textView.setTypeface(null);
                        textView.setTranslationY(0.0f);
                        textView.setVisibility(0);
                        textView.setText(e15Var.f);
                        Integer num = e15Var.g;
                        if (num != null) {
                            u0 = num.intValue();
                        } else {
                            u0 = p0c.u0(p0c.C6, i15Var3.H0);
                        }
                        textView.setTextColor(u0);
                        int M = bm.M(7.0f);
                        if (e15Var.g != null) {
                            f = 0.15f;
                        } else {
                            f = 0.13f;
                        }
                        textView.setBackground(p0c.Z(M, p0c.p1(f, u0)));
                    } else {
                        textView.setVisibility(8);
                    }
                    if (i15Var3.C0()) {
                        textView2.setVisibility(0);
                        double d2 = e15Var.h;
                        if (d2 >= 0.0d) {
                            if (d2 >= 100.0d) {
                                d = wi6.E(Math.round(d2), ',');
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
                    if (i15Var.C0() && e15Var.h < 0.0d && i15Var.l1 != null && !hashSet.contains(Long.valueOf(e15Var.a))) {
                        hashSet.add(Long.valueOf(e15Var.a));
                        up1 up1Var = i15Var.l1;
                        ho9 ho9Var = (ho9) up1Var.c;
                        i15 i15Var4 = (i15) up1Var.e;
                        long j = up1Var.b;
                        HashMap hashMap = (HashMap) up1Var.f;
                        ho9Var.getClass();
                        if (!((boolean[]) up1Var.d)[0]) {
                            i15Var4.p1.remove(Long.valueOf(e15Var.a));
                            return;
                        }
                        TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts = new TLMethod_payments_getResaleStarGifts();
                        tLMethod_payments_getResaleStarGifts.gift_id = j;
                        tLMethod_payments_getResaleStarGifts.offset = "";
                        tLMethod_payments_getResaleStarGifts.limit = 1;
                        tLMethod_payments_getResaleStarGifts.sort_by_price = true;
                        ho9Var.d.x(tLMethod_payments_getResaleStarGifts);
                        tLMethod_payments_getResaleStarGifts.flags |= 8;
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = e15Var.a;
                        tLMethod_payments_getResaleStarGifts.attributes.add(stargiftattributeidmodel);
                        ho9Var.L.add(Integer.valueOf(ho9Var.getConnectionsManager().sendRequest(tLMethod_payments_getResaleStarGifts, new lc8(hashMap, e15Var, i15Var4, (byte) 10))));
                        return;
                    }
                    return;
                }
            case 5:
                pd7 pd7Var = (pd7) obj;
                ((od7) cj9Var.a).a((TLObject) pd7Var.c.get(i), ((Integer) pd7Var.b.get(i)).intValue(), false);
                return;
            case 6:
                nz7 nz7Var = (nz7) obj;
                k0c k0cVar = nz7Var.f;
                int i4 = cj9Var.f;
                View view2 = cj9Var.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            u43 u43Var = (u43) view2;
                            Drawable drawable = u43Var.getContext().getResources().getDrawable(2131232589);
                            Drawable drawable2 = u43Var.getContext().getResources().getDrawable(2131232590);
                            int i5 = p0c.H6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            r1c.x(u43Var, drawable, i5, k0cVar, mode);
                            r1c.x(u43Var, drawable2, p0c.e7, k0cVar, mode);
                            jp2 jp2Var = new jp2(drawable, drawable2);
                            u43Var.a.l(wi6.M0(2131743280, null), false);
                            u43Var.b.setImageDrawable(jp2Var);
                            u43Var.c = false;
                            return;
                        }
                        return;
                    }
                    jm5 jm5Var = (jm5) view2;
                    if (i == 0) {
                        jm5Var.setText(wi6.M0(2131743688, null));
                        return;
                    } else if (i == nz7Var.y) {
                        jm5Var.setText(wi6.M0(2131743766, null));
                        return;
                    } else {
                        return;
                    }
                }
                mz7 mz7Var = (mz7) view2;
                int i6 = nz7Var.E;
                if (i >= i6 && i < nz7Var.F) {
                    lz7Var = (lz7) nz7Var.b.get(i - i6);
                }
                int i7 = nz7Var.n;
                if (i >= i7 && i < nz7Var.r) {
                    lz7Var = (lz7) nz7Var.a.get(i - i7);
                }
                if (lz7Var != null) {
                    if (mz7Var.e == lz7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (lz7Var == nz7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (nz7Var.J.get(lz7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    mz7Var.e = lz7Var;
                    mz7Var.a.setText(lz7Var.f);
                    if (i == nz7Var.F - 1) {
                        z8 = false;
                    }
                    mz7Var.d = z8;
                    mz7Var.b.a(z2, z);
                    mz7Var.c.a(z3, z);
                    return;
                }
                return;
            case 7:
                View view3 = cj9Var.a;
                yv8 yv8Var = (yv8) obj;
                int i8 = yv8Var.a2;
                if (i >= i8 && i < yv8Var.b2) {
                    mv8 mv8Var = (mv8) view3;
                    iw8 iw8Var = (iw8) yv8Var.O1.get(i - i8);
                    if (i == yv8Var.b2 - 1) {
                        z8 = false;
                    }
                    mv8Var.a(iw8Var, z8);
                    return;
                } else if (i >= yv8Var.Y1 && i < yv8Var.Z1) {
                    yv8Var.X0(view3);
                    return;
                } else {
                    return;
                }
            case 8:
                w6a w6aVar = (w6a) obj;
                nk4 nk4Var = w6aVar.K;
                int i9 = cj9Var.f;
                View view4 = cj9Var.a;
                if (i9 == 0) {
                    ec5 ec5Var = (ec5) view4;
                    if (i == w6aVar.s) {
                        String M03 = wi6.M0(2131751300, null);
                        boolean equals = ec5Var.getText().equals(M03);
                        boolean z9 = w6aVar.I;
                        if (equals) {
                            if (z9) {
                                M02 = wi6.M0(2131747026, null);
                            } else {
                                M02 = wi6.M0(2131745642, null);
                            }
                            boolean z10 = w6aVar.I;
                            mj mjVar = ec5Var.b;
                            mjVar.c(M02, true, z10);
                            mjVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M0 = wi6.M0(2131747026, null);
                        } else {
                            M0 = wi6.M0(2131745642, null);
                        }
                        ec5Var.b(M03, M0, new v6a(this));
                        return;
                    } else if (i == w6aVar.y) {
                        ec5Var.b(wi6.M0(2131745954, null), wi6.M0(2131745079, null), new aw8(this, (byte) 19));
                        return;
                    } else {
                        return;
                    }
                }
                fc7 E = E(i);
                if (E != null) {
                    if (w6aVar.J.m() && i >= w6aVar.w && i < w6aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        t6a t6aVar = (t6a) view4;
                        r1c.h(p0c.X5, null, t6aVar);
                        jqa jqaVar = t6aVar.a;
                        if (jqaVar.getMessage() == null) {
                            i12 = 0;
                        } else {
                            i12 = jqaVar.getMessage().i1();
                        }
                        jqaVar.c(E, true);
                        int i13 = jqaVar.getMessage().i1();
                        nk4Var.a = fc7.E0(jqaVar.getMessage().k);
                        nk4Var.b = i13;
                        boolean b4 = w6aVar.J.b(nk4Var);
                        if (i12 == E.i1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        jqaVar.b(b4, z6);
                        if (i12 != E.i1()) {
                            z8 = false;
                        }
                        if (jqaVar.P != z4) {
                            jqaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f3 = 1.0f;
                                } else {
                                    f3 = 0.0f;
                                }
                                jqaVar.Q = f3;
                            }
                            jqaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        fqa fqaVar = (fqa) view4;
                        if (fqaVar.getMessage() == null) {
                            i1 = 0;
                        } else {
                            i1 = fqaVar.getMessage().i1();
                        }
                        fqaVar.f(E, true);
                        int i14 = fqaVar.getMessage().i1();
                        nk4Var.a = fc7.E0(fqaVar.getMessage().k);
                        nk4Var.b = i14;
                        boolean b5 = w6aVar.J.b(nk4Var);
                        if (i1 == E.i1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        fqaVar.e(b5, z5);
                        if (i1 != E.i1()) {
                            z8 = false;
                        }
                        if (fqaVar.e0 != z4) {
                            fqaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                fqaVar.f0 = f2;
                            }
                            fqaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = cj9Var.a;
                k7a k7aVar = (k7a) obj;
                ArrayList arrayList2 = k7aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    h7a h7aVar = (h7a) arrayList2.get(i);
                    j7a j7aVar = (j7a) view5;
                    vf9 vf9Var = j7aVar.d;
                    if (vf9Var != null && vf9Var.equals(h7aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = h7aVar.a.g();
                        tL_reactionCount.count = h7aVar.b;
                        k7a k7aVar2 = j7aVar.s;
                        i7a i7aVar2 = new i7a(j7aVar, k7aVar2.a, j7aVar, tL_reactionCount, k7aVar2.c);
                        j7aVar.a = i7aVar2;
                        i7aVar2.E.d(bm.M(29.0f), bm.M(100.0f));
                        i7aVar = j7aVar.a;
                        i7aVar.p = true;
                        i7aVar.R = true;
                    } else {
                        i7aVar = j7aVar.a;
                        i7aVar.v = h7aVar.b;
                    }
                    j7aVar.d = h7aVar.a;
                    if (!z7) {
                        i7aVar.e = i7aVar.z;
                    }
                    i7aVar.z = bm.M(44.33f);
                    j7aVar.a.t = !TextUtils.isEmpty(h7aVar.c);
                    i7a i7aVar3 = j7aVar.a;
                    boolean z11 = i7aVar3.t;
                    io ioVar = i7aVar3.F;
                    if (z11) {
                        ioVar.t(sy3.m(h7aVar.c, ioVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (ioVar != null) {
                        ioVar.t("", !z7, true);
                    }
                    j7aVar.a.getClass();
                    j7aVar.a.E.c(h7aVar.b, !z7);
                    i7a i7aVar4 = j7aVar.a;
                    if (i7aVar4.E != null && (i7aVar4.v > 0 || i7aVar4.t)) {
                        float f5 = i7aVar4.z;
                        int ceil = (int) Math.ceil(r03Var.l);
                        if (j7aVar.a.t) {
                            f4 = 4.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        float M2 = bm.M(f4) + ceil;
                        i7a i7aVar5 = j7aVar.a;
                        i7aVar4.z = (int) (M2 + i7aVar5.F.d + f5);
                        i7aVar4 = i7aVar5;
                    }
                    if (z7) {
                        i7aVar4.e = i7aVar4.z;
                    }
                    i7aVar4.A = bm.M(28.0f);
                    i7a i7aVar6 = j7aVar.a;
                    i7aVar6.o = j7aVar.e;
                    if (j7aVar.r) {
                        i7aVar6.a();
                    }
                    if (!z7) {
                        j7aVar.requestLayout();
                    }
                    j7a j7aVar2 = (j7a) view5;
                    if (h7aVar.a.h != k7aVar.h) {
                        z8 = false;
                    }
                    j7aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((o6b) obj).O2;
                ty0 ty0Var = (ty0) cj9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (ty0Var.a != i10) {
                    ty0Var.a = i10;
                    ty0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                jdc jdcVar = (jdc) cj9Var.a;
                idc idcVar = (idc) ((ldc) obj).U.get(i);
                ldc ldcVar = jdcVar.s;
                mf0 mf0Var2 = jdcVar.a;
                idc idcVar2 = jdcVar.e;
                if (idcVar2 == null || idcVar2.a != idcVar.a || !Objects.equals(idcVar2.b, idcVar.b)) {
                    z8 = false;
                }
                if (ldcVar.a0 >= 1.0f && ldcVar.k0 == null) {
                    jdcVar.setScaleX(1.0f);
                    jdcVar.setScaleY(1.0f);
                    jdcVar.setAlpha(1.0f);
                }
                jdcVar.e = idcVar;
                if (!z8) {
                    mf0Var2.setAnimatedEmojiDrawable(null);
                    jdcVar.h = null;
                    jdcVar.n = 0;
                    if (idcVar.a != 0) {
                        jdcVar.f = null;
                        mf0Var2.setVisibility(0);
                        qm qmVar = new qm(3, ldcVar.a, idcVar.a);
                        jdcVar.h = qmVar;
                        mf0Var2.setAnimatedEmojiDrawable(qmVar);
                    } else {
                        if (idcVar.b.booleanValue()) {
                            i2 = 2131743468;
                        } else {
                            i2 = 2131743467;
                        }
                        jdcVar.f = wi6.M0(i2, null);
                        mf0Var2.setVisibility(8);
                    }
                    jdcVar.setContentDescription(jdcVar.f);
                }
                jdcVar.a(z8);
                jdcVar.requestLayout();
                jdcVar.invalidate();
                return;
            default:
                ((jad) cj9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        View f15Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        jm5 jm5Var;
        int intValue;
        int i8;
        xv8 xv8Var;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new cj9(((uy0) obj).O1);
            case 1:
                wh3 wh3Var = (wh3) obj;
                if (i == 0) {
                    linearLayout = wh3Var.U1;
                } else if (i == 2) {
                    View view2 = wh3Var.V1;
                    oi9 oi9Var = new oi9(-1, -2);
                    int i11 = wh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) oi9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) oi9Var).rightMargin = i11;
                    view2.setLayoutParams(oi9Var);
                    linearLayout = view2;
                } else {
                    wxb wxbVar = new wxb(viewGroup.getContext());
                    wxbVar.setFixedSize(12);
                    int i12 = p0c.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(p0c.v0(null, i12, false));
                    r1c.x(wxbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    jp2 jp2Var = new jp2(colorDrawable, p0c.X0(viewGroup.getContext(), 2131231238, p0c.V6));
                    jp2Var.x = true;
                    wxbVar.setBackgroundDrawable(jp2Var);
                    linearLayout = wxbVar;
                }
                return new cj9(linearLayout);
            case 2:
                hc4 hc4Var = (hc4) obj;
                k0c k0cVar = hc4Var.a;
                if (i == 0) {
                    view = new ec4(hc4Var, hc4Var.getContext());
                } else if (i == 2) {
                    view = new vn4(hc4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = hc4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, n6f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(bm.o());
                    r1c.X(textView, p0c.A6, k0cVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, n6f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    r1c.X(textView2, p0c.s6, k0cVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, n6f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return j47.h(view, view, -1, -2);
            case 3:
                ll4 ll4Var = new ll4(viewGroup.getContext(), ((ol4) obj).o2);
                ?? cj9Var = new cj9(ll4Var);
                cj9Var.v = ll4Var;
                ll4Var.setLayoutParams(new oi9(-2, bm.M(30.0f)));
                return cj9Var;
            case 4:
                i15 i15Var = (i15) obj;
                if (i == 2) {
                    d15 d15Var = new d15(i15Var, viewGroup.getContext());
                    d15Var.setLayoutParams(new oi9(-1, -2));
                    return new cj9(d15Var);
                }
                if (i == 0) {
                    f15Var = new g15(i15Var, viewGroup.getContext());
                } else {
                    f15Var = new f15(i15Var, viewGroup.getContext());
                }
                f15Var.setLayoutParams(new oi9(-1, bm.M(44.0f)));
                return new cj9(f15Var);
            case 5:
                od7 od7Var = new od7(viewGroup.getContext());
                od7Var.setLayoutParams(new oi9(-1, bm.M(50.0f)));
                return new cj9(od7Var);
            case 6:
                k0c k0cVar2 = ((nz7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            jm5 jm5Var2 = new jm5(context2, k0cVar2);
                            r1c.h(p0c.X5, k0cVar2, jm5Var2);
                            jm5Var = jm5Var2;
                        } else {
                            jm5Var = new aoa(context2, (nu9) null);
                        }
                    } else {
                        u43 u43Var = new u43(70, k0cVar2, context2);
                        u43Var.d = (byte) 61;
                        r1c.h(p0c.X5, k0cVar2, u43Var);
                        jm5Var = u43Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    r1c.O(radioButton, p0c.a7, p0c.b7, k0cVar2);
                    boolean z = wi6.a0;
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
                    frameLayout3.addView(radioButton, n6f.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    yi2 yi2Var = new yi2(24, k0cVar2, context2);
                    frameLayout3.c = yi2Var;
                    int i15 = p0c.X5;
                    yi2Var.b(-1, i15, p0c.e7);
                    yi2Var.setDrawUnchecked(false);
                    yi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = wi6.a0;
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
                    frameLayout3.addView(yi2Var, n6f.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    yi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    r1c.X(textView3, p0c.A6, k0cVar2);
                    vu8.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (wi6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = wi6.a0;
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
                    frameLayout3.addView(textView3, n6f.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    r1c.h(i15, k0cVar2, frameLayout3);
                    jm5Var = frameLayout3;
                }
                return j47.h(jm5Var, jm5Var, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                yv8 yv8Var = (yv8) obj;
                View Y0 = yv8Var.Y0(context3, i);
                if (Y0 != null) {
                    return j47.h(Y0, Y0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    xv8Var = new xv8(this, context3, yv8Var.H0);
                                } else {
                                    vxb vxbVar = new vxb(context3, yv8Var.H0);
                                    vxbVar.setBackground(true);
                                    String M0 = wi6.M0(2131749381, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = p0c.Rc;
                                    vxbVar.setText(bm.K2(bm.R2(M0, i19, 0, new Runnable(this) {
                                        public final sy0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            sy0 sy0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    s11.u(((yv8) sy0Var.d).k2.getParentActivity(), wi6.M0(2131743673, null));
                                                    return;
                                                default:
                                                    s11.u(((yv8) sy0Var.d).k2.getParentActivity(), wi6.M0(2131746375, null));
                                                    return;
                                            }
                                        }
                                    }, null), bm.R2(wi6.M0(2131749382, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final sy0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            sy0 sy0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    s11.u(((yv8) sy0Var.d).k2.getParentActivity(), wi6.M0(2131743673, null));
                                                    return;
                                                default:
                                                    s11.u(((yv8) sy0Var.d).k2.getParentActivity(), wi6.M0(2131746375, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    xv8Var = vxbVar;
                                }
                            } else {
                                xv8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            xv8Var = new i82(context3, (byte) 20);
                        }
                    } else {
                        int i20 = p0c.U6;
                        aoa aoaVar = new aoa(context3, p0c.u0(i20, yv8Var.H0), 0);
                        r1c.h(i20, yv8Var.H0, aoaVar);
                        xv8Var = aoaVar;
                    }
                } else {
                    d1c d1cVar = new d1c((byte) 9, context3, this);
                    yv8Var.j2 = d1cVar;
                    d1cVar.setOrientation(1);
                    View view3 = yv8Var.s2;
                    if (view3 == null) {
                        yv8Var.i2 = new dc4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = p0c.vk;
                        canvas.drawColor(fp2.f(0.5f, p0c.u0(i21, yv8Var.H0), p0c.u0(p0c.b5, yv8Var.H0)));
                        yv8Var.i2.setBackgroundBitmap(createBitmap);
                        ex4 ex4Var = yv8Var.i2.b;
                        ex4Var.z = i21;
                        ex4Var.A = p0c.uk;
                        ex4Var.b();
                        d1cVar.addView(yv8Var.i2, n6f.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) yv8Var.s2.getParent()).removeView(yv8Var.s2);
                        }
                        yv8Var.V0(d1cVar);
                    }
                    if (yv8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        yv8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = yv8Var.l2;
                        if (num == null) {
                            intValue = p0c.u0(p0c.p6, yv8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        yv8Var.F2 = new ud6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            yv8Var.F2[i22] = new h31(context3, yv8Var.H0, (byte) 5);
                            ud6 ud6Var = yv8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            ud6Var.setVisibility(i8);
                            yv8Var.F2[i22].setTextSize(1, 16.0f);
                            yv8Var.F2[i22].setTypeface(bm.o());
                            yv8Var.F2[i22].setGravity(1);
                            r1c.X(yv8Var.F2[i22], p0c.A6, yv8Var.H0);
                            r1c.G(yv8Var.F2[i22], p0c.D6, yv8Var.H0);
                            yv8Var.E2.addView(yv8Var.F2[i22], n6f.c(-2.0f, -1));
                        }
                    }
                    if (yv8Var.E2.getParent() != null) {
                        ((ViewGroup) yv8Var.E2.getParent()).removeView(yv8Var.E2);
                    }
                    d1cVar.addView(yv8Var.E2, n6f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (yv8Var.G2 == null) {
                        ud6 ud6Var2 = new ud6(yv8Var.getContext(), yv8Var.H0);
                        yv8Var.G2 = ud6Var2;
                        ud6Var2.setTextSize(1, 14.0f);
                        yv8Var.G2.setGravity(1);
                        r1c.X(yv8Var.G2, p0c.A6, yv8Var.H0);
                        r1c.G(yv8Var.G2, p0c.D6, yv8Var.H0);
                    }
                    if (yv8Var.G2.getParent() != null) {
                        ((ViewGroup) yv8Var.G2.getParent()).removeView(yv8Var.G2);
                    }
                    d1cVar.addView(yv8Var.G2, n6f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    yv8Var.a1(false);
                    yv8Var.h2 = new yb(context3, (byte) 5);
                    bm6 bm6Var = new bm6((byte) 13, context3, this);
                    bm6Var.setClipChildren(false);
                    bm6Var.addView(yv8Var.h2);
                    bm6Var.addView(d1cVar);
                    dc4 dc4Var = yv8Var.i2;
                    xv8Var = bm6Var;
                    if (dc4Var != null) {
                        dc4Var.setStarParticlesView(yv8Var.h2);
                        xv8Var = bm6Var;
                    }
                }
                xv8Var.setLayoutParams(new oi9(-1, -2));
                yv8Var.U0(i, xv8Var);
                return new cj9(xv8Var);
            case 8:
                if (i == 0) {
                    frameLayout = new ec5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context4);
                    jqa jqaVar = new jqa(2, null, context4);
                    frameLayout5.a = jqaVar;
                    jqaVar.r.setVisibility(8);
                    frameLayout5.addView(jqaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new fqa(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new oi9(-1, -2));
                return new cj9(frameLayout);
            case 9:
                k7a k7aVar = (k7a) obj;
                return new cj9(new j7a(k7aVar, k7aVar.getContext()));
            case 10:
                ?? view4 = new View(((o6b) obj).getContext());
                view4.a = 0;
                return new cj9(view4);
            case 11:
                jdc jdcVar = new jdc((ldc) obj, viewGroup.getContext());
                jdcVar.setLayoutParams(new oi9(-2, -1));
                return new cj9(jdcVar);
            default:
                nad nadVar = (nad) obj;
                return new cj9(new jad(nadVar.F, nadVar.c));
        }
    }

    @Override
    public final void y(cj9 cj9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                k7a k7aVar = (k7a) this.d;
                ArrayList arrayList = k7aVar.r;
                int b = cj9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    j7a j7aVar = (j7a) cj9Var.a;
                    if (((h7a) arrayList.get(b)).a.h == k7aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    j7aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(cj9 cj9Var, int i) {
    }

    private final void G(cj9 cj9Var, int i) {
    }
}
