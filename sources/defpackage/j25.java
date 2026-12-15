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
public final class j25 extends vy0 {
    public static final int[] C1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final ip2[] A1;
    public final ip2[] B1;
    public final rf0 h1;
    public final TL_stars.TL_starGiftUnique i1;
    public final String j1;
    public final long k1;
    public final lo5 l1;
    public final TextView m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final TextView q1;
    public final o61 r1;
    public final jo s1;
    public final ImageView t1;
    public final ImageView u1;
    public final bw9 v1;
    public ik w1;
    public int x1;
    public int y1;
    public final d1b z1;

    public j25(final int i, final long j, d1b d1bVar, final cyb cybVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, cybVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        bw9 bw9Var = new bw9((byte) 4);
        vj2[] vj2VarArr = (vj2[]) bw9Var.b;
        this.v1 = bw9Var;
        this.A1 = new ip2[1];
        this.B1 = new ip2[1];
        this.a = i;
        this.k1 = j;
        this.i1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.j1 = g37.m(tL_starGiftUnique.num, ',', sb);
        this.z1 = d1bVar;
        this.y = true;
        this.O0 = true;
        int i2 = gyb.U6;
        p0(i2);
        I(i2);
        this.a0 = i2;
        g7b v = g7b.v(i, true);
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
        if (j > j2 && oj7.s1(i).Y1(j) == null && (X1 = oj7.s1(i).X1(Long.valueOf(j))) != null) {
            oj7.s1(i).f3(X1, 0, false, null);
        }
        gs gsVar = oj7.s1(i).n4;
        jk jkVar = jk.a;
        ik h = ik.h(tL_starGiftUnique.offer_min_stars, jkVar);
        boolean z2 = z;
        ik h2 = ik.h(Math.max(h.a() << 1, gsVar.p.f()), jkVar);
        jk jkVar2 = jk.b;
        ik j3 = ik.j(Math.max(h.e(jkVar2).o(2).b, gsVar.q.f()), jkVar2);
        ik j4 = ik.j(Math.max(j3.b << 1, gsVar.r.f()), jkVar2);
        jk jkVar3 = h.a;
        if (jkVar3 != h2.a) {
            b = 4;
        } else {
            b = 4;
            vj2VarArr[jkVar3.ordinal()] = new vj2(h, h2, (byte) 4);
        }
        jk jkVar4 = j3.a;
        if (jkVar4 == j4.a) {
            vj2VarArr[jkVar4.ordinal()] = new vj2(j3, j4, b);
        }
        LinearLayout i3 = ss9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131749601, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(8388627);
        int i4 = gyb.A6;
        izb.X(textView, i4, cybVar);
        i3.addView(textView, l3f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        if (z2) {
            lo5 lo5Var = new lo5(context, cybVar);
            this.l1 = lo5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ki6.M0(2131743933, null));
            arrayList.add(ki6.M0(2131743932, null));
            lo5Var.b(arrayList, new mg1(this, (byte) 2));
            i3.addView(lo5Var, l3f.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.l1 = null;
        }
        LinearLayout y0 = d28.y0(context, cybVar);
        i3.addView(y0, l3f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        zu2.r(textView2, 1, 15.0f);
        izb.X(textView2, gyb.F6, cybVar);
        y0.addView(textView2, l3f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, l3f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.t1 = imageView;
        imageView.setImageResource(2131232786);
        frameLayout.addView(imageView, l3f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.u1 = imageView2;
        imageView2.setImageResource(2131231966);
        frameLayout.addView(imageView2, l3f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(bm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i5 = gyb.i6;
        editTextBoldCursor.setCursorColor(gyb.u0(i5, cybVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(gyb.u0(gyb.B6, cybVar));
        izb.X(editTextBoldCursor, i4, cybVar);
        frameLayout.addView(editTextBoldCursor, l3f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.s1 = joVar;
        int i6 = gyb.s6;
        izb.U(joVar, i6, cybVar);
        joVar.setTextSize(bm.M(17.0f));
        joVar.setGravity(5);
        frameLayout.addView(joVar, l3f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 14.0f);
        i3.addView(textView3, l3f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = d28.y0(context, cybVar);
        y02.setOrientation(0);
        y02.setGravity(16);
        i3.addView(y02, l3f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        jo4.u(16.0f, 2131749645, 1, textView4, null);
        izb.X(textView4, i4, cybVar);
        TextView m2 = ft8.m(y02, textView4, l3f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.p1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(bm.M(4.0f));
        izb.X(m2, i5, cybVar);
        y02.addView(m2, l3f.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new vh3(this, (byte) 26));
        TextView textView5 = new TextView(context);
        this.q1 = textView5;
        textView5.setTextSize(1, 14.0f);
        izb.X(textView5, i6, cybVar);
        i3.addView(textView5, l3f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        o61 i7 = n4c.i(24, cybVar, context, true);
        this.r1 = i7;
        i7.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ik ikVar;
                final boolean z3;
                String a0;
                int i8;
                j25 j25Var;
                int i9;
                j25 j25Var2 = j25.this;
                if (j25Var2.r1.e0) {
                    int i10 = i;
                    if (oj7.s1(i10).x2()) {
                        i5.b(i10);
                        return;
                    }
                    g7b u = g7b.u(i10, j25Var2.w1.a);
                    if (u.e) {
                        ikVar = ik.m(u.m());
                    } else {
                        ikVar = null;
                    }
                    jk jkVar5 = jk.a;
                    jk jkVar6 = jk.b;
                    if (ikVar != null) {
                        long j5 = ikVar.b;
                        ik ikVar2 = j25Var2.w1;
                        if (j5 >= ikVar2.b) {
                            String str = j25Var2.j1;
                            long j6 = j25Var2.k1;
                            String d = ikVar2.d();
                            if (j25Var2.w1.a == jkVar6) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinearLayout linearLayout = new LinearLayout(j25Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(j25Var2.getContext());
                            textView6.setText(ki6.M0(2131749647, null));
                            int i11 = gyb.d5;
                            zu2.s(textView6, i11, j25Var2.H0, 1, 20.0f);
                            linearLayout.addView(textView6, l3f.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(j25Var2.getContext());
                            izb.X(textView7, i11, j25Var2.H0);
                            textView7.setTextSize(1, 16.0f);
                            if (j25Var2.w1.a == jkVar5) {
                                a0 = ki6.a0(null, null, 2131749598, d, si3.s(j6), str);
                            } else {
                                a0 = ki6.a0(null, null, 2131749597, d, si3.s(j6), str);
                            }
                            textView7.setText(bm.V2(a0));
                            linearLayout.addView(textView7, l3f.t(-1, -2, 48, 24, 4, 24, 4));
                            ptb ptbVar = new ptb(j25Var2.getContext(), j25Var2.H0);
                            final long M1 = oj7.s1(j25Var2.a).M1(j6);
                            final ik h3 = ik.h(M1, jkVar5);
                            ptbVar.g(ki6.M0(2131749619, null), m9b.c1(z3, ki6.a0(null, null, 2131749655, d), 0.8f, null), null, null);
                            int i12 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                            if (i12 > 0) {
                                i8 = 0;
                                ptbVar.g(ki6.M0(2131749620, null), m9b.c1(false, ki6.a0(null, null, 2131749655, h3.d()), 0.8f, null), null, null);
                            } else {
                                i8 = 0;
                            }
                            ptbVar.g(ki6.M0(2131749621, null), ki6.G(j25Var2.x1 / 3600, "GiftOfferHours", new Object[i8]), null, null);
                            linearLayout.addView(ptbVar, l3f.t(-1, -2, 48, 23, 16, 23, 4));
                            tga.B(j25Var2.a);
                            final long D = tga.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (i12 == 0) {
                                spannableStringBuilder.append((CharSequence) m9b.W0(ki6.a0(null, null, 2131749627, d), z3));
                                j25Var = j25Var2;
                                i9 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(ki6.V(null, null, 2131749626, m9b.W0(ki6.a0(null, null, 2131749625, d), true), m9b.U0(ki6.a0(null, null, 2131749625, h3.d()))));
                                j25Var = j25Var2;
                                i9 = 0;
                            } else {
                                j25Var = j25Var2;
                                i9 = 0;
                                spannableStringBuilder.append((CharSequence) m9b.U0(ki6.a0(null, null, 2131749627, ik.j(j25Var2.w1.b + h3.b, jkVar5).d())));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i9, j25Var.H0, j25Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final j25 j25Var3 = j25Var;
                            alertDialog$Builder.j(spannableStringBuilder, new vd() {
                                @Override
                                public final void o(de deVar, int i13) {
                                    ik ikVar3;
                                    ik j7;
                                    long j8 = M1;
                                    int i14 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                                    j25 j25Var4 = j25.this;
                                    if (i14 > 0) {
                                        int i15 = j25Var4.a;
                                        jk jkVar7 = jk.a;
                                        g7b u2 = g7b.u(i15, jkVar7);
                                        if (u2.e) {
                                            ikVar3 = ik.m(u2.m());
                                        } else {
                                            ikVar3 = null;
                                        }
                                        if (z3) {
                                            j7 = ik.h(j8, jkVar7);
                                        } else {
                                            j7 = ik.j(j25Var4.w1.b + h3.b, jkVar7);
                                        }
                                        if (ikVar3 == null || ikVar3.b < j7.b) {
                                            new b9b(j25Var4.getContext(), j25Var4.H0, j7.a(), 14, null, null, j25Var4.k1).show();
                                            return;
                                        }
                                    }
                                    u11 h4 = deVar.h(-1, true, true);
                                    h4.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = j25Var4.w1.q();
                                    tL_sendStarGiftOffer.peer = oj7.s1(j25Var4.a).j1(j25Var4.k1);
                                    tL_sendStarGiftOffer.duration = j25Var4.x1;
                                    tL_sendStarGiftOffer.slug = j25Var4.i1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (i14 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(j25Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p(j25Var4, h4, deVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                            de deVar = alertDialog$Builder.a;
                            deVar.V0 = true;
                            deVar.show();
                            return;
                        }
                    }
                    ik ikVar3 = j25Var2.w1;
                    jk jkVar7 = ikVar3.a;
                    Context context2 = context;
                    cyb cybVar2 = cybVar;
                    if (jkVar7 == jkVar5) {
                        new b9b(context2, cybVar2, ikVar3.a(), 14, null, null, j).show();
                    } else if (jkVar7 == jkVar6) {
                        new asb(context2, cybVar2, ikVar3, null).show();
                    }
                }
            }
        });
        i3.addView(i7, l3f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        rf0 rf0Var = new rf0(i, cybVar, context);
        this.h1 = rf0Var;
        v9f.a(rf0Var);
        rf0Var.setOnClickListener(new wx4(this, context, cybVar, (byte) 1));
        this.c.addView(rf0Var, l3f.d(-2, -2.0f, 49, 0.0f, (bm.m / bm.p) + 8.0f, 0.0f, 0.0f));
        z0(ik.j(0L, jkVar), false, true, false);
        A0(86400, false);
        editTextBoldCursor.addTextChangedListener(new i25(this));
    }

    public final void A0(int i, boolean z) {
        if (this.x1 != i) {
            this.x1 = i;
            String G = ki6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.p1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.i6, this.H0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override
    public final void show() {
        super.show();
        bm.g3(new ll4(this, (byte) 20), 50L);
    }

    public final void y0(boolean z) {
        boolean z2;
        if (this.y1 == 0 && this.w1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        o61 o61Var = this.r1;
        if (o61Var.e0 != z2) {
            o61Var.setEnabled(z2);
            o61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = o61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                ft8.t(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            o61Var.setAlpha(f);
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
        ip2[] ip2VarArr;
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
        long j = ((ik) ((vj2[]) this.v1.b)[ikVar2.a.ordinal()].c).b;
        ik ikVar4 = this.w1;
        if (j < ikVar4.b) {
            this.y1 |= 4;
        }
        if (!ikVar4.l() && ((ik) ((vj2[]) this.v1.b)[this.w1.a.ordinal()].b).b > this.w1.b) {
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
            bw9 bw9Var = this.v1;
            TextView textView = this.q1;
            EditTextBoldCursor editTextBoldCursor = this.n1;
            lo5 lo5Var = this.l1;
            boolean z9 = false;
            if (lo5Var != null) {
                if (this.w1.a == jkVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                lo5Var.a(i7, z3);
            }
            String s = si3.s(this.k1);
            jk jkVar3 = this.w1.a;
            if (jkVar3 == jkVar) {
                ss9.q(null, null, 2131749644, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ik) ((vj2[]) bw9Var.b)[this.w1.a.ordinal()].c).a()).length())});
            } else if (jkVar3 == jkVar2) {
                ss9.q(null, null, 2131749643, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ik) ((vj2[]) bw9Var.b)[this.w1.a.ordinal()].c).a()).length() + 3)});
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
            rf0 rf0Var = this.h1;
            r16 = z9;
            if (rf0Var != null) {
                jk jkVar4 = this.w1.a;
                r16 = z9;
                if (rf0Var.e != jkVar4) {
                    rf0Var.e = jkVar4;
                    rf0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.w1.a == jkVar) {
                i = 2131749614;
            } else {
                i = 2131749606;
            }
            this.m1.setText(ki6.M0(i, null));
            bw9 bw9Var2 = this.v1;
            String str = this.j1;
            TextView textView2 = this.o1;
            jk jkVar5 = this.w1.a;
            int i9 = this.y1;
            if ((i9 & 4) != 0) {
                if (jkVar5 == jkVar) {
                    i6 = 2131749612;
                } else {
                    i6 = 2131749604;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((ik) ((vj2[]) bw9Var2.b)[jkVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                ss9.q(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (jkVar5 == jkVar) {
                    i3 = 2131749611;
                } else {
                    i3 = 2131749603;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((ik) ((vj2[]) bw9Var2.b)[jkVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                ss9.q(null, null, i3, objArr2, textView2);
            } else {
                if (jkVar5 == jkVar) {
                    i2 = 2131749613;
                } else {
                    i2 = 2131749605;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                ss9.q(null, null, i2, objArr3, textView2);
            }
            if ((this.y1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = gyb.k7;
            } else {
                i4 = gyb.s6;
            }
            izb.X(textView2, i4, this.H0);
            EditTextBoldCursor editTextBoldCursor2 = this.n1;
            if (z7) {
                i5 = gyb.k7;
            } else {
                i5 = gyb.A6;
            }
            izb.X(editTextBoldCursor2, i5, this.H0);
        }
        if (z4 || z5 || z6) {
            ik ikVar5 = this.w1;
            if (ikVar5.a == jkVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            o61 o61Var = this.r1;
            if (z8) {
                E = ikVar5.b();
            } else {
                E = ki6.E(ikVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = ki6.a0(null, null, 2131749648, objArr4);
            if (z8) {
                ip2VarArr = this.B1;
            } else {
                ip2VarArr = this.A1;
            }
            o61Var.i(m9b.u1(m9b.a1(z8, a0, ip2VarArr), z8), z3, true);
            y0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            jk jkVar6 = this.w1.a;
            int i10 = this.a;
            if (jkVar6 == jkVar2) {
                d = oj7.s1(i10).n4.k.i;
            } else {
                d = oj7.s1(i10).n4.B3.i * 1.0E-5d;
            }
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (this.w1.c() * d * 100.0d), r16));
            this.s1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.w1.b();
            this.n1.setText(b);
            this.n1.setSelection(b.length());
        }
    }
}
