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
public final class c18 extends fz0 {
    public static final int y2 = 0;
    public final c U1;
    public final TextView V1;
    public final kd6 W1;
    public final nee X1;
    public final kd6 Y1;
    public final TextView Z1;
    public final v61 a2;
    public final v61 b2;
    public ma5 c2;
    public Runnable d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final y08 k2;
    public int l2;
    public yt6 m2;
    public final y08 n2;
    public int o2;
    public ame p2;
    public Runnable q2;
    public d8f r2;
    public Runnable s2;
    public d8f t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public d8f w2;
    public boolean x2;

    public c18(Context context, int i, TL_stars.StarGift starGift, wie wieVar) {
        super(context, wieVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.k2 = new y08(this, (byte) 0);
        this.n2 = new y08(this, (byte) 2);
        this.o2 = 2131749476;
        this.a = i;
        this.U1 = c.F(i);
        D();
        this.R1.setLayoutParams(new wf9(-1, -2));
        this.t1 = 0.1f;
        float f = this.v0 / nm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1.addView(frameLayout, nqh.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232111);
        cke.s(imageView, aje.g6, wieVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(aje.d0(aje.u0(aje.c6, wieVar), 1, -1));
        imageView.setContentDescription(ki6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final c18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c18 c18Var = this.b;
                switch (b) {
                    case 0:
                        c18Var.dismiss();
                        return;
                    case 1:
                        if (!c18Var.f2) {
                            c18Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!c18Var.f2 && !c18Var.j2 && c18Var.c2 != null) {
                            if (c18Var.d2 != null) {
                                c18Var.j2 = true;
                                c18Var.b2.setLoading(true);
                                nm.i3(c18Var.k2, 5000L);
                                return;
                            }
                            c18Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, nqh.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            p45 p45Var = new p45(i, wieVar, context);
            if (o5b.i(starGift.attributes, rpc.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            p45Var.h(starGift, false, false, false, z, false);
            p45Var.setImageSize(nm.M(90.0f));
            p45Var.N.setVisibility(8);
            frameLayout.addView(p45Var, nqh.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = aje.A6;
        TextView b = c0i.b(context, 20.0f, i4, r12, r13);
        this.V1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.R1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, nqh.t(-1, -2, 17, 32, i3, 32, 0));
        kd6 kd6Var = new kd6(context, wieVar);
        this.W1 = kd6Var;
        kd6Var.setTextSize(r12, 15.0f);
        kd6Var.setGravity(17);
        cke.X(kd6Var, i4, wieVar);
        cke.G(kd6Var, aje.D6, wieVar);
        this.R1.addView(kd6Var, nqh.t(-1, -2, 17, 32, 8, 32, 0));
        nee neeVar = new nee(context, wieVar);
        this.X1 = neeVar;
        neeVar.n = 0.4f;
        neeVar.requestLayout();
        float f2 = f + 14.0f;
        this.R1.addView(neeVar, nqh.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        kd6 kd6Var2 = new kd6(context, wieVar);
        this.Y1 = kd6Var2;
        kd6Var2.setTextSize(r12, 15.0f);
        kd6Var2.setGravity(17);
        cke.X(kd6Var2, i4, wieVar);
        kd6Var2.setVisibility(i2);
        this.R1.addView(kd6Var2, nqh.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = c0i.b(context, 14.0f, aje.s6, false, r13);
        this.Z1 = b2;
        b2.setGravity(17);
        this.R1.addView(b2, nqh.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        cke.h(aje.b5, wieVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        v61 v61Var = new v61(wieVar, context, false);
        this.a2 = v61Var;
        v61Var.f();
        v61Var.setBackground(aje.Z(nm.M(24.0f), aje.q1(0.07f, aje.u0(i4, wieVar))));
        v61Var.setTextColorKey(i4);
        v61Var.i(ki6.M0(2131752532, r13), false, r12);
        v61Var.setOnClickListener(new View.OnClickListener(this) {
            public final c18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                c18 c18Var = this.b;
                switch (b3) {
                    case 0:
                        c18Var.dismiss();
                        return;
                    case 1:
                        if (!c18Var.f2) {
                            c18Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!c18Var.f2 && !c18Var.j2 && c18Var.c2 != null) {
                            if (c18Var.d2 != null) {
                                c18Var.j2 = true;
                                c18Var.b2.setLoading(true);
                                nm.i3(c18Var.k2, 5000L);
                                return;
                            }
                            c18Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(v61Var, nqh.m(1.0f, 0, 48, 0, 6, 0));
        v61 v61Var2 = new v61(wieVar, context, r12);
        this.b2 = v61Var2;
        v61Var2.f();
        v61Var2.i(ki6.M0(2131751740, r13), false, r12);
        v61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final c18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                c18 c18Var = this.b;
                switch (b3) {
                    case 0:
                        c18Var.dismiss();
                        return;
                    case 1:
                        if (!c18Var.f2) {
                            c18Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!c18Var.f2 && !c18Var.j2 && c18Var.c2 != null) {
                            if (c18Var.d2 != null) {
                                c18Var.j2 = true;
                                c18Var.b2.setLoading(true);
                                nm.i3(c18Var.k2, 5000L);
                                return;
                            }
                            c18Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(v61Var2, nqh.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, nqh.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, nqh.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(nm.M(6.0f) + this.v0, 0, nm.M(6.0f) + this.v0, 0);
        this.b.addView(frameLayout3, nqh.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        kf9 kf9Var = this.m1;
        kf9Var.setPadding(kf9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), nm.M(72.0f) + this.m1.getPaddingBottom());
    }

    public static boolean U0(Context context, int i, wie wieVar, long j, int i2) {
        if (c.F(i).C() >= j) {
            return true;
        }
        String a0 = ki6.a0(null, null, i2, c.t(j, false));
        HashMap hashMap = d28.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        String M0 = ki6.M0(2131742508, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = a0;
        alertDialog$Builder.g(ki6.M0(2131742506, null), null);
        alertDialog$Builder.j(ki6.M0(2131742350, null), new tg(context, i, wieVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void V0() {
        if (!this.f2 && !this.h2) {
            if (this.l2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.l2) {
                dismiss();
                yt6 yt6Var = this.m2;
                if (yt6Var != null) {
                    yt6Var.run();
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
            d8f d8fVar = this.w2;
            v61 v61Var = this.b2;
            if (d8fVar != null && !this.x2) {
                this.f2 = true;
                v61Var.setLoading(true);
                this.w2.a(new d8f(this) {
                    public final c18 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        c18 c18Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    c18Var.f2 = false;
                                    c18Var.b2.setLoading(false);
                                    if (c18Var.t2 != null && !c.P(str)) {
                                        c18Var.t2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                c18Var.g2 = true;
                                ame ameVar = c18Var.p2;
                                if (ameVar != null) {
                                    ameVar.run();
                                    return;
                                }
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (c18Var.g2) {
                                    if (!bool.booleanValue()) {
                                        c18Var.g2 = false;
                                        c18Var.f2 = false;
                                        c18Var.b2.setLoading(false);
                                        if (c18Var.c2.m) {
                                            c18Var.h2 = true;
                                            c18Var.dismiss();
                                            d8f d8fVar2 = c18Var.t2;
                                            if (d8fVar2 != null) {
                                                d8fVar2.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        d8f d8fVar3 = c18Var.t2;
                                        if (d8fVar3 != null) {
                                            d8fVar3.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!c18Var.h2) {
                                        c18Var.h2 = true;
                                        c18Var.g2 = false;
                                        c18Var.f2 = false;
                                        c18Var.dismiss();
                                        Runnable runnable = c18Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!c18Var.i2) {
                                        c18Var.i2 = true;
                                        Runnable runnable2 = c18Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                                d8f d8fVar4 = c18Var.r2;
                                if (d8fVar4 != null) {
                                    d8fVar4.a(bool);
                                    return;
                                }
                                return;
                            default:
                                ma5 ma5Var = (ma5) obj;
                                c18Var.f2 = false;
                                c18Var.b2.setLoading(false);
                                if (ma5Var != null && !c18Var.h2 && !c18Var.L) {
                                    c18Var.c2 = ma5Var;
                                    c18Var.x2 = true;
                                    c18Var.W0();
                                    c18Var.x2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            ma5 ma5Var = this.c2.f;
            c cVar = this.U1;
            if (ma5Var != null && cVar.Q()) {
                j = this.c2.f.b;
            } else {
                j = this.c2.b + this.e2;
            }
            if (cVar.C() < j) {
                Context context = getContext();
                int i = this.a;
                wie wieVar = this.K0;
                String a0 = ki6.a0(null, null, this.o2, c.t(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
                String M0 = ki6.M0(2131742508, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = a0;
                alertDialog$Builder.g(ki6.M0(2131742506, null), null);
                alertDialog$Builder.j(ki6.M0(2131742350, null), new tg(context, i, wieVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.f2 = true;
            v61Var.setLoading(true);
            cVar.w0(this.c2, new d8f(this) {
                public final c18 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    c18 c18Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                c18Var.f2 = false;
                                c18Var.b2.setLoading(false);
                                if (c18Var.t2 != null && !c.P(str)) {
                                    c18Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            c18Var.g2 = true;
                            ame ameVar = c18Var.p2;
                            if (ameVar != null) {
                                ameVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (c18Var.g2) {
                                if (!bool.booleanValue()) {
                                    c18Var.g2 = false;
                                    c18Var.f2 = false;
                                    c18Var.b2.setLoading(false);
                                    if (c18Var.c2.m) {
                                        c18Var.h2 = true;
                                        c18Var.dismiss();
                                        d8f d8fVar2 = c18Var.t2;
                                        if (d8fVar2 != null) {
                                            d8fVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    d8f d8fVar3 = c18Var.t2;
                                    if (d8fVar3 != null) {
                                        d8fVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!c18Var.h2) {
                                    c18Var.h2 = true;
                                    c18Var.g2 = false;
                                    c18Var.f2 = false;
                                    c18Var.dismiss();
                                    Runnable runnable = c18Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!c18Var.i2) {
                                    c18Var.i2 = true;
                                    Runnable runnable2 = c18Var.s2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            d8f d8fVar4 = c18Var.r2;
                            if (d8fVar4 != null) {
                                d8fVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            ma5 ma5Var2 = (ma5) obj;
                            c18Var.f2 = false;
                            c18Var.b2.setLoading(false);
                            if (ma5Var2 != null && !c18Var.h2 && !c18Var.L) {
                                c18Var.c2 = ma5Var2;
                                c18Var.x2 = true;
                                c18Var.W0();
                                c18Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new d8f(this) {
                public final c18 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    c18 c18Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                c18Var.f2 = false;
                                c18Var.b2.setLoading(false);
                                if (c18Var.t2 != null && !c.P(str)) {
                                    c18Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            c18Var.g2 = true;
                            ame ameVar = c18Var.p2;
                            if (ameVar != null) {
                                ameVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (c18Var.g2) {
                                if (!bool.booleanValue()) {
                                    c18Var.g2 = false;
                                    c18Var.f2 = false;
                                    c18Var.b2.setLoading(false);
                                    if (c18Var.c2.m) {
                                        c18Var.h2 = true;
                                        c18Var.dismiss();
                                        d8f d8fVar2 = c18Var.t2;
                                        if (d8fVar2 != null) {
                                            d8fVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    d8f d8fVar3 = c18Var.t2;
                                    if (d8fVar3 != null) {
                                        d8fVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!c18Var.h2) {
                                    c18Var.h2 = true;
                                    c18Var.g2 = false;
                                    c18Var.f2 = false;
                                    c18Var.dismiss();
                                    Runnable runnable = c18Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!c18Var.i2) {
                                    c18Var.i2 = true;
                                    Runnable runnable2 = c18Var.s2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            d8f d8fVar4 = c18Var.r2;
                            if (d8fVar4 != null) {
                                d8fVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            ma5 ma5Var2 = (ma5) obj;
                            c18Var.f2 = false;
                            c18Var.b2.setLoading(false);
                            if (ma5Var2 != null && !c18Var.h2 && !c18Var.L) {
                                c18Var.c2 = ma5Var2;
                                c18Var.x2 = true;
                                c18Var.W0();
                                c18Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new y08(this, (byte) 1));
        }
    }

    public final void X0() {
        y08 y08Var = this.n2;
        nm.r(y08Var);
        int i = this.l2;
        if (i <= 0) {
            return;
        }
        nm.i3(y08Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void Y0(Runnable runnable, d8f d8fVar, d8f d8fVar2) {
        this.q2 = runnable;
        this.r2 = d8fVar;
        this.t2 = d8fVar2;
    }

    public final void Z0(String str) {
        this.b2.i(str, false, true);
    }

    public final void a1(ma5 ma5Var) {
        this.c2 = ma5Var;
        Runnable runnable = this.d2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = nm.M(140.0f);
        TextView textView = this.Z1;
        spannableStringBuilder.setSpan(new th6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.e2 = 0L;
        this.d2 = this.U1.m(ma5Var, new iz4(this, (byte) 24));
    }

    public final void b1(CharSequence charSequence) {
        int i;
        kd6 kd6Var = this.Y1;
        kd6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        kd6Var.setVisibility(i);
    }

    public final void c1(CharSequence charSequence, String str) {
        int i;
        this.V1.setText(str);
        setTitle(str);
        kd6 kd6Var = this.W1;
        kd6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        kd6Var.setVisibility(i);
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
        nm.r(this.k2);
        nm.r(this.n2);
        Runnable runnable2 = this.d2;
        if (runnable2 != null) {
            runnable2.run();
            this.d2 = null;
        }
        super.dismiss();
    }

    @Override
    public final u41 i() {
        return new u41(this.v2, this.K0);
    }
}
