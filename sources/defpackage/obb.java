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
public final class obb extends FrameLayout {
    public final dbb[] H;
    public final bn I;
    public final ebb J;
    public final LinearLayout K;
    public final ko L;
    public final ko M;
    public final ei9 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public o75[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final f6c a;
    public pr5 a0;
    public final nbb b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final gfa[] d;
    public int d0;
    public final gfa e;
    public long e0;
    public final kbb f;
    public TLRPC.Document f0;
    public String g0;
    public final hbb h;
    public ArrayList h0;
    public tvc i0;
    public rvc j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final mbb[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public ei9 q0;
    public final h7b r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final dbb[] y;

    public obb(Context context, final f6c f6cVar) {
        super(context);
        gfa[] gfaVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{j6c.p1(0.08f, -1), j6c.p1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = f6cVar;
        nbb nbbVar = new nbb();
        this.b = nbbVar;
        Drawable e = y40.e(context, 2131231116);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        nbbVar.g = e;
        setBackground(nbbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, zdf.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232532);
        imageView.setBackground(new ccb(cm.M(24.0f), j6c.p1(0.08f, -1)));
        frameLayout.addView(imageView, zdf.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new bbb(this, (byte) 0));
        nkf.a(imageView);
        ImageView l = nk4.l(context, 2131232110);
        l.setBackground(new ccb(cm.M(24.0f), j6c.p1(0.08f, -1)));
        frameLayout.addView(l, zdf.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        l.setOnClickListener(new bbb(this, (byte) 1));
        nkf.a(l);
        TextView textView = new TextView(context);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(on6.M0(2131749668, null));
        addView(textView, zdf.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, zdf.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, zdf.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, zdf.e(-1, -1, 119));
        h7b h7bVar = new h7b(context);
        this.r = h7bVar;
        h7bVar.setGravity(17);
        h7bVar.setTextSize(1, 13.0f);
        h7bVar.setTextColor(-1);
        frameLayout2.addView(h7bVar, zdf.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        i83 i83Var = i83.h;
        layoutTransition.setInterpolator(2, i83Var);
        layoutTransition.setInterpolator(3, i83Var);
        layoutTransition.setInterpolator(0, i83Var);
        layoutTransition.setInterpolator(1, i83Var);
        layoutTransition.setInterpolator(4, i83Var);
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
        layoutTransition2.setInterpolator(2, i83Var);
        layoutTransition2.setInterpolator(3, i83Var);
        layoutTransition2.setInterpolator(0, i83Var);
        layoutTransition2.setInterpolator(1, i83Var);
        layoutTransition2.setInterpolator(4, i83Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new dbb[4];
        this.H = new dbb[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            dbb[] dbbVarArr = this.y;
            dbb dbbVar = new dbb(context);
            dbbVarArr[i3] = dbbVar;
            linearLayout3.addView(dbbVar, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new bbb(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            dbb[] dbbVarArr2 = this.H;
            dbb dbbVar2 = new dbb(context);
            dbbVarArr2[i4] = dbbVar2;
            linearLayout4.addView(dbbVar2, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i4].setOnClickListener(new bbb(this, (byte) 3));
        }
        this.n = new mbb[4];
        this.d = new gfa[6];
        int i5 = 0;
        while (true) {
            gfaVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            gfa gfaVar = new gfa(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new ccb(cm.M(24.0f), j6c.p1(0.08f, -1)));
            gfaVar.addView(frameLayout5, zdf.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
            xf0 xf0Var = new xf0(context);
            xf0Var.setImageResource(2131231614);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.45f;
            }
            xf0Var.setAlpha(f2);
            if (z) {
                i = 42;
            } else {
                i = 64;
            }
            frameLayout5.addView(xf0Var, zdf.e(i, i, 17));
            if (z) {
                xf0Var.setTranslationX(cm.M(-4.0f));
                jbb jbbVar = new jbb(context);
                gfaVar.c = jbbVar;
                jbbVar.e = cm.M(37.0f);
                jbbVar.a.setStrokeWidth(cm.O(4.66f));
                frameLayout5.addView(jbbVar, zdf.e(90, 90, 17));
                ko koVar = new ko(context, false, false, false);
                gfaVar.b = koVar;
                koVar.getDrawable().r(false, true);
                koVar.setTypeface(cm.o());
                koVar.setTextColor(-1);
                koVar.setTextSize(cm.M(14.0f));
                koVar.setGravity(17);
                koVar.setText("0%");
                frameLayout5.addView(koVar, zdf.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            gfaVarArr[i5] = gfaVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = gfaVarArr[5];
        kbb kbbVar = new kbb(context);
        this.f = kbbVar;
        kbbVar.setVisibility(8);
        kbbVar.setAlpha(0.0f);
        addView(kbbVar, zdf.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        hbb hbbVar = new hbb(context, this.d);
        this.h = hbbVar;
        addView(hbbVar, zdf.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        bn bnVar = new bn(context);
        this.I = bnVar;
        bnVar.setTextSize(1, 12.0f);
        bnVar.setTypeface(cm.o());
        bnVar.setText(cm.H2(on6.M0(2131749664, null), false, cm.M(1.0f), cm.M(1.0f)));
        bnVar.setPadding(cm.M(9.0f), 0, cm.M(9.0f), 0);
        bnVar.setGravity(17);
        bnVar.setTextColor(-1);
        if (this.h0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        bnVar.setAlpha(f);
        bnVar.setBackground(new ccb(cm.M(14.0f), j6c.p1(0.08f, -1)));
        nkf.b(bnVar, 0.02f, 1.2f);
        this.U.addView(bnVar, zdf.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        bnVar.setOnClickListener(new View.OnClickListener(this) {
            public final obb b;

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
                        obb obbVar = this.b;
                        if (obbVar.I.getAlpha() >= 1.0f && !obbVar.m0 && !obbVar.o0 && obbVar.h0 != null) {
                            new t8b(obbVar.getContext(), f6cVar, obbVar.d0, obbVar.g0, obbVar.h0, true).show();
                            return;
                        }
                        return;
                    default:
                        obb obbVar2 = this.b;
                        LinearLayout linearLayout5 = obbVar2.K;
                        mbb[] mbbVarArr = obbVar2.n;
                        if (obbVar2.getAlpha() >= 1.0f && !obbVar2.m0) {
                            if (obbVar2.o0) {
                                obbVar2.b(obbVar2.d0, obbVar2.e0, obbVar2.f0, obbVar2.g0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < mbbVarArr.length) {
                                    mbb mbbVar = mbbVarArr[i6];
                                    if (mbbVar != null) {
                                        TL_stars.StarGift starGift5 = mbbVar.r;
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
                                } else if (!arrayList.isEmpty() && obbVar2.i0 != null) {
                                    for (mbb mbbVar2 : mbbVarArr) {
                                        if (mbbVar2 != null && mbbVar2.n) {
                                            w41 I = new d51(obbVar2, f6cVar).I(2131624304, on6.M0(2131749686, null), on6.M0(2131749685, null));
                                            a41 a41Var = I.e;
                                            if (a41Var instanceof t41) {
                                                t41 t41Var = (t41) a41Var;
                                                mi6 mi6Var = t41Var.b;
                                                mi6 mi6Var2 = t41Var.c;
                                                mi6Var.setTextSize(1, 15.0f);
                                                mi6Var2.setTextSize(1, 15.0f);
                                                mi6Var.setPadding(cm.M(4.0f), 0, cm.M(16.0f), 0);
                                                mi6Var2.setPadding(cm.M(4.0f), 0, cm.M(16.0f), 0);
                                            }
                                            obb.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = obbVar2.O;
                                    obbVar2.m0 = true;
                                    obbVar2.o0 = false;
                                    pr5 pr5Var = obbVar2.a0;
                                    if (pr5Var != null) {
                                        pr5Var.f(true);
                                        obbVar2.a0 = null;
                                    }
                                    textView2.setText("");
                                    obbVar2.P.setText(on6.a0(null, null, 2131749689, fc.R0(obbVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < mbbVarArr.length; i7++) {
                                        mbb mbbVar3 = mbbVarArr[i7];
                                        if (mbbVar3 != null) {
                                            mbbVar3.setClickable(false);
                                            mbb mbbVar4 = mbbVarArr[i7];
                                            TL_stars.StarGift starGift6 = mbbVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                mbbVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < mbbVarArr.length) {
                                            mbb mbbVar5 = mbbVarArr[i8];
                                            if (mbbVar5 != null) {
                                                TL_stars.StarGift starGift7 = mbbVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + on6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    obbVar2.U.animate().alpha(0.0f).start();
                                    linearLayout5.animate().alpha(0.0f).start();
                                    obbVar2.V.animate().alpha(1.0f).start();
                                    obbVar2.T.animate().alpha(0.25f).start();
                                    obbVar2.N.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (mbb mbbVar6 : mbbVarArr) {
                                        TL_stars.StarGift starGift8 = mbbVar6.r;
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
                                    obbVar2.i0.a(arrayList2, new tm7(obbVar2, arrayList2, (byte) 12), new cla(obbVar2, (byte) 27));
                                    return;
                                } else {
                                    cm.E3(linearLayout5);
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
        this.U.addView(this.w, zdf.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, zdf.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        ebb ebbVar = new ebb();
        this.J = ebbVar;
        linearLayout5.setBackground(ebbVar);
        ebbVar.a(j6c.p1(0.08f, -1), j6c.p1(0.08f, -1));
        nkf.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, zdf.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new View.OnClickListener(this) {
            public final obb b;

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
                        obb obbVar = this.b;
                        if (obbVar.I.getAlpha() >= 1.0f && !obbVar.m0 && !obbVar.o0 && obbVar.h0 != null) {
                            new t8b(obbVar.getContext(), f6cVar, obbVar.d0, obbVar.g0, obbVar.h0, true).show();
                            return;
                        }
                        return;
                    default:
                        obb obbVar2 = this.b;
                        LinearLayout linearLayout52 = obbVar2.K;
                        mbb[] mbbVarArr = obbVar2.n;
                        if (obbVar2.getAlpha() >= 1.0f && !obbVar2.m0) {
                            if (obbVar2.o0) {
                                obbVar2.b(obbVar2.d0, obbVar2.e0, obbVar2.f0, obbVar2.g0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < mbbVarArr.length) {
                                    mbb mbbVar = mbbVarArr[i6];
                                    if (mbbVar != null) {
                                        TL_stars.StarGift starGift5 = mbbVar.r;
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
                                } else if (!arrayList.isEmpty() && obbVar2.i0 != null) {
                                    for (mbb mbbVar2 : mbbVarArr) {
                                        if (mbbVar2 != null && mbbVar2.n) {
                                            w41 I = new d51(obbVar2, f6cVar).I(2131624304, on6.M0(2131749686, null), on6.M0(2131749685, null));
                                            a41 a41Var = I.e;
                                            if (a41Var instanceof t41) {
                                                t41 t41Var = (t41) a41Var;
                                                mi6 mi6Var = t41Var.b;
                                                mi6 mi6Var2 = t41Var.c;
                                                mi6Var.setTextSize(1, 15.0f);
                                                mi6Var2.setTextSize(1, 15.0f);
                                                mi6Var.setPadding(cm.M(4.0f), 0, cm.M(16.0f), 0);
                                                mi6Var2.setPadding(cm.M(4.0f), 0, cm.M(16.0f), 0);
                                            }
                                            obb.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = obbVar2.O;
                                    obbVar2.m0 = true;
                                    obbVar2.o0 = false;
                                    pr5 pr5Var = obbVar2.a0;
                                    if (pr5Var != null) {
                                        pr5Var.f(true);
                                        obbVar2.a0 = null;
                                    }
                                    textView2.setText("");
                                    obbVar2.P.setText(on6.a0(null, null, 2131749689, fc.R0(obbVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < mbbVarArr.length; i7++) {
                                        mbb mbbVar3 = mbbVarArr[i7];
                                        if (mbbVar3 != null) {
                                            mbbVar3.setClickable(false);
                                            mbb mbbVar4 = mbbVarArr[i7];
                                            TL_stars.StarGift starGift6 = mbbVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                mbbVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < mbbVarArr.length) {
                                            mbb mbbVar5 = mbbVarArr[i8];
                                            if (mbbVar5 != null) {
                                                TL_stars.StarGift starGift7 = mbbVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + on6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    obbVar2.U.animate().alpha(0.0f).start();
                                    linearLayout52.animate().alpha(0.0f).start();
                                    obbVar2.V.animate().alpha(1.0f).start();
                                    obbVar2.T.animate().alpha(0.25f).start();
                                    obbVar2.N.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (mbb mbbVar6 : mbbVarArr) {
                                        TL_stars.StarGift starGift8 = mbbVar6.r;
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
                                    obbVar2.i0.a(arrayList2, new tm7(obbVar2, arrayList2, (byte) 12), new cla(obbVar2, (byte) 27));
                                    return;
                                } else {
                                    cm.E3(linearLayout52);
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
        ko koVar2 = new ko(context, false, false, false);
        this.L = koVar2;
        koVar2.setTypeface(cm.o());
        koVar2.setGravity(17);
        koVar2.setTextColor(j6c.p1(0.75f, -1));
        koVar2.setText(on6.M0(2131749710, null));
        koVar2.setTextSize(cm.M(14.0f));
        linearLayout5.addView(koVar2, zdf.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        ko koVar3 = new ko(context, false, false, false);
        this.M = koVar3;
        koVar3.getDrawable().r(true, false);
        koVar3.setGravity(17);
        koVar3.setTextColor(j6c.p1(0.75f, -1));
        koVar3.setText(cm.V2(on6.a0(null, null, 2131749676, "0%")));
        koVar3.setTextSize(cm.M(12.0f));
        linearLayout5.addView(koVar3, zdf.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.N = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624051, 30, 30, null);
        linearLayout6.addView((View) imageView2, zdf.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(cm.o());
        textView2.setGravity(17);
        textView2.setText(on6.M0(2131749687, null));
        linearLayout6.addView(textView2, zdf.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, zdf.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(j6c.p1(0.5f, -1));
        textView3.setTypeface(cm.o());
        textView3.setGravity(17);
        TextView l2 = wz8.l(this.V, textView3, zdf.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = l2;
        l2.setTextSize(1, 13.0f);
        l2.setTextColor(-1);
        l2.setTypeface(cm.o());
        l2.setGravity(17);
        l2.setPadding(cm.M(9.0f), 0, cm.M(9.0f), 0);
        l2.setBackground(new ccb(cm.M(14.0f), j6c.p1(0.08f, -1)));
        TextView l3 = wz8.l(this.V, l2, zdf.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        l3.setTextSize(1, 13.0f);
        l3.setTextColor(j6c.p1(0.5f, -1));
        le9.q(l3, 17, null, 2131749688);
        TextView l4 = wz8.l(this.V, l3, zdf.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        l4.setText(on6.M0(2131749701, null));
        l4.setTextColor(-505270);
        l4.setTextSize(1, 20.0f);
        l4.setTypeface(cm.o());
        l4.setGravity(17);
        TextView l5 = wz8.l(this.W, l4, zdf.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = l5;
        l5.setTextColor(-17253);
        l5.setTextSize(1, 13.0f);
        l5.setGravity(17);
        this.W.addView(l5, zdf.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, zdf.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(w41 w41Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(cm.M(100.0f));
        a41 a41Var = w41Var.e;
        a41Var.setCustomBackground(gradientDrawable);
        w41Var.l = true;
        a41Var.pillStyle = true;
        a41Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        mbb[] mbbVarArr;
        float f;
        this.d0 = i;
        this.e0 = j;
        this.f0 = document;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            mbbVarArr = this.n;
            if (i2 >= mbbVarArr.length) {
                break;
            }
            mbb mbbVar = mbbVarArr[i2];
            if (mbbVar != null) {
                cm.E2(mbbVar);
            }
            i2++;
        }
        hbb hbbVar = this.h;
        View[] viewArr = hbbVar.a;
        gbb gbbVar = hbbVar.L;
        if (gbbVar != null) {
            gbbVar.e = true;
            gbbVar.l = false;
            gbbVar.a.L = null;
            hbbVar.L = null;
        }
        ValueAnimator valueAnimator = hbbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            hbbVar.K = null;
        }
        hbbVar.J = -1;
        hbbVar.I = 0.0f;
        hbbVar.w.clear();
        hbbVar.x.clear();
        hbbVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            hbbVar.H[i3] = 0.0f;
        }
        hbbVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            hbbVar.addView(viewArr[i4], zdf.e(108, 108, 17));
        }
        Matrix.setIdentityM(hbbVar.c, 0);
        hbbVar.e = 0.0f;
        hbbVar.d = 0.0f;
        hbbVar.f = true;
        mbb mbbVar2 = new mbb(getContext());
        mbbVarArr[0] = mbbVar2;
        addView(mbbVar2, zdf.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        mbb mbbVar3 = new mbb(getContext());
        mbbVarArr[1] = mbbVar3;
        addView(mbbVar3, zdf.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        mbb mbbVar4 = new mbb(getContext());
        mbbVarArr[2] = mbbVar4;
        addView(mbbVar4, zdf.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        mbb mbbVar5 = new mbb(getContext());
        mbbVarArr[3] = mbbVar5;
        addView(mbbVar5, zdf.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < mbbVarArr.length; i5++) {
            nkf.a(mbbVarArr[i5]);
            mbbVarArr[i5].setClickable(true);
            mbbVarArr[i5].setOnClickListener(new bbb(this, (byte) 4));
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
        kbb kbbVar = this.f;
        kbbVar.setVisibility(8);
        kbbVar.setAlpha(0.0f);
        String M0 = on6.M0(2131749710, null);
        ko koVar = this.L;
        koVar.setText(M0);
        koVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        i45.c(i).j(j, new ip1(this, j, j, (byte) 2));
    }

    public final void c(dbb dbbVar) {
        if (dbbVar.d != null) {
            d(dbbVar, cm.V2(on6.G(Math.round(dbbVar.f * 100.0f), "GiftCraftBackdropChance", dbbVar.d.name)));
        } else if (dbbVar.e != null) {
            d(dbbVar, cm.V2(on6.G(Math.round(dbbVar.f * 100.0f), "GiftCraftSymbolChance", dbbVar.e.name)));
        }
    }

    public final void d(dbb dbbVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        pr5 pr5Var = this.a0;
        View view = null;
        if (pr5Var != null) {
            pr5Var.f(true);
            this.a0 = null;
        }
        if (!this.m0 && !this.o0) {
            if (dbbVar.getParent() instanceof View) {
                view = (View) dbbVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = dbbVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = dbbVar.getY() + f2;
            pr5 pr5Var2 = new pr5(getContext(), 3);
            this.a0 = pr5Var2;
            pr5Var2.r(true);
            this.a0.v(spannableStringBuilder);
            pr5 pr5Var3 = this.a0;
            pr5Var3.h = pr5.a(pr5Var3.getText(), this.a0.getTextPaint());
            pr5 pr5Var4 = this.a0;
            pr5Var4.O = Layout.Alignment.ALIGN_CENTER;
            pr5Var4.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
            addView(this.a0, zdf.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.a0.setTranslationY(y - cm.M(100.0f));
            this.a0.q(0.0f, ((dbbVar.getWidth() / 2.0f) + x) - cm.M(2.0f));
            this.a0.x();
        }
    }

    public final void e(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.obb.e(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            mbb[] mbbVarArr = this.n;
            if (i >= mbbVarArr.length) {
                return null;
            }
            mbb mbbVar = mbbVarArr[i];
            if (mbbVar != null) {
                TL_stars.StarGift starGift2 = mbbVar.r;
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
            mbb[] mbbVarArr = this.n;
            if (i < mbbVarArr.length) {
                mbb mbbVar = mbbVarArr[i];
                if (mbbVar != null) {
                    TL_stars.StarGift starGift = mbbVar.r;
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
            mbb[] mbbVarArr = this.n;
            if (i < mbbVarArr.length) {
                mbb mbbVar = mbbVarArr[i];
                if (mbbVar != null) {
                    TL_stars.StarGift starGift2 = mbbVar.r;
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
        setTag(2131296353, new iz(this, (byte) 20));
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

    public void setOnAddGift(rvc rvcVar) {
        this.j0 = rvcVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(tvc tvcVar) {
        this.i0 = tvcVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
