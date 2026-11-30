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
public final class gy4 extends nx0 {
    public static final int[] G1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public oj A1;
    public int B1;
    public int C1;
    public final dva D1;
    public final gn2[] E1;
    public final gn2[] F1;
    public final ie0 l1;
    public final TL_stars.TL_starGiftUnique m1;
    public final String n1;
    public final long o1;
    public final ck5 p1;
    public final TextView q1;
    public final EditTextBoldCursor r1;
    public final TextView s1;
    public final TextView t1;
    public final TextView u1;
    public final d51 v1;
    public final in w1;
    public final ImageView x1;
    public final ImageView y1;
    public final rq9 z1;

    public gy4(final int i, final long j, dva dvaVar, final trb trbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, trbVar, context, true);
        long j2;
        boolean z;
        TLRPC.User X1;
        rq9 rq9Var = new rq9((byte) 5);
        uh2[] uh2VarArr = (uh2[]) rq9Var.b;
        this.z1 = rq9Var;
        this.E1 = new gn2[1];
        this.F1 = new gn2[1];
        this.a = i;
        this.o1 = j;
        this.m1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.n1 = uv6.m(tL_starGiftUnique.num, ',', sb);
        this.D1 = dvaVar;
        this.E = true;
        this.Q0 = true;
        int i2 = xrb.a7;
        u0(i2);
        L(i2);
        this.b0 = i2;
        e1b v = e1b.v(i, true);
        if (!v.b) {
            z = false;
            j2 = 0;
        } else {
            a.t();
            if (!g11.a()) {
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
        if (j > j2 && ef7.s1(i).Y1(j) == null && (X1 = ef7.s1(i).X1(Long.valueOf(j))) != null) {
            ef7.s1(i).f3(X1, 0, false, null);
        }
        gr grVar = ef7.s1(i).l4;
        long j3 = tL_starGiftUnique.offer_min_stars;
        pj pjVar = pj.a;
        oj h = oj.h(j3, pjVar);
        boolean z2 = z;
        oj h2 = oj.h(Math.max(h.a() << 1, grVar.p.f()), pjVar);
        pj pjVar2 = pj.b;
        oj j4 = oj.j(Math.max(h.e(pjVar2).o(2).b, grVar.q.f()), pjVar2);
        oj j5 = oj.j(Math.max(j4.b << 1, grVar.r.f()), pjVar2);
        pj pjVar3 = h.a;
        if (pjVar3 == h2.a) {
            uh2VarArr[pjVar3.ordinal()] = new uh2(h, h2, (byte) 4);
        }
        pj pjVar4 = j4.a;
        if (pjVar4 == j5.a) {
            uh2VarArr[pjVar4.ordinal()] = new uh2(j4, j5, (byte) 4);
        }
        LinearLayout i3 = jl9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(8388627);
        int i4 = xrb.G6;
        vsb.X(textView, i4, trbVar);
        i3.addView(textView, rwe.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r1 = editTextBoldCursor;
        if (z2) {
            ck5 ck5Var = new ck5(context, trbVar);
            this.p1 = ck5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(xd6.M0(2131744022, null));
            arrayList.add(xd6.M0(2131744021, null));
            ck5Var.b(arrayList, new bf1(this, (byte) 2));
            i3.addView(ck5Var, rwe.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.p1 = null;
        }
        LinearLayout E0 = rw7.E0(context, trbVar);
        i3.addView(E0, rwe.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.q1 = textView2;
        ls2.s(textView2, 1, 15.0f);
        vsb.X(textView2, xrb.L6, trbVar);
        E0.addView(textView2, rwe.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        E0.addView(frameLayout, rwe.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.x1 = imageView;
        imageView.setImageResource(2131232778);
        frameLayout.addView(imageView, rwe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.y1 = imageView2;
        imageView2.setImageResource(2131231964);
        frameLayout.addView(imageView2, rwe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(hl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i5 = xrb.o6;
        editTextBoldCursor.setCursorColor(xrb.v0(i5, trbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(xrb.v0(xrb.H6, trbVar));
        vsb.X(editTextBoldCursor, i4, trbVar);
        frameLayout.addView(editTextBoldCursor, rwe.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        in inVar = new in(context, false, false, false);
        this.w1 = inVar;
        int i6 = xrb.y6;
        vsb.U(inVar, i6, trbVar);
        inVar.setTextSize(hl.M(17.0f));
        inVar.setGravity(5);
        frameLayout.addView(inVar, rwe.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.s1 = textView3;
        textView3.setTextSize(1, 14.0f);
        i3.addView(textView3, rwe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout E02 = rw7.E0(context, trbVar);
        E02.setOrientation(0);
        E02.setGravity(16);
        i3.addView(E02, rwe.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        se4.v(16.0f, 2131749667, 1, textView4, null);
        vsb.X(textView4, i4, trbVar);
        TextView m2 = tn8.m(E02, textView4, rwe.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(hl.M(4.0f));
        vsb.X(m2, i5, trbVar);
        E02.addView(m2, rwe.t(-2, -1, 16, 0, 0, 14, 0));
        E02.setOnClickListener(new yh3(this, (byte) 24));
        TextView textView5 = new TextView(context);
        this.u1 = textView5;
        textView5.setTextSize(1, 14.0f);
        vsb.X(textView5, i6, trbVar);
        i3.addView(textView5, rwe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        d51 i7 = irb.i(24, trbVar, context, true);
        this.v1 = i7;
        i7.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                oj ojVar;
                final boolean z3;
                String a0;
                int i8;
                gy4 gy4Var;
                int i9;
                gy4 gy4Var2 = gy4.this;
                if (gy4Var2.v1.e0) {
                    int i10 = i;
                    if (ef7.s1(i10).x2()) {
                        i5.b(i10);
                        return;
                    }
                    e1b u = e1b.u(i10, gy4Var2.A1.a);
                    if (u.e) {
                        ojVar = oj.m(u.m());
                    } else {
                        ojVar = null;
                    }
                    pj pjVar5 = pj.a;
                    pj pjVar6 = pj.b;
                    if (ojVar != null) {
                        long j6 = ojVar.b;
                        oj ojVar2 = gy4Var2.A1;
                        if (j6 >= ojVar2.b) {
                            String str = gy4Var2.n1;
                            long j7 = gy4Var2.o1;
                            String d = ojVar2.d();
                            if (gy4Var2.A1.a == pjVar6) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinearLayout linearLayout = new LinearLayout(gy4Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(gy4Var2.getContext());
                            textView6.setText(xd6.M0(2131749669, null));
                            int i11 = xrb.j5;
                            se4.x(textView6, i11, gy4Var2.J0, 1, 20.0f);
                            linearLayout.addView(textView6, rwe.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(gy4Var2.getContext());
                            vsb.X(textView7, i11, gy4Var2.J0);
                            textView7.setTextSize(1, 16.0f);
                            if (gy4Var2.A1.a == pjVar5) {
                                a0 = xd6.a0(null, null, 2131749620, d, ig3.s(j7), str);
                            } else {
                                a0 = xd6.a0(null, null, 2131749619, d, ig3.s(j7), str);
                            }
                            textView7.setText(hl.T2(a0));
                            linearLayout.addView(textView7, rwe.t(-1, -2, 48, 24, 4, 24, 4));
                            fnb fnbVar = new fnb(gy4Var2.getContext(), gy4Var2.J0);
                            final long M1 = ef7.s1(gy4Var2.a).M1(j7);
                            final oj h3 = oj.h(M1, pjVar5);
                            fnbVar.g(xd6.M0(2131749641, null), h3b.a1(z3, xd6.a0(null, null, 2131749677, d), 0.8f, null), null, null);
                            int i12 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                            if (i12 > 0) {
                                i8 = 0;
                                fnbVar.g(xd6.M0(2131749642, null), h3b.a1(false, xd6.a0(null, null, 2131749677, h3.d()), 0.8f, null), null, null);
                            } else {
                                i8 = 0;
                            }
                            fnbVar.g(xd6.M0(2131749643, null), xd6.G(gy4Var2.B1 / 3600, "GiftOfferHours", new Object[i8]), null, null);
                            linearLayout.addView(fnbVar, rwe.t(-1, -2, 48, 23, 16, 23, 4));
                            kba.B(gy4Var2.a);
                            final long D = kba.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (i12 == 0) {
                                spannableStringBuilder.append((CharSequence) h3b.U0(xd6.a0(null, null, 2131749649, d), z3));
                                gy4Var = gy4Var2;
                                i9 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(xd6.V(null, null, 2131749648, h3b.U0(xd6.a0(null, null, 2131749647, d), true), h3b.S0(xd6.a0(null, null, 2131749647, h3.d()))));
                                gy4Var = gy4Var2;
                                i9 = 0;
                            } else {
                                gy4Var = gy4Var2;
                                i9 = 0;
                                spannableStringBuilder.append((CharSequence) h3b.S0(xd6.a0(null, null, 2131749649, oj.j(gy4Var2.A1.b + h3.b, pjVar5).d())));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i9, gy4Var.J0, gy4Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final gy4 gy4Var3 = gy4Var;
                            alertDialog$Builder.j(spannableStringBuilder, new fd() {
                                @Override
                                public final void u(id idVar, int i13) {
                                    oj ojVar3;
                                    oj j8;
                                    long j9 = M1;
                                    int i14 = (j9 > 0L ? 1 : (j9 == 0L ? 0 : -1));
                                    gy4 gy4Var4 = gy4.this;
                                    if (i14 > 0) {
                                        int i15 = gy4Var4.a;
                                        pj pjVar7 = pj.a;
                                        e1b u2 = e1b.u(i15, pjVar7);
                                        if (u2.e) {
                                            ojVar3 = oj.m(u2.m());
                                        } else {
                                            ojVar3 = null;
                                        }
                                        if (z3) {
                                            j8 = oj.h(j9, pjVar7);
                                        } else {
                                            j8 = oj.j(gy4Var4.A1.b + h3.b, pjVar7);
                                        }
                                        if (ojVar3 == null || ojVar3.b < j8.b) {
                                            new x2b(gy4Var4.getContext(), gy4Var4.J0, j8.a(), 14, null, null, gy4Var4.o1).show();
                                            return;
                                        }
                                    }
                                    m01 g = idVar.g(-1, true, true);
                                    g.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = gy4Var4.A1.q();
                                    tL_sendStarGiftOffer.peer = ef7.s1(gy4Var4.a).j1(gy4Var4.o1);
                                    tL_sendStarGiftOffer.duration = gy4Var4.B1;
                                    tL_sendStarGiftOffer.slug = gy4Var4.m1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (i14 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j9;
                                    }
                                    ConnectionsManager.getInstance(gy4Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p(gy4Var4, g, idVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            id idVar = alertDialog$Builder.a;
                            idVar.Y0 = true;
                            idVar.show();
                            return;
                        }
                    }
                    oj ojVar3 = gy4Var2.A1;
                    pj pjVar7 = ojVar3.a;
                    Context context2 = context;
                    trb trbVar2 = trbVar;
                    if (pjVar7 == pjVar5) {
                        new x2b(context2, trbVar2, ojVar3.a(), 14, null, null, j).show();
                    } else if (pjVar7 == pjVar6) {
                        new plb(context2, trbVar2, ojVar3, null).show();
                    }
                }
            }
        });
        i3.addView(i7, rwe.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.O = i3;
        ie0 ie0Var = new ie0(i, trbVar, context);
        this.l1 = ie0Var;
        c3f.a(ie0Var);
        ie0Var.setOnClickListener(new dy4(this, context, trbVar, (byte) 0));
        this.c.addView(ie0Var, rwe.d(-2, -2.0f, 49, 0.0f, (hl.m / hl.p) + 8.0f, 0.0f, 0.0f));
        F0(oj.j(0L, pjVar), false, true, false);
        G0(86400, false);
        editTextBoldCursor.addTextChangedListener(new fy4(this));
    }

    public final void E0(boolean z) {
        boolean z2;
        if (this.C1 == 0 && this.A1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        d51 d51Var = this.v1;
        if (d51Var.e0 != z2) {
            d51Var.setEnabled(z2);
            d51Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = d51Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                tn8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            d51Var.setAlpha(f);
        }
    }

    public final void F0(oj ojVar, boolean z, boolean z2, boolean z3) {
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
        gn2[] gn2VarArr;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        oj ojVar2 = ojVar;
        pj pjVar = pj.a;
        pj pjVar2 = pj.b;
        oj ojVar3 = this.A1;
        int i8 = this.C1;
        this.C1 = 0;
        if (ojVar2 != null) {
            this.A1 = ojVar2;
        } else {
            ojVar2 = oj.j(0L, ojVar3.a);
            this.A1 = ojVar2;
            this.C1 |= 1;
        }
        long j = ((oj) ((uh2[]) this.z1.b)[ojVar2.a.ordinal()].c).b;
        oj ojVar4 = this.A1;
        if (j < ojVar4.b) {
            this.C1 |= 4;
        }
        if (!ojVar4.l() && ((oj) ((uh2[]) this.z1.b)[this.A1.a.ordinal()].b).b > this.A1.b) {
            this.C1 |= 2;
        }
        if (!z2 && ojVar3.a == this.A1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && ojVar3.b == this.A1.b) {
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
            rq9 rq9Var = this.z1;
            TextView textView = this.u1;
            EditTextBoldCursor editTextBoldCursor = this.r1;
            ck5 ck5Var = this.p1;
            boolean z9 = false;
            if (ck5Var != null) {
                if (this.A1.a == pjVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                ck5Var.a(i7, z3);
            }
            String s = ig3.s(this.o1);
            pj pjVar3 = this.A1.a;
            if (pjVar3 == pjVar) {
                jl9.q(null, null, 2131749666, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((oj) ((uh2[]) rq9Var.b)[this.A1.a.ordinal()].c).a()).length())});
            } else if (pjVar3 == pjVar2) {
                jl9.q(null, null, 2131749665, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((oj) ((uh2[]) rq9Var.b)[this.A1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.x1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.A1.a == pjVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.A1.a == pjVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.A1.a == pjVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.A1.a == pjVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.A1.a == pjVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.A1.a == pjVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.A1.a == pjVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.A1.a == pjVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            ie0 ie0Var = this.l1;
            r16 = z9;
            if (ie0Var != null) {
                pj pjVar4 = this.A1.a;
                r16 = z9;
                if (ie0Var.e != pjVar4) {
                    ie0Var.e = pjVar4;
                    ie0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.A1.a == pjVar) {
                i = 2131749636;
            } else {
                i = 2131749628;
            }
            this.q1.setText(xd6.M0(i, null));
            rq9 rq9Var2 = this.z1;
            String str = this.n1;
            TextView textView2 = this.s1;
            pj pjVar5 = this.A1.a;
            int i9 = this.C1;
            if ((i9 & 4) != 0) {
                if (pjVar5 == pjVar) {
                    i6 = 2131749634;
                } else {
                    i6 = 2131749626;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((oj) ((uh2[]) rq9Var2.b)[pjVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                jl9.q(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (pjVar5 == pjVar) {
                    i3 = 2131749633;
                } else {
                    i3 = 2131749625;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((oj) ((uh2[]) rq9Var2.b)[pjVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                jl9.q(null, null, i3, objArr2, textView2);
            } else {
                if (pjVar5 == pjVar) {
                    i2 = 2131749635;
                } else {
                    i2 = 2131749627;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                jl9.q(null, null, i2, objArr3, textView2);
            }
            if ((this.C1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = xrb.q7;
            } else {
                i4 = xrb.y6;
            }
            vsb.X(textView2, i4, this.J0);
            EditTextBoldCursor editTextBoldCursor2 = this.r1;
            if (z7) {
                i5 = xrb.q7;
            } else {
                i5 = xrb.G6;
            }
            vsb.X(editTextBoldCursor2, i5, this.J0);
        }
        if (z4 || z5 || z6) {
            oj ojVar5 = this.A1;
            if (ojVar5.a == pjVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            d51 d51Var = this.v1;
            if (z8) {
                E = ojVar5.b();
            } else {
                E = xd6.E(ojVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = xd6.a0(null, null, 2131749670, objArr4);
            if (z8) {
                gn2VarArr = this.F1;
            } else {
                gn2VarArr = this.E1;
            }
            d51Var.i(h3b.s1(h3b.Y0(z8, a0, gn2VarArr), z8), z3, true);
            E0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            pj pjVar6 = this.A1.a;
            int i10 = this.a;
            if (pjVar6 == pjVar2) {
                d = ef7.s1(i10).l4.k.i;
            } else {
                d = ef7.s1(i10).l4.B3.i * 1.0E-5d;
            }
            di0.h();
            sb.append(di0.f("USD", 2, (long) (this.A1.c() * d * 100.0d), r16));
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
            String G = xd6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.t1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.o6, this.J0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        E0(z);
    }

    @Override
    public final void show() {
        super.show();
        hl.e3(new qm4(this, (byte) 15), 50L);
    }
}
