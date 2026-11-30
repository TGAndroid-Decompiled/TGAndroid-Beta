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
public final class pv7 extends qx0 {
    public static final int y2 = 0;
    public final c V1;
    public final TextView W1;
    public final v86 X1;
    public final fnb Y1;
    public final v86 Z1;
    public final TextView a2;
    public final d51 b2;
    public final d51 c2;
    public s45 d2;
    public Runnable e2;
    public long f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public final lv7 l2;
    public int m2;
    public zi6 n2;
    public final lv7 o2;
    public int p2;
    public Runnable q2;
    public ngc r2;
    public m85 s2;
    public ngc t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public fw7 w2;
    public boolean x2;

    public pv7(Context context, int i, TL_stars.StarGift starGift, trb trbVar) {
        super(context, trbVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.l2 = new lv7(this, (byte) 0);
        this.o2 = new lv7(this, (byte) 2);
        this.p2 = 2131749568;
        this.a = i;
        this.V1 = c.D(i);
        J();
        this.S1.setLayoutParams(new gb9(-1, -2));
        this.u1 = 0.1f;
        float f = this.u0 / hl.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1.addView(frameLayout, rwe.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232104);
        vsb.s(imageView, xrb.m6, trbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(xrb.f0(xrb.v0(xrb.i6, trbVar), 1, -1));
        imageView.setContentDescription(xd6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final pv7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pv7 pv7Var = this.b;
                switch (b) {
                    case 0:
                        pv7Var.dismiss();
                        return;
                    case 1:
                        if (!pv7Var.g2) {
                            pv7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!pv7Var.g2 && !pv7Var.k2 && pv7Var.d2 != null) {
                            if (pv7Var.e2 != null) {
                                pv7Var.k2 = true;
                                pv7Var.c2.setLoading(true);
                                hl.e3(pv7Var.l2, 5000L);
                                return;
                            }
                            pv7Var.b1();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, rwe.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            kz4 kz4Var = new kz4(i, trbVar, context);
            if (e1b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            kz4Var.h(starGift, false, false, false, z, false);
            kz4Var.setImageSize(hl.M(90.0f));
            kz4Var.K.setVisibility(8);
            frameLayout.addView(kz4Var, rwe.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = xrb.G6;
        TextView b = r4f.b(context, 20.0f, i4, r12, r13);
        this.W1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.S1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, rwe.t(-1, -2, 17, 32, i3, 32, 0));
        v86 v86Var = new v86(context, trbVar);
        this.X1 = v86Var;
        v86Var.setTextSize(r12, 15.0f);
        v86Var.setGravity(17);
        vsb.X(v86Var, i4, trbVar);
        vsb.G(v86Var, xrb.J6, trbVar);
        this.S1.addView(v86Var, rwe.t(-1, -2, 17, 32, 8, 32, 0));
        fnb fnbVar = new fnb(context, trbVar);
        this.Y1 = fnbVar;
        float f2 = f + 14.0f;
        this.S1.addView(fnbVar, rwe.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        v86 v86Var2 = new v86(context, trbVar);
        this.Z1 = v86Var2;
        v86Var2.setTextSize(r12, 15.0f);
        v86Var2.setGravity(17);
        vsb.X(v86Var2, i4, trbVar);
        v86Var2.setVisibility(i2);
        this.S1.addView(v86Var2, rwe.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = r4f.b(context, 14.0f, xrb.y6, false, r13);
        this.a2 = b2;
        b2.setGravity(17);
        this.S1.addView(b2, rwe.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        vsb.h(xrb.h5, trbVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        d51 d51Var = new d51(trbVar, context, false);
        this.b2 = d51Var;
        d51Var.f();
        d51Var.setBackground(xrb.b0(hl.M(24.0f), xrb.p1(0.07f, xrb.v0(i4, trbVar))));
        d51Var.setTextColorKey(i4);
        d51Var.i(xd6.M0(2131752562, r13), false, r12);
        d51Var.setOnClickListener(new View.OnClickListener(this) {
            public final pv7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                pv7 pv7Var = this.b;
                switch (b3) {
                    case 0:
                        pv7Var.dismiss();
                        return;
                    case 1:
                        if (!pv7Var.g2) {
                            pv7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!pv7Var.g2 && !pv7Var.k2 && pv7Var.d2 != null) {
                            if (pv7Var.e2 != null) {
                                pv7Var.k2 = true;
                                pv7Var.c2.setLoading(true);
                                hl.e3(pv7Var.l2, 5000L);
                                return;
                            }
                            pv7Var.b1();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d51Var, rwe.m(1.0f, 0, 48, 0, 6, 0));
        d51 d51Var2 = new d51(trbVar, context, r12);
        this.c2 = d51Var2;
        d51Var2.f();
        d51Var2.i(xd6.M0(2131751774, r13), false, r12);
        d51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final pv7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                pv7 pv7Var = this.b;
                switch (b3) {
                    case 0:
                        pv7Var.dismiss();
                        return;
                    case 1:
                        if (!pv7Var.g2) {
                            pv7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!pv7Var.g2 && !pv7Var.k2 && pv7Var.d2 != null) {
                            if (pv7Var.e2 != null) {
                                pv7Var.k2 = true;
                                pv7Var.c2.setLoading(true);
                                hl.e3(pv7Var.l2, 5000L);
                                return;
                            }
                            pv7Var.b1();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d51Var2, rwe.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, rwe.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, rwe.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(hl.M(6.0f) + this.u0, 0, hl.M(6.0f) + this.u0, 0);
        this.b.addView(frameLayout3, rwe.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        ra9 ra9Var = this.n1;
        ra9Var.setPadding(ra9Var.getPaddingLeft(), this.n1.getPaddingTop(), this.n1.getPaddingRight(), hl.M(72.0f) + this.n1.getPaddingBottom());
    }

    public static boolean Z0(Context context, int i, trb trbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = xd6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = lw7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(2131742708, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = a0;
        alertDialog$Builder.g(xd6.M0(2131742706, null), null);
        alertDialog$Builder.j(xd6.M0(2131742554, null), new bf(context, i, trbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void a1() {
        if (!this.g2 && !this.i2) {
            if (this.m2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.m2) {
                dismiss();
                zi6 zi6Var = this.n2;
                if (zi6Var != null) {
                    zi6Var.run();
                    return;
                }
                return;
            }
            c1();
        }
    }

    public final void b1() {
        long j;
        if (!this.g2 && this.d2 != null) {
            if (this.m2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.m2) {
                a1();
                return;
            }
            fw7 fw7Var = this.w2;
            d51 d51Var = this.c2;
            if (fw7Var != null && !this.x2) {
                this.g2 = true;
                d51Var.setLoading(true);
                this.w2.a(new ngc(this) {
                    public final pv7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        pv7 pv7Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    pv7Var.g2 = false;
                                    pv7Var.c2.setLoading(false);
                                    if (pv7Var.t2 != null && !c.N(str)) {
                                        pv7Var.t2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                pv7Var.h2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (pv7Var.h2) {
                                    if (!bool.booleanValue()) {
                                        pv7Var.h2 = false;
                                        pv7Var.g2 = false;
                                        pv7Var.c2.setLoading(false);
                                        if (pv7Var.d2.m) {
                                            pv7Var.i2 = true;
                                            pv7Var.dismiss();
                                            ngc ngcVar = pv7Var.t2;
                                            if (ngcVar != null) {
                                                ngcVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        ngc ngcVar2 = pv7Var.t2;
                                        if (ngcVar2 != null) {
                                            ngcVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!pv7Var.i2) {
                                        pv7Var.i2 = true;
                                        pv7Var.h2 = false;
                                        pv7Var.g2 = false;
                                        pv7Var.dismiss();
                                        Runnable runnable = pv7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!pv7Var.j2) {
                                        pv7Var.j2 = true;
                                        m85 m85Var = pv7Var.s2;
                                        if (m85Var != null) {
                                            m85Var.run();
                                        }
                                    }
                                }
                                ngc ngcVar3 = pv7Var.r2;
                                if (ngcVar3 != null) {
                                    ngcVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                s45 s45Var = (s45) obj;
                                pv7Var.g2 = false;
                                pv7Var.c2.setLoading(false);
                                if (s45Var != null && !pv7Var.i2 && !pv7Var.J) {
                                    pv7Var.d2 = s45Var;
                                    pv7Var.x2 = true;
                                    pv7Var.b1();
                                    pv7Var.x2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            s45 s45Var = this.d2.f;
            c cVar = this.V1;
            if (s45Var != null && cVar.O()) {
                j = this.d2.f.b;
            } else {
                j = this.d2.b + this.f2;
            }
            if (cVar.A() < j) {
                Context context = getContext();
                int i = this.a;
                trb trbVar = this.J0;
                String a0 = xd6.a0(null, null, this.p2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
                String M0 = xd6.M0(2131742708, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = a0;
                alertDialog$Builder.g(xd6.M0(2131742706, null), null);
                alertDialog$Builder.j(xd6.M0(2131742554, null), new bf(context, i, trbVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.g2 = true;
            d51Var.setLoading(true);
            cVar.s0(this.d2, new ngc(this) {
                public final pv7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    pv7 pv7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                pv7Var.g2 = false;
                                pv7Var.c2.setLoading(false);
                                if (pv7Var.t2 != null && !c.N(str)) {
                                    pv7Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            pv7Var.h2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (pv7Var.h2) {
                                if (!bool.booleanValue()) {
                                    pv7Var.h2 = false;
                                    pv7Var.g2 = false;
                                    pv7Var.c2.setLoading(false);
                                    if (pv7Var.d2.m) {
                                        pv7Var.i2 = true;
                                        pv7Var.dismiss();
                                        ngc ngcVar = pv7Var.t2;
                                        if (ngcVar != null) {
                                            ngcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    ngc ngcVar2 = pv7Var.t2;
                                    if (ngcVar2 != null) {
                                        ngcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!pv7Var.i2) {
                                    pv7Var.i2 = true;
                                    pv7Var.h2 = false;
                                    pv7Var.g2 = false;
                                    pv7Var.dismiss();
                                    Runnable runnable = pv7Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!pv7Var.j2) {
                                    pv7Var.j2 = true;
                                    m85 m85Var = pv7Var.s2;
                                    if (m85Var != null) {
                                        m85Var.run();
                                    }
                                }
                            }
                            ngc ngcVar3 = pv7Var.r2;
                            if (ngcVar3 != null) {
                                ngcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            s45 s45Var2 = (s45) obj;
                            pv7Var.g2 = false;
                            pv7Var.c2.setLoading(false);
                            if (s45Var2 != null && !pv7Var.i2 && !pv7Var.J) {
                                pv7Var.d2 = s45Var2;
                                pv7Var.x2 = true;
                                pv7Var.b1();
                                pv7Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new ngc(this) {
                public final pv7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    pv7 pv7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                pv7Var.g2 = false;
                                pv7Var.c2.setLoading(false);
                                if (pv7Var.t2 != null && !c.N(str)) {
                                    pv7Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            pv7Var.h2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (pv7Var.h2) {
                                if (!bool.booleanValue()) {
                                    pv7Var.h2 = false;
                                    pv7Var.g2 = false;
                                    pv7Var.c2.setLoading(false);
                                    if (pv7Var.d2.m) {
                                        pv7Var.i2 = true;
                                        pv7Var.dismiss();
                                        ngc ngcVar = pv7Var.t2;
                                        if (ngcVar != null) {
                                            ngcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    ngc ngcVar2 = pv7Var.t2;
                                    if (ngcVar2 != null) {
                                        ngcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!pv7Var.i2) {
                                    pv7Var.i2 = true;
                                    pv7Var.h2 = false;
                                    pv7Var.g2 = false;
                                    pv7Var.dismiss();
                                    Runnable runnable = pv7Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!pv7Var.j2) {
                                    pv7Var.j2 = true;
                                    m85 m85Var = pv7Var.s2;
                                    if (m85Var != null) {
                                        m85Var.run();
                                    }
                                }
                            }
                            ngc ngcVar3 = pv7Var.r2;
                            if (ngcVar3 != null) {
                                ngcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            s45 s45Var2 = (s45) obj;
                            pv7Var.g2 = false;
                            pv7Var.c2.setLoading(false);
                            if (s45Var2 != null && !pv7Var.i2 && !pv7Var.J) {
                                pv7Var.d2 = s45Var2;
                                pv7Var.x2 = true;
                                pv7Var.b1();
                                pv7Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new lv7(this, (byte) 1));
        }
    }

    public final void c1() {
        lv7 lv7Var = this.o2;
        hl.r(lv7Var);
        int i = this.m2;
        if (i <= 0) {
            return;
        }
        hl.e3(lv7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void d1(Runnable runnable, ngc ngcVar, ngc ngcVar2) {
        this.q2 = runnable;
        this.r2 = ngcVar;
        this.t2 = ngcVar2;
    }

    @Override
    public final void dismiss() {
        if (this.h2 && !this.i2) {
            this.i2 = true;
            this.h2 = false;
            Runnable runnable = this.q2;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.k2 = false;
        hl.r(this.l2);
        hl.r(this.o2);
        Runnable runnable2 = this.e2;
        if (runnable2 != null) {
            runnable2.run();
            this.e2 = null;
        }
        super.dismiss();
    }

    public final void e1(String str) {
        this.c2.i(str, false, true);
    }

    public final void f1(s45 s45Var) {
        this.d2 = s45Var;
        Runnable runnable = this.e2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = hl.M(140.0f);
        TextView textView = this.a2;
        spannableStringBuilder.setSpan(new gd6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.f2 = 0L;
        this.e2 = this.V1.k(s45Var, new iv4(this, (byte) 23));
    }

    public final void g1(CharSequence charSequence) {
        int i;
        v86 v86Var = this.Z1;
        v86Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        v86Var.setVisibility(i);
    }

    public final void h1(CharSequence charSequence, String str) {
        int i;
        this.W1.setText(str);
        setTitle(str);
        v86 v86Var = this.X1;
        v86Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        v86Var.setVisibility(i);
    }

    @Override
    public final e31 j() {
        return new e31(this.v2, this.J0);
    }
}
