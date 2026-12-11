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
    public final ln5 l1;
    public final TextView m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final TextView q1;
    public final l61 r1;
    public final io s1;
    public final ImageView t1;
    public final ImageView u1;
    public final ou9 v1;
    public hk w1;
    public int x1;
    public int y1;
    public final nza z1;

    public q15(final int i, final long j, nza nzaVar, final ewb ewbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, ewbVar, context, true);
        long j2;
        boolean z;
        TLRPC.User X1;
        ou9 ou9Var = new ou9((byte) 5);
        jj2[] jj2VarArr = (jj2[]) ou9Var.b;
        this.v1 = ou9Var;
        this.A1 = new wo2[1];
        this.B1 = new wo2[1];
        this.a = i;
        this.k1 = j;
        this.i1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.j1 = xz6.m(tL_starGiftUnique.num, ',', sb);
        this.z1 = nzaVar;
        this.y = true;
        this.O0 = true;
        int i2 = jwb.a7;
        p0(i2);
        H(i2);
        this.a0 = i2;
        o5b v = o5b.v(i, true);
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
        if (j > j2 && li7.s1(i).Y1(j) == null && (X1 = li7.s1(i).X1(Long.valueOf(j))) != null) {
            li7.s1(i).f3(X1, 0, false, null);
        }
        fs fsVar = li7.s1(i).n4;
        long j3 = tL_starGiftUnique.offer_min_stars;
        ik ikVar = ik.a;
        hk h = hk.h(j3, ikVar);
        boolean z2 = z;
        hk h2 = hk.h(Math.max(h.a() << 1, fsVar.p.f()), ikVar);
        ik ikVar2 = ik.b;
        hk j4 = hk.j(Math.max(h.e(ikVar2).o(2).b, fsVar.q.f()), ikVar2);
        hk j5 = hk.j(Math.max(j4.b << 1, fsVar.r.f()), ikVar2);
        ik ikVar3 = h.a;
        if (ikVar3 == h2.a) {
            jj2VarArr[ikVar3.ordinal()] = new jj2(h, h2, (byte) 4);
        }
        ik ikVar4 = j4.a;
        if (ikVar4 == j5.a) {
            jj2VarArr[ikVar4.ordinal()] = new jj2(j4, j5, (byte) 4);
        }
        LinearLayout j6 = gp9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131749610, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        textView.setGravity(8388627);
        int i3 = jwb.G6;
        hxb.X(textView, i3, ewbVar);
        j6.addView(textView, b1f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        if (z2) {
            ln5 ln5Var = new ln5(context, ewbVar);
            this.l1 = ln5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(jh6.M0(2131743949, null));
            arrayList.add(jh6.M0(2131743948, null));
            ln5Var.b(arrayList, new ig1(this, (byte) 2));
            j6.addView(ln5Var, b1f.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.l1 = null;
        }
        LinearLayout y0 = v08.y0(context, ewbVar);
        j6.addView(y0, b1f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        ku2.s(textView2, 1, 15.0f);
        hxb.X(textView2, jwb.L6, ewbVar);
        y0.addView(textView2, b1f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, b1f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.t1 = imageView;
        imageView.setImageResource(2131232786);
        frameLayout.addView(imageView, b1f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.u1 = imageView2;
        imageView2.setImageResource(2131231966);
        frameLayout.addView(imageView2, b1f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(am.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i4 = jwb.o6;
        editTextBoldCursor.setCursorColor(jwb.w0(i4, ewbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(jwb.w0(jwb.H6, ewbVar));
        hxb.X(editTextBoldCursor, i3, ewbVar);
        frameLayout.addView(editTextBoldCursor, b1f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        io ioVar = new io(context, false, false, false);
        this.s1 = ioVar;
        int i5 = jwb.y6;
        hxb.U(ioVar, i5, ewbVar);
        ioVar.setTextSize(am.M(17.0f));
        ioVar.setGravity(5);
        frameLayout.addView(ioVar, b1f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 14.0f);
        j6.addView(textView3, b1f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = v08.y0(context, ewbVar);
        y02.setOrientation(0);
        y02.setGravity(16);
        j6.addView(y02, b1f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        ah4.u(16.0f, 2131749654, 1, textView4, null);
        hxb.X(textView4, i3, ewbVar);
        TextView m2 = zr8.m(y02, textView4, b1f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.p1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(am.M(4.0f));
        hxb.X(m2, i4, ewbVar);
        y02.addView(m2, b1f.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new jh3(this, (byte) 26));
        TextView textView5 = new TextView(context);
        this.q1 = textView5;
        textView5.setTextSize(1, 14.0f);
        hxb.X(textView5, i5, ewbVar);
        j6.addView(textView5, b1f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        l61 i6 = gwb.i(24, ewbVar, context, true);
        this.r1 = i6;
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                hk hkVar;
                final boolean z3;
                String a0;
                int i7;
                q15 q15Var;
                int i8;
                q15 q15Var2 = q15.this;
                if (q15Var2.r1.e0) {
                    int i9 = i;
                    if (li7.s1(i9).x2()) {
                        i5.b(i9);
                        return;
                    }
                    o5b u = o5b.u(i9, q15Var2.w1.a);
                    if (u.e) {
                        hkVar = hk.m(u.m());
                    } else {
                        hkVar = null;
                    }
                    ik ikVar5 = ik.a;
                    ik ikVar6 = ik.b;
                    if (hkVar != null) {
                        long j7 = hkVar.b;
                        hk hkVar2 = q15Var2.w1;
                        if (j7 >= hkVar2.b) {
                            String str = q15Var2.j1;
                            long j8 = q15Var2.k1;
                            String d = hkVar2.d();
                            if (q15Var2.w1.a == ikVar6) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinearLayout linearLayout = new LinearLayout(q15Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(q15Var2.getContext());
                            textView6.setText(jh6.M0(2131749656, null));
                            int i10 = jwb.j5;
                            ah4.w(textView6, i10, q15Var2.H0, 1, 20.0f);
                            linearLayout.addView(textView6, b1f.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(q15Var2.getContext());
                            hxb.X(textView7, i10, q15Var2.H0);
                            textView7.setTextSize(1, 16.0f);
                            if (q15Var2.w1.a == ikVar5) {
                                a0 = jh6.a0(null, null, 2131749607, d, fi3.s(j8), str);
                            } else {
                                a0 = jh6.a0(null, null, 2131749606, d, fi3.s(j8), str);
                            }
                            textView7.setText(am.V2(a0));
                            linearLayout.addView(textView7, b1f.t(-1, -2, 48, 24, 4, 24, 4));
                            qrb qrbVar = new qrb(q15Var2.getContext(), q15Var2.H0);
                            final long M1 = li7.s1(q15Var2.a).M1(j8);
                            final hk h3 = hk.h(M1, ikVar5);
                            qrbVar.g(jh6.M0(2131749628, null), t7b.c1(z3, jh6.a0(null, null, 2131749664, d), 0.8f, null), null, null);
                            int i11 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                            if (i11 > 0) {
                                i7 = 0;
                                qrbVar.g(jh6.M0(2131749629, null), t7b.c1(false, jh6.a0(null, null, 2131749664, h3.d()), 0.8f, null), null, null);
                            } else {
                                i7 = 0;
                            }
                            qrbVar.g(jh6.M0(2131749630, null), jh6.G(q15Var2.x1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                            linearLayout.addView(qrbVar, b1f.t(-1, -2, 48, 23, 16, 23, 4));
                            ifa.B(q15Var2.a);
                            final long D = ifa.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (i11 == 0) {
                                spannableStringBuilder.append((CharSequence) t7b.W0(jh6.a0(null, null, 2131749636, d), z3));
                                q15Var = q15Var2;
                                i8 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(jh6.V(null, null, 2131749635, t7b.W0(jh6.a0(null, null, 2131749634, d), true), t7b.U0(jh6.a0(null, null, 2131749634, h3.d()))));
                                q15Var = q15Var2;
                                i8 = 0;
                            } else {
                                q15Var = q15Var2;
                                i8 = 0;
                                spannableStringBuilder.append((CharSequence) t7b.U0(jh6.a0(null, null, 2131749636, hk.j(q15Var2.w1.b + h3.b, ikVar5).d())));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, q15Var.H0, q15Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final q15 q15Var3 = q15Var;
                            alertDialog$Builder.j(spannableStringBuilder, new ud() {
                                @Override
                                public final void p(ce ceVar, int i12) {
                                    hk hkVar3;
                                    hk j9;
                                    long j10 = M1;
                                    int i13 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
                                    q15 q15Var4 = q15.this;
                                    if (i13 > 0) {
                                        int i14 = q15Var4.a;
                                        ik ikVar7 = ik.a;
                                        o5b u2 = o5b.u(i14, ikVar7);
                                        if (u2.e) {
                                            hkVar3 = hk.m(u2.m());
                                        } else {
                                            hkVar3 = null;
                                        }
                                        if (z3) {
                                            j9 = hk.h(j10, ikVar7);
                                        } else {
                                            j9 = hk.j(q15Var4.w1.b + h3.b, ikVar7);
                                        }
                                        if (hkVar3 == null || hkVar3.b < j9.b) {
                                            new i7b(q15Var4.getContext(), q15Var4.H0, j9.a(), 14, null, null, q15Var4.k1).show();
                                            return;
                                        }
                                    }
                                    u11 h4 = ceVar.h(-1, true, true);
                                    h4.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = q15Var4.w1.q();
                                    tL_sendStarGiftOffer.peer = li7.s1(q15Var4.a).j1(q15Var4.k1);
                                    tL_sendStarGiftOffer.duration = q15Var4.x1;
                                    tL_sendStarGiftOffer.slug = q15Var4.i1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (i13 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j10;
                                    }
                                    ConnectionsManager.getInstance(q15Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p(q15Var4, h4, ceVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.V0 = true;
                            ceVar.show();
                            return;
                        }
                    }
                    hk hkVar3 = q15Var2.w1;
                    ik ikVar7 = hkVar3.a;
                    Context context2 = context;
                    ewb ewbVar2 = ewbVar;
                    if (ikVar7 == ikVar5) {
                        new i7b(context2, ewbVar2, hkVar3.a(), 14, null, null, j).show();
                    } else if (ikVar7 == ikVar6) {
                        new bqb(context2, ewbVar2, hkVar3, null).show();
                    }
                }
            }
        });
        j6.addView(i6, b1f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j6;
        qf0 qf0Var = new qf0(i, ewbVar, context);
        this.h1 = qf0Var;
        n7f.a(qf0Var);
        qf0Var.setOnClickListener(new n15(this, context, ewbVar, (byte) 0));
        this.c.addView(qf0Var, b1f.d(-2, -2.0f, 49, 0.0f, (am.m / am.p) + 8.0f, 0.0f, 0.0f));
        z0(hk.j(0L, ikVar), false, true, false);
        A0(86400, false);
        editTextBoldCursor.addTextChangedListener(new p15(this));
    }

    public final void A0(int i, boolean z) {
        if (this.x1 != i) {
            this.x1 = i;
            String G = jh6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.p1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.o6, this.H0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override
    public final void show() {
        super.show();
        am.g3(new wk4(this, (byte) 19), 50L);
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
                zr8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            l61Var.setAlpha(f);
        }
    }

    public final void z0(hk hkVar, boolean z, boolean z2, boolean z3) {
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
        hk hkVar2 = hkVar;
        ik ikVar = ik.a;
        ik ikVar2 = ik.b;
        hk hkVar3 = this.w1;
        int i8 = this.y1;
        this.y1 = 0;
        if (hkVar2 != null) {
            this.w1 = hkVar2;
        } else {
            hkVar2 = hk.j(0L, hkVar3.a);
            this.w1 = hkVar2;
            this.y1 |= 1;
        }
        long j = ((hk) ((jj2[]) this.v1.b)[hkVar2.a.ordinal()].c).b;
        hk hkVar4 = this.w1;
        if (j < hkVar4.b) {
            this.y1 |= 4;
        }
        if (!hkVar4.l() && ((hk) ((jj2[]) this.v1.b)[this.w1.a.ordinal()].b).b > this.w1.b) {
            this.y1 |= 2;
        }
        if (!z2 && hkVar3.a == this.w1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && hkVar3.b == this.w1.b) {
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
            ou9 ou9Var = this.v1;
            TextView textView = this.q1;
            EditTextBoldCursor editTextBoldCursor = this.n1;
            ln5 ln5Var = this.l1;
            boolean z9 = false;
            if (ln5Var != null) {
                if (this.w1.a == ikVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                ln5Var.a(i7, z3);
            }
            String s = fi3.s(this.k1);
            ik ikVar3 = this.w1.a;
            if (ikVar3 == ikVar) {
                gp9.r(null, null, 2131749653, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((hk) ((jj2[]) ou9Var.b)[this.w1.a.ordinal()].c).a()).length())});
            } else if (ikVar3 == ikVar2) {
                gp9.r(null, null, 2131749652, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((hk) ((jj2[]) ou9Var.b)[this.w1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.t1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.w1.a == ikVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.w1.a == ikVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.w1.a == ikVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.w1.a == ikVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.w1.a == ikVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.w1.a == ikVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.w1.a == ikVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.w1.a == ikVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            qf0 qf0Var = this.h1;
            r16 = z9;
            if (qf0Var != null) {
                ik ikVar4 = this.w1.a;
                r16 = z9;
                if (qf0Var.e != ikVar4) {
                    qf0Var.e = ikVar4;
                    qf0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.w1.a == ikVar) {
                i = 2131749623;
            } else {
                i = 2131749615;
            }
            this.m1.setText(jh6.M0(i, null));
            ou9 ou9Var2 = this.v1;
            String str = this.j1;
            TextView textView2 = this.o1;
            ik ikVar5 = this.w1.a;
            int i9 = this.y1;
            if ((i9 & 4) != 0) {
                if (ikVar5 == ikVar) {
                    i6 = 2131749621;
                } else {
                    i6 = 2131749613;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((hk) ((jj2[]) ou9Var2.b)[ikVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                gp9.r(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (ikVar5 == ikVar) {
                    i3 = 2131749620;
                } else {
                    i3 = 2131749612;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((hk) ((jj2[]) ou9Var2.b)[ikVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                gp9.r(null, null, i3, objArr2, textView2);
            } else {
                if (ikVar5 == ikVar) {
                    i2 = 2131749622;
                } else {
                    i2 = 2131749614;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                gp9.r(null, null, i2, objArr3, textView2);
            }
            if ((this.y1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = jwb.q7;
            } else {
                i4 = jwb.y6;
            }
            hxb.X(textView2, i4, this.H0);
            EditTextBoldCursor editTextBoldCursor2 = this.n1;
            if (z7) {
                i5 = jwb.q7;
            } else {
                i5 = jwb.G6;
            }
            hxb.X(editTextBoldCursor2, i5, this.H0);
        }
        if (z4 || z5 || z6) {
            hk hkVar5 = this.w1;
            if (hkVar5.a == ikVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            l61 l61Var = this.r1;
            if (z8) {
                E = hkVar5.b();
            } else {
                E = jh6.E(hkVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = jh6.a0(null, null, 2131749657, objArr4);
            if (z8) {
                wo2VarArr = this.B1;
            } else {
                wo2VarArr = this.A1;
            }
            l61Var.i(t7b.u1(t7b.a1(z8, a0, wo2VarArr), z8), z3, true);
            y0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            ik ikVar6 = this.w1.a;
            int i10 = this.a;
            if (ikVar6 == ikVar2) {
                d = li7.s1(i10).n4.k.i;
            } else {
                d = li7.s1(i10).n4.C3.i * 1.0E-5d;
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
