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
public final class k28 extends uy0 {
    public static final int v2 = 0;
    public final c R1;
    public final TextView S1;
    public final ud6 T1;
    public final vvb U1;
    public final ud6 V1;
    public final TextView W1;
    public final l61 X1;
    public final l61 Y1;
    public h95 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final g28 h2;
    public int i2;
    public ft6 j2;
    public final g28 k2;
    public int l2;
    public h6c m2;
    public Runnable n2;
    public cqc o2;
    public Runnable p2;
    public cqc q2;
    public final ImageView r2;
    public final FrameLayout s2;
    public cqc t2;
    public boolean u2;

    public k28(Context context, int i, TL_stars.StarGift starGift, k0c k0cVar) {
        super(context, k0cVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.h2 = new g28(this, (byte) 0);
        this.k2 = new g28(this, (byte) 2);
        this.l2 = 2131749506;
        this.a = i;
        this.R1 = c.F(i);
        F();
        this.O1.setLayoutParams(new oi9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / bm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, o6f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.r2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232110);
        r1c.s(imageView, p0c.g6, k0cVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(p0c.d0(p0c.u0(p0c.c6, k0cVar), 1, -1));
        imageView.setContentDescription(wi6.M0(2131751997, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final k28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k28 k28Var = this.b;
                switch (b) {
                    case 0:
                        k28Var.dismiss();
                        return;
                    case 1:
                        if (!k28Var.c2) {
                            k28Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!k28Var.c2 && !k28Var.g2 && k28Var.Z1 != null) {
                            if (k28Var.a2 != null) {
                                k28Var.g2 = true;
                                k28Var.Y1.setLoading(true);
                                bm.h3(k28Var.h2, 5000L);
                                return;
                            }
                            k28Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, o6f.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            u35 u35Var = new u35(i, k0cVar, context);
            if (a9b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            u35Var.h(starGift, false, false, false, z, false);
            u35Var.setImageSize(bm.M(90.0f));
            u35Var.K.setVisibility(8);
            frameLayout.addView(u35Var, o6f.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = p0c.A6;
        TextView b = tef.b(context, 20.0f, i4, r12, r13);
        this.S1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.O1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, o6f.t(-1, -2, 17, 32, i3, 32, 0));
        ud6 ud6Var = new ud6(context, k0cVar);
        this.T1 = ud6Var;
        ud6Var.setTextSize(r12, 15.0f);
        ud6Var.setGravity(17);
        r1c.X(ud6Var, i4, k0cVar);
        r1c.G(ud6Var, p0c.D6, k0cVar);
        this.O1.addView(ud6Var, o6f.t(-1, -2, 17, 32, 8, 32, 0));
        vvb vvbVar = new vvb(context, k0cVar);
        this.U1 = vvbVar;
        float f2 = f + 14.0f;
        this.O1.addView(vvbVar, o6f.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        ud6 ud6Var2 = new ud6(context, k0cVar);
        this.V1 = ud6Var2;
        ud6Var2.setTextSize(r12, 15.0f);
        ud6Var2.setGravity(17);
        r1c.X(ud6Var2, i4, k0cVar);
        ud6Var2.setVisibility(i2);
        this.O1.addView(ud6Var2, o6f.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = tef.b(context, 14.0f, p0c.s6, false, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, o6f.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        r1c.h(p0c.b5, k0cVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        l61 l61Var = new l61(k0cVar, context, false);
        this.X1 = l61Var;
        l61Var.f();
        l61Var.setBackground(p0c.Z(bm.M(24.0f), p0c.p1(0.07f, p0c.u0(i4, k0cVar))));
        l61Var.setTextColorKey(i4);
        l61Var.i(wi6.M0(2131752564, r13), false, r12);
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final k28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                k28 k28Var = this.b;
                switch (b3) {
                    case 0:
                        k28Var.dismiss();
                        return;
                    case 1:
                        if (!k28Var.c2) {
                            k28Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!k28Var.c2 && !k28Var.g2 && k28Var.Z1 != null) {
                            if (k28Var.a2 != null) {
                                k28Var.g2 = true;
                                k28Var.Y1.setLoading(true);
                                bm.h3(k28Var.h2, 5000L);
                                return;
                            }
                            k28Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(l61Var, o6f.m(1.0f, 0, 48, 0, 6, 0));
        l61 l61Var2 = new l61(k0cVar, context, r12);
        this.Y1 = l61Var2;
        l61Var2.f();
        l61Var2.i(wi6.M0(2131751773, r13), false, r12);
        l61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final k28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                k28 k28Var = this.b;
                switch (b3) {
                    case 0:
                        k28Var.dismiss();
                        return;
                    case 1:
                        if (!k28Var.c2) {
                            k28Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!k28Var.c2 && !k28Var.g2 && k28Var.Z1 != null) {
                            if (k28Var.a2 != null) {
                                k28Var.g2 = true;
                                k28Var.Y1.setLoading(true);
                                bm.h3(k28Var.h2, 5000L);
                                return;
                            }
                            k28Var.W0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(l61Var2, o6f.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, o6f.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, o6f.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, o6f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        bi9 bi9Var = this.j1;
        bi9Var.setPadding(bi9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean U0(Context context, int i, k0c k0cVar, long j, int i2) {
        if (c.F(i).C() >= j) {
            return true;
        }
        String a0 = wi6.a0(null, null, i2, c.t(j, false));
        HashMap hashMap = l38.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        String M0 = wi6.M0(2131742536, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = a0;
        alertDialog$Builder.g(wi6.M0(2131742534, null), null);
        alertDialog$Builder.j(wi6.M0(2131742378, null), new wf(context, i, k0cVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void V0() {
        if (!this.c2 && !this.e2) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                dismiss();
                ft6 ft6Var = this.j2;
                if (ft6Var != null) {
                    ft6Var.run();
                    return;
                }
                return;
            }
            X0();
        }
    }

    public final void W0() {
        long j;
        if (!this.c2 && this.Z1 != null) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                V0();
                return;
            }
            cqc cqcVar = this.t2;
            l61 l61Var = this.Y1;
            if (cqcVar != null && !this.u2) {
                this.c2 = true;
                l61Var.setLoading(true);
                this.t2.a(new cqc(this) {
                    public final k28 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        k28 k28Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    k28Var.c2 = false;
                                    k28Var.Y1.setLoading(false);
                                    if (k28Var.q2 != null && !c.P(str)) {
                                        k28Var.q2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                k28Var.d2 = true;
                                h6c h6cVar = k28Var.m2;
                                if (h6cVar != null) {
                                    h6cVar.run();
                                    return;
                                }
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (k28Var.d2) {
                                    if (!bool.booleanValue()) {
                                        k28Var.d2 = false;
                                        k28Var.c2 = false;
                                        k28Var.Y1.setLoading(false);
                                        if (k28Var.Z1.m) {
                                            k28Var.e2 = true;
                                            k28Var.dismiss();
                                            cqc cqcVar2 = k28Var.q2;
                                            if (cqcVar2 != null) {
                                                cqcVar2.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        cqc cqcVar3 = k28Var.q2;
                                        if (cqcVar3 != null) {
                                            cqcVar3.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!k28Var.e2) {
                                        k28Var.e2 = true;
                                        k28Var.d2 = false;
                                        k28Var.c2 = false;
                                        k28Var.dismiss();
                                        Runnable runnable = k28Var.n2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!k28Var.f2) {
                                        k28Var.f2 = true;
                                        Runnable runnable2 = k28Var.p2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                                cqc cqcVar4 = k28Var.o2;
                                if (cqcVar4 != null) {
                                    cqcVar4.a(bool);
                                    return;
                                }
                                return;
                            default:
                                h95 h95Var = (h95) obj;
                                k28Var.c2 = false;
                                k28Var.Y1.setLoading(false);
                                if (h95Var != null && !k28Var.e2 && !k28Var.I) {
                                    k28Var.Z1 = h95Var;
                                    k28Var.u2 = true;
                                    k28Var.W0();
                                    k28Var.u2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            h95 h95Var = this.Z1.f;
            c cVar = this.R1;
            if (h95Var != null && cVar.Q()) {
                j = this.Z1.f.b;
            } else {
                j = this.Z1.b + this.b2;
            }
            if (cVar.C() < j) {
                Context context = getContext();
                int i = this.a;
                k0c k0cVar = this.H0;
                String a0 = wi6.a0(null, null, this.l2, c.t(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                String M0 = wi6.M0(2131742536, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = a0;
                alertDialog$Builder.g(wi6.M0(2131742534, null), null);
                alertDialog$Builder.j(wi6.M0(2131742378, null), new wf(context, i, k0cVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.c2 = true;
            l61Var.setLoading(true);
            cVar.w0(this.Z1, new cqc(this) {
                public final k28 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    k28 k28Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                k28Var.c2 = false;
                                k28Var.Y1.setLoading(false);
                                if (k28Var.q2 != null && !c.P(str)) {
                                    k28Var.q2.a(str);
                                    return;
                                }
                                return;
                            }
                            k28Var.d2 = true;
                            h6c h6cVar = k28Var.m2;
                            if (h6cVar != null) {
                                h6cVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (k28Var.d2) {
                                if (!bool.booleanValue()) {
                                    k28Var.d2 = false;
                                    k28Var.c2 = false;
                                    k28Var.Y1.setLoading(false);
                                    if (k28Var.Z1.m) {
                                        k28Var.e2 = true;
                                        k28Var.dismiss();
                                        cqc cqcVar2 = k28Var.q2;
                                        if (cqcVar2 != null) {
                                            cqcVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    cqc cqcVar3 = k28Var.q2;
                                    if (cqcVar3 != null) {
                                        cqcVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!k28Var.e2) {
                                    k28Var.e2 = true;
                                    k28Var.d2 = false;
                                    k28Var.c2 = false;
                                    k28Var.dismiss();
                                    Runnable runnable = k28Var.n2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!k28Var.f2) {
                                    k28Var.f2 = true;
                                    Runnable runnable2 = k28Var.p2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            cqc cqcVar4 = k28Var.o2;
                            if (cqcVar4 != null) {
                                cqcVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            h95 h95Var2 = (h95) obj;
                            k28Var.c2 = false;
                            k28Var.Y1.setLoading(false);
                            if (h95Var2 != null && !k28Var.e2 && !k28Var.I) {
                                k28Var.Z1 = h95Var2;
                                k28Var.u2 = true;
                                k28Var.W0();
                                k28Var.u2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new cqc(this) {
                public final k28 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    k28 k28Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                k28Var.c2 = false;
                                k28Var.Y1.setLoading(false);
                                if (k28Var.q2 != null && !c.P(str)) {
                                    k28Var.q2.a(str);
                                    return;
                                }
                                return;
                            }
                            k28Var.d2 = true;
                            h6c h6cVar = k28Var.m2;
                            if (h6cVar != null) {
                                h6cVar.run();
                                return;
                            }
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (k28Var.d2) {
                                if (!bool.booleanValue()) {
                                    k28Var.d2 = false;
                                    k28Var.c2 = false;
                                    k28Var.Y1.setLoading(false);
                                    if (k28Var.Z1.m) {
                                        k28Var.e2 = true;
                                        k28Var.dismiss();
                                        cqc cqcVar2 = k28Var.q2;
                                        if (cqcVar2 != null) {
                                            cqcVar2.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    cqc cqcVar3 = k28Var.q2;
                                    if (cqcVar3 != null) {
                                        cqcVar3.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!k28Var.e2) {
                                    k28Var.e2 = true;
                                    k28Var.d2 = false;
                                    k28Var.c2 = false;
                                    k28Var.dismiss();
                                    Runnable runnable = k28Var.n2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!k28Var.f2) {
                                    k28Var.f2 = true;
                                    Runnable runnable2 = k28Var.p2;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                }
                            }
                            cqc cqcVar4 = k28Var.o2;
                            if (cqcVar4 != null) {
                                cqcVar4.a(bool);
                                return;
                            }
                            return;
                        default:
                            h95 h95Var2 = (h95) obj;
                            k28Var.c2 = false;
                            k28Var.Y1.setLoading(false);
                            if (h95Var2 != null && !k28Var.e2 && !k28Var.I) {
                                k28Var.Z1 = h95Var2;
                                k28Var.u2 = true;
                                k28Var.W0();
                                k28Var.u2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new g28(this, (byte) 1));
        }
    }

    public final void X0() {
        g28 g28Var = this.k2;
        bm.r(g28Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        bm.h3(g28Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void Y0(Runnable runnable, cqc cqcVar, cqc cqcVar2) {
        this.n2 = runnable;
        this.o2 = cqcVar;
        this.q2 = cqcVar2;
    }

    public final void Z0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void a1(h95 h95Var) {
        this.Z1 = h95Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = bm.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new fi6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.m(h95Var, new ny4(this, (byte) 24));
    }

    public final void b1(CharSequence charSequence) {
        int i;
        ud6 ud6Var = this.V1;
        ud6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        ud6Var.setVisibility(i);
    }

    public final void c1(CharSequence charSequence, String str) {
        int i;
        this.S1.setText(str);
        setTitle(str);
        ud6 ud6Var = this.T1;
        ud6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        ud6Var.setVisibility(i);
    }

    @Override
    public final void dismiss() {
        if (this.d2 && !this.e2) {
            this.e2 = true;
            this.d2 = false;
            Runnable runnable = this.n2;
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
    public final j41 j() {
        return new j41(this.s2, this.H0);
    }
}
