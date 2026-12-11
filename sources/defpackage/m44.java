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
public abstract class m44 extends FrameLayout implements bwb, za4 {
    public ValueAnimator E;
    public fy3 F;
    public boolean G;
    public final y44 H;
    public final on0 a;
    public final byte b;
    public final s3a c;
    public final k44 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final l44 r;
    public final f6a s;
    public final View w;
    public float x;
    public boolean y;

    public m44(y44 y44Var, Context context, int i) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        k44 k44Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.H = y44Var;
        this.a = new on0(0, this, r63.g, 200L, false);
        this.y = false;
        gxb gxbVar = hxb.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = jwb.Cf;
        ewb ewbVar = y44Var.a2;
        boolean z = y44Var.j2;
        hxb.h(i4, ewbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, am.h1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (y44Var.v0) {
            hxb.h(jwb.zf, ewbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, y44Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = am.M(18.0f);
        if (z) {
            y = y44Var.u(0.06f);
        } else {
            y = y44Var.y(jwb.Af);
        }
        frameLayout.setBackground(jwb.b0(M, y));
        frameLayout.setClipToOutline(true);
        rj rjVar = gqc.a;
        frameLayout.setOutlineProvider(new eqc(0, am.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, b1f.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, b1f.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        f6a f6aVar = new f6a((byte) 14, context, this);
        this.s = f6aVar;
        frameLayout.addView(f6aVar, b1f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        s3a s3aVar = new s3a();
        this.c = s3aVar;
        s3aVar.c(0, false, false);
        if (z) {
            y2 = y44Var.u(0.4f);
        } else {
            y2 = y44Var.y(jwb.Bf);
        }
        s3aVar.a(y2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(s3aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final m44 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m44 m44Var = this.b;
                switch (b) {
                    case 0:
                        l44 l44Var = m44Var.r;
                        k44 k44Var2 = m44Var.d;
                        if (m44Var.c.k == 1) {
                            k44Var2.setText("");
                            m44Var.b(null, false);
                            if (l44Var != null) {
                                l44Var.N1();
                                l44Var.P1(null);
                                l44Var.Q1(true, true);
                            }
                            m44Var.f(false);
                            k44Var2.clearAnimation();
                            k44Var2.animate().translationX(0.0f).setInterpolator(r63.h).start();
                            m44Var.c(false);
                            return;
                        }
                        return;
                    default:
                        k44 k44Var3 = m44Var.d;
                        k44Var3.setText("");
                        m44Var.b(null, false);
                        l44 l44Var2 = m44Var.r;
                        if (l44Var2 != null) {
                            l44Var2.N1();
                            l44Var2.P1(null);
                            l44Var2.Q1(true, true);
                        }
                        m44Var.f(false);
                        k44Var3.clearAnimation();
                        k44Var3.animate().translationX(0.0f).setInterpolator(r63.h).start();
                        m44Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, b1f.e(36, 36, 51));
        k44 k44Var2 = new k44(this, context, i);
        this.d = k44Var2;
        k44Var2.setTextSize(1, 16.0f);
        if (z) {
            y3 = y44Var.u(0.45f);
        } else {
            y3 = y44Var.y(jwb.Bf);
        }
        k44Var2.setHintTextColor(y3);
        if (z) {
            y4 = y44Var.u(0.8f);
        } else {
            y4 = y44Var.y(jwb.G6);
        }
        k44Var2.setTextColor(y4);
        k44Var2.setBackgroundDrawable(null);
        k44Var2.setPadding(0, 0, 0, 0);
        k44Var2.setMaxLines(1);
        k44Var2.setLines(1);
        k44Var2.setSingleLine(true);
        k44Var2.setImeOptions(268435459);
        k44Var2.setHint(jh6.M0(2131745492, null));
        hxb.l(k44Var2, 30, jwb.Bi, ewbVar);
        k44Var2.setCursorSize(am.M(20.0f));
        k44Var2.setCursorWidth(1.5f);
        k44Var2.setTranslationY(am.M(-2.0f));
        f6aVar.addView(k44Var2, b1f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        k44Var2.addTextChangedListener(new d7(this, (byte) 20));
        if (y44Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = j10.e(context, 2131231233);
            dxb p = hxb.p(jwb.zf, jwb.Af);
            k44Var = k44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            hxb.k(this, e, p.a, p.b, 4, 0.0f, ewbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            f6aVar.addView(view3, b1f.e(18, -1, 3));
        } else {
            k44Var = k44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i5 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i5, ewbVar), 1, am.M(15.0f));
        dxb M2 = hxb.M(i5);
        imageView2.setBackground(f0);
        hxb.j(imageView2, f0, null, M2, ewbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final m44 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                m44 m44Var = this.b;
                switch (b) {
                    case 0:
                        l44 l44Var = m44Var.r;
                        k44 k44Var22 = m44Var.d;
                        if (m44Var.c.k == 1) {
                            k44Var22.setText("");
                            m44Var.b(null, false);
                            if (l44Var != null) {
                                l44Var.N1();
                                l44Var.P1(null);
                                l44Var.Q1(true, true);
                            }
                            m44Var.f(false);
                            k44Var22.clearAnimation();
                            k44Var22.animate().translationX(0.0f).setInterpolator(r63.h).start();
                            m44Var.c(false);
                            return;
                        }
                        return;
                    default:
                        k44 k44Var3 = m44Var.d;
                        k44Var3.setText("");
                        m44Var.b(null, false);
                        l44 l44Var2 = m44Var.r;
                        if (l44Var2 != null) {
                            l44Var2.N1();
                            l44Var2.P1(null);
                            l44Var2.Q1(true, true);
                        }
                        m44Var.f(false);
                        k44Var3.clearAnimation();
                        k44Var3.animate().translationX(0.0f).setInterpolator(r63.h).start();
                        m44Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, b1f.e(36, 36, 53));
        if (i == 1 && (!y44Var.d2 || !djc.h(djc.t0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        l44 l44Var = new l44(this, context, i3, y44Var.a2, i);
        this.r = l44Var;
        l44Var.F3 = z;
        TextPaint paint = k44Var.getPaint();
        l44Var.setDontOccupyWidth(am.M(f) + ((int) paint.measureText(((Object) k44Var.getHint()) + "")));
        if (y44Var.v0) {
            hxb.i(l44Var, hxb.p(jwb.zf, jwb.Af), ewbVar);
        }
        l44Var.setOnScrollIntoOccupiedWidth(new xkc(this) {
            public final m44 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                m44 m44Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        m44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        m44Var.c(z2);
                        m44Var.g(false);
                        return;
                    default:
                        xab xabVar = (xab) obj;
                        y44 y44Var2 = m44Var.H;
                        l44 l44Var2 = m44Var.r;
                        if (xabVar == null) {
                            m44Var.c(false);
                            l44Var2.P1(null);
                            y44Var2.p0.d.setText("");
                            y44Var2.j0.g1(0, 0);
                            return;
                        } else if (l44Var2.getSelectedCategory() == xabVar) {
                            m44Var.b(null, false);
                            l44Var2.P1(null);
                            return;
                        } else {
                            m44Var.b(xabVar.a, false);
                            l44Var2.P1(xabVar);
                            return;
                        }
                }
            }
        });
        l44Var.setOnTouchListener(new u34(this, (byte) 1));
        l44Var.setOnCategoryClick(new xkc(this) {
            public final m44 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                m44 m44Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        m44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        m44Var.c(z2);
                        m44Var.g(false);
                        return;
                    default:
                        xab xabVar = (xab) obj;
                        y44 y44Var2 = m44Var.H;
                        l44 l44Var2 = m44Var.r;
                        if (xabVar == null) {
                            m44Var.c(false);
                            l44Var2.P1(null);
                            y44Var2.p0.d.setText("");
                            y44Var2.j0.g1(0, 0);
                            return;
                        } else if (l44Var2.getSelectedCategory() == xabVar) {
                            m44Var.b(null, false);
                            l44Var2.P1(null);
                            return;
                        } else {
                            m44Var.b(xabVar.a, false);
                            l44Var2.P1(xabVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(l44Var, b1f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        am.w1(this.d);
    }

    public final void b(String str, boolean z) {
        y44 y44Var = this.H;
        byte b = this.b;
        if (b == 0) {
            t44 t44Var = y44Var.A0;
            s44 s44Var = t44Var.P;
            y44 y44Var2 = t44Var.R;
            k24 k24Var = y44Var2.H0;
            h24 h24Var = y44Var2.E0;
            if (t44Var.M != 0) {
                ConnectionsManager.getInstance(y44Var2.d1).cancelRequest(t44Var.M, true);
                t44Var.M = 0;
            }
            if (TextUtils.isEmpty(str)) {
                t44Var.O = null;
                t44Var.F.clear();
                t44Var.I.clear();
                t44Var.L = new ArrayList();
                df9 adapter = h24Var.getAdapter();
                q44 q44Var = y44Var2.z0;
                if (adapter != q44Var) {
                    h24Var.setAdapter(q44Var);
                }
                t44Var.d = 0L;
                y44Var2.a.a(false, true);
                t44Var.f();
                k24Var.d(false);
            } else {
                t44Var.O = str.toLowerCase();
                k24Var.d(true);
            }
            am.r(s44Var);
            am.g3(s44Var, 300L);
        } else if (b == 1) {
            y44Var.T.E(str, z);
        } else if (b == 2) {
            y44Var.k0.G(str, z);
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
        ofFloat.addUpdateListener(new h02(this, (byte) 27));
        this.E.setDuration(120L);
        this.E.setInterpolator(r63.h);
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
        fy3 fy3Var = this.F;
        if (z) {
            if (fy3Var == null) {
                fy3 fy3Var2 = new fy3(this, (byte) 9);
                this.F = fy3Var2;
                am.g3(fy3Var2, 340L);
                return;
            }
            return;
        }
        if (fy3Var != null) {
            am.r(fy3Var);
            this.F = null;
        }
        am.S3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.G;
        k44 k44Var = this.d;
        l44 l44Var = this.r;
        if (z2 && ((k44Var.length() != 0 || (l44Var != null && l44Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (k44Var.length() <= 0 && (l44Var == null || l44Var.x3 <= 0.5f || (!l44Var.s3 && l44Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.c.b(i);
        this.G = false;
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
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
            this.d.setCursorColor(this.H.y(jwb.Bi));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void I(float f, int i) {
    }
}
