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
public abstract class k34 extends FrameLayout implements xsb, y94 {
    public ValueAnimator E;
    public zw3 F;
    public boolean G;
    public final w34 H;
    public final qm0 a;
    public final byte b;
    public final y0a c;
    public final i34 d;
    public final View e;
    public final View f;
    public final ImageView h;
    public final FrameLayout n;
    public final j34 r;
    public final rt s;
    public final View w;
    public float x;
    public boolean y;

    public k34(w34 w34Var, Context context, int i) {
        super(context);
        int y;
        int y2;
        int y3;
        int y4;
        i34 i34Var;
        ImageView.ScaleType scaleType;
        int i2;
        float f;
        int i3;
        this.H = w34Var;
        this.a = new qm0(0, this, q53.g, 200L, false);
        this.y = false;
        bub bubVar = cub.a;
        this.b = i;
        View view = new View(context);
        this.e = view;
        view.setVisibility(4);
        int i4 = etb.Cf;
        atb atbVar = w34Var.a2;
        boolean z = w34Var.j2;
        cub.h(i4, atbVar, view);
        addView(view, new FrameLayout.LayoutParams(-1, gl.f1(), 83));
        View view2 = new View(context);
        this.f = view2;
        if (w34Var.v0) {
            cub.h(etb.zf, atbVar, view2);
        }
        addView(view2, new FrameLayout.LayoutParams(-1, w34Var.c1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        int M = gl.M(18.0f);
        if (z) {
            y = w34Var.t(0.06f);
        } else {
            y = w34Var.y(etb.Af);
        }
        frameLayout.setBackground(etb.b0(M, y));
        frameLayout.setClipToOutline(true);
        xi xiVar = fnc.a;
        frameLayout.setOutlineProvider(new dnc(0, gl.M(18.0f)));
        if (i == 2) {
            addView(frameLayout, vxe.d(-1, 36.0f, 119, 10.0f, 8.0f, 10.0f, 8.0f));
        } else {
            addView(frameLayout, vxe.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        }
        rt rtVar = new rt((byte) 13, context, this);
        this.s = rtVar;
        frameLayout.addView(rtVar, vxe.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        y0a y0aVar = new y0a();
        this.c = y0aVar;
        y0aVar.c(0, false, false);
        if (z) {
            y2 = w34Var.t(0.4f);
        } else {
            y2 = w34Var.y(etb.Bf);
        }
        y0aVar.a(y2);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageDrawable(y0aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final k34 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k34 k34Var = this.b;
                switch (b) {
                    case 0:
                        j34 j34Var = k34Var.r;
                        i34 i34Var2 = k34Var.d;
                        if (k34Var.c.k == 1) {
                            i34Var2.setText("");
                            k34Var.b(null, false);
                            if (j34Var != null) {
                                j34Var.M1();
                                j34Var.O1(null);
                                j34Var.P1(true, true);
                            }
                            k34Var.f(false);
                            i34Var2.clearAnimation();
                            i34Var2.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            k34Var.c(false);
                            return;
                        }
                        return;
                    default:
                        i34 i34Var3 = k34Var.d;
                        i34Var3.setText("");
                        k34Var.b(null, false);
                        j34 j34Var2 = k34Var.r;
                        if (j34Var2 != null) {
                            j34Var2.M1();
                            j34Var2.O1(null);
                            j34Var2.P1(true, true);
                        }
                        k34Var.f(false);
                        i34Var3.clearAnimation();
                        i34Var3.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        k34Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView, vxe.e(36, 36, 51));
        i34 i34Var2 = new i34(this, context, i);
        this.d = i34Var2;
        i34Var2.setTextSize(1, 16.0f);
        if (z) {
            y3 = w34Var.t(0.45f);
        } else {
            y3 = w34Var.y(etb.Bf);
        }
        i34Var2.setHintTextColor(y3);
        if (z) {
            y4 = w34Var.t(0.8f);
        } else {
            y4 = w34Var.y(etb.G6);
        }
        i34Var2.setTextColor(y4);
        i34Var2.setBackgroundDrawable(null);
        i34Var2.setPadding(0, 0, 0, 0);
        i34Var2.setMaxLines(1);
        i34Var2.setLines(1);
        i34Var2.setSingleLine(true);
        i34Var2.setImeOptions(268435459);
        i34Var2.setHint(ue6.M0(2131745551, null));
        cub.l(i34Var2, 30, etb.Di, atbVar);
        i34Var2.setCursorSize(gl.M(20.0f));
        i34Var2.setCursorWidth(1.5f);
        i34Var2.setTranslationY(gl.M(-2.0f));
        rtVar.addView(i34Var2, vxe.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        i34Var2.addTextChangedListener(new b7(this, (byte) 21));
        if (w34Var.v0) {
            View view3 = new View(context);
            this.w = view3;
            Drawable e = m00.e(context, 2131231233);
            ytb p = cub.p(etb.zf, etb.Af);
            i34Var = i34Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
            cub.k(this, e, p.a, p.b, 4, 0.0f, atbVar, PorterDuff.Mode.MULTIPLY);
            view3.setBackground(e);
            view3.setAlpha(0.0f);
            rtVar.addView(view3, vxe.e(18, -1, 3));
        } else {
            i34Var = i34Var2;
            scaleType = scaleType2;
            i2 = 3;
            f = 16.0f;
        }
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i5 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i5, atbVar), 1, gl.M(15.0f));
        ytb M2 = cub.M(i5);
        imageView2.setBackground(f0);
        cub.j(imageView2, f0, null, M2, atbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final k34 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view32) {
                byte b = r2;
                k34 k34Var = this.b;
                switch (b) {
                    case 0:
                        j34 j34Var = k34Var.r;
                        i34 i34Var22 = k34Var.d;
                        if (k34Var.c.k == 1) {
                            i34Var22.setText("");
                            k34Var.b(null, false);
                            if (j34Var != null) {
                                j34Var.M1();
                                j34Var.O1(null);
                                j34Var.P1(true, true);
                            }
                            k34Var.f(false);
                            i34Var22.clearAnimation();
                            i34Var22.animate().translationX(0.0f).setInterpolator(q53.h).start();
                            k34Var.c(false);
                            return;
                        }
                        return;
                    default:
                        i34 i34Var3 = k34Var.d;
                        i34Var3.setText("");
                        k34Var.b(null, false);
                        j34 j34Var2 = k34Var.r;
                        if (j34Var2 != null) {
                            j34Var2.M1();
                            j34Var2.O1(null);
                            j34Var2.P1(true, true);
                        }
                        k34Var.f(false);
                        i34Var3.clearAnimation();
                        i34Var3.animate().translationX(0.0f).setInterpolator(q53.h).start();
                        k34Var.c(false);
                        return;
                }
            }
        });
        frameLayout.addView(imageView2, vxe.e(36, 36, 53));
        if (i == 1 && (!w34Var.d2 || !dgc.h(dgc.t0).p())) {
            return;
        }
        if (i == 0) {
            i3 = i2;
        } else {
            i3 = 0;
        }
        j34 j34Var = new j34(this, context, i3, w34Var.a2, i);
        this.r = j34Var;
        j34Var.E3 = z;
        TextPaint paint = i34Var.getPaint();
        j34Var.setDontOccupyWidth(gl.M(f) + ((int) paint.measureText(((Object) i34Var.getHint()) + "")));
        if (w34Var.v0) {
            cub.i(j34Var, cub.p(etb.zf, etb.Af), atbVar);
        }
        j34Var.setOnScrollIntoOccupiedWidth(new vhc(this) {
            public final k34 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                k34 k34Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        k34Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        k34Var.c(z2);
                        k34Var.g(false);
                        return;
                    default:
                        r7b r7bVar = (r7b) obj;
                        w34 w34Var2 = k34Var.H;
                        j34 j34Var2 = k34Var.r;
                        if (r7bVar == null) {
                            k34Var.c(false);
                            j34Var2.O1(null);
                            w34Var2.p0.d.setText("");
                            w34Var2.j0.g1(0, 0);
                            return;
                        } else if (j34Var2.getSelectedCategory() == r7bVar) {
                            k34Var.b(null, false);
                            j34Var2.O1(null);
                            return;
                        } else {
                            k34Var.b(r7bVar.a, false);
                            j34Var2.O1(r7bVar);
                            return;
                        }
                }
            }
        });
        j34Var.setOnTouchListener(new s24(this, (byte) 1));
        j34Var.setOnCategoryClick(new vhc(this) {
            public final k34 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z2;
                byte b = r2;
                k34 k34Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        k34Var.d.setTranslationX(-Math.max(0, num.intValue()));
                        if (num.intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        k34Var.c(z2);
                        k34Var.g(false);
                        return;
                    default:
                        r7b r7bVar = (r7b) obj;
                        w34 w34Var2 = k34Var.H;
                        j34 j34Var2 = k34Var.r;
                        if (r7bVar == null) {
                            k34Var.c(false);
                            j34Var2.O1(null);
                            w34Var2.p0.d.setText("");
                            w34Var2.j0.g1(0, 0);
                            return;
                        } else if (j34Var2.getSelectedCategory() == r7bVar) {
                            k34Var.b(null, false);
                            j34Var2.O1(null);
                            return;
                        } else {
                            k34Var.b(r7bVar.a, false);
                            j34Var2.O1(r7bVar);
                            return;
                        }
                }
            }
        });
        frameLayout.addView(j34Var, vxe.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        gl.u1(this.d);
    }

    public final void b(String str, boolean z) {
        w34 w34Var = this.H;
        byte b = this.b;
        if (b == 0) {
            r34 r34Var = w34Var.A0;
            q34 q34Var = r34Var.P;
            w34 w34Var2 = r34Var.R;
            i14 i14Var = w34Var2.H0;
            e14 e14Var = w34Var2.E0;
            if (r34Var.M != 0) {
                ConnectionsManager.getInstance(w34Var2.d1).cancelRequest(r34Var.M, true);
                r34Var.M = 0;
            }
            if (TextUtils.isEmpty(str)) {
                r34Var.O = null;
                r34Var.F.clear();
                r34Var.I.clear();
                r34Var.L = new ArrayList();
                cc9 adapter = e14Var.getAdapter();
                o34 o34Var = w34Var2.z0;
                if (adapter != o34Var) {
                    e14Var.setAdapter(o34Var);
                }
                r34Var.d = 0L;
                w34Var2.a.a(false, true);
                r34Var.f();
                i14Var.d(false);
            } else {
                r34Var.O = str.toLowerCase();
                i14Var.d(true);
            }
            gl.r(q34Var);
            gl.e3(q34Var, 300L);
        } else if (b == 1) {
            w34Var.T.E(str, z);
        } else if (b == 2) {
            w34Var.k0.G(str, z);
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
        ofFloat.addUpdateListener(new ts1(this, (byte) 28));
        this.E.setDuration(120L);
        this.E.setInterpolator(q53.h);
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
        zw3 zw3Var = this.F;
        if (z) {
            if (zw3Var == null) {
                zw3 zw3Var2 = new zw3(this, (byte) 10);
                this.F = zw3Var2;
                gl.e3(zw3Var2, 340L);
                return;
            }
            return;
        }
        if (zw3Var != null) {
            gl.r(zw3Var);
            this.F = null;
        }
        gl.Q3(this.h, false, true);
    }

    public final void g(boolean z) {
        int i;
        boolean z2 = this.G;
        i34 i34Var = this.d;
        j34 j34Var = this.r;
        if (z2 && ((i34Var.length() != 0 || (j34Var != null && j34Var.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (i34Var.length() <= 0 && (j34Var == null || j34Var.w3 <= 0.5f || (!j34Var.r3 && j34Var.getSelectedCategory() == null))) {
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
            this.d.setCursorColor(this.H.y(etb.Di));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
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
    public final void D(float f, int i) {
    }
}
