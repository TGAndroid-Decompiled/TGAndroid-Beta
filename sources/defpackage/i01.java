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
public final class i01 extends tn9 {
    public final byte c;
    public final Object d;

    public i01(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = vo9Var.f;
                if (i != 1) {
                    if (i != 0) {
                        return false;
                    }
                    g65 g65Var = (g65) this.d;
                    if (g65Var.k1 != 0 && g65Var.p1 != Integer.MAX_VALUE) {
                        return false;
                    }
                }
                return true;
            case 5:
                return true;
            case 6:
                int i2 = vo9Var.f;
                if (i2 != 0 && i2 != 2) {
                    return false;
                }
                return true;
            case 7:
                if (vo9Var.f != 1) {
                    return false;
                }
                return true;
            case 8:
                int i3 = vo9Var.f;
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

    public final qh7 E(int i) {
        gda gdaVar = (gda) this.d;
        int i2 = gdaVar.w;
        if (i >= i2 && i < gdaVar.x) {
            return (qh7) gdaVar.e.get(i - i2);
        }
        int i3 = gdaVar.H;
        if (i >= i3 && i < gdaVar.I) {
            return (qh7) gdaVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((ndb) this.d).R2;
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
                if (((pl3) obj).a2.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((zg4) obj).d.size();
            case 3:
                return ((nq4) obj).i3.size();
            case 4:
                ArrayList arrayList = ((g65) obj).m1;
                if (arrayList.isEmpty()) {
                    size = 0;
                } else {
                    size = arrayList.size() + 1;
                }
                return size + 1;
            case 5:
                return ((aj7) obj).c.size();
            case 6:
                return ((m58) obj).h;
            case 7:
                return ((n19) obj).Z1;
            case 8:
                return ((gda) obj).r;
            case 9:
                return ((uda) obj).r.size();
            case 10:
                return ((ndb) obj).R2.length;
            case 11:
                return ((zjc) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        k58 k58Var;
        switch (this.c) {
            case 6:
                m58 m58Var = (m58) this.d;
                int i2 = m58Var.H;
                if (i >= i2 && i < m58Var.I) {
                    k58Var = (k58) m58Var.b.get(i - i2);
                } else {
                    int i3 = m58Var.n;
                    if (i >= i3 && i < m58Var.r) {
                        k58Var = (k58) m58Var.a.get(i - i3);
                    } else {
                        k58Var = null;
                    }
                }
                if (k58Var != null) {
                    return k58Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == m58Var.y) {
                    return 2L;
                }
                if (i == m58Var.s) {
                    return 3L;
                }
                if (i == m58Var.w) {
                    return 4L;
                }
                if (i == m58Var.x) {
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
                return ((xg4) ((zg4) obj).d.get(i)).a;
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
                m58 m58Var = (m58) obj;
                if (i < m58Var.H || i >= m58Var.I) {
                    if (i == 0 || i == m58Var.y) {
                        return 1;
                    }
                    if (i == m58Var.s) {
                        return 2;
                    }
                    if (i == m58Var.w || i == m58Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                n19 n19Var = (n19) obj;
                if (i != n19Var.a2) {
                    if (i >= n19Var.b2 && i < n19Var.c2) {
                        return n19Var.W0();
                    }
                    if (i >= n19Var.d2 && i < n19Var.e2) {
                        return 1;
                    }
                    if (i == n19Var.f2) {
                        return 2;
                    }
                    if (i == n19Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == n19Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                gda gdaVar = (gda) obj;
                if (i == gdaVar.s || i == gdaVar.y) {
                    return 0;
                }
                qh7 E = E(i);
                if (E != null && E.U3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        TextView textView;
        byte b;
        int u0;
        float f;
        String d;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i1;
        boolean z6;
        float f2;
        int i12;
        boolean z7;
        float f3;
        String M0;
        String M02;
        boolean z8;
        sda sdaVar;
        z23 z23Var;
        float f4;
        int i2;
        byte b2 = this.c;
        k58 k58Var = null;
        boolean z9 = true;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                return;
            case 2:
                zg4 zg4Var = (zg4) obj;
                ArrayList arrayList = zg4Var.d;
                if (((xg4) arrayList.get(i)).a == 1) {
                    yg4 yg4Var = (yg4) vo9Var.a;
                    yg4Var.c.setColorFilter(new PorterDuffColorFilter(zg4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    yg4Var.c.setImageDrawable(zg4Var.getContext().getDrawable(((xg4) arrayList.get(i)).b));
                    yg4Var.a.setText(((xg4) arrayList.get(i)).c);
                    yg4Var.b.setText(((xg4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((mq4) vo9Var).v.setData((lq4) ((nq4) obj).i3.get(i));
                return;
            case 4:
                g65 g65Var = (g65) obj;
                HashSet hashSet = g65Var.r1;
                int i3 = vo9Var.f;
                View view = vo9Var.a;
                if (i3 == 2) {
                    view.requestLayout();
                    return;
                } else if (i == 0) {
                    e65 e65Var = (e65) view;
                    y55 y55Var = e65Var.a;
                    g65 g65Var2 = e65Var.c;
                    Object obj2 = g65.W1;
                    y55Var.setChecked(g65Var2.z0());
                    return;
                } else {
                    c65 c65Var = (c65) g65Var.m1.get(i - 1);
                    d65 d65Var = (d65) view;
                    yg0 yg0Var = d65Var.b;
                    TextView textView2 = d65Var.f;
                    TextView textView3 = d65Var.e;
                    y55 y55Var2 = d65Var.a;
                    g65 g65Var3 = d65Var.h;
                    byte b3 = g65Var3.k1;
                    Object obj3 = g65.W1;
                    HashSet hashSet2 = g65Var3.n1;
                    if (!hashSet2.contains(Long.valueOf(c65Var.a)) && (b3 != 0 || !hashSet2.isEmpty() || g65Var3.V1)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    y55Var2.setChecked(z);
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = c65Var.f;
                    f65 f65Var = d65Var.c;
                    if (stargiftattributebackdrop != null) {
                        f65Var.setVisibility(0);
                        yg0Var.setVisibility(8);
                        f65Var.c = c65Var.f;
                        f65Var.a.setShader(null);
                        f65Var.invalidate();
                        textView = textView3;
                    } else {
                        f65Var.setVisibility(8);
                        yg0Var.setVisibility(0);
                        TLRPC.Document document = c65Var.e;
                        if (document != null) {
                            textView = textView3;
                            yg0Var.k(tz5.b(document), "56_56_firstframe", tz5.c(mk4.y(document.thumbs, cn.M(56.0f), false, null, false), document), "56_56", fw3.f(document, d7c.U6, 0.3f, null), document);
                        } else {
                            textView = textView3;
                            yg0Var.c();
                        }
                    }
                    String str = c65Var.b;
                    if (str == null) {
                        str = "";
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    if (c65Var.c >= 0 && b3 != 0) {
                        b = b3;
                        if (b != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(c65Var.c));
                            spannableStringBuilder.setSpan(new vrc(cn.o()), length, spannableStringBuilder.length(), 33);
                        }
                    } else {
                        b = b3;
                    }
                    d65Var.d.setText(spannableStringBuilder);
                    if (b == 0 && c65Var.k) {
                        textView.setVisibility(0);
                        textView.setText(uo6.M0(2131749972, null).toUpperCase());
                        textView.setTypeface(cn.o());
                        textView.setTextColor(d7c.u0(d7c.Bi, g65Var3.K0));
                        textView.setBackground(d7c.Z(cn.M(4.4f), d7c.u0(d7c.xi, g65Var3.K0)));
                        textView.setTranslationY(cn.M(1.0f));
                    } else if (b == 1 && !TextUtils.isEmpty(c65Var.g)) {
                        textView.setTypeface(null);
                        textView.setTranslationY(0.0f);
                        textView.setVisibility(0);
                        textView.setText(c65Var.g);
                        Integer num = c65Var.h;
                        if (num != null) {
                            u0 = num.intValue();
                        } else {
                            u0 = d7c.u0(d7c.C6, g65Var3.K0);
                        }
                        textView.setTextColor(u0);
                        int M = cn.M(7.0f);
                        if (c65Var.h != null) {
                            f = 0.15f;
                        } else {
                            f = 0.13f;
                        }
                        textView.setBackground(d7c.Z(M, d7c.q1(f, u0)));
                    } else {
                        textView.setVisibility(8);
                    }
                    if (g65Var3.C0()) {
                        textView2.setVisibility(0);
                        double d2 = c65Var.i;
                        if (d2 >= 0.0d) {
                            if (d2 >= 100.0d) {
                                d = uo6.E(Math.round(d2), ',');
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
                    if (g65Var.C0() && c65Var.i < 0.0d && g65Var.o1 != null && !hashSet.contains(Long.valueOf(c65Var.a))) {
                        hashSet.add(Long.valueOf(c65Var.a));
                        pr1 pr1Var = g65Var.o1;
                        zt9 zt9Var = (zt9) pr1Var.c;
                        g65 g65Var4 = (g65) pr1Var.e;
                        long j = pr1Var.b;
                        HashMap hashMap = (HashMap) pr1Var.f;
                        zt9Var.getClass();
                        if (!((boolean[]) pr1Var.d)[0]) {
                            g65Var4.r1.remove(Long.valueOf(c65Var.a));
                            return;
                        }
                        TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts = new TLMethod_payments_getResaleStarGifts();
                        tLMethod_payments_getResaleStarGifts.gift_id = j;
                        tLMethod_payments_getResaleStarGifts.offset = "";
                        tLMethod_payments_getResaleStarGifts.limit = 1;
                        tLMethod_payments_getResaleStarGifts.sort_by_price = true;
                        zt9Var.d.x(tLMethod_payments_getResaleStarGifts);
                        tLMethod_payments_getResaleStarGifts.flags |= 8;
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = c65Var.a;
                        tLMethod_payments_getResaleStarGifts.attributes.add(stargiftattributeidmodel);
                        zt9Var.O.add(Integer.valueOf(zt9Var.getConnectionsManager().sendRequest(tLMethod_payments_getResaleStarGifts, new q39(hashMap, c65Var, g65Var4, (byte) 7))));
                        return;
                    }
                    return;
                }
            case 5:
                aj7 aj7Var = (aj7) obj;
                ((zi7) vo9Var.a).a((TLObject) aj7Var.c.get(i), ((Integer) aj7Var.b.get(i)).intValue(), false);
                return;
            case 6:
                m58 m58Var = (m58) obj;
                z6c z6cVar = m58Var.f;
                int i4 = vo9Var.f;
                View view2 = vo9Var.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            e73 e73Var = (e73) view2;
                            Drawable drawable = e73Var.getContext().getResources().getDrawable(2131232590);
                            Drawable drawable2 = e73Var.getContext().getResources().getDrawable(2131232591);
                            int i5 = d7c.H6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            f8c.x(e73Var, drawable, i5, z6cVar, mode);
                            f8c.x(e73Var, drawable2, d7c.e7, z6cVar, mode);
                            qr2 qr2Var = new qr2(drawable, drawable2);
                            e73Var.a.l(uo6.M0(2131743252, null), false);
                            e73Var.b.setImageDrawable(qr2Var);
                            e73Var.c = false;
                            return;
                        }
                        return;
                    }
                    tr5 tr5Var = (tr5) view2;
                    if (i == 0) {
                        tr5Var.setText(uo6.M0(2131743660, null));
                        return;
                    } else if (i == m58Var.y) {
                        tr5Var.setText(uo6.M0(2131743738, null));
                        return;
                    } else {
                        return;
                    }
                }
                l58 l58Var = (l58) view2;
                int i6 = m58Var.H;
                if (i >= i6 && i < m58Var.I) {
                    k58Var = (k58) m58Var.b.get(i - i6);
                }
                int i7 = m58Var.n;
                if (i >= i7 && i < m58Var.r) {
                    k58Var = (k58) m58Var.a.get(i - i7);
                }
                if (k58Var != null) {
                    if (l58Var.e == k58Var) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (k58Var == m58Var.K) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (m58Var.M.get(k58Var.c) != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    l58Var.e = k58Var;
                    l58Var.a.setText(k58Var.f);
                    if (i == m58Var.I - 1) {
                        z9 = false;
                    }
                    l58Var.d = z9;
                    l58Var.b.a(z3, z2);
                    l58Var.c.a(z4, z2);
                    return;
                }
                return;
            case 7:
                View view3 = vo9Var.a;
                n19 n19Var = (n19) obj;
                int i8 = n19Var.d2;
                if (i >= i8 && i < n19Var.e2) {
                    b19 b19Var = (b19) view3;
                    w19 w19Var = (w19) n19Var.R1.get(i - i8);
                    if (i == n19Var.e2 - 1) {
                        z9 = false;
                    }
                    b19Var.a(w19Var, z9);
                    return;
                } else if (i >= n19Var.b2 && i < n19Var.c2) {
                    n19Var.X0(view3);
                    return;
                } else {
                    return;
                }
            case 8:
                gda gdaVar = (gda) obj;
                mp4 mp4Var = gdaVar.N;
                int i9 = vo9Var.f;
                View view4 = vo9Var.a;
                if (i9 == 0) {
                    rh5 rh5Var = (rh5) view4;
                    if (i == gdaVar.s) {
                        String M03 = uo6.M0(2131751267, null);
                        boolean equals = rh5Var.getText().equals(M03);
                        boolean z10 = gdaVar.L;
                        if (equals) {
                            if (z10) {
                                M02 = uo6.M0(2131746998, null);
                            } else {
                                M02 = uo6.M0(2131745614, null);
                            }
                            boolean z11 = gdaVar.L;
                            nk nkVar = rh5Var.b;
                            nkVar.c(M02, true, z11);
                            nkVar.setVisibility(0);
                            return;
                        }
                        if (z10) {
                            M0 = uo6.M0(2131746998, null);
                        } else {
                            M0 = uo6.M0(2131745614, null);
                        }
                        rh5Var.b(M03, M0, new fda(this));
                        return;
                    } else if (i == gdaVar.y) {
                        rh5Var.b(uo6.M0(2131745926, null), uo6.M0(2131745051, null), new uy8(this, (byte) 21));
                        return;
                    } else {
                        return;
                    }
                }
                qh7 E = E(i);
                if (E != null) {
                    if (gdaVar.M.r() && i >= gdaVar.w && i < gdaVar.x) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (i9 == 1) {
                        dda ddaVar = (dda) view4;
                        f8c.h(d7c.X5, null, ddaVar);
                        zwa zwaVar = ddaVar.a;
                        if (zwaVar.getMessage() == null) {
                            i12 = 0;
                        } else {
                            i12 = zwaVar.getMessage().i1();
                        }
                        zwaVar.c(E, true);
                        int i13 = zwaVar.getMessage().i1();
                        mp4Var.a = qh7.E0(zwaVar.getMessage().k);
                        mp4Var.b = i13;
                        boolean b4 = gdaVar.M.b(mp4Var);
                        if (i12 == E.i1()) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zwaVar.b(b4, z7);
                        if (i12 != E.i1()) {
                            z9 = false;
                        }
                        if (zwaVar.S != z5) {
                            zwaVar.S = z5;
                            if (!z9) {
                                if (z5) {
                                    f3 = 1.0f;
                                } else {
                                    f3 = 0.0f;
                                }
                                zwaVar.T = f3;
                            }
                            zwaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        vwa vwaVar = (vwa) view4;
                        if (vwaVar.getMessage() == null) {
                            i1 = 0;
                        } else {
                            i1 = vwaVar.getMessage().i1();
                        }
                        vwaVar.f(E, true);
                        int i14 = vwaVar.getMessage().i1();
                        mp4Var.a = qh7.E0(vwaVar.getMessage().k);
                        mp4Var.b = i14;
                        boolean b5 = gdaVar.M.b(mp4Var);
                        if (i1 == E.i1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        vwaVar.e(b5, z6);
                        if (i1 != E.i1()) {
                            z9 = false;
                        }
                        if (vwaVar.h0 != z5) {
                            vwaVar.h0 = z5;
                            if (!z9) {
                                if (z5) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                vwaVar.i0 = f2;
                            }
                            vwaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = vo9Var.a;
                uda udaVar = (uda) obj;
                ArrayList arrayList2 = udaVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    rda rdaVar = (rda) arrayList2.get(i);
                    tda tdaVar = (tda) view5;
                    pl9 pl9Var = tdaVar.d;
                    if (pl9Var != null && pl9Var.equals(rdaVar.a)) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = rdaVar.a.g();
                        tL_reactionCount.count = rdaVar.b;
                        uda udaVar2 = tdaVar.s;
                        sda sdaVar2 = new sda(tdaVar, udaVar2.a, tdaVar, tL_reactionCount, udaVar2.c);
                        tdaVar.a = sdaVar2;
                        sdaVar2.E.d(cn.M(29.0f), cn.M(100.0f));
                        sdaVar = tdaVar.a;
                        sdaVar.p = true;
                        sdaVar.R = true;
                    } else {
                        sdaVar = tdaVar.a;
                        sdaVar.v = rdaVar.b;
                    }
                    tdaVar.d = rdaVar.a;
                    if (!z8) {
                        sdaVar.e = sdaVar.z;
                    }
                    sdaVar.z = cn.M(44.33f);
                    tdaVar.a.t = !TextUtils.isEmpty(rdaVar.c);
                    sda sdaVar3 = tdaVar.a;
                    boolean z12 = sdaVar3.t;
                    jp jpVar = sdaVar3.F;
                    if (z12) {
                        jpVar.t(s24.m(rdaVar.c, jpVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (jpVar != null) {
                        jpVar.t("", !z8, true);
                    }
                    tdaVar.a.getClass();
                    tdaVar.a.E.c(rdaVar.b, !z8);
                    sda sdaVar4 = tdaVar.a;
                    if (sdaVar4.E != null && (sdaVar4.v > 0 || sdaVar4.t)) {
                        float f5 = sdaVar4.z;
                        int ceil = (int) Math.ceil(z23Var.l);
                        if (tdaVar.a.t) {
                            f4 = 4.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        float M2 = cn.M(f4) + ceil;
                        sda sdaVar5 = tdaVar.a;
                        sdaVar4.z = (int) (M2 + sdaVar5.F.d + f5);
                        sdaVar4 = sdaVar5;
                    }
                    if (z8) {
                        sdaVar4.e = sdaVar4.z;
                    }
                    sdaVar4.A = cn.M(28.0f);
                    sda sdaVar6 = tdaVar.a;
                    sdaVar6.o = tdaVar.e;
                    if (tdaVar.r) {
                        sdaVar6.a();
                    }
                    if (!z8) {
                        tdaVar.requestLayout();
                    }
                    tda tdaVar2 = (tda) view5;
                    if (rdaVar.a.h != udaVar.h) {
                        z9 = false;
                    }
                    tdaVar2.a(z9, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((ndb) obj).R2;
                j01 j01Var = (j01) vo9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (j01Var.a != i10) {
                    j01Var.a = i10;
                    j01Var.requestLayout();
                    return;
                }
                return;
            case 11:
                xjc xjcVar = (xjc) vo9Var.a;
                wjc wjcVar = (wjc) ((zjc) obj).a0.get(i);
                zjc zjcVar = xjcVar.s;
                yg0 yg0Var2 = xjcVar.a;
                wjc wjcVar2 = xjcVar.e;
                if (wjcVar2 == null || wjcVar2.a != wjcVar.a || !Objects.equals(wjcVar2.b, wjcVar.b)) {
                    z9 = false;
                }
                if (zjcVar.d0 >= 1.0f && zjcVar.n0 == null) {
                    xjcVar.setScaleX(1.0f);
                    xjcVar.setScaleY(1.0f);
                    xjcVar.setAlpha(1.0f);
                }
                xjcVar.e = wjcVar;
                if (!z9) {
                    yg0Var2.setAnimatedEmojiDrawable(null);
                    xjcVar.h = null;
                    xjcVar.n = 0;
                    if (wjcVar.a != 0) {
                        xjcVar.f = null;
                        yg0Var2.setVisibility(0);
                        rn rnVar = new rn(3, zjcVar.a, wjcVar.a);
                        xjcVar.h = rnVar;
                        yg0Var2.setAnimatedEmojiDrawable(rnVar);
                    } else {
                        if (wjcVar.b.booleanValue()) {
                            i2 = 2131743440;
                        } else {
                            i2 = 2131743439;
                        }
                        xjcVar.f = uo6.M0(i2, null);
                        yg0Var2.setVisibility(8);
                    }
                    xjcVar.setContentDescription(xjcVar.f);
                }
                xjcVar.a(z9);
                xjcVar.requestLayout();
                xjcVar.invalidate();
                return;
            default:
                ((pid) vo9Var.a).a = WallpapersListActivity.m0[i];
                return;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        View d65Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        tr5 tr5Var;
        int intValue;
        int i8;
        m19 m19Var;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new vo9(((k01) obj).R1);
            case 1:
                pl3 pl3Var = (pl3) obj;
                if (i == 0) {
                    linearLayout = pl3Var.X1;
                } else if (i == 2) {
                    View view2 = pl3Var.Y1;
                    ho9 ho9Var = new ho9(-1, -2);
                    int i11 = pl3Var.v0;
                    ((ViewGroup.MarginLayoutParams) ho9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) ho9Var).rightMargin = i11;
                    view2.setLayoutParams(ho9Var);
                    linearLayout = view2;
                } else {
                    m4c m4cVar = new m4c(viewGroup.getContext());
                    m4cVar.setFixedSize(12);
                    int i12 = d7c.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(d7c.v0(null, i12, false));
                    f8c.x(m4cVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    qr2 qr2Var = new qr2(colorDrawable, d7c.Y0(viewGroup.getContext(), 2131231239, d7c.V6));
                    qr2Var.x = true;
                    m4cVar.setBackgroundDrawable(qr2Var);
                    linearLayout = m4cVar;
                }
                return new vo9(linearLayout);
            case 2:
                zg4 zg4Var = (zg4) obj;
                z6c z6cVar = zg4Var.a;
                if (i == 0) {
                    view = new wg4(zg4Var, zg4Var.getContext());
                } else if (i == 2) {
                    view = new us4(zg4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = zg4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, eff.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(cn.o());
                    f8c.X(textView, d7c.A6, z6cVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, eff.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    f8c.X(textView2, d7c.s6, z6cVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, eff.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return jz6.h(view, view, -1, -2);
            case 3:
                kq4 kq4Var = new kq4(viewGroup.getContext(), ((nq4) obj).r2);
                ?? vo9Var = new vo9(kq4Var);
                vo9Var.v = kq4Var;
                kq4Var.setLayoutParams(new ho9(-2, cn.M(30.0f)));
                return vo9Var;
            case 4:
                g65 g65Var = (g65) obj;
                if (i == 2) {
                    b65 b65Var = new b65(g65Var, viewGroup.getContext());
                    b65Var.setLayoutParams(new ho9(-1, -2));
                    return new vo9(b65Var);
                }
                if (i == 0) {
                    d65Var = new e65(g65Var, viewGroup.getContext());
                } else {
                    d65Var = new d65(g65Var, viewGroup.getContext());
                }
                d65Var.setLayoutParams(new ho9(-1, cn.M(44.0f)));
                return new vo9(d65Var);
            case 5:
                zi7 zi7Var = new zi7(viewGroup.getContext());
                zi7Var.setLayoutParams(new ho9(-1, cn.M(50.0f)));
                return new vo9(zi7Var);
            case 6:
                z6c z6cVar2 = ((m58) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            tr5 tr5Var2 = new tr5(context2, z6cVar2);
                            f8c.h(d7c.X5, z6cVar2, tr5Var2);
                            tr5Var = tr5Var2;
                        } else {
                            tr5Var = new qua(context2, (hd9) null);
                        }
                    } else {
                        e73 e73Var = new e73(70, z6cVar2, context2);
                        e73Var.d = (byte) 61;
                        f8c.h(d7c.X5, z6cVar2, e73Var);
                        tr5Var = e73Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(cn.M(20.0f));
                    f8c.O(radioButton, d7c.a7, d7c.b7, z6cVar2);
                    boolean z = uo6.a0;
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
                    frameLayout3.addView(radioButton, eff.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    dl2 dl2Var = new dl2(24, z6cVar2, context2);
                    frameLayout3.c = dl2Var;
                    int i15 = d7c.X5;
                    dl2Var.b(-1, i15, d7c.e7);
                    dl2Var.setDrawUnchecked(false);
                    dl2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = uo6.a0;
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
                    frameLayout3.addView(dl2Var, eff.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    dl2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    f8c.X(textView3, d7c.A6, z6cVar2);
                    k09.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (uo6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = uo6.a0;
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
                    frameLayout3.addView(textView3, eff.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    f8c.h(i15, z6cVar2, frameLayout3);
                    tr5Var = frameLayout3;
                }
                return jz6.h(tr5Var, tr5Var, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                n19 n19Var = (n19) obj;
                View Y0 = n19Var.Y0(context3, i);
                if (Y0 != null) {
                    return jz6.h(Y0, Y0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    m19Var = new m19(this, context3, n19Var.K0);
                                } else {
                                    l4c l4cVar = new l4c(context3, n19Var.K0);
                                    l4cVar.setBackground(true);
                                    String M0 = uo6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = d7c.Rc;
                                    l4cVar.setText(cn.K2(cn.R2(M0, i19, 0, new Runnable(this) {
                                        public final i01 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            i01 i01Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    k31.u(((n19) i01Var.d).n2.getParentActivity(), uo6.M0(2131743645, null));
                                                    return;
                                                default:
                                                    k31.u(((n19) i01Var.d).n2.getParentActivity(), uo6.M0(2131746347, null));
                                                    return;
                                            }
                                        }
                                    }, null), cn.R2(uo6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final i01 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            i01 i01Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    k31.u(((n19) i01Var.d).n2.getParentActivity(), uo6.M0(2131743645, null));
                                                    return;
                                                default:
                                                    k31.u(((n19) i01Var.d).n2.getParentActivity(), uo6.M0(2131746347, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    m19Var = l4cVar;
                                }
                            } else {
                                m19Var = new t1(context3, (byte) 0);
                            }
                        } else {
                            m19Var = new la2(context3, (byte) 20);
                        }
                    } else {
                        int i20 = d7c.U6;
                        qua quaVar = new qua(context3, d7c.u0(i20, n19Var.K0), 0);
                        f8c.h(i20, n19Var.K0, quaVar);
                        m19Var = quaVar;
                    }
                } else {
                    r7c r7cVar = new r7c((byte) 10, context3, this);
                    n19Var.m2 = r7cVar;
                    r7cVar.setOrientation(1);
                    View view3 = n19Var.v2;
                    if (view3 == null) {
                        n19Var.l2 = new vg4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = d7c.vk;
                        canvas.drawColor(mr2.f(0.5f, d7c.u0(i21, n19Var.K0), d7c.u0(d7c.b5, n19Var.K0)));
                        n19Var.l2.setBackgroundBitmap(createBitmap);
                        e25 e25Var = n19Var.l2.b;
                        e25Var.z = i21;
                        e25Var.A = d7c.uk;
                        e25Var.b();
                        r7cVar.addView(n19Var.l2, eff.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) n19Var.v2.getParent()).removeView(n19Var.v2);
                        }
                        n19Var.V0(r7cVar);
                    }
                    if (n19Var.H2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        n19Var.H2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = n19Var.o2;
                        if (num == null) {
                            intValue = d7c.u0(d7c.p6, n19Var.K0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        n19Var.I2 = new tj6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            n19Var.I2[i22] = new a51(context3, n19Var.K0, (byte) 5);
                            tj6 tj6Var = n19Var.I2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            tj6Var.setVisibility(i8);
                            n19Var.I2[i22].setTextSize(1, 16.0f);
                            n19Var.I2[i22].setTypeface(cn.o());
                            n19Var.I2[i22].setGravity(1);
                            f8c.X(n19Var.I2[i22], d7c.A6, n19Var.K0);
                            f8c.G(n19Var.I2[i22], d7c.D6, n19Var.K0);
                            n19Var.H2.addView(n19Var.I2[i22], eff.c(-2.0f, -1));
                        }
                    }
                    if (n19Var.H2.getParent() != null) {
                        ((ViewGroup) n19Var.H2.getParent()).removeView(n19Var.H2);
                    }
                    r7cVar.addView(n19Var.H2, eff.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (n19Var.J2 == null) {
                        tj6 tj6Var2 = new tj6(n19Var.getContext(), n19Var.K0);
                        n19Var.J2 = tj6Var2;
                        tj6Var2.setTextSize(1, 14.0f);
                        n19Var.J2.setGravity(1);
                        f8c.X(n19Var.J2, d7c.A6, n19Var.K0);
                        f8c.G(n19Var.J2, d7c.D6, n19Var.K0);
                    }
                    if (n19Var.J2.getParent() != null) {
                        ((ViewGroup) n19Var.J2.getParent()).removeView(n19Var.J2);
                    }
                    r7cVar.addView(n19Var.J2, eff.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    n19Var.a1(false);
                    n19Var.k2 = new yb(context3, (byte) 5);
                    ff6 ff6Var = new ff6((byte) 14, context3, this);
                    ff6Var.setClipChildren(false);
                    ff6Var.addView(n19Var.k2);
                    ff6Var.addView(r7cVar);
                    vg4 vg4Var = n19Var.l2;
                    m19Var = ff6Var;
                    if (vg4Var != null) {
                        vg4Var.setStarParticlesView(n19Var.k2);
                        m19Var = ff6Var;
                    }
                }
                m19Var.setLayoutParams(new ho9(-1, -2));
                n19Var.U0(i, m19Var);
                return new vo9(m19Var);
            case 8:
                if (i == 0) {
                    frameLayout = new rh5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context4);
                    zwa zwaVar = new zwa(2, null, context4);
                    frameLayout5.a = zwaVar;
                    zwaVar.r.setVisibility(8);
                    frameLayout5.addView(zwaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new vwa(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new ho9(-1, -2));
                return new vo9(frameLayout);
            case 9:
                uda udaVar = (uda) obj;
                return new vo9(new tda(udaVar, udaVar.getContext()));
            case 10:
                ?? view4 = new View(((ndb) obj).getContext());
                view4.a = 0;
                return new vo9(view4);
            case 11:
                xjc xjcVar = new xjc((zjc) obj, viewGroup.getContext());
                xjcVar.setLayoutParams(new ho9(-2, -1));
                return new vo9(xjcVar);
            default:
                tid tidVar = (tid) obj;
                return new vo9(new pid(tidVar.I, tidVar.c));
        }
    }

    @Override
    public final void y(vo9 vo9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                uda udaVar = (uda) this.d;
                ArrayList arrayList = udaVar.r;
                int b = vo9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    tda tdaVar = (tda) vo9Var.a;
                    if (((rda) arrayList.get(b)).a.h == udaVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tdaVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(vo9 vo9Var, int i) {
    }

    private final void G(vo9 vo9Var, int i) {
    }
}
