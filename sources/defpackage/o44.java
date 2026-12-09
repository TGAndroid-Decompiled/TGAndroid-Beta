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
public abstract class o44 extends FrameLayout implements fwb, ab4 {
    public ValueAnimator E;
    public ux3 F;
    public boolean G;
    public final a54 H;
    public final nn0 a;
    public final byte b;
    public final b4a c;
    public final m44 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final n44 r;
    public final pu s;
    public final View w;
    public float x;
    public boolean y;

    public o44(a54 a54Var, Context context, int i) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        m44 m44Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.H = a54Var;
        this.a = new nn0(0, this, t63.g, 200L, false);
        this.y = false;
        kxb kxbVar = lxb.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = nwb.Cf;
        iwb iwbVar = a54Var.a2;
        boolean z = a54Var.j2;
        lxb.h(i4, iwbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, bm.h1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (a54Var.v0) {
            lxb.h(nwb.zf, iwbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, a54Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = bm.M(18.0f);
        if (z) {
            y = a54Var.u(0.06f);
        } else {
            y = a54Var.y(nwb.Af);
        }
        frameLayout.setBackground(nwb.b0(M, y));
        frameLayout.setClipToOutline(true);
        sj sjVar = qqc.a;
        frameLayout.setOutlineProvider(new oqc(0, bm.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, k1f.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, k1f.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        pu puVar = new pu((byte) 13, context, this);
        this.s = puVar;
        frameLayout.addView(puVar, k1f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        b4a b4aVar = new b4a();
        this.c = b4aVar;
        b4aVar.c(0, false, false);
        if (z) {
            y2 = a54Var.u(0.4f);
        } else {
            y2 = a54Var.y(nwb.Bf);
        }
        b4aVar.a(y2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(b4aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final o44 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                o44 o44Var = this.b;
                switch (b) {
                    case 0:
                        n44 n44Var = o44Var.r;
                        m44 m44Var2 = o44Var.d;
                        if (o44Var.c.k == 1) {
                            m44Var2.setText("");
                            o44Var.b(null, false);
                            if (n44Var != null) {
                                n44Var.N1();
                                n44Var.P1(null);
                                n44Var.Q1(true, true);
                            }
                            o44Var.f(false);
                            m44Var2.clearAnimation();
                            m44Var2.animate().translationX(0.0f).setInterpolator(t63.h).start();
                            o44Var.c(false);
                            return;
                        }
                        return;
                    default:
                        m44 m44Var3 = o44Var.d;
                        m44Var3.setText("");
                        o44Var.b(null, false);
                        n44 n44Var2 = o44Var.r;
                        if (n44Var2 != null) {
                            n44Var2.N1();
                            n44Var2.P1(null);
                            n44Var2.Q1(true, true);
                        }
                        o44Var.f(false);
                        m44Var3.clearAnimation();
                        m44Var3.animate().translationX(0.0f).setInterpolator(t63.h).start();
                        o44Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, k1f.e(36, 36, 51));
        m44 m44Var2 = new m44(this, context, i);
        this.d = m44Var2;
        m44Var2.setTextSize(1, 16.0f);
        if (z) {
            y3 = a54Var.u(0.45f);
        } else {
            y3 = a54Var.y(nwb.Bf);
        }
        m44Var2.setHintTextColor(y3);
        if (z) {
            y4 = a54Var.u(0.8f);
        } else {
            y4 = a54Var.y(nwb.G6);
        }
        m44Var2.setTextColor(y4);
        m44Var2.setBackgroundDrawable(null);
        m44Var2.setPadding(0, 0, 0, 0);
        m44Var2.setMaxLines(1);
        m44Var2.setLines(1);
        m44Var2.setSingleLine(true);
        m44Var2.setImeOptions(268435459);
        m44Var2.setHint(kh6.M0(2131745500, null));
        lxb.l(m44Var2, 30, nwb.Bi, iwbVar);
        m44Var2.setCursorSize(bm.M(20.0f));
        m44Var2.setCursorWidth(1.5f);
        m44Var2.setTranslationY(bm.M(-2.0f));
        puVar.addView(m44Var2, k1f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        m44Var2.addTextChangedListener(new d7(this, (byte) 21));
        if (a54Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = k10.e(context, 2131231233);
            hxb p = lxb.p(nwb.zf, nwb.Af);
            m44Var = m44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            lxb.k(this, e, p.a, p.b, 4, 0.0f, iwbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            puVar.addView(view3, k1f.e(18, -1, 3));
        } else {
            m44Var = m44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i5 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i5, iwbVar), 1, bm.M(15.0f));
        hxb M2 = lxb.M(i5);
        imageView2.setBackground(f0);
        lxb.j(imageView2, f0, null, M2, iwbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final o44 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                o44 o44Var = this.b;
                switch (b) {
                    case 0:
                        n44 n44Var = o44Var.r;
                        m44 m44Var22 = o44Var.d;
                        if (o44Var.c.k == 1) {
                            m44Var22.setText("");
                            o44Var.b(null, false);
                            if (n44Var != null) {
                                n44Var.N1();
                                n44Var.P1(null);
                                n44Var.Q1(true, true);
                            }
                            o44Var.f(false);
                            m44Var22.clearAnimation();
                            m44Var22.animate().translationX(0.0f).setInterpolator(t63.h).start();
                            o44Var.c(false);
                            return;
                        }
                        return;
                    default:
                        m44 m44Var3 = o44Var.d;
                        m44Var3.setText("");
                        o44Var.b(null, false);
                        n44 n44Var2 = o44Var.r;
                        if (n44Var2 != null) {
                            n44Var2.N1();
                            n44Var2.P1(null);
                            n44Var2.Q1(true, true);
                        }
                        o44Var.f(false);
                        m44Var3.clearAnimation();
                        m44Var3.animate().translationX(0.0f).setInterpolator(t63.h).start();
                        o44Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, k1f.e(36, 36, 53));
        if (i == 1 && (!a54Var.d2 || !njc.h(njc.t0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        n44 n44Var = new n44(this, context, i3, a54Var.a2, i);
        this.r = n44Var;
        n44Var.F3 = z;
        TextPaint paint = m44Var.getPaint();
        n44Var.setDontOccupyWidth(bm.M(f) + ((int) paint.measureText(((Object) m44Var.getHint()) + "")));
        if (a54Var.v0) {
            lxb.i(n44Var, lxb.p(nwb.zf, nwb.Af), iwbVar);
        }
        n44Var.setOnScrollIntoOccupiedWidth(new glc(this) {
            public final o44 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                o44 o44Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        o44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        o44Var.c(z2);
                        o44Var.g(false);
                        return;
                    default:
                        bbb bbbVar = (bbb) obj;
                        a54 a54Var2 = o44Var.H;
                        n44 n44Var2 = o44Var.r;
                        if (bbbVar == null) {
                            o44Var.c(false);
                            n44Var2.P1(null);
                            a54Var2.p0.d.setText("");
                            a54Var2.j0.g1(0, 0);
                            return;
                        } else if (n44Var2.getSelectedCategory() == bbbVar) {
                            o44Var.b(null, false);
                            n44Var2.P1(null);
                            return;
                        } else {
                            o44Var.b(bbbVar.a, false);
                            n44Var2.P1(bbbVar);
                            return;
                        }
                }
            }
        });
        n44Var.setOnTouchListener(new w34(this, (byte) 1));
        n44Var.setOnCategoryClick(new glc(this) {
            public final o44 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                o44 o44Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        o44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        o44Var.c(z2);
                        o44Var.g(false);
                        return;
                    default:
                        bbb bbbVar = (bbb) obj;
                        a54 a54Var2 = o44Var.H;
                        n44 n44Var2 = o44Var.r;
                        if (bbbVar == null) {
                            o44Var.c(false);
                            n44Var2.P1(null);
                            a54Var2.p0.d.setText("");
                            a54Var2.j0.g1(0, 0);
                            return;
                        } else if (n44Var2.getSelectedCategory() == bbbVar) {
                            o44Var.b(null, false);
                            n44Var2.P1(null);
                            return;
                        } else {
                            o44Var.b(bbbVar.a, false);
                            n44Var2.P1(bbbVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(n44Var, k1f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        bm.w1(this.d);
    }

    public final void b(String str, boolean z) {
        a54 a54Var = this.H;
        byte b = this.b;
        if (b == 0) {
            v44 v44Var = a54Var.A0;
            u44 u44Var = v44Var.P;
            a54 a54Var2 = v44Var.R;
            m24 m24Var = a54Var2.H0;
            j24 j24Var = a54Var2.E0;
            if (v44Var.M != 0) {
                ConnectionsManager.getInstance(a54Var2.d1).cancelRequest(v44Var.M, true);
                v44Var.M = 0;
            }
            if (TextUtils.isEmpty(str)) {
                v44Var.O = null;
                v44Var.F.clear();
                v44Var.I.clear();
                v44Var.L = new ArrayList();
                mf9 adapter = j24Var.getAdapter();
                s44 s44Var = a54Var2.z0;
                if (adapter != s44Var) {
                    j24Var.setAdapter(s44Var);
                }
                v44Var.d = 0L;
                a54Var2.a.a(false, true);
                v44Var.f();
                m24Var.d(false);
            } else {
                v44Var.O = str.toLowerCase();
                m24Var.d(true);
            }
            bm.r(u44Var);
            bm.g3(u44Var, 300L);
        } else if (b == 1) {
            a54Var.T.E(str, z);
        } else if (b == 2) {
            a54Var.k0.G(str, z);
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
        ofFloat.addUpdateListener(new eq1(this, (byte) 29));
        this.E.setDuration(120L);
        this.E.setInterpolator(t63.h);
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
        ux3 ux3Var = this.F;
        if (z) {
            if (ux3Var == null) {
                ux3 ux3Var2 = new ux3(this, (byte) 11);
                this.F = ux3Var2;
                bm.g3(ux3Var2, 340L);
                return;
            }
            return;
        }
        if (ux3Var != null) {
            bm.r(ux3Var);
            this.F = null;
        }
        bm.S3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.G;
        m44 m44Var = this.d;
        n44 n44Var = this.r;
        if (z2 && ((m44Var.length() != 0 || (n44Var != null && n44Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (m44Var.length() <= 0 && (n44Var == null || n44Var.x3 <= 0.5f || (!n44Var.s3 && n44Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.c.b(i);
        this.G = false;
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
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
            this.d.setCursorColor(this.H.y(nwb.Bi));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
