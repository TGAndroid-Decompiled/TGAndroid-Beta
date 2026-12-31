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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class ly7 extends uy0 {
    public static final int y2 = 0;
    public final c U1;
    public final TextView V1;
    public final aa6 W1;
    public final mqe X1;
    public final aa6 Y1;
    public final TextView Z1;
    public final k61 a2;
    public final k61 b2;
    public t75 c2;
    public Runnable d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final hy7 k2;
    public int l2;
    public uj6 m2;
    public final hy7 n2;
    public int o2;
    public i0f p2;
    public Runnable q2;
    public yjf r2;
    public Runnable s2;
    public yjf t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public yjf w2;
    public boolean x2;

    public ly7(Context context, int i, fwc fwcVar, wue wueVar) {
        super(context, wueVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.k2 = new hy7(this, (byte) 0);
        this.n2 = new hy7(this, (byte) 2);
        this.o2 = 2131749476;
        this.a = i;
        this.U1 = c.F(i);
        D();
        this.R1.setLayoutParams(new dc9(-1, -2));
        this.t1 = 0.1f;
        float f = this.v0 / pm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1.addView(frameLayout, g2i.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232111);
        bwe.s(imageView, ave.g6, wueVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(ave.d0(ave.u0(ave.c6, wueVar), 1, -1));
        imageView.setContentDescription(rf6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ly7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ly7 ly7Var = this.b;
                switch (b) {
                    case 0:
                        ly7Var.dismiss();
                        return;
                    case 1:
                        if (!ly7Var.f2) {
                            ly7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!ly7Var.f2 && !ly7Var.j2 && ly7Var.c2 != null) {
                            if (ly7Var.d2 != null) {
                                ly7Var.j2 = true;
                                ly7Var.b2.setLoading(true);
                                pm.i3(ly7Var.k2, 5000L);
                                return;
                            }
                            ly7Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, g2i.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (fwcVar != null) {
            w00 w00Var = new w00(context, i, wueVar, (byte) 2);
            if (l0b.i(fwcVar.attributes, twc.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            w00Var.h(fwcVar, false, false, false, z, false);
            w00Var.setImageSize(pm.M(90.0f));
            w00Var.N.setVisibility(8);
            frameLayout.addView(w00Var, g2i.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = ave.A6;
        TextView b = nci.b(context, 20.0f, i4, r12, r13);
        this.V1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.R1;
        if (fwcVar == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, g2i.t(-1, -2, 17, 32, i3, 32, 0));
        aa6 aa6Var = new aa6(context, wueVar);
        this.W1 = aa6Var;
        aa6Var.setTextSize(r12, 15.0f);
        aa6Var.setGravity(17);
        bwe.X(aa6Var, i4, wueVar);
        bwe.G(aa6Var, ave.D6, wueVar);
        this.R1.addView(aa6Var, g2i.t(-1, -2, 17, 32, 8, 32, 0));
        mqe mqeVar = new mqe(context, wueVar);
        this.X1 = mqeVar;
        mqeVar.n = 0.4f;
        mqeVar.requestLayout();
        float f2 = f + 14.0f;
        this.R1.addView(mqeVar, g2i.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        aa6 aa6Var2 = new aa6(context, wueVar);
        this.Y1 = aa6Var2;
        aa6Var2.setTextSize(r12, 15.0f);
        aa6Var2.setGravity(17);
        bwe.X(aa6Var2, i4, wueVar);
        aa6Var2.setVisibility(i2);
        this.R1.addView(aa6Var2, g2i.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = nci.b(context, 14.0f, ave.s6, false, r13);
        this.Z1 = b2;
        b2.setGravity(17);
        this.R1.addView(b2, g2i.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        bwe.h(ave.b5, wueVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        k61 k61Var = new k61(wueVar, context, false);
        this.a2 = k61Var;
        k61Var.f();
        k61Var.setBackground(ave.Z(pm.M(24.0f), ave.q1(0.07f, ave.u0(i4, wueVar))));
        k61Var.setTextColorKey(i4);
        k61Var.i(rf6.M0(2131752532, r13), false, r12);
        k61Var.setOnClickListener(new View.OnClickListener(this) {
            public final ly7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                ly7 ly7Var = this.b;
                switch (b3) {
                    case 0:
                        ly7Var.dismiss();
                        return;
                    case 1:
                        if (!ly7Var.f2) {
                            ly7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!ly7Var.f2 && !ly7Var.j2 && ly7Var.c2 != null) {
                            if (ly7Var.d2 != null) {
                                ly7Var.j2 = true;
                                ly7Var.b2.setLoading(true);
                                pm.i3(ly7Var.k2, 5000L);
                                return;
                            }
                            ly7Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(k61Var, g2i.m(1.0f, 0, 48, 0, 6, 0));
        k61 k61Var2 = new k61(wueVar, context, r12);
        this.b2 = k61Var2;
        k61Var2.f();
        k61Var2.i(rf6.M0(2131751740, r13), false, r12);
        k61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ly7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                ly7 ly7Var = this.b;
                switch (b3) {
                    case 0:
                        ly7Var.dismiss();
                        return;
                    case 1:
                        if (!ly7Var.f2) {
                            ly7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!ly7Var.f2 && !ly7Var.j2 && ly7Var.c2 != null) {
                            if (ly7Var.d2 != null) {
                                ly7Var.j2 = true;
                                ly7Var.b2.setLoading(true);
                                pm.i3(ly7Var.k2, 5000L);
                                return;
                            }
                            ly7Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(k61Var2, g2i.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, g2i.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, g2i.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(pm.M(6.0f) + this.v0, 0, pm.M(6.0f) + this.v0, 0);
        this.b.addView(frameLayout3, g2i.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        rb9 rb9Var = this.m1;
        rb9Var.setPadding(rb9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), pm.M(72.0f) + this.m1.getPaddingBottom());
    }

    public static boolean U0(Context context, int i, wue wueVar, long j, int i2) {
        if (c.F(i).C() >= j) {
            return true;
        }
        String a0 = rf6.a0(null, null, i2, c.t(j, false));
        HashMap hashMap = mz7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        String M0 = rf6.M0(2131742471, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = a0;
        alertDialog$Builder.g(rf6.M0(2131742469, null), null);
        alertDialog$Builder.j(rf6.M0(2131742313, null), new ug(context, i, wueVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void V0() {
        if (!this.f2 && !this.h2) {
            if (this.l2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.l2) {
                dismiss();
                uj6 uj6Var = this.m2;
                if (uj6Var != null) {
                    uj6Var.run();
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
            yjf yjfVar = this.w2;
            k61 k61Var = this.b2;
            if (yjfVar != null && !this.x2) {
                this.f2 = true;
                k61Var.setLoading(true);
                this.w2.a(new yjf(this) {
                    public final ly7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        ly7 ly7Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    ly7Var.f2 = false;
                                    ly7Var.b2.setLoading(false);
                                    if (ly7Var.t2 != null && !c.P(str)) {
                                        ly7Var.t2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                ly7Var.g2 = true;
                                i0f i0fVar = ly7Var.p2;
                                if (i0fVar != null) {
                                    i0fVar.run();
                                    return;
                                }
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (ly7Var.g2) {
                                    if (!bool.booleanValue()) {
                                        ly7Var.g2 = false;
                                        ly7Var.f2 = false;
                                        ly7Var.b2.setLoading(false);
                                        if (ly7Var.c2.m) {
                                            ly7Var.h2 = true;
                                            ly7Var.dismiss();
                                            yjf yjfVar2 = ly7Var.t2;
                                            if (yjfVar2 != null) {
                                                yjfVar2.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        yjf yjfVar3 = ly7Var.t2;
                                        if (yjfVar3 != null) {
                                            yjfVar3.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!ly7Var.h2) {
                                        ly7Var.h2 = true;
                                        ly7Var.g2 = false;
                                        ly7Var.f2 = false;
                                        ly7Var.dismiss();
                                        Runnable runnable = ly7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!ly7Var.i2) {
                                        ly7Var.i2 = true;
                                        Runnable runnable2 = ly7Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                                yjf yjfVar4 = ly7Var.r2;
                                if (yjfVar4 != null) {
                                    yjfVar4.a(bool);
                                    return;
                                }
                                return;
                            default:
                                t75 t75Var = (t75) obj;
                                ly7Var.f2 = false;
                                ly7Var.b2.setLoading(false);
                                if (t75Var != null && !ly7Var.h2 && !ly7Var.L) {
                                    ly7Var.c2 = t75Var;
                                    ly7Var.x2 = true;
                                    ly7Var.W0();
                                    ly7Var.x2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            t75 t75Var = this.c2.f;
            c cVar = this.U1;
            if (t75Var != null && cVar.Q()) {
                j = this.c2.f.b;
            } else {
                j = this.c2.b + this.e2;
            }
            if (cVar.C() < j) {
                Context context = getContext();
                int i = this.a;
                wue wueVar = this.K0;
                String a0 = rf6.a0(null, null, this.o2, c.t(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                String M0 = rf6.M0(2131742471, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = a0;
                alertDialog$Builder.g(rf6.M0(2131742469, null), null);
                alertDialog$Builder.j(rf6.M0(2131742313, null), new ug(context, i, wueVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.f2 = true;
            k61Var.setLoading(true);
            cVar.w0(this.c2, new yjf(this) {
                public final ly7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ly7 ly7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                ly7Var.f2 = false;
                                ly7Var.b2.setLoading(false);
                                if (ly7Var.t2 != null && !c.P(str)) {
                                    ly7Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            ly7Var.g2 = true;
                            i0f i0fVar = ly7Var.p2;
                            if (i0fVar != null) {
                                i0fVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (ly7Var.g2) {
                                if (!bool.booleanValue()) {
                                    ly7Var.g2 = false;
                                    ly7Var.f2 = false;
                                    ly7Var.b2.setLoading(false);
                                    if (ly7Var.c2.m) {
                                        ly7Var.h2 = true;
                                        ly7Var.dismiss();
                                        yjf yjfVar2 = ly7Var.t2;
                                        if (yjfVar2 != null) {
                                            yjfVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    yjf yjfVar3 = ly7Var.t2;
                                    if (yjfVar3 != null) {
                                        yjfVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!ly7Var.h2) {
                                    ly7Var.h2 = true;
                                    ly7Var.g2 = false;
                                    ly7Var.f2 = false;
                                    ly7Var.dismiss();
                                    Runnable runnable = ly7Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!ly7Var.i2) {
                                    ly7Var.i2 = true;
                                    Runnable runnable2 = ly7Var.s2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            yjf yjfVar4 = ly7Var.r2;
                            if (yjfVar4 != null) {
                                yjfVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            t75 t75Var2 = (t75) obj;
                            ly7Var.f2 = false;
                            ly7Var.b2.setLoading(false);
                            if (t75Var2 != null && !ly7Var.h2 && !ly7Var.L) {
                                ly7Var.c2 = t75Var2;
                                ly7Var.x2 = true;
                                ly7Var.W0();
                                ly7Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new yjf(this) {
                public final ly7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ly7 ly7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                ly7Var.f2 = false;
                                ly7Var.b2.setLoading(false);
                                if (ly7Var.t2 != null && !c.P(str)) {
                                    ly7Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            ly7Var.g2 = true;
                            i0f i0fVar = ly7Var.p2;
                            if (i0fVar != null) {
                                i0fVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (ly7Var.g2) {
                                if (!bool.booleanValue()) {
                                    ly7Var.g2 = false;
                                    ly7Var.f2 = false;
                                    ly7Var.b2.setLoading(false);
                                    if (ly7Var.c2.m) {
                                        ly7Var.h2 = true;
                                        ly7Var.dismiss();
                                        yjf yjfVar2 = ly7Var.t2;
                                        if (yjfVar2 != null) {
                                            yjfVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    yjf yjfVar3 = ly7Var.t2;
                                    if (yjfVar3 != null) {
                                        yjfVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!ly7Var.h2) {
                                    ly7Var.h2 = true;
                                    ly7Var.g2 = false;
                                    ly7Var.f2 = false;
                                    ly7Var.dismiss();
                                    Runnable runnable = ly7Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!ly7Var.i2) {
                                    ly7Var.i2 = true;
                                    Runnable runnable2 = ly7Var.s2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            yjf yjfVar4 = ly7Var.r2;
                            if (yjfVar4 != null) {
                                yjfVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            t75 t75Var2 = (t75) obj;
                            ly7Var.f2 = false;
                            ly7Var.b2.setLoading(false);
                            if (t75Var2 != null && !ly7Var.h2 && !ly7Var.L) {
                                ly7Var.c2 = t75Var2;
                                ly7Var.x2 = true;
                                ly7Var.W0();
                                ly7Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new hy7(this, (byte) 1));
        }
    }

    public final void X0() {
        hy7 hy7Var = this.n2;
        pm.r(hy7Var);
        int i = this.l2;
        if (i <= 0) {
            return;
        }
        pm.i3(hy7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void Y0(Runnable runnable, yjf yjfVar, yjf yjfVar2) {
        this.q2 = runnable;
        this.r2 = yjfVar;
        this.t2 = yjfVar2;
    }

    public final void Z0(String str) {
        this.b2.i(str, false, true);
    }

    public final void a1(t75 t75Var) {
        this.c2 = t75Var;
        Runnable runnable = this.d2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = pm.M(140.0f);
        TextView textView = this.Z1;
        spannableStringBuilder.setSpan(new je6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.e2 = 0L;
        this.d2 = this.U1.m(t75Var, new tw4(this, (byte) 24));
    }

    public final void b1(CharSequence charSequence) {
        int i;
        aa6 aa6Var = this.Y1;
        aa6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        aa6Var.setVisibility(i);
    }

    public final void c1(CharSequence charSequence, String str) {
        int i;
        this.V1.setText(str);
        setTitle(str);
        aa6 aa6Var = this.W1;
        aa6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        aa6Var.setVisibility(i);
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
        pm.r(this.k2);
        pm.r(this.n2);
        Runnable runnable2 = this.d2;
        if (runnable2 != null) {
            runnable2.run();
            this.d2 = null;
        }
        super.dismiss();
    }

    @Override
    public final j41 j() {
        return new j41(this.v2, this.K0);
    }
}
