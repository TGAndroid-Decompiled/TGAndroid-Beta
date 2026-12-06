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
public abstract class k44 extends FrameLayout implements kvb, wa4 {
    public ValueAnimator E;
    public dy3 F;
    public boolean G;
    public final w44 H;
    public final in0 a;
    public final byte b;
    public final f3a c;
    public final i44 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final j44 r;
    public final ku s;
    public final View w;
    public float x;
    public boolean y;

    public k44(w44 w44Var, Context context, int i) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        i44 i44Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.H = w44Var;
        this.a = new in0(0, this, n63.g, 200L, false);
        this.y = false;
        pwb pwbVar = qwb.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = svb.Cf;
        nvb nvbVar = w44Var.a2;
        boolean z = w44Var.j2;
        qwb.h(i4, nvbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, ul.g1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (w44Var.v0) {
            qwb.h(svb.zf, nvbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, w44Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = ul.M(18.0f);
        if (z) {
            y = w44Var.u(0.06f);
        } else {
            y = w44Var.y(svb.Af);
        }
        frameLayout.setBackground(svb.b0(M, y));
        frameLayout.setClipToOutline(true);
        mj mjVar = wpc.a;
        frameLayout.setOutlineProvider(new upc(0, ul.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, n0f.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, n0f.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        ku kuVar = new ku((byte) 13, context, this);
        this.s = kuVar;
        frameLayout.addView(kuVar, n0f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        f3a f3aVar = new f3a();
        this.c = f3aVar;
        f3aVar.c(0, false, false);
        if (z) {
            y2 = w44Var.u(0.4f);
        } else {
            y2 = w44Var.y(svb.Bf);
        }
        f3aVar.a(y2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(f3aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final k44 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k44 k44Var = this.b;
                switch (b) {
                    case 0:
                        j44 j44Var = k44Var.r;
                        i44 i44Var2 = k44Var.d;
                        if (k44Var.c.k == 1) {
                            i44Var2.setText("");
                            k44Var.b(null, false);
                            if (j44Var != null) {
                                j44Var.N1();
                                j44Var.P1(null);
                                j44Var.Q1(true, true);
                            }
                            k44Var.f(false);
                            i44Var2.clearAnimation();
                            i44Var2.animate().translationX(0.0f).setInterpolator(n63.h).start();
                            k44Var.c(false);
                            return;
                        }
                        return;
                    default:
                        i44 i44Var3 = k44Var.d;
                        i44Var3.setText("");
                        k44Var.b(null, false);
                        j44 j44Var2 = k44Var.r;
                        if (j44Var2 != null) {
                            j44Var2.N1();
                            j44Var2.P1(null);
                            j44Var2.Q1(true, true);
                        }
                        k44Var.f(false);
                        i44Var3.clearAnimation();
                        i44Var3.animate().translationX(0.0f).setInterpolator(n63.h).start();
                        k44Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, n0f.e(36, 36, 51));
        i44 i44Var2 = new i44(this, context, i);
        this.d = i44Var2;
        i44Var2.setTextSize(1, 16.0f);
        if (z) {
            y3 = w44Var.u(0.45f);
        } else {
            y3 = w44Var.y(svb.Bf);
        }
        i44Var2.setHintTextColor(y3);
        if (z) {
            y4 = w44Var.u(0.8f);
        } else {
            y4 = w44Var.y(svb.G6);
        }
        i44Var2.setTextColor(y4);
        i44Var2.setBackgroundDrawable(null);
        i44Var2.setPadding(0, 0, 0, 0);
        i44Var2.setMaxLines(1);
        i44Var2.setLines(1);
        i44Var2.setSingleLine(true);
        i44Var2.setImeOptions(268435459);
        i44Var2.setHint(fg6.M0(2131745509, null));
        qwb.l(i44Var2, 30, svb.Bi, nvbVar);
        i44Var2.setCursorSize(ul.M(20.0f));
        i44Var2.setCursorWidth(1.5f);
        i44Var2.setTranslationY(ul.M(-2.0f));
        kuVar.addView(i44Var2, n0f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        i44Var2.addTextChangedListener(new d7(this, (byte) 21));
        if (w44Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = f10.e(context, 2131231233);
            mwb p = qwb.p(svb.zf, svb.Af);
            i44Var = i44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            qwb.k(this, e, p.a, p.b, 4, 0.0f, nvbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            kuVar.addView(view3, n0f.e(18, -1, 3));
        } else {
            i44Var = i44Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i5 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i5, nvbVar), 1, ul.M(15.0f));
        mwb M2 = qwb.M(i5);
        imageView2.setBackground(f0);
        qwb.j(imageView2, f0, null, M2, nvbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final k44 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                k44 k44Var = this.b;
                switch (b) {
                    case 0:
                        j44 j44Var = k44Var.r;
                        i44 i44Var22 = k44Var.d;
                        if (k44Var.c.k == 1) {
                            i44Var22.setText("");
                            k44Var.b(null, false);
                            if (j44Var != null) {
                                j44Var.N1();
                                j44Var.P1(null);
                                j44Var.Q1(true, true);
                            }
                            k44Var.f(false);
                            i44Var22.clearAnimation();
                            i44Var22.animate().translationX(0.0f).setInterpolator(n63.h).start();
                            k44Var.c(false);
                            return;
                        }
                        return;
                    default:
                        i44 i44Var3 = k44Var.d;
                        i44Var3.setText("");
                        k44Var.b(null, false);
                        j44 j44Var2 = k44Var.r;
                        if (j44Var2 != null) {
                            j44Var2.N1();
                            j44Var2.P1(null);
                            j44Var2.Q1(true, true);
                        }
                        k44Var.f(false);
                        i44Var3.clearAnimation();
                        i44Var3.animate().translationX(0.0f).setInterpolator(n63.h).start();
                        k44Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, n0f.e(36, 36, 53));
        if (i == 1 && (!w44Var.d2 || !uic.h(uic.t0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        j44 j44Var = new j44(this, context, i3, w44Var.a2, i);
        this.r = j44Var;
        j44Var.F3 = z;
        TextPaint paint = i44Var.getPaint();
        j44Var.setDontOccupyWidth(ul.M(f) + ((int) paint.measureText(((Object) i44Var.getHint()) + "")));
        if (w44Var.v0) {
            qwb.i(j44Var, qwb.p(svb.zf, svb.Af), nvbVar);
        }
        j44Var.setOnScrollIntoOccupiedWidth(new mkc(this) {
            public final k44 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                k44 k44Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        k44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        k44Var.c(z2);
                        k44Var.g(false);
                        return;
                    default:
                        gab gabVar = (gab) obj;
                        w44 w44Var2 = k44Var.H;
                        j44 j44Var2 = k44Var.r;
                        if (gabVar == null) {
                            k44Var.c(false);
                            j44Var2.P1(null);
                            w44Var2.p0.d.setText("");
                            w44Var2.j0.g1(0, 0);
                            return;
                        } else if (j44Var2.getSelectedCategory() == gabVar) {
                            k44Var.b(null, false);
                            j44Var2.P1(null);
                            return;
                        } else {
                            k44Var.b(gabVar.a, false);
                            j44Var2.P1(gabVar);
                            return;
                        }
                }
            }
        });
        j44Var.setOnTouchListener(new s34(this, (byte) 1));
        j44Var.setOnCategoryClick(new mkc(this) {
            public final k44 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                k44 k44Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        k44Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        k44Var.c(z2);
                        k44Var.g(false);
                        return;
                    default:
                        gab gabVar = (gab) obj;
                        w44 w44Var2 = k44Var.H;
                        j44 j44Var2 = k44Var.r;
                        if (gabVar == null) {
                            k44Var.c(false);
                            j44Var2.P1(null);
                            w44Var2.p0.d.setText("");
                            w44Var2.j0.g1(0, 0);
                            return;
                        } else if (j44Var2.getSelectedCategory() == gabVar) {
                            k44Var.b(null, false);
                            j44Var2.P1(null);
                            return;
                        } else {
                            k44Var.b(gabVar.a, false);
                            j44Var2.P1(gabVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(j44Var, n0f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        ul.v1(this.d);
    }

    public final void b(String str, boolean z) {
        w44 w44Var = this.H;
        byte b = this.b;
        if (b == 0) {
            r44 r44Var = w44Var.A0;
            q44 q44Var = r44Var.P;
            w44 w44Var2 = r44Var.R;
            i24 i24Var = w44Var2.H0;
            e24 e24Var = w44Var2.E0;
            if (r44Var.M != 0) {
                ConnectionsManager.getInstance(w44Var2.d1).cancelRequest(r44Var.M, true);
                r44Var.M = 0;
            }
            if (TextUtils.isEmpty(str)) {
                r44Var.O = null;
                r44Var.F.clear();
                r44Var.I.clear();
                r44Var.L = new ArrayList();
                ie9 adapter = e24Var.getAdapter();
                o44 o44Var = w44Var2.z0;
                if (adapter != o44Var) {
                    e24Var.setAdapter(o44Var);
                }
                r44Var.d = 0L;
                w44Var2.a.a(false, true);
                r44Var.f();
                i24Var.d(false);
            } else {
                r44Var.O = str.toLowerCase();
                i24Var.d(true);
            }
            ul.r(q44Var);
            ul.f3(q44Var, 300L);
        } else if (b == 1) {
            w44Var.T.E(str, z);
        } else if (b == 2) {
            w44Var.k0.G(str, z);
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
        ofFloat.addUpdateListener(new lt1(this, (byte) 28));
        this.E.setDuration(120L);
        this.E.setInterpolator(n63.h);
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
        dy3 dy3Var = this.F;
        if (z) {
            if (dy3Var == null) {
                dy3 dy3Var2 = new dy3(this, (byte) 9);
                this.F = dy3Var2;
                ul.f3(dy3Var2, 340L);
                return;
            }
            return;
        }
        if (dy3Var != null) {
            ul.r(dy3Var);
            this.F = null;
        }
        ul.R3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.G;
        i44 i44Var = this.d;
        j44 j44Var = this.r;
        if (z2 && ((i44Var.length() != 0 || (j44Var != null && j44Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (i44Var.length() <= 0 && (j44Var == null || j44Var.x3 <= 0.5f || (!j44Var.s3 && j44Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.c.b(i);
        this.G = false;
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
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
            this.d.setCursorColor(this.H.y(svb.Bi));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void J(float f, int i) {
    }
}
