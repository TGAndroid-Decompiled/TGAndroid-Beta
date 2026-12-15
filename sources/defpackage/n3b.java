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
public final class n3b extends FrameLayout {
    public final d3b[] E;
    public final an F;
    public final e3b G;
    public final LinearLayout H;
    public final jo I;
    public final jo J;
    public final db9 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public h35[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public sm5 U;
    public final int[] V;
    public final int[] W;
    public final rxb a;
    public int a0;
    public final m3b b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final j7a[] d;
    public String d0;
    public final j7a e;
    public ArrayList e0;
    public final j3b f;
    public lmc f0;
    public jmc g0;
    public final h3b h;
    public Runnable h0;
    public Runnable i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public Runnable m0;
    public final l3b[] n;
    public db9 n0;
    public SpannableStringBuilder o0;
    public final hza r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final d3b[] y;

    public n3b(Context context, final rxb rxbVar) {
        super(context);
        j7a[] j7aVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{vxb.p1(0.08f, -1), vxb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = rxbVar;
        m3b m3bVar = new m3b();
        this.b = m3bVar;
        Drawable e = o40.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        m3bVar.g = e;
        setBackground(m3bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, x2f.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232528);
        imageView.setBackground(new b4b(bm.M(24.0f), vxb.p1(0.08f, -1)));
        frameLayout.addView(imageView, x2f.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new b3b(this, (byte) 0));
        h9f.a(imageView);
        ImageView k = go4.k(context, 2131232106);
        k.setBackground(new b4b(bm.M(24.0f), vxb.p1(0.08f, -1)));
        frameLayout.addView(k, x2f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new b3b(this, (byte) 1));
        h9f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(fi6.M0(2131749692, null));
        addView(textView, x2f.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, x2f.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, x2f.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, x2f.e(-1, -1, 119));
        hza hzaVar = new hza(context);
        this.r = hzaVar;
        hzaVar.setGravity(17);
        hzaVar.setTextSize(1, 13.0f);
        hzaVar.setTextColor(-1);
        frameLayout2.addView(hzaVar, x2f.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        this.y = new d3b[4];
        this.E = new d3b[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            d3b[] d3bVarArr = this.y;
            d3b d3bVar = new d3b(context);
            d3bVarArr[i3] = d3bVar;
            linearLayout3.addView(d3bVar, x2f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new b3b(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            d3b[] d3bVarArr2 = this.E;
            d3b d3bVar2 = new d3b(context);
            d3bVarArr2[i4] = d3bVar2;
            linearLayout4.addView(d3bVar2, x2f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new b3b(this, (byte) 3));
        }
        this.n = new l3b[4];
        this.d = new j7a[6];
        int i5 = 0;
        while (true) {
            j7aVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            j7a j7aVar = new j7a(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new b4b(bm.M(24.0f), vxb.p1(0.08f, -1)));
            j7aVar.addView(frameLayout5, x2f.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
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
            frameLayout5.addView(mf0Var, x2f.e(i, i, 17));
            if (z) {
                mf0Var.setTranslationX(bm.M(-4.0f));
                i3b i3bVar = new i3b(context);
                j7aVar.c = i3bVar;
                i3bVar.e = bm.M(37.0f);
                i3bVar.a.setStrokeWidth(bm.O(4.66f));
                frameLayout5.addView(i3bVar, x2f.e(90, 90, 17));
                jo joVar = new jo(context, false, false, false);
                j7aVar.b = joVar;
                joVar.getDrawable().r(false, true);
                joVar.setTypeface(bm.o());
                joVar.setTextColor(-1);
                joVar.setTextSize(bm.M(14.0f));
                joVar.setGravity(17);
                joVar.setText("0%");
                frameLayout5.addView(joVar, x2f.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            j7aVarArr[i5] = j7aVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = j7aVarArr[5];
        j3b j3bVar = new j3b(context);
        this.f = j3bVar;
        j3bVar.setVisibility(8);
        j3bVar.setAlpha(0.0f);
        addView(j3bVar, x2f.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        h3b h3bVar = new h3b(context, this.d);
        this.h = h3bVar;
        addView(h3bVar, x2f.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.F = anVar;
        anVar.setTextSize(1, 12.0f);
        anVar.setTypeface(bm.o());
        anVar.setText(bm.H2(fi6.M0(2131749688, null), false, bm.M(1.0f), bm.M(1.0f)));
        anVar.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        anVar.setGravity(17);
        anVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        anVar.setAlpha(f);
        anVar.setBackground(new b4b(bm.M(14.0f), vxb.p1(0.08f, -1)));
        h9f.b(anVar, 0.02f, 1.2f);
        this.R.addView(anVar, x2f.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        anVar.setOnClickListener(new View.OnClickListener(this) {
            public final n3b b;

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
                        n3b n3bVar = this.b;
                        if (n3bVar.F.getAlpha() >= 1.0f && !n3bVar.j0 && !n3bVar.l0 && n3bVar.e0 != null) {
                            new u0b(n3bVar.getContext(), rxbVar, n3bVar.a0, n3bVar.d0, n3bVar.e0, true).show();
                            return;
                        }
                        return;
                    default:
                        n3b n3bVar2 = this.b;
                        LinearLayout linearLayout5 = n3bVar2.H;
                        l3b[] l3bVarArr = n3bVar2.n;
                        if (n3bVar2.getAlpha() >= 1.0f && !n3bVar2.j0) {
                            if (n3bVar2.l0) {
                                n3bVar2.b(n3bVar2.a0, n3bVar2.b0, n3bVar2.c0, n3bVar2.d0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < l3bVarArr.length) {
                                    l3b l3bVar = l3bVarArr[i6];
                                    if (l3bVar != null) {
                                        TL_stars.StarGift starGift5 = l3bVar.r;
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
                                } else if (!arrayList.isEmpty() && n3bVar2.f0 != null) {
                                    for (l3b l3bVar2 : l3bVarArr) {
                                        if (l3bVar2 != null && l3bVar2.n) {
                                            e41 I = new m41(n3bVar2, rxbVar).I(2131624291, fi6.M0(2131749710, null), fi6.M0(2131749709, null));
                                            i31 i31Var = I.e;
                                            if (i31Var instanceof b41) {
                                                b41 b41Var = (b41) i31Var;
                                                dd6 dd6Var = b41Var.b;
                                                dd6 dd6Var2 = b41Var.c;
                                                dd6Var.setTextSize(1, 15.0f);
                                                dd6Var2.setTextSize(1, 15.0f);
                                                dd6Var.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                dd6Var2.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                            }
                                            n3b.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = n3bVar2.L;
                                    n3bVar2.j0 = true;
                                    n3bVar2.l0 = false;
                                    sm5 sm5Var = n3bVar2.U;
                                    if (sm5Var != null) {
                                        sm5Var.f(true);
                                        n3bVar2.U = null;
                                    }
                                    textView2.setText("");
                                    n3bVar2.M.setText(fi6.a0(null, null, 2131749713, fc.K0(n3bVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < l3bVarArr.length; i7++) {
                                        l3b l3bVar3 = l3bVarArr[i7];
                                        if (l3bVar3 != null) {
                                            l3bVar3.setClickable(false);
                                            l3b l3bVar4 = l3bVarArr[i7];
                                            TL_stars.StarGift starGift6 = l3bVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                l3bVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < l3bVarArr.length) {
                                            l3b l3bVar5 = l3bVarArr[i8];
                                            if (l3bVar5 != null) {
                                                TL_stars.StarGift starGift7 = l3bVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + fi6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    n3bVar2.R.animate().alpha(0.0f).start();
                                    linearLayout5.animate().alpha(0.0f).start();
                                    n3bVar2.S.animate().alpha(1.0f).start();
                                    n3bVar2.Q.animate().alpha(0.25f).start();
                                    n3bVar2.K.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (l3b l3bVar6 : l3bVarArr) {
                                        TL_stars.StarGift starGift8 = l3bVar6.r;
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
                                    n3bVar2.f0.a(arrayList2, new yg7(n3bVar2, arrayList2, (byte) 12), new wea(n3bVar2, (byte) 21));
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
        this.R.addView(this.w, x2f.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, x2f.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        e3b e3bVar = new e3b();
        this.G = e3bVar;
        linearLayout5.setBackground(e3bVar);
        e3bVar.a(vxb.p1(0.08f, -1), vxb.p1(0.08f, -1));
        h9f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, x2f.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new View.OnClickListener(this) {
            public final n3b b;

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
                        n3b n3bVar = this.b;
                        if (n3bVar.F.getAlpha() >= 1.0f && !n3bVar.j0 && !n3bVar.l0 && n3bVar.e0 != null) {
                            new u0b(n3bVar.getContext(), rxbVar, n3bVar.a0, n3bVar.d0, n3bVar.e0, true).show();
                            return;
                        }
                        return;
                    default:
                        n3b n3bVar2 = this.b;
                        LinearLayout linearLayout52 = n3bVar2.H;
                        l3b[] l3bVarArr = n3bVar2.n;
                        if (n3bVar2.getAlpha() >= 1.0f && !n3bVar2.j0) {
                            if (n3bVar2.l0) {
                                n3bVar2.b(n3bVar2.a0, n3bVar2.b0, n3bVar2.c0, n3bVar2.d0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < l3bVarArr.length) {
                                    l3b l3bVar = l3bVarArr[i6];
                                    if (l3bVar != null) {
                                        TL_stars.StarGift starGift5 = l3bVar.r;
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
                                } else if (!arrayList.isEmpty() && n3bVar2.f0 != null) {
                                    for (l3b l3bVar2 : l3bVarArr) {
                                        if (l3bVar2 != null && l3bVar2.n) {
                                            e41 I = new m41(n3bVar2, rxbVar).I(2131624291, fi6.M0(2131749710, null), fi6.M0(2131749709, null));
                                            i31 i31Var = I.e;
                                            if (i31Var instanceof b41) {
                                                b41 b41Var = (b41) i31Var;
                                                dd6 dd6Var = b41Var.b;
                                                dd6 dd6Var2 = b41Var.c;
                                                dd6Var.setTextSize(1, 15.0f);
                                                dd6Var2.setTextSize(1, 15.0f);
                                                dd6Var.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                dd6Var2.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                            }
                                            n3b.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = n3bVar2.L;
                                    n3bVar2.j0 = true;
                                    n3bVar2.l0 = false;
                                    sm5 sm5Var = n3bVar2.U;
                                    if (sm5Var != null) {
                                        sm5Var.f(true);
                                        n3bVar2.U = null;
                                    }
                                    textView2.setText("");
                                    n3bVar2.M.setText(fi6.a0(null, null, 2131749713, fc.K0(n3bVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < l3bVarArr.length; i7++) {
                                        l3b l3bVar3 = l3bVarArr[i7];
                                        if (l3bVar3 != null) {
                                            l3bVar3.setClickable(false);
                                            l3b l3bVar4 = l3bVarArr[i7];
                                            TL_stars.StarGift starGift6 = l3bVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                l3bVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < l3bVarArr.length) {
                                            l3b l3bVar5 = l3bVarArr[i8];
                                            if (l3bVar5 != null) {
                                                TL_stars.StarGift starGift7 = l3bVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + fi6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    n3bVar2.R.animate().alpha(0.0f).start();
                                    linearLayout52.animate().alpha(0.0f).start();
                                    n3bVar2.S.animate().alpha(1.0f).start();
                                    n3bVar2.Q.animate().alpha(0.25f).start();
                                    n3bVar2.K.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (l3b l3bVar6 : l3bVarArr) {
                                        TL_stars.StarGift starGift8 = l3bVar6.r;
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
                                    n3bVar2.f0.a(arrayList2, new yg7(n3bVar2, arrayList2, (byte) 12), new wea(n3bVar2, (byte) 21));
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
        joVar2.setTextColor(vxb.p1(0.75f, -1));
        joVar2.setText(fi6.M0(2131749734, null));
        joVar2.setTextSize(bm.M(14.0f));
        linearLayout5.addView(joVar2, x2f.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        jo joVar3 = new jo(context, false, false, false);
        this.J = joVar3;
        joVar3.getDrawable().r(true, false);
        joVar3.setGravity(17);
        joVar3.setTextColor(vxb.p1(0.75f, -1));
        joVar3.setText(bm.V2(fi6.a0(null, null, 2131749700, "0%")));
        joVar3.setTextSize(bm.M(12.0f));
        linearLayout5.addView(joVar3, x2f.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624037, 30, 30, null);
        linearLayout6.addView((View) imageView2, x2f.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setGravity(17);
        textView2.setText(fi6.M0(2131749711, null));
        linearLayout6.addView(textView2, x2f.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, x2f.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(vxb.p1(0.5f, -1));
        textView3.setTypeface(bm.o());
        textView3.setGravity(17);
        TextView l = zs8.l(this.S, textView3, x2f.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setGravity(17);
        l.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        l.setBackground(new b4b(bm.M(14.0f), vxb.p1(0.08f, -1)));
        TextView l2 = zs8.l(this.S, l, x2f.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(vxb.p1(0.5f, -1));
        ms9.p(l2, 17, null, 2131749712);
        TextView l3 = zs8.l(this.S, l2, x2f.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(fi6.M0(2131749725, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(bm.o());
        l3.setGravity(17);
        TextView l4 = zs8.l(this.T, l3, x2f.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, x2f.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, x2f.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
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
        l3b[] l3bVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.j0 = false;
        this.l0 = false;
        int i2 = 0;
        while (true) {
            l3bVarArr = this.n;
            if (i2 >= l3bVarArr.length) {
                break;
            }
            l3b l3bVar = l3bVarArr[i2];
            if (l3bVar != null) {
                bm.E2(l3bVar);
            }
            i2++;
        }
        h3b h3bVar = this.h;
        View[] viewArr = h3bVar.a;
        g3b g3bVar = h3bVar.I;
        if (g3bVar != null) {
            g3bVar.e = true;
            g3bVar.l = false;
            g3bVar.a.I = null;
            h3bVar.I = null;
        }
        ValueAnimator valueAnimator = h3bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            h3bVar.H = null;
        }
        h3bVar.G = -1;
        h3bVar.F = 0.0f;
        h3bVar.w.clear();
        h3bVar.x.clear();
        h3bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            h3bVar.E[i3] = 0.0f;
        }
        h3bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            h3bVar.addView(viewArr[i4], x2f.e(108, 108, 17));
        }
        Matrix.setIdentityM(h3bVar.c, 0);
        h3bVar.e = 0.0f;
        h3bVar.d = 0.0f;
        h3bVar.f = true;
        l3b l3bVar2 = new l3b(getContext());
        l3bVarArr[0] = l3bVar2;
        addView(l3bVar2, x2f.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        l3b l3bVar3 = new l3b(getContext());
        l3bVarArr[1] = l3bVar3;
        addView(l3bVar3, x2f.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        l3b l3bVar4 = new l3b(getContext());
        l3bVarArr[2] = l3bVar4;
        addView(l3bVar4, x2f.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        l3b l3bVar5 = new l3b(getContext());
        l3bVarArr[3] = l3bVar5;
        addView(l3bVar5, x2f.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < l3bVarArr.length; i5++) {
            h9f.a(l3bVarArr[i5]);
            l3bVarArr[i5].setClickable(true);
            l3bVarArr[i5].setOnClickListener(new b3b(this, (byte) 4));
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
        j3b j3bVar = this.f;
        j3bVar.setVisibility(8);
        j3bVar.setAlpha(0.0f);
        String M0 = fi6.M0(2131749734, null);
        jo joVar = this.I;
        joVar.setText(M0);
        joVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        c05.c(i).j(j, new no1(this, j, j, (byte) 2));
    }

    public final void c(d3b d3bVar) {
        if (d3bVar.d != null) {
            d(d3bVar, bm.V2(fi6.G(Math.round(d3bVar.f * 100.0f), "GiftCraftBackdropChance", d3bVar.d.name)));
        } else if (d3bVar.e != null) {
            d(d3bVar, bm.V2(fi6.G(Math.round(d3bVar.f * 100.0f), "GiftCraftSymbolChance", d3bVar.e.name)));
        }
    }

    public final void d(d3b d3bVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        sm5 sm5Var = this.U;
        View view = null;
        if (sm5Var != null) {
            sm5Var.f(true);
            this.U = null;
        }
        if (!this.j0 && !this.l0) {
            if (d3bVar.getParent() instanceof View) {
                view = (View) d3bVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = d3bVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = d3bVar.getY() + f2;
            sm5 sm5Var2 = new sm5(getContext(), 3);
            this.U = sm5Var2;
            sm5Var2.q(true);
            this.U.u(spannableStringBuilder);
            sm5 sm5Var3 = this.U;
            sm5Var3.h = sm5.a(sm5Var3.getText(), this.U.getTextPaint());
            sm5 sm5Var4 = this.U;
            sm5Var4.L = Layout.Alignment.ALIGN_CENTER;
            sm5Var4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
            addView(this.U, x2f.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - bm.M(100.0f));
            this.U.p(0.0f, ((d3bVar.getWidth() / 2.0f) + x) - bm.M(2.0f));
            this.U.w();
        }
    }

    public final void e(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n3b.e(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            l3b[] l3bVarArr = this.n;
            if (i >= l3bVarArr.length) {
                return null;
            }
            l3b l3bVar = l3bVarArr[i];
            if (l3bVar != null) {
                TL_stars.StarGift starGift2 = l3bVar.r;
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
            l3b[] l3bVarArr = this.n;
            if (i < l3bVarArr.length) {
                l3b l3bVar = l3bVarArr[i];
                if (l3bVar != null) {
                    TL_stars.StarGift starGift = l3bVar.r;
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
            l3b[] l3bVarArr = this.n;
            if (i < l3bVarArr.length) {
                l3b l3bVar = l3bVarArr[i];
                if (l3bVar != null) {
                    TL_stars.StarGift starGift2 = l3bVar.r;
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

    public void setOnAddGift(jmc jmcVar) {
        this.g0 = jmcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(lmc lmcVar) {
        this.f0 = lmcVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.i0 = runnable;
    }
}
