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
public final class fdb extends FrameLayout {
    public final ucb[] H;
    public final zn I;
    public final vcb J;
    public final LinearLayout K;
    public final ip L;
    public final ip M;
    public final tj9 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public r85[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final krd a;
    public ns5 a0;
    public final edb b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final pga[] d;
    public int d0;
    public final pga e;
    public long e0;
    public final bdb f;
    public TLRPC.Document f0;
    public String g0;
    public final zcb h;
    public ArrayList h0;
    public lhe i0;
    public jhe j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final ddb[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public tj9 q0;
    public final x8b r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final ucb[] y;

    public fdb(Context context, final krd krdVar) {
        super(context);
        pga[] pgaVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{ord.q1(0.08f, -1), ord.q1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = krdVar;
        edb edbVar = new edb();
        this.b = edbVar;
        Drawable e = w50.e(context, 2131231117);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        edbVar.g = e;
        setBackground(edbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, tzg.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232533);
        imageView.setBackground(new tdb(an.M(24.0f), ord.q1(0.08f, -1)));
        frameLayout.addView(imageView, tzg.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new rcb(this, (byte) 0));
        m6h.a(imageView);
        ImageView l = kl4.l(context, 2131232111);
        l.setBackground(new tdb(an.M(24.0f), ord.q1(0.08f, -1)));
        frameLayout.addView(l, tzg.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        l.setOnClickListener(new rcb(this, (byte) 1));
        m6h.a(l);
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(qo6.M0(2131749621, null));
        addView(textView, tzg.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, tzg.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, tzg.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, tzg.e(-1, -1, 119));
        x8b x8bVar = new x8b(context);
        this.r = x8bVar;
        x8bVar.setGravity(17);
        x8bVar.setTextSize(1, 13.0f);
        x8bVar.setTextColor(-1);
        frameLayout2.addView(x8bVar, tzg.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        d93 d93Var = d93.h;
        layoutTransition.setInterpolator(2, d93Var);
        layoutTransition.setInterpolator(3, d93Var);
        layoutTransition.setInterpolator(0, d93Var);
        layoutTransition.setInterpolator(1, d93Var);
        layoutTransition.setInterpolator(4, d93Var);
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
        layoutTransition2.setInterpolator(2, d93Var);
        layoutTransition2.setInterpolator(3, d93Var);
        layoutTransition2.setInterpolator(0, d93Var);
        layoutTransition2.setInterpolator(1, d93Var);
        layoutTransition2.setInterpolator(4, d93Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new ucb[4];
        this.H = new ucb[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            ucb[] ucbVarArr = this.y;
            ucb ucbVar = new ucb(context);
            ucbVarArr[i3] = ucbVar;
            linearLayout3.addView(ucbVar, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new rcb(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            ucb[] ucbVarArr2 = this.H;
            ucb ucbVar2 = new ucb(context);
            ucbVarArr2[i4] = ucbVar2;
            linearLayout4.addView(ucbVar2, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i4].setOnClickListener(new rcb(this, (byte) 3));
        }
        this.n = new ddb[4];
        this.d = new pga[6];
        int i5 = 0;
        while (true) {
            pgaVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            pga pgaVar = new pga(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new tdb(an.M(24.0f), ord.q1(0.08f, -1)));
            pgaVar.addView(frameLayout5, tzg.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
            vg0 vg0Var = new vg0(context);
            vg0Var.setImageResource(2131231615);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.45f;
            }
            vg0Var.setAlpha(f2);
            if (z) {
                i = 42;
            } else {
                i = 64;
            }
            frameLayout5.addView(vg0Var, tzg.e(i, i, 17));
            if (z) {
                vg0Var.setTranslationX(an.M(-4.0f));
                adb adbVar = new adb(context);
                pgaVar.c = adbVar;
                adbVar.e = an.M(37.0f);
                adbVar.a.setStrokeWidth(an.O(4.66f));
                frameLayout5.addView(adbVar, tzg.e(90, 90, 17));
                ip ipVar = new ip(context, false, false, false);
                pgaVar.b = ipVar;
                ipVar.getDrawable().r(false, true);
                ipVar.setTypeface(an.o());
                ipVar.setTextColor(-1);
                ipVar.setTextSize(an.M(14.0f));
                ipVar.setGravity(17);
                ipVar.setText("0%");
                frameLayout5.addView(ipVar, tzg.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            pgaVarArr[i5] = pgaVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = pgaVarArr[5];
        bdb bdbVar = new bdb(context);
        this.f = bdbVar;
        bdbVar.setVisibility(8);
        bdbVar.setAlpha(0.0f);
        addView(bdbVar, tzg.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        zcb zcbVar = new zcb(context, this.d);
        this.h = zcbVar;
        addView(zcbVar, tzg.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        zn znVar = new zn(context);
        this.I = znVar;
        znVar.setTextSize(1, 12.0f);
        znVar.setTypeface(an.o());
        znVar.setText(an.J2(qo6.M0(2131749617, null), false, an.M(1.0f), an.M(1.0f)));
        znVar.setPadding(an.M(9.0f), 0, an.M(9.0f), 0);
        znVar.setGravity(17);
        znVar.setTextColor(-1);
        if (this.h0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        znVar.setAlpha(f);
        znVar.setBackground(new tdb(an.M(14.0f), ord.q1(0.08f, -1)));
        m6h.b(znVar, 0.02f, 1.2f);
        this.U.addView(znVar, tzg.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        znVar.setOnClickListener(new View.OnClickListener(this) {
            public final fdb b;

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
                        fdb fdbVar = this.b;
                        if (fdbVar.I.getAlpha() >= 1.0f && !fdbVar.m0 && !fdbVar.o0 && fdbVar.h0 != null) {
                            new iab(fdbVar.getContext(), krdVar, fdbVar.d0, fdbVar.g0, fdbVar.h0, true).show();
                            return;
                        }
                        return;
                    default:
                        fdb fdbVar2 = this.b;
                        LinearLayout linearLayout5 = fdbVar2.K;
                        ddb[] ddbVarArr = fdbVar2.n;
                        if (fdbVar2.getAlpha() >= 1.0f && !fdbVar2.m0) {
                            if (fdbVar2.o0) {
                                fdbVar2.b(fdbVar2.d0, fdbVar2.e0, fdbVar2.f0, fdbVar2.g0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < ddbVarArr.length) {
                                    ddb ddbVar = ddbVarArr[i6];
                                    if (ddbVar != null) {
                                        TL_stars.StarGift starGift5 = ddbVar.r;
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
                                } else if (!arrayList.isEmpty() && fdbVar2.i0 != null) {
                                    for (ddb ddbVar2 : ddbVarArr) {
                                        if (ddbVar2 != null && ddbVar2.n) {
                                            q51 I = new x51(fdbVar2, krdVar).I(2131624305, qo6.M0(2131749639, null), qo6.M0(2131749638, null));
                                            u41 u41Var = I.e;
                                            if (u41Var instanceof n51) {
                                                n51 n51Var = (n51) u41Var;
                                                pj6 pj6Var = n51Var.b;
                                                pj6 pj6Var2 = n51Var.c;
                                                pj6Var.setTextSize(1, 15.0f);
                                                pj6Var2.setTextSize(1, 15.0f);
                                                pj6Var.setPadding(an.M(4.0f), 0, an.M(16.0f), 0);
                                                pj6Var2.setPadding(an.M(4.0f), 0, an.M(16.0f), 0);
                                            }
                                            fdb.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = fdbVar2.O;
                                    fdbVar2.m0 = true;
                                    fdbVar2.o0 = false;
                                    ns5 ns5Var = fdbVar2.a0;
                                    if (ns5Var != null) {
                                        ns5Var.f(true);
                                        fdbVar2.a0 = null;
                                    }
                                    textView2.setText("");
                                    fdbVar2.P.setText(qo6.a0(null, null, 2131749642, fc.R0(fdbVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < ddbVarArr.length; i7++) {
                                        ddb ddbVar3 = ddbVarArr[i7];
                                        if (ddbVar3 != null) {
                                            ddbVar3.setClickable(false);
                                            ddb ddbVar4 = ddbVarArr[i7];
                                            TL_stars.StarGift starGift6 = ddbVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                ddbVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < ddbVarArr.length) {
                                            ddb ddbVar5 = ddbVarArr[i8];
                                            if (ddbVar5 != null) {
                                                TL_stars.StarGift starGift7 = ddbVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + qo6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    fdbVar2.U.animate().alpha(0.0f).start();
                                    linearLayout5.animate().alpha(0.0f).start();
                                    fdbVar2.V.animate().alpha(1.0f).start();
                                    fdbVar2.T.animate().alpha(0.25f).start();
                                    fdbVar2.N.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (ddb ddbVar6 : ddbVarArr) {
                                        TL_stars.StarGift starGift8 = ddbVar6.r;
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
                                    fdbVar2.i0.a(arrayList2, new en7(fdbVar2, arrayList2, (byte) 14), new tcb(fdbVar2, (byte) 0));
                                    return;
                                } else {
                                    an.G3(linearLayout5);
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
        this.U.addView(this.w, tzg.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, tzg.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        vcb vcbVar = new vcb();
        this.J = vcbVar;
        linearLayout5.setBackground(vcbVar);
        vcbVar.a(ord.q1(0.08f, -1), ord.q1(0.08f, -1));
        m6h.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, tzg.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new View.OnClickListener(this) {
            public final fdb b;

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
                        fdb fdbVar = this.b;
                        if (fdbVar.I.getAlpha() >= 1.0f && !fdbVar.m0 && !fdbVar.o0 && fdbVar.h0 != null) {
                            new iab(fdbVar.getContext(), krdVar, fdbVar.d0, fdbVar.g0, fdbVar.h0, true).show();
                            return;
                        }
                        return;
                    default:
                        fdb fdbVar2 = this.b;
                        LinearLayout linearLayout52 = fdbVar2.K;
                        ddb[] ddbVarArr = fdbVar2.n;
                        if (fdbVar2.getAlpha() >= 1.0f && !fdbVar2.m0) {
                            if (fdbVar2.o0) {
                                fdbVar2.b(fdbVar2.d0, fdbVar2.e0, fdbVar2.f0, fdbVar2.g0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < ddbVarArr.length) {
                                    ddb ddbVar = ddbVarArr[i6];
                                    if (ddbVar != null) {
                                        TL_stars.StarGift starGift5 = ddbVar.r;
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
                                } else if (!arrayList.isEmpty() && fdbVar2.i0 != null) {
                                    for (ddb ddbVar2 : ddbVarArr) {
                                        if (ddbVar2 != null && ddbVar2.n) {
                                            q51 I = new x51(fdbVar2, krdVar).I(2131624305, qo6.M0(2131749639, null), qo6.M0(2131749638, null));
                                            u41 u41Var = I.e;
                                            if (u41Var instanceof n51) {
                                                n51 n51Var = (n51) u41Var;
                                                pj6 pj6Var = n51Var.b;
                                                pj6 pj6Var2 = n51Var.c;
                                                pj6Var.setTextSize(1, 15.0f);
                                                pj6Var2.setTextSize(1, 15.0f);
                                                pj6Var.setPadding(an.M(4.0f), 0, an.M(16.0f), 0);
                                                pj6Var2.setPadding(an.M(4.0f), 0, an.M(16.0f), 0);
                                            }
                                            fdb.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = fdbVar2.O;
                                    fdbVar2.m0 = true;
                                    fdbVar2.o0 = false;
                                    ns5 ns5Var = fdbVar2.a0;
                                    if (ns5Var != null) {
                                        ns5Var.f(true);
                                        fdbVar2.a0 = null;
                                    }
                                    textView2.setText("");
                                    fdbVar2.P.setText(qo6.a0(null, null, 2131749642, fc.R0(fdbVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < ddbVarArr.length; i7++) {
                                        ddb ddbVar3 = ddbVarArr[i7];
                                        if (ddbVar3 != null) {
                                            ddbVar3.setClickable(false);
                                            ddb ddbVar4 = ddbVarArr[i7];
                                            TL_stars.StarGift starGift6 = ddbVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                ddbVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < ddbVarArr.length) {
                                            ddb ddbVar5 = ddbVarArr[i8];
                                            if (ddbVar5 != null) {
                                                TL_stars.StarGift starGift7 = ddbVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + qo6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    fdbVar2.U.animate().alpha(0.0f).start();
                                    linearLayout52.animate().alpha(0.0f).start();
                                    fdbVar2.V.animate().alpha(1.0f).start();
                                    fdbVar2.T.animate().alpha(0.25f).start();
                                    fdbVar2.N.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (ddb ddbVar6 : ddbVarArr) {
                                        TL_stars.StarGift starGift8 = ddbVar6.r;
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
                                    fdbVar2.i0.a(arrayList2, new en7(fdbVar2, arrayList2, (byte) 14), new tcb(fdbVar2, (byte) 0));
                                    return;
                                } else {
                                    an.G3(linearLayout52);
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
        ip ipVar2 = new ip(context, false, false, false);
        this.L = ipVar2;
        ipVar2.setTypeface(an.o());
        ipVar2.setGravity(17);
        ipVar2.setTextColor(ord.q1(0.75f, -1));
        ipVar2.setText(qo6.M0(2131749663, null));
        ipVar2.setTextSize(an.M(14.0f));
        linearLayout5.addView(ipVar2, tzg.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        ip ipVar3 = new ip(context, false, false, false);
        this.M = ipVar3;
        ipVar3.getDrawable().r(true, false);
        ipVar3.setGravity(17);
        ipVar3.setTextColor(ord.q1(0.75f, -1));
        ipVar3.setText(an.X2(qo6.a0(null, null, 2131749629, "0%")));
        ipVar3.setTextSize(an.M(12.0f));
        linearLayout5.addView(ipVar3, tzg.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.N = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624050, 30, 30, null);
        linearLayout6.addView((View) imageView2, tzg.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(an.o());
        textView2.setGravity(17);
        textView2.setText(qo6.M0(2131749640, null));
        linearLayout6.addView(textView2, tzg.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, tzg.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(ord.q1(0.5f, -1));
        textView3.setTypeface(an.o());
        textView3.setGravity(17);
        TextView m = g19.m(this.V, textView3, tzg.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setTypeface(an.o());
        m.setGravity(17);
        m.setPadding(an.M(9.0f), 0, an.M(9.0f), 0);
        m.setBackground(new tdb(an.M(14.0f), ord.q1(0.08f, -1)));
        TextView m2 = g19.m(this.V, m, tzg.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        m2.setTextSize(1, 13.0f);
        m2.setTextColor(ord.q1(0.5f, -1));
        de9.p(m2, 17, null, 2131749641);
        TextView m3 = g19.m(this.V, m2, tzg.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        m3.setText(qo6.M0(2131749654, null));
        m3.setTextColor(-505270);
        m3.setTextSize(1, 20.0f);
        m3.setTypeface(an.o());
        m3.setGravity(17);
        TextView m4 = g19.m(this.W, m3, tzg.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = m4;
        m4.setTextColor(-17253);
        m4.setTextSize(1, 13.0f);
        m4.setGravity(17);
        this.W.addView(m4, tzg.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, tzg.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(q51 q51Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(an.M(100.0f));
        u41 u41Var = q51Var.e;
        u41Var.setCustomBackground(gradientDrawable);
        q51Var.l = true;
        u41Var.pillStyle = true;
        u41Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        ddb[] ddbVarArr;
        float f;
        this.d0 = i;
        this.e0 = j;
        this.f0 = document;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            ddbVarArr = this.n;
            if (i2 >= ddbVarArr.length) {
                break;
            }
            ddb ddbVar = ddbVarArr[i2];
            if (ddbVar != null) {
                an.F2(ddbVar);
            }
            i2++;
        }
        zcb zcbVar = this.h;
        View[] viewArr = zcbVar.a;
        ycb ycbVar = zcbVar.L;
        if (ycbVar != null) {
            ycbVar.e = true;
            ycbVar.l = false;
            ycbVar.a.L = null;
            zcbVar.L = null;
        }
        ValueAnimator valueAnimator = zcbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            zcbVar.K = null;
        }
        zcbVar.J = -1;
        zcbVar.I = 0.0f;
        zcbVar.w.clear();
        zcbVar.x.clear();
        zcbVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            zcbVar.H[i3] = 0.0f;
        }
        zcbVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            zcbVar.addView(viewArr[i4], tzg.e(108, 108, 17));
        }
        Matrix.setIdentityM(zcbVar.c, 0);
        zcbVar.e = 0.0f;
        zcbVar.d = 0.0f;
        zcbVar.f = true;
        ddb ddbVar2 = new ddb(getContext());
        ddbVarArr[0] = ddbVar2;
        addView(ddbVar2, tzg.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        ddb ddbVar3 = new ddb(getContext());
        ddbVarArr[1] = ddbVar3;
        addView(ddbVar3, tzg.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        ddb ddbVar4 = new ddb(getContext());
        ddbVarArr[2] = ddbVar4;
        addView(ddbVar4, tzg.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        ddb ddbVar5 = new ddb(getContext());
        ddbVarArr[3] = ddbVar5;
        addView(ddbVar5, tzg.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < ddbVarArr.length; i5++) {
            m6h.a(ddbVarArr[i5]);
            ddbVarArr[i5].setClickable(true);
            ddbVarArr[i5].setOnClickListener(new rcb(this, (byte) 4));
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
        bdb bdbVar = this.f;
        bdbVar.setVisibility(8);
        bdbVar.setAlpha(0.0f);
        String M0 = qo6.M0(2131749663, null);
        ip ipVar = this.L;
        ipVar.setText(M0);
        ipVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        h55.c(i).j(j, new aq1(this, j, j, (byte) 2));
    }

    public final void c(ucb ucbVar) {
        if (ucbVar.d != null) {
            d(ucbVar, an.X2(qo6.G(Math.round(ucbVar.f * 100.0f), "GiftCraftBackdropChance", ucbVar.d.name)));
        } else if (ucbVar.e != null) {
            d(ucbVar, an.X2(qo6.G(Math.round(ucbVar.f * 100.0f), "GiftCraftSymbolChance", ucbVar.e.name)));
        }
    }

    public final void d(ucb ucbVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        ns5 ns5Var = this.a0;
        View view = null;
        if (ns5Var != null) {
            ns5Var.f(true);
            this.a0 = null;
        }
        if (!this.m0 && !this.o0) {
            if (ucbVar.getParent() instanceof View) {
                view = (View) ucbVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = ucbVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = ucbVar.getY() + f2;
            ns5 ns5Var2 = new ns5(getContext(), 3);
            this.a0 = ns5Var2;
            ns5Var2.r(true);
            this.a0.v(spannableStringBuilder);
            ns5 ns5Var3 = this.a0;
            ns5Var3.h = ns5.a(ns5Var3.getText(), this.a0.getTextPaint());
            ns5 ns5Var4 = this.a0;
            ns5Var4.O = Layout.Alignment.ALIGN_CENTER;
            ns5Var4.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
            addView(this.a0, tzg.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.a0.setTranslationY(y - an.M(100.0f));
            this.a0.q(0.0f, ((ucbVar.getWidth() / 2.0f) + x) - an.M(2.0f));
            this.a0.y();
        }
    }

    public final void e(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fdb.e(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            ddb[] ddbVarArr = this.n;
            if (i >= ddbVarArr.length) {
                return null;
            }
            ddb ddbVar = ddbVarArr[i];
            if (ddbVar != null) {
                TL_stars.StarGift starGift2 = ddbVar.r;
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
            ddb[] ddbVarArr = this.n;
            if (i < ddbVarArr.length) {
                ddb ddbVar = ddbVarArr[i];
                if (ddbVar != null) {
                    TL_stars.StarGift starGift = ddbVar.r;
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
            ddb[] ddbVarArr = this.n;
            if (i < ddbVarArr.length) {
                ddb ddbVar = ddbVarArr[i];
                if (ddbVar != null) {
                    TL_stars.StarGift starGift2 = ddbVar.r;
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
        setTag(2131296353, new i00(this, (byte) 21));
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

    public void setOnAddGift(jhe jheVar) {
        this.j0 = jheVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(lhe lheVar) {
        this.i0 = lheVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
