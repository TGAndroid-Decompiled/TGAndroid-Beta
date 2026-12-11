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
public final class sz7 extends yy0 {
    public static final int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final hc6 T1;
    public final qrb U1;
    public final hc6 V1;
    public final TextView W1;
    public final l61 X1;
    public final l61 Y1;
    public e85 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final oz7 h2;
    public int i2;
    public km6 j2;
    public final oz7 k2;
    public int l2;
    public Runnable m2;
    public xkc n2;
    public yb5 o2;
    public xkc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public l08 s2;
    public boolean t2;

    public sz7(Context context, int i, TL_stars.StarGift starGift, ewb ewbVar) {
        super(context, ewbVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.h2 = new oz7(this, (byte) 0);
        this.k2 = new oz7(this, (byte) 2);
        this.l2 = 2131749552;
        this.a = i;
        this.R1 = c.D(i);
        F();
        this.O1.setLayoutParams(new lf9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / am.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, b1f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232106);
        hxb.s(imageView, jwb.m6, ewbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(jwb.f0(jwb.w0(jwb.i6, ewbVar), 1, -1));
        imageView.setContentDescription(jh6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final sz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sz7 sz7Var = this.b;
                switch (b) {
                    case 0:
                        sz7Var.dismiss();
                        return;
                    case 1:
                        if (!sz7Var.c2) {
                            sz7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!sz7Var.c2 && !sz7Var.g2 && sz7Var.Z1 != null) {
                            if (sz7Var.a2 != null) {
                                sz7Var.g2 = true;
                                sz7Var.Y1.setLoading(true);
                                am.g3(sz7Var.h2, 5000L);
                                return;
                            }
                            sz7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, b1f.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            u25 u25Var = new u25(i, ewbVar, context);
            if (o5b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            u25Var.h(starGift, false, false, false, z, false);
            u25Var.setImageSize(am.M(90.0f));
            u25Var.K.setVisibility(8);
            frameLayout.addView(u25Var, b1f.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = jwb.G6;
        TextView b = e9f.b(context, 20.0f, i4, r12, r13);
        this.S1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.O1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, b1f.t(-1, -2, 17, 32, i3, 32, 0));
        hc6 hc6Var = new hc6(context, ewbVar);
        this.T1 = hc6Var;
        hc6Var.setTextSize(r12, 15.0f);
        hc6Var.setGravity(17);
        hxb.X(hc6Var, i4, ewbVar);
        hxb.G(hc6Var, jwb.J6, ewbVar);
        this.O1.addView(hc6Var, b1f.t(-1, -2, 17, 32, 8, 32, 0));
        qrb qrbVar = new qrb(context, ewbVar);
        this.U1 = qrbVar;
        float f2 = f + 14.0f;
        this.O1.addView(qrbVar, b1f.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        hc6 hc6Var2 = new hc6(context, ewbVar);
        this.V1 = hc6Var2;
        hc6Var2.setTextSize(r12, 15.0f);
        hc6Var2.setGravity(17);
        hxb.X(hc6Var2, i4, ewbVar);
        hc6Var2.setVisibility(i2);
        this.O1.addView(hc6Var2, b1f.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = e9f.b(context, 14.0f, jwb.y6, false, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, b1f.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        hxb.h(jwb.h5, ewbVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        l61 l61Var = new l61(ewbVar, context, false);
        this.X1 = l61Var;
        l61Var.f();
        l61Var.setBackground(jwb.b0(am.M(24.0f), jwb.r1(0.07f, jwb.w0(i4, ewbVar))));
        l61Var.setTextColorKey(i4);
        l61Var.i(jh6.M0(2131752564, r13), false, r12);
        l61Var.setOnClickListener(new View.OnClickListener(this) {
            public final sz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                sz7 sz7Var = this.b;
                switch (b3) {
                    case 0:
                        sz7Var.dismiss();
                        return;
                    case 1:
                        if (!sz7Var.c2) {
                            sz7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!sz7Var.c2 && !sz7Var.g2 && sz7Var.Z1 != null) {
                            if (sz7Var.a2 != null) {
                                sz7Var.g2 = true;
                                sz7Var.Y1.setLoading(true);
                                am.g3(sz7Var.h2, 5000L);
                                return;
                            }
                            sz7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(l61Var, b1f.m(1.0f, 0, 48, 0, 6, 0));
        l61 l61Var2 = new l61(ewbVar, context, r12);
        this.Y1 = l61Var2;
        l61Var2.f();
        l61Var2.i(jh6.M0(2131751776, r13), false, r12);
        l61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final sz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                sz7 sz7Var = this.b;
                switch (b3) {
                    case 0:
                        sz7Var.dismiss();
                        return;
                    case 1:
                        if (!sz7Var.c2) {
                            sz7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!sz7Var.c2 && !sz7Var.g2 && sz7Var.Z1 != null) {
                            if (sz7Var.a2 != null) {
                                sz7Var.g2 = true;
                                sz7Var.Y1.setLoading(true);
                                am.g3(sz7Var.h2, 5000L);
                                return;
                            }
                            sz7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(l61Var2, b1f.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, b1f.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, b1f.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(am.M(6.0f) + this.s0, 0, am.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, b1f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        ye9 ye9Var = this.j1;
        ye9Var.setPadding(ye9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), am.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, ewb ewbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = jh6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = q08.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String M0 = jh6.M0(2131742635, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = a0;
        alertDialog$Builder.g(jh6.M0(2131742633, null), null);
        alertDialog$Builder.j(jh6.M0(2131742481, null), new vf(context, i, ewbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (!this.c2 && !this.e2) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                dismiss();
                km6 km6Var = this.j2;
                if (km6Var != null) {
                    km6Var.run();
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
            l08 l08Var = this.s2;
            l61 l61Var = this.Y1;
            if (l08Var != null && !this.t2) {
                this.c2 = true;
                l61Var.setLoading(true);
                this.s2.a(new xkc(this) {
                    public final sz7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        sz7 sz7Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    sz7Var.c2 = false;
                                    sz7Var.Y1.setLoading(false);
                                    if (sz7Var.p2 != null && !c.N(str)) {
                                        sz7Var.p2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                sz7Var.d2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (sz7Var.d2) {
                                    if (!bool.booleanValue()) {
                                        sz7Var.d2 = false;
                                        sz7Var.c2 = false;
                                        sz7Var.Y1.setLoading(false);
                                        if (sz7Var.Z1.m) {
                                            sz7Var.e2 = true;
                                            sz7Var.dismiss();
                                            xkc xkcVar = sz7Var.p2;
                                            if (xkcVar != null) {
                                                xkcVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        xkc xkcVar2 = sz7Var.p2;
                                        if (xkcVar2 != null) {
                                            xkcVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!sz7Var.e2) {
                                        sz7Var.e2 = true;
                                        sz7Var.d2 = false;
                                        sz7Var.c2 = false;
                                        sz7Var.dismiss();
                                        Runnable runnable = sz7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!sz7Var.f2) {
                                        sz7Var.f2 = true;
                                        yb5 yb5Var = sz7Var.o2;
                                        if (yb5Var != null) {
                                            yb5Var.run();
                                        }
                                    }
                                }
                                xkc xkcVar3 = sz7Var.n2;
                                if (xkcVar3 != null) {
                                    xkcVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                e85 e85Var = (e85) obj;
                                sz7Var.c2 = false;
                                sz7Var.Y1.setLoading(false);
                                if (e85Var != null && !sz7Var.e2 && !sz7Var.I) {
                                    sz7Var.Z1 = e85Var;
                                    sz7Var.t2 = true;
                                    sz7Var.V0();
                                    sz7Var.t2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            e85 e85Var = this.Z1.f;
            c cVar = this.R1;
            if (e85Var != null && cVar.O()) {
                j = this.Z1.f.b;
            } else {
                j = this.Z1.b + this.b2;
            }
            if (cVar.A() < j) {
                Context context = getContext();
                int i = this.a;
                ewb ewbVar = this.H0;
                String a0 = jh6.a0(null, null, this.l2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                String M0 = jh6.M0(2131742635, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = a0;
                alertDialog$Builder.g(jh6.M0(2131742633, null), null);
                alertDialog$Builder.j(jh6.M0(2131742481, null), new vf(context, i, ewbVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.c2 = true;
            l61Var.setLoading(true);
            cVar.s0(this.Z1, new xkc(this) {
                public final sz7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    sz7 sz7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                sz7Var.c2 = false;
                                sz7Var.Y1.setLoading(false);
                                if (sz7Var.p2 != null && !c.N(str)) {
                                    sz7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            sz7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (sz7Var.d2) {
                                if (!bool.booleanValue()) {
                                    sz7Var.d2 = false;
                                    sz7Var.c2 = false;
                                    sz7Var.Y1.setLoading(false);
                                    if (sz7Var.Z1.m) {
                                        sz7Var.e2 = true;
                                        sz7Var.dismiss();
                                        xkc xkcVar = sz7Var.p2;
                                        if (xkcVar != null) {
                                            xkcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    xkc xkcVar2 = sz7Var.p2;
                                    if (xkcVar2 != null) {
                                        xkcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!sz7Var.e2) {
                                    sz7Var.e2 = true;
                                    sz7Var.d2 = false;
                                    sz7Var.c2 = false;
                                    sz7Var.dismiss();
                                    Runnable runnable = sz7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!sz7Var.f2) {
                                    sz7Var.f2 = true;
                                    yb5 yb5Var = sz7Var.o2;
                                    if (yb5Var != null) {
                                        yb5Var.run();
                                    }
                                }
                            }
                            xkc xkcVar3 = sz7Var.n2;
                            if (xkcVar3 != null) {
                                xkcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            e85 e85Var2 = (e85) obj;
                            sz7Var.c2 = false;
                            sz7Var.Y1.setLoading(false);
                            if (e85Var2 != null && !sz7Var.e2 && !sz7Var.I) {
                                sz7Var.Z1 = e85Var2;
                                sz7Var.t2 = true;
                                sz7Var.V0();
                                sz7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new xkc(this) {
                public final sz7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    sz7 sz7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                sz7Var.c2 = false;
                                sz7Var.Y1.setLoading(false);
                                if (sz7Var.p2 != null && !c.N(str)) {
                                    sz7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            sz7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (sz7Var.d2) {
                                if (!bool.booleanValue()) {
                                    sz7Var.d2 = false;
                                    sz7Var.c2 = false;
                                    sz7Var.Y1.setLoading(false);
                                    if (sz7Var.Z1.m) {
                                        sz7Var.e2 = true;
                                        sz7Var.dismiss();
                                        xkc xkcVar = sz7Var.p2;
                                        if (xkcVar != null) {
                                            xkcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    xkc xkcVar2 = sz7Var.p2;
                                    if (xkcVar2 != null) {
                                        xkcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!sz7Var.e2) {
                                    sz7Var.e2 = true;
                                    sz7Var.d2 = false;
                                    sz7Var.c2 = false;
                                    sz7Var.dismiss();
                                    Runnable runnable = sz7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!sz7Var.f2) {
                                    sz7Var.f2 = true;
                                    yb5 yb5Var = sz7Var.o2;
                                    if (yb5Var != null) {
                                        yb5Var.run();
                                    }
                                }
                            }
                            xkc xkcVar3 = sz7Var.n2;
                            if (xkcVar3 != null) {
                                xkcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            e85 e85Var2 = (e85) obj;
                            sz7Var.c2 = false;
                            sz7Var.Y1.setLoading(false);
                            if (e85Var2 != null && !sz7Var.e2 && !sz7Var.I) {
                                sz7Var.Z1 = e85Var2;
                                sz7Var.t2 = true;
                                sz7Var.V0();
                                sz7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new oz7(this, (byte) 1));
        }
    }

    public final void W0() {
        oz7 oz7Var = this.k2;
        am.r(oz7Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        am.g3(oz7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, xkc xkcVar, xkc xkcVar2) {
        this.m2 = runnable;
        this.n2 = xkcVar;
        this.p2 = xkcVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(e85 e85Var) {
        this.Z1 = e85Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = am.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new sg6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(e85Var, new qx4(this, (byte) 24));
    }

    public final void a1(CharSequence charSequence) {
        int i;
        hc6 hc6Var = this.V1;
        hc6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        hc6Var.setVisibility(i);
    }

    public final void b1(CharSequence charSequence, String str) {
        int i;
        this.S1.setText(str);
        setTitle(str);
        hc6 hc6Var = this.T1;
        hc6Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        hc6Var.setVisibility(i);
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
        am.r(this.h2);
        am.r(this.k2);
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
