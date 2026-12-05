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
public final class ty7 extends oy0 {
    public static final int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final ya6 T1;
    public final rqb U1;
    public final ya6 V1;
    public final TextView W1;
    public final b61 X1;
    public final b61 Y1;
    public t65 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final py7 h2;
    public int i2;
    public cl6 j2;
    public final py7 k2;
    public int l2;
    public Runnable m2;
    public fkc n2;
    public na5 o2;
    public fkc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public jz7 s2;
    public boolean t2;

    public ty7(Context context, int i, TL_stars.StarGift starGift, hvb hvbVar) {
        super(context, hvbVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.h2 = new py7(this, (byte) 0);
        this.k2 = new py7(this, (byte) 2);
        this.l2 = 2131749568;
        this.a = i;
        this.R1 = c.D(i);
        F();
        this.O1.setLayoutParams(new ge9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / pl.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, j0f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232104);
        jwb.s(imageView, lvb.m6, hvbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(lvb.f0(lvb.v0(lvb.i6, hvbVar), 1, -1));
        imageView.setContentDescription(ag6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ty7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ty7 ty7Var = this.b;
                switch (b) {
                    case 0:
                        ty7Var.dismiss();
                        return;
                    case 1:
                        if (!ty7Var.c2) {
                            ty7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!ty7Var.c2 && !ty7Var.g2 && ty7Var.Z1 != null) {
                            if (ty7Var.a2 != null) {
                                ty7Var.g2 = true;
                                ty7Var.Y1.setLoading(true);
                                pl.f3(ty7Var.h2, 5000L);
                                return;
                            }
                            ty7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, j0f.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            k15 k15Var = new k15(i, hvbVar, context);
            if (o4b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            k15Var.h(starGift, false, false, false, z, false);
            k15Var.setImageSize(pl.M(90.0f));
            k15Var.K.setVisibility(8);
            frameLayout.addView(k15Var, j0f.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = lvb.G6;
        TextView b = n8f.b(context, 20.0f, i4, r12, r13);
        this.S1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.O1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, j0f.t(-1, -2, 17, 32, i3, 32, 0));
        ya6 ya6Var = new ya6(context, hvbVar);
        this.T1 = ya6Var;
        ya6Var.setTextSize(r12, 15.0f);
        ya6Var.setGravity(17);
        jwb.X(ya6Var, i4, hvbVar);
        jwb.G(ya6Var, lvb.J6, hvbVar);
        this.O1.addView(ya6Var, j0f.t(-1, -2, 17, 32, 8, 32, 0));
        rqb rqbVar = new rqb(context, hvbVar);
        this.U1 = rqbVar;
        float f2 = f + 14.0f;
        this.O1.addView(rqbVar, j0f.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        ya6 ya6Var2 = new ya6(context, hvbVar);
        this.V1 = ya6Var2;
        ya6Var2.setTextSize(r12, 15.0f);
        ya6Var2.setGravity(17);
        jwb.X(ya6Var2, i4, hvbVar);
        ya6Var2.setVisibility(i2);
        this.O1.addView(ya6Var2, j0f.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = n8f.b(context, 14.0f, lvb.y6, false, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, j0f.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        jwb.h(lvb.h5, hvbVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        b61 b61Var = new b61(hvbVar, context, false);
        this.X1 = b61Var;
        b61Var.f();
        b61Var.setBackground(lvb.b0(pl.M(24.0f), lvb.p1(0.07f, lvb.v0(i4, hvbVar))));
        b61Var.setTextColorKey(i4);
        b61Var.i(ag6.M0(2131752562, r13), false, r12);
        b61Var.setOnClickListener(new View.OnClickListener(this) {
            public final ty7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                ty7 ty7Var = this.b;
                switch (b3) {
                    case 0:
                        ty7Var.dismiss();
                        return;
                    case 1:
                        if (!ty7Var.c2) {
                            ty7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!ty7Var.c2 && !ty7Var.g2 && ty7Var.Z1 != null) {
                            if (ty7Var.a2 != null) {
                                ty7Var.g2 = true;
                                ty7Var.Y1.setLoading(true);
                                pl.f3(ty7Var.h2, 5000L);
                                return;
                            }
                            ty7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(b61Var, j0f.m(1.0f, 0, 48, 0, 6, 0));
        b61 b61Var2 = new b61(hvbVar, context, r12);
        this.Y1 = b61Var2;
        b61Var2.f();
        b61Var2.i(ag6.M0(2131751774, r13), false, r12);
        b61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ty7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                ty7 ty7Var = this.b;
                switch (b3) {
                    case 0:
                        ty7Var.dismiss();
                        return;
                    case 1:
                        if (!ty7Var.c2) {
                            ty7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!ty7Var.c2 && !ty7Var.g2 && ty7Var.Z1 != null) {
                            if (ty7Var.a2 != null) {
                                ty7Var.g2 = true;
                                ty7Var.Y1.setLoading(true);
                                pl.f3(ty7Var.h2, 5000L);
                                return;
                            }
                            ty7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(b61Var2, j0f.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, j0f.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, j0f.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(pl.M(6.0f) + this.s0, 0, pl.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, j0f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        td9 td9Var = this.j1;
        td9Var.setPadding(td9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), pl.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, hvb hvbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = ag6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = pz7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        String M0 = ag6.M0(2131742657, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = a0;
        alertDialog$Builder.g(ag6.M0(2131742655, null), null);
        alertDialog$Builder.j(ag6.M0(2131742503, null), new kf(context, i, hvbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (!this.c2 && !this.e2) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                dismiss();
                cl6 cl6Var = this.j2;
                if (cl6Var != null) {
                    cl6Var.run();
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
            jz7 jz7Var = this.s2;
            b61 b61Var = this.Y1;
            if (jz7Var != null && !this.t2) {
                this.c2 = true;
                b61Var.setLoading(true);
                this.s2.a(new fkc(this) {
                    public final ty7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        ty7 ty7Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    ty7Var.c2 = false;
                                    ty7Var.Y1.setLoading(false);
                                    if (ty7Var.p2 != null && !c.N(str)) {
                                        ty7Var.p2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                ty7Var.d2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (ty7Var.d2) {
                                    if (!bool.booleanValue()) {
                                        ty7Var.d2 = false;
                                        ty7Var.c2 = false;
                                        ty7Var.Y1.setLoading(false);
                                        if (ty7Var.Z1.m) {
                                            ty7Var.e2 = true;
                                            ty7Var.dismiss();
                                            fkc fkcVar = ty7Var.p2;
                                            if (fkcVar != null) {
                                                fkcVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        fkc fkcVar2 = ty7Var.p2;
                                        if (fkcVar2 != null) {
                                            fkcVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!ty7Var.e2) {
                                        ty7Var.e2 = true;
                                        ty7Var.d2 = false;
                                        ty7Var.c2 = false;
                                        ty7Var.dismiss();
                                        Runnable runnable = ty7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!ty7Var.f2) {
                                        ty7Var.f2 = true;
                                        na5 na5Var = ty7Var.o2;
                                        if (na5Var != null) {
                                            na5Var.run();
                                        }
                                    }
                                }
                                fkc fkcVar3 = ty7Var.n2;
                                if (fkcVar3 != null) {
                                    fkcVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                t65 t65Var = (t65) obj;
                                ty7Var.c2 = false;
                                ty7Var.Y1.setLoading(false);
                                if (t65Var != null && !ty7Var.e2 && !ty7Var.I) {
                                    ty7Var.Z1 = t65Var;
                                    ty7Var.t2 = true;
                                    ty7Var.V0();
                                    ty7Var.t2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            t65 t65Var = this.Z1.f;
            c cVar = this.R1;
            if (t65Var != null && cVar.O()) {
                j = this.Z1.f.b;
            } else {
                j = this.Z1.b + this.b2;
            }
            if (cVar.A() < j) {
                Context context = getContext();
                int i = this.a;
                hvb hvbVar = this.H0;
                String a0 = ag6.a0(null, null, this.l2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
                String M0 = ag6.M0(2131742657, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = a0;
                alertDialog$Builder.g(ag6.M0(2131742655, null), null);
                alertDialog$Builder.j(ag6.M0(2131742503, null), new kf(context, i, hvbVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.c2 = true;
            b61Var.setLoading(true);
            cVar.s0(this.Z1, new fkc(this) {
                public final ty7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ty7 ty7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                ty7Var.c2 = false;
                                ty7Var.Y1.setLoading(false);
                                if (ty7Var.p2 != null && !c.N(str)) {
                                    ty7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            ty7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (ty7Var.d2) {
                                if (!bool.booleanValue()) {
                                    ty7Var.d2 = false;
                                    ty7Var.c2 = false;
                                    ty7Var.Y1.setLoading(false);
                                    if (ty7Var.Z1.m) {
                                        ty7Var.e2 = true;
                                        ty7Var.dismiss();
                                        fkc fkcVar = ty7Var.p2;
                                        if (fkcVar != null) {
                                            fkcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    fkc fkcVar2 = ty7Var.p2;
                                    if (fkcVar2 != null) {
                                        fkcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!ty7Var.e2) {
                                    ty7Var.e2 = true;
                                    ty7Var.d2 = false;
                                    ty7Var.c2 = false;
                                    ty7Var.dismiss();
                                    Runnable runnable = ty7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!ty7Var.f2) {
                                    ty7Var.f2 = true;
                                    na5 na5Var = ty7Var.o2;
                                    if (na5Var != null) {
                                        na5Var.run();
                                    }
                                }
                            }
                            fkc fkcVar3 = ty7Var.n2;
                            if (fkcVar3 != null) {
                                fkcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            t65 t65Var2 = (t65) obj;
                            ty7Var.c2 = false;
                            ty7Var.Y1.setLoading(false);
                            if (t65Var2 != null && !ty7Var.e2 && !ty7Var.I) {
                                ty7Var.Z1 = t65Var2;
                                ty7Var.t2 = true;
                                ty7Var.V0();
                                ty7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new fkc(this) {
                public final ty7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ty7 ty7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                ty7Var.c2 = false;
                                ty7Var.Y1.setLoading(false);
                                if (ty7Var.p2 != null && !c.N(str)) {
                                    ty7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            ty7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (ty7Var.d2) {
                                if (!bool.booleanValue()) {
                                    ty7Var.d2 = false;
                                    ty7Var.c2 = false;
                                    ty7Var.Y1.setLoading(false);
                                    if (ty7Var.Z1.m) {
                                        ty7Var.e2 = true;
                                        ty7Var.dismiss();
                                        fkc fkcVar = ty7Var.p2;
                                        if (fkcVar != null) {
                                            fkcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    fkc fkcVar2 = ty7Var.p2;
                                    if (fkcVar2 != null) {
                                        fkcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!ty7Var.e2) {
                                    ty7Var.e2 = true;
                                    ty7Var.d2 = false;
                                    ty7Var.c2 = false;
                                    ty7Var.dismiss();
                                    Runnable runnable = ty7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!ty7Var.f2) {
                                    ty7Var.f2 = true;
                                    na5 na5Var = ty7Var.o2;
                                    if (na5Var != null) {
                                        na5Var.run();
                                    }
                                }
                            }
                            fkc fkcVar3 = ty7Var.n2;
                            if (fkcVar3 != null) {
                                fkcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            t65 t65Var2 = (t65) obj;
                            ty7Var.c2 = false;
                            ty7Var.Y1.setLoading(false);
                            if (t65Var2 != null && !ty7Var.e2 && !ty7Var.I) {
                                ty7Var.Z1 = t65Var2;
                                ty7Var.t2 = true;
                                ty7Var.V0();
                                ty7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new py7(this, (byte) 1));
        }
    }

    public final void W0() {
        py7 py7Var = this.k2;
        pl.r(py7Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        pl.f3(py7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, fkc fkcVar, fkc fkcVar2) {
        this.m2 = runnable;
        this.n2 = fkcVar;
        this.p2 = fkcVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(t65 t65Var) {
        this.Z1 = t65Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = pl.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new jf6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(t65Var, new ix4(this, (byte) 24));
    }

    public final void a1(CharSequence charSequence) {
        int i;
        ya6 ya6Var = this.V1;
        ya6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        ya6Var.setVisibility(i);
    }

    public final void b1(CharSequence charSequence, String str) {
        int i;
        this.S1.setText(str);
        setTitle(str);
        ya6 ya6Var = this.T1;
        ya6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        ya6Var.setVisibility(i);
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
        pl.r(this.h2);
        pl.r(this.k2);
        Runnable runnable2 = this.a2;
        if (runnable2 != null) {
            runnable2.run();
            this.a2 = null;
        }
        super.dismiss();
    }

    @Override
    public final c41 j() {
        return new c41(this.r2, this.H0);
    }
}
