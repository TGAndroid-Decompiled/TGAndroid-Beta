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
public final class u08 extends yy0 {
    public static final int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final fd6 T1;
    public final jtb U1;
    public final fd6 V1;
    public final TextView W1;
    public final o61 X1;
    public final o61 Y1;
    public w85 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final q08 h2;
    public int i2;
    public kn6 j2;
    public final q08 k2;
    public int l2;
    public Runnable m2;
    public xmc n2;
    public vc5 o2;
    public xmc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public p18 s2;
    public boolean t2;

    public u08(Context context, int i, TL_stars.StarGift starGift, yxb yxbVar) {
        super(context, yxbVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.h2 = new q08(this, (byte) 0);
        this.k2 = new q08(this, (byte) 2);
        this.l2 = 2131749543;
        this.a = i;
        this.R1 = c.D(i);
        G();
        this.O1.setLayoutParams(new qg9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / bm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, h3f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232106);
        ezb.s(imageView, cyb.g6, yxbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(cyb.c0(cyb.u0(cyb.c6, yxbVar), 1, -1));
        imageView.setContentDescription(hi6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final u08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u08 u08Var = this.b;
                switch (b) {
                    case 0:
                        u08Var.dismiss();
                        return;
                    case 1:
                        if (!u08Var.c2) {
                            u08Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!u08Var.c2 && !u08Var.g2 && u08Var.Z1 != null) {
                            if (u08Var.a2 != null) {
                                u08Var.g2 = true;
                                u08Var.Y1.setLoading(true);
                                bm.g3(u08Var.h2, 5000L);
                                return;
                            }
                            u08Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, h3f.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            j35 j35Var = new j35(i, yxbVar, context);
            if (d7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            j35Var.h(starGift, false, false, false, z, false);
            j35Var.setImageSize(bm.M(90.0f));
            j35Var.K.setVisibility(8);
            frameLayout.addView(j35Var, h3f.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = cyb.A6;
        TextView b = kbf.b(context, 20.0f, i4, r12, r13);
        this.S1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.O1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, h3f.t(-1, -2, 17, 32, i3, 32, 0));
        fd6 fd6Var = new fd6(context, yxbVar);
        this.T1 = fd6Var;
        fd6Var.setTextSize(r12, 15.0f);
        fd6Var.setGravity(17);
        ezb.X(fd6Var, i4, yxbVar);
        ezb.G(fd6Var, cyb.D6, yxbVar);
        this.O1.addView(fd6Var, h3f.t(-1, -2, 17, 32, 8, 32, 0));
        jtb jtbVar = new jtb(context, yxbVar);
        this.U1 = jtbVar;
        float f2 = f + 14.0f;
        this.O1.addView(jtbVar, h3f.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        fd6 fd6Var2 = new fd6(context, yxbVar);
        this.V1 = fd6Var2;
        fd6Var2.setTextSize(r12, 15.0f);
        fd6Var2.setGravity(17);
        ezb.X(fd6Var2, i4, yxbVar);
        fd6Var2.setVisibility(i2);
        this.O1.addView(fd6Var2, h3f.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = kbf.b(context, 14.0f, cyb.s6, false, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, h3f.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ezb.h(cyb.b5, yxbVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        o61 o61Var = new o61(yxbVar, context, false);
        this.X1 = o61Var;
        o61Var.f();
        o61Var.setBackground(cyb.Y(bm.M(24.0f), cyb.p1(0.07f, cyb.u0(i4, yxbVar))));
        o61Var.setTextColorKey(i4);
        o61Var.i(hi6.M0(2131752564, r13), false, r12);
        o61Var.setOnClickListener(new View.OnClickListener(this) {
            public final u08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                u08 u08Var = this.b;
                switch (b3) {
                    case 0:
                        u08Var.dismiss();
                        return;
                    case 1:
                        if (!u08Var.c2) {
                            u08Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!u08Var.c2 && !u08Var.g2 && u08Var.Z1 != null) {
                            if (u08Var.a2 != null) {
                                u08Var.g2 = true;
                                u08Var.Y1.setLoading(true);
                                bm.g3(u08Var.h2, 5000L);
                                return;
                            }
                            u08Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o61Var, h3f.m(1.0f, 0, 48, 0, 6, 0));
        o61 o61Var2 = new o61(yxbVar, context, r12);
        this.Y1 = o61Var2;
        o61Var2.f();
        o61Var2.i(hi6.M0(2131751776, r13), false, r12);
        o61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final u08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                u08 u08Var = this.b;
                switch (b3) {
                    case 0:
                        u08Var.dismiss();
                        return;
                    case 1:
                        if (!u08Var.c2) {
                            u08Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!u08Var.c2 && !u08Var.g2 && u08Var.Z1 != null) {
                            if (u08Var.a2 != null) {
                                u08Var.g2 = true;
                                u08Var.Y1.setLoading(true);
                                bm.g3(u08Var.h2, 5000L);
                                return;
                            }
                            u08Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o61Var2, h3f.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, h3f.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, h3f.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, h3f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        dg9 dg9Var = this.j1;
        dg9Var.setPadding(dg9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, yxb yxbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = hi6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = v18.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        String M0 = hi6.M0(2131742618, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = a0;
        alertDialog$Builder.g(hi6.M0(2131742616, null), null);
        alertDialog$Builder.j(hi6.M0(2131742461, null), new wf(context, i, yxbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (!this.c2 && !this.e2) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                dismiss();
                kn6 kn6Var = this.j2;
                if (kn6Var != null) {
                    kn6Var.run();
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
            p18 p18Var = this.s2;
            o61 o61Var = this.Y1;
            if (p18Var != null && !this.t2) {
                this.c2 = true;
                o61Var.setLoading(true);
                this.s2.a(new xmc(this) {
                    public final u08 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        u08 u08Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    u08Var.c2 = false;
                                    u08Var.Y1.setLoading(false);
                                    if (u08Var.p2 != null && !c.N(str)) {
                                        u08Var.p2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                u08Var.d2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (u08Var.d2) {
                                    if (!bool.booleanValue()) {
                                        u08Var.d2 = false;
                                        u08Var.c2 = false;
                                        u08Var.Y1.setLoading(false);
                                        if (u08Var.Z1.m) {
                                            u08Var.e2 = true;
                                            u08Var.dismiss();
                                            xmc xmcVar = u08Var.p2;
                                            if (xmcVar != null) {
                                                xmcVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        xmc xmcVar2 = u08Var.p2;
                                        if (xmcVar2 != null) {
                                            xmcVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!u08Var.e2) {
                                        u08Var.e2 = true;
                                        u08Var.d2 = false;
                                        u08Var.c2 = false;
                                        u08Var.dismiss();
                                        Runnable runnable = u08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!u08Var.f2) {
                                        u08Var.f2 = true;
                                        vc5 vc5Var = u08Var.o2;
                                        if (vc5Var != null) {
                                            vc5Var.run();
                                        }
                                    }
                                }
                                xmc xmcVar3 = u08Var.n2;
                                if (xmcVar3 != null) {
                                    xmcVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                w85 w85Var = (w85) obj;
                                u08Var.c2 = false;
                                u08Var.Y1.setLoading(false);
                                if (w85Var != null && !u08Var.e2 && !u08Var.I) {
                                    u08Var.Z1 = w85Var;
                                    u08Var.t2 = true;
                                    u08Var.V0();
                                    u08Var.t2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            w85 w85Var = this.Z1.f;
            c cVar = this.R1;
            if (w85Var != null && cVar.O()) {
                j = this.Z1.f.b;
            } else {
                j = this.Z1.b + this.b2;
            }
            if (cVar.A() < j) {
                Context context = getContext();
                int i = this.a;
                yxb yxbVar = this.H0;
                String a0 = hi6.a0(null, null, this.l2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
                String M0 = hi6.M0(2131742618, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = a0;
                alertDialog$Builder.g(hi6.M0(2131742616, null), null);
                alertDialog$Builder.j(hi6.M0(2131742461, null), new wf(context, i, yxbVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.c2 = true;
            o61Var.setLoading(true);
            cVar.t0(this.Z1, new xmc(this) {
                public final u08 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    u08 u08Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                u08Var.c2 = false;
                                u08Var.Y1.setLoading(false);
                                if (u08Var.p2 != null && !c.N(str)) {
                                    u08Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            u08Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (u08Var.d2) {
                                if (!bool.booleanValue()) {
                                    u08Var.d2 = false;
                                    u08Var.c2 = false;
                                    u08Var.Y1.setLoading(false);
                                    if (u08Var.Z1.m) {
                                        u08Var.e2 = true;
                                        u08Var.dismiss();
                                        xmc xmcVar = u08Var.p2;
                                        if (xmcVar != null) {
                                            xmcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    xmc xmcVar2 = u08Var.p2;
                                    if (xmcVar2 != null) {
                                        xmcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!u08Var.e2) {
                                    u08Var.e2 = true;
                                    u08Var.d2 = false;
                                    u08Var.c2 = false;
                                    u08Var.dismiss();
                                    Runnable runnable = u08Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!u08Var.f2) {
                                    u08Var.f2 = true;
                                    vc5 vc5Var = u08Var.o2;
                                    if (vc5Var != null) {
                                        vc5Var.run();
                                    }
                                }
                            }
                            xmc xmcVar3 = u08Var.n2;
                            if (xmcVar3 != null) {
                                xmcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            w85 w85Var2 = (w85) obj;
                            u08Var.c2 = false;
                            u08Var.Y1.setLoading(false);
                            if (w85Var2 != null && !u08Var.e2 && !u08Var.I) {
                                u08Var.Z1 = w85Var2;
                                u08Var.t2 = true;
                                u08Var.V0();
                                u08Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new xmc(this) {
                public final u08 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    u08 u08Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                u08Var.c2 = false;
                                u08Var.Y1.setLoading(false);
                                if (u08Var.p2 != null && !c.N(str)) {
                                    u08Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            u08Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (u08Var.d2) {
                                if (!bool.booleanValue()) {
                                    u08Var.d2 = false;
                                    u08Var.c2 = false;
                                    u08Var.Y1.setLoading(false);
                                    if (u08Var.Z1.m) {
                                        u08Var.e2 = true;
                                        u08Var.dismiss();
                                        xmc xmcVar = u08Var.p2;
                                        if (xmcVar != null) {
                                            xmcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    xmc xmcVar2 = u08Var.p2;
                                    if (xmcVar2 != null) {
                                        xmcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!u08Var.e2) {
                                    u08Var.e2 = true;
                                    u08Var.d2 = false;
                                    u08Var.c2 = false;
                                    u08Var.dismiss();
                                    Runnable runnable = u08Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!u08Var.f2) {
                                    u08Var.f2 = true;
                                    vc5 vc5Var = u08Var.o2;
                                    if (vc5Var != null) {
                                        vc5Var.run();
                                    }
                                }
                            }
                            xmc xmcVar3 = u08Var.n2;
                            if (xmcVar3 != null) {
                                xmcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            w85 w85Var2 = (w85) obj;
                            u08Var.c2 = false;
                            u08Var.Y1.setLoading(false);
                            if (w85Var2 != null && !u08Var.e2 && !u08Var.I) {
                                u08Var.Z1 = w85Var2;
                                u08Var.t2 = true;
                                u08Var.V0();
                                u08Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new q08(this, (byte) 1));
        }
    }

    public final void W0() {
        q08 q08Var = this.k2;
        bm.r(q08Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        bm.g3(q08Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, xmc xmcVar, xmc xmcVar2) {
        this.m2 = runnable;
        this.n2 = xmcVar;
        this.p2 = xmcVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(w85 w85Var) {
        this.Z1 = w85Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = bm.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new qh6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(w85Var, new gy4(this, (byte) 24));
    }

    public final void a1(CharSequence charSequence) {
        int i;
        fd6 fd6Var = this.V1;
        fd6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        fd6Var.setVisibility(i);
    }

    public final void b1(CharSequence charSequence, String str) {
        int i;
        this.S1.setText(str);
        setTitle(str);
        fd6 fd6Var = this.T1;
        fd6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        fd6Var.setVisibility(i);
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
        bm.r(this.h2);
        bm.r(this.k2);
        Runnable runnable2 = this.a2;
        if (runnable2 != null) {
            runnable2.run();
            this.a2 = null;
        }
        super.dismiss();
    }

    @Override
    public final m41 j() {
        return new m41(this.r2, this.H0);
    }
}
