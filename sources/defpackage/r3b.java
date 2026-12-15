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
public final class r3b extends FrameLayout {
    public final h3b[] E;
    public final an F;
    public final i3b G;
    public final LinearLayout H;
    public final jo I;
    public final jo J;
    public final hb9 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public k35[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public vm5 U;
    public final int[] V;
    public final int[] W;
    public final ayb a;
    public int a0;
    public final q3b b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final n7a[] d;
    public String d0;
    public final n7a e;
    public ArrayList e0;
    public final n3b f;
    public umc f0;
    public smc g0;
    public final l3b h;
    public Runnable h0;
    public Runnable i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public Runnable m0;
    public final p3b[] n;
    public hb9 n0;
    public SpannableStringBuilder o0;
    public final lza r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final h3b[] y;

    public r3b(Context context, final ayb aybVar) {
        super(context);
        n7a[] n7aVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{eyb.p1(0.08f, -1), eyb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = aybVar;
        q3b q3bVar = new q3b();
        this.b = q3bVar;
        Drawable e = o40.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        q3bVar.g = e;
        setBackground(q3bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, j3f.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232528);
        imageView.setBackground(new f4b(bm.M(24.0f), eyb.p1(0.08f, -1)));
        frameLayout.addView(imageView, j3f.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new f3b(this, (byte) 0));
        t9f.a(imageView);
        ImageView k = jo4.k(context, 2131232106);
        k.setBackground(new f4b(bm.M(24.0f), eyb.p1(0.08f, -1)));
        frameLayout.addView(k, j3f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new f3b(this, (byte) 1));
        t9f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(ii6.M0(2131749692, null));
        addView(textView, j3f.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, j3f.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, j3f.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, j3f.e(-1, -1, 119));
        lza lzaVar = new lza(context);
        this.r = lzaVar;
        lzaVar.setGravity(17);
        lzaVar.setTextSize(1, 13.0f);
        lzaVar.setTextColor(-1);
        frameLayout2.addView(lzaVar, j3f.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        f73 f73Var = f73.h;
        layoutTransition.setInterpolator(2, f73Var);
        layoutTransition.setInterpolator(3, f73Var);
        layoutTransition.setInterpolator(0, f73Var);
        layoutTransition.setInterpolator(1, f73Var);
        layoutTransition.setInterpolator(4, f73Var);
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
        layoutTransition2.setInterpolator(2, f73Var);
        layoutTransition2.setInterpolator(3, f73Var);
        layoutTransition2.setInterpolator(0, f73Var);
        layoutTransition2.setInterpolator(1, f73Var);
        layoutTransition2.setInterpolator(4, f73Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new h3b[4];
        this.E = new h3b[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            h3b[] h3bVarArr = this.y;
            h3b h3bVar = new h3b(context);
            h3bVarArr[i3] = h3bVar;
            linearLayout3.addView(h3bVar, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new f3b(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            h3b[] h3bVarArr2 = this.E;
            h3b h3bVar2 = new h3b(context);
            h3bVarArr2[i4] = h3bVar2;
            linearLayout4.addView(h3bVar2, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new f3b(this, (byte) 3));
        }
        this.n = new p3b[4];
        this.d = new n7a[6];
        int i5 = 0;
        while (true) {
            n7aVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            n7a n7aVar = new n7a(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new f4b(bm.M(24.0f), eyb.p1(0.08f, -1)));
            n7aVar.addView(frameLayout5, j3f.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
            mf0 mf0Var = new mf0(context);
            mf0Var.setImageResource(2131231612);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.45f;
            }
            mf0Var.setAlpha(f2);
            if (z) {
                i = 42;
            } else {
                i = 64;
            }
            frameLayout5.addView(mf0Var, j3f.e(i, i, 17));
            if (z) {
                mf0Var.setTranslationX(bm.M(-4.0f));
                m3b m3bVar = new m3b(context);
                n7aVar.c = m3bVar;
                m3bVar.e = bm.M(37.0f);
                m3bVar.a.setStrokeWidth(bm.O(4.66f));
                frameLayout5.addView(m3bVar, j3f.e(90, 90, 17));
                jo joVar = new jo(context, false, false, false);
                n7aVar.b = joVar;
                joVar.getDrawable().r(false, true);
                joVar.setTypeface(bm.o());
                joVar.setTextColor(-1);
                joVar.setTextSize(bm.M(14.0f));
                joVar.setGravity(17);
                joVar.setText("0%");
                frameLayout5.addView(joVar, j3f.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            n7aVarArr[i5] = n7aVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = n7aVarArr[5];
        n3b n3bVar = new n3b(context);
        this.f = n3bVar;
        n3bVar.setVisibility(8);
        n3bVar.setAlpha(0.0f);
        addView(n3bVar, j3f.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        l3b l3bVar = new l3b(context, this.d);
        this.h = l3bVar;
        addView(l3bVar, j3f.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.F = anVar;
        anVar.setTextSize(1, 12.0f);
        anVar.setTypeface(bm.o());
        anVar.setText(bm.H2(ii6.M0(2131749688, null), false, bm.M(1.0f), bm.M(1.0f)));
        anVar.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        anVar.setGravity(17);
        anVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        anVar.setAlpha(f);
        anVar.setBackground(new f4b(bm.M(14.0f), eyb.p1(0.08f, -1)));
        t9f.b(anVar, 0.02f, 1.2f);
        this.R.addView(anVar, j3f.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        anVar.setOnClickListener(new View.OnClickListener(this) {
            public final r3b b;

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
                        r3b r3bVar = this.b;
                        if (r3bVar.F.getAlpha() >= 1.0f && !r3bVar.j0 && !r3bVar.l0 && r3bVar.e0 != null) {
                            new y0b(r3bVar.getContext(), aybVar, r3bVar.a0, r3bVar.d0, r3bVar.e0, true).show();
                            return;
                        }
                        return;
                    default:
                        r3b r3bVar2 = this.b;
                        LinearLayout linearLayout5 = r3bVar2.H;
                        p3b[] p3bVarArr = r3bVar2.n;
                        if (r3bVar2.getAlpha() >= 1.0f && !r3bVar2.j0) {
                            if (r3bVar2.l0) {
                                r3bVar2.b(r3bVar2.a0, r3bVar2.b0, r3bVar2.c0, r3bVar2.d0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < p3bVarArr.length) {
                                    p3b p3bVar = p3bVarArr[i6];
                                    if (p3bVar != null) {
                                        TL_stars.StarGift starGift5 = p3bVar.r;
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
                                } else if (!arrayList.isEmpty() && r3bVar2.f0 != null) {
                                    for (p3b p3bVar2 : p3bVarArr) {
                                        if (p3bVar2 != null && p3bVar2.n) {
                                            e41 I = new m41(r3bVar2, aybVar).I(2131624291, ii6.M0(2131749710, null), ii6.M0(2131749709, null));
                                            i31 i31Var = I.e;
                                            if (i31Var instanceof b41) {
                                                b41 b41Var = (b41) i31Var;
                                                gd6 gd6Var = b41Var.b;
                                                gd6 gd6Var2 = b41Var.c;
                                                gd6Var.setTextSize(1, 15.0f);
                                                gd6Var2.setTextSize(1, 15.0f);
                                                gd6Var.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                gd6Var2.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                            }
                                            r3b.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = r3bVar2.L;
                                    r3bVar2.j0 = true;
                                    r3bVar2.l0 = false;
                                    vm5 vm5Var = r3bVar2.U;
                                    if (vm5Var != null) {
                                        vm5Var.f(true);
                                        r3bVar2.U = null;
                                    }
                                    textView2.setText("");
                                    r3bVar2.M.setText(ii6.a0(null, null, 2131749713, fc.K0(r3bVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < p3bVarArr.length; i7++) {
                                        p3b p3bVar3 = p3bVarArr[i7];
                                        if (p3bVar3 != null) {
                                            p3bVar3.setClickable(false);
                                            p3b p3bVar4 = p3bVarArr[i7];
                                            TL_stars.StarGift starGift6 = p3bVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                p3bVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < p3bVarArr.length) {
                                            p3b p3bVar5 = p3bVarArr[i8];
                                            if (p3bVar5 != null) {
                                                TL_stars.StarGift starGift7 = p3bVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + ii6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    r3bVar2.R.animate().alpha(0.0f).start();
                                    linearLayout5.animate().alpha(0.0f).start();
                                    r3bVar2.S.animate().alpha(1.0f).start();
                                    r3bVar2.Q.animate().alpha(0.25f).start();
                                    r3bVar2.K.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (p3b p3bVar6 : p3bVarArr) {
                                        TL_stars.StarGift starGift8 = p3bVar6.r;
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
                                    r3bVar2.f0.a(arrayList2, new ch7(r3bVar2, arrayList2, (byte) 12), new afa(r3bVar2, (byte) 21));
                                    return;
                                } else {
                                    bm.E3(linearLayout5);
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
        this.R.addView(this.w, j3f.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, j3f.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        i3b i3bVar = new i3b();
        this.G = i3bVar;
        linearLayout5.setBackground(i3bVar);
        i3bVar.a(eyb.p1(0.08f, -1), eyb.p1(0.08f, -1));
        t9f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, j3f.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new View.OnClickListener(this) {
            public final r3b b;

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
                        r3b r3bVar = this.b;
                        if (r3bVar.F.getAlpha() >= 1.0f && !r3bVar.j0 && !r3bVar.l0 && r3bVar.e0 != null) {
                            new y0b(r3bVar.getContext(), aybVar, r3bVar.a0, r3bVar.d0, r3bVar.e0, true).show();
                            return;
                        }
                        return;
                    default:
                        r3b r3bVar2 = this.b;
                        LinearLayout linearLayout52 = r3bVar2.H;
                        p3b[] p3bVarArr = r3bVar2.n;
                        if (r3bVar2.getAlpha() >= 1.0f && !r3bVar2.j0) {
                            if (r3bVar2.l0) {
                                r3bVar2.b(r3bVar2.a0, r3bVar2.b0, r3bVar2.c0, r3bVar2.d0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < p3bVarArr.length) {
                                    p3b p3bVar = p3bVarArr[i6];
                                    if (p3bVar != null) {
                                        TL_stars.StarGift starGift5 = p3bVar.r;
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
                                } else if (!arrayList.isEmpty() && r3bVar2.f0 != null) {
                                    for (p3b p3bVar2 : p3bVarArr) {
                                        if (p3bVar2 != null && p3bVar2.n) {
                                            e41 I = new m41(r3bVar2, aybVar).I(2131624291, ii6.M0(2131749710, null), ii6.M0(2131749709, null));
                                            i31 i31Var = I.e;
                                            if (i31Var instanceof b41) {
                                                b41 b41Var = (b41) i31Var;
                                                gd6 gd6Var = b41Var.b;
                                                gd6 gd6Var2 = b41Var.c;
                                                gd6Var.setTextSize(1, 15.0f);
                                                gd6Var2.setTextSize(1, 15.0f);
                                                gd6Var.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                gd6Var2.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                            }
                                            r3b.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = r3bVar2.L;
                                    r3bVar2.j0 = true;
                                    r3bVar2.l0 = false;
                                    vm5 vm5Var = r3bVar2.U;
                                    if (vm5Var != null) {
                                        vm5Var.f(true);
                                        r3bVar2.U = null;
                                    }
                                    textView2.setText("");
                                    r3bVar2.M.setText(ii6.a0(null, null, 2131749713, fc.K0(r3bVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < p3bVarArr.length; i7++) {
                                        p3b p3bVar3 = p3bVarArr[i7];
                                        if (p3bVar3 != null) {
                                            p3bVar3.setClickable(false);
                                            p3b p3bVar4 = p3bVarArr[i7];
                                            TL_stars.StarGift starGift6 = p3bVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                p3bVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < p3bVarArr.length) {
                                            p3b p3bVar5 = p3bVarArr[i8];
                                            if (p3bVar5 != null) {
                                                TL_stars.StarGift starGift7 = p3bVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + ii6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    r3bVar2.R.animate().alpha(0.0f).start();
                                    linearLayout52.animate().alpha(0.0f).start();
                                    r3bVar2.S.animate().alpha(1.0f).start();
                                    r3bVar2.Q.animate().alpha(0.25f).start();
                                    r3bVar2.K.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (p3b p3bVar6 : p3bVarArr) {
                                        TL_stars.StarGift starGift8 = p3bVar6.r;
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
                                    r3bVar2.f0.a(arrayList2, new ch7(r3bVar2, arrayList2, (byte) 12), new afa(r3bVar2, (byte) 21));
                                    return;
                                } else {
                                    bm.E3(linearLayout52);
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
        jo joVar2 = new jo(context, false, false, false);
        this.I = joVar2;
        joVar2.setTypeface(bm.o());
        joVar2.setGravity(17);
        joVar2.setTextColor(eyb.p1(0.75f, -1));
        joVar2.setText(ii6.M0(2131749734, null));
        joVar2.setTextSize(bm.M(14.0f));
        linearLayout5.addView(joVar2, j3f.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        jo joVar3 = new jo(context, false, false, false);
        this.J = joVar3;
        joVar3.getDrawable().r(true, false);
        joVar3.setGravity(17);
        joVar3.setTextColor(eyb.p1(0.75f, -1));
        joVar3.setText(bm.V2(ii6.a0(null, null, 2131749700, "0%")));
        joVar3.setTextSize(bm.M(12.0f));
        linearLayout5.addView(joVar3, j3f.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624037, 30, 30, null);
        linearLayout6.addView((View) imageView2, j3f.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setGravity(17);
        textView2.setText(ii6.M0(2131749711, null));
        linearLayout6.addView(textView2, j3f.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, j3f.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(eyb.p1(0.5f, -1));
        textView3.setTypeface(bm.o());
        textView3.setGravity(17);
        TextView l = dt8.l(this.S, textView3, j3f.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setGravity(17);
        l.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        l.setBackground(new f4b(bm.M(14.0f), eyb.p1(0.08f, -1)));
        TextView l2 = dt8.l(this.S, l, j3f.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(eyb.p1(0.5f, -1));
        qs9.p(l2, 17, null, 2131749712);
        TextView l3 = dt8.l(this.S, l2, j3f.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(ii6.M0(2131749725, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(bm.o());
        l3.setGravity(17);
        TextView l4 = dt8.l(this.T, l3, j3f.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, j3f.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, j3f.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.P = null;
        e(true);
    }

    public static void a(e41 e41Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(bm.M(100.0f));
        i31 i31Var = e41Var.e;
        i31Var.setCustomBackground(gradientDrawable);
        e41Var.l = true;
        i31Var.pillStyle = true;
        i31Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        p3b[] p3bVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.j0 = false;
        this.l0 = false;
        int i2 = 0;
        while (true) {
            p3bVarArr = this.n;
            if (i2 >= p3bVarArr.length) {
                break;
            }
            p3b p3bVar = p3bVarArr[i2];
            if (p3bVar != null) {
                bm.E2(p3bVar);
            }
            i2++;
        }
        l3b l3bVar = this.h;
        View[] viewArr = l3bVar.a;
        k3b k3bVar = l3bVar.I;
        if (k3bVar != null) {
            k3bVar.e = true;
            k3bVar.l = false;
            k3bVar.a.I = null;
            l3bVar.I = null;
        }
        ValueAnimator valueAnimator = l3bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            l3bVar.H = null;
        }
        l3bVar.G = -1;
        l3bVar.F = 0.0f;
        l3bVar.w.clear();
        l3bVar.x.clear();
        l3bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            l3bVar.E[i3] = 0.0f;
        }
        l3bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            l3bVar.addView(viewArr[i4], j3f.e(108, 108, 17));
        }
        Matrix.setIdentityM(l3bVar.c, 0);
        l3bVar.e = 0.0f;
        l3bVar.d = 0.0f;
        l3bVar.f = true;
        p3b p3bVar2 = new p3b(getContext());
        p3bVarArr[0] = p3bVar2;
        addView(p3bVar2, j3f.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        p3b p3bVar3 = new p3b(getContext());
        p3bVarArr[1] = p3bVar3;
        addView(p3bVar3, j3f.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        p3b p3bVar4 = new p3b(getContext());
        p3bVarArr[2] = p3bVar4;
        addView(p3bVar4, j3f.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        p3b p3bVar5 = new p3b(getContext());
        p3bVarArr[3] = p3bVar5;
        addView(p3bVar5, j3f.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < p3bVarArr.length; i5++) {
            t9f.a(p3bVarArr[i5]);
            p3bVarArr[i5].setClickable(true);
            p3bVarArr[i5].setOnClickListener(new f3b(this, (byte) 4));
        }
        e(false);
        this.j0 = false;
        FrameLayout frameLayout = this.R;
        frameLayout.animate().cancel();
        frameLayout.setAlpha(1.0f);
        LinearLayout linearLayout = this.H;
        linearLayout.animate().cancel();
        linearLayout.setAlpha(1.0f);
        FrameLayout frameLayout2 = this.S;
        frameLayout2.animate().cancel();
        frameLayout2.setAlpha(0.0f);
        FrameLayout frameLayout3 = this.T;
        frameLayout3.animate().cancel();
        frameLayout3.setAlpha(0.0f);
        FrameLayout frameLayout4 = this.Q;
        frameLayout4.animate().cancel();
        frameLayout4.setAlpha(1.0f);
        if (this.s) {
            f = 0.0f;
        } else if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        this.F.setAlpha(f);
        n3b n3bVar = this.f;
        n3bVar.setVisibility(8);
        n3bVar.setAlpha(0.0f);
        String M0 = ii6.M0(2131749734, null);
        jo joVar = this.I;
        joVar.setText(M0);
        joVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        f05.c(i).j(j, new no1(this, j, j, (byte) 2));
    }

    public final void c(h3b h3bVar) {
        if (h3bVar.d != null) {
            d(h3bVar, bm.V2(ii6.G(Math.round(h3bVar.f * 100.0f), "GiftCraftBackdropChance", h3bVar.d.name)));
        } else if (h3bVar.e != null) {
            d(h3bVar, bm.V2(ii6.G(Math.round(h3bVar.f * 100.0f), "GiftCraftSymbolChance", h3bVar.e.name)));
        }
    }

    public final void d(h3b h3bVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        vm5 vm5Var = this.U;
        View view = null;
        if (vm5Var != null) {
            vm5Var.f(true);
            this.U = null;
        }
        if (!this.j0 && !this.l0) {
            if (h3bVar.getParent() instanceof View) {
                view = (View) h3bVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = h3bVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = h3bVar.getY() + f2;
            vm5 vm5Var2 = new vm5(getContext(), 3);
            this.U = vm5Var2;
            vm5Var2.q(true);
            this.U.u(spannableStringBuilder);
            vm5 vm5Var3 = this.U;
            vm5Var3.h = vm5.a(vm5Var3.getText(), this.U.getTextPaint());
            vm5 vm5Var4 = this.U;
            vm5Var4.L = Layout.Alignment.ALIGN_CENTER;
            vm5Var4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
            addView(this.U, j3f.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - bm.M(100.0f));
            this.U.p(0.0f, ((h3bVar.getWidth() / 2.0f) + x) - bm.M(2.0f));
            this.U.w();
        }
    }

    public final void e(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r3b.e(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            p3b[] p3bVarArr = this.n;
            if (i >= p3bVarArr.length) {
                return null;
            }
            p3b p3bVar = p3bVarArr[i];
            if (p3bVar != null) {
                TL_stars.StarGift starGift2 = p3bVar.r;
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
            p3b[] p3bVarArr = this.n;
            if (i < p3bVarArr.length) {
                p3b p3bVar = p3bVarArr[i];
                if (p3bVar != null) {
                    TL_stars.StarGift starGift = p3bVar.r;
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
            p3b[] p3bVarArr = this.n;
            if (i < p3bVarArr.length) {
                p3b p3bVar = p3bVarArr[i];
                if (p3bVar != null) {
                    TL_stars.StarGift starGift2 = p3bVar.r;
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
        setTag(2131296353, new dz(this, (byte) 20));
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

    public void setOnAddGift(smc smcVar) {
        this.g0 = smcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(umc umcVar) {
        this.f0 = umcVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.i0 = runnable;
    }
}
