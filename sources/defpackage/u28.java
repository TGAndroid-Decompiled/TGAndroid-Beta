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
public final class u28 extends fz0 {
    public static final int y2 = 0;
    public final c U1;
    public final TextView V1;
    public final od6 W1;
    public final jhe X1;
    public final od6 Y1;
    public final TextView Z1;
    public final w61 a2;
    public final w61 b2;
    public na5 c2;
    public Runnable d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final p28 k2;
    public int l2;
    public ln6 m2;
    public final p28 n2;
    public int o2;
    public mre p2;
    public Runnable q2;
    public ubf r2;
    public Runnable s2;
    public ubf t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public ubf w2;
    public boolean x2;

    public u28(Context context, int i, TL_stars.StarGift starGift, ule uleVar) {
        super(context, uleVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.k2 = new p28(this, (byte) 0);
        this.n2 = new p28(this, (byte) 2);
        this.o2 = 2131749476;
        this.a = i;
        this.U1 = c.F(i);
        D();
        this.R1.setLayoutParams(new oh9(-1, -2));
        this.t1 = 0.1f;
        float f = this.v0 / nm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1.addView(frameLayout, euh.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232111);
        ane.s(imageView, yle.g6, uleVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(yle.d0(yle.u0(yle.c6, uleVar), 1, -1));
        imageView.setContentDescription(fj6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final u28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u28 u28Var = this.b;
                switch (b) {
                    case 0:
                        u28Var.dismiss();
                        return;
                    case 1:
                        if (!u28Var.f2) {
                            u28Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!u28Var.f2 && !u28Var.j2 && u28Var.c2 != null) {
                            if (u28Var.d2 != null) {
                                u28Var.j2 = true;
                                u28Var.b2.setLoading(true);
                                nm.i3(u28Var.k2, 5000L);
                                return;
                            }
                            u28Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, euh.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            q45 q45Var = new q45(i, uleVar, context);
            if (h7b.i(starGift.attributes, jsc.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            q45Var.h(starGift, false, false, false, z, false);
            q45Var.setImageSize(nm.M(90.0f));
            q45Var.N.setVisibility(8);
            frameLayout.addView(q45Var, euh.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = yle.A6;
        TextView b = s3i.b(context, 20.0f, i4, r12, r13);
        this.V1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.R1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, euh.t(-1, -2, 17, 32, i3, 32, 0));
        od6 od6Var = new od6(context, uleVar);
        this.W1 = od6Var;
        od6Var.setTextSize(r12, 15.0f);
        od6Var.setGravity(17);
        ane.X(od6Var, i4, uleVar);
        ane.G(od6Var, yle.D6, uleVar);
        this.R1.addView(od6Var, euh.t(-1, -2, 17, 32, 8, 32, 0));
        jhe jheVar = new jhe(context, uleVar);
        this.X1 = jheVar;
        jheVar.n = 0.4f;
        jheVar.requestLayout();
        float f2 = f + 14.0f;
        this.R1.addView(jheVar, euh.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        od6 od6Var2 = new od6(context, uleVar);
        this.Y1 = od6Var2;
        od6Var2.setTextSize(r12, 15.0f);
        od6Var2.setGravity(17);
        ane.X(od6Var2, i4, uleVar);
        od6Var2.setVisibility(i2);
        this.R1.addView(od6Var2, euh.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = s3i.b(context, 14.0f, yle.s6, false, r13);
        this.Z1 = b2;
        b2.setGravity(17);
        this.R1.addView(b2, euh.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ane.h(yle.b5, uleVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        w61 w61Var = new w61(uleVar, context, false);
        this.a2 = w61Var;
        w61Var.f();
        w61Var.setBackground(yle.Z(nm.M(24.0f), yle.q1(0.07f, yle.u0(i4, uleVar))));
        w61Var.setTextColorKey(i4);
        w61Var.i(fj6.M0(2131752532, r13), false, r12);
        w61Var.setOnClickListener(new View.OnClickListener(this) {
            public final u28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                u28 u28Var = this.b;
                switch (b3) {
                    case 0:
                        u28Var.dismiss();
                        return;
                    case 1:
                        if (!u28Var.f2) {
                            u28Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!u28Var.f2 && !u28Var.j2 && u28Var.c2 != null) {
                            if (u28Var.d2 != null) {
                                u28Var.j2 = true;
                                u28Var.b2.setLoading(true);
                                nm.i3(u28Var.k2, 5000L);
                                return;
                            }
                            u28Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(w61Var, euh.m(1.0f, 0, 48, 0, 6, 0));
        w61 w61Var2 = new w61(uleVar, context, r12);
        this.b2 = w61Var2;
        w61Var2.f();
        w61Var2.i(fj6.M0(2131751740, r13), false, r12);
        w61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final u28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                u28 u28Var = this.b;
                switch (b3) {
                    case 0:
                        u28Var.dismiss();
                        return;
                    case 1:
                        if (!u28Var.f2) {
                            u28Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!u28Var.f2 && !u28Var.j2 && u28Var.c2 != null) {
                            if (u28Var.d2 != null) {
                                u28Var.j2 = true;
                                u28Var.b2.setLoading(true);
                                nm.i3(u28Var.k2, 5000L);
                                return;
                            }
                            u28Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(w61Var2, euh.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, euh.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, euh.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(nm.M(6.0f) + this.v0, 0, nm.M(6.0f) + this.v0, 0);
        this.b.addView(frameLayout3, euh.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        ch9 ch9Var = this.m1;
        ch9Var.setPadding(ch9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), nm.M(72.0f) + this.m1.getPaddingBottom());
    }

    public static boolean U0(Context context, int i, ule uleVar, long j, int i2) {
        if (c.F(i).C() >= j) {
            return true;
        }
        String a0 = fj6.a0(null, null, i2, c.t(j, false));
        HashMap hashMap = v38.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        String M0 = fj6.M0(2131742473, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = a0;
        alertDialog$Builder.g(fj6.M0(2131742471, null), null);
        alertDialog$Builder.j(fj6.M0(2131742315, null), new tg(context, i, uleVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void V0() {
        if (!this.f2 && !this.h2) {
            if (this.l2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.l2) {
                dismiss();
                ln6 ln6Var = this.m2;
                if (ln6Var != null) {
                    ln6Var.run();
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
            ubf ubfVar = this.w2;
            w61 w61Var = this.b2;
            if (ubfVar != null && !this.x2) {
                this.f2 = true;
                w61Var.setLoading(true);
                this.w2.a(new ubf(this) {
                    public final u28 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        u28 u28Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    u28Var.f2 = false;
                                    u28Var.b2.setLoading(false);
                                    if (u28Var.t2 != null && !c.P(str)) {
                                        u28Var.t2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                u28Var.g2 = true;
                                mre mreVar = u28Var.p2;
                                if (mreVar != null) {
                                    mreVar.run();
                                    return;
                                }
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (u28Var.g2) {
                                    if (!bool.booleanValue()) {
                                        u28Var.g2 = false;
                                        u28Var.f2 = false;
                                        u28Var.b2.setLoading(false);
                                        if (u28Var.c2.m) {
                                            u28Var.h2 = true;
                                            u28Var.dismiss();
                                            ubf ubfVar2 = u28Var.t2;
                                            if (ubfVar2 != null) {
                                                ubfVar2.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        ubf ubfVar3 = u28Var.t2;
                                        if (ubfVar3 != null) {
                                            ubfVar3.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!u28Var.h2) {
                                        u28Var.h2 = true;
                                        u28Var.g2 = false;
                                        u28Var.f2 = false;
                                        u28Var.dismiss();
                                        Runnable runnable = u28Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!u28Var.i2) {
                                        u28Var.i2 = true;
                                        Runnable runnable2 = u28Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                                ubf ubfVar4 = u28Var.r2;
                                if (ubfVar4 != null) {
                                    ubfVar4.a(bool);
                                    return;
                                }
                                return;
                            default:
                                na5 na5Var = (na5) obj;
                                u28Var.f2 = false;
                                u28Var.b2.setLoading(false);
                                if (na5Var != null && !u28Var.h2 && !u28Var.L) {
                                    u28Var.c2 = na5Var;
                                    u28Var.x2 = true;
                                    u28Var.W0();
                                    u28Var.x2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            na5 na5Var = this.c2.f;
            c cVar = this.U1;
            if (na5Var != null && cVar.Q()) {
                j = this.c2.f.b;
            } else {
                j = this.c2.b + this.e2;
            }
            if (cVar.C() < j) {
                Context context = getContext();
                int i = this.a;
                ule uleVar = this.K0;
                String a0 = fj6.a0(null, null, this.o2, c.t(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                String M0 = fj6.M0(2131742473, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = a0;
                alertDialog$Builder.g(fj6.M0(2131742471, null), null);
                alertDialog$Builder.j(fj6.M0(2131742315, null), new tg(context, i, uleVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.f2 = true;
            w61Var.setLoading(true);
            cVar.w0(this.c2, new ubf(this) {
                public final u28 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    u28 u28Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                u28Var.f2 = false;
                                u28Var.b2.setLoading(false);
                                if (u28Var.t2 != null && !c.P(str)) {
                                    u28Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            u28Var.g2 = true;
                            mre mreVar = u28Var.p2;
                            if (mreVar != null) {
                                mreVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (u28Var.g2) {
                                if (!bool.booleanValue()) {
                                    u28Var.g2 = false;
                                    u28Var.f2 = false;
                                    u28Var.b2.setLoading(false);
                                    if (u28Var.c2.m) {
                                        u28Var.h2 = true;
                                        u28Var.dismiss();
                                        ubf ubfVar2 = u28Var.t2;
                                        if (ubfVar2 != null) {
                                            ubfVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    ubf ubfVar3 = u28Var.t2;
                                    if (ubfVar3 != null) {
                                        ubfVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!u28Var.h2) {
                                    u28Var.h2 = true;
                                    u28Var.g2 = false;
                                    u28Var.f2 = false;
                                    u28Var.dismiss();
                                    Runnable runnable = u28Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!u28Var.i2) {
                                    u28Var.i2 = true;
                                    Runnable runnable2 = u28Var.s2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            ubf ubfVar4 = u28Var.r2;
                            if (ubfVar4 != null) {
                                ubfVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            na5 na5Var2 = (na5) obj;
                            u28Var.f2 = false;
                            u28Var.b2.setLoading(false);
                            if (na5Var2 != null && !u28Var.h2 && !u28Var.L) {
                                u28Var.c2 = na5Var2;
                                u28Var.x2 = true;
                                u28Var.W0();
                                u28Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new ubf(this) {
                public final u28 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    u28 u28Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                u28Var.f2 = false;
                                u28Var.b2.setLoading(false);
                                if (u28Var.t2 != null && !c.P(str)) {
                                    u28Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            u28Var.g2 = true;
                            mre mreVar = u28Var.p2;
                            if (mreVar != null) {
                                mreVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (u28Var.g2) {
                                if (!bool.booleanValue()) {
                                    u28Var.g2 = false;
                                    u28Var.f2 = false;
                                    u28Var.b2.setLoading(false);
                                    if (u28Var.c2.m) {
                                        u28Var.h2 = true;
                                        u28Var.dismiss();
                                        ubf ubfVar2 = u28Var.t2;
                                        if (ubfVar2 != null) {
                                            ubfVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    ubf ubfVar3 = u28Var.t2;
                                    if (ubfVar3 != null) {
                                        ubfVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!u28Var.h2) {
                                    u28Var.h2 = true;
                                    u28Var.g2 = false;
                                    u28Var.f2 = false;
                                    u28Var.dismiss();
                                    Runnable runnable = u28Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!u28Var.i2) {
                                    u28Var.i2 = true;
                                    Runnable runnable2 = u28Var.s2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            ubf ubfVar4 = u28Var.r2;
                            if (ubfVar4 != null) {
                                ubfVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            na5 na5Var2 = (na5) obj;
                            u28Var.f2 = false;
                            u28Var.b2.setLoading(false);
                            if (na5Var2 != null && !u28Var.h2 && !u28Var.L) {
                                u28Var.c2 = na5Var2;
                                u28Var.x2 = true;
                                u28Var.W0();
                                u28Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new p28(this, (byte) 1));
        }
    }

    public final void X0() {
        p28 p28Var = this.n2;
        nm.r(p28Var);
        int i = this.l2;
        if (i <= 0) {
            return;
        }
        nm.i3(p28Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void Y0(Runnable runnable, ubf ubfVar, ubf ubfVar2) {
        this.q2 = runnable;
        this.r2 = ubfVar;
        this.t2 = ubfVar2;
    }

    public final void Z0(String str) {
        this.b2.i(str, false, true);
    }

    public final void a1(na5 na5Var) {
        this.c2 = na5Var;
        Runnable runnable = this.d2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = nm.M(140.0f);
        TextView textView = this.Z1;
        spannableStringBuilder.setSpan(new xh6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.e2 = 0L;
        this.d2 = this.U1.m(na5Var, new jz4(this, (byte) 24));
    }

    public final void b1(CharSequence charSequence) {
        int i;
        od6 od6Var = this.Y1;
        od6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        od6Var.setVisibility(i);
    }

    public final void c1(CharSequence charSequence, String str) {
        int i;
        this.V1.setText(str);
        setTitle(str);
        od6 od6Var = this.W1;
        od6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        od6Var.setVisibility(i);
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
    public final v41 i() {
        return new v41(this.v2, this.K0);
    }
}
