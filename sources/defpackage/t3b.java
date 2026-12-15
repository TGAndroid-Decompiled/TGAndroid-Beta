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
public final class t3b extends FrameLayout {
    public final j3b[] E;
    public final an F;
    public final k3b G;
    public final LinearLayout H;
    public final jo I;
    public final jo J;
    public final jb9 K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final LinearLayout O;
    public m35[] P;
    public final FrameLayout Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public xm5 U;
    public final int[] V;
    public final int[] W;
    public final cyb a;
    public int a0;
    public final s3b b;
    public long b0;
    public final ImageView c;
    public TLRPC.Document c0;
    public final p7a[] d;
    public String d0;
    public final p7a e;
    public ArrayList e0;
    public final p3b f;
    public xmc f0;
    public vmc g0;
    public final n3b h;
    public Runnable h0;
    public Runnable i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public Runnable m0;
    public final r3b[] n;
    public jb9 n0;
    public SpannableStringBuilder o0;
    public final nza r;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final j3b[] y;

    public t3b(Context context, final cyb cybVar) {
        super(context);
        p7a[] p7aVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.V = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.W = new int[]{gyb.p1(0.08f, -1), gyb.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = cybVar;
        s3b s3bVar = new s3b();
        this.b = s3bVar;
        Drawable e = o40.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        s3bVar.g = e;
        setBackground(s3bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q = frameLayout;
        addView(frameLayout, l3f.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232528);
        imageView.setBackground(new h4b(bm.M(24.0f), gyb.p1(0.08f, -1)));
        frameLayout.addView(imageView, l3f.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new h3b(this, (byte) 0));
        v9f.a(imageView);
        ImageView k = jo4.k(context, 2131232106);
        k.setBackground(new h4b(bm.M(24.0f), gyb.p1(0.08f, -1)));
        frameLayout.addView(k, l3f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        k.setOnClickListener(new h3b(this, (byte) 1));
        v9f.a(k);
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(ki6.M0(2131749692, null));
        addView(textView, l3f.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        addView(frameLayout2, l3f.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.S = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, l3f.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.T = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, l3f.e(-1, -1, 119));
        nza nzaVar = new nza(context);
        this.r = nzaVar;
        nzaVar.setGravity(17);
        nzaVar.setTextSize(1, 13.0f);
        nzaVar.setTextColor(-1);
        frameLayout2.addView(nzaVar, l3f.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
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
        this.y = new j3b[4];
        this.E = new j3b[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            j3b[] j3bVarArr = this.y;
            j3b j3bVar = new j3b(context);
            j3bVarArr[i3] = j3bVar;
            linearLayout3.addView(j3bVar, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new h3b(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            j3b[] j3bVarArr2 = this.E;
            j3b j3bVar2 = new j3b(context);
            j3bVarArr2[i4] = j3bVar2;
            linearLayout4.addView(j3bVar2, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.E[i4].setOnClickListener(new h3b(this, (byte) 3));
        }
        this.n = new r3b[4];
        this.d = new p7a[6];
        int i5 = 0;
        while (true) {
            p7aVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            p7a p7aVar = new p7a(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new h4b(bm.M(24.0f), gyb.p1(0.08f, -1)));
            p7aVar.addView(frameLayout5, l3f.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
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
            frameLayout5.addView(mf0Var, l3f.e(i, i, 17));
            if (z) {
                mf0Var.setTranslationX(bm.M(-4.0f));
                o3b o3bVar = new o3b(context);
                p7aVar.c = o3bVar;
                o3bVar.e = bm.M(37.0f);
                o3bVar.a.setStrokeWidth(bm.O(4.66f));
                frameLayout5.addView(o3bVar, l3f.e(90, 90, 17));
                jo joVar = new jo(context, false, false, false);
                p7aVar.b = joVar;
                joVar.getDrawable().r(false, true);
                joVar.setTypeface(bm.o());
                joVar.setTextColor(-1);
                joVar.setTextSize(bm.M(14.0f));
                joVar.setGravity(17);
                joVar.setText("0%");
                frameLayout5.addView(joVar, l3f.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            p7aVarArr[i5] = p7aVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = p7aVarArr[5];
        p3b p3bVar = new p3b(context);
        this.f = p3bVar;
        p3bVar.setVisibility(8);
        p3bVar.setAlpha(0.0f);
        addView(p3bVar, l3f.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        n3b n3bVar = new n3b(context, this.d);
        this.h = n3bVar;
        addView(n3bVar, l3f.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.F = anVar;
        anVar.setTextSize(1, 12.0f);
        anVar.setTypeface(bm.o());
        anVar.setText(bm.H2(ki6.M0(2131749688, null), false, bm.M(1.0f), bm.M(1.0f)));
        anVar.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        anVar.setGravity(17);
        anVar.setTextColor(-1);
        if (this.e0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        anVar.setAlpha(f);
        anVar.setBackground(new h4b(bm.M(14.0f), gyb.p1(0.08f, -1)));
        v9f.b(anVar, 0.02f, 1.2f);
        this.R.addView(anVar, l3f.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        anVar.setOnClickListener(new View.OnClickListener(this) {
            public final t3b b;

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
                        t3b t3bVar = this.b;
                        if (t3bVar.F.getAlpha() >= 1.0f && !t3bVar.j0 && !t3bVar.l0 && t3bVar.e0 != null) {
                            new a1b(t3bVar.getContext(), cybVar, t3bVar.a0, t3bVar.d0, t3bVar.e0, true).show();
                            return;
                        }
                        return;
                    default:
                        t3b t3bVar2 = this.b;
                        LinearLayout linearLayout5 = t3bVar2.H;
                        r3b[] r3bVarArr = t3bVar2.n;
                        if (t3bVar2.getAlpha() >= 1.0f && !t3bVar2.j0) {
                            if (t3bVar2.l0) {
                                t3bVar2.b(t3bVar2.a0, t3bVar2.b0, t3bVar2.c0, t3bVar2.d0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < r3bVarArr.length) {
                                    r3b r3bVar = r3bVarArr[i6];
                                    if (r3bVar != null) {
                                        TL_stars.StarGift starGift5 = r3bVar.r;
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
                                } else if (!arrayList.isEmpty() && t3bVar2.f0 != null) {
                                    for (r3b r3bVar2 : r3bVarArr) {
                                        if (r3bVar2 != null && r3bVar2.n) {
                                            e41 I = new m41(t3bVar2, cybVar).I(2131624291, ki6.M0(2131749710, null), ki6.M0(2131749709, null));
                                            i31 i31Var = I.e;
                                            if (i31Var instanceof b41) {
                                                b41 b41Var = (b41) i31Var;
                                                id6 id6Var = b41Var.b;
                                                id6 id6Var2 = b41Var.c;
                                                id6Var.setTextSize(1, 15.0f);
                                                id6Var2.setTextSize(1, 15.0f);
                                                id6Var.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                id6Var2.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                            }
                                            t3b.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = t3bVar2.L;
                                    t3bVar2.j0 = true;
                                    t3bVar2.l0 = false;
                                    xm5 xm5Var = t3bVar2.U;
                                    if (xm5Var != null) {
                                        xm5Var.f(true);
                                        t3bVar2.U = null;
                                    }
                                    textView2.setText("");
                                    t3bVar2.M.setText(ki6.a0(null, null, 2131749713, fc.K0(t3bVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < r3bVarArr.length; i7++) {
                                        r3b r3bVar3 = r3bVarArr[i7];
                                        if (r3bVar3 != null) {
                                            r3bVar3.setClickable(false);
                                            r3b r3bVar4 = r3bVarArr[i7];
                                            TL_stars.StarGift starGift6 = r3bVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                r3bVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < r3bVarArr.length) {
                                            r3b r3bVar5 = r3bVarArr[i8];
                                            if (r3bVar5 != null) {
                                                TL_stars.StarGift starGift7 = r3bVar5.r;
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
                                    t3bVar2.R.animate().alpha(0.0f).start();
                                    linearLayout5.animate().alpha(0.0f).start();
                                    t3bVar2.S.animate().alpha(1.0f).start();
                                    t3bVar2.Q.animate().alpha(0.25f).start();
                                    t3bVar2.K.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (r3b r3bVar6 : r3bVarArr) {
                                        TL_stars.StarGift starGift8 = r3bVar6.r;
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
                                    t3bVar2.f0.a(arrayList2, new eh7(t3bVar2, arrayList2, (byte) 12), new bfa(t3bVar2, (byte) 22));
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
        this.R.addView(this.w, l3f.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.R.addView(this.x, l3f.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.H = linearLayout5;
        linearLayout5.setOrientation(1);
        k3b k3bVar = new k3b();
        this.G = k3bVar;
        linearLayout5.setBackground(k3bVar);
        k3bVar.a(gyb.p1(0.08f, -1), gyb.p1(0.08f, -1));
        v9f.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, l3f.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new View.OnClickListener(this) {
            public final t3b b;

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
                        t3b t3bVar = this.b;
                        if (t3bVar.F.getAlpha() >= 1.0f && !t3bVar.j0 && !t3bVar.l0 && t3bVar.e0 != null) {
                            new a1b(t3bVar.getContext(), cybVar, t3bVar.a0, t3bVar.d0, t3bVar.e0, true).show();
                            return;
                        }
                        return;
                    default:
                        t3b t3bVar2 = this.b;
                        LinearLayout linearLayout52 = t3bVar2.H;
                        r3b[] r3bVarArr = t3bVar2.n;
                        if (t3bVar2.getAlpha() >= 1.0f && !t3bVar2.j0) {
                            if (t3bVar2.l0) {
                                t3bVar2.b(t3bVar2.a0, t3bVar2.b0, t3bVar2.c0, t3bVar2.d0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < r3bVarArr.length) {
                                    r3b r3bVar = r3bVarArr[i6];
                                    if (r3bVar != null) {
                                        TL_stars.StarGift starGift5 = r3bVar.r;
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
                                } else if (!arrayList.isEmpty() && t3bVar2.f0 != null) {
                                    for (r3b r3bVar2 : r3bVarArr) {
                                        if (r3bVar2 != null && r3bVar2.n) {
                                            e41 I = new m41(t3bVar2, cybVar).I(2131624291, ki6.M0(2131749710, null), ki6.M0(2131749709, null));
                                            i31 i31Var = I.e;
                                            if (i31Var instanceof b41) {
                                                b41 b41Var = (b41) i31Var;
                                                id6 id6Var = b41Var.b;
                                                id6 id6Var2 = b41Var.c;
                                                id6Var.setTextSize(1, 15.0f);
                                                id6Var2.setTextSize(1, 15.0f);
                                                id6Var.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                                id6Var2.setPadding(bm.M(4.0f), 0, bm.M(16.0f), 0);
                                            }
                                            t3b.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = t3bVar2.L;
                                    t3bVar2.j0 = true;
                                    t3bVar2.l0 = false;
                                    xm5 xm5Var = t3bVar2.U;
                                    if (xm5Var != null) {
                                        xm5Var.f(true);
                                        t3bVar2.U = null;
                                    }
                                    textView2.setText("");
                                    t3bVar2.M.setText(ki6.a0(null, null, 2131749713, fc.K0(t3bVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < r3bVarArr.length; i7++) {
                                        r3b r3bVar3 = r3bVarArr[i7];
                                        if (r3bVar3 != null) {
                                            r3bVar3.setClickable(false);
                                            r3b r3bVar4 = r3bVarArr[i7];
                                            TL_stars.StarGift starGift6 = r3bVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                r3bVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < r3bVarArr.length) {
                                            r3b r3bVar5 = r3bVarArr[i8];
                                            if (r3bVar5 != null) {
                                                TL_stars.StarGift starGift7 = r3bVar5.r;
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
                                    t3bVar2.R.animate().alpha(0.0f).start();
                                    linearLayout52.animate().alpha(0.0f).start();
                                    t3bVar2.S.animate().alpha(1.0f).start();
                                    t3bVar2.Q.animate().alpha(0.25f).start();
                                    t3bVar2.K.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (r3b r3bVar6 : r3bVarArr) {
                                        TL_stars.StarGift starGift8 = r3bVar6.r;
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
                                    t3bVar2.f0.a(arrayList2, new eh7(t3bVar2, arrayList2, (byte) 12), new bfa(t3bVar2, (byte) 22));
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
        joVar2.setTextColor(gyb.p1(0.75f, -1));
        joVar2.setText(ki6.M0(2131749734, null));
        joVar2.setTextSize(bm.M(14.0f));
        linearLayout5.addView(joVar2, l3f.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        jo joVar3 = new jo(context, false, false, false);
        this.J = joVar3;
        joVar3.getDrawable().r(true, false);
        joVar3.setGravity(17);
        joVar3.setTextColor(gyb.p1(0.75f, -1));
        joVar3.setText(bm.V2(ki6.a0(null, null, 2131749700, "0%")));
        joVar3.setTextSize(bm.M(12.0f));
        linearLayout5.addView(joVar3, l3f.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.K = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624037, 30, 30, null);
        linearLayout6.addView((View) imageView2, l3f.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setGravity(17);
        textView2.setText(ki6.M0(2131749711, null));
        linearLayout6.addView(textView2, l3f.t(-2, -2, 17, 0, 0, 0, 0));
        this.S.addView(linearLayout6, l3f.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.L = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(gyb.p1(0.5f, -1));
        textView3.setTypeface(bm.o());
        textView3.setGravity(17);
        TextView l = ft8.l(this.S, textView3, l3f.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setGravity(17);
        l.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        l.setBackground(new h4b(bm.M(14.0f), gyb.p1(0.08f, -1)));
        TextView l2 = ft8.l(this.S, l, l3f.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(gyb.p1(0.5f, -1));
        ss9.p(l2, 17, null, 2131749712);
        TextView l3 = ft8.l(this.S, l2, l3f.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l3.setText(ki6.M0(2131749725, null));
        l3.setTextColor(-505270);
        l3.setTextSize(1, 20.0f);
        l3.setTypeface(bm.o());
        l3.setGravity(17);
        TextView l4 = ft8.l(this.T, l3, l3f.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.N = l4;
        l4.setTextColor(-17253);
        l4.setTextSize(1, 13.0f);
        l4.setGravity(17);
        this.T.addView(l4, l3f.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.O = linearLayout7;
        linearLayout7.setOrientation(0);
        this.T.addView(linearLayout7, l3f.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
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
        r3b[] r3bVarArr;
        float f;
        this.a0 = i;
        this.b0 = j;
        this.c0 = document;
        this.d0 = str;
        this.j0 = false;
        this.l0 = false;
        int i2 = 0;
        while (true) {
            r3bVarArr = this.n;
            if (i2 >= r3bVarArr.length) {
                break;
            }
            r3b r3bVar = r3bVarArr[i2];
            if (r3bVar != null) {
                bm.E2(r3bVar);
            }
            i2++;
        }
        n3b n3bVar = this.h;
        View[] viewArr = n3bVar.a;
        m3b m3bVar = n3bVar.I;
        if (m3bVar != null) {
            m3bVar.e = true;
            m3bVar.l = false;
            m3bVar.a.I = null;
            n3bVar.I = null;
        }
        ValueAnimator valueAnimator = n3bVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            n3bVar.H = null;
        }
        n3bVar.G = -1;
        n3bVar.F = 0.0f;
        n3bVar.w.clear();
        n3bVar.x.clear();
        n3bVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            n3bVar.E[i3] = 0.0f;
        }
        n3bVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            n3bVar.addView(viewArr[i4], l3f.e(108, 108, 17));
        }
        Matrix.setIdentityM(n3bVar.c, 0);
        n3bVar.e = 0.0f;
        n3bVar.d = 0.0f;
        n3bVar.f = true;
        r3b r3bVar2 = new r3b(getContext());
        r3bVarArr[0] = r3bVar2;
        addView(r3bVar2, l3f.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        r3b r3bVar3 = new r3b(getContext());
        r3bVarArr[1] = r3bVar3;
        addView(r3bVar3, l3f.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        r3b r3bVar4 = new r3b(getContext());
        r3bVarArr[2] = r3bVar4;
        addView(r3bVar4, l3f.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        r3b r3bVar5 = new r3b(getContext());
        r3bVarArr[3] = r3bVar5;
        addView(r3bVar5, l3f.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < r3bVarArr.length; i5++) {
            v9f.a(r3bVarArr[i5]);
            r3bVarArr[i5].setClickable(true);
            r3bVarArr[i5].setOnClickListener(new h3b(this, (byte) 4));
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
        p3b p3bVar = this.f;
        p3bVar.setVisibility(8);
        p3bVar.setAlpha(0.0f);
        String M0 = ki6.M0(2131749734, null);
        jo joVar = this.I;
        joVar.setText(M0);
        joVar.setTranslationY(0.0f);
        this.J.setAlpha(1.0f);
        h05.c(i).j(j, new no1(this, j, j, (byte) 2));
    }

    public final void c(j3b j3bVar) {
        if (j3bVar.d != null) {
            d(j3bVar, bm.V2(ki6.G(Math.round(j3bVar.f * 100.0f), "GiftCraftBackdropChance", j3bVar.d.name)));
        } else if (j3bVar.e != null) {
            d(j3bVar, bm.V2(ki6.G(Math.round(j3bVar.f * 100.0f), "GiftCraftSymbolChance", j3bVar.e.name)));
        }
    }

    public final void d(j3b j3bVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        xm5 xm5Var = this.U;
        View view = null;
        if (xm5Var != null) {
            xm5Var.f(true);
            this.U = null;
        }
        if (!this.j0 && !this.l0) {
            if (j3bVar.getParent() instanceof View) {
                view = (View) j3bVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = j3bVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = j3bVar.getY() + f2;
            xm5 xm5Var2 = new xm5(getContext(), 3);
            this.U = xm5Var2;
            xm5Var2.q(true);
            this.U.u(spannableStringBuilder);
            xm5 xm5Var3 = this.U;
            xm5Var3.h = xm5.a(xm5Var3.getText(), this.U.getTextPaint());
            xm5 xm5Var4 = this.U;
            xm5Var4.L = Layout.Alignment.ALIGN_CENTER;
            xm5Var4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
            addView(this.U, l3f.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.U.setTranslationY(y - bm.M(100.0f));
            this.U.p(0.0f, ((j3bVar.getWidth() / 2.0f) + x) - bm.M(2.0f));
            this.U.w();
        }
    }

    public final void e(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t3b.e(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            r3b[] r3bVarArr = this.n;
            if (i >= r3bVarArr.length) {
                return null;
            }
            r3b r3bVar = r3bVarArr[i];
            if (r3bVar != null) {
                TL_stars.StarGift starGift2 = r3bVar.r;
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
            r3b[] r3bVarArr = this.n;
            if (i < r3bVarArr.length) {
                r3b r3bVar = r3bVarArr[i];
                if (r3bVar != null) {
                    TL_stars.StarGift starGift = r3bVar.r;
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
            r3b[] r3bVarArr = this.n;
            if (i < r3bVarArr.length) {
                r3b r3bVar = r3bVarArr[i];
                if (r3bVar != null) {
                    TL_stars.StarGift starGift2 = r3bVar.r;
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

    public void setOnAddGift(vmc vmcVar) {
        this.g0 = vmcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.h0 = runnable;
    }

    public void setOnCraft(xmc xmcVar) {
        this.f0 = xmcVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.i0 = runnable;
    }
}
