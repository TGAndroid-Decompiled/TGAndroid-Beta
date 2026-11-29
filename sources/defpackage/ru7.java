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
public final class ru7 extends py0 {
    public static final int y2 = 0;
    public final c V1;
    public final TextView W1;
    public final n86 X1;
    public final hmb Y1;
    public final n86 Z1;
    public final TextView a2;
    public final c61 b2;
    public final c61 c2;
    public t45 d2;
    public Runnable e2;
    public long f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public final nu7 l2;
    public int m2;
    public qi6 n2;
    public final nu7 o2;
    public int p2;
    public Runnable q2;
    public rfc r2;
    public d85 s2;
    public rfc t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public hv7 w2;
    public boolean x2;

    public ru7(Context context, int i, TL_stars.StarGift starGift, wqb wqbVar) {
        super(context, wqbVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.l2 = new nu7(this, (byte) 0);
        this.o2 = new nu7(this, (byte) 2);
        this.p2 = 2131749544;
        this.a = i;
        this.V1 = c.C(i);
        J();
        this.S1.setLayoutParams(new ja9(-1, -2));
        this.u1 = 0.1f;
        float f = this.u0 / hm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1.addView(frameLayout, dve.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232102);
        asb.s(imageView, brb.m6, wqbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(brb.f0(brb.v0(brb.i6, wqbVar), 1, -1));
        imageView.setContentDescription(nd6.M0(2131751974, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ru7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ru7 ru7Var = this.b;
                switch (b) {
                    case 0:
                        ru7Var.dismiss();
                        return;
                    case 1:
                        if (!ru7Var.g2) {
                            ru7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!ru7Var.g2 && !ru7Var.k2 && ru7Var.d2 != null) {
                            if (ru7Var.e2 != null) {
                                ru7Var.k2 = true;
                                ru7Var.c2.setLoading(true);
                                hm.d3(ru7Var.l2, 5000L);
                                return;
                            }
                            ru7Var.b1();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, dve.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            lz4 lz4Var = new lz4(i, wqbVar, context);
            if (e0b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            lz4Var.h(starGift, false, false, false, z, false);
            lz4Var.setImageSize(hm.L(90.0f));
            lz4Var.K.setVisibility(8);
            frameLayout.addView(lz4Var, dve.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = brb.G6;
        TextView b = k3f.b(context, 20.0f, i4, r12, r13);
        this.W1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.S1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, dve.t(-1, -2, 17, 32, i3, 32, 0));
        n86 n86Var = new n86(context, wqbVar);
        this.X1 = n86Var;
        n86Var.setTextSize(r12, 15.0f);
        n86Var.setGravity(17);
        asb.X(n86Var, i4, wqbVar);
        asb.G(n86Var, brb.J6, wqbVar);
        this.S1.addView(n86Var, dve.t(-1, -2, 17, 32, 8, 32, 0));
        hmb hmbVar = new hmb(context, wqbVar);
        this.Y1 = hmbVar;
        float f2 = f + 14.0f;
        this.S1.addView(hmbVar, dve.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        n86 n86Var2 = new n86(context, wqbVar);
        this.Z1 = n86Var2;
        n86Var2.setTextSize(r12, 15.0f);
        n86Var2.setGravity(17);
        asb.X(n86Var2, i4, wqbVar);
        n86Var2.setVisibility(i2);
        this.S1.addView(n86Var2, dve.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = k3f.b(context, 14.0f, brb.y6, false, r13);
        this.a2 = b2;
        b2.setGravity(17);
        this.S1.addView(b2, dve.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        asb.h(brb.h5, wqbVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        c61 c61Var = new c61(wqbVar, context, false);
        this.b2 = c61Var;
        c61Var.f();
        c61Var.setBackground(brb.b0(hm.L(24.0f), brb.p1(0.07f, brb.v0(i4, wqbVar))));
        c61Var.setTextColorKey(i4);
        c61Var.i(nd6.M0(2131752538, r13), false, r12);
        c61Var.setOnClickListener(new View.OnClickListener(this) {
            public final ru7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                ru7 ru7Var = this.b;
                switch (b3) {
                    case 0:
                        ru7Var.dismiss();
                        return;
                    case 1:
                        if (!ru7Var.g2) {
                            ru7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!ru7Var.g2 && !ru7Var.k2 && ru7Var.d2 != null) {
                            if (ru7Var.e2 != null) {
                                ru7Var.k2 = true;
                                ru7Var.c2.setLoading(true);
                                hm.d3(ru7Var.l2, 5000L);
                                return;
                            }
                            ru7Var.b1();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(c61Var, dve.m(1.0f, 0, 48, 0, 6, 0));
        c61 c61Var2 = new c61(wqbVar, context, r12);
        this.c2 = c61Var2;
        c61Var2.f();
        c61Var2.i(nd6.M0(2131751750, r13), false, r12);
        c61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ru7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                ru7 ru7Var = this.b;
                switch (b3) {
                    case 0:
                        ru7Var.dismiss();
                        return;
                    case 1:
                        if (!ru7Var.g2) {
                            ru7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!ru7Var.g2 && !ru7Var.k2 && ru7Var.d2 != null) {
                            if (ru7Var.e2 != null) {
                                ru7Var.k2 = true;
                                ru7Var.c2.setLoading(true);
                                hm.d3(ru7Var.l2, 5000L);
                                return;
                            }
                            ru7Var.b1();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(c61Var2, dve.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, dve.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, dve.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(hm.L(6.0f) + this.u0, 0, hm.L(6.0f) + this.u0, 0);
        this.b.addView(frameLayout3, dve.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        u99 u99Var = this.n1;
        u99Var.setPadding(u99Var.getPaddingLeft(), this.n1.getPaddingTop(), this.n1.getPaddingRight(), hm.L(72.0f) + this.n1.getPaddingBottom());
    }

    public static boolean Z0(Context context, int i, wqb wqbVar, long j, int i2) {
        if (c.C(i).z() >= j) {
            return true;
        }
        String a0 = nd6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = nv7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131742684, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = a0;
        alertDialog$Builder.g(nd6.M0(2131742682, null), null);
        alertDialog$Builder.j(nd6.M0(2131742589, null), new cg(context, i, wqbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void a1() {
        if (!this.g2 && !this.i2) {
            if (this.m2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.m2) {
                dismiss();
                qi6 qi6Var = this.n2;
                if (qi6Var != null) {
                    qi6Var.run();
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
            hv7 hv7Var = this.w2;
            c61 c61Var = this.c2;
            if (hv7Var != null && !this.x2) {
                this.g2 = true;
                c61Var.setLoading(true);
                this.w2.a(new rfc(this) {
                    public final ru7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        ru7 ru7Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    ru7Var.g2 = false;
                                    ru7Var.c2.setLoading(false);
                                    if (ru7Var.t2 != null && !c.K(str)) {
                                        ru7Var.t2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                ru7Var.h2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (ru7Var.h2) {
                                    if (!bool.booleanValue()) {
                                        ru7Var.h2 = false;
                                        ru7Var.g2 = false;
                                        ru7Var.c2.setLoading(false);
                                        if (ru7Var.d2.k) {
                                            ru7Var.i2 = true;
                                            ru7Var.dismiss();
                                            rfc rfcVar = ru7Var.t2;
                                            if (rfcVar != null) {
                                                rfcVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        rfc rfcVar2 = ru7Var.t2;
                                        if (rfcVar2 != null) {
                                            rfcVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!ru7Var.i2) {
                                        ru7Var.i2 = true;
                                        ru7Var.h2 = false;
                                        ru7Var.g2 = false;
                                        ru7Var.dismiss();
                                        Runnable runnable = ru7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!ru7Var.j2) {
                                        ru7Var.j2 = true;
                                        d85 d85Var = ru7Var.s2;
                                        if (d85Var != null) {
                                            d85Var.run();
                                        }
                                    }
                                }
                                rfc rfcVar3 = ru7Var.r2;
                                if (rfcVar3 != null) {
                                    rfcVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                t45 t45Var = (t45) obj;
                                ru7Var.g2 = false;
                                ru7Var.c2.setLoading(false);
                                if (t45Var != null && !ru7Var.i2 && !ru7Var.J) {
                                    ru7Var.d2 = t45Var;
                                    ru7Var.x2 = true;
                                    ru7Var.b1();
                                    ru7Var.x2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            t45 t45Var = this.d2.f;
            c cVar = this.V1;
            if (t45Var != null && cVar.L()) {
                j = this.d2.f.b;
            } else {
                j = this.d2.b + this.f2;
            }
            if (cVar.z() < j) {
                Context context = getContext();
                int i = this.a;
                wqb wqbVar = this.J0;
                String a0 = nd6.a0(null, null, this.p2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                String M0 = nd6.M0(2131742684, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = a0;
                alertDialog$Builder.g(nd6.M0(2131742682, null), null);
                alertDialog$Builder.j(nd6.M0(2131742589, null), new cg(context, i, wqbVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.g2 = true;
            c61Var.setLoading(true);
            cVar.p0(this.d2, new rfc(this) {
                public final ru7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ru7 ru7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                ru7Var.g2 = false;
                                ru7Var.c2.setLoading(false);
                                if (ru7Var.t2 != null && !c.K(str)) {
                                    ru7Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            ru7Var.h2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (ru7Var.h2) {
                                if (!bool.booleanValue()) {
                                    ru7Var.h2 = false;
                                    ru7Var.g2 = false;
                                    ru7Var.c2.setLoading(false);
                                    if (ru7Var.d2.k) {
                                        ru7Var.i2 = true;
                                        ru7Var.dismiss();
                                        rfc rfcVar = ru7Var.t2;
                                        if (rfcVar != null) {
                                            rfcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    rfc rfcVar2 = ru7Var.t2;
                                    if (rfcVar2 != null) {
                                        rfcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!ru7Var.i2) {
                                    ru7Var.i2 = true;
                                    ru7Var.h2 = false;
                                    ru7Var.g2 = false;
                                    ru7Var.dismiss();
                                    Runnable runnable = ru7Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!ru7Var.j2) {
                                    ru7Var.j2 = true;
                                    d85 d85Var = ru7Var.s2;
                                    if (d85Var != null) {
                                        d85Var.run();
                                    }
                                }
                            }
                            rfc rfcVar3 = ru7Var.r2;
                            if (rfcVar3 != null) {
                                rfcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            t45 t45Var2 = (t45) obj;
                            ru7Var.g2 = false;
                            ru7Var.c2.setLoading(false);
                            if (t45Var2 != null && !ru7Var.i2 && !ru7Var.J) {
                                ru7Var.d2 = t45Var2;
                                ru7Var.x2 = true;
                                ru7Var.b1();
                                ru7Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new rfc(this) {
                public final ru7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ru7 ru7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                ru7Var.g2 = false;
                                ru7Var.c2.setLoading(false);
                                if (ru7Var.t2 != null && !c.K(str)) {
                                    ru7Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            ru7Var.h2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (ru7Var.h2) {
                                if (!bool.booleanValue()) {
                                    ru7Var.h2 = false;
                                    ru7Var.g2 = false;
                                    ru7Var.c2.setLoading(false);
                                    if (ru7Var.d2.k) {
                                        ru7Var.i2 = true;
                                        ru7Var.dismiss();
                                        rfc rfcVar = ru7Var.t2;
                                        if (rfcVar != null) {
                                            rfcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    rfc rfcVar2 = ru7Var.t2;
                                    if (rfcVar2 != null) {
                                        rfcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!ru7Var.i2) {
                                    ru7Var.i2 = true;
                                    ru7Var.h2 = false;
                                    ru7Var.g2 = false;
                                    ru7Var.dismiss();
                                    Runnable runnable = ru7Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!ru7Var.j2) {
                                    ru7Var.j2 = true;
                                    d85 d85Var = ru7Var.s2;
                                    if (d85Var != null) {
                                        d85Var.run();
                                    }
                                }
                            }
                            rfc rfcVar3 = ru7Var.r2;
                            if (rfcVar3 != null) {
                                rfcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            t45 t45Var2 = (t45) obj;
                            ru7Var.g2 = false;
                            ru7Var.c2.setLoading(false);
                            if (t45Var2 != null && !ru7Var.i2 && !ru7Var.J) {
                                ru7Var.d2 = t45Var2;
                                ru7Var.x2 = true;
                                ru7Var.b1();
                                ru7Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new nu7(this, (byte) 1));
        }
    }

    public final void c1() {
        nu7 nu7Var = this.o2;
        hm.r(nu7Var);
        int i = this.m2;
        if (i <= 0) {
            return;
        }
        hm.d3(nu7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void d1(Runnable runnable, rfc rfcVar, rfc rfcVar2) {
        this.q2 = runnable;
        this.r2 = rfcVar;
        this.t2 = rfcVar2;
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
        hm.r(this.l2);
        hm.r(this.o2);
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

    public final void f1(t45 t45Var) {
        this.d2 = t45Var;
        Runnable runnable = this.e2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int L = hm.L(140.0f);
        TextView textView = this.a2;
        spannableStringBuilder.setSpan(new xc6(L, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.f2 = 0L;
        this.e2 = this.V1.k(t45Var, new iv4(this, (byte) 22));
    }

    public final void g1(CharSequence charSequence) {
        int i;
        n86 n86Var = this.Z1;
        n86Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        n86Var.setVisibility(i);
    }

    public final void h1(CharSequence charSequence, String str) {
        int i;
        this.W1.setText(str);
        setTitle(str);
        n86 n86Var = this.X1;
        n86Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        n86Var.setVisibility(i);
    }

    @Override
    public final d41 j() {
        return new d41(this.v2, this.J0);
    }
}
