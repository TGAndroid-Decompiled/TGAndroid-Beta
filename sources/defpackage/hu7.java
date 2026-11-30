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
public final class hu7 extends qx0 {
    public static final int y2 = 0;
    public final c V1;
    public final TextView W1;
    public final s76 X1;
    public final xlb Y1;
    public final s76 Z1;
    public final TextView a2;
    public final d51 b2;
    public final d51 c2;
    public x35 d2;
    public Runnable e2;
    public long f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public final du7 l2;
    public int m2;
    public uh6 n2;
    public final du7 o2;
    public int p2;
    public Runnable q2;
    public gfc r2;
    public i75 s2;
    public gfc t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public yu7 w2;
    public boolean x2;

    public hu7(Context context, int i, TL_stars.StarGift starGift, kqb kqbVar) {
        super(context, kqbVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.l2 = new du7(this, (byte) 0);
        this.o2 = new du7(this, (byte) 2);
        this.p2 = 2131749568;
        this.a = i;
        this.V1 = c.C(i);
        J();
        this.S1.setLayoutParams(new z99(-1, -2));
        this.u1 = 0.1f;
        float f = this.u0 / gl.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1.addView(frameLayout, que.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232104);
        nrb.s(imageView, pqb.m6, kqbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(pqb.f0(pqb.v0(pqb.i6, kqbVar), 1, -1));
        imageView.setContentDescription(sc6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final hu7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hu7 hu7Var = this.b;
                switch (b) {
                    case 0:
                        hu7Var.dismiss();
                        return;
                    case 1:
                        if (!hu7Var.g2) {
                            hu7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!hu7Var.g2 && !hu7Var.k2 && hu7Var.d2 != null) {
                            if (hu7Var.e2 != null) {
                                hu7Var.k2 = true;
                                hu7Var.c2.setLoading(true);
                                gl.e3(hu7Var.l2, 5000L);
                                return;
                            }
                            hu7Var.b1();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, que.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            py4 py4Var = new py4(i, kqbVar, context);
            if (wza.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            py4Var.h(starGift, false, false, false, z, false);
            py4Var.setImageSize(gl.M(90.0f));
            py4Var.K.setVisibility(8);
            frameLayout.addView(py4Var, que.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = pqb.G6;
        TextView b = y2f.b(context, 20.0f, i4, r12, r13);
        this.W1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.S1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, que.t(-1, -2, 17, 32, i3, 32, 0));
        s76 s76Var = new s76(context, kqbVar);
        this.X1 = s76Var;
        s76Var.setTextSize(r12, 15.0f);
        s76Var.setGravity(17);
        nrb.X(s76Var, i4, kqbVar);
        nrb.G(s76Var, pqb.J6, kqbVar);
        this.S1.addView(s76Var, que.t(-1, -2, 17, 32, 8, 32, 0));
        xlb xlbVar = new xlb(context, kqbVar);
        this.Y1 = xlbVar;
        float f2 = f + 14.0f;
        this.S1.addView(xlbVar, que.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        s76 s76Var2 = new s76(context, kqbVar);
        this.Z1 = s76Var2;
        s76Var2.setTextSize(r12, 15.0f);
        s76Var2.setGravity(17);
        nrb.X(s76Var2, i4, kqbVar);
        s76Var2.setVisibility(i2);
        this.S1.addView(s76Var2, que.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = y2f.b(context, 14.0f, pqb.y6, false, r13);
        this.a2 = b2;
        b2.setGravity(17);
        this.S1.addView(b2, que.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        nrb.h(pqb.h5, kqbVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        d51 d51Var = new d51(kqbVar, context, false);
        this.b2 = d51Var;
        d51Var.f();
        d51Var.setBackground(pqb.b0(gl.M(24.0f), pqb.p1(0.07f, pqb.v0(i4, kqbVar))));
        d51Var.setTextColorKey(i4);
        d51Var.i(sc6.M0(2131752562, r13), false, r12);
        d51Var.setOnClickListener(new View.OnClickListener(this) {
            public final hu7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                hu7 hu7Var = this.b;
                switch (b3) {
                    case 0:
                        hu7Var.dismiss();
                        return;
                    case 1:
                        if (!hu7Var.g2) {
                            hu7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!hu7Var.g2 && !hu7Var.k2 && hu7Var.d2 != null) {
                            if (hu7Var.e2 != null) {
                                hu7Var.k2 = true;
                                hu7Var.c2.setLoading(true);
                                gl.e3(hu7Var.l2, 5000L);
                                return;
                            }
                            hu7Var.b1();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d51Var, que.m(1.0f, 0, 48, 0, 6, 0));
        d51 d51Var2 = new d51(kqbVar, context, r12);
        this.c2 = d51Var2;
        d51Var2.f();
        d51Var2.i(sc6.M0(2131751774, r13), false, r12);
        d51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final hu7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                hu7 hu7Var = this.b;
                switch (b3) {
                    case 0:
                        hu7Var.dismiss();
                        return;
                    case 1:
                        if (!hu7Var.g2) {
                            hu7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!hu7Var.g2 && !hu7Var.k2 && hu7Var.d2 != null) {
                            if (hu7Var.e2 != null) {
                                hu7Var.k2 = true;
                                hu7Var.c2.setLoading(true);
                                gl.e3(hu7Var.l2, 5000L);
                                return;
                            }
                            hu7Var.b1();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d51Var2, que.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, que.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, que.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(gl.M(6.0f) + this.u0, 0, gl.M(6.0f) + this.u0, 0);
        this.b.addView(frameLayout3, que.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        l99 l99Var = this.n1;
        l99Var.setPadding(l99Var.getPaddingLeft(), this.n1.getPaddingTop(), this.n1.getPaddingRight(), gl.M(72.0f) + this.n1.getPaddingBottom());
    }

    public static boolean Z0(Context context, int i, kqb kqbVar, long j, int i2) {
        if (c.C(i).z() >= j) {
            return true;
        }
        String a0 = sc6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = ev7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        String M0 = sc6.M0(2131742708, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = a0;
        alertDialog$Builder.g(sc6.M0(2131742706, null), null);
        alertDialog$Builder.j(sc6.M0(2131742613, null), new af(context, i, kqbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void a1() {
        if (!this.g2 && !this.i2) {
            if (this.m2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.m2) {
                dismiss();
                uh6 uh6Var = this.n2;
                if (uh6Var != null) {
                    uh6Var.run();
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
            yu7 yu7Var = this.w2;
            d51 d51Var = this.c2;
            if (yu7Var != null && !this.x2) {
                this.g2 = true;
                d51Var.setLoading(true);
                this.w2.a(new gfc(this) {
                    public final hu7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        hu7 hu7Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    hu7Var.g2 = false;
                                    hu7Var.c2.setLoading(false);
                                    if (hu7Var.t2 != null && !c.K(str)) {
                                        hu7Var.t2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                hu7Var.h2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (hu7Var.h2) {
                                    if (!bool.booleanValue()) {
                                        hu7Var.h2 = false;
                                        hu7Var.g2 = false;
                                        hu7Var.c2.setLoading(false);
                                        if (hu7Var.d2.k) {
                                            hu7Var.i2 = true;
                                            hu7Var.dismiss();
                                            gfc gfcVar = hu7Var.t2;
                                            if (gfcVar != null) {
                                                gfcVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        gfc gfcVar2 = hu7Var.t2;
                                        if (gfcVar2 != null) {
                                            gfcVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!hu7Var.i2) {
                                        hu7Var.i2 = true;
                                        hu7Var.h2 = false;
                                        hu7Var.g2 = false;
                                        hu7Var.dismiss();
                                        Runnable runnable = hu7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!hu7Var.j2) {
                                        hu7Var.j2 = true;
                                        i75 i75Var = hu7Var.s2;
                                        if (i75Var != null) {
                                            i75Var.run();
                                        }
                                    }
                                }
                                gfc gfcVar3 = hu7Var.r2;
                                if (gfcVar3 != null) {
                                    gfcVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                x35 x35Var = (x35) obj;
                                hu7Var.g2 = false;
                                hu7Var.c2.setLoading(false);
                                if (x35Var != null && !hu7Var.i2 && !hu7Var.J) {
                                    hu7Var.d2 = x35Var;
                                    hu7Var.x2 = true;
                                    hu7Var.b1();
                                    hu7Var.x2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            x35 x35Var = this.d2.f;
            c cVar = this.V1;
            if (x35Var != null && cVar.L()) {
                j = this.d2.f.b;
            } else {
                j = this.d2.b + this.f2;
            }
            if (cVar.z() < j) {
                Context context = getContext();
                int i = this.a;
                kqb kqbVar = this.J0;
                String a0 = sc6.a0(null, null, this.p2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                String M0 = sc6.M0(2131742708, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = a0;
                alertDialog$Builder.g(sc6.M0(2131742706, null), null);
                alertDialog$Builder.j(sc6.M0(2131742613, null), new af(context, i, kqbVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.g2 = true;
            d51Var.setLoading(true);
            cVar.p0(this.d2, new gfc(this) {
                public final hu7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    hu7 hu7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                hu7Var.g2 = false;
                                hu7Var.c2.setLoading(false);
                                if (hu7Var.t2 != null && !c.K(str)) {
                                    hu7Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            hu7Var.h2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (hu7Var.h2) {
                                if (!bool.booleanValue()) {
                                    hu7Var.h2 = false;
                                    hu7Var.g2 = false;
                                    hu7Var.c2.setLoading(false);
                                    if (hu7Var.d2.k) {
                                        hu7Var.i2 = true;
                                        hu7Var.dismiss();
                                        gfc gfcVar = hu7Var.t2;
                                        if (gfcVar != null) {
                                            gfcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    gfc gfcVar2 = hu7Var.t2;
                                    if (gfcVar2 != null) {
                                        gfcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!hu7Var.i2) {
                                    hu7Var.i2 = true;
                                    hu7Var.h2 = false;
                                    hu7Var.g2 = false;
                                    hu7Var.dismiss();
                                    Runnable runnable = hu7Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!hu7Var.j2) {
                                    hu7Var.j2 = true;
                                    i75 i75Var = hu7Var.s2;
                                    if (i75Var != null) {
                                        i75Var.run();
                                    }
                                }
                            }
                            gfc gfcVar3 = hu7Var.r2;
                            if (gfcVar3 != null) {
                                gfcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            x35 x35Var2 = (x35) obj;
                            hu7Var.g2 = false;
                            hu7Var.c2.setLoading(false);
                            if (x35Var2 != null && !hu7Var.i2 && !hu7Var.J) {
                                hu7Var.d2 = x35Var2;
                                hu7Var.x2 = true;
                                hu7Var.b1();
                                hu7Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new gfc(this) {
                public final hu7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    hu7 hu7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                hu7Var.g2 = false;
                                hu7Var.c2.setLoading(false);
                                if (hu7Var.t2 != null && !c.K(str)) {
                                    hu7Var.t2.a(str);
                                    return;
                                }
                                return;
                            }
                            hu7Var.h2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (hu7Var.h2) {
                                if (!bool.booleanValue()) {
                                    hu7Var.h2 = false;
                                    hu7Var.g2 = false;
                                    hu7Var.c2.setLoading(false);
                                    if (hu7Var.d2.k) {
                                        hu7Var.i2 = true;
                                        hu7Var.dismiss();
                                        gfc gfcVar = hu7Var.t2;
                                        if (gfcVar != null) {
                                            gfcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    gfc gfcVar2 = hu7Var.t2;
                                    if (gfcVar2 != null) {
                                        gfcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!hu7Var.i2) {
                                    hu7Var.i2 = true;
                                    hu7Var.h2 = false;
                                    hu7Var.g2 = false;
                                    hu7Var.dismiss();
                                    Runnable runnable = hu7Var.q2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!hu7Var.j2) {
                                    hu7Var.j2 = true;
                                    i75 i75Var = hu7Var.s2;
                                    if (i75Var != null) {
                                        i75Var.run();
                                    }
                                }
                            }
                            gfc gfcVar3 = hu7Var.r2;
                            if (gfcVar3 != null) {
                                gfcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            x35 x35Var2 = (x35) obj;
                            hu7Var.g2 = false;
                            hu7Var.c2.setLoading(false);
                            if (x35Var2 != null && !hu7Var.i2 && !hu7Var.J) {
                                hu7Var.d2 = x35Var2;
                                hu7Var.x2 = true;
                                hu7Var.b1();
                                hu7Var.x2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new du7(this, (byte) 1));
        }
    }

    public final void c1() {
        du7 du7Var = this.o2;
        gl.r(du7Var);
        int i = this.m2;
        if (i <= 0) {
            return;
        }
        gl.e3(du7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void d1(Runnable runnable, gfc gfcVar, gfc gfcVar2) {
        this.q2 = runnable;
        this.r2 = gfcVar;
        this.t2 = gfcVar2;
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
        gl.r(this.l2);
        gl.r(this.o2);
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

    public final void f1(x35 x35Var) {
        this.d2 = x35Var;
        Runnable runnable = this.e2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = gl.M(140.0f);
        TextView textView = this.a2;
        spannableStringBuilder.setSpan(new cc6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.f2 = 0L;
        this.e2 = this.V1.k(x35Var, new vu4(this, (byte) 22));
    }

    public final void g1(CharSequence charSequence) {
        int i;
        s76 s76Var = this.Z1;
        s76Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        s76Var.setVisibility(i);
    }

    public final void h1(CharSequence charSequence, String str) {
        int i;
        this.W1.setText(str);
        setTitle(str);
        s76 s76Var = this.X1;
        s76Var.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        s76Var.setVisibility(i);
    }

    @Override
    public final e31 j() {
        return new e31(this.v2, this.J0);
    }
}
