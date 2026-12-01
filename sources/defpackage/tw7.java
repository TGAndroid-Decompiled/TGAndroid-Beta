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
public final class tw7 extends by0 {
    public static final int u2 = 0;
    public final c R1;
    public final TextView S1;
    public final t96 T1;
    public final kob U1;
    public final t96 V1;
    public final TextView W1;
    public final o51 X1;
    public final o51 Y1;
    public q55 Z1;
    public Runnable a2;
    public long b2;
    public boolean c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public final pw7 h2;
    public int i2;
    public xj6 j2;
    public final pw7 k2;
    public int l2;
    public Runnable m2;
    public shc n2;
    public k95 o2;
    public shc p2;
    public final ImageView q2;
    public final FrameLayout r2;
    public jx7 s2;
    public boolean t2;

    public tw7(Context context, int i, TL_stars.StarGift starGift, ysb ysbVar) {
        super(context, ysbVar);
        int i2;
        final ?? r12;
        ?? r13;
        int i3;
        Object obj;
        boolean z;
        this.h2 = new pw7(this, (byte) 0);
        this.k2 = new pw7(this, (byte) 2);
        this.l2 = 2131749568;
        this.a = i;
        this.R1 = c.D(i);
        G();
        this.O1.setLayoutParams(new kc9(-1, -2));
        this.q1 = 0.1f;
        float f = this.s0 / gl.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1.addView(frameLayout, uxe.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.q2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232104);
        aub.s(imageView, ctb.m6, ysbVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(ctb.f0(ctb.v0(ctb.i6, ysbVar), 1, -1));
        imageView.setContentDescription(ve6.M0(2131751998, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final tw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tw7 tw7Var = this.b;
                switch (b) {
                    case 0:
                        tw7Var.dismiss();
                        return;
                    case 1:
                        if (!tw7Var.c2) {
                            tw7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!tw7Var.c2 && !tw7Var.g2 && tw7Var.Z1 != null) {
                            if (tw7Var.a2 != null) {
                                tw7Var.g2 = true;
                                tw7Var.Y1.setLoading(true);
                                gl.e3(tw7Var.h2, 5000L);
                                return;
                            }
                            tw7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, uxe.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            h05 h05Var = new h05(i, ysbVar, context);
            if (i2b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            h05Var.h(starGift, false, false, false, z, false);
            h05Var.setImageSize(gl.M(90.0f));
            h05Var.K.setVisibility(8);
            frameLayout.addView(h05Var, uxe.d(120, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i4 = ctb.G6;
        TextView b = u5f.b(context, 20.0f, i4, r12, r13);
        this.S1 = b;
        b.setGravity(17);
        LinearLayout linearLayout = this.O1;
        if (starGift == null) {
            i3 = 20;
        } else {
            i3 = 0;
        }
        linearLayout.addView(b, uxe.t(-1, -2, 17, 32, i3, 32, 0));
        t96 t96Var = new t96(context, ysbVar);
        this.T1 = t96Var;
        t96Var.setTextSize(r12, 15.0f);
        t96Var.setGravity(17);
        aub.X(t96Var, i4, ysbVar);
        aub.G(t96Var, ctb.J6, ysbVar);
        this.O1.addView(t96Var, uxe.t(-1, -2, 17, 32, 8, 32, 0));
        kob kobVar = new kob(context, ysbVar);
        this.U1 = kobVar;
        float f2 = f + 14.0f;
        this.O1.addView(kobVar, uxe.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        t96 t96Var2 = new t96(context, ysbVar);
        this.V1 = t96Var2;
        t96Var2.setTextSize(r12, 15.0f);
        t96Var2.setGravity(17);
        aub.X(t96Var2, i4, ysbVar);
        t96Var2.setVisibility(i2);
        this.O1.addView(t96Var2, uxe.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b2 = u5f.b(context, 14.0f, ctb.y6, false, r13);
        this.W1 = b2;
        b2.setGravity(17);
        this.O1.addView(b2, uxe.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        aub.h(ctb.h5, ysbVar, frameLayout2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        o51 o51Var = new o51(ysbVar, context, false);
        this.X1 = o51Var;
        o51Var.f();
        o51Var.setBackground(ctb.b0(gl.M(24.0f), ctb.p1(0.07f, ctb.v0(i4, ysbVar))));
        o51Var.setTextColorKey(i4);
        o51Var.i(ve6.M0(2131752562, r13), false, r12);
        o51Var.setOnClickListener(new View.OnClickListener(this) {
            public final tw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                tw7 tw7Var = this.b;
                switch (b3) {
                    case 0:
                        tw7Var.dismiss();
                        return;
                    case 1:
                        if (!tw7Var.c2) {
                            tw7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!tw7Var.c2 && !tw7Var.g2 && tw7Var.Z1 != null) {
                            if (tw7Var.a2 != null) {
                                tw7Var.g2 = true;
                                tw7Var.Y1.setLoading(true);
                                gl.e3(tw7Var.h2, 5000L);
                                return;
                            }
                            tw7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o51Var, uxe.m(1.0f, 0, 48, 0, 6, 0));
        o51 o51Var2 = new o51(ysbVar, context, r12);
        this.Y1 = o51Var2;
        o51Var2.f();
        o51Var2.i(ve6.M0(2131751774, r13), false, r12);
        o51Var2.setOnClickListener(new View.OnClickListener(this) {
            public final tw7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r12;
                tw7 tw7Var = this.b;
                switch (b3) {
                    case 0:
                        tw7Var.dismiss();
                        return;
                    case 1:
                        if (!tw7Var.c2) {
                            tw7Var.dismiss();
                            return;
                        }
                        return;
                    default:
                        if (!tw7Var.c2 && !tw7Var.g2 && tw7Var.Z1 != null) {
                            if (tw7Var.a2 != null) {
                                tw7Var.g2 = true;
                                tw7Var.Y1.setLoading(true);
                                gl.e3(tw7Var.h2, 5000L);
                                return;
                            }
                            tw7Var.V0();
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(o51Var2, uxe.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout2, uxe.d(-1, 48.0f, 119, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, uxe.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.r2 = frameLayout3;
        frameLayout3.setPadding(gl.M(6.0f) + this.s0, 0, gl.M(6.0f) + this.s0, 0);
        this.b.addView(frameLayout3, uxe.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        tb9 tb9Var = this.j1;
        tb9Var.setPadding(tb9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), gl.M(72.0f) + this.j1.getPaddingBottom());
    }

    public static boolean T0(Context context, int i, ysb ysbVar, long j, int i2) {
        if (c.D(i).A() >= j) {
            return true;
        }
        String a0 = ve6.a0(null, null, i2, c.r(j, false));
        HashMap hashMap = px7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
        String M0 = ve6.M0(2131742708, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = a0;
        alertDialog$Builder.g(ve6.M0(2131742706, null), null);
        alertDialog$Builder.j(ve6.M0(2131742554, null), new af(context, i, ysbVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void U0() {
        if (!this.c2 && !this.e2) {
            if (this.i2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.i2) {
                dismiss();
                xj6 xj6Var = this.j2;
                if (xj6Var != null) {
                    xj6Var.run();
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
            jx7 jx7Var = this.s2;
            o51 o51Var = this.Y1;
            if (jx7Var != null && !this.t2) {
                this.c2 = true;
                o51Var.setLoading(true);
                this.s2.a(new shc(this) {
                    public final tw7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        tw7 tw7Var = this.b;
                        switch (b) {
                            case 0:
                                String str = (String) obj;
                                if (str != null) {
                                    tw7Var.c2 = false;
                                    tw7Var.Y1.setLoading(false);
                                    if (tw7Var.p2 != null && !c.N(str)) {
                                        tw7Var.p2.a(str);
                                        return;
                                    }
                                    return;
                                }
                                tw7Var.d2 = true;
                                return;
                            case 1:
                                Boolean bool = (Boolean) obj;
                                if (tw7Var.d2) {
                                    if (!bool.booleanValue()) {
                                        tw7Var.d2 = false;
                                        tw7Var.c2 = false;
                                        tw7Var.Y1.setLoading(false);
                                        if (tw7Var.Z1.m) {
                                            tw7Var.e2 = true;
                                            tw7Var.dismiss();
                                            shc shcVar = tw7Var.p2;
                                            if (shcVar != null) {
                                                shcVar.a("WALLET_SEND_UNCERTAIN");
                                                return;
                                            }
                                            return;
                                        }
                                        shc shcVar2 = tw7Var.p2;
                                        if (shcVar2 != null) {
                                            shcVar2.a("WALLET_SEND_FAILED");
                                            return;
                                        }
                                        return;
                                    }
                                    if (!tw7Var.e2) {
                                        tw7Var.e2 = true;
                                        tw7Var.d2 = false;
                                        tw7Var.c2 = false;
                                        tw7Var.dismiss();
                                        Runnable runnable = tw7Var.m2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!tw7Var.f2) {
                                        tw7Var.f2 = true;
                                        k95 k95Var = tw7Var.o2;
                                        if (k95Var != null) {
                                            k95Var.run();
                                        }
                                    }
                                }
                                shc shcVar3 = tw7Var.n2;
                                if (shcVar3 != null) {
                                    shcVar3.a(bool);
                                    return;
                                }
                                return;
                            default:
                                q55 q55Var = (q55) obj;
                                tw7Var.c2 = false;
                                tw7Var.Y1.setLoading(false);
                                if (q55Var != null && !tw7Var.e2 && !tw7Var.I) {
                                    tw7Var.Z1 = q55Var;
                                    tw7Var.t2 = true;
                                    tw7Var.V0();
                                    tw7Var.t2 = false;
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            }
            q55 q55Var = this.Z1.f;
            c cVar = this.R1;
            if (q55Var != null && cVar.O()) {
                j = this.Z1.f.b;
            } else {
                j = this.Z1.b + this.b2;
            }
            if (cVar.A() < j) {
                Context context = getContext();
                int i = this.a;
                ysb ysbVar = this.H0;
                String a0 = ve6.a0(null, null, this.l2, c.r(j, false));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
                String M0 = ve6.M0(2131742708, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = a0;
                alertDialog$Builder.g(ve6.M0(2131742706, null), null);
                alertDialog$Builder.j(ve6.M0(2131742554, null), new af(context, i, ysbVar, (byte) 11));
                alertDialog$Builder.o();
                return;
            }
            this.c2 = true;
            o51Var.setLoading(true);
            cVar.s0(this.Z1, new shc(this) {
                public final tw7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    tw7 tw7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                tw7Var.c2 = false;
                                tw7Var.Y1.setLoading(false);
                                if (tw7Var.p2 != null && !c.N(str)) {
                                    tw7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            tw7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (tw7Var.d2) {
                                if (!bool.booleanValue()) {
                                    tw7Var.d2 = false;
                                    tw7Var.c2 = false;
                                    tw7Var.Y1.setLoading(false);
                                    if (tw7Var.Z1.m) {
                                        tw7Var.e2 = true;
                                        tw7Var.dismiss();
                                        shc shcVar = tw7Var.p2;
                                        if (shcVar != null) {
                                            shcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    shc shcVar2 = tw7Var.p2;
                                    if (shcVar2 != null) {
                                        shcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!tw7Var.e2) {
                                    tw7Var.e2 = true;
                                    tw7Var.d2 = false;
                                    tw7Var.c2 = false;
                                    tw7Var.dismiss();
                                    Runnable runnable = tw7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!tw7Var.f2) {
                                    tw7Var.f2 = true;
                                    k95 k95Var = tw7Var.o2;
                                    if (k95Var != null) {
                                        k95Var.run();
                                    }
                                }
                            }
                            shc shcVar3 = tw7Var.n2;
                            if (shcVar3 != null) {
                                shcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            q55 q55Var2 = (q55) obj;
                            tw7Var.c2 = false;
                            tw7Var.Y1.setLoading(false);
                            if (q55Var2 != null && !tw7Var.e2 && !tw7Var.I) {
                                tw7Var.Z1 = q55Var2;
                                tw7Var.t2 = true;
                                tw7Var.V0();
                                tw7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new shc(this) {
                public final tw7 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    tw7 tw7Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            if (str != null) {
                                tw7Var.c2 = false;
                                tw7Var.Y1.setLoading(false);
                                if (tw7Var.p2 != null && !c.N(str)) {
                                    tw7Var.p2.a(str);
                                    return;
                                }
                                return;
                            }
                            tw7Var.d2 = true;
                            return;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (tw7Var.d2) {
                                if (!bool.booleanValue()) {
                                    tw7Var.d2 = false;
                                    tw7Var.c2 = false;
                                    tw7Var.Y1.setLoading(false);
                                    if (tw7Var.Z1.m) {
                                        tw7Var.e2 = true;
                                        tw7Var.dismiss();
                                        shc shcVar = tw7Var.p2;
                                        if (shcVar != null) {
                                            shcVar.a("WALLET_SEND_UNCERTAIN");
                                            return;
                                        }
                                        return;
                                    }
                                    shc shcVar2 = tw7Var.p2;
                                    if (shcVar2 != null) {
                                        shcVar2.a("WALLET_SEND_FAILED");
                                        return;
                                    }
                                    return;
                                }
                                if (!tw7Var.e2) {
                                    tw7Var.e2 = true;
                                    tw7Var.d2 = false;
                                    tw7Var.c2 = false;
                                    tw7Var.dismiss();
                                    Runnable runnable = tw7Var.m2;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                                if (!tw7Var.f2) {
                                    tw7Var.f2 = true;
                                    k95 k95Var = tw7Var.o2;
                                    if (k95Var != null) {
                                        k95Var.run();
                                    }
                                }
                            }
                            shc shcVar3 = tw7Var.n2;
                            if (shcVar3 != null) {
                                shcVar3.a(bool);
                                return;
                            }
                            return;
                        default:
                            q55 q55Var2 = (q55) obj;
                            tw7Var.c2 = false;
                            tw7Var.Y1.setLoading(false);
                            if (q55Var2 != null && !tw7Var.e2 && !tw7Var.I) {
                                tw7Var.Z1 = q55Var2;
                                tw7Var.t2 = true;
                                tw7Var.V0();
                                tw7Var.t2 = false;
                                return;
                            }
                            return;
                    }
                }
            }, new pw7(this, (byte) 1));
        }
    }

    public final void W0() {
        pw7 pw7Var = this.k2;
        gl.r(pw7Var);
        int i = this.i2;
        if (i <= 0) {
            return;
        }
        gl.e3(pw7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void X0(Runnable runnable, shc shcVar, shc shcVar2) {
        this.m2 = runnable;
        this.n2 = shcVar;
        this.p2 = shcVar2;
    }

    public final void Y0(String str) {
        this.Y1.i(str, false, true);
    }

    public final void Z0(q55 q55Var) {
        this.Z1 = q55Var;
        Runnable runnable = this.a2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = gl.M(140.0f);
        TextView textView = this.W1;
        spannableStringBuilder.setSpan(new ee6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.b2 = 0L;
        this.a2 = this.R1.k(q55Var, new fw4(this, (byte) 23));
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
