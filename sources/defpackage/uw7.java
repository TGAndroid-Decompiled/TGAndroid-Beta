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
public final class uw7 extends by0 {
    public static final int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final t96 T1;
    public final lob U1;
    public final t96 V1;
    public final TextView W1;
    public final o51 X1;
    public final o51 Y1;
    public p55 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final qw7 h2;
    public int i2;
    public wj6 j2;
    public final qw7 k2;
    public int l2;
    public Runnable m2;
    public vhc n2;
    public j95 o2;
    public vhc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public kx7 s2;
    public boolean t2;

    public uw7(Context context, int i, TL_stars.StarGift starGift, atb atbVar) {
        super(context, atbVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.h2 = new qw7(this, (byte) 0);
        this.k2 = new qw7(this, (byte) 2);
        this.l2 = 2131749568;
        this.a = i;
        this.R1 = c.D(i);
        G();
        this.O1.setLayoutParams(new lc9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / gl.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, vxe.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232104);
        cub.s(imageView, etb.m6, atbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(etb.f0(etb.v0(etb.i6, atbVar), 1, -1));
        imageView.setContentDescription(ue6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final uw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uw7 uw7Var = this.b;
                switch (b) {
                    case 0:
                        uw7Var.dismiss();
                        return;
                    case 1:
                        if (!uw7Var.c2) {
                            uw7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!uw7Var.c2 && !uw7Var.g2 && uw7Var.Z1 != null) {
                            if (uw7Var.a2 != null) {
                                uw7Var.g2 = true;
                                uw7Var.Y1.setLoading(true);
                                gl.e3(uw7Var.h2, 5000L);
                                return;
                            }
                            uw7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, vxe.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            g05 g05Var = new g05(i, atbVar, context);
            if (j2b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            g05Var.h(starGift, false, false, false, z, false);
            g05Var.setImageSize(gl.M(90.0f));
            g05Var.K.setVisibility(8);
            frameLayout.addView(g05Var, vxe.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = etb.G6;
        TextView b = v5f.b(context, 20.0f, i4, r12, r13);
        this.S1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.O1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, vxe.t(-1, -2, 17, 32, i3, 32, 0));
        t96 t96Var = new t96(context, atbVar);
        this.T1 = t96Var;
        t96Var.setTextSize(r12, 15.0f);
        t96Var.setGravity(17);
        cub.X(t96Var, i4, atbVar);
        cub.G(t96Var, etb.J6, atbVar);
        this.O1.addView(t96Var, vxe.t(-1, -2, 17, 32, 8, 32, 0));
        lob lobVar = new lob(context, atbVar);
        this.U1 = lobVar;
        float f2 = f + 14.0f;
        this.O1.addView(lobVar, vxe.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        t96 t96Var2 = new t96(context, atbVar);
        this.V1 = t96Var2;
        t96Var2.setTextSize(r12, 15.0f);
        t96Var2.setGravity(17);
        cub.X(t96Var2, i4, atbVar);
        t96Var2.setVisibility(i2);
        this.O1.addView(t96Var2, vxe.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = v5f.b(context, 14.0f, etb.y6, false, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, vxe.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        cub.h(etb.h5, atbVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        o51 o51Var = new o51(atbVar, context, false);
        this.X1 = o51Var;
        o51Var.f();
        o51Var.setBackground(etb.b0(gl.M(24.0f), etb.p1(0.07f, etb.v0(i4, atbVar))));
        o51Var.setTextColorKey(i4);
        o51Var.i(ue6.M0(2131752562, r13), false, r12);
        o51Var.setOnClickListener(new View.OnClickListener(this) {
            public final uw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                uw7 uw7Var = this.b;
                switch (b3) {
                    case 0:
                        uw7Var.dismiss();
                        return;
                    case 1:
                        if (!uw7Var.c2) {
                            uw7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!uw7Var.c2 && !uw7Var.g2 && uw7Var.Z1 != null) {
                            if (uw7Var.a2 != null) {
                                uw7Var.g2 = true;
                                uw7Var.Y1.setLoading(true);
                                gl.e3(uw7Var.h2, 5000L);
                                return;
                            }
                            uw7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o51Var, vxe.m(1.0f, 0, 48, 0, 6, 0));
        o51 o51Var2 = new o51(atbVar, context, r12);
        this.Y1 = o51Var2;
        o51Var2.f();
        o51Var2.i(ue6.M0(2131751774, r13), false, r12);
        o51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final uw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                uw7 uw7Var = this.b;
                switch (b3) {
                    case 0:
                        uw7Var.dismiss();
                        return;
                    case 1:
                        if (!uw7Var.c2) {
                            uw7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!uw7Var.c2 && !uw7Var.g2 && uw7Var.Z1 != null) {
                            if (uw7Var.a2 != null) {
                                uw7Var.g2 = true;
                                uw7Var.Y1.setLoading(true);
                                gl.e3(uw7Var.h2, 5000L);
                                return;
                            }
                            uw7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o51Var2, vxe.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, vxe.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, vxe.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(gl.M(6.0f) + this.s0, 0, gl.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, vxe.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        ub9 ub9Var = this.j1;
        ub9Var.setPadding(ub9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), gl.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, atb atbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = ue6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = qx7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        String M0 = ue6.M0(2131742703, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = a0;
        alertDialog$Builder.g(ue6.M0(2131742701, null), null);
        alertDialog$Builder.j(ue6.M0(2131742549, null), new af(context, i, atbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (!this.c2 && !this.e2) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                dismiss();
                wj6 wj6Var = this.j2;
                if (wj6Var != null) {
                    wj6Var.run();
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
            kx7 kx7Var = this.s2;
            o51 o51Var = this.Y1;
            if (kx7Var != null && !this.t2) {
                this.c2 = true;
                o51Var.setLoading(true);
                this.s2.a(new vhc(this) {
                    public final uw7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        uw7 uw7Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    uw7Var.c2 = false;
                                    uw7Var.Y1.setLoading(false);
                                    if (uw7Var.p2 != null && !c.N(str)) {
                                        uw7Var.p2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                uw7Var.d2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (uw7Var.d2) {
                                    if (!bool.booleanValue()) {
                                        uw7Var.d2 = false;
                                        uw7Var.c2 = false;
                                        uw7Var.Y1.setLoading(false);
                                        if (uw7Var.Z1.m) {
                                            uw7Var.e2 = true;
                                            uw7Var.dismiss();
                                            vhc vhcVar = uw7Var.p2;
                                            if (vhcVar != null) {
                                                vhcVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        vhc vhcVar2 = uw7Var.p2;
                                        if (vhcVar2 != null) {
                                            vhcVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!uw7Var.e2) {
                                        uw7Var.e2 = true;
                                        uw7Var.d2 = false;
                                        uw7Var.c2 = false;
                                        uw7Var.dismiss();
                                        Runnable runnable = uw7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!uw7Var.f2) {
                                        uw7Var.f2 = true;
                                        j95 j95Var = uw7Var.o2;
                                        if (j95Var != null) {
                                            j95Var.run();
                                        }
                                    }
                                }
                                vhc vhcVar3 = uw7Var.n2;
                                if (vhcVar3 != null) {
                                    vhcVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                p55 p55Var = (p55) obj;
                                uw7Var.c2 = false;
                                uw7Var.Y1.setLoading(false);
                                if (p55Var != null && !uw7Var.e2 && !uw7Var.I) {
                                    uw7Var.Z1 = p55Var;
                                    uw7Var.t2 = true;
                                    uw7Var.V0();
                                    uw7Var.t2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            p55 p55Var = this.Z1.f;
            c cVar = this.R1;
            if (p55Var != null && cVar.O()) {
                j = this.Z1.f.b;
            } else {
                j = this.Z1.b + this.b2;
            }
            if (cVar.A() < j) {
                Context context = getContext();
                int i = this.a;
                atb atbVar = this.H0;
                String a0 = ue6.a0(null, null, this.l2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                String M0 = ue6.M0(2131742703, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = a0;
                alertDialog$Builder.g(ue6.M0(2131742701, null), null);
                alertDialog$Builder.j(ue6.M0(2131742549, null), new af(context, i, atbVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.c2 = true;
            o51Var.setLoading(true);
            cVar.s0(this.Z1, new vhc(this) {
                public final uw7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    uw7 uw7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                uw7Var.c2 = false;
                                uw7Var.Y1.setLoading(false);
                                if (uw7Var.p2 != null && !c.N(str)) {
                                    uw7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            uw7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (uw7Var.d2) {
                                if (!bool.booleanValue()) {
                                    uw7Var.d2 = false;
                                    uw7Var.c2 = false;
                                    uw7Var.Y1.setLoading(false);
                                    if (uw7Var.Z1.m) {
                                        uw7Var.e2 = true;
                                        uw7Var.dismiss();
                                        vhc vhcVar = uw7Var.p2;
                                        if (vhcVar != null) {
                                            vhcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    vhc vhcVar2 = uw7Var.p2;
                                    if (vhcVar2 != null) {
                                        vhcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!uw7Var.e2) {
                                    uw7Var.e2 = true;
                                    uw7Var.d2 = false;
                                    uw7Var.c2 = false;
                                    uw7Var.dismiss();
                                    Runnable runnable = uw7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!uw7Var.f2) {
                                    uw7Var.f2 = true;
                                    j95 j95Var = uw7Var.o2;
                                    if (j95Var != null) {
                                        j95Var.run();
                                    }
                                }
                            }
                            vhc vhcVar3 = uw7Var.n2;
                            if (vhcVar3 != null) {
                                vhcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            p55 p55Var2 = (p55) obj;
                            uw7Var.c2 = false;
                            uw7Var.Y1.setLoading(false);
                            if (p55Var2 != null && !uw7Var.e2 && !uw7Var.I) {
                                uw7Var.Z1 = p55Var2;
                                uw7Var.t2 = true;
                                uw7Var.V0();
                                uw7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new vhc(this) {
                public final uw7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    uw7 uw7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                uw7Var.c2 = false;
                                uw7Var.Y1.setLoading(false);
                                if (uw7Var.p2 != null && !c.N(str)) {
                                    uw7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            uw7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (uw7Var.d2) {
                                if (!bool.booleanValue()) {
                                    uw7Var.d2 = false;
                                    uw7Var.c2 = false;
                                    uw7Var.Y1.setLoading(false);
                                    if (uw7Var.Z1.m) {
                                        uw7Var.e2 = true;
                                        uw7Var.dismiss();
                                        vhc vhcVar = uw7Var.p2;
                                        if (vhcVar != null) {
                                            vhcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    vhc vhcVar2 = uw7Var.p2;
                                    if (vhcVar2 != null) {
                                        vhcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!uw7Var.e2) {
                                    uw7Var.e2 = true;
                                    uw7Var.d2 = false;
                                    uw7Var.c2 = false;
                                    uw7Var.dismiss();
                                    Runnable runnable = uw7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!uw7Var.f2) {
                                    uw7Var.f2 = true;
                                    j95 j95Var = uw7Var.o2;
                                    if (j95Var != null) {
                                        j95Var.run();
                                    }
                                }
                            }
                            vhc vhcVar3 = uw7Var.n2;
                            if (vhcVar3 != null) {
                                vhcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            p55 p55Var2 = (p55) obj;
                            uw7Var.c2 = false;
                            uw7Var.Y1.setLoading(false);
                            if (p55Var2 != null && !uw7Var.e2 && !uw7Var.I) {
                                uw7Var.Z1 = p55Var2;
                                uw7Var.t2 = true;
                                uw7Var.V0();
                                uw7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new qw7(this, (byte) 1));
        }
    }

    public final void W0() {
        qw7 qw7Var = this.k2;
        gl.r(qw7Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        gl.e3(qw7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, vhc vhcVar, vhc vhcVar2) {
        this.m2 = runnable;
        this.n2 = vhcVar;
        this.p2 = vhcVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(p55 p55Var) {
        this.Z1 = p55Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = gl.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new de6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(p55Var, new ew4(this, (byte) 23));
    }

    public final void a1(CharSequence charSequence) {
        int i;
        t96 t96Var = this.V1;
        t96Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        t96Var.setVisibility(i);
    }

    public final void b1(CharSequence charSequence, String str) {
        int i;
        this.S1.setText(str);
        setTitle(str);
        t96 t96Var = this.T1;
        t96Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        t96Var.setVisibility(i);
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
        gl.r(this.h2);
        gl.r(this.k2);
        Runnable runnable2 = this.a2;
        if (runnable2 != null) {
            runnable2.run();
            this.a2 = null;
        }
        super.dismiss();
    }

    @Override
    public final p31 j() {
        return new p31(this.r2, this.H0);
    }
}
