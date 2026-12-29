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
public abstract class vq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final sn c;
    public final rm d;
    public wq e;
    public final tq0[] f;
    public tq0 h;
    public ubf n;
    public Runnable r;

    public vq0(Context context, ule uleVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        i63 i63Var = i63.h;
        this.c = new sn(this, 0L, 320L, i63Var);
        this.d = new rm(this, 320L, i63Var, 0);
        wq wqVar = new wq((byte) 2, false);
        wqVar.c = new Object();
        wqVar.d = new Object();
        this.e = wqVar;
        this.f = r9;
        setWillNotDraw(false);
        paint2.setColor(yle.q1(0.1f, -16777216));
        wq wqVar2 = this.e;
        int u0 = yle.u0(yle.X5, uleVar);
        wqVar2.b = u0;
        paint.setColor(u0);
        tq0[] tq0VarArr = {new tq0(this), new tq0(this)};
    }

    public static void b(uo uoVar, uq0 uq0Var, boolean z) {
        uoVar.a();
        if (uq0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) uq0Var.e);
            spannableStringBuilder.setSpan(new nn(uq0Var.f, 1.4f, uoVar.a.getFontMetricsInt()), 0, 1, 33);
            uoVar.t(spannableStringBuilder, z, true);
            return;
        }
        uoVar.t(uq0Var.e, z, true);
    }

    public final tq0 a(float f, float f2) {
        Object obj;
        int i = 0;
        while (true) {
            tq0[] tq0VarArr = this.f;
            if (i < tq0VarArr.length) {
                wq wqVar = this.e;
                if (i == 0) {
                    obj = wqVar.c;
                } else {
                    obj = wqVar.d;
                }
                uq0 uq0Var = (uq0) obj;
                if (tq0VarArr[i].a.contains(f, f2) && uq0Var.a && uq0Var.b) {
                    return tq0VarArr[i];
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
        vf1 vf1Var;
        float f;
        float f2;
        int i2;
        yj2 yj2Var;
        float f3;
        float f4;
        int i3;
        float f5;
        float f6;
        float f7;
        vq0 vq0Var;
        qw9 qw9Var;
        int i4;
        int i5;
        vq0 vq0Var2 = this;
        float height = vq0Var2.getHeight() - vq0Var2.c.f(false, vq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, vq0Var2.getWidth(), height, vq0Var2.b);
        int a = vq0Var2.d.a(vq0Var2.e.b, false);
        Paint paint = vq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, vq0Var2.getWidth(), vq0Var2.getHeight(), paint);
        float f8 = height;
        String str = ((uq0) vq0Var2.e.d).i;
        tq0[] tq0VarArr = vq0Var2.f;
        int i6 = 1;
        if (tq0VarArr[1].b.c < tq0VarArr[0].b.c) {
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
            tq0 tq0Var = tq0VarArr[i7];
            wq wqVar = vq0Var2.e;
            if (i7 == 0) {
                obj = wqVar.c;
            } else {
                obj = wqVar.d;
            }
            uq0 uq0Var = (uq0) obj;
            sn snVar = tq0Var.b;
            vf1 vf1Var2 = tq0Var.p;
            Paint paint2 = tq0Var.k;
            qw9 qw9Var2 = tq0Var.n;
            yj2 yj2Var2 = tq0Var.o;
            rm rmVar = tq0Var.g;
            uo uoVar = tq0Var.l;
            tq0[] tq0VarArr2 = tq0VarArr;
            RectF rectF = tq0Var.a;
            float f9 = f8;
            float e = snVar.e(uq0Var.a);
            boolean z = uq0Var.a;
            int i8 = i;
            sn snVar2 = tq0Var.c;
            int i9 = i7;
            if (!z) {
                f2 = snVar2.c;
                vf1Var = vf1Var2;
            } else {
                wq wqVar2 = vq0Var2.e;
                vf1Var = vf1Var2;
                if (((uq0) wqVar2.d).a && ((uq0) wqVar2.c).a) {
                    if (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    f = i2;
                } else {
                    f = 0.0f;
                }
                f2 = snVar2.f(false, f);
            }
            boolean z2 = uq0Var.a;
            sn snVar3 = tq0Var.d;
            if (!z2) {
                f4 = snVar3.c;
                yj2Var = yj2Var2;
            } else {
                wq wqVar3 = vq0Var2.e;
                yj2Var = yj2Var2;
                if (((uq0) wqVar3.d).a && ((uq0) wqVar3.c).a) {
                    if (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    f3 = i3;
                } else {
                    f3 = 0.0f;
                }
                f4 = snVar3.f(false, f3);
            }
            boolean z3 = uq0Var.a;
            sn snVar4 = tq0Var.e;
            if (!z3) {
                f6 = snVar4.c;
            } else {
                wq wqVar4 = vq0Var2.e;
                if (((uq0) wqVar4.d).a && ((uq0) wqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) {
                    f5 = 0.0f;
                } else {
                    f5 = 1.0f;
                }
                f6 = snVar4.f(false, f5);
            }
            float V1 = nm.V1((getWidth() - nm.M(26.0f)) / 2.0f, getWidth() - nm.M(16.0f), f6) / 2.0f;
            float V12 = nm.V1(nm.M(8.0f), ((getWidth() - nm.M(26.0f)) / 2.0f) + nm.M(18.0f), f2) + V1;
            float M = nm.M(44.0f) / 2.0f;
            float Y1 = f9 + nm.Y1(f4, nm.M(7.0f), nm.M(58.0f)) + M;
            rectF.set(V12 - V1, Y1 - M, V1 + V12, M + Y1);
            float e2 = tq0Var.h.e(uq0Var.c);
            float e3 = tq0Var.i.e(uq0Var.d);
            canvas.save();
            float V13 = nm.V1(0.7f, 1.0f, e) * tq0Var.j.a(0.02f);
            canvas.scale(V13, V13, V12, Y1);
            paint2.setColor(yle.q1(e, tq0Var.f.a(uq0Var.g, false)));
            canvas.drawRoundRect(rectF, nm.M(9.0f), nm.M(9.0f), paint2);
            if (e2 < 1.0f) {
                canvas.save();
                float f10 = 1.0f - e2;
                float V14 = nm.V1(0.75f, 1.0f, f10);
                canvas.scale(V14, V14, V12, Y1);
                canvas.translate(0.0f, nm.M(-10.0f) * e2);
                float f11 = f10 * e;
                int q1 = yle.q1(f11, rmVar.a(uq0Var.h, false));
                if (uoVar.a0 != q1) {
                    uoVar.a0 = q1;
                    uoVar.b0 = new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN);
                }
                uoVar.u(yle.q1(f11, rmVar.a(uq0Var.h, false)));
                uoVar.p(rectF);
                uoVar.draw(canvas);
                canvas.restore();
            }
            if (e2 > 0.0f) {
                canvas.save();
                float V15 = nm.V1(0.75f, 1.0f, e2);
                canvas.scale(V15, V15, V12, Y1);
                canvas.translate(0.0f, (1.0f - e2) * nm.M(10.0f));
                yj2 yj2Var3 = yj2Var;
                yj2Var3.b(yle.q1(e2 * e, rmVar.a(uq0Var.h, false)));
                yj2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                yj2Var3.draw(canvas);
                canvas.restore();
                f7 = 0.0f;
            } else {
                f7 = 0.0f;
            }
            if (e3 > f7) {
                int q12 = yle.q1(e * e3, rmVar.a(uq0Var.h, false));
                vf1 vf1Var3 = vf1Var;
                vf1Var3.b(q12, 64);
                vq0Var = this;
                vf1Var3.a(nm.M(8.0f), canvas, rectF, vq0Var);
            } else {
                vq0Var = this;
            }
            if (tq0Var.m != yle.q1(0.15f, uq0Var.h)) {
                int q13 = yle.q1(0.15f, uq0Var.h);
                tq0Var.m = q13;
                qw9Var = qw9Var2;
                i4 = 1;
                yle.G1(qw9Var, q13, true);
            } else {
                qw9Var = qw9Var2;
                i4 = 1;
            }
            qw9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            qw9Var.draw(canvas);
            canvas.restore();
            if (i8 != 0) {
                i5 = -1;
            } else {
                i5 = i4;
            }
            i7 = i9 + i5;
            vq0Var2 = vq0Var;
            i6 = i4;
            tq0VarArr = tq0VarArr2;
            f8 = f9;
            i = i8;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        int i;
        wq wqVar = this.e;
        boolean z = ((uq0) wqVar.c).a;
        if (!z && !((uq0) wqVar.d).a) {
            i = 0;
        } else {
            i = 1;
        }
        if (z) {
            uq0 uq0Var = (uq0) wqVar.d;
            if (uq0Var.a && ("top".equalsIgnoreCase(uq0Var.i) || "bottom".equalsIgnoreCase(((uq0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return nm.M(58.0f);
        }
        return nm.M(109.0f);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(109.0f) + 1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ubf ubfVar;
        boolean z;
        if (motionEvent.getAction() == 0) {
            tq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{16842919, 16842910});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                tq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                tq0 tq0Var = this.h;
                if (a2 == tq0Var && (ubfVar = this.n) != null) {
                    if (tq0Var == this.f[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ubfVar.a(Boolean.valueOf(z));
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

    public void setOnButtonClickListener(ubf ubfVar) {
        this.n = ubfVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        tq0[] tq0VarArr = this.f;
        tq0 tq0Var = tq0VarArr[0];
        if (tq0Var.n != drawable && tq0Var.o != drawable) {
            tq0 tq0Var2 = tq0VarArr[1];
            if (tq0Var2.n != drawable && tq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
