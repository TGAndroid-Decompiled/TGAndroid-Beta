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
public final class a88 extends k01 {
    public static final int y2 = 0;
    public final c U1;
    public final TextView V1;
    public final tj6 W1;
    public final l2c X1;
    public final tj6 Y1;
    public final TextView Z1;
    public final d81 a2;
    public final d81 b2;
    public se5 c2;
    public Runnable d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final w78 k2;
    public int l2;
    public sy6 m2;
    public final w78 n2;
    public int o2;
    public vcc p2;
    public Runnable q2;
    public cxc r2;
    public Runnable s2;
    public cxc t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public cxc w2;
    public boolean x2;

    public a88(Context context, int i, TL_stars.StarGift starGift, z6c z6cVar) {
        super(context, z6cVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.k2 = new w78(this, (byte) 0);
        this.n2 = new w78(this, (byte) 2);
        this.o2 = 2131749476;
        this.a = i;
        this.U1 = c.F(i);
        E();
        this.R1.setLayoutParams(new ho9(-1, -2));
        this.t1 = 0.1f;
        float f = this.v0 / cn.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1.addView(frameLayout, eff.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232111);
        f8c.s(imageView, d7c.g6, z6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(d7c.d0(d7c.u0(d7c.c6, z6cVar), 1, -1));
        imageView.setContentDescription(uo6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final a88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a88 a88Var = this.b;
                switch (b) {
                    case 0:
                        a88Var.dismiss();
                        return;
                    case 1:
                        if (!a88Var.f2) {
                            a88Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!a88Var.f2 && !a88Var.j2 && a88Var.c2 != null) {
                            if (a88Var.d2 != null) {
                                a88Var.j2 = true;
                                a88Var.b2.setLoading(true);
                                cn.h3(a88Var.k2, 5000L);
                                return;
                            }
                            a88Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, eff.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            u85 u85Var = new u85(i, z6cVar, context);
            if (zfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            u85Var.h(starGift, false, false, false, z, false);
            u85Var.setImageSize(cn.M(90.0f));
            u85Var.N.setVisibility(8);
            frameLayout.addView(u85Var, eff.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = d7c.A6;
        TextView b = eof.b(context, 20.0f, i4, r12, r13);
        this.V1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.R1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, eff.t(-1, -2, 17, 32, i3, 32, 0));
        tj6 tj6Var = new tj6(context, z6cVar);
        this.W1 = tj6Var;
        tj6Var.setTextSize(r12, 15.0f);
        tj6Var.setGravity(17);
        f8c.X(tj6Var, i4, z6cVar);
        f8c.G(tj6Var, d7c.D6, z6cVar);
        this.R1.addView(tj6Var, eff.t(-1, -2, 17, 32, 8, 32, 0));
        l2c l2cVar = new l2c(context, z6cVar);
        this.X1 = l2cVar;
        l2cVar.n = 0.4f;
        l2cVar.requestLayout();
        float f2 = f + 14.0f;
        this.R1.addView(l2cVar, eff.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        tj6 tj6Var2 = new tj6(context, z6cVar);
        this.Y1 = tj6Var2;
        tj6Var2.setTextSize(r12, 15.0f);
        tj6Var2.setGravity(17);
        f8c.X(tj6Var2, i4, z6cVar);
        tj6Var2.setVisibility(i2);
        this.R1.addView(tj6Var2, eff.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = eof.b(context, 14.0f, d7c.s6, false, r13);
        this.Z1 = b2;
        b2.setGravity(17);
        this.R1.addView(b2, eff.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        f8c.h(d7c.b5, z6cVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        d81 d81Var = new d81(z6cVar, context, false);
        this.a2 = d81Var;
        d81Var.f();
        d81Var.setBackground(d7c.Z(cn.M(24.0f), d7c.q1(0.07f, d7c.u0(i4, z6cVar))));
        d81Var.setTextColorKey(i4);
        d81Var.i(uo6.M0(2131752532, r13), false, r12);
        d81Var.setOnClickListener(new View.OnClickListener(this) {
            public final a88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                a88 a88Var = this.b;
                switch (b3) {
                    case 0:
                        a88Var.dismiss();
                        return;
                    case 1:
                        if (!a88Var.f2) {
                            a88Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!a88Var.f2 && !a88Var.j2 && a88Var.c2 != null) {
                            if (a88Var.d2 != null) {
                                a88Var.j2 = true;
                                a88Var.b2.setLoading(true);
                                cn.h3(a88Var.k2, 5000L);
                                return;
                            }
                            a88Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d81Var, eff.m(1.0f, 0, 48, 0, 6, 0));
        d81 d81Var2 = new d81(z6cVar, context, r12);
        this.b2 = d81Var2;
        d81Var2.f();
        d81Var2.i(uo6.M0(2131751740, r13), false, r12);
        d81Var2.setOnClickListener(new View.OnClickListener(this) {
            public final a88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                a88 a88Var = this.b;
                switch (b3) {
                    case 0:
                        a88Var.dismiss();
                        return;
                    case 1:
                        if (!a88Var.f2) {
                            a88Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!a88Var.f2 && !a88Var.j2 && a88Var.c2 != null) {
                            if (a88Var.d2 != null) {
                                a88Var.j2 = true;
                                a88Var.b2.setLoading(true);
                                cn.h3(a88Var.k2, 5000L);
                                return;
                            }
                            a88Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d81Var2, eff.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, eff.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, eff.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(cn.M(6.0f) + this.v0, 0, cn.M(6.0f) + this.v0, 0);
        this.b.addView(frameLayout3, eff.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        un9 un9Var = this.m1;
        un9Var.setPadding(un9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), cn.M(72.0f) + this.m1.getPaddingBottom());
    }

    public static boolean U0(Context context, int i, z6c z6cVar, long j, int i2) {
        if (c.F(i).C() >= j) {
            return true;
        }
        String a0 = uo6.a0(null, null, i2, c.t(j, false));
        HashMap hashMap = b98.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        String M0 = uo6.M0(2131742508, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = a0;
        alertDialog$Builder.g(uo6.M0(2131742506, null), null);
        alertDialog$Builder.j(uo6.M0(2131742350, null), new xg(context, i, z6cVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void V0() {
        if (!this.f2 && !this.h2) {
            if (this.l2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.l2) {
                dismiss();
                sy6 sy6Var = this.m2;
                if (sy6Var != null) {
                    sy6Var.run();
                    return;
                }
                return;
            }
            X0();
        }
    }

    public final void W0() {
        long j;
        if (!this.f2 && this.c2 != null) {
            if (this.l2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.l2) {
                V0();
                return;
            }
            cxc cxcVar = this.w2;
            d81 d81Var = this.b2;
            if (cxcVar != null && !this.x2) {
                this.f2 = true;
                d81Var.setLoading(true);
                this.w2.a(new cxc(this) {
                    public final a88 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        a88 a88Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    a88Var.f2 = false;
                                    a88Var.b2.setLoading(false);
                                    if (a88Var.t2 != null && !c.P(str)) {
                                        a88Var.t2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                a88Var.g2 = true;
                                vcc vccVar = a88Var.p2;
                                if (vccVar != null) {
                                    vccVar.run();
                                    return;
                                }
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (a88Var.g2) {
                                    if (!bool.booleanValue()) {
                                        a88Var.g2 = false;
                                        a88Var.f2 = false;
                                        a88Var.b2.setLoading(false);
                                        if (a88Var.c2.m) {
                                            a88Var.h2 = true;
                                            a88Var.dismiss();
                                            cxc cxcVar2 = a88Var.t2;
                                            if (cxcVar2 != null) {
                                                cxcVar2.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        cxc cxcVar3 = a88Var.t2;
                                        if (cxcVar3 != null) {
                                            cxcVar3.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!a88Var.h2) {
                                        a88Var.h2 = true;
                                        a88Var.g2 = false;
                                        a88Var.f2 = false;
                                        a88Var.dismiss();
                                        Runnable runnable = a88Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!a88Var.i2) {
                                        a88Var.i2 = true;
                                        Runnable runnable2 = a88Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                                cxc cxcVar4 = a88Var.r2;
                                if (cxcVar4 != null) {
                                    cxcVar4.a(bool);
                                    return;
                                }
                                return;
                            default:
                                se5 se5Var = (se5) obj;
                                a88Var.f2 = false;
                                a88Var.b2.setLoading(false);
                                if (se5Var != null && !a88Var.h2 && !a88Var.L) {
                                    a88Var.c2 = se5Var;
                                    a88Var.x2 = true;
                                    a88Var.W0();
                                    a88Var.x2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            se5 se5Var = this.c2.f;
            c cVar = this.U1;
            if (se5Var != null && cVar.Q()) {
                j = this.c2.f.b;
            } else {
                j = this.c2.b + this.e2;
            }
            if (cVar.C() < j) {
                Context context = getContext();
                int i = this.a;
                z6c z6cVar = this.K0;
                String a0 = uo6.a0(null, null, this.o2, c.t(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
                String M0 = uo6.M0(2131742508, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = a0;
                alertDialog$Builder.g(uo6.M0(2131742506, null), null);
                alertDialog$Builder.j(uo6.M0(2131742350, null), new xg(context, i, z6cVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.f2 = true;
            d81Var.setLoading(true);
            cVar.w0(this.c2, new cxc(this) {
                public final a88 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    a88 a88Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                a88Var.f2 = false;
                                a88Var.b2.setLoading(false);
                                if (a88Var.t2 != null && !c.P(str)) {
                                    a88Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            a88Var.g2 = true;
                            vcc vccVar = a88Var.p2;
                            if (vccVar != null) {
                                vccVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (a88Var.g2) {
                                if (!bool.booleanValue()) {
                                    a88Var.g2 = false;
                                    a88Var.f2 = false;
                                    a88Var.b2.setLoading(false);
                                    if (a88Var.c2.m) {
                                        a88Var.h2 = true;
                                        a88Var.dismiss();
                                        cxc cxcVar2 = a88Var.t2;
                                        if (cxcVar2 != null) {
                                            cxcVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    cxc cxcVar3 = a88Var.t2;
                                    if (cxcVar3 != null) {
                                        cxcVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!a88Var.h2) {
                                    a88Var.h2 = true;
                                    a88Var.g2 = false;
                                    a88Var.f2 = false;
                                    a88Var.dismiss();
                                    Runnable runnable = a88Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!a88Var.i2) {
                                    a88Var.i2 = true;
                                    Runnable runnable2 = a88Var.s2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            cxc cxcVar4 = a88Var.r2;
                            if (cxcVar4 != null) {
                                cxcVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            se5 se5Var2 = (se5) obj;
                            a88Var.f2 = false;
                            a88Var.b2.setLoading(false);
                            if (se5Var2 != null && !a88Var.h2 && !a88Var.L) {
                                a88Var.c2 = se5Var2;
                                a88Var.x2 = true;
                                a88Var.W0();
                                a88Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new cxc(this) {
                public final a88 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    a88 a88Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                a88Var.f2 = false;
                                a88Var.b2.setLoading(false);
                                if (a88Var.t2 != null && !c.P(str)) {
                                    a88Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            a88Var.g2 = true;
                            vcc vccVar = a88Var.p2;
                            if (vccVar != null) {
                                vccVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (a88Var.g2) {
                                if (!bool.booleanValue()) {
                                    a88Var.g2 = false;
                                    a88Var.f2 = false;
                                    a88Var.b2.setLoading(false);
                                    if (a88Var.c2.m) {
                                        a88Var.h2 = true;
                                        a88Var.dismiss();
                                        cxc cxcVar2 = a88Var.t2;
                                        if (cxcVar2 != null) {
                                            cxcVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    cxc cxcVar3 = a88Var.t2;
                                    if (cxcVar3 != null) {
                                        cxcVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!a88Var.h2) {
                                    a88Var.h2 = true;
                                    a88Var.g2 = false;
                                    a88Var.f2 = false;
                                    a88Var.dismiss();
                                    Runnable runnable = a88Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!a88Var.i2) {
                                    a88Var.i2 = true;
                                    Runnable runnable2 = a88Var.s2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            cxc cxcVar4 = a88Var.r2;
                            if (cxcVar4 != null) {
                                cxcVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            se5 se5Var2 = (se5) obj;
                            a88Var.f2 = false;
                            a88Var.b2.setLoading(false);
                            if (se5Var2 != null && !a88Var.h2 && !a88Var.L) {
                                a88Var.c2 = se5Var2;
                                a88Var.x2 = true;
                                a88Var.W0();
                                a88Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new w78(this, (byte) 1));
        }
    }

    public final void X0() {
        w78 w78Var = this.n2;
        cn.r(w78Var);
        int i = this.l2;
        if (i <= 0) {
            return;
        }
        cn.h3(w78Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void Y0(Runnable runnable, cxc cxcVar, cxc cxcVar2) {
        this.q2 = runnable;
        this.r2 = cxcVar;
        this.t2 = cxcVar2;
    }

    public final void Z0(String str) {
        this.b2.i(str, false, true);
    }

    public final void a1(se5 se5Var) {
        this.c2 = se5Var;
        Runnable runnable = this.d2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = cn.M(140.0f);
        TextView textView = this.Z1;
        spannableStringBuilder.setSpan(new do6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.e2 = 0L;
        this.d2 = this.U1.m(se5Var, new m35(this, (byte) 24));
    }

    public final void b1(CharSequence charSequence) {
        int i;
        tj6 tj6Var = this.Y1;
        tj6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        tj6Var.setVisibility(i);
    }

    public final void c1(CharSequence charSequence, String str) {
        int i;
        this.V1.setText(str);
        setTitle(str);
        tj6 tj6Var = this.W1;
        tj6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        tj6Var.setVisibility(i);
    }

    @Override
    public final void dismiss() {
        if (this.g2 && !this.h2) {
            this.h2 = true;
            this.g2 = false;
            Runnable runnable = this.q2;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.j2 = false;
        cn.r(this.k2);
        cn.r(this.n2);
        Runnable runnable2 = this.d2;
        if (runnable2 != null) {
            runnable2.run();
            this.d2 = null;
        }
        super.dismiss();
    }

    @Override
    public final b61 j() {
        return new b61(this.v2, this.K0);
    }
}
