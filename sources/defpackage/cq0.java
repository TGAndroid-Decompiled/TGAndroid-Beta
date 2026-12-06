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
public abstract class cq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final zm c;
    public final yl d;
    public cq e;
    public final aq0[] f;
    public aq0 h;
    public mkc n;
    public Runnable r;

    public cq0(Context context, nvb nvbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        n63 n63Var = n63.h;
        this.c = new zm(this, 0L, 320L, n63Var);
        this.d = new yl(this, 320L, n63Var, 0);
        cq cqVar = new cq((byte) 2, false);
        cqVar.c = new Object();
        cqVar.d = new Object();
        this.e = cqVar;
        this.f = r9;
        setWillNotDraw(false);
        paint2.setColor(svb.r1(0.1f, -16777216));
        cq cqVar2 = this.e;
        int w0 = svb.w0(svb.d6, nvbVar);
        cqVar2.b = w0;
        paint.setColor(w0);
        aq0[] aq0VarArr = {new aq0(this), new aq0(this)};
    }

    public static void b(zn znVar, bq0 bq0Var, boolean z) {
        znVar.a();
        if (bq0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) bq0Var.e);
            spannableStringBuilder.setSpan(new um(bq0Var.f, 1.4f, znVar.a.getFontMetricsInt()), 0, 1, 33);
            znVar.t(spannableStringBuilder, z, true);
            return;
        }
        znVar.t(bq0Var.e, z, true);
    }

    public final aq0 a(float f, float f2) {
        Object obj;
        int i = 0;
        while (true) {
            aq0[] aq0VarArr = this.f;
            if (i < aq0VarArr.length) {
                cq cqVar = this.e;
                if (i == 0) {
                    obj = cqVar.c;
                } else {
                    obj = cqVar.d;
                }
                bq0 bq0Var = (bq0) obj;
                if (aq0VarArr[i].a.contains(f, f2) && bq0Var.a && bq0Var.b) {
                    return aq0VarArr[i];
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
        mf1 mf1Var;
        float f;
        float e;
        int i2;
        xj2 xj2Var;
        float f2;
        float e2;
        int i3;
        float f3;
        float e3;
        float f4;
        cq0 cq0Var;
        kg0 kg0Var;
        int i4;
        int i5;
        cq0 cq0Var2 = this;
        float height = cq0Var2.getHeight() - cq0Var2.c.e(false, cq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, cq0Var2.getWidth(), height, cq0Var2.b);
        int a = cq0Var2.d.a(cq0Var2.e.b, false);
        Paint paint = cq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, cq0Var2.getWidth(), cq0Var2.getHeight(), paint);
        float f5 = height;
        String str = ((bq0) cq0Var2.e.d).i;
        aq0[] aq0VarArr = cq0Var2.f;
        int i6 = 1;
        if (aq0VarArr[1].b.c < aq0VarArr[0].b.c) {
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
            aq0 aq0Var = aq0VarArr[i7];
            cq cqVar = cq0Var2.e;
            if (i7 == 0) {
                obj = cqVar.c;
            } else {
                obj = cqVar.d;
            }
            bq0 bq0Var = (bq0) obj;
            zm zmVar = aq0Var.b;
            mf1 mf1Var2 = aq0Var.p;
            Paint paint2 = aq0Var.k;
            kg0 kg0Var2 = aq0Var.n;
            xj2 xj2Var2 = aq0Var.o;
            yl ylVar = aq0Var.g;
            zn znVar = aq0Var.l;
            aq0[] aq0VarArr2 = aq0VarArr;
            RectF rectF = aq0Var.a;
            float f6 = f5;
            float d = zmVar.d(bq0Var.a);
            boolean z = bq0Var.a;
            int i8 = i;
            zm zmVar2 = aq0Var.c;
            int i9 = i7;
            if (!z) {
                e = zmVar2.c;
                mf1Var = mf1Var2;
            } else {
                cq cqVar2 = cq0Var2.e;
                mf1Var = mf1Var2;
                if (((bq0) cqVar2.d).a && ((bq0) cqVar2.c).a) {
                    if (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    f = i2;
                } else {
                    f = 0.0f;
                }
                e = zmVar2.e(false, f);
            }
            boolean z2 = bq0Var.a;
            zm zmVar3 = aq0Var.d;
            if (!z2) {
                e2 = zmVar3.c;
                xj2Var = xj2Var2;
            } else {
                cq cqVar3 = cq0Var2.e;
                xj2Var = xj2Var2;
                if (((bq0) cqVar3.d).a && ((bq0) cqVar3.c).a) {
                    if (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    f2 = i3;
                } else {
                    f2 = 0.0f;
                }
                e2 = zmVar3.e(false, f2);
            }
            boolean z3 = bq0Var.a;
            zm zmVar4 = aq0Var.e;
            if (!z3) {
                e3 = zmVar4.c;
            } else {
                cq cqVar4 = cq0Var2.e;
                if (((bq0) cqVar4.d).a && ((bq0) cqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                e3 = zmVar4.e(false, f3);
            }
            float T1 = ul.T1((getWidth() - ul.M(26.0f)) / 2.0f, getWidth() - ul.M(16.0f), e3) / 2.0f;
            float T12 = ul.T1(ul.M(8.0f), ((getWidth() - ul.M(26.0f)) / 2.0f) + ul.M(18.0f), e) + T1;
            float M = ul.M(44.0f) / 2.0f;
            float W1 = f6 + ul.W1(e2, ul.M(7.0f), ul.M(58.0f)) + M;
            rectF.set(T12 - T1, W1 - M, T1 + T12, M + W1);
            float d2 = aq0Var.h.d(bq0Var.c);
            float d3 = aq0Var.i.d(bq0Var.d);
            canvas.save();
            float T13 = ul.T1(0.7f, 1.0f, d) * aq0Var.j.a(0.02f);
            canvas.scale(T13, T13, T12, W1);
            paint2.setColor(svb.r1(d, aq0Var.f.a(bq0Var.g, false)));
            canvas.drawRoundRect(rectF, ul.M(9.0f), ul.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f7 = 1.0f - d2;
                float T14 = ul.T1(0.75f, 1.0f, f7);
                canvas.scale(T14, T14, T12, W1);
                canvas.translate(0.0f, ul.M(-10.0f) * d2);
                float f8 = f7 * d;
                int r1 = svb.r1(f8, ylVar.a(bq0Var.h, false));
                if (znVar.a0 != r1) {
                    znVar.a0 = r1;
                    znVar.b0 = new PorterDuffColorFilter(r1, PorterDuff.Mode.SRC_IN);
                }
                znVar.u(svb.r1(f8, ylVar.a(bq0Var.h, false)));
                znVar.p(rectF);
                znVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float T15 = ul.T1(0.75f, 1.0f, d2);
                canvas.scale(T15, T15, T12, W1);
                canvas.translate(0.0f, (1.0f - d2) * ul.M(10.0f));
                xj2 xj2Var3 = xj2Var;
                xj2Var3.b(svb.r1(d2 * d, ylVar.a(bq0Var.h, false)));
                xj2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                xj2Var3.draw(canvas);
                canvas.restore();
                f4 = 0.0f;
            } else {
                f4 = 0.0f;
            }
            if (d3 > f4) {
                int r12 = svb.r1(d * d3, ylVar.a(bq0Var.h, false));
                mf1 mf1Var3 = mf1Var;
                mf1Var3.b(r12, 64);
                cq0Var = this;
                mf1Var3.a(ul.M(8.0f), canvas, rectF, cq0Var);
            } else {
                cq0Var = this;
            }
            if (aq0Var.m != svb.r1(0.15f, bq0Var.h)) {
                int r13 = svb.r1(0.15f, bq0Var.h);
                aq0Var.m = r13;
                kg0Var = kg0Var2;
                i4 = 1;
                svb.H1(kg0Var, r13, true);
            } else {
                kg0Var = kg0Var2;
                i4 = 1;
            }
            kg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            kg0Var.draw(canvas);
            canvas.restore();
            if (i8 != 0) {
                i5 = -1;
            } else {
                i5 = i4;
            }
            i7 = i9 + i5;
            cq0Var2 = cq0Var;
            i6 = i4;
            aq0VarArr = aq0VarArr2;
            f5 = f6;
            i = i8;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        int i;
        cq cqVar = this.e;
        boolean z = ((bq0) cqVar.c).a;
        if (!z && !((bq0) cqVar.d).a) {
            i = 0;
        } else {
            i = 1;
        }
        if (z) {
            bq0 bq0Var = (bq0) cqVar.d;
            if (bq0Var.a && ("top".equalsIgnoreCase(bq0Var.i) || "bottom".equalsIgnoreCase(((bq0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return ul.M(58.0f);
        }
        return ul.M(109.0f);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), er8.B(109.0f, 1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mkc mkcVar;
        boolean z;
        if (motionEvent.getAction() == 0) {
            aq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{16842919, 16842910});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                aq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                aq0 aq0Var = this.h;
                if (a2 == aq0Var && (mkcVar = this.n) != null) {
                    if (aq0Var == this.f[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mkcVar.a(Boolean.valueOf(z));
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

    public void setOnButtonClickListener(mkc mkcVar) {
        this.n = mkcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        aq0[] aq0VarArr = this.f;
        aq0 aq0Var = aq0VarArr[0];
        if (aq0Var.n != drawable && aq0Var.o != drawable) {
            aq0 aq0Var2 = aq0VarArr[1];
            if (aq0Var2.n != drawable && aq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
