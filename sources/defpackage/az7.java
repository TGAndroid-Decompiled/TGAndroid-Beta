package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class az7 extends ty0 {
    public static final int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final db6 T1;
    public final zqb U1;
    public final db6 V1;
    public final TextView W1;
    public final g61 X1;
    public final g61 Y1;
    public z65 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final wy7 h2;
    public int i2;
    public hl6 j2;
    public final wy7 k2;
    public int l2;
    public Runnable m2;
    public mkc n2;
    public ta5 o2;
    public mkc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public qz7 s2;
    public boolean t2;

    public az7(Context context, int i, TL_stars.StarGift starGift, nvb nvbVar) {
        super(context, nvbVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.h2 = new wy7(this, (byte) 0);
        this.k2 = new wy7(this, (byte) 2);
        this.l2 = 2131749569;
        this.a = i;
        this.R1 = c.D(i);
        F();
        this.O1.setLayoutParams(new qe9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / ul.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, n0f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232104);
        qwb.s(imageView, svb.m6, nvbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(svb.f0(svb.w0(svb.i6, nvbVar), 1, -1));
        imageView.setContentDescription(fg6.M0(2131751999, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final az7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                az7 az7Var = this.b;
                switch (b) {
                    case 0:
                        az7Var.dismiss();
                        return;
                    case 1:
                        if (!az7Var.c2) {
                            az7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!az7Var.c2 && !az7Var.g2 && az7Var.Z1 != null) {
                            if (az7Var.a2 != null) {
                                az7Var.g2 = true;
                                az7Var.Y1.setLoading(true);
                                ul.f3(az7Var.h2, 5000L);
                                return;
                            }
                            az7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, n0f.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            q15 q15Var = new q15(i, nvbVar, context);
            if (x4b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            q15Var.h(starGift, false, false, false, z, false);
            q15Var.setImageSize(ul.M(90.0f));
            q15Var.K.setVisibility(8);
            frameLayout.addView(q15Var, n0f.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = svb.G6;
        TextView b = s8f.b(context, 20.0f, i4, r12, r13);
        this.S1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.O1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, n0f.t(-1, -2, 17, 32, i3, 32, 0));
        db6 db6Var = new db6(context, nvbVar);
        this.T1 = db6Var;
        db6Var.setTextSize(r12, 15.0f);
        db6Var.setGravity(17);
        qwb.X(db6Var, i4, nvbVar);
        qwb.G(db6Var, svb.J6, nvbVar);
        this.O1.addView(db6Var, n0f.t(-1, -2, 17, 32, 8, 32, 0));
        zqb zqbVar = new zqb(context, nvbVar);
        this.U1 = zqbVar;
        float f2 = f + 14.0f;
        this.O1.addView(zqbVar, n0f.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        db6 db6Var2 = new db6(context, nvbVar);
        this.V1 = db6Var2;
        db6Var2.setTextSize(r12, 15.0f);
        db6Var2.setGravity(17);
        qwb.X(db6Var2, i4, nvbVar);
        db6Var2.setVisibility(i2);
        this.O1.addView(db6Var2, n0f.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = s8f.b(context, 14.0f, svb.y6, false, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, n0f.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        qwb.h(svb.h5, nvbVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        g61 g61Var = new g61(nvbVar, context, false);
        this.X1 = g61Var;
        g61Var.f();
        g61Var.setBackground(svb.b0(ul.M(24.0f), svb.r1(0.07f, svb.w0(i4, nvbVar))));
        g61Var.setTextColorKey(i4);
        g61Var.i(fg6.M0(2131752563, r13), false, r12);
        g61Var.setOnClickListener(new View.OnClickListener(this) {
            public final az7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                az7 az7Var = this.b;
                switch (b3) {
                    case 0:
                        az7Var.dismiss();
                        return;
                    case 1:
                        if (!az7Var.c2) {
                            az7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!az7Var.c2 && !az7Var.g2 && az7Var.Z1 != null) {
                            if (az7Var.a2 != null) {
                                az7Var.g2 = true;
                                az7Var.Y1.setLoading(true);
                                ul.f3(az7Var.h2, 5000L);
                                return;
                            }
                            az7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(g61Var, n0f.m(1.0f, 0, 48, 0, 6, 0));
        g61 g61Var2 = new g61(nvbVar, context, r12);
        this.Y1 = g61Var2;
        g61Var2.f();
        g61Var2.i(fg6.M0(2131751775, r13), false, r12);
        g61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final az7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                az7 az7Var = this.b;
                switch (b3) {
                    case 0:
                        az7Var.dismiss();
                        return;
                    case 1:
                        if (!az7Var.c2) {
                            az7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!az7Var.c2 && !az7Var.g2 && az7Var.Z1 != null) {
                            if (az7Var.a2 != null) {
                                az7Var.g2 = true;
                                az7Var.Y1.setLoading(true);
                                ul.f3(az7Var.h2, 5000L);
                                return;
                            }
                            az7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(g61Var2, n0f.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, n0f.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, n0f.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(ul.M(6.0f) + this.s0, 0, ul.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, n0f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        ce9 ce9Var = this.j1;
        ce9Var.setPadding(ce9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), ul.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, nvb nvbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = fg6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = wz7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        String M0 = fg6.M0(2131742658, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = a0;
        alertDialog$Builder.g(fg6.M0(2131742656, null), null);
        alertDialog$Builder.j(fg6.M0(2131742504, null), new qf(context, i, nvbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (!this.c2 && !this.e2) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                dismiss();
                hl6 hl6Var = this.j2;
                if (hl6Var != null) {
                    hl6Var.run();
                    return;
                }
                return;
            }
            W0();
        }
    }

    public final void V0() {
        long j;
        if (!this.c2 && this.Z1 != null) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                U0();
                return;
            }
            qz7 qz7Var = this.s2;
            g61 g61Var = this.Y1;
            if (qz7Var != null && !this.t2) {
                this.c2 = true;
                g61Var.setLoading(true);
                this.s2.a(new mkc(this) {
                    public final az7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        az7 az7Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    az7Var.c2 = false;
                                    az7Var.Y1.setLoading(false);
                                    if (az7Var.p2 != null && !c.N(str)) {
                                        az7Var.p2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                az7Var.d2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (az7Var.d2) {
                                    if (!bool.booleanValue()) {
                                        az7Var.d2 = false;
                                        az7Var.c2 = false;
                                        az7Var.Y1.setLoading(false);
                                        if (az7Var.Z1.m) {
                                            az7Var.e2 = true;
                                            az7Var.dismiss();
                                            mkc mkcVar = az7Var.p2;
                                            if (mkcVar != null) {
                                                mkcVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        mkc mkcVar2 = az7Var.p2;
                                        if (mkcVar2 != null) {
                                            mkcVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!az7Var.e2) {
                                        az7Var.e2 = true;
                                        az7Var.d2 = false;
                                        az7Var.c2 = false;
                                        az7Var.dismiss();
                                        Runnable runnable = az7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!az7Var.f2) {
                                        az7Var.f2 = true;
                                        ta5 ta5Var = az7Var.o2;
                                        if (ta5Var != null) {
                                            ta5Var.run();
                                        }
                                    }
                                }
                                mkc mkcVar3 = az7Var.n2;
                                if (mkcVar3 != null) {
                                    mkcVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                z65 z65Var = (z65) obj;
                                az7Var.c2 = false;
                                az7Var.Y1.setLoading(false);
                                if (z65Var != null && !az7Var.e2 && !az7Var.I) {
                                    az7Var.Z1 = z65Var;
                                    az7Var.t2 = true;
                                    az7Var.V0();
                                    az7Var.t2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            z65 z65Var = this.Z1.f;
            c cVar = this.R1;
            if (z65Var != null && cVar.O()) {
                j = this.Z1.f.b;
            } else {
                j = this.Z1.b + this.b2;
            }
            if (cVar.A() < j) {
                Context context = getContext();
                int i = this.a;
                nvb nvbVar = this.H0;
                String a0 = fg6.a0(null, null, this.l2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                String M0 = fg6.M0(2131742658, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = a0;
                alertDialog$Builder.g(fg6.M0(2131742656, null), null);
                alertDialog$Builder.j(fg6.M0(2131742504, null), new qf(context, i, nvbVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.c2 = true;
            g61Var.setLoading(true);
            cVar.s0(this.Z1, new mkc(this) {
                public final az7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    az7 az7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                az7Var.c2 = false;
                                az7Var.Y1.setLoading(false);
                                if (az7Var.p2 != null && !c.N(str)) {
                                    az7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            az7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (az7Var.d2) {
                                if (!bool.booleanValue()) {
                                    az7Var.d2 = false;
                                    az7Var.c2 = false;
                                    az7Var.Y1.setLoading(false);
                                    if (az7Var.Z1.m) {
                                        az7Var.e2 = true;
                                        az7Var.dismiss();
                                        mkc mkcVar = az7Var.p2;
                                        if (mkcVar != null) {
                                            mkcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    mkc mkcVar2 = az7Var.p2;
                                    if (mkcVar2 != null) {
                                        mkcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!az7Var.e2) {
                                    az7Var.e2 = true;
                                    az7Var.d2 = false;
                                    az7Var.c2 = false;
                                    az7Var.dismiss();
                                    Runnable runnable = az7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!az7Var.f2) {
                                    az7Var.f2 = true;
                                    ta5 ta5Var = az7Var.o2;
                                    if (ta5Var != null) {
                                        ta5Var.run();
                                    }
                                }
                            }
                            mkc mkcVar3 = az7Var.n2;
                            if (mkcVar3 != null) {
                                mkcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            z65 z65Var2 = (z65) obj;
                            az7Var.c2 = false;
                            az7Var.Y1.setLoading(false);
                            if (z65Var2 != null && !az7Var.e2 && !az7Var.I) {
                                az7Var.Z1 = z65Var2;
                                az7Var.t2 = true;
                                az7Var.V0();
                                az7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new mkc(this) {
                public final az7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    az7 az7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                az7Var.c2 = false;
                                az7Var.Y1.setLoading(false);
                                if (az7Var.p2 != null && !c.N(str)) {
                                    az7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            az7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (az7Var.d2) {
                                if (!bool.booleanValue()) {
                                    az7Var.d2 = false;
                                    az7Var.c2 = false;
                                    az7Var.Y1.setLoading(false);
                                    if (az7Var.Z1.m) {
                                        az7Var.e2 = true;
                                        az7Var.dismiss();
                                        mkc mkcVar = az7Var.p2;
                                        if (mkcVar != null) {
                                            mkcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    mkc mkcVar2 = az7Var.p2;
                                    if (mkcVar2 != null) {
                                        mkcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!az7Var.e2) {
                                    az7Var.e2 = true;
                                    az7Var.d2 = false;
                                    az7Var.c2 = false;
                                    az7Var.dismiss();
                                    Runnable runnable = az7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!az7Var.f2) {
                                    az7Var.f2 = true;
                                    ta5 ta5Var = az7Var.o2;
                                    if (ta5Var != null) {
                                        ta5Var.run();
                                    }
                                }
                            }
                            mkc mkcVar3 = az7Var.n2;
                            if (mkcVar3 != null) {
                                mkcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            z65 z65Var2 = (z65) obj;
                            az7Var.c2 = false;
                            az7Var.Y1.setLoading(false);
                            if (z65Var2 != null && !az7Var.e2 && !az7Var.I) {
                                az7Var.Z1 = z65Var2;
                                az7Var.t2 = true;
                                az7Var.V0();
                                az7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new wy7(this, (byte) 1));
        }
    }

    public final void W0() {
        wy7 wy7Var = this.k2;
        ul.r(wy7Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        ul.f3(wy7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, mkc mkcVar, mkc mkcVar2) {
        this.m2 = runnable;
        this.n2 = mkcVar;
        this.p2 = mkcVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(z65 z65Var) {
        this.Z1 = z65Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = ul.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new of6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(z65Var, new ox4(this, (byte) 24));
    }

    public final void a1(CharSequence charSequence) {
        int i;
        db6 db6Var = this.V1;
        db6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        db6Var.setVisibility(i);
    }

    public final void b1(CharSequence charSequence, String str) {
        int i;
        this.S1.setText(str);
        setTitle(str);
        db6 db6Var = this.T1;
        db6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        db6Var.setVisibility(i);
    }

    @Override
    public final void dismiss() {
        if (this.d2 && !this.e2) {
            this.e2 = true;
            this.d2 = false;
            Runnable runnable = this.m2;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.g2 = false;
        ul.r(this.h2);
        ul.r(this.k2);
        Runnable runnable2 = this.a2;
        if (runnable2 != null) {
            runnable2.run();
            this.a2 = null;
        }
        super.dismiss();
    }

    @Override
    public final h41 j() {
        return new h41(this.r2, this.H0);
    }
}
