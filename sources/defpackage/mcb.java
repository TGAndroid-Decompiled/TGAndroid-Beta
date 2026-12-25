package defpackage;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.opengl.Matrix;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class mcb extends FrameLayout {
    public final ccb[] H;
    public final bo I;
    public final dcb J;
    public final LinearLayout K;
    public final kp L;
    public final kp M;
    public final yi9 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public u85[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final z6c a;
    public ss5 a0;
    public final lcb b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final xfa[] d;
    public int d0;
    public final xfa e;
    public long e0;
    public final icb f;
    public TLRPC.Document f0;
    public String g0;
    public final gcb h;
    public ArrayList h0;
    public xwc i0;
    public vwc j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final kcb[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public yi9 q0;
    public final f8b r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final ccb[] y;

    public mcb(Context context, final z6c z6cVar) {
        super(context);
        xfa[] xfaVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{d7c.q1(0.08f, -1), d7c.q1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = z6cVar;
        lcb lcbVar = new lcb();
        this.b = lcbVar;
        Drawable e = y50.e(context, 2131231117);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        lcbVar.g = e;
        setBackground(lcbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, eff.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232533);
        imageView.setBackground(new adb(cn.M(24.0f), d7c.q1(0.08f, -1)));
        frameLayout.addView(imageView, eff.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new acb(this, (byte) 0));
        slf.a(imageView);
        ImageView l = pl4.l(context, 2131232111);
        l.setBackground(new adb(cn.M(24.0f), d7c.q1(0.08f, -1)));
        frameLayout.addView(l, eff.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        l.setOnClickListener(new acb(this, (byte) 1));
        slf.a(l);
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(uo6.M0(2131749621, null));
        addView(textView, eff.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, eff.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, eff.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, eff.e(-1, -1, 119));
        f8b f8bVar = new f8b(context);
        this.r = f8bVar;
        f8bVar.setGravity(17);
        f8bVar.setTextSize(1, 13.0f);
        f8bVar.setTextColor(-1);
        frameLayout2.addView(f8bVar, eff.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        k93 k93Var = k93.h;
        layoutTransition.setInterpolator(2, k93Var);
        layoutTransition.setInterpolator(3, k93Var);
        layoutTransition.setInterpolator(0, k93Var);
        layoutTransition.setInterpolator(1, k93Var);
        layoutTransition.setInterpolator(4, k93Var);
        linearLayout.setLayoutTransition(layoutTransition);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        LayoutTransition layoutTransition2 = new LayoutTransition();
        layoutTransition2.setDuration(2, 320L);
        layoutTransition2.setDuration(3, 320L);
        layoutTransition2.setDuration(0, 320L);
        layoutTransition2.setDuration(1, 320L);
        layoutTransition2.setDuration(4, 320L);
        layoutTransition2.setInterpolator(2, k93Var);
        layoutTransition2.setInterpolator(3, k93Var);
        layoutTransition2.setInterpolator(0, k93Var);
        layoutTransition2.setInterpolator(1, k93Var);
        layoutTransition2.setInterpolator(4, k93Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new ccb[4];
        this.H = new ccb[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            ccb[] ccbVarArr = this.y;
            ccb ccbVar = new ccb(context);
            ccbVarArr[i3] = ccbVar;
            linearLayout3.addView(ccbVar, eff.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new acb(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            ccb[] ccbVarArr2 = this.H;
            ccb ccbVar2 = new ccb(context);
            ccbVarArr2[i4] = ccbVar2;
            linearLayout4.addView(ccbVar2, eff.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i4].setOnClickListener(new acb(this, (byte) 3));
        }
        this.n = new kcb[4];
        this.d = new xfa[6];
        int i5 = 0;
        while (true) {
            xfaVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            xfa xfaVar = new xfa(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new adb(cn.M(24.0f), d7c.q1(0.08f, -1)));
            xfaVar.addView(frameLayout5, eff.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
            yg0 yg0Var = new yg0(context);
            yg0Var.setImageResource(2131231615);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.45f;
            }
            yg0Var.setAlpha(f2);
            if (z) {
                i = 42;
            } else {
                i = 64;
            }
            frameLayout5.addView(yg0Var, eff.e(i, i, 17));
            if (z) {
                yg0Var.setTranslationX(cn.M(-4.0f));
                hcb hcbVar = new hcb(context);
                xfaVar.c = hcbVar;
                hcbVar.e = cn.M(37.0f);
                hcbVar.a.setStrokeWidth(cn.O(4.66f));
                frameLayout5.addView(hcbVar, eff.e(90, 90, 17));
                kp kpVar = new kp(context, false, false, false);
                xfaVar.b = kpVar;
                kpVar.getDrawable().r(false, true);
                kpVar.setTypeface(cn.o());
                kpVar.setTextColor(-1);
                kpVar.setTextSize(cn.M(14.0f));
                kpVar.setGravity(17);
                kpVar.setText("0%");
                frameLayout5.addView(kpVar, eff.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            xfaVarArr[i5] = xfaVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = xfaVarArr[5];
        icb icbVar = new icb(context);
        this.f = icbVar;
        icbVar.setVisibility(8);
        icbVar.setAlpha(0.0f);
        addView(icbVar, eff.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        gcb gcbVar = new gcb(context, this.d);
        this.h = gcbVar;
        addView(gcbVar, eff.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        bo boVar = new bo(context);
        this.I = boVar;
        boVar.setTextSize(1, 12.0f);
        boVar.setTypeface(cn.o());
        boVar.setText(cn.I2(uo6.M0(2131749617, null), false, cn.M(1.0f), cn.M(1.0f)));
        boVar.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        boVar.setGravity(17);
        boVar.setTextColor(-1);
        if (this.h0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        boVar.setAlpha(f);
        boVar.setBackground(new adb(cn.M(14.0f), d7c.q1(0.08f, -1)));
        slf.b(boVar, 0.02f, 1.2f);
        this.U.addView(boVar, eff.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        boVar.setOnClickListener(new View.OnClickListener(this) {
            public final mcb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                TL_stars.StarGift starGift;
                TL_stars.StarGift starGift2;
                TL_stars.StarGift starGift3;
                switch (r3) {
                    case 0:
                        mcb mcbVar = this.b;
                        if (mcbVar.I.getAlpha() >= 1.0f && !mcbVar.m0 && !mcbVar.o0 && mcbVar.h0 != null) {
                            new q9b(mcbVar.getContext(), z6cVar, mcbVar.d0, mcbVar.g0, mcbVar.h0, true).show();
                            return;
                        }
                        return;
                    default:
                        mcb mcbVar2 = this.b;
                        LinearLayout linearLayout5 = mcbVar2.K;
                        kcb[] kcbVarArr = mcbVar2.n;
                        if (mcbVar2.getAlpha() >= 1.0f && !mcbVar2.m0) {
                            if (mcbVar2.o0) {
                                mcbVar2.b(mcbVar2.d0, mcbVar2.e0, mcbVar2.f0, mcbVar2.g0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < kcbVarArr.length) {
                                    kcb kcbVar = kcbVarArr[i6];
                                    if (kcbVar != null) {
                                        TL_stars.StarGift starGift5 = kcbVar.r;
                                        if (starGift5 != null) {
                                            starGift3 = starGift5;
                                        } else {
                                            starGift3 = null;
                                        }
                                        if (starGift3 != null) {
                                            if (starGift5 != null) {
                                                starGift4 = starGift5;
                                            }
                                            arrayList.add(starGift4);
                                        }
                                    }
                                    i6++;
                                } else if (!arrayList.isEmpty() && mcbVar2.i0 != null) {
                                    for (kcb kcbVar2 : kcbVarArr) {
                                        if (kcbVar2 != null && kcbVar2.n) {
                                            u51 I = new b61(mcbVar2, z6cVar).I(2131624305, uo6.M0(2131749639, null), uo6.M0(2131749638, null));
                                            y41 y41Var = I.e;
                                            if (y41Var instanceof r51) {
                                                r51 r51Var = (r51) y41Var;
                                                tj6 tj6Var = r51Var.b;
                                                tj6 tj6Var2 = r51Var.c;
                                                tj6Var.setTextSize(1, 15.0f);
                                                tj6Var2.setTextSize(1, 15.0f);
                                                tj6Var.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                                tj6Var2.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                            }
                                            mcb.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = mcbVar2.O;
                                    mcbVar2.m0 = true;
                                    mcbVar2.o0 = false;
                                    ss5 ss5Var = mcbVar2.a0;
                                    if (ss5Var != null) {
                                        ss5Var.f(true);
                                        mcbVar2.a0 = null;
                                    }
                                    textView2.setText("");
                                    mcbVar2.P.setText(uo6.a0(null, null, 2131749642, fc.R0(mcbVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < kcbVarArr.length; i7++) {
                                        kcb kcbVar3 = kcbVarArr[i7];
                                        if (kcbVar3 != null) {
                                            kcbVar3.setClickable(false);
                                            kcb kcbVar4 = kcbVarArr[i7];
                                            TL_stars.StarGift starGift6 = kcbVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                kcbVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < kcbVarArr.length) {
                                            kcb kcbVar5 = kcbVarArr[i8];
                                            if (kcbVar5 != null) {
                                                TL_stars.StarGift starGift7 = kcbVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + uo6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    mcbVar2.U.animate().alpha(0.0f).start();
                                    linearLayout5.animate().alpha(0.0f).start();
                                    mcbVar2.V.animate().alpha(1.0f).start();
                                    mcbVar2.T.animate().alpha(0.25f).start();
                                    mcbVar2.N.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (kcb kcbVar6 : kcbVarArr) {
                                        TL_stars.StarGift starGift8 = kcbVar6.r;
                                        if (starGift8 != null) {
                                            starGift = starGift8;
                                        } else {
                                            starGift = null;
                                        }
                                        if (starGift != null) {
                                            if (starGift8 == null) {
                                                starGift8 = null;
                                            }
                                            arrayList2.add(starGift8);
                                        }
                                    }
                                    mcbVar2.i0.a(arrayList2, new ym7(mcbVar2, arrayList2, (byte) 14), new gab(mcbVar2, (byte) 2));
                                    return;
                                } else {
                                    cn.F3(linearLayout5);
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                        break;
                }
            }
        });
        this.U.addView(this.w, eff.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, eff.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        dcb dcbVar = new dcb();
        this.J = dcbVar;
        linearLayout5.setBackground(dcbVar);
        dcbVar.a(d7c.q1(0.08f, -1), d7c.q1(0.08f, -1));
        slf.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, eff.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new View.OnClickListener(this) {
            public final mcb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                TL_stars.StarGift starGift;
                TL_stars.StarGift starGift2;
                TL_stars.StarGift starGift3;
                switch (r3) {
                    case 0:
                        mcb mcbVar = this.b;
                        if (mcbVar.I.getAlpha() >= 1.0f && !mcbVar.m0 && !mcbVar.o0 && mcbVar.h0 != null) {
                            new q9b(mcbVar.getContext(), z6cVar, mcbVar.d0, mcbVar.g0, mcbVar.h0, true).show();
                            return;
                        }
                        return;
                    default:
                        mcb mcbVar2 = this.b;
                        LinearLayout linearLayout52 = mcbVar2.K;
                        kcb[] kcbVarArr = mcbVar2.n;
                        if (mcbVar2.getAlpha() >= 1.0f && !mcbVar2.m0) {
                            if (mcbVar2.o0) {
                                mcbVar2.b(mcbVar2.d0, mcbVar2.e0, mcbVar2.f0, mcbVar2.g0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < kcbVarArr.length) {
                                    kcb kcbVar = kcbVarArr[i6];
                                    if (kcbVar != null) {
                                        TL_stars.StarGift starGift5 = kcbVar.r;
                                        if (starGift5 != null) {
                                            starGift3 = starGift5;
                                        } else {
                                            starGift3 = null;
                                        }
                                        if (starGift3 != null) {
                                            if (starGift5 != null) {
                                                starGift4 = starGift5;
                                            }
                                            arrayList.add(starGift4);
                                        }
                                    }
                                    i6++;
                                } else if (!arrayList.isEmpty() && mcbVar2.i0 != null) {
                                    for (kcb kcbVar2 : kcbVarArr) {
                                        if (kcbVar2 != null && kcbVar2.n) {
                                            u51 I = new b61(mcbVar2, z6cVar).I(2131624305, uo6.M0(2131749639, null), uo6.M0(2131749638, null));
                                            y41 y41Var = I.e;
                                            if (y41Var instanceof r51) {
                                                r51 r51Var = (r51) y41Var;
                                                tj6 tj6Var = r51Var.b;
                                                tj6 tj6Var2 = r51Var.c;
                                                tj6Var.setTextSize(1, 15.0f);
                                                tj6Var2.setTextSize(1, 15.0f);
                                                tj6Var.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                                tj6Var2.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                            }
                                            mcb.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = mcbVar2.O;
                                    mcbVar2.m0 = true;
                                    mcbVar2.o0 = false;
                                    ss5 ss5Var = mcbVar2.a0;
                                    if (ss5Var != null) {
                                        ss5Var.f(true);
                                        mcbVar2.a0 = null;
                                    }
                                    textView2.setText("");
                                    mcbVar2.P.setText(uo6.a0(null, null, 2131749642, fc.R0(mcbVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < kcbVarArr.length; i7++) {
                                        kcb kcbVar3 = kcbVarArr[i7];
                                        if (kcbVar3 != null) {
                                            kcbVar3.setClickable(false);
                                            kcb kcbVar4 = kcbVarArr[i7];
                                            TL_stars.StarGift starGift6 = kcbVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                kcbVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < kcbVarArr.length) {
                                            kcb kcbVar5 = kcbVarArr[i8];
                                            if (kcbVar5 != null) {
                                                TL_stars.StarGift starGift7 = kcbVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + uo6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    mcbVar2.U.animate().alpha(0.0f).start();
                                    linearLayout52.animate().alpha(0.0f).start();
                                    mcbVar2.V.animate().alpha(1.0f).start();
                                    mcbVar2.T.animate().alpha(0.25f).start();
                                    mcbVar2.N.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (kcb kcbVar6 : kcbVarArr) {
                                        TL_stars.StarGift starGift8 = kcbVar6.r;
                                        if (starGift8 != null) {
                                            starGift = starGift8;
                                        } else {
                                            starGift = null;
                                        }
                                        if (starGift != null) {
                                            if (starGift8 == null) {
                                                starGift8 = null;
                                            }
                                            arrayList2.add(starGift8);
                                        }
                                    }
                                    mcbVar2.i0.a(arrayList2, new ym7(mcbVar2, arrayList2, (byte) 14), new gab(mcbVar2, (byte) 2));
                                    return;
                                } else {
                                    cn.F3(linearLayout52);
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                        break;
                }
            }
        });
        kp kpVar2 = new kp(context, false, false, false);
        this.L = kpVar2;
        kpVar2.setTypeface(cn.o());
        kpVar2.setGravity(17);
        kpVar2.setTextColor(d7c.q1(0.75f, -1));
        kpVar2.setText(uo6.M0(2131749663, null));
        kpVar2.setTextSize(cn.M(14.0f));
        linearLayout5.addView(kpVar2, eff.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        kp kpVar3 = new kp(context, false, false, false);
        this.M = kpVar3;
        kpVar3.getDrawable().r(true, false);
        kpVar3.setGravity(17);
        kpVar3.setTextColor(d7c.q1(0.75f, -1));
        kpVar3.setText(cn.W2(uo6.a0(null, null, 2131749629, "0%")));
        kpVar3.setTextSize(cn.M(12.0f));
        linearLayout5.addView(kpVar3, eff.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.N = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624050, 30, 30, null);
        linearLayout6.addView((View) imageView2, eff.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(cn.o());
        textView2.setGravity(17);
        textView2.setText(uo6.M0(2131749640, null));
        linearLayout6.addView(textView2, eff.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, eff.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(d7c.q1(0.5f, -1));
        textView3.setTypeface(cn.o());
        textView3.setGravity(17);
        TextView m = k09.m(this.V, textView3, eff.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setTypeface(cn.o());
        m.setGravity(17);
        m.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        m.setBackground(new adb(cn.M(14.0f), d7c.q1(0.08f, -1)));
        TextView m2 = k09.m(this.V, m, eff.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        m2.setTextSize(1, 13.0f);
        m2.setTextColor(d7c.q1(0.5f, -1));
        hd9.p(m2, 17, null, 2131749641);
        TextView m3 = k09.m(this.V, m2, eff.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        m3.setText(uo6.M0(2131749654, null));
        m3.setTextColor(-505270);
        m3.setTextSize(1, 20.0f);
        m3.setTypeface(cn.o());
        m3.setGravity(17);
        TextView m4 = k09.m(this.W, m3, eff.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = m4;
        m4.setTextColor(-17253);
        m4.setTextSize(1, 13.0f);
        m4.setGravity(17);
        this.W.addView(m4, eff.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, eff.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(u51 u51Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(cn.M(100.0f));
        y41 y41Var = u51Var.e;
        y41Var.setCustomBackground(gradientDrawable);
        u51Var.l = true;
        y41Var.pillStyle = true;
        y41Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        kcb[] kcbVarArr;
        float f;
        this.d0 = i;
        this.e0 = j;
        this.f0 = document;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            kcbVarArr = this.n;
            if (i2 >= kcbVarArr.length) {
                break;
            }
            kcb kcbVar = kcbVarArr[i2];
            if (kcbVar != null) {
                cn.F2(kcbVar);
            }
            i2++;
        }
        gcb gcbVar = this.h;
        View[] viewArr = gcbVar.a;
        fcb fcbVar = gcbVar.L;
        if (fcbVar != null) {
            fcbVar.e = true;
            fcbVar.l = false;
            fcbVar.a.L = null;
            gcbVar.L = null;
        }
        ValueAnimator valueAnimator = gcbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            gcbVar.K = null;
        }
        gcbVar.J = -1;
        gcbVar.I = 0.0f;
        gcbVar.w.clear();
        gcbVar.x.clear();
        gcbVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            gcbVar.H[i3] = 0.0f;
        }
        gcbVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            gcbVar.addView(viewArr[i4], eff.e(108, 108, 17));
        }
        Matrix.setIdentityM(gcbVar.c, 0);
        gcbVar.e = 0.0f;
        gcbVar.d = 0.0f;
        gcbVar.f = true;
        kcb kcbVar2 = new kcb(getContext());
        kcbVarArr[0] = kcbVar2;
        addView(kcbVar2, eff.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        kcb kcbVar3 = new kcb(getContext());
        kcbVarArr[1] = kcbVar3;
        addView(kcbVar3, eff.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        kcb kcbVar4 = new kcb(getContext());
        kcbVarArr[2] = kcbVar4;
        addView(kcbVar4, eff.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        kcb kcbVar5 = new kcb(getContext());
        kcbVarArr[3] = kcbVar5;
        addView(kcbVar5, eff.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < kcbVarArr.length; i5++) {
            slf.a(kcbVarArr[i5]);
            kcbVarArr[i5].setClickable(true);
            kcbVarArr[i5].setOnClickListener(new acb(this, (byte) 4));
        }
        e(false);
        this.m0 = false;
        FrameLayout frameLayout = this.U;
        frameLayout.animate().cancel();
        frameLayout.setAlpha(1.0f);
        LinearLayout linearLayout = this.K;
        linearLayout.animate().cancel();
        linearLayout.setAlpha(1.0f);
        FrameLayout frameLayout2 = this.V;
        frameLayout2.animate().cancel();
        frameLayout2.setAlpha(0.0f);
        FrameLayout frameLayout3 = this.W;
        frameLayout3.animate().cancel();
        frameLayout3.setAlpha(0.0f);
        FrameLayout frameLayout4 = this.T;
        frameLayout4.animate().cancel();
        frameLayout4.setAlpha(1.0f);
        if (this.s) {
            f = 0.0f;
        } else if (this.h0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        this.I.setAlpha(f);
        icb icbVar = this.f;
        icbVar.setVisibility(8);
        icbVar.setAlpha(0.0f);
        String M0 = uo6.M0(2131749663, null);
        kp kpVar = this.L;
        kpVar.setText(M0);
        kpVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        k55.c(i).j(j, new eq1(this, j, j, (byte) 2));
    }

    public final void c(ccb ccbVar) {
        if (ccbVar.d != null) {
            d(ccbVar, cn.W2(uo6.G(Math.round(ccbVar.f * 100.0f), "GiftCraftBackdropChance", ccbVar.d.name)));
        } else if (ccbVar.e != null) {
            d(ccbVar, cn.W2(uo6.G(Math.round(ccbVar.f * 100.0f), "GiftCraftSymbolChance", ccbVar.e.name)));
        }
    }

    public final void d(ccb ccbVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        ss5 ss5Var = this.a0;
        View view = null;
        if (ss5Var != null) {
            ss5Var.f(true);
            this.a0 = null;
        }
        if (!this.m0 && !this.o0) {
            if (ccbVar.getParent() instanceof View) {
                view = (View) ccbVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = ccbVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = ccbVar.getY() + f2;
            ss5 ss5Var2 = new ss5(getContext(), 3);
            this.a0 = ss5Var2;
            ss5Var2.r(true);
            this.a0.v(spannableStringBuilder);
            ss5 ss5Var3 = this.a0;
            ss5Var3.h = ss5.a(ss5Var3.getText(), this.a0.getTextPaint());
            ss5 ss5Var4 = this.a0;
            ss5Var4.O = Layout.Alignment.ALIGN_CENTER;
            ss5Var4.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
            addView(this.a0, eff.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.a0.setTranslationY(y - cn.M(100.0f));
            this.a0.q(0.0f, ((ccbVar.getWidth() / 2.0f) + x) - cn.M(2.0f));
            this.a0.y();
        }
    }

    public final void e(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mcb.e(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            kcb[] kcbVarArr = this.n;
            if (i >= kcbVarArr.length) {
                return null;
            }
            kcb kcbVar = kcbVarArr[i];
            if (kcbVar != null) {
                TL_stars.StarGift starGift2 = kcbVar.r;
                if (starGift2 != null) {
                    starGift = starGift2;
                } else {
                    starGift = null;
                }
                if (starGift != null) {
                    if (starGift2 == null) {
                        return null;
                    }
                    return starGift2;
                }
            }
            i++;
        }
    }

    public int getGiftsSelectedCount() {
        int i = 0;
        int i2 = 0;
        while (true) {
            kcb[] kcbVarArr = this.n;
            if (i < kcbVarArr.length) {
                kcb kcbVar = kcbVarArr[i];
                if (kcbVar != null) {
                    TL_stars.StarGift starGift = kcbVar.r;
                    if (starGift == null) {
                        starGift = null;
                    }
                    if (starGift != null) {
                        i2++;
                    }
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    public int getGiftsSuccessChance() {
        TL_stars.StarGift starGift;
        int i = 0;
        int i2 = 0;
        while (true) {
            kcb[] kcbVarArr = this.n;
            if (i < kcbVarArr.length) {
                kcb kcbVar = kcbVarArr[i];
                if (kcbVar != null) {
                    TL_stars.StarGift starGift2 = kcbVar.r;
                    if (starGift2 != null) {
                        starGift = starGift2;
                    } else {
                        starGift = null;
                    }
                    if (starGift != null) {
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        i2 += starGift2.craft_chance_permille;
                    }
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new k00(this, (byte) 21));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setOnAddGift(vwc vwcVar) {
        this.j0 = vwcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(xwc xwcVar) {
        this.i0 = xwcVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
