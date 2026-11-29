package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hy4 extends my0 {
    public static final int[] G1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public ok A1;
    public int B1;
    public int C1;
    public final eua D1;
    public final do2[] E1;
    public final do2[] F1;
    public final if0 l1;
    public final TL_stars.TL_starGiftUnique m1;
    public final String n1;
    public final long o1;
    public final tj5 p1;
    public final TextView q1;
    public final EditTextBoldCursor r1;
    public final TextView s1;
    public final TextView t1;
    public final TextView u1;
    public final c61 v1;
    public final jo w1;
    public final ImageView x1;
    public final ImageView y1;
    public final tp9 z1;

    public hy4(final int i, final long j, eua euaVar, final wqb wqbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, wqbVar, context, true);
        long j2;
        boolean z;
        TLRPC.User Y1;
        tp9 tp9Var = new tp9((byte) 5);
        nz6[] nz6VarArr = (nz6[]) tp9Var.b;
        this.z1 = tp9Var;
        this.E1 = new do2[1];
        this.F1 = new do2[1];
        this.a = i;
        this.o1 = j;
        this.m1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.n1 = ow6.m(tL_starGiftUnique.num, ',', sb);
        this.D1 = euaVar;
        this.E = true;
        this.Q0 = true;
        int i2 = brb.a7;
        u0(i2);
        L(i2);
        this.b0 = i2;
        e0b v = e0b.v(i, true);
        if (!v.b) {
            z = false;
            j2 = 0;
        } else {
            a.t();
            if (!f21.a()) {
                a.q();
                TL_stars.StarsAmount m = v.m();
                j2 = 0;
                if (m.nanos == 0 && m.amount == 0) {
                    z = false;
                }
            } else {
                j2 = 0;
            }
            z = true;
        }
        if (j > j2 && ye7.t1(i).Z1(j) == null && (Y1 = ye7.t1(i).Y1(Long.valueOf(j))) != null) {
            ye7.t1(i).g3(Y1, 0, false, null);
        }
        gs gsVar = ye7.t1(i).m4;
        long j3 = tL_starGiftUnique.offer_min_stars;
        pk pkVar = pk.a;
        ok h = ok.h(j3, pkVar);
        boolean z2 = z;
        ok h2 = ok.h(Math.max(h.a() << 1, gsVar.p.f()), pkVar);
        pk pkVar2 = pk.b;
        ok j4 = ok.j(Math.max(h.e(pkVar2).o(2).b, gsVar.q.f()), pkVar2);
        ok j5 = ok.j(Math.max(j4.b << 1, gsVar.r.f()), pkVar2);
        pk pkVar3 = h.a;
        if (pkVar3 == h2.a) {
            nz6VarArr[pkVar3.ordinal()] = new nz6(h, h2, (byte) 3);
        }
        pk pkVar4 = j4.a;
        if (pkVar4 == j5.a) {
            nz6VarArr[pkVar4.ordinal()] = new nz6(j4, j5, (byte) 3);
        }
        LinearLayout j6 = mk9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131749599, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(8388627);
        int i3 = brb.G6;
        asb.X(textView, i3, wqbVar);
        j6.addView(textView, dve.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r1 = editTextBoldCursor;
        if (z2) {
            tj5 tj5Var = new tj5(context, wqbVar);
            this.p1 = tj5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(nd6.M0(2131743998, null));
            arrayList.add(nd6.M0(2131743997, null));
            tj5Var.b(arrayList, new zf1(this, (byte) 2));
            j6.addView(tj5Var, dve.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.p1 = null;
        }
        LinearLayout E0 = tv7.E0(context, wqbVar);
        j6.addView(E0, dve.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.q1 = textView2;
        ht2.t(textView2, 1, 15.0f);
        asb.X(textView2, brb.L6, wqbVar);
        E0.addView(textView2, dve.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        E0.addView(frameLayout, dve.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.x1 = imageView;
        imageView.setImageResource(2131232776);
        frameLayout.addView(imageView, dve.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.y1 = imageView2;
        imageView2.setImageResource(2131231962);
        frameLayout.addView(imageView2, dve.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(hm.L(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i4 = brb.o6;
        editTextBoldCursor.setCursorColor(brb.v0(i4, wqbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(brb.v0(brb.H6, wqbVar));
        asb.X(editTextBoldCursor, i3, wqbVar);
        frameLayout.addView(editTextBoldCursor, dve.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.w1 = joVar;
        int i5 = brb.y6;
        asb.U(joVar, i5, wqbVar);
        joVar.setTextSize(hm.L(17.0f));
        joVar.setGravity(5);
        frameLayout.addView(joVar, dve.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.s1 = textView3;
        textView3.setTextSize(1, 14.0f);
        j6.addView(textView3, dve.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout E02 = tv7.E0(context, wqbVar);
        E02.setOrientation(0);
        E02.setGravity(16);
        j6.addView(E02, dve.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        te4.u(16.0f, 2131749643, 1, textView4, null);
        asb.X(textView4, i3, wqbVar);
        TextView m2 = um8.m(E02, textView4, dve.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(hm.L(4.0f));
        asb.X(m2, i4, wqbVar);
        E02.addView(m2, dve.t(-2, -1, 16, 0, 0, 14, 0));
        E02.setOnClickListener(new jg3(this, (byte) 25));
        TextView textView5 = new TextView(context);
        this.u1 = textView5;
        textView5.setTextSize(1, 14.0f);
        asb.X(textView5, i5, wqbVar);
        j6.addView(textView5, dve.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        c61 i6 = yqb.i(24, wqbVar, context, true);
        this.v1 = i6;
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ok okVar;
                final boolean z3;
                String a0;
                int i7;
                hy4 hy4Var;
                int i8;
                hy4 hy4Var2 = hy4.this;
                if (hy4Var2.v1.e0) {
                    int i9 = i;
                    if (ye7.t1(i9).y2()) {
                        i5.b(i9);
                        return;
                    }
                    e0b u = e0b.u(i9, hy4Var2.A1.a);
                    if (u.e) {
                        okVar = ok.m(u.m());
                    } else {
                        okVar = null;
                    }
                    pk pkVar5 = pk.a;
                    pk pkVar6 = pk.b;
                    if (okVar != null) {
                        long j7 = okVar.b;
                        ok okVar2 = hy4Var2.A1;
                        if (j7 >= okVar2.b) {
                            String str = hy4Var2.n1;
                            long j8 = hy4Var2.o1;
                            String d = okVar2.d();
                            if (hy4Var2.A1.a == pkVar6) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinearLayout linearLayout = new LinearLayout(hy4Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(hy4Var2.getContext());
                            textView6.setText(nd6.M0(2131749645, null));
                            int i10 = brb.j5;
                            te4.w(textView6, i10, hy4Var2.J0, 1, 20.0f);
                            linearLayout.addView(textView6, dve.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(hy4Var2.getContext());
                            asb.X(textView7, i10, hy4Var2.J0);
                            textView7.setTextSize(1, 16.0f);
                            if (hy4Var2.A1.a == pkVar5) {
                                a0 = nd6.a0(null, null, 2131749596, d, fh3.s(j8), str);
                            } else {
                                a0 = nd6.a0(null, null, 2131749595, d, fh3.s(j8), str);
                            }
                            textView7.setText(hm.S2(a0));
                            linearLayout.addView(textView7, dve.t(-1, -2, 48, 24, 4, 24, 4));
                            hmb hmbVar = new hmb(hy4Var2.getContext(), hy4Var2.J0);
                            final long N1 = ye7.t1(hy4Var2.a).N1(j8);
                            final ok h3 = ok.h(N1, pkVar5);
                            hmbVar.g(nd6.M0(2131749617, null), h2b.b1(z3, nd6.a0(null, null, 2131749653, d), 0.8f, null), null, null);
                            int i11 = (N1 > 0L ? 1 : (N1 == 0L ? 0 : -1));
                            if (i11 > 0) {
                                i7 = 0;
                                hmbVar.g(nd6.M0(2131749618, null), h2b.b1(false, nd6.a0(null, null, 2131749653, h3.d()), 0.8f, null), null, null);
                            } else {
                                i7 = 0;
                            }
                            hmbVar.g(nd6.M0(2131749619, null), nd6.G(hy4Var2.B1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                            linearLayout.addView(hmbVar, dve.t(-1, -2, 48, 23, 16, 23, 4));
                            jaa.B(hy4Var2.a);
                            final long D = jaa.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (i11 == 0) {
                                spannableStringBuilder.append((CharSequence) h2b.V0(nd6.a0(null, null, 2131749625, d), z3));
                                hy4Var = hy4Var2;
                                i8 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(nd6.V(null, null, 2131749624, h2b.V0(nd6.a0(null, null, 2131749623, d), true), h2b.T0(nd6.a0(null, null, 2131749623, h3.d()))));
                                hy4Var = hy4Var2;
                                i8 = 0;
                            } else {
                                hy4Var = hy4Var2;
                                i8 = 0;
                                spannableStringBuilder.append((CharSequence) h2b.T0(nd6.a0(null, null, 2131749625, ok.j(hy4Var2.A1.b + h3.b, pkVar5).d())));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, hy4Var.J0, hy4Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final hy4 hy4Var3 = hy4Var;
                            alertDialog$Builder.j(spannableStringBuilder, new fe() {
                                @Override
                                public final void v(ie ieVar, int i12) {
                                    ok okVar3;
                                    ok j9;
                                    long j10 = N1;
                                    int i13 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
                                    hy4 hy4Var4 = hy4.this;
                                    if (i13 > 0) {
                                        int i14 = hy4Var4.a;
                                        pk pkVar7 = pk.a;
                                        e0b u2 = e0b.u(i14, pkVar7);
                                        if (u2.e) {
                                            okVar3 = ok.m(u2.m());
                                        } else {
                                            okVar3 = null;
                                        }
                                        if (z3) {
                                            j9 = ok.h(j10, pkVar7);
                                        } else {
                                            j9 = ok.j(hy4Var4.A1.b + h3.b, pkVar7);
                                        }
                                        if (okVar3 == null || okVar3.b < j9.b) {
                                            new x1b(hy4Var4.getContext(), hy4Var4.J0, j9.a(), 14, null, null, hy4Var4.o1).show();
                                            return;
                                        }
                                    }
                                    l11 g = ieVar.g(-1, true, true);
                                    g.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = hy4Var4.A1.q();
                                    tL_sendStarGiftOffer.peer = ye7.t1(hy4Var4.a).k1(hy4Var4.o1);
                                    tL_sendStarGiftOffer.duration = hy4Var4.B1;
                                    tL_sendStarGiftOffer.slug = hy4Var4.m1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (i13 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j10;
                                    }
                                    ConnectionsManager.getInstance(hy4Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p(hy4Var4, g, ieVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.Y0 = true;
                            ieVar.show();
                            return;
                        }
                    }
                    ok okVar3 = hy4Var2.A1;
                    pk pkVar7 = okVar3.a;
                    Context context2 = context;
                    wqb wqbVar2 = wqbVar;
                    if (pkVar7 == pkVar5) {
                        new x1b(context2, wqbVar2, okVar3.a(), 14, null, null, j).show();
                    } else if (pkVar7 == pkVar6) {
                        new skb(context2, wqbVar2, okVar3, null).show();
                    }
                }
            }
        });
        j6.addView(i6, dve.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.O = j6;
        if0 if0Var = new if0(i, wqbVar, context);
        this.l1 = if0Var;
        s1f.a(if0Var);
        if0Var.setOnClickListener(new ey4(this, context, wqbVar, (byte) 0));
        this.c.addView(if0Var, dve.d(-2, -2.0f, 49, 0.0f, (hm.m / hm.p) + 8.0f, 0.0f, 0.0f));
        F0(ok.j(0L, pkVar), false, true, false);
        G0(86400, false);
        editTextBoldCursor.addTextChangedListener(new gy4(this));
    }

    public final void E0(boolean z) {
        boolean z2;
        if (this.C1 == 0 && this.A1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        c61 c61Var = this.v1;
        if (c61Var.e0 != z2) {
            c61Var.setEnabled(z2);
            c61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = c61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                um8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            c61Var.setAlpha(f);
        }
    }

    public final void F0(ok okVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        ?? r16;
        int i;
        int i2;
        int i3;
        boolean z7;
        int i4;
        int i5;
        int i6;
        boolean z8;
        String E;
        do2[] do2VarArr;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        ok okVar2 = okVar;
        pk pkVar = pk.a;
        pk pkVar2 = pk.b;
        ok okVar3 = this.A1;
        int i8 = this.C1;
        this.C1 = 0;
        if (okVar2 != null) {
            this.A1 = okVar2;
        } else {
            okVar2 = ok.j(0L, okVar3.a);
            this.A1 = okVar2;
            this.C1 |= 1;
        }
        long j = ((ok) ((nz6[]) this.z1.b)[okVar2.a.ordinal()].c).b;
        ok okVar4 = this.A1;
        if (j < okVar4.b) {
            this.C1 |= 4;
        }
        if (!okVar4.l() && ((ok) ((nz6[]) this.z1.b)[this.A1.a.ordinal()].b).b > this.A1.b) {
            this.C1 |= 2;
        }
        if (!z2 && okVar3.a == this.A1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && okVar3.b == this.A1.b) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z2 && i8 == this.C1) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z4) {
            ImageView imageView = this.y1;
            tp9 tp9Var = this.z1;
            TextView textView = this.u1;
            EditTextBoldCursor editTextBoldCursor = this.r1;
            tj5 tj5Var = this.p1;
            boolean z9 = false;
            if (tj5Var != null) {
                if (this.A1.a == pkVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                tj5Var.a(i7, z3);
            }
            String s = fh3.s(this.o1);
            pk pkVar3 = this.A1.a;
            if (pkVar3 == pkVar) {
                mk9.r(null, null, 2131749642, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ok) ((nz6[]) tp9Var.b)[this.A1.a.ordinal()].c).a()).length())});
            } else if (pkVar3 == pkVar2) {
                mk9.r(null, null, 2131749641, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ok) ((nz6[]) tp9Var.b)[this.A1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.x1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.A1.a == pkVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.A1.a == pkVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.A1.a == pkVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.A1.a == pkVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.A1.a == pkVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.A1.a == pkVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.A1.a == pkVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.A1.a == pkVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            if0 if0Var = this.l1;
            r16 = z9;
            if (if0Var != null) {
                pk pkVar4 = this.A1.a;
                r16 = z9;
                if (if0Var.e != pkVar4) {
                    if0Var.e = pkVar4;
                    if0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.A1.a == pkVar) {
                i = 2131749612;
            } else {
                i = 2131749604;
            }
            this.q1.setText(nd6.M0(i, null));
            tp9 tp9Var2 = this.z1;
            String str = this.n1;
            TextView textView2 = this.s1;
            pk pkVar5 = this.A1.a;
            int i9 = this.C1;
            if ((i9 & 4) != 0) {
                if (pkVar5 == pkVar) {
                    i6 = 2131749610;
                } else {
                    i6 = 2131749602;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((ok) ((nz6[]) tp9Var2.b)[pkVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                mk9.r(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (pkVar5 == pkVar) {
                    i3 = 2131749609;
                } else {
                    i3 = 2131749601;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((ok) ((nz6[]) tp9Var2.b)[pkVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                mk9.r(null, null, i3, objArr2, textView2);
            } else {
                if (pkVar5 == pkVar) {
                    i2 = 2131749611;
                } else {
                    i2 = 2131749603;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                mk9.r(null, null, i2, objArr3, textView2);
            }
            if ((this.C1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = brb.q7;
            } else {
                i4 = brb.y6;
            }
            asb.X(textView2, i4, this.J0);
            EditTextBoldCursor editTextBoldCursor2 = this.r1;
            if (z7) {
                i5 = brb.q7;
            } else {
                i5 = brb.G6;
            }
            asb.X(editTextBoldCursor2, i5, this.J0);
        }
        if (z4 || z5 || z6) {
            ok okVar5 = this.A1;
            if (okVar5.a == pkVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            c61 c61Var = this.v1;
            if (z8) {
                E = okVar5.b();
            } else {
                E = nd6.E(okVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = nd6.a0(null, null, 2131749646, objArr4);
            if (z8) {
                do2VarArr = this.F1;
            } else {
                do2VarArr = this.E1;
            }
            c61Var.i(h2b.t1(h2b.Z0(z8, a0, do2VarArr), z8), z3, true);
            E0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            pk pkVar6 = this.A1.a;
            int i10 = this.a;
            if (pkVar6 == pkVar2) {
                d = ye7.t1(i10).m4.k.i;
            } else {
                d = ye7.t1(i10).m4.A3.i * 1.0E-5d;
            }
            dj0.h();
            sb.append(dj0.f("USD", 2, (long) (this.A1.c() * d * 100.0d), r16));
            this.w1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.A1.b();
            this.r1.setText(b);
            this.r1.setSelection(b.length());
        }
    }

    public final void G0(int i, boolean z) {
        if (this.B1 != i) {
            this.B1 = i;
            String G = nd6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.t1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230874).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.o6, this.J0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        E0(z);
    }

    @Override
    public final void show() {
        super.show();
        hm.d3(new qi4(this, (byte) 18), 50L);
    }
}
