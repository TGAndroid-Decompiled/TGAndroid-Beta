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
public final class m05 extends qy0 {
    public static final int[] C1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final ro2[] A1;
    public final ro2[] B1;
    public final lf0 h1;
    public final TL_stars.TL_starGiftUnique i1;
    public final String j1;
    public final long k1;
    public final im5 l1;
    public final TextView m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final TextView q1;
    public final g61 r1;
    public final ao s1;
    public final ImageView t1;
    public final ImageView u1;
    public final bu9 v1;
    public ck w1;
    public int x1;
    public int y1;
    public final yya z1;

    public m05(final int i, final long j, yya yyaVar, final nvb nvbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, nvbVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        bu9 bu9Var = new bu9((byte) 4);
        fj2[] fj2VarArr = (fj2[]) bu9Var.b;
        this.v1 = bu9Var;
        this.A1 = new ro2[1];
        this.B1 = new ro2[1];
        this.a = i;
        this.k1 = j;
        this.i1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.j1 = ez6.m(tL_starGiftUnique.num, ',', sb);
        this.z1 = yyaVar;
        this.y = true;
        this.O0 = true;
        int i2 = svb.a7;
        p0(i2);
        H(i2);
        this.a0 = i2;
        x4b v = x4b.v(i, true);
        if (!v.b) {
            z = false;
            j2 = 0;
        } else {
            a.t();
            if (!j21.a()) {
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
        if (j > j2 && qh7.s1(i).Y1(j) == null && (X1 = qh7.s1(i).X1(Long.valueOf(j))) != null) {
            qh7.s1(i).f3(X1, 0, false, null);
        }
        yr yrVar = qh7.s1(i).n4;
        dk dkVar = dk.a;
        ck h = ck.h(tL_starGiftUnique.offer_min_stars, dkVar);
        boolean z2 = z;
        ck h2 = ck.h(Math.max(h.a() << 1, yrVar.p.f()), dkVar);
        dk dkVar2 = dk.b;
        ck j3 = ck.j(Math.max(h.e(dkVar2).o(2).b, yrVar.q.f()), dkVar2);
        ck j4 = ck.j(Math.max(j3.b << 1, yrVar.r.f()), dkVar2);
        dk dkVar3 = h.a;
        if (dkVar3 != h2.a) {
            b = 4;
        } else {
            b = 4;
            fj2VarArr[dkVar3.ordinal()] = new fj2(h, h2, (byte) 4);
        }
        dk dkVar4 = j3.a;
        if (dkVar4 == j4.a) {
            fj2VarArr[dkVar4.ordinal()] = new fj2(j3, j4, b);
        }
        LinearLayout j5 = to9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131749624, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(8388627);
        int i3 = svb.G6;
        qwb.X(textView, i3, nvbVar);
        j5.addView(textView, n0f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        if (z2) {
            im5 im5Var = new im5(context, nvbVar);
            this.l1 = im5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(fg6.M0(2131743972, null));
            arrayList.add(fg6.M0(2131743971, null));
            im5Var.b(arrayList, new gg1(this, (byte) 2));
            j5.addView(im5Var, n0f.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.l1 = null;
        }
        LinearLayout y0 = b08.y0(context, nvbVar);
        j5.addView(y0, n0f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        gu2.s(textView2, 1, 15.0f);
        qwb.X(textView2, svb.L6, nvbVar);
        y0.addView(textView2, n0f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, n0f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.t1 = imageView;
        imageView.setImageResource(2131232783);
        frameLayout.addView(imageView, n0f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.u1 = imageView2;
        imageView2.setImageResource(2131231964);
        frameLayout.addView(imageView2, n0f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(ul.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i4 = svb.o6;
        editTextBoldCursor.setCursorColor(svb.w0(i4, nvbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(svb.w0(svb.H6, nvbVar));
        qwb.X(editTextBoldCursor, i3, nvbVar);
        frameLayout.addView(editTextBoldCursor, n0f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        ao aoVar = new ao(context, false, false, false);
        this.s1 = aoVar;
        int i5 = svb.y6;
        qwb.U(aoVar, i5, nvbVar);
        aoVar.setTextSize(ul.M(17.0f));
        aoVar.setGravity(5);
        frameLayout.addView(aoVar, n0f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 14.0f);
        j5.addView(textView3, n0f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = b08.y0(context, nvbVar);
        y02.setOrientation(0);
        y02.setGravity(16);
        j5.addView(y02, n0f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        xg4.u(16.0f, 2131749668, 1, textView4, null);
        qwb.X(textView4, i3, nvbVar);
        TextView m2 = er8.m(y02, textView4, n0f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.p1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(ul.M(4.0f));
        qwb.X(m2, i4, nvbVar);
        y02.addView(m2, n0f.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new qj3(this, (byte) 24));
        TextView textView5 = new TextView(context);
        this.q1 = textView5;
        textView5.setTextSize(1, 14.0f);
        qwb.X(textView5, i5, nvbVar);
        j5.addView(textView5, n0f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        g61 i6 = pvb.i(24, nvbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ck ckVar;
                final boolean z3;
                String a0;
                int i7;
                m05 m05Var;
                int i8;
                m05 m05Var2 = m05.this;
                if (m05Var2.r1.e0) {
                    int i9 = i;
                    if (qh7.s1(i9).x2()) {
                        i5.b(i9);
                        return;
                    }
                    x4b u = x4b.u(i9, m05Var2.w1.a);
                    if (u.e) {
                        ckVar = ck.m(u.m());
                    } else {
                        ckVar = null;
                    }
                    dk dkVar5 = dk.a;
                    dk dkVar6 = dk.b;
                    if (ckVar != null) {
                        long j6 = ckVar.b;
                        ck ckVar2 = m05Var2.w1;
                        if (j6 >= ckVar2.b) {
                            String str = m05Var2.j1;
                            long j7 = m05Var2.k1;
                            String d = ckVar2.d();
                            if (m05Var2.w1.a == dkVar6) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinearLayout linearLayout = new LinearLayout(m05Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(m05Var2.getContext());
                            textView6.setText(fg6.M0(2131749670, null));
                            int i10 = svb.j5;
                            xg4.w(textView6, i10, m05Var2.H0, 1, 20.0f);
                            linearLayout.addView(textView6, n0f.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(m05Var2.getContext());
                            qwb.X(textView7, i10, m05Var2.H0);
                            textView7.setTextSize(1, 16.0f);
                            if (m05Var2.w1.a == dkVar5) {
                                a0 = fg6.a0(null, null, 2131749621, d, ai3.s(j7), str);
                            } else {
                                a0 = fg6.a0(null, null, 2131749620, d, ai3.s(j7), str);
                            }
                            textView7.setText(ul.U2(a0));
                            linearLayout.addView(textView7, n0f.t(-1, -2, 48, 24, 4, 24, 4));
                            zqb zqbVar = new zqb(m05Var2.getContext(), m05Var2.H0);
                            final long M1 = qh7.s1(m05Var2.a).M1(j7);
                            final ck h3 = ck.h(M1, dkVar5);
                            zqbVar.g(fg6.M0(2131749642, null), c7b.b1(z3, fg6.a0(null, null, 2131749678, d), 0.8f, null), null, null);
                            int i11 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                            if (i11 > 0) {
                                i7 = 0;
                                zqbVar.g(fg6.M0(2131749643, null), c7b.b1(false, fg6.a0(null, null, 2131749678, h3.d()), 0.8f, null), null, null);
                            } else {
                                i7 = 0;
                            }
                            zqbVar.g(fg6.M0(2131749644, null), fg6.G(m05Var2.x1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                            linearLayout.addView(zqbVar, n0f.t(-1, -2, 48, 23, 16, 23, 4));
                            vea.B(m05Var2.a);
                            final long D = vea.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (i11 == 0) {
                                spannableStringBuilder.append((CharSequence) c7b.V0(fg6.a0(null, null, 2131749650, d), z3));
                                m05Var = m05Var2;
                                i8 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(fg6.V(null, null, 2131749649, c7b.V0(fg6.a0(null, null, 2131749648, d), true), c7b.T0(fg6.a0(null, null, 2131749648, h3.d()))));
                                m05Var = m05Var2;
                                i8 = 0;
                            } else {
                                m05Var = m05Var2;
                                i8 = 0;
                                spannableStringBuilder.append((CharSequence) c7b.T0(fg6.a0(null, null, 2131749650, ck.j(m05Var2.w1.b + h3.b, dkVar5).d())));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, m05Var.H0, m05Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final m05 m05Var3 = m05Var;
                            alertDialog$Builder.j(spannableStringBuilder, new td() {
                                @Override
                                public final void r(wd wdVar, int i12) {
                                    ck ckVar3;
                                    ck j8;
                                    long j9 = M1;
                                    int i13 = (j9 > 0L ? 1 : (j9 == 0L ? 0 : -1));
                                    m05 m05Var4 = m05.this;
                                    if (i13 > 0) {
                                        int i14 = m05Var4.a;
                                        dk dkVar7 = dk.a;
                                        x4b u2 = x4b.u(i14, dkVar7);
                                        if (u2.e) {
                                            ckVar3 = ck.m(u2.m());
                                        } else {
                                            ckVar3 = null;
                                        }
                                        if (z3) {
                                            j8 = ck.h(j9, dkVar7);
                                        } else {
                                            j8 = ck.j(m05Var4.w1.b + h3.b, dkVar7);
                                        }
                                        if (ckVar3 == null || ckVar3.b < j8.b) {
                                            new q6b(m05Var4.getContext(), m05Var4.H0, j8.a(), 14, null, null, m05Var4.k1).show();
                                            return;
                                        }
                                    }
                                    p11 j10 = wdVar.j(-1, true, true);
                                    j10.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = m05Var4.w1.q();
                                    tL_sendStarGiftOffer.peer = qh7.s1(m05Var4.a).j1(m05Var4.k1);
                                    tL_sendStarGiftOffer.duration = m05Var4.x1;
                                    tL_sendStarGiftOffer.slug = m05Var4.i1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (i13 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j9;
                                    }
                                    ConnectionsManager.getInstance(m05Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p(m05Var4, j10, wdVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.V0 = true;
                            wdVar.show();
                            return;
                        }
                    }
                    ck ckVar3 = m05Var2.w1;
                    dk dkVar7 = ckVar3.a;
                    Context context2 = context;
                    nvb nvbVar2 = nvbVar;
                    if (dkVar7 == dkVar5) {
                        new q6b(context2, nvbVar2, ckVar3.a(), 14, null, null, j).show();
                    } else if (dkVar7 == dkVar6) {
                        new jpb(context2, nvbVar2, ckVar3, null).show();
                    }
                }
            }
        });
        j5.addView(i6, n0f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j5;
        lf0 lf0Var = new lf0(i, nvbVar, context);
        this.h1 = lf0Var;
        b7f.a(lf0Var);
        lf0Var.setOnClickListener(new j05(this, context, nvbVar, (byte) 0));
        this.c.addView(lf0Var, n0f.d(-2, -2.0f, 49, 0.0f, (ul.m / ul.p) + 8.0f, 0.0f, 0.0f));
        z0(ck.j(0L, dkVar), false, true, false);
        A0(86400, false);
        editTextBoldCursor.addTextChangedListener(new l05(this));
    }

    public final void A0(int i, boolean z) {
        if (this.x1 != i) {
            this.x1 = i;
            String G = fg6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.p1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.o6, this.H0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override
    public final void show() {
        super.show();
        ul.f3(new sk4(this, (byte) 18), 50L);
    }

    public final void y0(boolean z) {
        boolean z2;
        if (this.y1 == 0 && this.w1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        g61 g61Var = this.r1;
        if (g61Var.e0 != z2) {
            g61Var.setEnabled(z2);
            g61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = g61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                er8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            g61Var.setAlpha(f);
        }
    }

    public final void z0(ck ckVar, boolean z, boolean z2, boolean z3) {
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
        ro2[] ro2VarArr;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        ck ckVar2 = ckVar;
        dk dkVar = dk.a;
        dk dkVar2 = dk.b;
        ck ckVar3 = this.w1;
        int i8 = this.y1;
        this.y1 = 0;
        if (ckVar2 != null) {
            this.w1 = ckVar2;
        } else {
            ckVar2 = ck.j(0L, ckVar3.a);
            this.w1 = ckVar2;
            this.y1 |= 1;
        }
        long j = ((ck) ((fj2[]) this.v1.b)[ckVar2.a.ordinal()].c).b;
        ck ckVar4 = this.w1;
        if (j < ckVar4.b) {
            this.y1 |= 4;
        }
        if (!ckVar4.l() && ((ck) ((fj2[]) this.v1.b)[this.w1.a.ordinal()].b).b > this.w1.b) {
            this.y1 |= 2;
        }
        if (!z2 && ckVar3.a == this.w1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && ckVar3.b == this.w1.b) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z2 && i8 == this.y1) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z4) {
            ImageView imageView = this.u1;
            bu9 bu9Var = this.v1;
            TextView textView = this.q1;
            EditTextBoldCursor editTextBoldCursor = this.n1;
            im5 im5Var = this.l1;
            boolean z9 = false;
            if (im5Var != null) {
                if (this.w1.a == dkVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                im5Var.a(i7, z3);
            }
            String s = ai3.s(this.k1);
            dk dkVar3 = this.w1.a;
            if (dkVar3 == dkVar) {
                to9.r(null, null, 2131749667, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ck) ((fj2[]) bu9Var.b)[this.w1.a.ordinal()].c).a()).length())});
            } else if (dkVar3 == dkVar2) {
                to9.r(null, null, 2131749666, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ck) ((fj2[]) bu9Var.b)[this.w1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.t1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.w1.a == dkVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.w1.a == dkVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.w1.a == dkVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.w1.a == dkVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.w1.a == dkVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.w1.a == dkVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.w1.a == dkVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.w1.a == dkVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            lf0 lf0Var = this.h1;
            r16 = z9;
            if (lf0Var != null) {
                dk dkVar4 = this.w1.a;
                r16 = z9;
                if (lf0Var.e != dkVar4) {
                    lf0Var.e = dkVar4;
                    lf0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.w1.a == dkVar) {
                i = 2131749637;
            } else {
                i = 2131749629;
            }
            this.m1.setText(fg6.M0(i, null));
            bu9 bu9Var2 = this.v1;
            String str = this.j1;
            TextView textView2 = this.o1;
            dk dkVar5 = this.w1.a;
            int i9 = this.y1;
            if ((i9 & 4) != 0) {
                if (dkVar5 == dkVar) {
                    i6 = 2131749635;
                } else {
                    i6 = 2131749627;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((ck) ((fj2[]) bu9Var2.b)[dkVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                to9.r(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (dkVar5 == dkVar) {
                    i3 = 2131749634;
                } else {
                    i3 = 2131749626;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((ck) ((fj2[]) bu9Var2.b)[dkVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                to9.r(null, null, i3, objArr2, textView2);
            } else {
                if (dkVar5 == dkVar) {
                    i2 = 2131749636;
                } else {
                    i2 = 2131749628;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                to9.r(null, null, i2, objArr3, textView2);
            }
            if ((this.y1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = svb.q7;
            } else {
                i4 = svb.y6;
            }
            qwb.X(textView2, i4, this.H0);
            EditTextBoldCursor editTextBoldCursor2 = this.n1;
            if (z7) {
                i5 = svb.q7;
            } else {
                i5 = svb.G6;
            }
            qwb.X(editTextBoldCursor2, i5, this.H0);
        }
        if (z4 || z5 || z6) {
            ck ckVar5 = this.w1;
            if (ckVar5.a == dkVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            g61 g61Var = this.r1;
            if (z8) {
                E = ckVar5.b();
            } else {
                E = fg6.E(ckVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = fg6.a0(null, null, 2131749671, objArr4);
            if (z8) {
                ro2VarArr = this.B1;
            } else {
                ro2VarArr = this.A1;
            }
            g61Var.i(c7b.t1(c7b.Z0(z8, a0, ro2VarArr), z8), z3, true);
            y0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            dk dkVar6 = this.w1.a;
            int i10 = this.a;
            if (dkVar6 == dkVar2) {
                d = qh7.s1(i10).n4.k.i;
            } else {
                d = qh7.s1(i10).n4.D3.i * 1.0E-5d;
            }
            gj0.h();
            sb.append(gj0.f("USD", 2, (long) (this.w1.c() * d * 100.0d), r16));
            this.s1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.w1.b();
            this.n1.setText(b);
            this.n1.setSelection(b.length());
        }
    }
}
