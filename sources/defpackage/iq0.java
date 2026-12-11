package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public abstract class iq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final fn c;
    public final em d;
    public jq e;
    public final gq0[] f;
    public gq0 h;
    public xkc n;
    public Runnable r;

    public iq0(Context context, ewb ewbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        r63 r63Var = r63.h;
        this.c = new fn(this, 0L, 320L, r63Var);
        this.d = new em(this, 320L, r63Var, 0);
        jq jqVar = new jq((byte) 2, false);
        jqVar.c = new Object();
        jqVar.d = new Object();
        this.e = jqVar;
        this.f = r9;
        setWillNotDraw(false);
        paint2.setColor(jwb.r1(0.1f, -16777216));
        jq jqVar2 = this.e;
        int w0 = jwb.w0(jwb.d6, ewbVar);
        jqVar2.b = w0;
        paint.setColor(w0);
        gq0[] gq0VarArr = {new gq0(this), new gq0(this)};
    }

    public static void b(ho hoVar, hq0 hq0Var, boolean z) {
        hoVar.a();
        if (hq0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) hq0Var.e);
            spannableStringBuilder.setSpan(new an(hq0Var.f, 1.4f, hoVar.a.getFontMetricsInt()), 0, 1, 33);
            hoVar.t(spannableStringBuilder, z, true);
            return;
        }
        hoVar.t(hq0Var.e, z, true);
    }

    public final gq0 a(float f, float f2) {
        Object obj;
        int i = 0;
        while (true) {
            gq0[] gq0VarArr = this.f;
            if (i < gq0VarArr.length) {
                jq jqVar = this.e;
                if (i == 0) {
                    obj = jqVar.c;
                } else {
                    obj = jqVar.d;
                }
                hq0 hq0Var = (hq0) obj;
                if (gq0VarArr[i].a.contains(f, f2) && hq0Var.a && hq0Var.b) {
                    return gq0VarArr[i];
                }
                i++;
            } else {
                return null;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        Object obj;
        pf1 pf1Var;
        float f;
        float e;
        int i2;
        bk2 bk2Var;
        float f2;
        float e2;
        int i3;
        float f3;
        float e3;
        float f4;
        iq0 iq0Var;
        pg0 pg0Var;
        int i4;
        int i5;
        iq0 iq0Var2 = this;
        float height = iq0Var2.getHeight() - iq0Var2.c.e(false, iq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, iq0Var2.getWidth(), height, iq0Var2.b);
        int a = iq0Var2.d.a(iq0Var2.e.b, false);
        Paint paint = iq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, iq0Var2.getWidth(), iq0Var2.getHeight(), paint);
        float f5 = height;
        String str = ((hq0) iq0Var2.e.d).i;
        gq0[] gq0VarArr = iq0Var2.f;
        int i6 = 1;
        if (gq0VarArr[1].b.c < gq0VarArr[0].b.c) {
            i = 1;
        } else {
            i = 0;
        }
        int i7 = i;
        while (true) {
            if (i != 0) {
                if (i7 < 0) {
                    return;
                }
            } else if (i7 > i6) {
                return;
            }
            gq0 gq0Var = gq0VarArr[i7];
            jq jqVar = iq0Var2.e;
            if (i7 == 0) {
                obj = jqVar.c;
            } else {
                obj = jqVar.d;
            }
            hq0 hq0Var = (hq0) obj;
            fn fnVar = gq0Var.b;
            pf1 pf1Var2 = gq0Var.p;
            Paint paint2 = gq0Var.k;
            pg0 pg0Var2 = gq0Var.n;
            bk2 bk2Var2 = gq0Var.o;
            em emVar = gq0Var.g;
            ho hoVar = gq0Var.l;
            gq0[] gq0VarArr2 = gq0VarArr;
            RectF rectF = gq0Var.a;
            float f6 = f5;
            float d = fnVar.d(hq0Var.a);
            boolean z = hq0Var.a;
            int i8 = i;
            fn fnVar2 = gq0Var.c;
            int i9 = i7;
            if (!z) {
                e = fnVar2.c;
                pf1Var = pf1Var2;
            } else {
                jq jqVar2 = iq0Var2.e;
                pf1Var = pf1Var2;
                if (((hq0) jqVar2.d).a && ((hq0) jqVar2.c).a) {
                    if (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    f = i2;
                } else {
                    f = 0.0f;
                }
                e = fnVar2.e(false, f);
            }
            boolean z2 = hq0Var.a;
            fn fnVar3 = gq0Var.d;
            if (!z2) {
                e2 = fnVar3.c;
                bk2Var = bk2Var2;
            } else {
                jq jqVar3 = iq0Var2.e;
                bk2Var = bk2Var2;
                if (((hq0) jqVar3.d).a && ((hq0) jqVar3.c).a) {
                    if (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    f2 = i3;
                } else {
                    f2 = 0.0f;
                }
                e2 = fnVar3.e(false, f2);
            }
            boolean z3 = hq0Var.a;
            fn fnVar4 = gq0Var.e;
            if (!z3) {
                e3 = fnVar4.c;
            } else {
                jq jqVar4 = iq0Var2.e;
                if (((hq0) jqVar4.d).a && ((hq0) jqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                e3 = fnVar4.e(false, f3);
            }
            float U1 = am.U1((getWidth() - am.M(26.0f)) / 2.0f, getWidth() - am.M(16.0f), e3) / 2.0f;
            float U12 = am.U1(am.M(8.0f), ((getWidth() - am.M(26.0f)) / 2.0f) + am.M(18.0f), e) + U1;
            float M = am.M(44.0f) / 2.0f;
            float X1 = f6 + am.X1(e2, am.M(7.0f), am.M(58.0f)) + M;
            rectF.set(U12 - U1, X1 - M, U1 + U12, M + X1);
            float d2 = gq0Var.h.d(hq0Var.c);
            float d3 = gq0Var.i.d(hq0Var.d);
            canvas.save();
            float U13 = am.U1(0.7f, 1.0f, d) * gq0Var.j.a(0.02f);
            canvas.scale(U13, U13, U12, X1);
            paint2.setColor(jwb.r1(d, gq0Var.f.a(hq0Var.g, false)));
            canvas.drawRoundRect(rectF, am.M(9.0f), am.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f7 = 1.0f - d2;
                float U14 = am.U1(0.75f, 1.0f, f7);
                canvas.scale(U14, U14, U12, X1);
                canvas.translate(0.0f, am.M(-10.0f) * d2);
                float f8 = f7 * d;
                int r1 = jwb.r1(f8, emVar.a(hq0Var.h, false));
                if (hoVar.a0 != r1) {
                    hoVar.a0 = r1;
                    hoVar.b0 = new PorterDuffColorFilter(r1, PorterDuff.Mode.SRC_IN);
                }
                hoVar.u(jwb.r1(f8, emVar.a(hq0Var.h, false)));
                hoVar.p(rectF);
                hoVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float U15 = am.U1(0.75f, 1.0f, d2);
                canvas.scale(U15, U15, U12, X1);
                canvas.translate(0.0f, (1.0f - d2) * am.M(10.0f));
                bk2 bk2Var3 = bk2Var;
                bk2Var3.b(jwb.r1(d2 * d, emVar.a(hq0Var.h, false)));
                bk2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                bk2Var3.draw(canvas);
                canvas.restore();
                f4 = 0.0f;
            } else {
                f4 = 0.0f;
            }
            if (d3 > f4) {
                int r12 = jwb.r1(d * d3, emVar.a(hq0Var.h, false));
                pf1 pf1Var3 = pf1Var;
                pf1Var3.b(r12, 64);
                iq0Var = this;
                pf1Var3.a(am.M(8.0f), canvas, rectF, iq0Var);
            } else {
                iq0Var = this;
            }
            if (gq0Var.m != jwb.r1(0.15f, hq0Var.h)) {
                int r13 = jwb.r1(0.15f, hq0Var.h);
                gq0Var.m = r13;
                pg0Var = pg0Var2;
                i4 = 1;
                jwb.H1(pg0Var, r13, true);
            } else {
                pg0Var = pg0Var2;
                i4 = 1;
            }
            pg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            pg0Var.draw(canvas);
            canvas.restore();
            if (i8 != 0) {
                i5 = -1;
            } else {
                i5 = i4;
            }
            i7 = i9 + i5;
            iq0Var2 = iq0Var;
            i6 = i4;
            gq0VarArr = gq0VarArr2;
            f5 = f6;
            i = i8;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        int i;
        jq jqVar = this.e;
        boolean z = ((hq0) jqVar.c).a;
        if (!z && !((hq0) jqVar.d).a) {
            i = 0;
        } else {
            i = 1;
        }
        if (z) {
            hq0 hq0Var = (hq0) jqVar.d;
            if (hq0Var.a && ("top".equalsIgnoreCase(hq0Var.i) || "bottom".equalsIgnoreCase(((hq0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return am.M(58.0f);
        }
        return am.M(109.0f);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), zr8.B(109.0f, 1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xkc xkcVar;
        boolean z;
        if (motionEvent.getAction() == 0) {
            gq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{16842919, 16842910});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                gq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                gq0 gq0Var = this.h;
                if (a2 == gq0Var && (xkcVar = this.n) != null) {
                    if (gq0Var == this.f[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xkcVar.a(Boolean.valueOf(z));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        if (this.h == null) {
            return false;
        }
        return true;
    }

    public void setOnButtonClickListener(xkc xkcVar) {
        this.n = xkcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        gq0[] gq0VarArr = this.f;
        gq0 gq0Var = gq0VarArr[0];
        if (gq0Var.n != drawable && gq0Var.o != drawable) {
            gq0 gq0Var2 = gq0VarArr[1];
            if (gq0Var2.n != drawable && gq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
