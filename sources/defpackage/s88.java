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
public final class s88 extends f01 {
    public static final int y2 = 0;
    public final c U1;
    public final TextView V1;
    public final pj6 W1;
    public final wmd X1;
    public final pj6 Y1;
    public final TextView Z1;
    public final z71 a2;
    public final z71 b2;
    public pe5 c2;
    public Runnable d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final o88 k2;
    public int l2;
    public w07 m2;
    public final o88 n2;
    public int o2;
    public uud p2;
    public Runnable q2;
    public qhe r2;
    public Runnable s2;
    public qhe t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public qhe w2;
    public boolean x2;

    public s88(Context context, int i, TL_stars.StarGift starGift, krd krdVar) {
        super(context, krdVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.k2 = new o88(this, (byte) 0);
        this.n2 = new o88(this, (byte) 2);
        this.o2 = 2131749476;
        this.a = i;
        this.U1 = c.F(i);
        D();
        this.R1.setLayoutParams(new bp9(-1, -2));
        this.t1 = 0.1f;
        float f = this.v0 / an.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1.addView(frameLayout, tzg.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232111);
        qsd.s(imageView, ord.g6, krdVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(ord.d0(ord.u0(ord.c6, krdVar), 1, -1));
        imageView.setContentDescription(qo6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final s88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s88 s88Var = this.b;
                switch (b) {
                    case 0:
                        s88Var.dismiss();
                        return;
                    case 1:
                        if (!s88Var.f2) {
                            s88Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!s88Var.f2 && !s88Var.j2 && s88Var.c2 != null) {
                            if (s88Var.d2 != null) {
                                s88Var.j2 = true;
                                s88Var.b2.setLoading(true);
                                an.i3(s88Var.k2, 5000L);
                                return;
                            }
                            s88Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, tzg.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            r85 r85Var = new r85(i, krdVar, context);
            if (sgb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            r85Var.h(starGift, false, false, false, z, false);
            r85Var.setImageSize(an.M(90.0f));
            r85Var.N.setVisibility(8);
            frameLayout.addView(r85Var, tzg.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = ord.A6;
        TextView b = c9h.b(context, 20.0f, i4, r12, r13);
        this.V1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.R1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, tzg.t(-1, -2, 17, 32, i3, 32, 0));
        pj6 pj6Var = new pj6(context, krdVar);
        this.W1 = pj6Var;
        pj6Var.setTextSize(r12, 15.0f);
        pj6Var.setGravity(17);
        qsd.X(pj6Var, i4, krdVar);
        qsd.G(pj6Var, ord.D6, krdVar);
        this.R1.addView(pj6Var, tzg.t(-1, -2, 17, 32, 8, 32, 0));
        wmd wmdVar = new wmd(context, krdVar);
        this.X1 = wmdVar;
        wmdVar.n = 0.4f;
        wmdVar.requestLayout();
        float f2 = f + 14.0f;
        this.R1.addView(wmdVar, tzg.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        pj6 pj6Var2 = new pj6(context, krdVar);
        this.Y1 = pj6Var2;
        pj6Var2.setTextSize(r12, 15.0f);
        pj6Var2.setGravity(17);
        qsd.X(pj6Var2, i4, krdVar);
        pj6Var2.setVisibility(i2);
        this.R1.addView(pj6Var2, tzg.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = c9h.b(context, 14.0f, ord.s6, false, r13);
        this.Z1 = b2;
        b2.setGravity(17);
        this.R1.addView(b2, tzg.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        qsd.h(ord.b5, krdVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        z71 z71Var = new z71(krdVar, context, false);
        this.a2 = z71Var;
        z71Var.f();
        z71Var.setBackground(ord.Z(an.M(24.0f), ord.q1(0.07f, ord.u0(i4, krdVar))));
        z71Var.setTextColorKey(i4);
        z71Var.i(qo6.M0(2131752532, r13), false, r12);
        z71Var.setOnClickListener(new View.OnClickListener(this) {
            public final s88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                s88 s88Var = this.b;
                switch (b3) {
                    case 0:
                        s88Var.dismiss();
                        return;
                    case 1:
                        if (!s88Var.f2) {
                            s88Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!s88Var.f2 && !s88Var.j2 && s88Var.c2 != null) {
                            if (s88Var.d2 != null) {
                                s88Var.j2 = true;
                                s88Var.b2.setLoading(true);
                                an.i3(s88Var.k2, 5000L);
                                return;
                            }
                            s88Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(z71Var, tzg.m(1.0f, 0, 48, 0, 6, 0));
        z71 z71Var2 = new z71(krdVar, context, r12);
        this.b2 = z71Var2;
        z71Var2.f();
        z71Var2.i(qo6.M0(2131751740, r13), false, r12);
        z71Var2.setOnClickListener(new View.OnClickListener(this) {
            public final s88 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                s88 s88Var = this.b;
                switch (b3) {
                    case 0:
                        s88Var.dismiss();
                        return;
                    case 1:
                        if (!s88Var.f2) {
                            s88Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!s88Var.f2 && !s88Var.j2 && s88Var.c2 != null) {
                            if (s88Var.d2 != null) {
                                s88Var.j2 = true;
                                s88Var.b2.setLoading(true);
                                an.i3(s88Var.k2, 5000L);
                                return;
                            }
                            s88Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(z71Var2, tzg.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, tzg.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, tzg.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(an.M(6.0f) + this.v0, 0, an.M(6.0f) + this.v0, 0);
        this.b.addView(frameLayout3, tzg.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        oo9 oo9Var = this.m1;
        oo9Var.setPadding(oo9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), an.M(72.0f) + this.m1.getPaddingBottom());
    }

    public static boolean U0(Context context, int i, krd krdVar, long j, int i2) {
        if (c.F(i).C() >= j) {
            return true;
        }
        String a0 = qo6.a0(null, null, i2, c.t(j, false));
        HashMap hashMap = u98.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        String M0 = qo6.M0(2131742508, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = a0;
        alertDialog$Builder.g(qo6.M0(2131742506, null), null);
        alertDialog$Builder.j(qo6.M0(2131742350, null), new wg(context, i, krdVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void V0() {
        if (!this.f2 && !this.h2) {
            if (this.l2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.l2) {
                dismiss();
                w07 w07Var = this.m2;
                if (w07Var != null) {
                    w07Var.run();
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
            qhe qheVar = this.w2;
            z71 z71Var = this.b2;
            if (qheVar != null && !this.x2) {
                this.f2 = true;
                z71Var.setLoading(true);
                this.w2.a(new qhe(this) {
                    public final s88 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        s88 s88Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    s88Var.f2 = false;
                                    s88Var.b2.setLoading(false);
                                    if (s88Var.t2 != null && !c.P(str)) {
                                        s88Var.t2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                s88Var.g2 = true;
                                uud uudVar = s88Var.p2;
                                if (uudVar != null) {
                                    uudVar.run();
                                    return;
                                }
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (s88Var.g2) {
                                    if (!bool.booleanValue()) {
                                        s88Var.g2 = false;
                                        s88Var.f2 = false;
                                        s88Var.b2.setLoading(false);
                                        if (s88Var.c2.m) {
                                            s88Var.h2 = true;
                                            s88Var.dismiss();
                                            qhe qheVar2 = s88Var.t2;
                                            if (qheVar2 != null) {
                                                qheVar2.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        qhe qheVar3 = s88Var.t2;
                                        if (qheVar3 != null) {
                                            qheVar3.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!s88Var.h2) {
                                        s88Var.h2 = true;
                                        s88Var.g2 = false;
                                        s88Var.f2 = false;
                                        s88Var.dismiss();
                                        Runnable runnable = s88Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!s88Var.i2) {
                                        s88Var.i2 = true;
                                        Runnable runnable2 = s88Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                                qhe qheVar4 = s88Var.r2;
                                if (qheVar4 != null) {
                                    qheVar4.a(bool);
                                    return;
                                }
                                return;
                            default:
                                pe5 pe5Var = (pe5) obj;
                                s88Var.f2 = false;
                                s88Var.b2.setLoading(false);
                                if (pe5Var != null && !s88Var.h2 && !s88Var.L) {
                                    s88Var.c2 = pe5Var;
                                    s88Var.x2 = true;
                                    s88Var.W0();
                                    s88Var.x2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            pe5 pe5Var = this.c2.f;
            c cVar = this.U1;
            if (pe5Var != null && cVar.Q()) {
                j = this.c2.f.b;
            } else {
                j = this.c2.b + this.e2;
            }
            if (cVar.C() < j) {
                Context context = getContext();
                int i = this.a;
                krd krdVar = this.K0;
                String a0 = qo6.a0(null, null, this.o2, c.t(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                String M0 = qo6.M0(2131742508, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = a0;
                alertDialog$Builder.g(qo6.M0(2131742506, null), null);
                alertDialog$Builder.j(qo6.M0(2131742350, null), new wg(context, i, krdVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.f2 = true;
            z71Var.setLoading(true);
            cVar.w0(this.c2, new qhe(this) {
                public final s88 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    s88 s88Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                s88Var.f2 = false;
                                s88Var.b2.setLoading(false);
                                if (s88Var.t2 != null && !c.P(str)) {
                                    s88Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            s88Var.g2 = true;
                            uud uudVar = s88Var.p2;
                            if (uudVar != null) {
                                uudVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (s88Var.g2) {
                                if (!bool.booleanValue()) {
                                    s88Var.g2 = false;
                                    s88Var.f2 = false;
                                    s88Var.b2.setLoading(false);
                                    if (s88Var.c2.m) {
                                        s88Var.h2 = true;
                                        s88Var.dismiss();
                                        qhe qheVar2 = s88Var.t2;
                                        if (qheVar2 != null) {
                                            qheVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    qhe qheVar3 = s88Var.t2;
                                    if (qheVar3 != null) {
                                        qheVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!s88Var.h2) {
                                    s88Var.h2 = true;
                                    s88Var.g2 = false;
                                    s88Var.f2 = false;
                                    s88Var.dismiss();
                                    Runnable runnable = s88Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!s88Var.i2) {
                                    s88Var.i2 = true;
                                    Runnable runnable2 = s88Var.s2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            qhe qheVar4 = s88Var.r2;
                            if (qheVar4 != null) {
                                qheVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            pe5 pe5Var2 = (pe5) obj;
                            s88Var.f2 = false;
                            s88Var.b2.setLoading(false);
                            if (pe5Var2 != null && !s88Var.h2 && !s88Var.L) {
                                s88Var.c2 = pe5Var2;
                                s88Var.x2 = true;
                                s88Var.W0();
                                s88Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new qhe(this) {
                public final s88 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    s88 s88Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                s88Var.f2 = false;
                                s88Var.b2.setLoading(false);
                                if (s88Var.t2 != null && !c.P(str)) {
                                    s88Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            s88Var.g2 = true;
                            uud uudVar = s88Var.p2;
                            if (uudVar != null) {
                                uudVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (s88Var.g2) {
                                if (!bool.booleanValue()) {
                                    s88Var.g2 = false;
                                    s88Var.f2 = false;
                                    s88Var.b2.setLoading(false);
                                    if (s88Var.c2.m) {
                                        s88Var.h2 = true;
                                        s88Var.dismiss();
                                        qhe qheVar2 = s88Var.t2;
                                        if (qheVar2 != null) {
                                            qheVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    qhe qheVar3 = s88Var.t2;
                                    if (qheVar3 != null) {
                                        qheVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!s88Var.h2) {
                                    s88Var.h2 = true;
                                    s88Var.g2 = false;
                                    s88Var.f2 = false;
                                    s88Var.dismiss();
                                    Runnable runnable = s88Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!s88Var.i2) {
                                    s88Var.i2 = true;
                                    Runnable runnable2 = s88Var.s2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            qhe qheVar4 = s88Var.r2;
                            if (qheVar4 != null) {
                                qheVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            pe5 pe5Var2 = (pe5) obj;
                            s88Var.f2 = false;
                            s88Var.b2.setLoading(false);
                            if (pe5Var2 != null && !s88Var.h2 && !s88Var.L) {
                                s88Var.c2 = pe5Var2;
                                s88Var.x2 = true;
                                s88Var.W0();
                                s88Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new o88(this, (byte) 1));
        }
    }

    public final void X0() {
        o88 o88Var = this.n2;
        an.r(o88Var);
        int i = this.l2;
        if (i <= 0) {
            return;
        }
        an.i3(o88Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void Y0(Runnable runnable, qhe qheVar, qhe qheVar2) {
        this.q2 = runnable;
        this.r2 = qheVar;
        this.t2 = qheVar2;
    }

    public final void Z0(String str) {
        this.b2.i(str, false, true);
    }

    public final void a1(pe5 pe5Var) {
        this.c2 = pe5Var;
        Runnable runnable = this.d2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = an.M(140.0f);
        TextView textView = this.Z1;
        spannableStringBuilder.setSpan(new zn6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.e2 = 0L;
        this.d2 = this.U1.m(pe5Var, new j35(this, (byte) 24));
    }

    public final void b1(CharSequence charSequence) {
        int i;
        pj6 pj6Var = this.Y1;
        pj6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        pj6Var.setVisibility(i);
    }

    public final void c1(CharSequence charSequence, String str) {
        int i;
        this.V1.setText(str);
        setTitle(str);
        pj6 pj6Var = this.W1;
        pj6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        pj6Var.setVisibility(i);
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
        an.r(this.k2);
        an.r(this.n2);
        Runnable runnable2 = this.d2;
        if (runnable2 != null) {
            runnable2.run();
            this.d2 = null;
        }
        super.dismiss();
    }

    @Override
    public final x51 j() {
        return new x51(this.v2, this.K0);
    }
}
