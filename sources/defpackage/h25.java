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
public final class h25 extends vy0 {
    public static final int[] C1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final ip2[] A1;
    public final ip2[] B1;
    public final rf0 h1;
    public final TL_stars.TL_starGiftUnique i1;
    public final String j1;
    public final long k1;
    public final jo5 l1;
    public final TextView m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final TextView q1;
    public final o61 r1;
    public final jo s1;
    public final ImageView t1;
    public final ImageView u1;
    public final zv9 v1;
    public ik w1;
    public int x1;
    public int y1;
    public final b1b z1;

    public h25(final int i, final long j, b1b b1bVar, final ayb aybVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, aybVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        zv9 zv9Var = new zv9((byte) 4);
        vj2[] vj2VarArr = (vj2[]) zv9Var.b;
        this.v1 = zv9Var;
        this.A1 = new ip2[1];
        this.B1 = new ip2[1];
        this.a = i;
        this.k1 = j;
        this.i1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.j1 = e37.m(tL_starGiftUnique.num, ',', sb);
        this.z1 = b1bVar;
        this.y = true;
        this.O0 = true;
        int i2 = eyb.U6;
        p0(i2);
        I(i2);
        this.a0 = i2;
        e7b v = e7b.v(i, true);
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
        if (j > j2 && mj7.s1(i).Y1(j) == null && (X1 = mj7.s1(i).X1(Long.valueOf(j))) != null) {
            mj7.s1(i).f3(X1, 0, false, null);
        }
        gs gsVar = mj7.s1(i).n4;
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
        LinearLayout i3 = qs9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setText(ii6.M0(2131749601, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(8388627);
        int i4 = eyb.A6;
        gzb.X(textView, i4, aybVar);
        i3.addView(textView, j3f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        if (z2) {
            jo5 jo5Var = new jo5(context, aybVar);
            this.l1 = jo5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ii6.M0(2131743933, null));
            arrayList.add(ii6.M0(2131743932, null));
            jo5Var.b(arrayList, new mg1(this, (byte) 2));
            i3.addView(jo5Var, j3f.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.l1 = null;
        }
        LinearLayout y0 = b28.y0(context, aybVar);
        i3.addView(y0, j3f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        zu2.r(textView2, 1, 15.0f);
        gzb.X(textView2, eyb.F6, aybVar);
        y0.addView(textView2, j3f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, j3f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.t1 = imageView;
        imageView.setImageResource(2131232786);
        frameLayout.addView(imageView, j3f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.u1 = imageView2;
        imageView2.setImageResource(2131231966);
        frameLayout.addView(imageView2, j3f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(bm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i5 = eyb.i6;
        editTextBoldCursor.setCursorColor(eyb.u0(i5, aybVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(eyb.u0(eyb.B6, aybVar));
        gzb.X(editTextBoldCursor, i4, aybVar);
        frameLayout.addView(editTextBoldCursor, j3f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.s1 = joVar;
        int i6 = eyb.s6;
        gzb.U(joVar, i6, aybVar);
        joVar.setTextSize(bm.M(17.0f));
        joVar.setGravity(5);
        frameLayout.addView(joVar, j3f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 14.0f);
        i3.addView(textView3, j3f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = b28.y0(context, aybVar);
        y02.setOrientation(0);
        y02.setGravity(16);
        i3.addView(y02, j3f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        jo4.u(16.0f, 2131749645, 1, textView4, null);
        gzb.X(textView4, i4, aybVar);
        TextView m2 = dt8.m(y02, textView4, j3f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.p1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(bm.M(4.0f));
        gzb.X(m2, i5, aybVar);
        y02.addView(m2, j3f.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new vh3(this, (byte) 26));
        TextView textView5 = new TextView(context);
        this.q1 = textView5;
        textView5.setTextSize(1, 14.0f);
        gzb.X(textView5, i6, aybVar);
        i3.addView(textView5, j3f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        o61 i7 = l4c.i(24, aybVar, context, true);
        this.r1 = i7;
        i7.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ik ikVar;
                final boolean z3;
                String a0;
                int i8;
                h25 h25Var;
                int i9;
                h25 h25Var2 = h25.this;
                if (h25Var2.r1.e0) {
                    int i10 = i;
                    if (mj7.s1(i10).x2()) {
                        i5.b(i10);
                        return;
                    }
                    e7b u = e7b.u(i10, h25Var2.w1.a);
                    if (u.e) {
                        ikVar = ik.m(u.m());
                    } else {
                        ikVar = null;
                    }
                    jk jkVar5 = jk.a;
                    jk jkVar6 = jk.b;
                    if (ikVar != null) {
                        long j5 = ikVar.b;
                        ik ikVar2 = h25Var2.w1;
                        if (j5 >= ikVar2.b) {
                            String str = h25Var2.j1;
                            long j6 = h25Var2.k1;
                            String d = ikVar2.d();
                            if (h25Var2.w1.a == jkVar6) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinearLayout linearLayout = new LinearLayout(h25Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(h25Var2.getContext());
                            textView6.setText(ii6.M0(2131749647, null));
                            int i11 = eyb.d5;
                            zu2.s(textView6, i11, h25Var2.H0, 1, 20.0f);
                            linearLayout.addView(textView6, j3f.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(h25Var2.getContext());
                            gzb.X(textView7, i11, h25Var2.H0);
                            textView7.setTextSize(1, 16.0f);
                            if (h25Var2.w1.a == jkVar5) {
                                a0 = ii6.a0(null, null, 2131749598, d, si3.s(j6), str);
                            } else {
                                a0 = ii6.a0(null, null, 2131749597, d, si3.s(j6), str);
                            }
                            textView7.setText(bm.V2(a0));
                            linearLayout.addView(textView7, j3f.t(-1, -2, 48, 24, 4, 24, 4));
                            mtb mtbVar = new mtb(h25Var2.getContext(), h25Var2.H0);
                            final long M1 = mj7.s1(h25Var2.a).M1(j6);
                            final ik h3 = ik.h(M1, jkVar5);
                            mtbVar.g(ii6.M0(2131749619, null), k9b.c1(z3, ii6.a0(null, null, 2131749655, d), 0.8f, null), null, null);
                            int i12 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                            if (i12 > 0) {
                                i8 = 0;
                                mtbVar.g(ii6.M0(2131749620, null), k9b.c1(false, ii6.a0(null, null, 2131749655, h3.d()), 0.8f, null), null, null);
                            } else {
                                i8 = 0;
                            }
                            mtbVar.g(ii6.M0(2131749621, null), ii6.G(h25Var2.x1 / 3600, "GiftOfferHours", new Object[i8]), null, null);
                            linearLayout.addView(mtbVar, j3f.t(-1, -2, 48, 23, 16, 23, 4));
                            rga.B(h25Var2.a);
                            final long D = rga.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (i12 == 0) {
                                spannableStringBuilder.append((CharSequence) k9b.W0(ii6.a0(null, null, 2131749627, d), z3));
                                h25Var = h25Var2;
                                i9 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(ii6.V(null, null, 2131749626, k9b.W0(ii6.a0(null, null, 2131749625, d), true), k9b.U0(ii6.a0(null, null, 2131749625, h3.d()))));
                                h25Var = h25Var2;
                                i9 = 0;
                            } else {
                                h25Var = h25Var2;
                                i9 = 0;
                                spannableStringBuilder.append((CharSequence) k9b.U0(ii6.a0(null, null, 2131749627, ik.j(h25Var2.w1.b + h3.b, jkVar5).d())));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i9, h25Var.H0, h25Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final h25 h25Var3 = h25Var;
                            alertDialog$Builder.j(spannableStringBuilder, new vd() {
                                @Override
                                public final void o(de deVar, int i13) {
                                    ik ikVar3;
                                    ik j7;
                                    long j8 = M1;
                                    int i14 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                                    h25 h25Var4 = h25.this;
                                    if (i14 > 0) {
                                        int i15 = h25Var4.a;
                                        jk jkVar7 = jk.a;
                                        e7b u2 = e7b.u(i15, jkVar7);
                                        if (u2.e) {
                                            ikVar3 = ik.m(u2.m());
                                        } else {
                                            ikVar3 = null;
                                        }
                                        if (z3) {
                                            j7 = ik.h(j8, jkVar7);
                                        } else {
                                            j7 = ik.j(h25Var4.w1.b + h3.b, jkVar7);
                                        }
                                        if (ikVar3 == null || ikVar3.b < j7.b) {
                                            new z8b(h25Var4.getContext(), h25Var4.H0, j7.a(), 14, null, null, h25Var4.k1).show();
                                            return;
                                        }
                                    }
                                    u11 h4 = deVar.h(-1, true, true);
                                    h4.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = h25Var4.w1.q();
                                    tL_sendStarGiftOffer.peer = mj7.s1(h25Var4.a).j1(h25Var4.k1);
                                    tL_sendStarGiftOffer.duration = h25Var4.x1;
                                    tL_sendStarGiftOffer.slug = h25Var4.i1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (i14 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(h25Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p(h25Var4, h4, deVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                            de deVar = alertDialog$Builder.a;
                            deVar.V0 = true;
                            deVar.show();
                            return;
                        }
                    }
                    ik ikVar3 = h25Var2.w1;
                    jk jkVar7 = ikVar3.a;
                    Context context2 = context;
                    ayb aybVar2 = aybVar;
                    if (jkVar7 == jkVar5) {
                        new z8b(context2, aybVar2, ikVar3.a(), 14, null, null, j).show();
                    } else if (jkVar7 == jkVar6) {
                        new xrb(context2, aybVar2, ikVar3, null).show();
                    }
                }
            }
        });
        i3.addView(i7, j3f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        rf0 rf0Var = new rf0(i, aybVar, context);
        this.h1 = rf0Var;
        t9f.a(rf0Var);
        rf0Var.setOnClickListener(new ux4(this, context, aybVar, (byte) 1));
        this.c.addView(rf0Var, j3f.d(-2, -2.0f, 49, 0.0f, (bm.m / bm.p) + 8.0f, 0.0f, 0.0f));
        z0(ik.j(0L, jkVar), false, true, false);
        A0(86400, false);
        editTextBoldCursor.addTextChangedListener(new g25(this));
    }

    public final void A0(int i, boolean z) {
        if (this.x1 != i) {
            this.x1 = i;
            String G = ii6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.p1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(eyb.u0(eyb.i6, this.H0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override
    public final void show() {
        super.show();
        bm.g3(new ll4(this, (byte) 19), 50L);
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
                dt8.t(animate, f, 180L);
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
            zv9 zv9Var = this.v1;
            TextView textView = this.q1;
            EditTextBoldCursor editTextBoldCursor = this.n1;
            jo5 jo5Var = this.l1;
            boolean z9 = false;
            if (jo5Var != null) {
                if (this.w1.a == jkVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                jo5Var.a(i7, z3);
            }
            String s = si3.s(this.k1);
            jk jkVar3 = this.w1.a;
            if (jkVar3 == jkVar) {
                qs9.q(null, null, 2131749644, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ik) ((vj2[]) zv9Var.b)[this.w1.a.ordinal()].c).a()).length())});
            } else if (jkVar3 == jkVar2) {
                qs9.q(null, null, 2131749643, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((ik) ((vj2[]) zv9Var.b)[this.w1.a.ordinal()].c).a()).length() + 3)});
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
            this.m1.setText(ii6.M0(i, null));
            zv9 zv9Var2 = this.v1;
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
                objArr[r16] = ((ik) ((vj2[]) zv9Var2.b)[jkVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                qs9.q(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (jkVar5 == jkVar) {
                    i3 = 2131749611;
                } else {
                    i3 = 2131749603;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((ik) ((vj2[]) zv9Var2.b)[jkVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                qs9.q(null, null, i3, objArr2, textView2);
            } else {
                if (jkVar5 == jkVar) {
                    i2 = 2131749613;
                } else {
                    i2 = 2131749605;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                qs9.q(null, null, i2, objArr3, textView2);
            }
            if ((this.y1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = eyb.k7;
            } else {
                i4 = eyb.s6;
            }
            gzb.X(textView2, i4, this.H0);
            EditTextBoldCursor editTextBoldCursor2 = this.n1;
            if (z7) {
                i5 = eyb.k7;
            } else {
                i5 = eyb.A6;
            }
            gzb.X(editTextBoldCursor2, i5, this.H0);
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
                E = ii6.E(ikVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = ii6.a0(null, null, 2131749648, objArr4);
            if (z8) {
                ip2VarArr = this.B1;
            } else {
                ip2VarArr = this.A1;
            }
            o61Var.i(k9b.u1(k9b.a1(z8, a0, ip2VarArr), z8), z3, true);
            y0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            jk jkVar6 = this.w1.a;
            int i10 = this.a;
            if (jkVar6 == jkVar2) {
                d = mj7.s1(i10).n4.k.i;
            } else {
                d = mj7.s1(i10).n4.B3.i * 1.0E-5d;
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
