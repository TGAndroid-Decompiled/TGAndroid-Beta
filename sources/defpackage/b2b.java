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
public final class b2b extends FrameLayout {
    public final r1b[] H;
    public final mn I;
    public final s1b J;
    public final LinearLayout K;
    public final vo L;
    public final vo M;
    public final sa9 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public p45[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final wie a;
    public ym5 a0;
    public final a2b b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final i8a[] d;
    public int d0;
    public final i8a e;
    public long e0;
    public final x1b f;
    public TLRPC.Document f0;
    public String g0;
    public final v1b h;
    public ArrayList h0;
    public y7f i0;
    public w7f j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final z1b[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public sa9 q0;
    public final vxa r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final r1b[] y;

    public b2b(Context context, final wie wieVar) {
        super(context);
        i8a[] i8aVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{aje.q1(0.08f, -1), aje.q1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = wieVar;
        a2b a2bVar = new a2b();
        this.b = a2bVar;
        Drawable e = h50.e(context, 2131231117);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        a2bVar.g = e;
        setBackground(a2bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, nqh.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232533);
        imageView.setBackground(new p2b(nm.M(24.0f), aje.q1(0.08f, -1)));
        frameLayout.addView(imageView, nqh.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new p1b(this, (byte) 0));
        cxh.a(imageView);
        ImageView l = rh4.l(context, 2131232111);
        l.setBackground(new p2b(nm.M(24.0f), aje.q1(0.08f, -1)));
        frameLayout.addView(l, nqh.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        l.setOnClickListener(new p1b(this, (byte) 1));
        cxh.a(l);
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(ki6.M0(2131749621, null));
        addView(textView, nqh.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, nqh.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, nqh.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, nqh.e(-1, -1, 119));
        vxa vxaVar = new vxa(context);
        this.r = vxaVar;
        vxaVar.setGravity(17);
        vxaVar.setTextSize(1, 13.0f);
        vxaVar.setTextColor(-1);
        frameLayout2.addView(vxaVar, nqh.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        h63 h63Var = h63.h;
        layoutTransition.setInterpolator(2, h63Var);
        layoutTransition.setInterpolator(3, h63Var);
        layoutTransition.setInterpolator(0, h63Var);
        layoutTransition.setInterpolator(1, h63Var);
        layoutTransition.setInterpolator(4, h63Var);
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
        layoutTransition2.setInterpolator(2, h63Var);
        layoutTransition2.setInterpolator(3, h63Var);
        layoutTransition2.setInterpolator(0, h63Var);
        layoutTransition2.setInterpolator(1, h63Var);
        layoutTransition2.setInterpolator(4, h63Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new r1b[4];
        this.H = new r1b[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            r1b[] r1bVarArr = this.y;
            r1b r1bVar = new r1b(context);
            r1bVarArr[i3] = r1bVar;
            linearLayout3.addView(r1bVar, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new p1b(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            r1b[] r1bVarArr2 = this.H;
            r1b r1bVar2 = new r1b(context);
            r1bVarArr2[i4] = r1bVar2;
            linearLayout4.addView(r1bVar2, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i4].setOnClickListener(new p1b(this, (byte) 3));
        }
        this.n = new z1b[4];
        this.d = new i8a[6];
        int i5 = 0;
        while (true) {
            i8aVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            i8a i8aVar = new i8a(context);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new p2b(nm.M(24.0f), aje.q1(0.08f, -1)));
            i8aVar.addView(frameLayout5, nqh.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
            cg0 cg0Var = new cg0(context);
            cg0Var.setImageResource(2131231615);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.45f;
            }
            cg0Var.setAlpha(f2);
            if (z) {
                i = 42;
            } else {
                i = 64;
            }
            frameLayout5.addView(cg0Var, nqh.e(i, i, 17));
            if (z) {
                cg0Var.setTranslationX(nm.M(-4.0f));
                w1b w1bVar = new w1b(context);
                i8aVar.c = w1bVar;
                w1bVar.e = nm.M(37.0f);
                w1bVar.a.setStrokeWidth(nm.O(4.66f));
                frameLayout5.addView(w1bVar, nqh.e(90, 90, 17));
                vo voVar = new vo(context, false, false, false);
                i8aVar.b = voVar;
                voVar.getDrawable().r(false, true);
                voVar.setTypeface(nm.o());
                voVar.setTextColor(-1);
                voVar.setTextSize(nm.M(14.0f));
                voVar.setGravity(17);
                voVar.setText("0%");
                frameLayout5.addView(voVar, nqh.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            i8aVarArr[i5] = i8aVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = i8aVarArr[5];
        x1b x1bVar = new x1b(context);
        this.f = x1bVar;
        x1bVar.setVisibility(8);
        x1bVar.setAlpha(0.0f);
        addView(x1bVar, nqh.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        v1b v1bVar = new v1b(context, this.d);
        this.h = v1bVar;
        addView(v1bVar, nqh.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        mn mnVar = new mn(context);
        this.I = mnVar;
        mnVar.setTextSize(1, 12.0f);
        mnVar.setTypeface(nm.o());
        mnVar.setText(nm.J2(ki6.M0(2131749617, null), false, nm.M(1.0f), nm.M(1.0f)));
        mnVar.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        mnVar.setGravity(17);
        mnVar.setTextColor(-1);
        if (this.h0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        mnVar.setAlpha(f);
        mnVar.setBackground(new p2b(nm.M(14.0f), aje.q1(0.08f, -1)));
        cxh.b(mnVar, 0.02f, 1.2f);
        this.U.addView(mnVar, nqh.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        mnVar.setOnClickListener(new View.OnClickListener(this) {
            public final b2b b;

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
                        b2b b2bVar = this.b;
                        if (b2bVar.I.getAlpha() >= 1.0f && !b2bVar.m0 && !b2bVar.o0 && b2bVar.h0 != null) {
                            new gza(b2bVar.getContext(), wieVar, b2bVar.d0, b2bVar.g0, b2bVar.h0, true).show();
                            return;
                        }
                        return;
                    default:
                        b2b b2bVar2 = this.b;
                        LinearLayout linearLayout5 = b2bVar2.K;
                        z1b[] z1bVarArr = b2bVar2.n;
                        if (b2bVar2.getAlpha() >= 1.0f && !b2bVar2.m0) {
                            if (b2bVar2.o0) {
                                b2bVar2.b(b2bVar2.d0, b2bVar2.e0, b2bVar2.f0, b2bVar2.g0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < z1bVarArr.length) {
                                    z1b z1bVar = z1bVarArr[i6];
                                    if (z1bVar != null) {
                                        TL_stars.StarGift starGift5 = z1bVar.r;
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
                                } else if (!arrayList.isEmpty() && b2bVar2.i0 != null) {
                                    for (z1b z1bVar2 : z1bVarArr) {
                                        if (z1bVar2 != null && z1bVar2.n) {
                                            n41 I = new u41(b2bVar2, wieVar).I(2131624305, ki6.M0(2131749639, null), ki6.M0(2131749638, null));
                                            s31 s31Var = I.e;
                                            if (s31Var instanceof k41) {
                                                k41 k41Var = (k41) s31Var;
                                                kd6 kd6Var = k41Var.b;
                                                kd6 kd6Var2 = k41Var.c;
                                                kd6Var.setTextSize(1, 15.0f);
                                                kd6Var2.setTextSize(1, 15.0f);
                                                kd6Var.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                                kd6Var2.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                            }
                                            b2b.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = b2bVar2.O;
                                    b2bVar2.m0 = true;
                                    b2bVar2.o0 = false;
                                    ym5 ym5Var = b2bVar2.a0;
                                    if (ym5Var != null) {
                                        ym5Var.f(true);
                                        b2bVar2.a0 = null;
                                    }
                                    textView2.setText("");
                                    b2bVar2.P.setText(ki6.a0(null, null, 2131749642, dc.R0(b2bVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < z1bVarArr.length; i7++) {
                                        z1b z1bVar3 = z1bVarArr[i7];
                                        if (z1bVar3 != null) {
                                            z1bVar3.setClickable(false);
                                            z1b z1bVar4 = z1bVarArr[i7];
                                            TL_stars.StarGift starGift6 = z1bVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                z1bVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < z1bVarArr.length) {
                                            z1b z1bVar5 = z1bVarArr[i8];
                                            if (z1bVar5 != null) {
                                                TL_stars.StarGift starGift7 = z1bVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + ki6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    b2bVar2.U.animate().alpha(0.0f).start();
                                    linearLayout5.animate().alpha(0.0f).start();
                                    b2bVar2.V.animate().alpha(1.0f).start();
                                    b2bVar2.T.animate().alpha(0.25f).start();
                                    b2bVar2.N.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (z1b z1bVar6 : z1bVarArr) {
                                        TL_stars.StarGift starGift8 = z1bVar6.r;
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
                                    b2bVar2.i0.a(arrayList2, new yf7(b2bVar2, arrayList2, (byte) 14), new zya(b2bVar2, (byte) 3));
                                    return;
                                } else {
                                    nm.G3(linearLayout5);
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
        this.U.addView(this.w, nqh.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, nqh.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        s1b s1bVar = new s1b();
        this.J = s1bVar;
        linearLayout5.setBackground(s1bVar);
        s1bVar.a(aje.q1(0.08f, -1), aje.q1(0.08f, -1));
        cxh.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, nqh.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new View.OnClickListener(this) {
            public final b2b b;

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
                        b2b b2bVar = this.b;
                        if (b2bVar.I.getAlpha() >= 1.0f && !b2bVar.m0 && !b2bVar.o0 && b2bVar.h0 != null) {
                            new gza(b2bVar.getContext(), wieVar, b2bVar.d0, b2bVar.g0, b2bVar.h0, true).show();
                            return;
                        }
                        return;
                    default:
                        b2b b2bVar2 = this.b;
                        LinearLayout linearLayout52 = b2bVar2.K;
                        z1b[] z1bVarArr = b2bVar2.n;
                        if (b2bVar2.getAlpha() >= 1.0f && !b2bVar2.m0) {
                            if (b2bVar2.o0) {
                                b2bVar2.b(b2bVar2.d0, b2bVar2.e0, b2bVar2.f0, b2bVar2.g0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < z1bVarArr.length) {
                                    z1b z1bVar = z1bVarArr[i6];
                                    if (z1bVar != null) {
                                        TL_stars.StarGift starGift5 = z1bVar.r;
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
                                } else if (!arrayList.isEmpty() && b2bVar2.i0 != null) {
                                    for (z1b z1bVar2 : z1bVarArr) {
                                        if (z1bVar2 != null && z1bVar2.n) {
                                            n41 I = new u41(b2bVar2, wieVar).I(2131624305, ki6.M0(2131749639, null), ki6.M0(2131749638, null));
                                            s31 s31Var = I.e;
                                            if (s31Var instanceof k41) {
                                                k41 k41Var = (k41) s31Var;
                                                kd6 kd6Var = k41Var.b;
                                                kd6 kd6Var2 = k41Var.c;
                                                kd6Var.setTextSize(1, 15.0f);
                                                kd6Var2.setTextSize(1, 15.0f);
                                                kd6Var.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                                kd6Var2.setPadding(nm.M(4.0f), 0, nm.M(16.0f), 0);
                                            }
                                            b2b.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = b2bVar2.O;
                                    b2bVar2.m0 = true;
                                    b2bVar2.o0 = false;
                                    ym5 ym5Var = b2bVar2.a0;
                                    if (ym5Var != null) {
                                        ym5Var.f(true);
                                        b2bVar2.a0 = null;
                                    }
                                    textView2.setText("");
                                    b2bVar2.P.setText(ki6.a0(null, null, 2131749642, dc.R0(b2bVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < z1bVarArr.length; i7++) {
                                        z1b z1bVar3 = z1bVarArr[i7];
                                        if (z1bVar3 != null) {
                                            z1bVar3.setClickable(false);
                                            z1b z1bVar4 = z1bVarArr[i7];
                                            TL_stars.StarGift starGift6 = z1bVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                z1bVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < z1bVarArr.length) {
                                            z1b z1bVar5 = z1bVarArr[i8];
                                            if (z1bVar5 != null) {
                                                TL_stars.StarGift starGift7 = z1bVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + ki6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    b2bVar2.U.animate().alpha(0.0f).start();
                                    linearLayout52.animate().alpha(0.0f).start();
                                    b2bVar2.V.animate().alpha(1.0f).start();
                                    b2bVar2.T.animate().alpha(0.25f).start();
                                    b2bVar2.N.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (z1b z1bVar6 : z1bVarArr) {
                                        TL_stars.StarGift starGift8 = z1bVar6.r;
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
                                    b2bVar2.i0.a(arrayList2, new yf7(b2bVar2, arrayList2, (byte) 14), new zya(b2bVar2, (byte) 3));
                                    return;
                                } else {
                                    nm.G3(linearLayout52);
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
        vo voVar2 = new vo(context, false, false, false);
        this.L = voVar2;
        voVar2.setTypeface(nm.o());
        voVar2.setGravity(17);
        voVar2.setTextColor(aje.q1(0.75f, -1));
        voVar2.setText(ki6.M0(2131749663, null));
        voVar2.setTextSize(nm.M(14.0f));
        linearLayout5.addView(voVar2, nqh.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        vo voVar3 = new vo(context, false, false, false);
        this.M = voVar3;
        voVar3.getDrawable().r(true, false);
        voVar3.setGravity(17);
        voVar3.setTextColor(aje.q1(0.75f, -1));
        voVar3.setText(nm.X2(ki6.a0(null, null, 2131749629, "0%")));
        voVar3.setTextSize(nm.M(12.0f));
        linearLayout5.addView(voVar3, nqh.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.N = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624050, 30, 30, null);
        linearLayout6.addView((View) imageView2, nqh.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(nm.o());
        textView2.setGravity(17);
        textView2.setText(ki6.M0(2131749640, null));
        linearLayout6.addView(textView2, nqh.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, nqh.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(aje.q1(0.5f, -1));
        textView3.setTypeface(nm.o());
        textView3.setGravity(17);
        TextView m = vs8.m(this.V, textView3, nqh.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setTypeface(nm.o());
        m.setGravity(17);
        m.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        m.setBackground(new p2b(nm.M(14.0f), aje.q1(0.08f, -1)));
        TextView m2 = vs8.m(this.V, m, nqh.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        m2.setTextSize(1, 13.0f);
        m2.setTextColor(aje.q1(0.5f, -1));
        g59.p(m2, 17, null, 2131749641);
        TextView m3 = vs8.m(this.V, m2, nqh.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        m3.setText(ki6.M0(2131749654, null));
        m3.setTextColor(-505270);
        m3.setTextSize(1, 20.0f);
        m3.setTypeface(nm.o());
        m3.setGravity(17);
        TextView m4 = vs8.m(this.W, m3, nqh.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = m4;
        m4.setTextColor(-17253);
        m4.setTextSize(1, 13.0f);
        m4.setGravity(17);
        this.W.addView(m4, nqh.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, nqh.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(n41 n41Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(nm.M(100.0f));
        s31 s31Var = n41Var.e;
        s31Var.setCustomBackground(gradientDrawable);
        n41Var.l = true;
        s31Var.pillStyle = true;
        s31Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        z1b[] z1bVarArr;
        float f;
        this.d0 = i;
        this.e0 = j;
        this.f0 = document;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            z1bVarArr = this.n;
            if (i2 >= z1bVarArr.length) {
                break;
            }
            z1b z1bVar = z1bVarArr[i2];
            if (z1bVar != null) {
                nm.F2(z1bVar);
            }
            i2++;
        }
        v1b v1bVar = this.h;
        View[] viewArr = v1bVar.a;
        u1b u1bVar = v1bVar.L;
        if (u1bVar != null) {
            u1bVar.e = true;
            u1bVar.l = false;
            u1bVar.a.L = null;
            v1bVar.L = null;
        }
        ValueAnimator valueAnimator = v1bVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            v1bVar.K = null;
        }
        v1bVar.J = -1;
        v1bVar.I = 0.0f;
        v1bVar.w.clear();
        v1bVar.x.clear();
        v1bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            v1bVar.H[i3] = 0.0f;
        }
        v1bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            v1bVar.addView(viewArr[i4], nqh.e(108, 108, 17));
        }
        Matrix.setIdentityM(v1bVar.c, 0);
        v1bVar.e = 0.0f;
        v1bVar.d = 0.0f;
        v1bVar.f = true;
        z1b z1bVar2 = new z1b(getContext());
        z1bVarArr[0] = z1bVar2;
        addView(z1bVar2, nqh.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        z1b z1bVar3 = new z1b(getContext());
        z1bVarArr[1] = z1bVar3;
        addView(z1bVar3, nqh.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        z1b z1bVar4 = new z1b(getContext());
        z1bVarArr[2] = z1bVar4;
        addView(z1bVar4, nqh.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        z1b z1bVar5 = new z1b(getContext());
        z1bVarArr[3] = z1bVar5;
        addView(z1bVar5, nqh.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < z1bVarArr.length; i5++) {
            cxh.a(z1bVarArr[i5]);
            z1bVarArr[i5].setClickable(true);
            z1bVarArr[i5].setOnClickListener(new p1b(this, (byte) 4));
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
        x1b x1bVar = this.f;
        x1bVar.setVisibility(8);
        x1bVar.setAlpha(0.0f);
        String M0 = ki6.M0(2131749663, null);
        vo voVar = this.L;
        voVar.setText(M0);
        voVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        g15.c(i).j(j, new po1(this, j, j, (byte) 2));
    }

    public final void c(r1b r1bVar) {
        if (r1bVar.d != null) {
            d(r1bVar, nm.X2(ki6.G(Math.round(r1bVar.f * 100.0f), "GiftCraftBackdropChance", r1bVar.d.name)));
        } else if (r1bVar.e != null) {
            d(r1bVar, nm.X2(ki6.G(Math.round(r1bVar.f * 100.0f), "GiftCraftSymbolChance", r1bVar.e.name)));
        }
    }

    public final void d(r1b r1bVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        ym5 ym5Var = this.a0;
        View view = null;
        if (ym5Var != null) {
            ym5Var.f(true);
            this.a0 = null;
        }
        if (!this.m0 && !this.o0) {
            if (r1bVar.getParent() instanceof View) {
                view = (View) r1bVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = r1bVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = r1bVar.getY() + f2;
            ym5 ym5Var2 = new ym5(getContext(), 3);
            this.a0 = ym5Var2;
            ym5Var2.r(true);
            this.a0.v(spannableStringBuilder);
            ym5 ym5Var3 = this.a0;
            ym5Var3.h = ym5.a(ym5Var3.getText(), this.a0.getTextPaint());
            ym5 ym5Var4 = this.a0;
            ym5Var4.O = Layout.Alignment.ALIGN_CENTER;
            ym5Var4.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
            addView(this.a0, nqh.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.a0.setTranslationY(y - nm.M(100.0f));
            this.a0.q(0.0f, ((r1bVar.getWidth() / 2.0f) + x) - nm.M(2.0f));
            this.a0.y();
        }
    }

    public final void e(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b2b.e(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            z1b[] z1bVarArr = this.n;
            if (i >= z1bVarArr.length) {
                return null;
            }
            z1b z1bVar = z1bVarArr[i];
            if (z1bVar != null) {
                TL_stars.StarGift starGift2 = z1bVar.r;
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
            z1b[] z1bVarArr = this.n;
            if (i < z1bVarArr.length) {
                z1b z1bVar = z1bVarArr[i];
                if (z1bVar != null) {
                    TL_stars.StarGift starGift = z1bVar.r;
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
            z1b[] z1bVarArr = this.n;
            if (i < z1bVarArr.length) {
                z1b z1bVar = z1bVarArr[i];
                if (z1bVar != null) {
                    TL_stars.StarGift starGift2 = z1bVar.r;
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
        setTag(2131296353, new tz(this, (byte) 21));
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

    public void setOnAddGift(w7f w7fVar) {
        this.j0 = w7fVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(y7f y7fVar) {
        this.i0 = y7fVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
