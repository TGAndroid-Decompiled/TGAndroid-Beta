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
public final class q15 extends vy0 {
    public static final int[] C1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final wo2[] A1;
    public final wo2[] B1;
    public final qf0 h1;
    public final TL_stars.TL_starGiftUnique i1;
    public final String j1;
    public final long k1;
    public final mn5 l1;
    public final TextView m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final TextView q1;
    public final l61 r1;
    public final io s1;
    public final ImageView t1;
    public final ImageView u1;
    public final xu9 v1;
    public ik w1;
    public int x1;
    public int y1;
    public final tza z1;

    public q15(final int i, final long j, tza tzaVar, final iwb iwbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, iwbVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        xu9 xu9Var = new xu9((byte) 4);
        jj2[] jj2VarArr = (jj2[]) xu9Var.b;
        this.v1 = xu9Var;
        this.A1 = new wo2[1];
        this.B1 = new wo2[1];
        this.a = i;
        this.k1 = j;
        this.i1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.j1 = j07.m(tL_starGiftUnique.num, ',', sb);
        this.z1 = tzaVar;
        this.y = true;
        this.O0 = true;
        int i2 = nwb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        s5b v = s5b.v(i, true);
        if (!v.b) {
            z = false;
            j2 = 0;
        } else {
            a.t();
            if (!o21.a()) {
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
        if (j > j2 && xi7.s1(i).Y1(j) == null && (X1 = xi7.s1(i).X1(Long.valueOf(j))) != null) {
            xi7.s1(i).f3(X1, 0, false, null);
        }
        fs fsVar = xi7.s1(i).n4;
        jk jkVar = jk.a;
        ik h = ik.h(tL_starGiftUnique.offer_min_stars, jkVar);
        boolean z2 = z;
        ik h2 = ik.h(Math.max(h.a() << 1, fsVar.p.f()), jkVar);
        jk jkVar2 = jk.b;
        ik j3 = ik.j(Math.max(h.e(jkVar2).o(2).b, fsVar.q.f()), jkVar2);
        ik j4 = ik.j(Math.max(j3.b << 1, fsVar.r.f()), jkVar2);
        jk jkVar3 = h.a;
        if (jkVar3 != h2.a) {
            b = 4;
        } else {
            b = 4;
            jj2VarArr[jkVar3.ordinal()] = new jj2(h, h2, (byte) 4);
        }
        jk jkVar4 = j3.a;
        if (jkVar4 == j4.a) {
            jj2VarArr[jkVar4.ordinal()] = new jj2(j3, j4, b);
        }
        LinearLayout j5 = op9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131749615, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(8388627);
        int i3 = nwb.G6;
        lxb.X(textView, i3, iwbVar);
        j5.addView(textView, k1f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        if (z2) {
            mn5 mn5Var = new mn5(context, iwbVar);
            this.l1 = mn5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(kh6.M0(2131743963, null));
            arrayList.add(kh6.M0(2131743962, null));
            mn5Var.b(arrayList, new kg1(this, (byte) 2));
            j5.addView(mn5Var, k1f.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.l1 = null;
        }
        LinearLayout y0 = g18.y0(context, iwbVar);
        j5.addView(y0, k1f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        lu2.s(textView2, 1, 15.0f);
        lxb.X(textView2, nwb.L6, iwbVar);
        y0.addView(textView2, k1f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, k1f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.t1 = imageView;
        imageView.setImageResource(2131232786);
        frameLayout.addView(imageView, k1f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.u1 = imageView2;
        imageView2.setImageResource(2131231966);
        frameLayout.addView(imageView2, k1f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(bm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i4 = nwb.o6;
        editTextBoldCursor.setCursorColor(nwb.w0(i4, iwbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(nwb.w0(nwb.H6, iwbVar));
        lxb.X(editTextBoldCursor, i3, iwbVar);
        frameLayout.addView(editTextBoldCursor, k1f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        io ioVar = new io(context, false, false, false);
        this.s1 = ioVar;
        int i5 = nwb.y6;
        lxb.U(ioVar, i5, iwbVar);
        ioVar.setTextSize(bm.M(17.0f));
        ioVar.setGravity(5);
        frameLayout.addView(ioVar, k1f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 14.0f);
        j5.addView(textView3, k1f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = g18.y0(context, iwbVar);
        y02.setOrientation(0);
        y02.setGravity(16);
        j5.addView(y02, k1f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        bh4.u(16.0f, 2131749659, 1, textView4, null);
        lxb.X(textView4, i3, iwbVar);
        TextView m2 = js8.m(y02, textView4, k1f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.p1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(bm.M(4.0f));
        lxb.X(m2, i4, iwbVar);
        y02.addView(m2, k1f.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new kh3(this, (byte) 26));
        TextView textView5 = new TextView(context);
        this.q1 = textView5;
        textView5.setTextSize(1, 14.0f);
        lxb.X(textView5, i5, iwbVar);
        j5.addView(textView5, k1f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        l61 i6 = kwb.i(24, iwbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ik ikVar;
                final boolean z3;
                String a0;
                int i7;
                q15 q15Var;
                int i8;
                q15 q15Var2 = q15.this;
                if (q15Var2.r1.e0) {
                    int i9 = i;
                    if (xi7.s1(i9).x2()) {
                        i5.b(i9);
                        return;
                    }
                    s5b u = s5b.u(i9, q15Var2.w1.a);
                    if (u.e) {
                        ikVar = ik.m(u.m());
                    } else {
                        ikVar = null;
                    }
                    jk jkVar5 = jk.a;
                    jk jkVar6 = jk.b;
                    if (ikVar != null) {
                        long j6 = ikVar.b;
                        ik ikVar2 = q15Var2.w1;
                        if (j6 >= ikVar2.b) {
                            String str = q15Var2.j1;
                            long j7 = q15Var2.k1;
                            String d = ikVar2.d();
                            if (q15Var2.w1.a == jkVar6) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinearLayout linearLayout = new LinearLayout(q15Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(q15Var2.getContext());
                            textView6.setText(kh6.M0(2131749661, null));
                            int i10 = nwb.j5;
                            bh4.w(textView6, i10, q15Var2.H0, 1, 20.0f);
                            linearLayout.addView(textView6, k1f.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(q15Var2.getContext());
                            lxb.X(textView7, i10, q15Var2.H0);
                            textView7.setTextSize(1, 16.0f);
                            if (q15Var2.w1.a == jkVar5) {
                                a0 = kh6.a0(null, null, 2131749612, d, gi3.s(j7), str);
                            } else {
                                a0 = kh6.a0(null, null, 2131749611, d, gi3.s(j7), str);
                            }
                            textView7.setText(bm.V2(a0));
                            linearLayout.addView(textView7, k1f.t(-1, -2, 48, 24, 4, 24, 4));
                            urb urbVar = new urb(q15Var2.getContext(), q15Var2.H0);
                            final long M1 = xi7.s1(q15Var2.a).M1(j7);
                            final ik h3 = ik.h(M1, jkVar5);
                            urbVar.g(kh6.M0(2131749633, null), y7b.b1(z3, kh6.a0(null, null, 2131749669, d), 0.8f, null), null, null);
                            int i11 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                            if (i11 > 0) {
                                i7 = 0;
                                urbVar.g(kh6.M0(2131749634, null), y7b.b1(false, kh6.a0(null, null, 2131749669, h3.d()), 0.8f, null), null, null);
                            } else {
                                i7 = 0;
                            }
                            urbVar.g(kh6.M0(2131749635, null), kh6.G(q15Var2.x1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                            linearLayout.addView(urbVar, k1f.t(-1, -2, 48, 23, 16, 23, 4));
                            qfa.B(q15Var2.a);
                            final long D = qfa.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (i11 == 0) {
                                spannableStringBuilder.append((CharSequence) y7b.V0(kh6.a0(null, null, 2131749641, d), z3));
                                q15Var = q15Var2;
                                i8 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(kh6.V(null, null, 2131749640, y7b.V0(kh6.a0(null, null, 2131749639, d), true), y7b.T0(kh6.a0(null, null, 2131749639, h3.d()))));
                                q15Var = q15Var2;
                                i8 = 0;
                            } else {
                                q15Var = q15Var2;
                                i8 = 0;
                                spannableStringBuilder.append((CharSequence) y7b.T0(kh6.a0(null, null, 2131749641, ik.j(q15Var2.w1.b + h3.b, jkVar5).d())));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, q15Var.H0, q15Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final q15 q15Var3 = q15Var;
                            alertDialog$Builder.j(spannableStringBuilder, new vd() {
                                @Override
                                public final void m(de deVar, int i12) {
                                    ik ikVar3;
                                    ik j8;
                                    long j9 = M1;
                                    int i13 = (j9 > 0L ? 1 : (j9 == 0L ? 0 : -1));
                                    q15 q15Var4 = q15.this;
                                    if (i13 > 0) {
                                        int i14 = q15Var4.a;
                                        jk jkVar7 = jk.a;
                                        s5b u2 = s5b.u(i14, jkVar7);
                                        if (u2.e) {
                                            ikVar3 = ik.m(u2.m());
                                        } else {
                                            ikVar3 = null;
                                        }
                                        if (z3) {
                                            j8 = ik.h(j9, jkVar7);
                                        } else {
                                            j8 = ik.j(q15Var4.w1.b + h3.b, jkVar7);
                                        }
                                        if (ikVar3 == null || ikVar3.b < j8.b) {
                                            new m7b(q15Var4.getContext(), q15Var4.H0, j8.a(), 14, null, null, q15Var4.k1).show();
                                            return;
                                        }
                                    }
                                    u11 h4 = deVar.h(-1, true, true);
                                    h4.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = q15Var4.w1.q();
                                    tL_sendStarGiftOffer.peer = xi7.s1(q15Var4.a).j1(q15Var4.k1);
                                    tL_sendStarGiftOffer.duration = q15Var4.x1;
                                    tL_sendStarGiftOffer.slug = q15Var4.i1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (i13 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j9;
                                    }
                                    ConnectionsManager.getInstance(q15Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p(q15Var4, h4, deVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            de deVar = alertDialog$Builder.a;
                            deVar.V0 = true;
                            deVar.show();
                            return;
                        }
                    }
                    ik ikVar3 = q15Var2.w1;
                    jk jkVar7 = ikVar3.a;
                    Context context2 = context;
                    iwb iwbVar2 = iwbVar;
                    if (jkVar7 == jkVar5) {
                        new m7b(context2, iwbVar2, ikVar3.a(), 14, null, null, j).show();
                    } else if (jkVar7 == jkVar6) {
                        new fqb(context2, iwbVar2, ikVar3, null).show();
                    }
                }
            }
        });
        j5.addView(i6, k1f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j5;
        qf0 qf0Var = new qf0(i, iwbVar, context);
        this.h1 = qf0Var;
        w7f.a(qf0Var);
        qf0Var.setOnClickListener(new n15(this, context, iwbVar, (byte) 0));
        this.c.addView(qf0Var, k1f.d(-2, -2.0f, 49, 0.0f, (bm.m / bm.p) + 8.0f, 0.0f, 0.0f));
        z0(ik.j(0L, jkVar), false, true, false);
        A0(86400, false);
        editTextBoldCursor.addTextChangedListener(new p15(this));
    }

    public final void A0(int i, boolean z) {
        if (this.x1 != i) {
            this.x1 = i;
            String G = kh6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.p1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.o6, this.H0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override
    public final void show() {
        super.show();
        bm.g3(new ok4(this, (byte) 22), 50L);
    }

    public final void y0(boolean z) {
        boolean z2;
        if (this.y1 == 0 && this.w1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        l61 l61Var = this.r1;
        if (l61Var.e0 != z2) {
            l61Var.setEnabled(z2);
            l61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = l61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                js8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            l61Var.setAlpha(f);
        }
    }

    public final void z0(ik ikVar, boolean z, boolean z2, boolean z3) {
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
        wo2[] wo2VarArr;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        ik ikVar2 = ikVar;
        jk jkVar = jk.a;
        jk jkVar2 = jk.b;
        ik ikVar3 = this.w1;
        int i8 = this.y1;
        this.y1 = 0;
        if (ikVar2 != null) {
            this.w1 = ikVar2;
        } else {
            ikVar2 = ik.j(0L, ikVar3.a);
            this.w1 = ikVar2;
            this.y1 |= 1;
        }
        long j = ((ik) ((jj2[]) this.v1.b)[ikVar2.a.ordinal()].c).b;
        ik ikVar4 = this.w1;
        if (j < ikVar4.b) {
            this.y1 |= 4;
        }
        if (!ikVar4.l() && ((ik) ((jj2[]) this.v1.b)[this.w1.a.ordinal()].b).b > this.w1.b) {
            this.y1 |= 2;
        }
        if (!z2 && ikVar3.a == this.w1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && ikVar3.b == this.w1.b) {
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
            xu9 xu9Var = this.v1;
            TextView textView = this.q1;
            EditTextBoldCursor editTextBoldCursor = this.n1;
            mn5 mn5Var = this.l1;
            boolean z9 = false;
            if (mn5Var != null) {
                if (this.w1.a == jkVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                mn5Var.a(i7, z3);
            }
            String s = gi3.s(this.k1);
            jk jkVar3 = this.w1.a;
            if (jkVar3 == jkVar) {
                op9.r(null, null, 2131749658, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ik) ((jj2[]) xu9Var.b)[this.w1.a.ordinal()].c).a()).length())});
            } else if (jkVar3 == jkVar2) {
                op9.r(null, null, 2131749657, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ik) ((jj2[]) xu9Var.b)[this.w1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.t1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.w1.a == jkVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.w1.a == jkVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.w1.a == jkVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.w1.a == jkVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.w1.a == jkVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.w1.a == jkVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.w1.a == jkVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.w1.a == jkVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            qf0 qf0Var = this.h1;
            r16 = z9;
            if (qf0Var != null) {
                jk jkVar4 = this.w1.a;
                r16 = z9;
                if (qf0Var.e != jkVar4) {
                    qf0Var.e = jkVar4;
                    qf0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.w1.a == jkVar) {
                i = 2131749628;
            } else {
                i = 2131749620;
            }
            this.m1.setText(kh6.M0(i, null));
            xu9 xu9Var2 = this.v1;
            String str = this.j1;
            TextView textView2 = this.o1;
            jk jkVar5 = this.w1.a;
            int i9 = this.y1;
            if ((i9 & 4) != 0) {
                if (jkVar5 == jkVar) {
                    i6 = 2131749626;
                } else {
                    i6 = 2131749618;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((ik) ((jj2[]) xu9Var2.b)[jkVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                op9.r(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (jkVar5 == jkVar) {
                    i3 = 2131749625;
                } else {
                    i3 = 2131749617;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((ik) ((jj2[]) xu9Var2.b)[jkVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                op9.r(null, null, i3, objArr2, textView2);
            } else {
                if (jkVar5 == jkVar) {
                    i2 = 2131749627;
                } else {
                    i2 = 2131749619;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                op9.r(null, null, i2, objArr3, textView2);
            }
            if ((this.y1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = nwb.q7;
            } else {
                i4 = nwb.y6;
            }
            lxb.X(textView2, i4, this.H0);
            EditTextBoldCursor editTextBoldCursor2 = this.n1;
            if (z7) {
                i5 = nwb.q7;
            } else {
                i5 = nwb.G6;
            }
            lxb.X(editTextBoldCursor2, i5, this.H0);
        }
        if (z4 || z5 || z6) {
            ik ikVar5 = this.w1;
            if (ikVar5.a == jkVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            l61 l61Var = this.r1;
            if (z8) {
                E = ikVar5.b();
            } else {
                E = kh6.E(ikVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = kh6.a0(null, null, 2131749662, objArr4);
            if (z8) {
                wo2VarArr = this.B1;
            } else {
                wo2VarArr = this.A1;
            }
            l61Var.i(y7b.t1(y7b.Z0(z8, a0, wo2VarArr), z8), z3, true);
            y0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            jk jkVar6 = this.w1.a;
            int i10 = this.a;
            if (jkVar6 == jkVar2) {
                d = xi7.s1(i10).n4.k.i;
            } else {
                d = xi7.s1(i10).n4.D3.i * 1.0E-5d;
            }
            lj0.h();
            sb.append(lj0.f("USD", 2, (long) (this.w1.c() * d * 100.0d), r16));
            this.s1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.w1.b();
            this.n1.setText(b);
            this.n1.setSelection(b.length());
        }
    }
}
