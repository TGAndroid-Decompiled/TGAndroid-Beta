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
public abstract class d54 extends FrameLayout implements xxb, qb4 {
    public ValueAnimator E;
    public wy3 F;
    public boolean G;
    public final p54 H;
    public final on0 a;
    public final byte b;
    public final b5a c;
    public final b54 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final c54 r;
    public final n7a s;
    public final View w;
    public float x;
    public boolean y;

    public d54(p54 p54Var, Context context, int i) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        b54 b54Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.H = p54Var;
        this.a = new on0(0, this, f73.g, 200L, false);
        this.y = false;
        fzb fzbVar = gzb.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = eyb.wf;
        ayb aybVar = p54Var.a2;
        boolean z = p54Var.j2;
        gzb.h(i4, aybVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, bm.h1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (p54Var.v0) {
            gzb.h(eyb.tf, aybVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, p54Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = bm.M(18.0f);
        if (z) {
            y = p54Var.t(0.06f);
        } else {
            y = p54Var.y(eyb.uf);
        }
        frameLayout.setBackground(eyb.Y(M, y));
        frameLayout.setClipToOutline(true);
        sj sjVar = jsc.a;
        frameLayout.setOutlineProvider(new hsc(0, bm.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, j3f.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, j3f.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        n7a n7aVar = new n7a((byte) 14, context, this);
        this.s = n7aVar;
        frameLayout.addView(n7aVar, j3f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        b5a b5aVar = new b5a();
        this.c = b5aVar;
        b5aVar.c(0, false, false);
        if (z) {
            y2 = p54Var.t(0.4f);
        } else {
            y2 = p54Var.y(eyb.vf);
        }
        b5aVar.a(y2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(b5aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final d54 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                d54 d54Var = this.b;
                switch (b) {
                    case 0:
                        c54 c54Var = d54Var.r;
                        b54 b54Var2 = d54Var.d;
                        if (d54Var.c.k == 1) {
                            b54Var2.setText("");
                            d54Var.b(null, false);
                            if (c54Var != null) {
                                c54Var.N1();
                                c54Var.P1(null);
                                c54Var.Q1(true, true);
                            }
                            d54Var.f(false);
                            b54Var2.clearAnimation();
                            b54Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            d54Var.c(false);
                            return;
                        }
                        return;
                    default:
                        b54 b54Var3 = d54Var.d;
                        b54Var3.setText("");
                        d54Var.b(null, false);
                        c54 c54Var2 = d54Var.r;
                        if (c54Var2 != null) {
                            c54Var2.N1();
                            c54Var2.P1(null);
                            c54Var2.Q1(true, true);
                        }
                        d54Var.f(false);
                        b54Var3.clearAnimation();
                        b54Var3.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        d54Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, j3f.e(36, 36, 51));
        b54 b54Var2 = new b54(this, context, i);
        this.d = b54Var2;
        b54Var2.setTextSize(1, 16.0f);
        if (z) {
            y3 = p54Var.t(0.45f);
        } else {
            y3 = p54Var.y(eyb.vf);
        }
        b54Var2.setHintTextColor(y3);
        if (z) {
            y4 = p54Var.t(0.8f);
        } else {
            y4 = p54Var.y(eyb.A6);
        }
        b54Var2.setTextColor(y4);
        b54Var2.setBackgroundDrawable(null);
        b54Var2.setPadding(0, 0, 0, 0);
        b54Var2.setMaxLines(1);
        b54Var2.setLines(1);
        b54Var2.setSingleLine(true);
        b54Var2.setImeOptions(268435459);
        b54Var2.setHint(ii6.M0(2131745476, null));
        gzb.l(b54Var2, 30, eyb.vi, aybVar);
        b54Var2.setCursorSize(bm.M(20.0f));
        b54Var2.setCursorWidth(1.5f);
        b54Var2.setTranslationY(bm.M(-2.0f));
        n7aVar.addView(b54Var2, j3f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        b54Var2.addTextChangedListener(new d7(this, (byte) 20));
        if (p54Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = o40.e(context, 2131231233);
            czb p = gzb.p(eyb.tf, eyb.uf);
            b54Var = b54Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            gzb.k(this, e, p.a, p.b, 4, 0.0f, aybVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            n7aVar.addView(view3, j3f.e(18, -1, 3));
        } else {
            b54Var = b54Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i5 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i5, aybVar), 1, bm.M(15.0f));
        czb M2 = gzb.M(i5);
        imageView2.setBackground(c0);
        gzb.j(imageView2, c0, null, M2, aybVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final d54 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                d54 d54Var = this.b;
                switch (b) {
                    case 0:
                        c54 c54Var = d54Var.r;
                        b54 b54Var22 = d54Var.d;
                        if (d54Var.c.k == 1) {
                            b54Var22.setText("");
                            d54Var.b(null, false);
                            if (c54Var != null) {
                                c54Var.N1();
                                c54Var.P1(null);
                                c54Var.Q1(true, true);
                            }
                            d54Var.f(false);
                            b54Var22.clearAnimation();
                            b54Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            d54Var.c(false);
                            return;
                        }
                        return;
                    default:
                        b54 b54Var3 = d54Var.d;
                        b54Var3.setText("");
                        d54Var.b(null, false);
                        c54 c54Var2 = d54Var.r;
                        if (c54Var2 != null) {
                            c54Var2.N1();
                            c54Var2.P1(null);
                            c54Var2.Q1(true, true);
                        }
                        d54Var.f(false);
                        b54Var3.clearAnimation();
                        b54Var3.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        d54Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, j3f.e(36, 36, 53));
        if (i == 1 && (!p54Var.d2 || !glc.h(glc.t0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        c54 c54Var = new c54(this, context, i3, p54Var.a2, i);
        this.r = c54Var;
        c54Var.F3 = z;
        TextPaint paint = b54Var.getPaint();
        c54Var.setDontOccupyWidth(bm.M(f) + ((int) paint.measureText(((Object) b54Var.getHint()) + "")));
        if (p54Var.v0) {
            gzb.i(c54Var, gzb.p(eyb.tf, eyb.uf), aybVar);
        }
        c54Var.setOnScrollIntoOccupiedWidth(new zmc(this) {
            public final d54 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                d54 d54Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        d54Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        d54Var.c(z2);
                        d54Var.g(false);
                        return;
                    default:
                        ocb ocbVar = (ocb) obj;
                        p54 p54Var2 = d54Var.H;
                        c54 c54Var2 = d54Var.r;
                        if (ocbVar == null) {
                            d54Var.c(false);
                            c54Var2.P1(null);
                            p54Var2.p0.d.setText("");
                            p54Var2.j0.g1(0, 0);
                            return;
                        } else if (c54Var2.getSelectedCategory() == ocbVar) {
                            d54Var.b(null, false);
                            c54Var2.P1(null);
                            return;
                        } else {
                            d54Var.b(ocbVar.a, false);
                            c54Var2.P1(ocbVar);
                            return;
                        }
                }
            }
        });
        c54Var.setOnTouchListener(new l44(this, (byte) 1));
        c54Var.setOnCategoryClick(new zmc(this) {
            public final d54 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                d54 d54Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        d54Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        d54Var.c(z2);
                        d54Var.g(false);
                        return;
                    default:
                        ocb ocbVar = (ocb) obj;
                        p54 p54Var2 = d54Var.H;
                        c54 c54Var2 = d54Var.r;
                        if (ocbVar == null) {
                            d54Var.c(false);
                            c54Var2.P1(null);
                            p54Var2.p0.d.setText("");
                            p54Var2.j0.g1(0, 0);
                            return;
                        } else if (c54Var2.getSelectedCategory() == ocbVar) {
                            d54Var.b(null, false);
                            c54Var2.P1(null);
                            return;
                        } else {
                            d54Var.b(ocbVar.a, false);
                            c54Var2.P1(ocbVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(c54Var, j3f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        bm.w1(this.d);
    }

    public final void b(String str, boolean z) {
        p54 p54Var = this.H;
        byte b = this.b;
        if (b == 0) {
            k54 k54Var = p54Var.A0;
            j54 j54Var = k54Var.P;
            p54 p54Var2 = k54Var.R;
            b34 b34Var = p54Var2.H0;
            x24 x24Var = p54Var2.E0;
            if (k54Var.M != 0) {
                ConnectionsManager.getInstance(p54Var2.d1).cancelRequest(k54Var.M, true);
                k54Var.M = 0;
            }
            if (TextUtils.isEmpty(str)) {
                k54Var.O = null;
                k54Var.F.clear();
                k54Var.I.clear();
                k54Var.L = new ArrayList();
                jg9 adapter = x24Var.getAdapter();
                h54 h54Var = p54Var2.z0;
                if (adapter != h54Var) {
                    x24Var.setAdapter(h54Var);
                }
                k54Var.d = 0L;
                p54Var2.a.a(false, true);
                k54Var.f();
                b34Var.d(false);
            } else {
                k54Var.O = str.toLowerCase();
                b34Var.d(true);
            }
            bm.r(j54Var);
            bm.g3(j54Var, 300L);
        } else if (b == 1) {
            p54Var.T.E(str, z);
        } else if (b == 2) {
            p54Var.k0.G(str, z);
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
        this.E.setInterpolator(f73.h);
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
        wy3 wy3Var = this.F;
        if (z) {
            if (wy3Var == null) {
                wy3 wy3Var2 = new wy3(this, (byte) 9);
                this.F = wy3Var2;
                bm.g3(wy3Var2, 340L);
                return;
            }
            return;
        }
        if (wy3Var != null) {
            bm.r(wy3Var);
            this.F = null;
        }
        bm.S3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.G;
        b54 b54Var = this.d;
        c54 c54Var = this.r;
        if (z2 && ((b54Var.length() != 0 || (c54Var != null && c54Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (b54Var.length() <= 0 && (c54Var == null || c54Var.x3 <= 0.5f || (!c54Var.s3 && c54Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.c.b(i);
        this.G = false;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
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
            this.d.setCursorColor(this.H.y(eyb.vi));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void E(float f, int i) {
    }
}
