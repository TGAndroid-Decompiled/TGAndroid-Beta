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
public final class c04 extends View {
    public final k0c E;
    public vpc F;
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
    public final gn x;
    public final gn y;

    public c04(Context context, k0c k0cVar) {
        super(context);
        float f;
        if (bm.S1()) {
            f = 40.0f;
        } else {
            f = 32.0f;
        }
        this.a = bm.M(f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        a73 a73Var = a73.h;
        this.x = new gn(125L, this, a73Var);
        this.y = new gn(125L, this, a73Var);
        this.G = -1;
        this.H = true;
        this.E = k0cVar;
        this.c = getResources().getDrawable(2131232794);
        this.d = getResources().getDrawable(2131232795);
        a();
    }

    public final void a() {
        int i = p0c.b5;
        k0c k0cVar = this.E;
        p0c.A1(p0c.u0(i, k0cVar), this.c);
        p0c.A1(p0c.u0(i, k0cVar), this.d);
        xt2.b.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.yf, k0cVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        gn gnVar;
        float f;
        int M2;
        int Y1;
        c04 c04Var = this;
        int measuredWidth = c04Var.getMeasuredWidth();
        int measuredHeight = c04Var.getMeasuredHeight() - bm.M(2.0f);
        Drawable drawable = c04Var.c;
        boolean z = false;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M3 = c04Var.h - bm.M(9.0f);
        int measuredHeight2 = c04Var.getMeasuredHeight() - bm.M(6.34f);
        int M4 = bm.M(9.0f) + c04Var.h;
        int measuredHeight3 = c04Var.getMeasuredHeight();
        Drawable drawable2 = c04Var.d;
        drawable2.setBounds(M3, measuredHeight2, M4, measuredHeight3);
        drawable2.draw(canvas);
        if (c04Var.e != null) {
            boolean z2 = c04Var.f;
            k0c k0cVar = c04Var.E;
            int[] iArr = c04Var.n;
            gn gnVar2 = c04Var.x;
            Paint paint = c04Var.s;
            Drawable[] drawableArr = c04Var.b;
            RectF rectF = c04Var.w;
            float f2 = 1.0f;
            int i = c04Var.a;
            if (z2) {
                int i2 = 0;
                while (i2 < 2) {
                    if (i2 == 0) {
                        gnVar = gnVar2;
                    } else {
                        gnVar = c04Var.y;
                    }
                    float f3 = gnVar.f(z, iArr[i2]);
                    boolean z3 = z;
                    float max = Math.max(0.0f, Math.min(f2, -f3));
                    rectF.set((int) ((i * (f3 + f2)) + bm.M((f * 4.0f) + (Math.max(0.0f, Math.min(f2, f)) * 3.0f) + 5.0f)), bm.Y1(max, ((bm.M(f2) + i) * i2) + bm.M(3.0f), (c04Var.getMeasuredHeight() - i) / 2), M2 + i, Y1 + i);
                    rectF.inset(bm.M(-2.0f), bm.M(max * (-2.0f)));
                    paint.setColor(p0c.p1(bm.V1(f2, 0.5f, max), p0c.u0(p0c.c6, k0cVar)));
                    canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
                    int i3 = z3;
                    while (i3 < 5) {
                        i3++;
                        int i4 = (i2 * 5) + i3;
                        int M5 = bm.M((i3 << 2) + 8) + (i * i3);
                        int M6 = ((bm.M(f2) + i) * i2) + bm.M(3.0f);
                        drawableArr[i4].setBounds(M5, M6, M5 + i, M6 + i);
                        drawableArr[i4].draw(canvas);
                        f2 = f2;
                    }
                    i2++;
                    c04Var = this;
                    z = z3;
                }
                boolean z4 = z;
                drawableArr[z4 ? 1 : 0].setBounds(bm.M(5.0f), (getMeasuredHeight() - i) / 2, bm.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
                drawableArr[z4 ? 1 : 0].draw(canvas);
                canvas.drawRect(bm.M(8.45f) + i, bm.M(2.0f), nu9.w(8.45f, i, 1), getMeasuredHeight() - bm.M(6.0f), p0c.h0);
                return;
            }
            float f4 = gnVar2.f(false, iArr[0]);
            float f5 = i;
            int M7 = bm.M(5.0f);
            float f6 = M7;
            int i5 = M7 + i;
            rectF.set((int) ((f5 * f4) + bm.M((f4 * 4.0f) + 5.0f)), f6, M + i, i5);
            rectF.inset(bm.M(-2.0f), bm.M(-2.0f));
            paint.setColor(p0c.u0(p0c.c6, k0cVar));
            canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
            for (int i6 = 0; i6 < 6; i6++) {
                Drawable drawable3 = drawableArr[i6];
                if (drawable3 != null) {
                    int M8 = bm.M((i6 << 2) + 5) + (i * i6);
                    float min = ((1.0f - (Math.min(0.5f, Math.abs(i6 - f4)) * 2.0f)) * 0.1f) + 0.9f;
                    canvas.save();
                    float f7 = f5 / 2.0f;
                    canvas.scale(min, min, M8 + f7, f7 + f6);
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
                bm.b4(this);
                vpc vpcVar = this.F;
                if (vpcVar != null) {
                    vpcVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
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

    public void setOnSelectionUpdateListener(vpc vpcVar) {
        this.F = vpcVar;
    }
}
