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
public abstract class l24 extends FrameLayout implements hqb, b94 {
    public ValueAnimator E;
    public uw3 F;
    public boolean G;
    public final x24 H;
    public final fm0 a;
    public final byte b;
    public final ny9 c;
    public final j24 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final k24 r;
    public final st s;
    public final View w;
    public float x;
    public boolean y;

    public l24(x24 x24Var, Context context, int i) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        j24 j24Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.H = x24Var;
        this.a = new fm0(0, this, t43.g, 200L, false);
        this.y = false;
        mrb mrbVar = nrb.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = pqb.Cf;
        kqb kqbVar = x24Var.a2;
        boolean z = x24Var.j2;
        nrb.h(i4, kqbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, gl.f1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (x24Var.v0) {
            nrb.h(pqb.zf, kqbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, x24Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = gl.M(18.0f);
        if (z) {
            y = x24Var.u(0.06f);
        } else {
            y = x24Var.y(pqb.Af);
        }
        frameLayout.setBackground(pqb.b0(M, y));
        frameLayout.setClipToOutline(true);
        xi xiVar = pkc.a;
        frameLayout.setOutlineProvider(new nkc(0, gl.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, que.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, que.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        st stVar = new st((byte) 13, context, this);
        this.s = stVar;
        frameLayout.addView(stVar, que.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ny9 ny9Var = new ny9();
        this.c = ny9Var;
        ny9Var.c(0, false, false);
        if (z) {
            y2 = x24Var.u(0.4f);
        } else {
            y2 = x24Var.y(pqb.Bf);
        }
        ny9Var.a(y2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(ny9Var);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final l24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                l24 l24Var = this.b;
                switch (b) {
                    case 0:
                        k24 k24Var = l24Var.r;
                        j24 j24Var2 = l24Var.d;
                        if (l24Var.c.k == 1) {
                            j24Var2.setText("");
                            l24Var.b(null, false);
                            if (k24Var != null) {
                                k24Var.J1();
                                k24Var.L1(null);
                                k24Var.M1(true, true);
                            }
                            l24Var.f(false);
                            j24Var2.clearAnimation();
                            j24Var2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            l24Var.c(false);
                            return;
                        }
                        return;
                    default:
                        j24 j24Var3 = l24Var.d;
                        j24Var3.setText("");
                        l24Var.b(null, false);
                        k24 k24Var2 = l24Var.r;
                        if (k24Var2 != null) {
                            k24Var2.J1();
                            k24Var2.L1(null);
                            k24Var2.M1(true, true);
                        }
                        l24Var.f(false);
                        j24Var3.clearAnimation();
                        j24Var3.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        l24Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, que.e(36, 36, 51));
        j24 j24Var2 = new j24(this, context, i);
        this.d = j24Var2;
        j24Var2.setTextSize(1, 16.0f);
        if (z) {
            y3 = x24Var.u(0.45f);
        } else {
            y3 = x24Var.y(pqb.Bf);
        }
        j24Var2.setHintTextColor(y3);
        if (z) {
            y4 = x24Var.u(0.8f);
        } else {
            y4 = x24Var.y(pqb.G6);
        }
        j24Var2.setTextColor(y4);
        j24Var2.setBackgroundDrawable(null);
        j24Var2.setPadding(0, 0, 0, 0);
        j24Var2.setMaxLines(1);
        j24Var2.setLines(1);
        j24Var2.setSingleLine(true);
        j24Var2.setImeOptions(268435459);
        j24Var2.setHint(sc6.M0(2131745556, null));
        nrb.l(j24Var2, 30, pqb.Di, kqbVar);
        j24Var2.setCursorSize(gl.M(20.0f));
        j24Var2.setCursorWidth(1.5f);
        j24Var2.setTranslationY(gl.M(-2.0f));
        stVar.addView(j24Var2, que.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        j24Var2.addTextChangedListener(new b7(this, (byte) 21));
        if (x24Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = b00.e(context, 2131231233);
            jrb p = nrb.p(pqb.zf, pqb.Af);
            j24Var = j24Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            nrb.k(this, e, p.a, p.b, 4, 0.0f, kqbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            stVar.addView(view3, que.e(18, -1, 3));
        } else {
            j24Var = j24Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i5 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i5, kqbVar), 1, gl.M(15.0f));
        jrb M2 = nrb.M(i5);
        imageView2.setBackground(f0);
        nrb.j(imageView2, f0, null, M2, kqbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final l24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                l24 l24Var = this.b;
                switch (b) {
                    case 0:
                        k24 k24Var = l24Var.r;
                        j24 j24Var22 = l24Var.d;
                        if (l24Var.c.k == 1) {
                            j24Var22.setText("");
                            l24Var.b(null, false);
                            if (k24Var != null) {
                                k24Var.J1();
                                k24Var.L1(null);
                                k24Var.M1(true, true);
                            }
                            l24Var.f(false);
                            j24Var22.clearAnimation();
                            j24Var22.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            l24Var.c(false);
                            return;
                        }
                        return;
                    default:
                        j24 j24Var3 = l24Var.d;
                        j24Var3.setText("");
                        l24Var.b(null, false);
                        k24 k24Var2 = l24Var.r;
                        if (k24Var2 != null) {
                            k24Var2.J1();
                            k24Var2.L1(null);
                            k24Var2.M1(true, true);
                        }
                        l24Var.f(false);
                        j24Var3.clearAnimation();
                        j24Var3.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        l24Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, que.e(36, 36, 53));
        if (i == 1 && (!x24Var.d2 || !pdc.h(pdc.t0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        k24 k24Var = new k24(this, context, i3, x24Var.a2, i);
        this.r = k24Var;
        k24Var.E3 = z;
        TextPaint paint = j24Var.getPaint();
        k24Var.setDontOccupyWidth(gl.M(f) + ((int) paint.measureText(((Object) j24Var.getHint()) + "")));
        if (x24Var.v0) {
            nrb.i(k24Var, nrb.p(pqb.zf, pqb.Af), kqbVar);
        }
        k24Var.setOnScrollIntoOccupiedWidth(new gfc(this) {
            public final l24 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                l24 l24Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        l24Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        l24Var.c(z2);
                        l24Var.g(false);
                        return;
                    default:
                        f5b f5bVar = (f5b) obj;
                        x24 x24Var2 = l24Var.H;
                        k24 k24Var2 = l24Var.r;
                        if (f5bVar == null) {
                            l24Var.c(false);
                            k24Var2.L1(null);
                            x24Var2.p0.d.setText("");
                            x24Var2.j0.g1(0, 0);
                            return;
                        } else if (k24Var2.getSelectedCategory() == f5bVar) {
                            l24Var.b(null, false);
                            k24Var2.L1(null);
                            return;
                        } else {
                            l24Var.b(f5bVar.a, false);
                            k24Var2.L1(f5bVar);
                            return;
                        }
                }
            }
        });
        k24Var.setOnTouchListener(new t14(this, (byte) 1));
        k24Var.setOnCategoryClick(new gfc(this) {
            public final l24 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                l24 l24Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        l24Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        l24Var.c(z2);
                        l24Var.g(false);
                        return;
                    default:
                        f5b f5bVar = (f5b) obj;
                        x24 x24Var2 = l24Var.H;
                        k24 k24Var2 = l24Var.r;
                        if (f5bVar == null) {
                            l24Var.c(false);
                            k24Var2.L1(null);
                            x24Var2.p0.d.setText("");
                            x24Var2.j0.g1(0, 0);
                            return;
                        } else if (k24Var2.getSelectedCategory() == f5bVar) {
                            l24Var.b(null, false);
                            k24Var2.L1(null);
                            return;
                        } else {
                            l24Var.b(f5bVar.a, false);
                            k24Var2.L1(f5bVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(k24Var, que.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        gl.u1(this.d);
    }

    public final void b(String str, boolean z) {
        x24 x24Var = this.H;
        byte b = this.b;
        if (b == 0) {
            s24 s24Var = x24Var.A0;
            r24 r24Var = s24Var.P;
            x24 x24Var2 = s24Var.R;
            j04 j04Var = x24Var2.H0;
            f04 f04Var = x24Var2.E0;
            if (s24Var.M != 0) {
                ConnectionsManager.getInstance(x24Var2.d1).cancelRequest(s24Var.M, true);
                s24Var.M = 0;
            }
            if (TextUtils.isEmpty(str)) {
                s24Var.O = null;
                s24Var.F.clear();
                s24Var.I.clear();
                s24Var.L = new ArrayList();
                r99 adapter = f04Var.getAdapter();
                p24 p24Var = x24Var2.z0;
                if (adapter != p24Var) {
                    f04Var.setAdapter(p24Var);
                }
                s24Var.d = 0L;
                x24Var2.a.a(false, true);
                s24Var.f();
                j04Var.d(false);
            } else {
                s24Var.O = str.toLowerCase();
                j04Var.d(true);
            }
            gl.r(r24Var);
            gl.e3(r24Var, 300L);
        } else if (b == 1) {
            x24Var.T.E(str, z);
        } else if (b == 2) {
            x24Var.k0.G(str, z);
        }
    }

    public final void c(boolean z) {
        float f;
        if (z == this.y) {
            return;
        }
        this.y = z;
        ValueAnimator valueAnimator = this.E;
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
        this.E = ofFloat;
        ofFloat.addUpdateListener(new dz1(this, (byte) 25));
        this.E.setDuration(120L);
        this.E.setInterpolator(t43.h);
        this.E.start();
    }

    public final void d(boolean z) {
        this.G = z;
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
        uw3 uw3Var = this.F;
        if (z) {
            if (uw3Var == null) {
                uw3 uw3Var2 = new uw3(this, (byte) 7);
                this.F = uw3Var2;
                gl.e3(uw3Var2, 340L);
                return;
            }
            return;
        }
        if (uw3Var != null) {
            gl.r(uw3Var);
            this.F = null;
        }
        gl.Q3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.G;
        j24 j24Var = this.d;
        k24 k24Var = this.r;
        if (z2 && ((j24Var.length() != 0 || (k24Var != null && k24Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (j24Var.length() <= 0 && (k24Var == null || k24Var.w3 <= 0.5f || (!k24Var.r3 && k24Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.c.b(i);
        this.G = false;
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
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
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.H.y(pqb.Di));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
