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
public final class lx4 extends nx0 {
    public static final int[] G1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public nj A1;
    public int B1;
    public int C1;
    public final vta D1;
    public final fn2[] E1;
    public final fn2[] F1;
    public final ie0 l1;
    public final TL_stars.TL_starGiftUnique m1;
    public final String n1;
    public final long o1;
    public final yi5 p1;
    public final TextView q1;
    public final EditTextBoldCursor r1;
    public final TextView s1;
    public final TextView t1;
    public final TextView u1;
    public final d51 v1;
    public final hn w1;
    public final ImageView x1;
    public final ImageView y1;
    public final kp9 z1;

    public lx4(final int i, final long j, vta vtaVar, final kqb kqbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, kqbVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        kp9 kp9Var = new kp9((byte) 4);
        th2[] th2VarArr = (th2[]) kp9Var.b;
        this.z1 = kp9Var;
        this.E1 = new fn2[1];
        this.F1 = new fn2[1];
        this.a = i;
        this.o1 = j;
        this.m1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.n1 = uv6.m(tL_starGiftUnique.num, ',', sb);
        this.D1 = vtaVar;
        this.E = true;
        this.Q0 = true;
        int i2 = pqb.a7;
        t0(i2);
        L(i2);
        this.b0 = i2;
        wza v = wza.v(i, true);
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
        if (j > j2 && ce7.s1(i).Y1(j) == null && (X1 = ce7.s1(i).X1(Long.valueOf(j))) != null) {
            ce7.s1(i).f3(X1, 0, false, null);
        }
        gr grVar = ce7.s1(i).l4;
        oj ojVar = oj.a;
        nj h = nj.h(tL_starGiftUnique.offer_min_stars, ojVar);
        boolean z2 = z;
        nj h2 = nj.h(Math.max(h.a() << 1, grVar.p.f()), ojVar);
        oj ojVar2 = oj.b;
        nj j3 = nj.j(Math.max(h.e(ojVar2).o(2).b, grVar.q.f()), ojVar2);
        nj j4 = nj.j(Math.max(j3.b << 1, grVar.r.f()), ojVar2);
        oj ojVar3 = h.a;
        if (ojVar3 != h2.a) {
            b = 4;
        } else {
            b = 4;
            th2VarArr[ojVar3.ordinal()] = new th2(h, h2, (byte) 4);
        }
        oj ojVar4 = j3.a;
        if (ojVar4 == j4.a) {
            th2VarArr[ojVar4.ordinal()] = new th2(j3, j4, b);
        }
        LinearLayout j5 = ck9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(8388627);
        int i3 = pqb.G6;
        nrb.X(textView, i3, kqbVar);
        j5.addView(textView, que.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r1 = editTextBoldCursor;
        if (z2) {
            yi5 yi5Var = new yi5(context, kqbVar);
            this.p1 = yi5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(sc6.M0(2131744022, null));
            arrayList.add(sc6.M0(2131744021, null));
            yi5Var.b(arrayList, new bf1(this, (byte) 2));
            j5.addView(yi5Var, que.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.p1 = null;
        }
        LinearLayout E0 = kv7.E0(context, kqbVar);
        j5.addView(E0, que.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.q1 = textView2;
        ks2.t(textView2, 1, 15.0f);
        nrb.X(textView2, pqb.L6, kqbVar);
        E0.addView(textView2, que.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        E0.addView(frameLayout, que.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.x1 = imageView;
        imageView.setImageResource(2131232778);
        frameLayout.addView(imageView, que.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.y1 = imageView2;
        imageView2.setImageResource(2131231964);
        frameLayout.addView(imageView2, que.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(gl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i4 = pqb.o6;
        editTextBoldCursor.setCursorColor(pqb.v0(i4, kqbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(pqb.v0(pqb.H6, kqbVar));
        nrb.X(editTextBoldCursor, i3, kqbVar);
        frameLayout.addView(editTextBoldCursor, que.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        hn hnVar = new hn(context, false, false, false);
        this.w1 = hnVar;
        int i5 = pqb.y6;
        nrb.U(hnVar, i5, kqbVar);
        hnVar.setTextSize(gl.M(17.0f));
        hnVar.setGravity(5);
        frameLayout.addView(hnVar, que.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.s1 = textView3;
        textView3.setTextSize(1, 14.0f);
        j5.addView(textView3, que.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout E02 = kv7.E0(context, kqbVar);
        E02.setOrientation(0);
        E02.setGravity(16);
        j5.addView(E02, que.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        me4.u(16.0f, 2131749667, 1, textView4, null);
        nrb.X(textView4, i3, kqbVar);
        TextView m2 = km8.m(E02, textView4, que.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(gl.M(4.0f));
        nrb.X(m2, i4, kqbVar);
        E02.addView(m2, que.t(-2, -1, 16, 0, 0, 14, 0));
        E02.setOnClickListener(new vh3(this, (byte) 24));
        TextView textView5 = new TextView(context);
        this.u1 = textView5;
        textView5.setTextSize(1, 14.0f);
        nrb.X(textView5, i5, kqbVar);
        j5.addView(textView5, que.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        d51 i6 = mqb.i(24, kqbVar, context, true);
        this.v1 = i6;
        i6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                nj njVar;
                final boolean z3;
                String a0;
                int i7;
                lx4 lx4Var;
                int i8;
                lx4 lx4Var2 = lx4.this;
                if (lx4Var2.v1.e0) {
                    int i9 = i;
                    if (ce7.s1(i9).x2()) {
                        i5.b(i9);
                        return;
                    }
                    wza u = wza.u(i9, lx4Var2.A1.a);
                    if (u.e) {
                        njVar = nj.m(u.m());
                    } else {
                        njVar = null;
                    }
                    oj ojVar5 = oj.a;
                    oj ojVar6 = oj.b;
                    if (njVar != null) {
                        long j6 = njVar.b;
                        nj njVar2 = lx4Var2.A1;
                        if (j6 >= njVar2.b) {
                            String str = lx4Var2.n1;
                            long j7 = lx4Var2.o1;
                            String d = njVar2.d();
                            if (lx4Var2.A1.a == ojVar6) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinearLayout linearLayout = new LinearLayout(lx4Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(lx4Var2.getContext());
                            textView6.setText(sc6.M0(2131749669, null));
                            int i10 = pqb.j5;
                            me4.w(textView6, i10, lx4Var2.J0, 1, 20.0f);
                            linearLayout.addView(textView6, que.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(lx4Var2.getContext());
                            nrb.X(textView7, i10, lx4Var2.J0);
                            textView7.setTextSize(1, 16.0f);
                            if (lx4Var2.A1.a == ojVar5) {
                                a0 = sc6.a0(null, null, 2131749620, d, fg3.s(j7), str);
                            } else {
                                a0 = sc6.a0(null, null, 2131749619, d, fg3.s(j7), str);
                            }
                            textView7.setText(gl.T2(a0));
                            linearLayout.addView(textView7, que.t(-1, -2, 48, 24, 4, 24, 4));
                            xlb xlbVar = new xlb(lx4Var2.getContext(), lx4Var2.J0);
                            final long M1 = ce7.s1(lx4Var2.a).M1(j7);
                            final nj h3 = nj.h(M1, ojVar5);
                            xlbVar.g(sc6.M0(2131749641, null), b2b.a1(z3, sc6.a0(null, null, 2131749677, d), 0.8f, null), null, null);
                            int i11 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                            if (i11 > 0) {
                                i7 = 0;
                                xlbVar.g(sc6.M0(2131749642, null), b2b.a1(false, sc6.a0(null, null, 2131749677, h3.d()), 0.8f, null), null, null);
                            } else {
                                i7 = 0;
                            }
                            xlbVar.g(sc6.M0(2131749643, null), sc6.G(lx4Var2.B1 / 3600, "GiftOfferHours", new Object[i7]), null, null);
                            linearLayout.addView(xlbVar, que.t(-1, -2, 48, 23, 16, 23, 4));
                            eaa.B(lx4Var2.a);
                            final long D = eaa.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (i11 == 0) {
                                spannableStringBuilder.append((CharSequence) b2b.U0(sc6.a0(null, null, 2131749649, d), z3));
                                lx4Var = lx4Var2;
                                i8 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(sc6.V(null, null, 2131749648, b2b.U0(sc6.a0(null, null, 2131749647, d), true), b2b.S0(sc6.a0(null, null, 2131749647, h3.d()))));
                                lx4Var = lx4Var2;
                                i8 = 0;
                            } else {
                                lx4Var = lx4Var2;
                                i8 = 0;
                                spannableStringBuilder.append((CharSequence) b2b.S0(sc6.a0(null, null, 2131749649, nj.j(lx4Var2.A1.b + h3.b, ojVar5).d())));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i8, lx4Var.J0, lx4Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final lx4 lx4Var3 = lx4Var;
                            alertDialog$Builder.j(spannableStringBuilder, new ed() {
                                @Override
                                public final void w(hd hdVar, int i12) {
                                    nj njVar3;
                                    nj j8;
                                    long j9 = M1;
                                    int i13 = (j9 > 0L ? 1 : (j9 == 0L ? 0 : -1));
                                    lx4 lx4Var4 = lx4.this;
                                    if (i13 > 0) {
                                        int i14 = lx4Var4.a;
                                        oj ojVar7 = oj.a;
                                        wza u2 = wza.u(i14, ojVar7);
                                        if (u2.e) {
                                            njVar3 = nj.m(u2.m());
                                        } else {
                                            njVar3 = null;
                                        }
                                        if (z3) {
                                            j8 = nj.h(j9, ojVar7);
                                        } else {
                                            j8 = nj.j(lx4Var4.A1.b + h3.b, ojVar7);
                                        }
                                        if (njVar3 == null || njVar3.b < j8.b) {
                                            new r1b(lx4Var4.getContext(), lx4Var4.J0, j8.a(), 14, null, null, lx4Var4.o1).show();
                                            return;
                                        }
                                    }
                                    m01 g = hdVar.g(-1, true, true);
                                    g.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = lx4Var4.A1.q();
                                    tL_sendStarGiftOffer.peer = ce7.s1(lx4Var4.a).j1(lx4Var4.o1);
                                    tL_sendStarGiftOffer.duration = lx4Var4.B1;
                                    tL_sendStarGiftOffer.slug = lx4Var4.m1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (i13 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j9;
                                    }
                                    ConnectionsManager.getInstance(lx4Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p(lx4Var4, g, hdVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.Y0 = true;
                            hdVar.show();
                            return;
                        }
                    }
                    nj njVar3 = lx4Var2.A1;
                    oj ojVar7 = njVar3.a;
                    Context context2 = context;
                    kqb kqbVar2 = kqbVar;
                    if (ojVar7 == ojVar5) {
                        new r1b(context2, kqbVar2, njVar3.a(), 14, null, null, j).show();
                    } else if (ojVar7 == ojVar6) {
                        new hkb(context2, kqbVar2, njVar3, null).show();
                    }
                }
            }
        });
        j5.addView(i6, que.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.O = j5;
        ie0 ie0Var = new ie0(i, kqbVar, context);
        this.l1 = ie0Var;
        g1f.a(ie0Var);
        ie0Var.setOnClickListener(new ix4(this, context, kqbVar, (byte) 0));
        this.c.addView(ie0Var, que.d(-2, -2.0f, 49, 0.0f, (gl.m / gl.p) + 8.0f, 0.0f, 0.0f));
        F0(nj.j(0L, ojVar), false, true, false);
        G0(86400, false);
        editTextBoldCursor.addTextChangedListener(new kx4(this));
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
                km8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            d51Var.setAlpha(f);
        }
    }

    public final void F0(nj njVar, boolean z, boolean z2, boolean z3) {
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
        fn2[] fn2VarArr;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        nj njVar2 = njVar;
        oj ojVar = oj.a;
        oj ojVar2 = oj.b;
        nj njVar3 = this.A1;
        int i8 = this.C1;
        this.C1 = 0;
        if (njVar2 != null) {
            this.A1 = njVar2;
        } else {
            njVar2 = nj.j(0L, njVar3.a);
            this.A1 = njVar2;
            this.C1 |= 1;
        }
        long j = ((nj) ((th2[]) this.z1.b)[njVar2.a.ordinal()].c).b;
        nj njVar4 = this.A1;
        if (j < njVar4.b) {
            this.C1 |= 4;
        }
        if (!njVar4.l() && ((nj) ((th2[]) this.z1.b)[this.A1.a.ordinal()].b).b > this.A1.b) {
            this.C1 |= 2;
        }
        if (!z2 && njVar3.a == this.A1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && njVar3.b == this.A1.b) {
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
            kp9 kp9Var = this.z1;
            TextView textView = this.u1;
            EditTextBoldCursor editTextBoldCursor = this.r1;
            yi5 yi5Var = this.p1;
            boolean z9 = false;
            if (yi5Var != null) {
                if (this.A1.a == ojVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                yi5Var.a(i7, z3);
            }
            String s = fg3.s(this.o1);
            oj ojVar3 = this.A1.a;
            if (ojVar3 == ojVar) {
                ck9.r(null, null, 2131749666, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((nj) ((th2[]) kp9Var.b)[this.A1.a.ordinal()].c).a()).length())});
            } else if (ojVar3 == ojVar2) {
                ck9.r(null, null, 2131749665, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((nj) ((th2[]) kp9Var.b)[this.A1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.x1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.A1.a == ojVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.A1.a == ojVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.A1.a == ojVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.A1.a == ojVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.A1.a == ojVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.A1.a == ojVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.A1.a == ojVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.A1.a == ojVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            ie0 ie0Var = this.l1;
            r16 = z9;
            if (ie0Var != null) {
                oj ojVar4 = this.A1.a;
                r16 = z9;
                if (ie0Var.e != ojVar4) {
                    ie0Var.e = ojVar4;
                    ie0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.A1.a == ojVar) {
                i = 2131749636;
            } else {
                i = 2131749628;
            }
            this.q1.setText(sc6.M0(i, null));
            kp9 kp9Var2 = this.z1;
            String str = this.n1;
            TextView textView2 = this.s1;
            oj ojVar5 = this.A1.a;
            int i9 = this.C1;
            if ((i9 & 4) != 0) {
                if (ojVar5 == ojVar) {
                    i6 = 2131749634;
                } else {
                    i6 = 2131749626;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((nj) ((th2[]) kp9Var2.b)[ojVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                ck9.r(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (ojVar5 == ojVar) {
                    i3 = 2131749633;
                } else {
                    i3 = 2131749625;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((nj) ((th2[]) kp9Var2.b)[ojVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                ck9.r(null, null, i3, objArr2, textView2);
            } else {
                if (ojVar5 == ojVar) {
                    i2 = 2131749635;
                } else {
                    i2 = 2131749627;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                ck9.r(null, null, i2, objArr3, textView2);
            }
            if ((this.C1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = pqb.q7;
            } else {
                i4 = pqb.y6;
            }
            nrb.X(textView2, i4, this.J0);
            EditTextBoldCursor editTextBoldCursor2 = this.r1;
            if (z7) {
                i5 = pqb.q7;
            } else {
                i5 = pqb.G6;
            }
            nrb.X(editTextBoldCursor2, i5, this.J0);
        }
        if (z4 || z5 || z6) {
            nj njVar5 = this.A1;
            if (njVar5.a == ojVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            d51 d51Var = this.v1;
            if (z8) {
                E = njVar5.b();
            } else {
                E = sc6.E(njVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = sc6.a0(null, null, 2131749670, objArr4);
            if (z8) {
                fn2VarArr = this.F1;
            } else {
                fn2VarArr = this.E1;
            }
            d51Var.i(b2b.s1(b2b.Y0(z8, a0, fn2VarArr), z8), z3, true);
            E0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            oj ojVar6 = this.A1.a;
            int i10 = this.a;
            if (ojVar6 == ojVar2) {
                d = ce7.s1(i10).l4.k.i;
            } else {
                d = ce7.s1(i10).l4.A3.i * 1.0E-5d;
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
            String G = sc6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.t1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.o6, this.J0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        E0(z);
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new lm4(this, (byte) 13), 50L);
    }
}
