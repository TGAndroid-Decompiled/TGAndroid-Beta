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
    public final gn c;
    public final fm d;
    public kq e;
    public final gq0[] f;
    public gq0 h;
    public cnc n;
    public Runnable r;

    public iq0(Context context, cyb cybVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        f73 f73Var = f73.h;
        this.c = new gn(this, 0L, 320L, f73Var);
        this.d = new fm(this, 320L, f73Var, 0);
        kq kqVar = new kq((byte) 2, false);
        kqVar.c = new Object();
        kqVar.d = new Object();
        this.e = kqVar;
        this.f = r9;
        setWillNotDraw(false);
        paint2.setColor(gyb.p1(0.1f, -16777216));
        kq kqVar2 = this.e;
        int u0 = gyb.u0(gyb.X5, cybVar);
        kqVar2.b = u0;
        paint.setColor(u0);
        gq0[] gq0VarArr = {new gq0(this), new gq0(this)};
    }

    public static void b(io ioVar, hq0 hq0Var, boolean z) {
        ioVar.a();
        if (hq0Var.f != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.append((CharSequence) hq0Var.e);
            spannableStringBuilder.setSpan(new bn(hq0Var.f, 1.4f, ioVar.a.getFontMetricsInt()), 0, 1, 33);
            ioVar.t(spannableStringBuilder, z, true);
            return;
        }
        ioVar.t(hq0Var.e, z, true);
    }

    public final gq0 a(float f, float f2) {
        Object obj;
        int i = 0;
        while (true) {
            gq0[] gq0VarArr = this.f;
            if (i < gq0VarArr.length) {
                kq kqVar = this.e;
                if (i == 0) {
                    obj = kqVar.c;
                } else {
                    obj = kqVar.d;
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
        tf1 tf1Var;
        float f;
        float e;
        int i2;
        nk2 nk2Var;
        float f2;
        float e2;
        int i3;
        float f3;
        float e3;
        float f4;
        iq0 iq0Var;
        zv9 zv9Var;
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
            kq kqVar = iq0Var2.e;
            if (i7 == 0) {
                obj = kqVar.c;
            } else {
                obj = kqVar.d;
            }
            hq0 hq0Var = (hq0) obj;
            gn gnVar = gq0Var.b;
            tf1 tf1Var2 = gq0Var.p;
            Paint paint2 = gq0Var.k;
            zv9 zv9Var2 = gq0Var.n;
            nk2 nk2Var2 = gq0Var.o;
            fm fmVar = gq0Var.g;
            io ioVar = gq0Var.l;
            gq0[] gq0VarArr2 = gq0VarArr;
            RectF rectF = gq0Var.a;
            float f6 = f5;
            float d = gnVar.d(hq0Var.a);
            boolean z = hq0Var.a;
            int i8 = i;
            gn gnVar2 = gq0Var.c;
            int i9 = i7;
            if (!z) {
                e = gnVar2.c;
                tf1Var = tf1Var2;
            } else {
                kq kqVar2 = iq0Var2.e;
                tf1Var = tf1Var2;
                if (((hq0) kqVar2.d).a && ((hq0) kqVar2.c).a) {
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
            boolean z2 = hq0Var.a;
            gn gnVar3 = gq0Var.d;
            if (!z2) {
                e2 = gnVar3.c;
                nk2Var = nk2Var2;
            } else {
                kq kqVar3 = iq0Var2.e;
                nk2Var = nk2Var2;
                if (((hq0) kqVar3.d).a && ((hq0) kqVar3.c).a) {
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
            boolean z3 = hq0Var.a;
            gn gnVar4 = gq0Var.e;
            if (!z3) {
                e3 = gnVar4.c;
            } else {
                kq kqVar4 = iq0Var2.e;
                if (((hq0) kqVar4.d).a && ((hq0) kqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) {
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
            float d2 = gq0Var.h.d(hq0Var.c);
            float d3 = gq0Var.i.d(hq0Var.d);
            canvas.save();
            float U13 = bm.U1(0.7f, 1.0f, d) * gq0Var.j.a(0.02f);
            canvas.scale(U13, U13, U12, X1);
            paint2.setColor(gyb.p1(d, gq0Var.f.a(hq0Var.g, false)));
            canvas.drawRoundRect(rectF, bm.M(9.0f), bm.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f7 = 1.0f - d2;
                float U14 = bm.U1(0.75f, 1.0f, f7);
                canvas.scale(U14, U14, U12, X1);
                canvas.translate(0.0f, bm.M(-10.0f) * d2);
                float f8 = f7 * d;
                int p1 = gyb.p1(f8, fmVar.a(hq0Var.h, false));
                if (ioVar.a0 != p1) {
                    ioVar.a0 = p1;
                    ioVar.b0 = new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN);
                }
                ioVar.u(gyb.p1(f8, fmVar.a(hq0Var.h, false)));
                ioVar.p(rectF);
                ioVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float U15 = bm.U1(0.75f, 1.0f, d2);
                canvas.scale(U15, U15, U12, X1);
                canvas.translate(0.0f, (1.0f - d2) * bm.M(10.0f));
                nk2 nk2Var3 = nk2Var;
                nk2Var3.b(gyb.p1(d2 * d, fmVar.a(hq0Var.h, false)));
                nk2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                nk2Var3.draw(canvas);
                canvas.restore();
                f4 = 0.0f;
            } else {
                f4 = 0.0f;
            }
            if (d3 > f4) {
                int p12 = gyb.p1(d * d3, fmVar.a(hq0Var.h, false));
                tf1 tf1Var3 = tf1Var;
                tf1Var3.b(p12, 64);
                iq0Var = this;
                tf1Var3.a(bm.M(8.0f), canvas, rectF, iq0Var);
            } else {
                iq0Var = this;
            }
            if (gq0Var.m != gyb.p1(0.15f, hq0Var.h)) {
                int p13 = gyb.p1(0.15f, hq0Var.h);
                gq0Var.m = p13;
                zv9Var = zv9Var2;
                i4 = 1;
                gyb.F1(zv9Var, p13, true);
            } else {
                zv9Var = zv9Var2;
                i4 = 1;
            }
            zv9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            zv9Var.draw(canvas);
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
        kq kqVar = this.e;
        boolean z = ((hq0) kqVar.c).a;
        if (!z && !((hq0) kqVar.d).a) {
            i = 0;
        } else {
            i = 1;
        }
        if (z) {
            hq0 hq0Var = (hq0) kqVar.d;
            if (hq0Var.a && ("top".equalsIgnoreCase(hq0Var.i) || "bottom".equalsIgnoreCase(((hq0) this.e.d).i))) {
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(109.0f) + 1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cnc cncVar;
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
                if (a2 == gq0Var && (cncVar = this.n) != null) {
                    if (gq0Var == this.f[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cncVar.a(Boolean.valueOf(z));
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

    public void setOnButtonClickListener(cnc cncVar) {
        this.n = cncVar;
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
