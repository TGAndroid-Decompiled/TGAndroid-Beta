package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public abstract class b94 extends FrameLayout implements w6c, fg4 {
    public ValueAnimator H;
    public b24 I;
    public boolean J;
    public final n94 K;
    public final ep0 a;
    public final byte b;
    public final jda c;
    public final z84 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final a94 r;
    public final xfa s;
    public final View w;
    public float x;
    public boolean y;

    public b94(n94 n94Var, Context context, int i) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        z84 z84Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.K = n94Var;
        this.a = new ep0(0, this, k93.g, 200L, false);
        this.y = false;
        e8c e8cVar = f8c.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = d7c.wf;
        z6c z6cVar = n94Var.d2;
        boolean z = n94Var.l2;
        f8c.h(i4, z6cVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, cn.i1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (n94Var.y0) {
            f8c.h(d7c.tf, z6cVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, n94Var.f1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = cn.M(18.0f);
        if (z) {
            y = n94Var.t(0.06f);
        } else {
            y = n94Var.y(d7c.uf);
        }
        frameLayout.setBackground(d7c.Z(M, y));
        frameLayout.setClipToOutline(true);
        tk tkVar = s3d.a;
        frameLayout.setOutlineProvider(new q3d(0, cn.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, eff.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, eff.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        xfa xfaVar = new xfa((byte) 14, context, this);
        this.s = xfaVar;
        frameLayout.addView(xfaVar, eff.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        jda jdaVar = new jda();
        this.c = jdaVar;
        jdaVar.c(0, false, false);
        if (z) {
            y2 = n94Var.t(0.4f);
        } else {
            y2 = n94Var.y(d7c.vf);
        }
        jdaVar.a(y2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(jdaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final b94 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                b94 b94Var = this.b;
                switch (b) {
                    case 0:
                        a94 a94Var = b94Var.r;
                        z84 z84Var2 = b94Var.d;
                        if (b94Var.c.k == 1) {
                            z84Var2.setText("");
                            b94Var.b(null, false);
                            if (a94Var != null) {
                                a94Var.P1();
                                a94Var.R1(null);
                                a94Var.S1(true, true);
                            }
                            b94Var.f(false);
                            z84Var2.clearAnimation();
                            z84Var2.animate().translationX(0.0f).setInterpolator(k93.h).start();
                            b94Var.c(false);
                            return;
                        }
                        return;
                    default:
                        z84 z84Var3 = b94Var.d;
                        z84Var3.setText("");
                        b94Var.b(null, false);
                        a94 a94Var2 = b94Var.r;
                        if (a94Var2 != null) {
                            a94Var2.P1();
                            a94Var2.R1(null);
                            a94Var2.S1(true, true);
                        }
                        b94Var.f(false);
                        z84Var3.clearAnimation();
                        z84Var3.animate().translationX(0.0f).setInterpolator(k93.h).start();
                        b94Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, eff.e(36, 36, 51));
        z84 z84Var2 = new z84(this, context, i);
        this.d = z84Var2;
        z84Var2.setTextSize(1, 16.0f);
        if (z) {
            y3 = n94Var.t(0.45f);
        } else {
            y3 = n94Var.y(d7c.vf);
        }
        z84Var2.setHintTextColor(y3);
        if (z) {
            y4 = n94Var.t(0.8f);
        } else {
            y4 = n94Var.y(d7c.A6);
        }
        z84Var2.setTextColor(y4);
        z84Var2.setBackgroundDrawable(null);
        z84Var2.setPadding(0, 0, 0, 0);
        z84Var2.setMaxLines(1);
        z84Var2.setLines(1);
        z84Var2.setSingleLine(true);
        z84Var2.setImeOptions(268435459);
        z84Var2.setHint(uo6.M0(2131745398, null));
        f8c.l(z84Var2, 30, d7c.vi, z6cVar);
        z84Var2.setCursorSize(cn.M(20.0f));
        z84Var2.setCursorWidth(1.5f);
        z84Var2.setTranslationY(cn.M(-2.0f));
        xfaVar.addView(z84Var2, eff.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        z84Var2.addTextChangedListener(new d7(this, (byte) 21));
        if (n94Var.y0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = y50.e(context, 2131231236);
            b8c p = f8c.p(d7c.tf, d7c.uf);
            z84Var = z84Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            f8c.k(this, e, p.a, p.b, 4, 0.0f, z6cVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            xfaVar.addView(view3, eff.e(18, -1, 3));
        } else {
            z84Var = z84Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i5 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i5, z6cVar), 1, cn.M(15.0f));
        b8c M2 = f8c.M(i5);
        imageView2.setBackground(d0);
        f8c.j(imageView2, d0, null, M2, z6cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final b94 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                b94 b94Var = this.b;
                switch (b) {
                    case 0:
                        a94 a94Var = b94Var.r;
                        z84 z84Var22 = b94Var.d;
                        if (b94Var.c.k == 1) {
                            z84Var22.setText("");
                            b94Var.b(null, false);
                            if (a94Var != null) {
                                a94Var.P1();
                                a94Var.R1(null);
                                a94Var.S1(true, true);
                            }
                            b94Var.f(false);
                            z84Var22.clearAnimation();
                            z84Var22.animate().translationX(0.0f).setInterpolator(k93.h).start();
                            b94Var.c(false);
                            return;
                        }
                        return;
                    default:
                        z84 z84Var3 = b94Var.d;
                        z84Var3.setText("");
                        b94Var.b(null, false);
                        a94 a94Var2 = b94Var.r;
                        if (a94Var2 != null) {
                            a94Var2.P1();
                            a94Var2.R1(null);
                            a94Var2.S1(true, true);
                        }
                        b94Var.f(false);
                        z84Var3.clearAnimation();
                        z84Var3.animate().translationX(0.0f).setInterpolator(k93.h).start();
                        b94Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, eff.e(36, 36, 53));
        if (i == 1 && (!n94Var.g2 || !yuc.h(yuc.w0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        a94 a94Var = new a94(this, context, i3, n94Var.d2, i);
        this.r = a94Var;
        a94Var.H3 = z;
        TextPaint paint = z84Var.getPaint();
        a94Var.setDontOccupyWidth(cn.M(f) + ((int) paint.measureText(((Object) z84Var.getHint()) + "")));
        if (n94Var.y0) {
            f8c.i(a94Var, f8c.p(d7c.tf, d7c.uf), z6cVar);
        }
        a94Var.setOnScrollIntoOccupiedWidth(new cxc(this) {
            public final b94 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                b94 b94Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        b94Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        b94Var.c(z2);
                        b94Var.g(false);
                        return;
                    default:
                        glb glbVar = (glb) obj;
                        n94 n94Var2 = b94Var.K;
                        a94 a94Var2 = b94Var.r;
                        if (glbVar == null) {
                            b94Var.c(false);
                            a94Var2.R1(null);
                            n94Var2.s0.d.setText("");
                            n94Var2.m0.g1(0, 0);
                            return;
                        } else if (a94Var2.getSelectedCategory() == glbVar) {
                            b94Var.b(null, false);
                            a94Var2.R1(null);
                            return;
                        } else {
                            b94Var.b(glbVar.a, false);
                            a94Var2.R1(glbVar);
                            return;
                        }
                }
            }
        });
        a94Var.setOnTouchListener(new j84(this, (byte) 1));
        a94Var.setOnCategoryClick(new cxc(this) {
            public final b94 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                b94 b94Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        b94Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        b94Var.c(z2);
                        b94Var.g(false);
                        return;
                    default:
                        glb glbVar = (glb) obj;
                        n94 n94Var2 = b94Var.K;
                        a94 a94Var2 = b94Var.r;
                        if (glbVar == null) {
                            b94Var.c(false);
                            a94Var2.R1(null);
                            n94Var2.s0.d.setText("");
                            n94Var2.m0.g1(0, 0);
                            return;
                        } else if (a94Var2.getSelectedCategory() == glbVar) {
                            b94Var.b(null, false);
                            a94Var2.R1(null);
                            return;
                        } else {
                            b94Var.b(glbVar.a, false);
                            a94Var2.R1(glbVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(a94Var, eff.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        cn.x1(this.d);
    }

    public final void b(String str, boolean z) {
        n94 n94Var = this.K;
        byte b = this.b;
        if (b == 0) {
            i94 i94Var = n94Var.D0;
            h94 h94Var = i94Var.S;
            n94 n94Var2 = i94Var.U;
            a74 a74Var = n94Var2.K0;
            x64 x64Var = n94Var2.H0;
            if (i94Var.P != 0) {
                ConnectionsManager.getInstance(n94Var2.g1).cancelRequest(i94Var.P, true);
                i94Var.P = 0;
            }
            if (TextUtils.isEmpty(str)) {
                i94Var.R = null;
                i94Var.I.clear();
                i94Var.L.clear();
                i94Var.O = new ArrayList();
                zn9 adapter = x64Var.getAdapter();
                f94 f94Var = n94Var2.C0;
                if (adapter != f94Var) {
                    x64Var.setAdapter(f94Var);
                }
                i94Var.d = 0L;
                n94Var2.a.a(false, true);
                i94Var.f();
                a74Var.d(false);
            } else {
                i94Var.R = str.toLowerCase();
                a74Var.d(true);
            }
            cn.r(h94Var);
            cn.h3(h94Var, 300L);
        } else if (b == 1) {
            n94Var.W.E(str, z);
        } else if (b == 2) {
            n94Var.n0.G(str, z);
        }
    }

    public final void c(boolean z) {
        float f;
        if (z == this.y) {
            return;
        }
        this.y = z;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.x;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new av1(this, (byte) 29));
        this.H.setDuration(120L);
        this.H.setInterpolator(k93.h);
        this.H.start();
    }

    public final void d(boolean z) {
        this.J = z;
        if (z) {
            this.c.b(2);
        } else {
            g(true);
        }
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public final void f(boolean z) {
        b24 b24Var = this.I;
        if (z) {
            if (b24Var == null) {
                b24 b24Var2 = new b24(this, (byte) 13);
                this.I = b24Var2;
                cn.h3(b24Var2, 340L);
                return;
            }
            return;
        }
        if (b24Var != null) {
            cn.r(b24Var);
            this.I = null;
        }
        cn.T3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.J;
        z84 z84Var = this.d;
        a94 a94Var = this.r;
        if (z2 && ((z84Var.length() != 0 || (a94Var != null && a94Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (z84Var.length() <= 0 && (a94Var == null || a94Var.z3 <= 0.5f || (!a94Var.u3 && a94Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.c.b(i);
        this.J = false;
    }

    @Override
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.K.y(d7c.vi));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        int i2;
        if (i == 0) {
            View view = this.e;
            view.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            view.setVisibility(i2);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void u0(float f, int i) {
    }
}
