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
public final class r08 extends yy0 {
    public static final int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final dd6 T1;
    public final ctb U1;
    public final dd6 V1;
    public final TextView W1;
    public final o61 X1;
    public final o61 Y1;
    public u85 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final n08 h2;
    public int i2;
    public in6 j2;
    public final n08 k2;
    public int l2;
    public Runnable m2;
    public qmc n2;
    public tc5 o2;
    public qmc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public m18 s2;
    public boolean t2;

    public r08(Context context, int i, TL_stars.StarGift starGift, rxb rxbVar) {
        super(context, rxbVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.h2 = new n08(this, (byte) 0);
        this.k2 = new n08(this, (byte) 2);
        this.l2 = 2131749543;
        this.a = i;
        this.R1 = c.D(i);
        G();
        this.O1.setLayoutParams(new ng9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / bm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, x2f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232106);
        xyb.s(imageView, vxb.g6, rxbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(vxb.c0(vxb.u0(vxb.c6, rxbVar), 1, -1));
        imageView.setContentDescription(fi6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r08 r08Var = this.b;
                switch (b) {
                    case 0:
                        r08Var.dismiss();
                        return;
                    case 1:
                        if (!r08Var.c2) {
                            r08Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!r08Var.c2 && !r08Var.g2 && r08Var.Z1 != null) {
                            if (r08Var.a2 != null) {
                                r08Var.g2 = true;
                                r08Var.Y1.setLoading(true);
                                bm.g3(r08Var.h2, 5000L);
                                return;
                            }
                            r08Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, x2f.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            h35 h35Var = new h35(i, rxbVar, context);
            if (a7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            h35Var.h(starGift, false, false, false, z, false);
            h35Var.setImageSize(bm.M(90.0f));
            h35Var.K.setVisibility(8);
            frameLayout.addView(h35Var, x2f.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = vxb.A6;
        TextView b = abf.b(context, 20.0f, i4, r12, r13);
        this.S1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.O1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, x2f.t(-1, -2, 17, 32, i3, 32, 0));
        dd6 dd6Var = new dd6(context, rxbVar);
        this.T1 = dd6Var;
        dd6Var.setTextSize(r12, 15.0f);
        dd6Var.setGravity(17);
        xyb.X(dd6Var, i4, rxbVar);
        xyb.G(dd6Var, vxb.D6, rxbVar);
        this.O1.addView(dd6Var, x2f.t(-1, -2, 17, 32, 8, 32, 0));
        ctb ctbVar = new ctb(context, rxbVar);
        this.U1 = ctbVar;
        float f2 = f + 14.0f;
        this.O1.addView(ctbVar, x2f.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        dd6 dd6Var2 = new dd6(context, rxbVar);
        this.V1 = dd6Var2;
        dd6Var2.setTextSize(r12, 15.0f);
        dd6Var2.setGravity(17);
        xyb.X(dd6Var2, i4, rxbVar);
        dd6Var2.setVisibility(i2);
        this.O1.addView(dd6Var2, x2f.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = abf.b(context, 14.0f, vxb.s6, false, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, x2f.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        xyb.h(vxb.b5, rxbVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        o61 o61Var = new o61(rxbVar, context, false);
        this.X1 = o61Var;
        o61Var.f();
        o61Var.setBackground(vxb.Y(bm.M(24.0f), vxb.p1(0.07f, vxb.u0(i4, rxbVar))));
        o61Var.setTextColorKey(i4);
        o61Var.i(fi6.M0(2131752564, r13), false, r12);
        o61Var.setOnClickListener(new View.OnClickListener(this) {
            public final r08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                r08 r08Var = this.b;
                switch (b3) {
                    case 0:
                        r08Var.dismiss();
                        return;
                    case 1:
                        if (!r08Var.c2) {
                            r08Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!r08Var.c2 && !r08Var.g2 && r08Var.Z1 != null) {
                            if (r08Var.a2 != null) {
                                r08Var.g2 = true;
                                r08Var.Y1.setLoading(true);
                                bm.g3(r08Var.h2, 5000L);
                                return;
                            }
                            r08Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o61Var, x2f.m(1.0f, 0, 48, 0, 6, 0));
        o61 o61Var2 = new o61(rxbVar, context, r12);
        this.Y1 = o61Var2;
        o61Var2.f();
        o61Var2.i(fi6.M0(2131751776, r13), false, r12);
        o61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final r08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                r08 r08Var = this.b;
                switch (b3) {
                    case 0:
                        r08Var.dismiss();
                        return;
                    case 1:
                        if (!r08Var.c2) {
                            r08Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!r08Var.c2 && !r08Var.g2 && r08Var.Z1 != null) {
                            if (r08Var.a2 != null) {
                                r08Var.g2 = true;
                                r08Var.Y1.setLoading(true);
                                bm.g3(r08Var.h2, 5000L);
                                return;
                            }
                            r08Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o61Var2, x2f.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, x2f.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, x2f.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, x2f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        ag9 ag9Var = this.j1;
        ag9Var.setPadding(ag9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, rxb rxbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = fi6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = s18.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        String M0 = fi6.M0(2131742618, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = a0;
        alertDialog$Builder.g(fi6.M0(2131742616, null), null);
        alertDialog$Builder.j(fi6.M0(2131742461, null), new wf(context, i, rxbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (!this.c2 && !this.e2) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                dismiss();
                in6 in6Var = this.j2;
                if (in6Var != null) {
                    in6Var.run();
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
            m18 m18Var = this.s2;
            o61 o61Var = this.Y1;
            if (m18Var != null && !this.t2) {
                this.c2 = true;
                o61Var.setLoading(true);
                this.s2.a(new qmc(this) {
                    public final r08 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        r08 r08Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    r08Var.c2 = false;
                                    r08Var.Y1.setLoading(false);
                                    if (r08Var.p2 != null && !c.N(str)) {
                                        r08Var.p2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                r08Var.d2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (r08Var.d2) {
                                    if (!bool.booleanValue()) {
                                        r08Var.d2 = false;
                                        r08Var.c2 = false;
                                        r08Var.Y1.setLoading(false);
                                        if (r08Var.Z1.m) {
                                            r08Var.e2 = true;
                                            r08Var.dismiss();
                                            qmc qmcVar = r08Var.p2;
                                            if (qmcVar != null) {
                                                qmcVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        qmc qmcVar2 = r08Var.p2;
                                        if (qmcVar2 != null) {
                                            qmcVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!r08Var.e2) {
                                        r08Var.e2 = true;
                                        r08Var.d2 = false;
                                        r08Var.c2 = false;
                                        r08Var.dismiss();
                                        Runnable runnable = r08Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!r08Var.f2) {
                                        r08Var.f2 = true;
                                        tc5 tc5Var = r08Var.o2;
                                        if (tc5Var != null) {
                                            tc5Var.run();
                                        }
                                    }
                                }
                                qmc qmcVar3 = r08Var.n2;
                                if (qmcVar3 != null) {
                                    qmcVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                u85 u85Var = (u85) obj;
                                r08Var.c2 = false;
                                r08Var.Y1.setLoading(false);
                                if (u85Var != null && !r08Var.e2 && !r08Var.I) {
                                    r08Var.Z1 = u85Var;
                                    r08Var.t2 = true;
                                    r08Var.V0();
                                    r08Var.t2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            u85 u85Var = this.Z1.f;
            c cVar = this.R1;
            if (u85Var != null && cVar.O()) {
                j = this.Z1.f.b;
            } else {
                j = this.Z1.b + this.b2;
            }
            if (cVar.A() < j) {
                Context context = getContext();
                int i = this.a;
                rxb rxbVar = this.H0;
                String a0 = fi6.a0(null, null, this.l2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                String M0 = fi6.M0(2131742618, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = a0;
                alertDialog$Builder.g(fi6.M0(2131742616, null), null);
                alertDialog$Builder.j(fi6.M0(2131742461, null), new wf(context, i, rxbVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.c2 = true;
            o61Var.setLoading(true);
            cVar.t0(this.Z1, new qmc(this) {
                public final r08 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    r08 r08Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                r08Var.c2 = false;
                                r08Var.Y1.setLoading(false);
                                if (r08Var.p2 != null && !c.N(str)) {
                                    r08Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            r08Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (r08Var.d2) {
                                if (!bool.booleanValue()) {
                                    r08Var.d2 = false;
                                    r08Var.c2 = false;
                                    r08Var.Y1.setLoading(false);
                                    if (r08Var.Z1.m) {
                                        r08Var.e2 = true;
                                        r08Var.dismiss();
                                        qmc qmcVar = r08Var.p2;
                                        if (qmcVar != null) {
                                            qmcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    qmc qmcVar2 = r08Var.p2;
                                    if (qmcVar2 != null) {
                                        qmcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!r08Var.e2) {
                                    r08Var.e2 = true;
                                    r08Var.d2 = false;
                                    r08Var.c2 = false;
                                    r08Var.dismiss();
                                    Runnable runnable = r08Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!r08Var.f2) {
                                    r08Var.f2 = true;
                                    tc5 tc5Var = r08Var.o2;
                                    if (tc5Var != null) {
                                        tc5Var.run();
                                    }
                                }
                            }
                            qmc qmcVar3 = r08Var.n2;
                            if (qmcVar3 != null) {
                                qmcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            u85 u85Var2 = (u85) obj;
                            r08Var.c2 = false;
                            r08Var.Y1.setLoading(false);
                            if (u85Var2 != null && !r08Var.e2 && !r08Var.I) {
                                r08Var.Z1 = u85Var2;
                                r08Var.t2 = true;
                                r08Var.V0();
                                r08Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new qmc(this) {
                public final r08 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    r08 r08Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                r08Var.c2 = false;
                                r08Var.Y1.setLoading(false);
                                if (r08Var.p2 != null && !c.N(str)) {
                                    r08Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            r08Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (r08Var.d2) {
                                if (!bool.booleanValue()) {
                                    r08Var.d2 = false;
                                    r08Var.c2 = false;
                                    r08Var.Y1.setLoading(false);
                                    if (r08Var.Z1.m) {
                                        r08Var.e2 = true;
                                        r08Var.dismiss();
                                        qmc qmcVar = r08Var.p2;
                                        if (qmcVar != null) {
                                            qmcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    qmc qmcVar2 = r08Var.p2;
                                    if (qmcVar2 != null) {
                                        qmcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!r08Var.e2) {
                                    r08Var.e2 = true;
                                    r08Var.d2 = false;
                                    r08Var.c2 = false;
                                    r08Var.dismiss();
                                    Runnable runnable = r08Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!r08Var.f2) {
                                    r08Var.f2 = true;
                                    tc5 tc5Var = r08Var.o2;
                                    if (tc5Var != null) {
                                        tc5Var.run();
                                    }
                                }
                            }
                            qmc qmcVar3 = r08Var.n2;
                            if (qmcVar3 != null) {
                                qmcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            u85 u85Var2 = (u85) obj;
                            r08Var.c2 = false;
                            r08Var.Y1.setLoading(false);
                            if (u85Var2 != null && !r08Var.e2 && !r08Var.I) {
                                r08Var.Z1 = u85Var2;
                                r08Var.t2 = true;
                                r08Var.V0();
                                r08Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new n08(this, (byte) 1));
        }
    }

    public final void W0() {
        n08 n08Var = this.k2;
        bm.r(n08Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        bm.g3(n08Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, qmc qmcVar, qmc qmcVar2) {
        this.m2 = runnable;
        this.n2 = qmcVar;
        this.p2 = qmcVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(u85 u85Var) {
        this.Z1 = u85Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = bm.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new oh6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(u85Var, new ey4(this, (byte) 24));
    }

    public final void a1(CharSequence charSequence) {
        int i;
        dd6 dd6Var = this.V1;
        dd6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        dd6Var.setVisibility(i);
    }

    public final void b1(CharSequence charSequence, String str) {
        int i;
        this.S1.setText(str);
        setTitle(str);
        dd6 dd6Var = this.T1;
        dd6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        dd6Var.setVisibility(i);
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
