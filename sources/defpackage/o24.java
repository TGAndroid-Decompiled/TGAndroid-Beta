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
public abstract class o24 extends FrameLayout implements qrb, d94 {
    public ValueAnimator E;
    public xw3 F;
    public boolean G;
    public final a34 H;
    public final fm0 a;
    public final byte b;
    public final uz9 c;
    public final m24 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final n24 r;
    public final st s;
    public final View w;
    public float x;
    public boolean y;

    public o24(a34 a34Var, Context context, int i) {
        super(context);
        int x;
        int x2;
        int x3;
        int x4;
        m24 m24Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.H = a34Var;
        this.a = new fm0(0, this, v43.g, 200L, false);
        this.y = false;
        usb usbVar = vsb.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = xrb.Cf;
        trb trbVar = a34Var.a2;
        boolean z = a34Var.j2;
        vsb.h(i4, trbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, hl.f1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (a34Var.v0) {
            vsb.h(xrb.zf, trbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, a34Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = hl.M(18.0f);
        if (z) {
            x = a34Var.t(0.06f);
        } else {
            x = a34Var.x(xrb.Af);
        }
        frameLayout.setBackground(xrb.b0(M, x));
        frameLayout.setClipToOutline(true);
        yi yiVar = xlc.a;
        frameLayout.setOutlineProvider(new vlc(0, hl.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, rwe.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, rwe.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        st stVar = new st((byte) 13, context, this);
        this.s = stVar;
        frameLayout.addView(stVar, rwe.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        uz9 uz9Var = new uz9();
        this.c = uz9Var;
        uz9Var.c(0, false, false);
        if (z) {
            x2 = a34Var.t(0.4f);
        } else {
            x2 = a34Var.x(xrb.Bf);
        }
        uz9Var.a(x2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(uz9Var);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final o24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                o24 o24Var = this.b;
                switch (b) {
                    case 0:
                        n24 n24Var = o24Var.r;
                        m24 m24Var2 = o24Var.d;
                        if (o24Var.c.k == 1) {
                            m24Var2.setText("");
                            o24Var.b(null, false);
                            if (n24Var != null) {
                                n24Var.J1();
                                n24Var.L1(null);
                                n24Var.M1(true, true);
                            }
                            o24Var.f(false);
                            m24Var2.clearAnimation();
                            m24Var2.animate().translationX(0.0f).setInterpolator(v43.h).start();
                            o24Var.c(false);
                            return;
                        }
                        return;
                    default:
                        m24 m24Var3 = o24Var.d;
                        m24Var3.setText("");
                        o24Var.b(null, false);
                        n24 n24Var2 = o24Var.r;
                        if (n24Var2 != null) {
                            n24Var2.J1();
                            n24Var2.L1(null);
                            n24Var2.M1(true, true);
                        }
                        o24Var.f(false);
                        m24Var3.clearAnimation();
                        m24Var3.animate().translationX(0.0f).setInterpolator(v43.h).start();
                        o24Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, rwe.e(36, 36, 51));
        m24 m24Var2 = new m24(this, context, i);
        this.d = m24Var2;
        m24Var2.setTextSize(1, 16.0f);
        if (z) {
            x3 = a34Var.t(0.45f);
        } else {
            x3 = a34Var.x(xrb.Bf);
        }
        m24Var2.setHintTextColor(x3);
        if (z) {
            x4 = a34Var.t(0.8f);
        } else {
            x4 = a34Var.x(xrb.G6);
        }
        m24Var2.setTextColor(x4);
        m24Var2.setBackgroundDrawable(null);
        m24Var2.setPadding(0, 0, 0, 0);
        m24Var2.setMaxLines(1);
        m24Var2.setLines(1);
        m24Var2.setSingleLine(true);
        m24Var2.setImeOptions(268435459);
        m24Var2.setHint(xd6.M0(2131745556, null));
        vsb.l(m24Var2, 30, xrb.Di, trbVar);
        m24Var2.setCursorSize(hl.M(20.0f));
        m24Var2.setCursorWidth(1.5f);
        m24Var2.setTranslationY(hl.M(-2.0f));
        stVar.addView(m24Var2, rwe.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        m24Var2.addTextChangedListener(new b7(this, (byte) 21));
        if (a34Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = b00.e(context, 2131231233);
            rsb p = vsb.p(xrb.zf, xrb.Af);
            m24Var = m24Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            vsb.k(this, e, p.a, p.b, 4, 0.0f, trbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            stVar.addView(view3, rwe.e(18, -1, 3));
        } else {
            m24Var = m24Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i5 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i5, trbVar), 1, hl.M(15.0f));
        rsb M2 = vsb.M(i5);
        imageView2.setBackground(f0);
        vsb.j(imageView2, f0, null, M2, trbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final o24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                o24 o24Var = this.b;
                switch (b) {
                    case 0:
                        n24 n24Var = o24Var.r;
                        m24 m24Var22 = o24Var.d;
                        if (o24Var.c.k == 1) {
                            m24Var22.setText("");
                            o24Var.b(null, false);
                            if (n24Var != null) {
                                n24Var.J1();
                                n24Var.L1(null);
                                n24Var.M1(true, true);
                            }
                            o24Var.f(false);
                            m24Var22.clearAnimation();
                            m24Var22.animate().translationX(0.0f).setInterpolator(v43.h).start();
                            o24Var.c(false);
                            return;
                        }
                        return;
                    default:
                        m24 m24Var3 = o24Var.d;
                        m24Var3.setText("");
                        o24Var.b(null, false);
                        n24 n24Var2 = o24Var.r;
                        if (n24Var2 != null) {
                            n24Var2.J1();
                            n24Var2.L1(null);
                            n24Var2.M1(true, true);
                        }
                        o24Var.f(false);
                        m24Var3.clearAnimation();
                        m24Var3.animate().translationX(0.0f).setInterpolator(v43.h).start();
                        o24Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, rwe.e(36, 36, 53));
        if (i == 1 && (!a34Var.d2 || !wec.h(wec.t0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        n24 n24Var = new n24(this, context, i3, a34Var.a2, i);
        this.r = n24Var;
        n24Var.E3 = z;
        TextPaint paint = m24Var.getPaint();
        n24Var.setDontOccupyWidth(hl.M(f) + ((int) paint.measureText(((Object) m24Var.getHint()) + "")));
        if (a34Var.v0) {
            vsb.i(n24Var, vsb.p(xrb.zf, xrb.Af), trbVar);
        }
        n24Var.setOnScrollIntoOccupiedWidth(new ngc(this) {
            public final o24 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                o24 o24Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        o24Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        o24Var.c(z2);
                        o24Var.g(false);
                        return;
                    default:
                        l6b l6bVar = (l6b) obj;
                        a34 a34Var2 = o24Var.H;
                        n24 n24Var2 = o24Var.r;
                        if (l6bVar == null) {
                            o24Var.c(false);
                            n24Var2.L1(null);
                            a34Var2.p0.d.setText("");
                            a34Var2.j0.g1(0, 0);
                            return;
                        } else if (n24Var2.getSelectedCategory() == l6bVar) {
                            o24Var.b(null, false);
                            n24Var2.L1(null);
                            return;
                        } else {
                            o24Var.b(l6bVar.a, false);
                            n24Var2.L1(l6bVar);
                            return;
                        }
                }
            }
        });
        n24Var.setOnTouchListener(new w14(this, (byte) 1));
        n24Var.setOnCategoryClick(new ngc(this) {
            public final o24 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                o24 o24Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        o24Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        o24Var.c(z2);
                        o24Var.g(false);
                        return;
                    default:
                        l6b l6bVar = (l6b) obj;
                        a34 a34Var2 = o24Var.H;
                        n24 n24Var2 = o24Var.r;
                        if (l6bVar == null) {
                            o24Var.c(false);
                            n24Var2.L1(null);
                            a34Var2.p0.d.setText("");
                            a34Var2.j0.g1(0, 0);
                            return;
                        } else if (n24Var2.getSelectedCategory() == l6bVar) {
                            o24Var.b(null, false);
                            n24Var2.L1(null);
                            return;
                        } else {
                            o24Var.b(l6bVar.a, false);
                            n24Var2.L1(l6bVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(n24Var, rwe.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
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

    public final void a() {
        hl.u1(this.d);
    }

    public final void b(String str, boolean z) {
        a34 a34Var = this.H;
        byte b = this.b;
        if (b == 0) {
            v24 v24Var = a34Var.A0;
            u24 u24Var = v24Var.P;
            a34 a34Var2 = v24Var.R;
            m04 m04Var = a34Var2.H0;
            i04 i04Var = a34Var2.E0;
            if (v24Var.M != 0) {
                ConnectionsManager.getInstance(a34Var2.d1).cancelRequest(v24Var.M, true);
                v24Var.M = 0;
            }
            if (TextUtils.isEmpty(str)) {
                v24Var.O = null;
                v24Var.F.clear();
                v24Var.I.clear();
                v24Var.L = new ArrayList();
                xa9 adapter = i04Var.getAdapter();
                s24 s24Var = a34Var2.z0;
                if (adapter != s24Var) {
                    i04Var.setAdapter(s24Var);
                }
                v24Var.d = 0L;
                a34Var2.a.a(false, true);
                v24Var.f();
                m04Var.d(false);
            } else {
                v24Var.O = str.toLowerCase();
                m04Var.d(true);
            }
            hl.r(u24Var);
            hl.e3(u24Var, 300L);
        } else if (b == 1) {
            a34Var.T.E(str, z);
        } else if (b == 2) {
            a34Var.k0.G(str, z);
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
        this.E.setInterpolator(v43.h);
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
        xw3 xw3Var = this.F;
        if (z) {
            if (xw3Var == null) {
                xw3 xw3Var2 = new xw3(this, (byte) 7);
                this.F = xw3Var2;
                hl.e3(xw3Var2, 340L);
                return;
            }
            return;
        }
        if (xw3Var != null) {
            hl.r(xw3Var);
            this.F = null;
        }
        hl.Q3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.G;
        m24 m24Var = this.d;
        n24 n24Var = this.r;
        if (z2 && ((m24Var.length() != 0 || (n24Var != null && n24Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (m24Var.length() <= 0 && (n24Var == null || n24Var.w3 <= 0.5f || (!n24Var.r3 && n24Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.c.b(i);
        this.G = false;
    }

    @Override
    public final void updateColors() {
        try {
            this.d.setCursorColor(this.H.x(xrb.Di));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
