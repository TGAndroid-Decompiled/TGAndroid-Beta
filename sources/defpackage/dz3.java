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
public final class dz3 extends View {
    public final rtb E;
    public iic F;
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
    public final tm x;
    public final tm y;

    public dz3(Context context, rtb rtbVar) {
        super(context);
        float f;
        if (ol.P1()) {
            f = 40.0f;
        } else {
            f = 32.0f;
        }
        this.a = ol.M(f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        j63 j63Var = j63.h;
        this.x = new tm(125L, this, j63Var);
        this.y = new tm(125L, this, j63Var);
        this.G = -1;
        this.H = true;
        this.E = rtbVar;
        this.c = getResources().getDrawable(2131232783);
        this.d = getResources().getDrawable(2131232784);
        a();
    }

    public final void a() {
        int i = wtb.h5;
        rtb rtbVar = this.E;
        wtb.A1(wtb.v0(i, rtbVar), this.c);
        wtb.A1(wtb.v0(i, rtbVar), this.d);
        et2.b.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.Ef, rtbVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        tm tmVar;
        float f;
        int M2;
        int V1;
        dz3 dz3Var = this;
        int measuredWidth = dz3Var.getMeasuredWidth();
        int measuredHeight = dz3Var.getMeasuredHeight() - ol.M(2.0f);
        Drawable drawable = dz3Var.c;
        boolean z = false;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M3 = dz3Var.h - ol.M(9.0f);
        int measuredHeight2 = dz3Var.getMeasuredHeight() - ol.M(6.34f);
        int M4 = ol.M(9.0f) + dz3Var.h;
        int measuredHeight3 = dz3Var.getMeasuredHeight();
        Drawable drawable2 = dz3Var.d;
        drawable2.setBounds(M3, measuredHeight2, M4, measuredHeight3);
        drawable2.draw(canvas);
        if (dz3Var.e != null) {
            boolean z2 = dz3Var.f;
            rtb rtbVar = dz3Var.E;
            int[] iArr = dz3Var.n;
            tm tmVar2 = dz3Var.x;
            Paint paint = dz3Var.s;
            Drawable[] drawableArr = dz3Var.b;
            RectF rectF = dz3Var.w;
            float f2 = 1.0f;
            int i = dz3Var.a;
            if (z2) {
                int i2 = 0;
                while (i2 < 2) {
                    if (i2 == 0) {
                        tmVar = tmVar2;
                    } else {
                        tmVar = dz3Var.y;
                    }
                    float e = tmVar.e(z, iArr[i2]);
                    boolean z3 = z;
                    float max = Math.max(0.0f, Math.min(f2, -e));
                    rectF.set((int) ((i * (e + f2)) + ol.M((f * 4.0f) + (Math.max(0.0f, Math.min(f2, f)) * 3.0f) + 5.0f)), ol.V1(max, ((ol.M(f2) + i) * i2) + ol.M(3.0f), (dz3Var.getMeasuredHeight() - i) / 2), M2 + i, V1 + i);
                    rectF.inset(ol.M(-2.0f), ol.M(max * (-2.0f)));
                    paint.setColor(wtb.p1(ol.S1(f2, 0.5f, max), wtb.v0(wtb.i6, rtbVar)));
                    canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint);
                    int i3 = z3;
                    while (i3 < 5) {
                        i3++;
                        int i4 = (i2 * 5) + i3;
                        int M5 = ol.M((i3 << 2) + 8) + (i * i3);
                        int M6 = ((ol.M(f2) + i) * i2) + ol.M(3.0f);
                        drawableArr[i4].setBounds(M5, M6, M5 + i, M6 + i);
                        drawableArr[i4].draw(canvas);
                        f2 = f2;
                    }
                    i2++;
                    dz3Var = this;
                    z = z3;
                }
                boolean z4 = z;
                drawableArr[z4 ? 1 : 0].setBounds(ol.M(5.0f), (getMeasuredHeight() - i) / 2, ol.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
                drawableArr[z4 ? 1 : 0].draw(canvas);
                canvas.drawRect(ol.M(8.45f) + i, ol.M(2.0f), cn9.w(8.45f, i, 1), getMeasuredHeight() - ol.M(6.0f), wtb.j0);
                return;
            }
            float e2 = tmVar2.e(false, iArr[0]);
            float f3 = i;
            int M7 = ol.M(5.0f);
            float f4 = M7;
            int i5 = M7 + i;
            rectF.set((int) ((f3 * e2) + ol.M((e2 * 4.0f) + 5.0f)), f4, M + i, i5);
            rectF.inset(ol.M(-2.0f), ol.M(-2.0f));
            paint.setColor(wtb.v0(wtb.i6, rtbVar));
            canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint);
            for (int i6 = 0; i6 < 6; i6++) {
                Drawable drawable3 = drawableArr[i6];
                if (drawable3 != null) {
                    int M8 = ol.M((i6 << 2) + 5) + (i * i6);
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
                ol.X3(this);
                iic iicVar = this.F;
                if (iicVar != null) {
                    iicVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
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

    public void setOnSelectionUpdateListener(iic iicVar) {
        this.F = iicVar;
    }
}
