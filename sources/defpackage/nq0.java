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
public abstract class nq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final un c;
    public final tm d;
    public yq e;
    public final lq0[] f;
    public lq0 h;
    public yjf n;
    public Runnable r;

    public nq0(Context context, wue wueVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        t43 t43Var = t43.h;
        this.c = new un(this, 0L, 320L, t43Var);
        this.d = new tm(this, 320L, t43Var, 0);
        yq yqVar = new yq((byte) 2, false);
        yqVar.c = new Object();
        yqVar.d = new Object();
        this.e = yqVar;
        this.f = r9;
        setWillNotDraw(false);
        paint2.setColor(ave.q1(0.1f, -16777216));
        yq yqVar2 = this.e;
        int u0 = ave.u0(ave.X5, wueVar);
        yqVar2.b = u0;
        paint.setColor(u0);
        lq0[] lq0VarArr = {new lq0(this), new lq0(this)};
    }

    public static void b(wo woVar, mq0 mq0Var, boolean z) {
        woVar.a();
        if (mq0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) mq0Var.e);
            spannableStringBuilder.setSpan(new pn(mq0Var.f, 1.4f, woVar.a.getFontMetricsInt()), 0, 1, 33);
            woVar.t(spannableStringBuilder, z, true);
            return;
        }
        woVar.t(mq0Var.e, z, true);
    }

    public final lq0 a(float f, float f2) {
        Object obj;
        int i = 0;
        while (true) {
            lq0[] lq0VarArr = this.f;
            if (i < lq0VarArr.length) {
                yq yqVar = this.e;
                if (i == 0) {
                    obj = yqVar.c;
                } else {
                    obj = yqVar.d;
                }
                mq0 mq0Var = (mq0) obj;
                if (lq0VarArr[i].a.contains(f, f2) && mq0Var.a && mq0Var.b) {
                    return lq0VarArr[i];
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
        gf1 gf1Var;
        float f;
        float f2;
        int i2;
        mi2 mi2Var;
        float f3;
        float f4;
        int i3;
        float f5;
        float f6;
        float f7;
        nq0 nq0Var;
        rq9 rq9Var;
        int i4;
        int i5;
        nq0 nq0Var2 = this;
        float height = nq0Var2.getHeight() - nq0Var2.c.f(false, nq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, nq0Var2.getWidth(), height, nq0Var2.b);
        int a = nq0Var2.d.a(nq0Var2.e.b, false);
        Paint paint = nq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, nq0Var2.getWidth(), nq0Var2.getHeight(), paint);
        float f8 = height;
        String str = ((mq0) nq0Var2.e.d).i;
        lq0[] lq0VarArr = nq0Var2.f;
        int i6 = 1;
        if (lq0VarArr[1].b.c < lq0VarArr[0].b.c) {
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
            lq0 lq0Var = lq0VarArr[i7];
            yq yqVar = nq0Var2.e;
            if (i7 == 0) {
                obj = yqVar.c;
            } else {
                obj = yqVar.d;
            }
            mq0 mq0Var = (mq0) obj;
            un unVar = lq0Var.b;
            gf1 gf1Var2 = lq0Var.p;
            Paint paint2 = lq0Var.k;
            rq9 rq9Var2 = lq0Var.n;
            mi2 mi2Var2 = lq0Var.o;
            tm tmVar = lq0Var.g;
            wo woVar = lq0Var.l;
            lq0[] lq0VarArr2 = lq0VarArr;
            RectF rectF = lq0Var.a;
            float f9 = f8;
            float e = unVar.e(mq0Var.a);
            boolean z = mq0Var.a;
            int i8 = i;
            un unVar2 = lq0Var.c;
            int i9 = i7;
            if (!z) {
                f2 = unVar2.c;
                gf1Var = gf1Var2;
            } else {
                yq yqVar2 = nq0Var2.e;
                gf1Var = gf1Var2;
                if (((mq0) yqVar2.d).a && ((mq0) yqVar2.c).a) {
                    if (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    f = i2;
                } else {
                    f = 0.0f;
                }
                f2 = unVar2.f(false, f);
            }
            boolean z2 = mq0Var.a;
            un unVar3 = lq0Var.d;
            if (!z2) {
                f4 = unVar3.c;
                mi2Var = mi2Var2;
            } else {
                yq yqVar3 = nq0Var2.e;
                mi2Var = mi2Var2;
                if (((mq0) yqVar3.d).a && ((mq0) yqVar3.c).a) {
                    if (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    f3 = i3;
                } else {
                    f3 = 0.0f;
                }
                f4 = unVar3.f(false, f3);
            }
            boolean z3 = mq0Var.a;
            un unVar4 = lq0Var.e;
            if (!z3) {
                f6 = unVar4.c;
            } else {
                yq yqVar4 = nq0Var2.e;
                if (((mq0) yqVar4.d).a && ((mq0) yqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) {
                    f5 = 0.0f;
                } else {
                    f5 = 1.0f;
                }
                f6 = unVar4.f(false, f5);
            }
            float V1 = pm.V1((getWidth() - pm.M(26.0f)) / 2.0f, getWidth() - pm.M(16.0f), f6) / 2.0f;
            float V12 = pm.V1(pm.M(8.0f), ((getWidth() - pm.M(26.0f)) / 2.0f) + pm.M(18.0f), f2) + V1;
            float M = pm.M(44.0f) / 2.0f;
            float Y1 = f9 + pm.Y1(f4, pm.M(7.0f), pm.M(58.0f)) + M;
            rectF.set(V12 - V1, Y1 - M, V1 + V12, M + Y1);
            float e2 = lq0Var.h.e(mq0Var.c);
            float e3 = lq0Var.i.e(mq0Var.d);
            canvas.save();
            float V13 = pm.V1(0.7f, 1.0f, e) * lq0Var.j.a(0.02f);
            canvas.scale(V13, V13, V12, Y1);
            paint2.setColor(ave.q1(e, lq0Var.f.a(mq0Var.g, false)));
            canvas.drawRoundRect(rectF, pm.M(9.0f), pm.M(9.0f), paint2);
            if (e2 < 1.0f) {
                canvas.save();
                float f10 = 1.0f - e2;
                float V14 = pm.V1(0.75f, 1.0f, f10);
                canvas.scale(V14, V14, V12, Y1);
                canvas.translate(0.0f, pm.M(-10.0f) * e2);
                float f11 = f10 * e;
                int q1 = ave.q1(f11, tmVar.a(mq0Var.h, false));
                if (woVar.a0 != q1) {
                    woVar.a0 = q1;
                    woVar.b0 = new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN);
                }
                woVar.u(ave.q1(f11, tmVar.a(mq0Var.h, false)));
                woVar.p(rectF);
                woVar.draw(canvas);
                canvas.restore();
            }
            if (e2 > 0.0f) {
                canvas.save();
                float V15 = pm.V1(0.75f, 1.0f, e2);
                canvas.scale(V15, V15, V12, Y1);
                canvas.translate(0.0f, (1.0f - e2) * pm.M(10.0f));
                mi2 mi2Var3 = mi2Var;
                mi2Var3.b(ave.q1(e2 * e, tmVar.a(mq0Var.h, false)));
                mi2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                mi2Var3.draw(canvas);
                canvas.restore();
                f7 = 0.0f;
            } else {
                f7 = 0.0f;
            }
            if (e3 > f7) {
                int q12 = ave.q1(e * e3, tmVar.a(mq0Var.h, false));
                gf1 gf1Var3 = gf1Var;
                gf1Var3.b(q12, 64);
                nq0Var = this;
                gf1Var3.a(pm.M(8.0f), canvas, rectF, nq0Var);
            } else {
                nq0Var = this;
            }
            if (lq0Var.m != ave.q1(0.15f, mq0Var.h)) {
                int q13 = ave.q1(0.15f, mq0Var.h);
                lq0Var.m = q13;
                rq9Var = rq9Var2;
                i4 = 1;
                ave.G1(rq9Var, q13, true);
            } else {
                rq9Var = rq9Var2;
                i4 = 1;
            }
            rq9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            rq9Var.draw(canvas);
            canvas.restore();
            if (i8 != 0) {
                i5 = -1;
            } else {
                i5 = i4;
            }
            i7 = i9 + i5;
            nq0Var2 = nq0Var;
            i6 = i4;
            lq0VarArr = lq0VarArr2;
            f8 = f9;
            i = i8;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        int i;
        yq yqVar = this.e;
        boolean z = ((mq0) yqVar.c).a;
        if (!z && !((mq0) yqVar.d).a) {
            i = 0;
        } else {
            i = 1;
        }
        if (z) {
            mq0 mq0Var = (mq0) yqVar.d;
            if (mq0Var.a && ("top".equalsIgnoreCase(mq0Var.i) || "bottom".equalsIgnoreCase(((mq0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return pm.M(58.0f);
        }
        return pm.M(109.0f);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(109.0f) + 1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yjf yjfVar;
        boolean z;
        if (motionEvent.getAction() == 0) {
            lq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{16842919, 16842910});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                lq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                lq0 lq0Var = this.h;
                if (a2 == lq0Var && (yjfVar = this.n) != null) {
                    if (lq0Var == this.f[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yjfVar.a(Boolean.valueOf(z));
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

    public void setOnButtonClickListener(yjf yjfVar) {
        this.n = yjfVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        lq0[] lq0VarArr = this.f;
        lq0 lq0Var = lq0VarArr[0];
        if (lq0Var.n != drawable && lq0Var.o != drawable) {
            lq0 lq0Var2 = lq0VarArr[1];
            if (lq0Var2.n != drawable && lq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
