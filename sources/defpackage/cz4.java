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
public final class cz4 extends yx0 {
    public static final int[] C1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final zn2[] A1;
    public final zn2[] B1;
    public final se0 h1;
    public final TL_stars.TL_starGiftUnique i1;
    public final String j1;
    public final long k1;
    public final zk5 l1;
    public final TextView m1;
    public final EditTextBoldCursor n1;
    public final TextView o1;
    public final TextView p1;
    public final TextView q1;
    public final o51 r1;
    public final hn s1;
    public final ImageView t1;
    public final ImageView u1;
    public final vr9 v1;
    public nj w1;
    public int x1;
    public int y1;
    public final iwa z1;

    public cz4(final int i, final long j, iwa iwaVar, final atb atbVar, final Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, atbVar, context, true);
        long j2;
        boolean z;
        byte b;
        TLRPC.User X1;
        vr9 vr9Var = new vr9((byte) 4);
        ni2[] ni2VarArr = (ni2[]) vr9Var.b;
        this.v1 = vr9Var;
        this.A1 = new zn2[1];
        this.B1 = new zn2[1];
        this.a = i;
        this.k1 = j;
        this.i1 = tL_starGiftUnique;
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.j1 = rw6.m(tL_starGiftUnique.num, ',', sb);
        this.z1 = iwaVar;
        this.y = true;
        this.O0 = true;
        int i2 = etb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        j2b v = j2b.v(i, true);
        if (!v.b) {
            z = false;
            j2 = 0;
        } else {
            a.t();
            if (!r11.a()) {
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
        if (j > j2 && fg7.s1(i).Y1(j) == null && (X1 = fg7.s1(i).X1(Long.valueOf(j))) != null) {
            fg7.s1(i).f3(X1, 0, false, null);
        }
        fr frVar = fg7.s1(i).l4;
        oj ojVar = oj.a;
        nj h = nj.h(tL_starGiftUnique.offer_min_stars, ojVar);
        boolean z2 = z;
        nj h2 = nj.h(Math.max(h.a() << 1, frVar.p.f()), ojVar);
        oj ojVar2 = oj.b;
        nj j3 = nj.j(Math.max(h.e(ojVar2).o(2).b, frVar.q.f()), ojVar2);
        nj j4 = nj.j(Math.max(j3.b << 1, frVar.r.f()), ojVar2);
        oj ojVar3 = h.a;
        if (ojVar3 != h2.a) {
            b = 4;
        } else {
            b = 4;
            ni2VarArr[ojVar3.ordinal()] = new ni2(h, h2, (byte) 4);
        }
        oj ojVar4 = j3.a;
        if (ojVar4 == j4.a) {
            ni2VarArr[ojVar4.ordinal()] = new ni2(j3, j4, b);
        }
        LinearLayout i3 = nm9.i(context, 1);
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131749623, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(8388627);
        int i4 = etb.G6;
        cub.X(textView, i4, atbVar);
        i3.addView(textView, vxe.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.n1 = editTextBoldCursor;
        if (z2) {
            zk5 zk5Var = new zk5(context, atbVar);
            this.l1 = zk5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ue6.M0(2131744020, null));
            arrayList.add(ue6.M0(2131744019, null));
            zk5Var.b(arrayList, new nf1(this, (byte) 2));
            i3.addView(zk5Var, vxe.k(16.0f, 0.0f, 16.0f, 14.0f, -1, -2));
        } else {
            this.l1 = null;
        }
        LinearLayout y0 = wx7.y0(context, atbVar);
        i3.addView(y0, vxe.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        this.m1 = textView2;
        et2.s(textView2, 1, 15.0f);
        cub.X(textView2, etb.L6, atbVar);
        y0.addView(textView2, vxe.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, vxe.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        this.t1 = imageView;
        imageView.setImageResource(2131232779);
        frameLayout.addView(imageView, vxe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.u1 = imageView2;
        imageView2.setImageResource(2131231964);
        frameLayout.addView(imageView2, vxe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        editTextBoldCursor.setCursorSize(gl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        int i5 = etb.o6;
        editTextBoldCursor.setCursorColor(etb.v0(i5, atbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(etb.v0(etb.H6, atbVar));
        cub.X(editTextBoldCursor, i4, atbVar);
        frameLayout.addView(editTextBoldCursor, vxe.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        hn hnVar = new hn(context, false, false, false);
        this.s1 = hnVar;
        int i6 = etb.y6;
        cub.U(hnVar, i6, atbVar);
        hnVar.setTextSize(gl.M(17.0f));
        hnVar.setGravity(5);
        frameLayout.addView(hnVar, vxe.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.o1 = textView3;
        textView3.setTextSize(1, 14.0f);
        i3.addView(textView3, vxe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout y02 = wx7.y0(context, atbVar);
        y02.setOrientation(0);
        y02.setGravity(16);
        i3.addView(y02, vxe.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        nf4.v(16.0f, 2131749667, 1, textView4, null);
        cub.X(textView4, i4, atbVar);
        TextView m2 = zo8.m(y02, textView4, vxe.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.p1 = m2;
        m2.setTextSize(1, 16.0f);
        m2.setGravity(16);
        m2.setCompoundDrawablePadding(gl.M(4.0f));
        cub.X(m2, i5, atbVar);
        y02.addView(m2, vxe.t(-2, -1, 16, 0, 0, 14, 0));
        y02.setOnClickListener(new ri3(this, (byte) 24));
        TextView textView5 = new TextView(context);
        this.q1 = textView5;
        textView5.setTextSize(1, 14.0f);
        cub.X(textView5, i6, atbVar);
        i3.addView(textView5, vxe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        o51 i7 = psb.i(24, atbVar, context, true);
        this.r1 = i7;
        i7.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                nj njVar;
                final boolean z3;
                String a0;
                int i8;
                cz4 cz4Var;
                int i9;
                cz4 cz4Var2 = cz4.this;
                if (cz4Var2.r1.e0) {
                    int i10 = i;
                    if (fg7.s1(i10).x2()) {
                        i5.b(i10);
                        return;
                    }
                    j2b u = j2b.u(i10, cz4Var2.w1.a);
                    if (u.e) {
                        njVar = nj.m(u.m());
                    } else {
                        njVar = null;
                    }
                    oj ojVar5 = oj.a;
                    oj ojVar6 = oj.b;
                    if (njVar != null) {
                        long j5 = njVar.b;
                        nj njVar2 = cz4Var2.w1;
                        if (j5 >= njVar2.b) {
                            String str = cz4Var2.j1;
                            long j6 = cz4Var2.k1;
                            String d = njVar2.d();
                            if (cz4Var2.w1.a == ojVar6) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LinearLayout linearLayout = new LinearLayout(cz4Var2.getContext());
                            linearLayout.setOrientation(1);
                            TextView textView6 = new TextView(cz4Var2.getContext());
                            textView6.setText(ue6.M0(2131749669, null));
                            int i11 = etb.j5;
                            nf4.x(textView6, i11, cz4Var2.H0, 1, 20.0f);
                            linearLayout.addView(textView6, vxe.t(-1, -2, 48, 24, 4, 24, 14));
                            TextView textView7 = new TextView(cz4Var2.getContext());
                            cub.X(textView7, i11, cz4Var2.H0);
                            textView7.setTextSize(1, 16.0f);
                            if (cz4Var2.w1.a == ojVar5) {
                                a0 = ue6.a0(null, null, 2131749620, d, bh3.s(j6), str);
                            } else {
                                a0 = ue6.a0(null, null, 2131749619, d, bh3.s(j6), str);
                            }
                            textView7.setText(gl.T2(a0));
                            linearLayout.addView(textView7, vxe.t(-1, -2, 48, 24, 4, 24, 4));
                            lob lobVar = new lob(cz4Var2.getContext(), cz4Var2.H0);
                            final long M1 = fg7.s1(cz4Var2.a).M1(j6);
                            final nj h3 = nj.h(M1, ojVar5);
                            lobVar.g(ue6.M0(2131749641, null), m4b.b1(z3, ue6.a0(null, null, 2131749677, d), 0.8f, null), null, null);
                            int i12 = (M1 > 0L ? 1 : (M1 == 0L ? 0 : -1));
                            if (i12 > 0) {
                                i8 = 0;
                                lobVar.g(ue6.M0(2131749642, null), m4b.b1(false, ue6.a0(null, null, 2131749677, h3.d()), 0.8f, null), null, null);
                            } else {
                                i8 = 0;
                            }
                            lobVar.g(ue6.M0(2131749643, null), ue6.G(cz4Var2.x1 / 3600, "GiftOfferHours", new Object[i8]), null, null);
                            linearLayout.addView(lobVar, vxe.t(-1, -2, 48, 23, 16, 23, 4));
                            oca.B(cz4Var2.a);
                            final long D = oca.D();
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (i12 == 0) {
                                spannableStringBuilder.append((CharSequence) m4b.V0(ue6.a0(null, null, 2131749649, d), z3));
                                cz4Var = cz4Var2;
                                i9 = 0;
                            } else if (z3) {
                                spannableStringBuilder.append(ue6.V(null, null, 2131749648, m4b.V0(ue6.a0(null, null, 2131749647, d), true), m4b.T0(ue6.a0(null, null, 2131749647, h3.d()))));
                                cz4Var = cz4Var2;
                                i9 = 0;
                            } else {
                                cz4Var = cz4Var2;
                                i9 = 0;
                                spannableStringBuilder.append((CharSequence) m4b.T0(ue6.a0(null, null, 2131749649, nj.j(cz4Var2.w1.b + h3.b, ojVar5).d())));
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i9, cz4Var.H0, cz4Var.getContext());
                            alertDialog$Builder.n(linearLayout);
                            final cz4 cz4Var3 = cz4Var;
                            alertDialog$Builder.j(spannableStringBuilder, new ed() {
                                @Override
                                public final void r(hd hdVar, int i13) {
                                    nj njVar3;
                                    nj j7;
                                    long j8 = M1;
                                    int i14 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                                    cz4 cz4Var4 = cz4.this;
                                    if (i14 > 0) {
                                        int i15 = cz4Var4.a;
                                        oj ojVar7 = oj.a;
                                        j2b u2 = j2b.u(i15, ojVar7);
                                        if (u2.e) {
                                            njVar3 = nj.m(u2.m());
                                        } else {
                                            njVar3 = null;
                                        }
                                        if (z3) {
                                            j7 = nj.h(j8, ojVar7);
                                        } else {
                                            j7 = nj.j(cz4Var4.w1.b + h3.b, ojVar7);
                                        }
                                        if (njVar3 == null || njVar3.b < j7.b) {
                                            new c4b(cz4Var4.getContext(), cz4Var4.H0, j7.a(), 14, null, null, cz4Var4.k1).show();
                                            return;
                                        }
                                    }
                                    x01 g = hdVar.g(-1, true, true);
                                    g.d();
                                    TL_payments.TL_sendStarGiftOffer tL_sendStarGiftOffer = new TL_payments.TL_sendStarGiftOffer();
                                    tL_sendStarGiftOffer.price = cz4Var4.w1.q();
                                    tL_sendStarGiftOffer.peer = fg7.s1(cz4Var4.a).j1(cz4Var4.k1);
                                    tL_sendStarGiftOffer.duration = cz4Var4.x1;
                                    tL_sendStarGiftOffer.slug = cz4Var4.i1.slug;
                                    tL_sendStarGiftOffer.random_id = D;
                                    if (i14 > 0) {
                                        tL_sendStarGiftOffer.flags |= 1;
                                        tL_sendStarGiftOffer.allow_paid_stars = j8;
                                    }
                                    ConnectionsManager.getInstance(cz4Var4.a).sendRequestTyped(tL_sendStarGiftOffer, new p(cz4Var4, g, hdVar, (byte) 11));
                                }
                            });
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.Y0 = true;
                            hdVar.show();
                            return;
                        }
                    }
                    nj njVar3 = cz4Var2.w1;
                    oj ojVar7 = njVar3.a;
                    Context context2 = context;
                    atb atbVar2 = atbVar;
                    if (ojVar7 == ojVar5) {
                        new c4b(context2, atbVar2, njVar3.a(), 14, null, null, j).show();
                    } else if (ojVar7 == ojVar6) {
                        new vmb(context2, atbVar2, njVar3, null).show();
                    }
                }
            }
        });
        i3.addView(i7, vxe.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        se0 se0Var = new se0(i, atbVar, context);
        this.h1 = se0Var;
        g4f.a(se0Var);
        se0Var.setOnClickListener(new zy4(this, context, atbVar, (byte) 0));
        this.c.addView(se0Var, vxe.d(-2, -2.0f, 49, 0.0f, (gl.m / gl.p) + 8.0f, 0.0f, 0.0f));
        z0(nj.j(0L, ojVar), false, true, false);
        A0(86400, false);
        editTextBoldCursor.addTextChangedListener(new bz4(this));
    }

    public final void A0(int i, boolean z) {
        if (this.x1 != i) {
            this.x1 = i;
            String G = ue6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.p1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230876).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(etb.v0(etb.o6, this.H0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        y0(z);
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new lj4(this, (byte) 18), 50L);
    }

    public final void y0(boolean z) {
        boolean z2;
        if (this.y1 == 0 && this.w1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        o51 o51Var = this.r1;
        if (o51Var.e0 != z2) {
            o51Var.setEnabled(z2);
            o51Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = o51Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                zo8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            o51Var.setAlpha(f);
        }
    }

    public final void z0(nj njVar, boolean z, boolean z2, boolean z3) {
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
        zn2[] zn2VarArr;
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
        nj njVar3 = this.w1;
        int i8 = this.y1;
        this.y1 = 0;
        if (njVar2 != null) {
            this.w1 = njVar2;
        } else {
            njVar2 = nj.j(0L, njVar3.a);
            this.w1 = njVar2;
            this.y1 |= 1;
        }
        long j = ((nj) ((ni2[]) this.v1.b)[njVar2.a.ordinal()].c).b;
        nj njVar4 = this.w1;
        if (j < njVar4.b) {
            this.y1 |= 4;
        }
        if (!njVar4.l() && ((nj) ((ni2[]) this.v1.b)[this.w1.a.ordinal()].b).b > this.w1.b) {
            this.y1 |= 2;
        }
        if (!z2 && njVar3.a == this.w1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && njVar3.b == this.w1.b) {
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
            vr9 vr9Var = this.v1;
            TextView textView = this.q1;
            EditTextBoldCursor editTextBoldCursor = this.n1;
            zk5 zk5Var = this.l1;
            boolean z9 = false;
            if (zk5Var != null) {
                if (this.w1.a == ojVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                zk5Var.a(i7, z3);
            }
            String s = bh3.s(this.k1);
            oj ojVar3 = this.w1.a;
            if (ojVar3 == ojVar) {
                nm9.q(null, null, 2131749666, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((nj) ((ni2[]) vr9Var.b)[this.w1.a.ordinal()].c).a()).length())});
            } else if (ojVar3 == ojVar2) {
                nm9.q(null, null, 2131749665, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((nj) ((ni2[]) vr9Var.b)[this.w1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.t1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.w1.a == ojVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.w1.a == ojVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.w1.a == ojVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.w1.a == ojVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.w1.a == ojVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.w1.a == ojVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.w1.a == ojVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.w1.a == ojVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            se0 se0Var = this.h1;
            r16 = z9;
            if (se0Var != null) {
                oj ojVar4 = this.w1.a;
                r16 = z9;
                if (se0Var.e != ojVar4) {
                    se0Var.e = ojVar4;
                    se0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.w1.a == ojVar) {
                i = 2131749636;
            } else {
                i = 2131749628;
            }
            this.m1.setText(ue6.M0(i, null));
            vr9 vr9Var2 = this.v1;
            String str = this.j1;
            TextView textView2 = this.o1;
            oj ojVar5 = this.w1.a;
            int i9 = this.y1;
            if ((i9 & 4) != 0) {
                if (ojVar5 == ojVar) {
                    i6 = 2131749634;
                } else {
                    i6 = 2131749626;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((nj) ((ni2[]) vr9Var2.b)[ojVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                nm9.q(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (ojVar5 == ojVar) {
                    i3 = 2131749633;
                } else {
                    i3 = 2131749625;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((nj) ((ni2[]) vr9Var2.b)[ojVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                nm9.q(null, null, i3, objArr2, textView2);
            } else {
                if (ojVar5 == ojVar) {
                    i2 = 2131749635;
                } else {
                    i2 = 2131749627;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                nm9.q(null, null, i2, objArr3, textView2);
            }
            if ((this.y1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = etb.q7;
            } else {
                i4 = etb.y6;
            }
            cub.X(textView2, i4, this.H0);
            EditTextBoldCursor editTextBoldCursor2 = this.n1;
            if (z7) {
                i5 = etb.q7;
            } else {
                i5 = etb.G6;
            }
            cub.X(editTextBoldCursor2, i5, this.H0);
        }
        if (z4 || z5 || z6) {
            nj njVar5 = this.w1;
            if (njVar5.a == ojVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            o51 o51Var = this.r1;
            if (z8) {
                E = njVar5.b();
            } else {
                E = ue6.E(njVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = ue6.a0(null, null, 2131749670, objArr4);
            if (z8) {
                zn2VarArr = this.B1;
            } else {
                zn2VarArr = this.A1;
            }
            o51Var.i(m4b.t1(m4b.Z0(z8, a0, zn2VarArr), z8), z3, true);
            y0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            oj ojVar6 = this.w1.a;
            int i10 = this.a;
            if (ojVar6 == ojVar2) {
                d = fg7.s1(i10).l4.k.i;
            } else {
                d = fg7.s1(i10).l4.B3.i * 1.0E-5d;
            }
            ni0.h();
            sb.append(ni0.f("USD", 2, (long) (this.w1.c() * d * 100.0d), r16));
            this.s1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.w1.b();
            this.n1.setText(b);
            this.n1.setSelection(b.length());
        }
    }
}
