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
public abstract class hq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final gn c;
    public final fm d;
    public jq e;
    public final fq0[] f;
    public fq0 h;
    public glc n;
    public Runnable r;

    public hq0(Context context, iwb iwbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        t63 t63Var = t63.h;
        this.c = new gn(this, 0L, 320L, t63Var);
        this.d = new fm(this, 320L, t63Var, 0);
        jq jqVar = new jq((byte) 2, false);
        jqVar.c = new Object();
        jqVar.d = new Object();
        this.e = jqVar;
        this.f = r9;
        setWillNotDraw(false);
        paint2.setColor(nwb.r1(0.1f, -16777216));
        jq jqVar2 = this.e;
        int w0 = nwb.w0(nwb.d6, iwbVar);
        jqVar2.b = w0;
        paint.setColor(w0);
        fq0[] fq0VarArr = {new fq0(this), new fq0(this)};
    }

    public static void b(ho hoVar, gq0 gq0Var, boolean z) {
        hoVar.a();
        if (gq0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) gq0Var.e);
            spannableStringBuilder.setSpan(new bn(gq0Var.f, 1.4f, hoVar.a.getFontMetricsInt()), 0, 1, 33);
            hoVar.t(spannableStringBuilder, z, true);
            return;
        }
        hoVar.t(gq0Var.e, z, true);
    }

    public final fq0 a(float f, float f2) {
        Object obj;
        int i = 0;
        while (true) {
            fq0[] fq0VarArr = this.f;
            if (i < fq0VarArr.length) {
                jq jqVar = this.e;
                if (i == 0) {
                    obj = jqVar.c;
                } else {
                    obj = jqVar.d;
                }
                gq0 gq0Var = (gq0) obj;
                if (fq0VarArr[i].a.contains(f, f2) && gq0Var.a && gq0Var.b) {
                    return fq0VarArr[i];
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
        qf1 qf1Var;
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
        hq0 hq0Var;
        pg0 pg0Var;
        int i4;
        int i5;
        hq0 hq0Var2 = this;
        float height = hq0Var2.getHeight() - hq0Var2.c.e(false, hq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, hq0Var2.getWidth(), height, hq0Var2.b);
        int a = hq0Var2.d.a(hq0Var2.e.b, false);
        Paint paint = hq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, hq0Var2.getWidth(), hq0Var2.getHeight(), paint);
        float f5 = height;
        String str = ((gq0) hq0Var2.e.d).i;
        fq0[] fq0VarArr = hq0Var2.f;
        int i6 = 1;
        if (fq0VarArr[1].b.c < fq0VarArr[0].b.c) {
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
            fq0 fq0Var = fq0VarArr[i7];
            jq jqVar = hq0Var2.e;
            if (i7 == 0) {
                obj = jqVar.c;
            } else {
                obj = jqVar.d;
            }
            gq0 gq0Var = (gq0) obj;
            gn gnVar = fq0Var.b;
            qf1 qf1Var2 = fq0Var.p;
            Paint paint2 = fq0Var.k;
            pg0 pg0Var2 = fq0Var.n;
            bk2 bk2Var2 = fq0Var.o;
            fm fmVar = fq0Var.g;
            ho hoVar = fq0Var.l;
            fq0[] fq0VarArr2 = fq0VarArr;
            RectF rectF = fq0Var.a;
            float f6 = f5;
            float d = gnVar.d(gq0Var.a);
            boolean z = gq0Var.a;
            int i8 = i;
            gn gnVar2 = fq0Var.c;
            int i9 = i7;
            if (!z) {
                e = gnVar2.c;
                qf1Var = qf1Var2;
            } else {
                jq jqVar2 = hq0Var2.e;
                qf1Var = qf1Var2;
                if (((gq0) jqVar2.d).a && ((gq0) jqVar2.c).a) {
                    if (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    f = i2;
                } else {
                    f = 0.0f;
                }
                e = gnVar2.e(false, f);
            }
            boolean z2 = gq0Var.a;
            gn gnVar3 = fq0Var.d;
            if (!z2) {
                e2 = gnVar3.c;
                bk2Var = bk2Var2;
            } else {
                jq jqVar3 = hq0Var2.e;
                bk2Var = bk2Var2;
                if (((gq0) jqVar3.d).a && ((gq0) jqVar3.c).a) {
                    if (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i9 == 0) : i9 == 0) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    f2 = i3;
                } else {
                    f2 = 0.0f;
                }
                e2 = gnVar3.e(false, f2);
            }
            boolean z3 = gq0Var.a;
            gn gnVar4 = fq0Var.e;
            if (!z3) {
                e3 = gnVar4.c;
            } else {
                jq jqVar4 = hq0Var2.e;
                if (((gq0) jqVar4.d).a && ((gq0) jqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                e3 = gnVar4.e(false, f3);
            }
            float U1 = bm.U1((getWidth() - bm.M(26.0f)) / 2.0f, getWidth() - bm.M(16.0f), e3) / 2.0f;
            float U12 = bm.U1(bm.M(8.0f), ((getWidth() - bm.M(26.0f)) / 2.0f) + bm.M(18.0f), e) + U1;
            float M = bm.M(44.0f) / 2.0f;
            float X1 = f6 + bm.X1(e2, bm.M(7.0f), bm.M(58.0f)) + M;
            rectF.set(U12 - U1, X1 - M, U1 + U12, M + X1);
            float d2 = fq0Var.h.d(gq0Var.c);
            float d3 = fq0Var.i.d(gq0Var.d);
            canvas.save();
            float U13 = bm.U1(0.7f, 1.0f, d) * fq0Var.j.a(0.02f);
            canvas.scale(U13, U13, U12, X1);
            paint2.setColor(nwb.r1(d, fq0Var.f.a(gq0Var.g, false)));
            canvas.drawRoundRect(rectF, bm.M(9.0f), bm.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f7 = 1.0f - d2;
                float U14 = bm.U1(0.75f, 1.0f, f7);
                canvas.scale(U14, U14, U12, X1);
                canvas.translate(0.0f, bm.M(-10.0f) * d2);
                float f8 = f7 * d;
                int r1 = nwb.r1(f8, fmVar.a(gq0Var.h, false));
                if (hoVar.a0 != r1) {
                    hoVar.a0 = r1;
                    hoVar.b0 = new PorterDuffColorFilter(r1, PorterDuff.Mode.SRC_IN);
                }
                hoVar.u(nwb.r1(f8, fmVar.a(gq0Var.h, false)));
                hoVar.p(rectF);
                hoVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float U15 = bm.U1(0.75f, 1.0f, d2);
                canvas.scale(U15, U15, U12, X1);
                canvas.translate(0.0f, (1.0f - d2) * bm.M(10.0f));
                bk2 bk2Var3 = bk2Var;
                bk2Var3.b(nwb.r1(d2 * d, fmVar.a(gq0Var.h, false)));
                bk2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                bk2Var3.draw(canvas);
                canvas.restore();
                f4 = 0.0f;
            } else {
                f4 = 0.0f;
            }
            if (d3 > f4) {
                int r12 = nwb.r1(d * d3, fmVar.a(gq0Var.h, false));
                qf1 qf1Var3 = qf1Var;
                qf1Var3.b(r12, 64);
                hq0Var = this;
                qf1Var3.a(bm.M(8.0f), canvas, rectF, hq0Var);
            } else {
                hq0Var = this;
            }
            if (fq0Var.m != nwb.r1(0.15f, gq0Var.h)) {
                int r13 = nwb.r1(0.15f, gq0Var.h);
                fq0Var.m = r13;
                pg0Var = pg0Var2;
                i4 = 1;
                nwb.H1(pg0Var, r13, true);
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
            hq0Var2 = hq0Var;
            i6 = i4;
            fq0VarArr = fq0VarArr2;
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
        boolean z = ((gq0) jqVar.c).a;
        if (!z && !((gq0) jqVar.d).a) {
            i = 0;
        } else {
            i = 1;
        }
        if (z) {
            gq0 gq0Var = (gq0) jqVar.d;
            if (gq0Var.a && ("top".equalsIgnoreCase(gq0Var.i) || "bottom".equalsIgnoreCase(((gq0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return bm.M(58.0f);
        }
        return bm.M(109.0f);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), js8.B(109.0f, 1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        glc glcVar;
        boolean z;
        if (motionEvent.getAction() == 0) {
            fq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{16842919, 16842910});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                fq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                fq0 fq0Var = this.h;
                if (a2 == fq0Var && (glcVar = this.n) != null) {
                    if (fq0Var == this.f[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    glcVar.a(Boolean.valueOf(z));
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

    public void setOnButtonClickListener(glc glcVar) {
        this.n = glcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        fq0[] fq0VarArr = this.f;
        fq0 fq0Var = fq0VarArr[0];
        if (fq0Var.n != drawable && fq0Var.o != drawable) {
            fq0 fq0Var2 = fq0VarArr[1];
            if (fq0Var2.n != drawable && fq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
