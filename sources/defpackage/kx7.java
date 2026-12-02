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
public final class kx7 extends ny0 {
    public static final int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final na6 T1;
    public final epb U1;
    public final na6 V1;
    public final TextView W1;
    public final a61 X1;
    public final a61 Y1;
    public k65 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final gx7 h2;
    public int i2;
    public rk6 j2;
    public final gx7 k2;
    public int l2;
    public Runnable m2;
    public qic n2;
    public ea5 o2;
    public qic p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public ay7 s2;
    public boolean t2;

    public kx7(Context context, int i, TL_stars.StarGift starGift, stb stbVar) {
        super(context, stbVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.h2 = new gx7(this, (byte) 0);
        this.k2 = new gx7(this, (byte) 2);
        this.l2 = 2131749568;
        this.a = i;
        this.R1 = c.D(i);
        F();
        this.O1.setLayoutParams(new bd9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / ol.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, tye.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232104);
        vub.s(imageView, xtb.m6, stbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(xtb.f0(xtb.v0(xtb.i6, stbVar), 1, -1));
        imageView.setContentDescription(pf6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final kx7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                kx7 kx7Var = this.b;
                switch (b) {
                    case 0:
                        kx7Var.dismiss();
                        return;
                    case 1:
                        if (!kx7Var.c2) {
                            kx7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!kx7Var.c2 && !kx7Var.g2 && kx7Var.Z1 != null) {
                            if (kx7Var.a2 != null) {
                                kx7Var.g2 = true;
                                kx7Var.Y1.setLoading(true);
                                ol.e3(kx7Var.h2, 5000L);
                                return;
                            }
                            kx7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, tye.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            b15 b15Var = new b15(i, stbVar, context);
            if (c3b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            b15Var.h(starGift, false, false, false, z, false);
            b15Var.setImageSize(ol.M(90.0f));
            b15Var.K.setVisibility(8);
            frameLayout.addView(b15Var, tye.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = xtb.G6;
        TextView b = u6f.b(context, 20.0f, i4, r12, r13);
        this.S1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.O1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, tye.t(-1, -2, 17, 32, i3, 32, 0));
        na6 na6Var = new na6(context, stbVar);
        this.T1 = na6Var;
        na6Var.setTextSize(r12, 15.0f);
        na6Var.setGravity(17);
        vub.X(na6Var, i4, stbVar);
        vub.G(na6Var, xtb.J6, stbVar);
        this.O1.addView(na6Var, tye.t(-1, -2, 17, 32, 8, 32, 0));
        epb epbVar = new epb(context, stbVar);
        this.U1 = epbVar;
        float f2 = f + 14.0f;
        this.O1.addView(epbVar, tye.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        na6 na6Var2 = new na6(context, stbVar);
        this.V1 = na6Var2;
        na6Var2.setTextSize(r12, 15.0f);
        na6Var2.setGravity(17);
        vub.X(na6Var2, i4, stbVar);
        na6Var2.setVisibility(i2);
        this.O1.addView(na6Var2, tye.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = u6f.b(context, 14.0f, xtb.y6, false, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, tye.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        vub.h(xtb.h5, stbVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        a61 a61Var = new a61(stbVar, context, false);
        this.X1 = a61Var;
        a61Var.f();
        a61Var.setBackground(xtb.b0(ol.M(24.0f), xtb.p1(0.07f, xtb.v0(i4, stbVar))));
        a61Var.setTextColorKey(i4);
        a61Var.i(pf6.M0(2131752562, r13), false, r12);
        a61Var.setOnClickListener(new View.OnClickListener(this) {
            public final kx7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                kx7 kx7Var = this.b;
                switch (b3) {
                    case 0:
                        kx7Var.dismiss();
                        return;
                    case 1:
                        if (!kx7Var.c2) {
                            kx7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!kx7Var.c2 && !kx7Var.g2 && kx7Var.Z1 != null) {
                            if (kx7Var.a2 != null) {
                                kx7Var.g2 = true;
                                kx7Var.Y1.setLoading(true);
                                ol.e3(kx7Var.h2, 5000L);
                                return;
                            }
                            kx7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(a61Var, tye.m(1.0f, 0, 48, 0, 6, 0));
        a61 a61Var2 = new a61(stbVar, context, r12);
        this.Y1 = a61Var2;
        a61Var2.f();
        a61Var2.i(pf6.M0(2131751774, r13), false, r12);
        a61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final kx7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                kx7 kx7Var = this.b;
                switch (b3) {
                    case 0:
                        kx7Var.dismiss();
                        return;
                    case 1:
                        if (!kx7Var.c2) {
                            kx7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!kx7Var.c2 && !kx7Var.g2 && kx7Var.Z1 != null) {
                            if (kx7Var.a2 != null) {
                                kx7Var.g2 = true;
                                kx7Var.Y1.setLoading(true);
                                ol.e3(kx7Var.h2, 5000L);
                                return;
                            }
                            kx7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(a61Var2, tye.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, tye.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, tye.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(ol.M(6.0f) + this.s0, 0, ol.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, tye.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        mc9 mc9Var = this.j1;
        mc9Var.setPadding(mc9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), ol.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, stb stbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = pf6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = gy7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = pf6.M0(2131742702, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = a0;
        alertDialog$Builder.g(pf6.M0(2131742700, null), null);
        alertDialog$Builder.j(pf6.M0(2131742548, null), new jf(context, i, stbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (!this.c2 && !this.e2) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                dismiss();
                rk6 rk6Var = this.j2;
                if (rk6Var != null) {
                    rk6Var.run();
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
            ay7 ay7Var = this.s2;
            a61 a61Var = this.Y1;
            if (ay7Var != null && !this.t2) {
                this.c2 = true;
                a61Var.setLoading(true);
                this.s2.a(new qic(this) {
                    public final kx7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        kx7 kx7Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    kx7Var.c2 = false;
                                    kx7Var.Y1.setLoading(false);
                                    if (kx7Var.p2 != null && !c.N(str)) {
                                        kx7Var.p2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                kx7Var.d2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (kx7Var.d2) {
                                    if (!bool.booleanValue()) {
                                        kx7Var.d2 = false;
                                        kx7Var.c2 = false;
                                        kx7Var.Y1.setLoading(false);
                                        if (kx7Var.Z1.m) {
                                            kx7Var.e2 = true;
                                            kx7Var.dismiss();
                                            qic qicVar = kx7Var.p2;
                                            if (qicVar != null) {
                                                qicVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        qic qicVar2 = kx7Var.p2;
                                        if (qicVar2 != null) {
                                            qicVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!kx7Var.e2) {
                                        kx7Var.e2 = true;
                                        kx7Var.d2 = false;
                                        kx7Var.c2 = false;
                                        kx7Var.dismiss();
                                        Runnable runnable = kx7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!kx7Var.f2) {
                                        kx7Var.f2 = true;
                                        ea5 ea5Var = kx7Var.o2;
                                        if (ea5Var != null) {
                                            ea5Var.run();
                                        }
                                    }
                                }
                                qic qicVar3 = kx7Var.n2;
                                if (qicVar3 != null) {
                                    qicVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                k65 k65Var = (k65) obj;
                                kx7Var.c2 = false;
                                kx7Var.Y1.setLoading(false);
                                if (k65Var != null && !kx7Var.e2 && !kx7Var.I) {
                                    kx7Var.Z1 = k65Var;
                                    kx7Var.t2 = true;
                                    kx7Var.V0();
                                    kx7Var.t2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            k65 k65Var = this.Z1.f;
            c cVar = this.R1;
            if (k65Var != null && cVar.O()) {
                j = this.Z1.f.b;
            } else {
                j = this.Z1.b + this.b2;
            }
            if (cVar.A() < j) {
                Context context = getContext();
                int i = this.a;
                stb stbVar = this.H0;
                String a0 = pf6.a0(null, null, this.l2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                String M0 = pf6.M0(2131742702, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = a0;
                alertDialog$Builder.g(pf6.M0(2131742700, null), null);
                alertDialog$Builder.j(pf6.M0(2131742548, null), new jf(context, i, stbVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.c2 = true;
            a61Var.setLoading(true);
            cVar.s0(this.Z1, new qic(this) {
                public final kx7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    kx7 kx7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                kx7Var.c2 = false;
                                kx7Var.Y1.setLoading(false);
                                if (kx7Var.p2 != null && !c.N(str)) {
                                    kx7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            kx7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (kx7Var.d2) {
                                if (!bool.booleanValue()) {
                                    kx7Var.d2 = false;
                                    kx7Var.c2 = false;
                                    kx7Var.Y1.setLoading(false);
                                    if (kx7Var.Z1.m) {
                                        kx7Var.e2 = true;
                                        kx7Var.dismiss();
                                        qic qicVar = kx7Var.p2;
                                        if (qicVar != null) {
                                            qicVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    qic qicVar2 = kx7Var.p2;
                                    if (qicVar2 != null) {
                                        qicVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!kx7Var.e2) {
                                    kx7Var.e2 = true;
                                    kx7Var.d2 = false;
                                    kx7Var.c2 = false;
                                    kx7Var.dismiss();
                                    Runnable runnable = kx7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!kx7Var.f2) {
                                    kx7Var.f2 = true;
                                    ea5 ea5Var = kx7Var.o2;
                                    if (ea5Var != null) {
                                        ea5Var.run();
                                    }
                                }
                            }
                            qic qicVar3 = kx7Var.n2;
                            if (qicVar3 != null) {
                                qicVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            k65 k65Var2 = (k65) obj;
                            kx7Var.c2 = false;
                            kx7Var.Y1.setLoading(false);
                            if (k65Var2 != null && !kx7Var.e2 && !kx7Var.I) {
                                kx7Var.Z1 = k65Var2;
                                kx7Var.t2 = true;
                                kx7Var.V0();
                                kx7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new qic(this) {
                public final kx7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    kx7 kx7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                kx7Var.c2 = false;
                                kx7Var.Y1.setLoading(false);
                                if (kx7Var.p2 != null && !c.N(str)) {
                                    kx7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            kx7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (kx7Var.d2) {
                                if (!bool.booleanValue()) {
                                    kx7Var.d2 = false;
                                    kx7Var.c2 = false;
                                    kx7Var.Y1.setLoading(false);
                                    if (kx7Var.Z1.m) {
                                        kx7Var.e2 = true;
                                        kx7Var.dismiss();
                                        qic qicVar = kx7Var.p2;
                                        if (qicVar != null) {
                                            qicVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    qic qicVar2 = kx7Var.p2;
                                    if (qicVar2 != null) {
                                        qicVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!kx7Var.e2) {
                                    kx7Var.e2 = true;
                                    kx7Var.d2 = false;
                                    kx7Var.c2 = false;
                                    kx7Var.dismiss();
                                    Runnable runnable = kx7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!kx7Var.f2) {
                                    kx7Var.f2 = true;
                                    ea5 ea5Var = kx7Var.o2;
                                    if (ea5Var != null) {
                                        ea5Var.run();
                                    }
                                }
                            }
                            qic qicVar3 = kx7Var.n2;
                            if (qicVar3 != null) {
                                qicVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            k65 k65Var2 = (k65) obj;
                            kx7Var.c2 = false;
                            kx7Var.Y1.setLoading(false);
                            if (k65Var2 != null && !kx7Var.e2 && !kx7Var.I) {
                                kx7Var.Z1 = k65Var2;
                                kx7Var.t2 = true;
                                kx7Var.V0();
                                kx7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new gx7(this, (byte) 1));
        }
    }

    public final void W0() {
        gx7 gx7Var = this.k2;
        ol.r(gx7Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        ol.e3(gx7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, qic qicVar, qic qicVar2) {
        this.m2 = runnable;
        this.n2 = qicVar;
        this.p2 = qicVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(k65 k65Var) {
        this.Z1 = k65Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = ol.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new ye6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(k65Var, new zw4(this, (byte) 23));
    }

    public final void a1(CharSequence charSequence) {
        int i;
        na6 na6Var = this.V1;
        na6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        na6Var.setVisibility(i);
    }

    public final void b1(CharSequence charSequence, String str) {
        int i;
        this.S1.setText(str);
        setTitle(str);
        na6 na6Var = this.T1;
        na6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        na6Var.setVisibility(i);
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
        ol.r(this.h2);
        ol.r(this.k2);
        Runnable runnable2 = this.a2;
        if (runnable2 != null) {
            runnable2.run();
            this.a2 = null;
        }
        super.dismiss();
    }

    @Override
    public final b41 j() {
        return new b41(this.r2, this.H0);
    }
}
