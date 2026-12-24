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
public final class ldb extends FrameLayout {
    public final bdb[] H;
    public final bo I;
    public final cdb J;
    public final LinearLayout K;
    public final kp L;
    public final kp M;
    public final yj9 N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final LinearLayout R;
    public w85[] S;
    public final FrameLayout T;
    public final FrameLayout U;
    public final FrameLayout V;
    public final FrameLayout W;
    public final h8c a;
    public ws5 a0;
    public final kdb b;
    public final int[] b0;
    public final ImageView c;
    public final int[] c0;
    public final wga[] d;
    public int d0;
    public final wga e;
    public long e0;
    public final hdb f;
    public TLRPC.Document f0;
    public String g0;
    public final fdb h;
    public ArrayList h0;
    public fyc i0;
    public dyc j0;
    public Runnable k0;
    public Runnable l0;
    public boolean m0;
    public final jdb[] n;
    public boolean n0;
    public boolean o0;
    public Runnable p0;
    public yj9 q0;
    public final e9b r;
    public SpannableStringBuilder r0;
    public boolean s;
    public final LinearLayout w;
    public final LinearLayout x;
    public final bdb[] y;

    public ldb(Context context, final h8c h8cVar) {
        super(context);
        wga[] wgaVarArr;
        float f;
        boolean z;
        float f2;
        int i;
        int i2 = 6;
        this.b0 = new int[]{-14861233, -15787732, -11327734, -14742773, -14527649, -15920861};
        this.c0 = new int[]{l8c.q1(0.08f, -1), l8c.q1(0.08f, -1), -294362, -3914963, -13519030, -12613223};
        this.a = h8cVar;
        kdb kdbVar = new kdb();
        this.b = kdbVar;
        Drawable e = y50.e(context, 2131231117);
        e.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        kdbVar.g = e;
        setBackground(kdbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        addView(frameLayout, mgf.e(-1, 60, 55));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232533);
        imageView.setBackground(new zdb(cn.M(24.0f), l8c.q1(0.08f, -1)));
        frameLayout.addView(imageView, mgf.d(32, 32.0f, 51, 14.0f, 14.0f, 14.0f, 14.0f));
        imageView.setOnClickListener(new ycb(this, (byte) 0));
        anf.a(imageView);
        ImageView l = rl4.l(context, 2131232111);
        l.setBackground(new zdb(cn.M(24.0f), l8c.q1(0.08f, -1)));
        frameLayout.addView(l, mgf.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        boolean z2 = true;
        l.setOnClickListener(new ycb(this, (byte) 1));
        anf.a(l);
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setTextSize(1, 20.0f);
        textView.setTextColor(-1);
        textView.setText(xo6.M0(2131749622, null));
        addView(textView, mgf.d(-1, -2.0f, 49, 0.0f, 20.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U = frameLayout2;
        addView(frameLayout2, mgf.e(-1, -1, 119));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.V = frameLayout3;
        frameLayout3.setAlpha(0.0f);
        addView(frameLayout3, mgf.e(-1, -1, 119));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.W = frameLayout4;
        frameLayout4.setAlpha(0.0f);
        addView(frameLayout4, mgf.e(-1, -1, 119));
        e9b e9bVar = new e9b(context);
        this.r = e9bVar;
        e9bVar.setGravity(17);
        e9bVar.setTextSize(1, 13.0f);
        e9bVar.setTextColor(-1);
        frameLayout2.addView(e9bVar, mgf.d(-1, -2.0f, 49, 32.0f, 244.0f, 32.0f, 84.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(2, 320L);
        layoutTransition.setDuration(3, 320L);
        layoutTransition.setDuration(0, 320L);
        layoutTransition.setDuration(1, 320L);
        layoutTransition.setDuration(4, 320L);
        m93 m93Var = m93.h;
        layoutTransition.setInterpolator(2, m93Var);
        layoutTransition.setInterpolator(3, m93Var);
        layoutTransition.setInterpolator(0, m93Var);
        layoutTransition.setInterpolator(1, m93Var);
        layoutTransition.setInterpolator(4, m93Var);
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
        layoutTransition2.setInterpolator(2, m93Var);
        layoutTransition2.setInterpolator(3, m93Var);
        layoutTransition2.setInterpolator(0, m93Var);
        layoutTransition2.setInterpolator(1, m93Var);
        layoutTransition2.setInterpolator(4, m93Var);
        linearLayout2.setLayoutTransition(layoutTransition2);
        linearLayout2.setOrientation(0);
        linearLayout2.setAlpha(0.0f);
        linearLayout2.setGravity(17);
        this.y = new bdb[4];
        this.H = new bdb[4];
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout3 = this.w;
            bdb[] bdbVarArr = this.y;
            bdb bdbVar = new bdb(context);
            bdbVarArr[i3] = bdbVar;
            linearLayout3.addView(bdbVar, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.y[i3].setOnClickListener(new ycb(this, (byte) 2));
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout4 = this.w;
            bdb[] bdbVarArr2 = this.H;
            bdb bdbVar2 = new bdb(context);
            bdbVarArr2[i4] = bdbVar2;
            linearLayout4.addView(bdbVar2, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, 48, 54));
            this.H[i4].setOnClickListener(new ycb(this, (byte) 3));
        }
        this.n = new jdb[4];
        this.d = new wga[6];
        int i5 = 0;
        while (true) {
            wgaVarArr = this.d;
            if (i5 >= i2) {
                break;
            }
            if (i5 == 5) {
                z = z2;
            } else {
                z = false;
            }
            wga wgaVar = new wga(context, (byte) 29);
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setBackground(new zdb(cn.M(24.0f), l8c.q1(0.08f, -1)));
            wgaVar.addView(frameLayout5, mgf.d(-1, -1.0f, 119, 2.0f, 2.0f, 2.0f, 2.0f));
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
            frameLayout5.addView(yg0Var, mgf.e(i, i, 17));
            if (z) {
                yg0Var.setTranslationX(cn.M(-4.0f));
                gdb gdbVar = new gdb(context);
                wgaVar.c = gdbVar;
                gdbVar.e = cn.M(37.0f);
                gdbVar.a.setStrokeWidth(cn.O(4.66f));
                frameLayout5.addView(gdbVar, mgf.e(90, 90, 17));
                kp kpVar = new kp(context, false, false, false);
                wgaVar.b = kpVar;
                kpVar.getDrawable().r(false, true);
                kpVar.setTypeface(cn.o());
                kpVar.setTextColor(-1);
                kpVar.setTextSize(cn.M(14.0f));
                kpVar.setGravity(17);
                kpVar.setText("0%");
                frameLayout5.addView(kpVar, mgf.d(-1, 16.0f, 55, 12.0f, 80.0f, 12.0f, 0.0f));
            }
            wgaVarArr[i5] = wgaVar;
            i5++;
            i2 = 6;
            z2 = true;
        }
        this.e = wgaVarArr[5];
        hdb hdbVar = new hdb(context);
        this.f = hdbVar;
        hdbVar.setVisibility(8);
        hdbVar.setAlpha(0.0f);
        addView(hdbVar, mgf.d(300, 300.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        fdb fdbVar = new fdb(context, this.d);
        this.h = fdbVar;
        addView(fdbVar, mgf.d(-1, 300.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        bo boVar = new bo(context);
        this.I = boVar;
        boVar.setTextSize(1, 12.0f);
        boVar.setTypeface(cn.o());
        boVar.setText(cn.I2(xo6.M0(2131749618, null), false, cn.M(1.0f), cn.M(1.0f)));
        boVar.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        boVar.setGravity(17);
        boVar.setTextColor(-1);
        if (this.h0 != null) {
            f = 1.0f;
        } else {
            f = 0.25f;
        }
        boVar.setAlpha(f);
        boVar.setBackground(new zdb(cn.M(14.0f), l8c.q1(0.08f, -1)));
        anf.b(boVar, 0.02f, 1.2f);
        this.U.addView(boVar, mgf.d(-2, 27.0f, 49, 32.0f, 412.0f, 32.0f, 84.0f));
        boVar.setOnClickListener(new View.OnClickListener(this) {
            public final ldb b;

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
                        ldb ldbVar = this.b;
                        if (ldbVar.I.getAlpha() >= 1.0f && !ldbVar.m0 && !ldbVar.o0 && ldbVar.h0 != null) {
                            new pab(ldbVar.getContext(), h8cVar, ldbVar.d0, ldbVar.g0, ldbVar.h0, true).show();
                            return;
                        }
                        return;
                    default:
                        ldb ldbVar2 = this.b;
                        LinearLayout linearLayout5 = ldbVar2.K;
                        jdb[] jdbVarArr = ldbVar2.n;
                        if (ldbVar2.getAlpha() >= 1.0f && !ldbVar2.m0) {
                            if (ldbVar2.o0) {
                                ldbVar2.b(ldbVar2.d0, ldbVar2.e0, ldbVar2.f0, ldbVar2.g0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < jdbVarArr.length) {
                                    jdb jdbVar = jdbVarArr[i6];
                                    if (jdbVar != null) {
                                        TL_stars.StarGift starGift5 = jdbVar.r;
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
                                } else if (!arrayList.isEmpty() && ldbVar2.i0 != null) {
                                    for (jdb jdbVar2 : jdbVarArr) {
                                        if (jdbVar2 != null && jdbVar2.n) {
                                            w51 I = new d61(ldbVar2, h8cVar).I(2131624305, xo6.M0(2131749640, null), xo6.M0(2131749639, null));
                                            a51 a51Var = I.e;
                                            if (a51Var instanceof t51) {
                                                t51 t51Var = (t51) a51Var;
                                                vj6 vj6Var = t51Var.b;
                                                vj6 vj6Var2 = t51Var.c;
                                                vj6Var.setTextSize(1, 15.0f);
                                                vj6Var2.setTextSize(1, 15.0f);
                                                vj6Var.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                                vj6Var2.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                            }
                                            ldb.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = ldbVar2.O;
                                    ldbVar2.m0 = true;
                                    ldbVar2.o0 = false;
                                    ws5 ws5Var = ldbVar2.a0;
                                    if (ws5Var != null) {
                                        ws5Var.f(true);
                                        ldbVar2.a0 = null;
                                    }
                                    textView2.setText("");
                                    ldbVar2.P.setText(xo6.a0(null, null, 2131749643, fc.R0(ldbVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < jdbVarArr.length; i7++) {
                                        jdb jdbVar3 = jdbVarArr[i7];
                                        if (jdbVar3 != null) {
                                            jdbVar3.setClickable(false);
                                            jdb jdbVar4 = jdbVarArr[i7];
                                            TL_stars.StarGift starGift6 = jdbVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                jdbVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < jdbVarArr.length) {
                                            jdb jdbVar5 = jdbVarArr[i8];
                                            if (jdbVar5 != null) {
                                                TL_stars.StarGift starGift7 = jdbVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + xo6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    ldbVar2.U.animate().alpha(0.0f).start();
                                    linearLayout5.animate().alpha(0.0f).start();
                                    ldbVar2.V.animate().alpha(1.0f).start();
                                    ldbVar2.T.animate().alpha(0.25f).start();
                                    ldbVar2.N.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (jdb jdbVar6 : jdbVarArr) {
                                        TL_stars.StarGift starGift8 = jdbVar6.r;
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
                                    ldbVar2.i0.a(arrayList2, new nn7(ldbVar2, arrayList2, (byte) 14), new adb(ldbVar2, (byte) 0));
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
        this.U.addView(this.w, mgf.d(-2, 54.0f, 49, 32.0f, 340.0f, 32.0f, 84.0f));
        this.U.addView(this.x, mgf.d(-2, 54.0f, 49, 32.0f, 394.0f, 32.0f, 84.0f));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.K = linearLayout5;
        linearLayout5.setOrientation(1);
        cdb cdbVar = new cdb();
        this.J = cdbVar;
        linearLayout5.setBackground(cdbVar);
        cdbVar.a(l8c.q1(0.08f, -1), l8c.q1(0.08f, -1));
        anf.b(linearLayout5, 0.02f, 1.2f);
        addView(linearLayout5, mgf.d(-1, -2.0f, 87, 20.0f, 0.0f, 20.0f, 18.0f));
        linearLayout5.setOnClickListener(new View.OnClickListener(this) {
            public final ldb b;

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
                        ldb ldbVar = this.b;
                        if (ldbVar.I.getAlpha() >= 1.0f && !ldbVar.m0 && !ldbVar.o0 && ldbVar.h0 != null) {
                            new pab(ldbVar.getContext(), h8cVar, ldbVar.d0, ldbVar.g0, ldbVar.h0, true).show();
                            return;
                        }
                        return;
                    default:
                        ldb ldbVar2 = this.b;
                        LinearLayout linearLayout52 = ldbVar2.K;
                        jdb[] jdbVarArr = ldbVar2.n;
                        if (ldbVar2.getAlpha() >= 1.0f && !ldbVar2.m0) {
                            if (ldbVar2.o0) {
                                ldbVar2.b(ldbVar2.d0, ldbVar2.e0, ldbVar2.f0, ldbVar2.g0);
                                return;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = 0;
                            while (true) {
                                TL_stars.StarGift starGift4 = null;
                                if (i6 < jdbVarArr.length) {
                                    jdb jdbVar = jdbVarArr[i6];
                                    if (jdbVar != null) {
                                        TL_stars.StarGift starGift5 = jdbVar.r;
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
                                } else if (!arrayList.isEmpty() && ldbVar2.i0 != null) {
                                    for (jdb jdbVar2 : jdbVarArr) {
                                        if (jdbVar2 != null && jdbVar2.n) {
                                            w51 I = new d61(ldbVar2, h8cVar).I(2131624305, xo6.M0(2131749640, null), xo6.M0(2131749639, null));
                                            a51 a51Var = I.e;
                                            if (a51Var instanceof t51) {
                                                t51 t51Var = (t51) a51Var;
                                                vj6 vj6Var = t51Var.b;
                                                vj6 vj6Var2 = t51Var.c;
                                                vj6Var.setTextSize(1, 15.0f);
                                                vj6Var2.setTextSize(1, 15.0f);
                                                vj6Var.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                                vj6Var2.setPadding(cn.M(4.0f), 0, cn.M(16.0f), 0);
                                            }
                                            ldb.a(I);
                                            I.j();
                                            return;
                                        }
                                    }
                                    TextView textView2 = ldbVar2.O;
                                    ldbVar2.m0 = true;
                                    ldbVar2.o0 = false;
                                    ws5 ws5Var = ldbVar2.a0;
                                    if (ws5Var != null) {
                                        ws5Var.f(true);
                                        ldbVar2.a0 = null;
                                    }
                                    textView2.setText("");
                                    ldbVar2.P.setText(xo6.a0(null, null, 2131749643, fc.R0(ldbVar2.getGiftsSuccessChance())));
                                    for (int i7 = 0; i7 < jdbVarArr.length; i7++) {
                                        jdb jdbVar3 = jdbVarArr[i7];
                                        if (jdbVar3 != null) {
                                            jdbVar3.setClickable(false);
                                            jdb jdbVar4 = jdbVarArr[i7];
                                            TL_stars.StarGift starGift6 = jdbVar4.r;
                                            if (starGift6 == null) {
                                                starGift6 = null;
                                            }
                                            if (starGift6 == null) {
                                                jdbVar4.animate().alpha(0.0f).start();
                                            }
                                        }
                                    }
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < jdbVarArr.length) {
                                            jdb jdbVar5 = jdbVarArr[i8];
                                            if (jdbVar5 != null) {
                                                TL_stars.StarGift starGift7 = jdbVar5.r;
                                                if (starGift7 != null) {
                                                    starGift2 = starGift7;
                                                } else {
                                                    starGift2 = null;
                                                }
                                                if (starGift2 != null) {
                                                    if (starGift7 == null) {
                                                        starGift7 = null;
                                                    }
                                                    textView2.setText(starGift7.title + " #" + xo6.E(starGift7.num, ','));
                                                }
                                            }
                                            i8++;
                                        }
                                    }
                                    ldbVar2.U.animate().alpha(0.0f).start();
                                    linearLayout52.animate().alpha(0.0f).start();
                                    ldbVar2.V.animate().alpha(1.0f).start();
                                    ldbVar2.T.animate().alpha(0.25f).start();
                                    ldbVar2.N.d();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (jdb jdbVar6 : jdbVarArr) {
                                        TL_stars.StarGift starGift8 = jdbVar6.r;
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
                                    ldbVar2.i0.a(arrayList2, new nn7(ldbVar2, arrayList2, (byte) 14), new adb(ldbVar2, (byte) 0));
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
        kpVar2.setTextColor(l8c.q1(0.75f, -1));
        kpVar2.setText(xo6.M0(2131749664, null));
        kpVar2.setTextSize(cn.M(14.0f));
        linearLayout5.addView(kpVar2, mgf.s(-1, 18, 55, 16.0f, 7.33f, 16.0f, 0.0f));
        kp kpVar3 = new kp(context, false, false, false);
        this.M = kpVar3;
        kpVar3.getDrawable().r(true, false);
        kpVar3.setGravity(17);
        kpVar3.setTextColor(l8c.q1(0.75f, -1));
        kpVar3.setText(cn.W2(xo6.a0(null, null, 2131749630, "0%")));
        kpVar3.setTextSize(cn.M(12.0f));
        linearLayout5.addView(kpVar3, mgf.s(-1, 14, 55, 16.0f, 2.66f, 16.0f, 7.66f));
        LinearLayout linearLayout6 = new LinearLayout(context);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(17);
        ?? imageView2 = new ImageView(context);
        this.N = imageView2;
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624050, 30, 30, null);
        linearLayout6.addView((View) imageView2, mgf.t(30, 30, 17, 0, 0, 4, 0));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 20.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(cn.o());
        textView2.setGravity(17);
        textView2.setText(xo6.M0(2131749641, null));
        linearLayout6.addView(textView2, mgf.t(-2, -2, 17, 0, 0, 0, 0));
        this.V.addView(linearLayout6, mgf.d(-1, -2.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.O = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(l8c.q1(0.5f, -1));
        textView3.setTypeface(cn.o());
        textView3.setGravity(17);
        TextView m = j19.m(this.V, textView3, mgf.d(-1, -2.0f, 49, 0.0f, 383.0f, 0.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        m.setTextColor(-1);
        m.setTypeface(cn.o());
        m.setGravity(17);
        m.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        m.setBackground(new zdb(cn.M(14.0f), l8c.q1(0.08f, -1)));
        TextView m2 = j19.m(this.V, m, mgf.d(-2, 27.0f, 81, 0.0f, 0.0f, 0.0f, 74.0f), context);
        m2.setTextSize(1, 13.0f);
        m2.setTextColor(l8c.q1(0.5f, -1));
        dg9.q(m2, 17, null, 2131749642);
        TextView m3 = j19.m(this.V, m2, mgf.d(-1, -2.0f, 81, 42.0f, 0.0f, 42.0f, 24.0f), context);
        m3.setText(xo6.M0(2131749655, null));
        m3.setTextColor(-505270);
        m3.setTextSize(1, 20.0f);
        m3.setTypeface(cn.o());
        m3.setGravity(17);
        TextView m4 = j19.m(this.W, m3, mgf.d(-1, -2.0f, 55, 32.0f, 352.0f, 32.0f, 0.0f), context);
        this.Q = m4;
        m4.setTextColor(-17253);
        m4.setTextSize(1, 13.0f);
        m4.setGravity(17);
        this.W.addView(m4, mgf.d(-1, -2.0f, 55, 32.0f, 383.0f, 32.0f, 0.0f));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.R = linearLayout7;
        linearLayout7.setOrientation(0);
        this.W.addView(linearLayout7, mgf.d(-2, -2.0f, 49, 0.0f, 250.0f, 0.0f, 0.0f));
        this.S = null;
        e(true);
    }

    public static void a(w51 w51Var) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-11841184);
        gradientDrawable.setCornerRadius(cn.M(100.0f));
        a51 a51Var = w51Var.e;
        a51Var.setCustomBackground(gradientDrawable);
        w51Var.l = true;
        a51Var.pillStyle = true;
        a51Var.f();
    }

    public final void b(int i, long j, TLRPC.Document document, String str) {
        jdb[] jdbVarArr;
        float f;
        this.d0 = i;
        this.e0 = j;
        this.f0 = document;
        this.g0 = str;
        this.m0 = false;
        this.o0 = false;
        int i2 = 0;
        while (true) {
            jdbVarArr = this.n;
            if (i2 >= jdbVarArr.length) {
                break;
            }
            jdb jdbVar = jdbVarArr[i2];
            if (jdbVar != null) {
                cn.F2(jdbVar);
            }
            i2++;
        }
        fdb fdbVar = this.h;
        View[] viewArr = fdbVar.a;
        edb edbVar = fdbVar.L;
        if (edbVar != null) {
            edbVar.e = true;
            edbVar.l = false;
            edbVar.a.L = null;
            fdbVar.L = null;
        }
        ValueAnimator valueAnimator = fdbVar.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            fdbVar.K = null;
        }
        fdbVar.J = -1;
        fdbVar.I = 0.0f;
        fdbVar.w.clear();
        fdbVar.x.clear();
        fdbVar.y.clear();
        for (int i3 = 0; i3 < 6; i3++) {
            fdbVar.H[i3] = 0.0f;
        }
        fdbVar.removeAllViews();
        for (int i4 = 0; i4 < viewArr.length; i4++) {
            viewArr[i4].setAlpha(1.0f);
            viewArr[i4].setVisibility(0);
            fdbVar.addView(viewArr[i4], mgf.e(108, 108, 17));
        }
        Matrix.setIdentityM(fdbVar.c, 0);
        fdbVar.e = 0.0f;
        fdbVar.d = 0.0f;
        fdbVar.f = true;
        jdb jdbVar2 = new jdb(getContext());
        jdbVarArr[0] = jdbVar2;
        addView(jdbVar2, mgf.d(76, 76.0f, 49, -117.0f, 74.0f, 0.0f, 0.0f));
        jdb jdbVar3 = new jdb(getContext());
        jdbVarArr[1] = jdbVar3;
        addView(jdbVar3, mgf.d(76, 76.0f, 49, -117.0f, 149.0f, 0.0f, 0.0f));
        jdb jdbVar4 = new jdb(getContext());
        jdbVarArr[2] = jdbVar4;
        addView(jdbVar4, mgf.d(76, 76.0f, 49, 117.0f, 74.0f, 0.0f, 0.0f));
        jdb jdbVar5 = new jdb(getContext());
        jdbVarArr[3] = jdbVar5;
        addView(jdbVar5, mgf.d(76, 76.0f, 49, 117.0f, 149.0f, 0.0f, 0.0f));
        for (int i5 = 0; i5 < jdbVarArr.length; i5++) {
            anf.a(jdbVarArr[i5]);
            jdbVarArr[i5].setClickable(true);
            jdbVarArr[i5].setOnClickListener(new ycb(this, (byte) 4));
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
        hdb hdbVar = this.f;
        hdbVar.setVisibility(8);
        hdbVar.setAlpha(0.0f);
        String M0 = xo6.M0(2131749664, null);
        kp kpVar = this.L;
        kpVar.setText(M0);
        kpVar.setTranslationY(0.0f);
        this.M.setAlpha(1.0f);
        m55.c(i).j(j, new gq1(this, j, j, (byte) 2));
    }

    public final void c(bdb bdbVar) {
        if (bdbVar.d != null) {
            d(bdbVar, cn.W2(xo6.G(Math.round(bdbVar.f * 100.0f), "GiftCraftBackdropChance", bdbVar.d.name)));
        } else if (bdbVar.e != null) {
            d(bdbVar, cn.W2(xo6.G(Math.round(bdbVar.f * 100.0f), "GiftCraftSymbolChance", bdbVar.e.name)));
        }
    }

    public final void d(bdb bdbVar, SpannableStringBuilder spannableStringBuilder) {
        float f;
        float f2;
        ws5 ws5Var = this.a0;
        View view = null;
        if (ws5Var != null) {
            ws5Var.f(true);
            this.a0 = null;
        }
        if (!this.m0 && !this.o0) {
            if (bdbVar.getParent() instanceof View) {
                view = (View) bdbVar.getParent();
            }
            if (view != null) {
                f = view.getX();
            } else {
                f = 0.0f;
            }
            float x = bdbVar.getX() + f;
            if (view != null) {
                f2 = view.getY();
            } else {
                f2 = 0.0f;
            }
            float y = bdbVar.getY() + f2;
            ws5 ws5Var2 = new ws5(getContext(), 3);
            this.a0 = ws5Var2;
            ws5Var2.r(true);
            this.a0.v(spannableStringBuilder);
            ws5 ws5Var3 = this.a0;
            ws5Var3.h = ws5.a(ws5Var3.getText(), this.a0.getTextPaint());
            ws5 ws5Var4 = this.a0;
            ws5Var4.O = Layout.Alignment.ALIGN_CENTER;
            ws5Var4.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
            addView(this.a0, mgf.d(-1, 100.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            this.a0.setTranslationY(y - cn.M(100.0f));
            this.a0.q(0.0f, ((bdbVar.getWidth() / 2.0f) + x) - cn.M(2.0f));
            this.a0.y();
        }
    }

    public final void e(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ldb.e(boolean):void");
    }

    public TL_stars.StarGift getFirstGift() {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            jdb[] jdbVarArr = this.n;
            if (i >= jdbVarArr.length) {
                return null;
            }
            jdb jdbVar = jdbVarArr[i];
            if (jdbVar != null) {
                TL_stars.StarGift starGift2 = jdbVar.r;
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
            jdb[] jdbVarArr = this.n;
            if (i < jdbVarArr.length) {
                jdb jdbVar = jdbVarArr[i];
                if (jdbVar != null) {
                    TL_stars.StarGift starGift = jdbVar.r;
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
            jdb[] jdbVarArr = this.n;
            if (i < jdbVarArr.length) {
                jdb jdbVar = jdbVarArr[i];
                if (jdbVar != null) {
                    TL_stars.StarGift starGift2 = jdbVar.r;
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

    public void setOnAddGift(dyc dycVar) {
        this.j0 = dycVar;
    }

    public void setOnClose(Runnable runnable) {
        this.k0 = runnable;
    }

    public void setOnCraft(fyc fycVar) {
        this.i0 = fycVar;
    }

    public void setOnPendingTap(Runnable runnable) {
        this.l0 = runnable;
    }
}
