package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import org.telegram.tgnet.TLRPC;
public class cn extends Drawable implements mn {
    public boolean H;
    public y2b I;
    public Integer J;
    public int K;
    public PorterDuffColorFilter L;
    public int M;
    public int N;
    public final Rect O;
    public final b1 P;
    public boolean a;
    public final byte b;
    public final OvershootInterpolator c;
    public final un d;
    public final un e;
    public final Drawable[] f;
    public View h;
    public q5a n;
    public final boolean r;
    public final int s;
    public int w;
    public boolean x;
    public Integer y;

    public cn(int i, int i2, View view, boolean z) {
        this.a = false;
        this.c = new OvershootInterpolator(2.0f);
        t43 t43Var = t43.g;
        un unVar = new un(300L, (View) null, t43Var);
        this.d = unVar;
        un unVar2 = new un(300L, (View) null, t43Var);
        this.e = unVar2;
        this.f = new Drawable[2];
        this.w = 255;
        this.O = new Rect();
        this.P = new b1(this, (byte) 19);
        unVar.a = view;
        this.h = view;
        unVar2.a = view;
        this.s = i;
        this.b = i2;
        this.r = z;
    }

    public final void a() {
        if (!this.x) {
            this.x = true;
            Drawable[] drawableArr = this.f;
            Drawable drawable = drawableArr[0];
            if (drawable instanceof en) {
                ((en) drawable).a(this);
            }
            Drawable drawable2 = drawableArr[1];
            if (drawable2 instanceof en) {
                ((en) drawable2).a(this);
            }
        }
    }

    public final void b() {
        if (this.x) {
            this.x = false;
            Drawable[] drawableArr = this.f;
            Drawable drawable = drawableArr[0];
            if (drawable instanceof en) {
                ((en) drawable).n(this);
            }
            Drawable drawable2 = drawableArr[1];
            if (drawable2 instanceof en) {
                ((en) drawable2).n(this);
            }
        }
    }

    public final Drawable c() {
        return this.f[0];
    }

    public final boolean d() {
        if (this.f[0] != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void draw(Canvas canvas) {
        int intrinsicWidth;
        int intrinsicWidth2;
        int intrinsicHeight;
        int intValue;
        float f = this.d.f(false, 1.0f);
        Rect bounds = getBounds();
        Rect rect = this.O;
        rect.set(bounds);
        rect.offset(this.M, this.N);
        float e = this.e.e(this.H);
        int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        b1 b1Var = this.P;
        if (i > 0) {
            y2b y2bVar = this.I;
            y2bVar.c.set(rect);
            y2bVar.e();
            this.I.d();
            y2b y2bVar2 = this.I;
            Integer num = this.J;
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            y2bVar2.a(canvas, ave.q1(e, intValue));
            sh2.e().a(15, b1Var);
        } else {
            sh2.e().h(b1Var);
        }
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[1];
        int i2 = this.s;
        if (drawable != null && f < 1.0f) {
            drawable.setAlpha((int) ((1.0f - f) * this.w));
            if (drawableArr[1].getIntrinsicWidth() < 0) {
                intrinsicWidth2 = i2;
            } else {
                intrinsicWidth2 = drawableArr[1].getIntrinsicWidth();
            }
            if (drawableArr[1].getIntrinsicHeight() < 0) {
                intrinsicHeight = i2;
            } else {
                intrinsicHeight = drawableArr[1].getIntrinsicHeight();
            }
            Drawable drawable2 = drawableArr[1];
            if (drawable2 instanceof en) {
                drawable2.setBounds(rect);
            } else if (this.a) {
                int i3 = intrinsicWidth2 / 2;
                int i4 = intrinsicHeight / 2;
                drawable2.setBounds(rect.centerX() - i3, rect.centerY() - i4, rect.centerX() + i3, rect.centerY() + i4);
            } else {
                int i5 = intrinsicHeight / 2;
                drawable2.setBounds(rect.left, rect.centerY() - i5, rect.left + intrinsicWidth2, rect.centerY() + i5);
            }
            drawableArr[1].setColorFilter(this.L);
            drawableArr[1].draw(canvas);
            drawableArr[1].setColorFilter(null);
        }
        if (drawableArr[0] != null) {
            canvas.save();
            if (drawableArr[0].getIntrinsicWidth() < 0) {
                intrinsicWidth = i2;
            } else {
                intrinsicWidth = drawableArr[0].getIntrinsicWidth();
            }
            if (drawableArr[0].getIntrinsicHeight() >= 0) {
                i2 = drawableArr[0].getIntrinsicHeight();
            }
            Drawable drawable3 = drawableArr[0];
            boolean z = drawable3 instanceof en;
            OvershootInterpolator overshootInterpolator = this.c;
            if (z) {
                vm vmVar = ((en) drawable3).k;
                if (vmVar != null) {
                    vmVar.o0(pm.M(4.0f));
                }
                if (f < 1.0f) {
                    float interpolation = overshootInterpolator.getInterpolation(f);
                    canvas.scale(interpolation, interpolation, rect.centerX(), rect.centerY());
                }
                drawableArr[0].setBounds(rect);
            } else {
                int i6 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (this.a) {
                    if (i6 < 0) {
                        float interpolation2 = overshootInterpolator.getInterpolation(f);
                        canvas.scale(interpolation2, interpolation2, rect.centerX(), rect.centerY());
                    }
                    int i7 = intrinsicWidth / 2;
                    int i8 = i2 / 2;
                    drawableArr[0].setBounds(rect.centerX() - i7, rect.centerY() - i8, rect.centerX() + i7, rect.centerY() + i8);
                } else {
                    if (i6 < 0) {
                        float interpolation3 = overshootInterpolator.getInterpolation(f);
                        canvas.scale(interpolation3, interpolation3, (intrinsicWidth / 2.0f) + rect.left, rect.centerY());
                    }
                    int i9 = i2 / 2;
                    drawableArr[0].setBounds(rect.left, rect.centerY() - i9, rect.left + intrinsicWidth, rect.centerY() + i9);
                }
            }
            drawableArr[0].setAlpha(this.w);
            drawableArr[0].setColorFilter(this.L);
            drawableArr[0].draw(canvas);
            drawableArr[0].setColorFilter(null);
            canvas.restore();
        }
    }

    public final float e() {
        float f;
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[1];
        float f2 = 0.0f;
        un unVar = this.d;
        if (drawable != null) {
            f = 1.0f - unVar.c;
        } else {
            f = 0.0f;
        }
        if (drawableArr[0] != null) {
            f2 = unVar.c;
        }
        return f + f2;
    }

    public final void f() {
        en enVar;
        vm vmVar;
        Drawable drawable = this.f[0];
        if ((drawable instanceof en) && (vmVar = (enVar = (en) drawable).k) != null) {
            enVar.u(vmVar);
            vmVar.u0(false);
        }
    }

    public final void g(Drawable drawable, boolean z) {
        Drawable[] drawableArr = this.f;
        if (drawableArr[0] == drawable) {
            return;
        }
        un unVar = this.d;
        if (z) {
            unVar.f(true, 0.0f);
            Drawable drawable2 = drawableArr[1];
            if (drawable2 != null) {
                if (this.x && (drawable2 instanceof en)) {
                    ((en) drawable2).n(this);
                }
                drawableArr[1] = null;
            }
            drawableArr[1] = drawableArr[0];
            drawableArr[0] = drawable;
        } else {
            unVar.f(true, 1.0f);
            boolean z2 = this.x;
            if (z2) {
                b();
            }
            drawableArr[0] = drawable;
            if (z2) {
                a();
            }
        }
        this.J = null;
        this.L = null;
        this.K = 0;
        f();
        invalidate();
    }

    @Override
    public final int getIntrinsicHeight() {
        return this.s;
    }

    @Override
    public final int getIntrinsicWidth() {
        return this.s;
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    public final void h(TLRPC.Document document, int i, boolean z) {
        int i2;
        int i3;
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[0];
        if ((drawable instanceof en) && document != null && ((en) drawable).h() == document.id) {
            return;
        }
        un unVar = this.d;
        if (z) {
            unVar.f(true, 0.0f);
            Drawable drawable2 = drawableArr[1];
            if (drawable2 != null) {
                if (drawable2 instanceof en) {
                    ((en) drawable2).n(this);
                }
                drawableArr[1] = null;
            }
            drawableArr[1] = drawableArr[0];
            if (document != null) {
                Integer num = this.y;
                if (num != null) {
                    i3 = num.intValue();
                } else {
                    i3 = zhf.w0;
                }
                en l = en.l(i3, i, document);
                drawableArr[0] = l;
                if (this.x) {
                    l.a(this);
                }
            } else {
                drawableArr[0] = null;
            }
        } else {
            unVar.f(true, 1.0f);
            boolean z2 = this.x;
            if (z2) {
                b();
            }
            if (document != null) {
                Integer num2 = this.y;
                if (num2 != null) {
                    i2 = num2.intValue();
                } else {
                    i2 = zhf.w0;
                }
                drawableArr[0] = en.l(i2, i, document);
            } else {
                drawableArr[0] = null;
            }
            if (z2) {
                a();
            }
        }
        this.J = null;
        this.L = null;
        this.K = 0;
        f();
        invalidate();
    }

    public final void i(TLRPC.Document document, boolean z) {
        h(document, this.b, z);
    }

    @Override
    public void invalidate() {
        View view = this.h;
        if (view != null) {
            if (this.r && (view.getParent() instanceof View)) {
                ((View) this.h.getParent()).invalidate();
            } else {
                this.h.invalidate();
            }
        }
        q5a q5aVar = this.n;
        if (q5aVar != null) {
            q5aVar.invalidate();
        }
        invalidateSelf();
    }

    public final boolean j(long j, boolean z) {
        int i;
        int i2;
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[0];
        if ((drawable instanceof en) && ((en) drawable).h() == j) {
            return false;
        }
        byte b = this.b;
        un unVar = this.d;
        if (z) {
            unVar.f(true, 0.0f);
            Drawable drawable2 = drawableArr[1];
            if (drawable2 != null) {
                if (this.x && (drawable2 instanceof en)) {
                    ((en) drawable2).n(this);
                }
                drawableArr[1] = null;
            }
            drawableArr[1] = drawableArr[0];
            Integer num = this.y;
            if (num != null) {
                i2 = num.intValue();
            } else {
                i2 = zhf.w0;
            }
            en m = en.m(i2, j, null, b);
            drawableArr[0] = m;
            if (this.x) {
                m.a(this);
            }
        } else {
            unVar.f(true, 1.0f);
            boolean z2 = this.x;
            if (z2) {
                b();
            }
            Integer num2 = this.y;
            if (num2 != null) {
                i = num2.intValue();
            } else {
                i = zhf.w0;
            }
            drawableArr[0] = en.m(i, j, null, b);
            if (z2) {
                a();
            }
        }
        this.J = null;
        this.L = null;
        this.K = 0;
        f();
        invalidate();
        return true;
    }

    public final void k(Integer num) {
        PorterDuffColorFilter porterDuffColorFilter;
        Integer num2 = this.J;
        if (num2 == null) {
            if (num == null) {
                return;
            }
        } else if (num2.equals(num)) {
            return;
        }
        this.J = num;
        if (num != null) {
            if (this.K != num.intValue()) {
                int intValue = num.intValue();
                this.K = intValue;
                porterDuffColorFilter = new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
            } else {
                return;
            }
        } else {
            porterDuffColorFilter = null;
        }
        this.L = porterDuffColorFilter;
    }

    public final void l(View view) {
        this.d.a = view;
        this.e.a = view;
        this.h = view;
    }

    public final void m(boolean z, boolean z2) {
        if (this.H == z) {
            return;
        }
        if (z2) {
            if (this.I == null) {
                this.I = new y2b(1, 8);
            }
            this.H = z;
            invalidate();
            return;
        }
        this.H = z;
        y2b y2bVar = this.I;
        if (z) {
            if (y2bVar == null) {
                this.I = new y2b(1, 8);
            }
        } else if (y2bVar != null) {
            this.I = null;
        }
        this.e.g(z, true);
        invalidate();
    }

    @Override
    public final void setAlpha(int i) {
        this.w = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public cn(int i, View view, boolean z) {
        this(i, 7, view, z);
    }

    public cn(int i, View view) {
        this(i, 7, view, false);
    }
}
