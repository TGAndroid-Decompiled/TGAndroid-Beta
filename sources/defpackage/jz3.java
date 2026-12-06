package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class jz3 extends View {
    public final nvb E;
    public fkc F;
    public int G;
    public boolean H;
    public long I;
    public boolean J;
    public final int a;
    public final Drawable[] b;
    public final Drawable c;
    public final Drawable d;
    public String e;
    public boolean f;
    public int h;
    public final int[] n;
    public final int[] r;
    public final Paint s;
    public final RectF w;
    public final zm x;
    public final zm y;

    public jz3(Context context, nvb nvbVar) {
        super(context);
        float f;
        if (ul.Q1()) {
            f = 40.0f;
        } else {
            f = 32.0f;
        }
        this.a = ul.M(f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        n63 n63Var = n63.h;
        this.x = new zm(125L, this, n63Var);
        this.y = new zm(125L, this, n63Var);
        this.G = -1;
        this.H = true;
        this.E = nvbVar;
        this.c = getResources().getDrawable(2131232787);
        this.d = getResources().getDrawable(2131232788);
        a();
    }

    public final void a() {
        int i = svb.h5;
        nvb nvbVar = this.E;
        svb.C1(svb.w0(i, nvbVar), this.c);
        svb.C1(svb.w0(i, nvbVar), this.d);
        jt2.b.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.Ef, nvbVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        zm zmVar;
        float f;
        int M2;
        int W1;
        jz3 jz3Var = this;
        int measuredWidth = jz3Var.getMeasuredWidth();
        int measuredHeight = jz3Var.getMeasuredHeight() - ul.M(2.0f);
        Drawable drawable = jz3Var.c;
        boolean z = false;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M3 = jz3Var.h - ul.M(9.0f);
        int measuredHeight2 = jz3Var.getMeasuredHeight() - ul.M(6.34f);
        int M4 = ul.M(9.0f) + jz3Var.h;
        int measuredHeight3 = jz3Var.getMeasuredHeight();
        Drawable drawable2 = jz3Var.d;
        drawable2.setBounds(M3, measuredHeight2, M4, measuredHeight3);
        drawable2.draw(canvas);
        if (jz3Var.e != null) {
            boolean z2 = jz3Var.f;
            nvb nvbVar = jz3Var.E;
            int[] iArr = jz3Var.n;
            zm zmVar2 = jz3Var.x;
            Paint paint = jz3Var.s;
            Drawable[] drawableArr = jz3Var.b;
            RectF rectF = jz3Var.w;
            float f2 = 1.0f;
            int i = jz3Var.a;
            if (z2) {
                int i2 = 0;
                while (i2 < 2) {
                    if (i2 == 0) {
                        zmVar = zmVar2;
                    } else {
                        zmVar = jz3Var.y;
                    }
                    float e = zmVar.e(z, iArr[i2]);
                    boolean z3 = z;
                    float max = Math.max(0.0f, Math.min(f2, -e));
                    rectF.set((int) ((i * (e + f2)) + ul.M((f * 4.0f) + (Math.max(0.0f, Math.min(f2, f)) * 3.0f) + 5.0f)), ul.W1(max, ((ul.M(f2) + i) * i2) + ul.M(3.0f), (jz3Var.getMeasuredHeight() - i) / 2), M2 + i, W1 + i);
                    rectF.inset(ul.M(-2.0f), ul.M(max * (-2.0f)));
                    paint.setColor(svb.r1(ul.T1(f2, 0.5f, max), svb.w0(svb.i6, nvbVar)));
                    canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
                    int i3 = z3;
                    while (i3 < 5) {
                        i3++;
                        int i4 = (i2 * 5) + i3;
                        int M5 = ul.M((i3 << 2) + 8) + (i * i3);
                        int M6 = ((ul.M(f2) + i) * i2) + ul.M(3.0f);
                        drawableArr[i4].setBounds(M5, M6, M5 + i, M6 + i);
                        drawableArr[i4].draw(canvas);
                        f2 = f2;
                    }
                    i2++;
                    jz3Var = this;
                    z = z3;
                }
                boolean z4 = z;
                drawableArr[z4 ? 1 : 0].setBounds(ul.M(5.0f), (getMeasuredHeight() - i) / 2, ul.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
                drawableArr[z4 ? 1 : 0].draw(canvas);
                canvas.drawRect(ul.M(8.45f) + i, ul.M(2.0f), to9.w(8.45f, i, 1), getMeasuredHeight() - ul.M(6.0f), svb.j0);
                return;
            }
            float e2 = zmVar2.e(false, iArr[0]);
            float f3 = i;
            int M7 = ul.M(5.0f);
            float f4 = M7;
            int i5 = M7 + i;
            rectF.set((int) ((f3 * e2) + ul.M((e2 * 4.0f) + 5.0f)), f4, M + i, i5);
            rectF.inset(ul.M(-2.0f), ul.M(-2.0f));
            paint.setColor(svb.w0(svb.i6, nvbVar));
            canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
            for (int i6 = 0; i6 < 6; i6++) {
                Drawable drawable3 = drawableArr[i6];
                if (drawable3 != null) {
                    int M8 = ul.M((i6 << 2) + 5) + (i * i6);
                    float min = ((1.0f - (Math.min(0.5f, Math.abs(i6 - e2)) * 2.0f)) * 0.1f) + 0.9f;
                    canvas.save();
                    float f5 = f3 / 2.0f;
                    canvas.scale(min, min, M8 + f5, f5 + f4);
                    drawable3.setBounds(M8, M7, M8 + i, i5);
                    drawable3.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i;
        int i2;
        boolean z2;
        int i3;
        if (this.J) {
            this.J = false;
            return false;
        } else if (!this.f) {
            return super.onTouchEvent(motionEvent);
        } else {
            int i4 = 0;
            while (true) {
                Drawable[] drawableArr = this.b;
                if (i4 < drawableArr.length) {
                    if (drawableArr[i4].getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) || ((i3 = this.G) != -1 && ((i4 == 0 || ((i3 == 0 && i4 >= 1 && i4 <= 5) || (i3 == 1 && i4 >= 6 && i4 <= 10))) && ((int) motionEvent.getX()) >= drawableArr[i4].getBounds().left && ((int) motionEvent.getX()) <= drawableArr[i4].getBounds().right))) {
                        break;
                    }
                    i4++;
                } else {
                    i4 = -1;
                    break;
                }
            }
            if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2 && motionEvent.getAction() != 1) {
                return false;
            }
            int action = motionEvent.getAction();
            int[] iArr = this.n;
            if (action == 0) {
                this.G = -1;
                this.I = System.currentTimeMillis();
                if (iArr[0] == iArr[1]) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.H = z2;
            }
            int i5 = iArr[0];
            int[] iArr2 = this.r;
            iArr2[0] = i5;
            iArr2[1] = iArr[1];
            if (System.currentTimeMillis() - this.I > 300 && motionEvent.getAction() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (i4 == 0) {
                iArr[0] = -1;
                iArr[1] = -1;
            } else if (i4 >= 1 && i4 <= 5 && ((i2 = this.G) == -1 || i2 == 0)) {
                this.G = 0;
                int i6 = i4 - 1;
                iArr[0] = i6;
                if (iArr[1] == -1 || (this.H && z)) {
                    iArr[1] = i6;
                }
            } else if (i4 >= 6 && i4 <= 10 && ((i = this.G) == -1 || i == 1)) {
                this.G = 1;
                int i7 = i4 - 6;
                iArr[1] = i7;
                if (iArr[0] == -1 || (this.H && z)) {
                    iArr[0] = i7;
                }
            }
            if (iArr2[0] != iArr[0] || iArr2[1] != iArr[1]) {
                ul.Y3(this);
                fkc fkcVar = this.F;
                if (fkcVar != null) {
                    fkcVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
                }
            }
            invalidate();
            if (motionEvent.getAction() == 1) {
                this.G = -1;
            }
            return true;
        }
    }

    public void setArrowX(int i) {
        this.h = i;
        invalidate();
    }

    public void setOnSelectionUpdateListener(fkc fkcVar) {
        this.F = fkcVar;
    }
}
