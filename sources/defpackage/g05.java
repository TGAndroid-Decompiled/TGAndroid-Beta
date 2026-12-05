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
public final class g05 extends ly0 {
    public static final int[] C1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final no2[] A1;
    public final no2[] B1;
    public final gf0 h1;
    public final TL_stars.TL_starGiftUnique i1;
    public final String j1;
    public final long k1;
    public final cm5 l1;
    public final TextView m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final TextView q1;
    public final b61 r1;
    public final vn s1;
    public final ImageView t1;
    public final ImageView u1;
    public final qt9 v1;
    public wj w1;
    public int x1;
    public int y1;
    public final pya z1;

    public g05(final int i, final long j, pya pyaVar, final hvb hvbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, hvbVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        qt9 qt9Var = new qt9((byte) 4);
        aj2[] aj2VarArr = (aj2[]) qt9Var.b;
        this.v1 = qt9Var;
        this.A1 = new no2[1];
        this.B1 = new no2[1];
        this.a = i;
        this.k1 = j;
        this.i1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.j1 = wx6.m(tL_starGiftUnique.num, ',', sb);
        this.z1 = pyaVar;
        this.y = true;
        this.O0 = true;
        int i2 = lvb.a7;
        p0(i2);
        H(i2);
        this.a0 = i2;
        o4b v = o4b.v(i, true);
        if (!v.b) {
            z = false;
            j2 = 0;
        } else {
            a.t();
            if (!e21.a()) {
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
        if (j > j2 && kh7.s1(i).Y1(j) == null && (X1 = kh7.s1(i).X1(Long.valueOf(j))) != null) {
            kh7.s1(i).f3(X1, 0, false, null);
        }
        tr trVar = kh7.s1(i).n4;
        xj xjVar = xj.a;
        wj h = wj.h(tL_starGiftUnique.offer_min_stars, xjVar);
        boolean z2 = z;
        wj h2 = wj.h(Math.max(h.a() << 1, trVar.p.f()), xjVar);
        xj xjVar2 = xj.b;
        wj j3 = wj.j(Math.max(h.e(xjVar2).o(2).b, trVar.q.f()), xjVar2);
        wj j4 = wj.j(Math.max(j3.b << 1, trVar.r.f()), xjVar2);
        xj xjVar3 = h.a;
        if (xjVar3 != h2.a) {
            b = 4;
        } else {
            b = 4;
            aj2VarArr[xjVar3.ordinal()] = new aj2(h, h2, (byte) 4);
        }
        xj xjVar4 = j3.a;
        if (xjVar4 == j4.a) {
            aj2VarArr[xjVar4.ordinal()] = new aj2(j3, j4, b);
        }
        LinearLayout i3 = io9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setText(ag6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(8388627);
        int i4 = lvb.G6;
        jwb.X(textView, i4, hvbVar);
        i3.addView(textView, j0f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        if (z2) {
            cm5 cm5Var = new cm5(context, hvbVar);
            this.l1 = cm5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ag6.M0(2131743971, null));
            arrayList.add(ag6.M0(2131743970, null));
            cm5Var.b(arrayList, new ag1(this, (byte) 2));
            i3.addView(cm5Var, j0f.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.l1 = null;
        }
        LinearLayout y0 = uz7.y0(context, hvbVar);
        i3.addView(y0, j0f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        zt2.s(textView2, 1, 15.0f);
        jwb.X(textView2, lvb.L6, hvbVar);
        y0.addView(textView2, j0f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, j0f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.t1 = imageView;
        imageView.setImageResource(2131232783);
        frameLayout.addView(imageView, j0f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.u1 = imageView2;
        imageView2.setImageResource(2131231964);
        frameLayout.addView(imageView2, j0f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(pl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i5 = lvb.o6;
        editTextBoldCursor.setCursorColor(lvb.v0(i5, hvbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(lvb.v0(lvb.H6, hvbVar));
        jwb.X(editTextBoldCursor, i4, hvbVar);
        frameLayout.addView(editTextBoldCursor, j0f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        vn vnVar = new vn(context, false, false, false);
        this.s1 = vnVar;
        int i6 = lvb.y6;
        jwb.U(vnVar, i6, hvbVar);
        vnVar.setTextSize(pl.M(17.0f));
        vnVar.setGravity(5);
        frameLayout.addView(vnVar, j0f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 14.0f);
        i3.addView(textView3, j0f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = uz7.y0(context, hvbVar);
        y02.setOrientation(0);
        y02.setGravity(16);
        i3.addView(y02, j0f.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        tg4.v(16.0f, 2131749667, 1, textView4, null);
        jwb.X(textView4, i4, hvbVar);
        TextView m2 = xq8.m(y02, textView4, j0f.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.p1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(pl.M(4.0f));
        jwb.X(m2, i5, hvbVar);
        y02.addView(m2, j0f.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new kj3(this, (byte) 24));
        TextView textView5 = new TextView(context);
        this.q1 = textView5;
        textView5.setTextSize(1, 14.0f);
        jwb.X(textView5, i6, hvbVar);
        i3.addView(textView5, j0f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        b61 i7 = wub.i(24, hvbVar, context, true);
        this.r1 = i7;
        i7.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wj wjVar;
                final boolean z3;
                String a0;
                int i8;
                g05 g05Var;
                int i9;
                g05 g05Var2 = g05.this;
                if (g05Var2.r1.e0) {
                    int i10 = i;
                    if (kh7.s1(i10).x2()) {
                        i5.b(i10);
                        return;
                    }
                    o4b u = o4b.u(i10, g05Var2.w1.a);
                    if (u.e) {
                        wjVar = wj.m(u.m());
                    } else {
                        wjVar = null;
                    }
                    xj xjVar5 = xj.a;
                    xj xjVar6 = xj.b;
                    if (wjVar != null) {
                        long j5 = wjVar.b;
                        wj wjVar2 = g05Var2.w1;
                        if (j5 >= wjVar2.b) {
                            String str = g05Var2.j1;
                            long j6 = g05Var2.k1;
                            String d = wjVar2.d();
                            if (g05Var2.w1.a == xjVar6) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinearLayout linearLayout = new LinearLayout(g05Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(g05Var2.getContext());
                            textView6.setText(ag6.M0(2131749669, null));
                            int i11 = lvb.j5;
                            tg4.x(textView6, i11, g05Var2.H0, 1, 20.0f);
                            linearLayout.addView(textView6, j0f.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(g05Var2.getContext());
                            jwb.X(textView7, i11, g05Var2.H0);
                            textView7.setTextSize(1, 16.0f);
                            if (g05Var2.w1.a == xjVar5) {
                                a0 = ag6.a0(null, null, 2131749620, d, uh3.s(j6), str);
                            } else {
                                a0 = ag6.a0(null, null, 2131749619, d, uh3.s(j6), str);
                            }
                            textView7.setText(pl.U2(a0));
                            linearLayout.addView(textView7, j0f.t(-1, -2, 48, 24, 4, 24, 4));
                            rqb rqbVar = new rqb(g05Var2.getContext(), g05Var2.H0);
                            final long M1 = kh7.s1(g05Var2.a).M1(j6);
                            final wj h3 = wj.h(M1, xjVar5);
                            rqbVar.g(ag6.M0(2131749641, null), t6b.b1(z3, ag6.a0(null, null, 2131749677, d), 0.8f, null), null, null);
                            int i12 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                            if (i12 > 0) {
                                i8 = 0;
                                rqbVar.g(ag6.M0(2131749642, null), t6b.b1(false, ag6.a0(null, null, 2131749677, h3.d()), 0.8f, null), null, null);
                            } else {
                                i8 = 0;
                            }
                            rqbVar.g(ag6.M0(2131749643, null), ag6.G(g05Var2.x1 / 3600, "GiftOfferHours", new Object[i8]), null, null);
                            linearLayout.addView(rqbVar, j0f.t(-1, -2, 48, 23, 16, 23, 4));
                            kea.B(g05Var2.a);
                            final long D = kea.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (i12 == 0) {
                                spannableStringBuilder.append((CharSequence) t6b.V0(ag6.a0(null, null, 2131749649, d), z3));
                                g05Var = g05Var2;
                                i9 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(ag6.V(null, null, 2131749648, t6b.V0(ag6.a0(null, null, 2131749647, d), true), t6b.T0(ag6.a0(null, null, 2131749647, h3.d()))));
                                g05Var = g05Var2;
                                i9 = 0;
                            } else {
                                g05Var = g05Var2;
                                i9 = 0;
                                spannableStringBuilder.append((CharSequence) t6b.T0(ag6.a0(null, null, 2131749649, wj.j(g05Var2.w1.b + h3.b, xjVar5).d())));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i9, g05Var.H0, g05Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final g05 g05Var3 = g05Var;
                            alertDialog$Builder.j(spannableStringBuilder, new nd() {
                                @Override
                                public final void n(qd qdVar, int i13) {
                                    wj wjVar3;
                                    wj j7;
                                    long j8 = M1;
                                    int i14 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                                    g05 g05Var4 = g05.this;
                                    if (i14 > 0) {
                                        int i15 = g05Var4.a;
                                        xj xjVar7 = xj.a;
                                        o4b u2 = o4b.u(i15, xjVar7);
                                        if (u2.e) {
                                            wjVar3 = wj.m(u2.m());
                                        } else {
                                            wjVar3 = null;
                                        }
                                        if (z3) {
                                            j7 = wj.h(j8, xjVar7);
                                        } else {
                                            j7 = wj.j(g05Var4.w1.b + h3.b, xjVar7);
                                        }
                                        if (wjVar3 == null || wjVar3.b < j7.b) {
                                            new h6b(g05Var4.getContext(), g05Var4.H0, j7.a(), 14, null, null, g05Var4.k1).show();
                                            return;
                                        }
                                    }
                                    k11 g = qdVar.g(-1, true, true);
                                    g.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = g05Var4.w1.q();
                                    tL_sendStarGiftOffer.peer = kh7.s1(g05Var4.a).j1(g05Var4.k1);
                                    tL_sendStarGiftOffer.duration = g05Var4.x1;
                                    tL_sendStarGiftOffer.slug = g05Var4.i1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (i14 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(g05Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p(g05Var4, g, qdVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.Y0 = true;
                            qdVar.show();
                            return;
                        }
                    }
                    wj wjVar3 = g05Var2.w1;
                    xj xjVar7 = wjVar3.a;
                    Context context2 = context;
                    hvb hvbVar2 = hvbVar;
                    if (xjVar7 == xjVar5) {
                        new h6b(context2, hvbVar2, wjVar3.a(), 14, null, null, j).show();
                    } else if (xjVar7 == xjVar6) {
                        new bpb(context2, hvbVar2, wjVar3, null).show();
                    }
                }
            }
        });
        i3.addView(i7, j0f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        gf0 gf0Var = new gf0(i, hvbVar, context);
        this.h1 = gf0Var;
        x6f.a(gf0Var);
        gf0Var.setOnClickListener(new d05(this, context, hvbVar, (byte) 0));
        this.c.addView(gf0Var, j0f.d(-2, -2.0f, 49, 0.0f, (pl.m / pl.p) + 8.0f, 0.0f, 0.0f));
        z0(wj.j(0L, xjVar), false, true, false);
        A0(86400, false);
        editTextBoldCursor.addTextChangedListener(new f05(this));
    }

    public final void A0(int i, boolean z) {
        if (this.x1 != i) {
            this.x1 = i;
            String G = ag6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.p1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.o6, this.H0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override
    public final void show() {
        super.show();
        pl.f3(new qk4(this, (byte) 18), 50L);
    }

    public final void y0(boolean z) {
        boolean z2;
        if (this.y1 == 0 && this.w1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        b61 b61Var = this.r1;
        if (b61Var.e0 != z2) {
            b61Var.setEnabled(z2);
            b61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = b61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                xq8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            b61Var.setAlpha(f);
        }
    }

    public final void z0(wj wjVar, boolean z, boolean z2, boolean z3) {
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
        no2[] no2VarArr;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        wj wjVar2 = wjVar;
        xj xjVar = xj.a;
        xj xjVar2 = xj.b;
        wj wjVar3 = this.w1;
        int i8 = this.y1;
        this.y1 = 0;
        if (wjVar2 != null) {
            this.w1 = wjVar2;
        } else {
            wjVar2 = wj.j(0L, wjVar3.a);
            this.w1 = wjVar2;
            this.y1 |= 1;
        }
        long j = ((wj) ((aj2[]) this.v1.b)[wjVar2.a.ordinal()].c).b;
        wj wjVar4 = this.w1;
        if (j < wjVar4.b) {
            this.y1 |= 4;
        }
        if (!wjVar4.l() && ((wj) ((aj2[]) this.v1.b)[this.w1.a.ordinal()].b).b > this.w1.b) {
            this.y1 |= 2;
        }
        if (!z2 && wjVar3.a == this.w1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && wjVar3.b == this.w1.b) {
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
            qt9 qt9Var = this.v1;
            TextView textView = this.q1;
            EditTextBoldCursor editTextBoldCursor = this.n1;
            cm5 cm5Var = this.l1;
            boolean z9 = false;
            if (cm5Var != null) {
                if (this.w1.a == xjVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                cm5Var.a(i7, z3);
            }
            String s = uh3.s(this.k1);
            xj xjVar3 = this.w1.a;
            if (xjVar3 == xjVar) {
                io9.q(null, null, 2131749666, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((wj) ((aj2[]) qt9Var.b)[this.w1.a.ordinal()].c).a()).length())});
            } else if (xjVar3 == xjVar2) {
                io9.q(null, null, 2131749665, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((wj) ((aj2[]) qt9Var.b)[this.w1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.t1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.w1.a == xjVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.w1.a == xjVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.w1.a == xjVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.w1.a == xjVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.w1.a == xjVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.w1.a == xjVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.w1.a == xjVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.w1.a == xjVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            gf0 gf0Var = this.h1;
            r16 = z9;
            if (gf0Var != null) {
                xj xjVar4 = this.w1.a;
                r16 = z9;
                if (gf0Var.e != xjVar4) {
                    gf0Var.e = xjVar4;
                    gf0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.w1.a == xjVar) {
                i = 2131749636;
            } else {
                i = 2131749628;
            }
            this.m1.setText(ag6.M0(i, null));
            qt9 qt9Var2 = this.v1;
            String str = this.j1;
            TextView textView2 = this.o1;
            xj xjVar5 = this.w1.a;
            int i9 = this.y1;
            if ((i9 & 4) != 0) {
                if (xjVar5 == xjVar) {
                    i6 = 2131749634;
                } else {
                    i6 = 2131749626;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((wj) ((aj2[]) qt9Var2.b)[xjVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                io9.q(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (xjVar5 == xjVar) {
                    i3 = 2131749633;
                } else {
                    i3 = 2131749625;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((wj) ((aj2[]) qt9Var2.b)[xjVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                io9.q(null, null, i3, objArr2, textView2);
            } else {
                if (xjVar5 == xjVar) {
                    i2 = 2131749635;
                } else {
                    i2 = 2131749627;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                io9.q(null, null, i2, objArr3, textView2);
            }
            if ((this.y1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = lvb.q7;
            } else {
                i4 = lvb.y6;
            }
            jwb.X(textView2, i4, this.H0);
            EditTextBoldCursor editTextBoldCursor2 = this.n1;
            if (z7) {
                i5 = lvb.q7;
            } else {
                i5 = lvb.G6;
            }
            jwb.X(editTextBoldCursor2, i5, this.H0);
        }
        if (z4 || z5 || z6) {
            wj wjVar5 = this.w1;
            if (wjVar5.a == xjVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            b61 b61Var = this.r1;
            if (z8) {
                E = wjVar5.b();
            } else {
                E = ag6.E(wjVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = ag6.a0(null, null, 2131749670, objArr4);
            if (z8) {
                no2VarArr = this.B1;
            } else {
                no2VarArr = this.A1;
            }
            b61Var.i(t6b.t1(t6b.Z0(z8, a0, no2VarArr), z8), z3, true);
            y0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            xj xjVar6 = this.w1.a;
            int i10 = this.a;
            if (xjVar6 == xjVar2) {
                d = kh7.s1(i10).n4.k.i;
            } else {
                d = kh7.s1(i10).n4.D3.i * 1.0E-5d;
            }
            bj0.h();
            sb.append(bj0.f("USD", 2, (long) (this.w1.c() * d * 100.0d), r16));
            this.s1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.w1.b();
            this.n1.setText(b);
            this.n1.setSelection(b.length());
        }
    }
}
