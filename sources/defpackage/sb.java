package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class sb extends View {
    public final byte a;
    public Object b;

    public sb(LaunchActivity launchActivity, v95 v95Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = v95Var;
        ep7.i(this);
        setOnClickListener(new se3(this, launchActivity, (byte) 24));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                rl0 rl0Var = ((ga2) this.b).M;
                if (rl0Var != null) {
                    rl0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                super.dispatchDraw(canvas);
                v95 v95Var = (v95) this.b;
                if (v95Var != null && v95Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 19:
                super.dispatchDraw(canvas);
                rz5 rz5Var = ((he8) this.b).G0;
                if (rz5Var != null) {
                    rz5Var.d(canvas);
                    return;
                }
                return;
            case 24:
                super.dispatchDraw(canvas);
                uy7 uy7Var = ((ndb) this.b).y0;
                if (uy7Var != null) {
                    uy7Var.d(canvas);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 16:
                super.draw(canvas);
                ((enb) this.b).e(canvas, (getMeasuredWidth() - ((enb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 13:
                super.onAttachedToWindow();
                uy4 uy4Var = (uy4) this.b;
                if (uy4Var != null && !uy4Var.i) {
                    uy4Var.i = true;
                    uy4Var.a();
                    ik3 ik3Var = new ik3(uy4Var, (byte) 12);
                    uy4Var.h = ik3Var;
                    l96.a(ik3Var);
                    return;
                }
                return;
            case 15:
                super.onAttachedToWindow();
                v95 v95Var = (v95) this.b;
                if (v95Var != null) {
                    v95Var.g = this;
                    int i = 0;
                    while (true) {
                        w95[] w95VarArr = v95Var.c;
                        if (i < w95VarArr.length) {
                            w95 w95Var = w95VarArr[i];
                            w95Var.i.add(this);
                            w95Var.a();
                            i++;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 23:
                super.onAttachedToWindow();
                ((qw7) this.b).f = true;
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        int i = 0;
        switch (this.a) {
            case 13:
                super.onDetachedFromWindow();
                uy4 uy4Var = (uy4) this.b;
                if (uy4Var != null && uy4Var.i) {
                    uy4Var.i = false;
                    uy4Var.a();
                    ik3 ik3Var = uy4Var.h;
                    HashSet hashSet = l96.n;
                    if (hashSet != null) {
                        hashSet.remove(ik3Var);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                super.onDetachedFromWindow();
                v95 v95Var = (v95) this.b;
                if (v95Var == null || v95Var.g == this) {
                    return;
                }
                while (true) {
                    w95[] w95VarArr = v95Var.c;
                    if (i < w95VarArr.length) {
                        w95 w95Var = w95VarArr[i];
                        w95Var.i.remove(this);
                        w95Var.a();
                        i++;
                    } else {
                        v95Var.g = null;
                        return;
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((qw7) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        q13 q13Var;
        int ceil;
        int i;
        int i2;
        int ceil2;
        int i3;
        int i4;
        switch (this.a) {
            case 2:
                sr0 sr0Var = (sr0) this.b;
                canvas.drawColor(sr0Var.s);
                if (sr0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    return;
                }
                return;
            case 9:
                super.onDraw(canvas);
                gp2 gp2Var = (gp2) this.b;
                k25 k25Var = gp2Var.E1;
                float max = Math.max(gp2Var.l1.e, gp2Var.m1.e);
                k25 k25Var2 = gp2Var.D1;
                k25Var2.c(gl.M(42.0f) + gp2Var.O1.b, 0);
                k25Var2.setBounds(0, 0, getWidth(), gl.M(56.0f) + gp2Var.O1.b);
                int i5 = pqb.a7;
                k25Var2.b(pqb.p1(gl.S1(1.0f, 0.8f, max), pqb.v0(i5, gp2Var.J0)));
                k25Var2.draw(canvas);
                if (gp2Var.H1) {
                    max = 1.0f;
                }
                int V1 = gl.V1(max, gl.M(48.0f) + gp2Var.O1.d, 0);
                int V12 = gl.V1(max, gl.M(72.0f), 0) + gp2Var.O1.d;
                float S1 = gl.S1(0.8f, gl.R0(gp2Var.O1.d), max);
                k25Var.c(0, V1);
                k25Var.setBounds(0, getHeight() - V12, getWidth(), getHeight());
                k25Var.b(pqb.p1(S1, pqb.v0(i5, gp2Var.J0)));
                k25Var.draw(canvas);
                return;
            case 10:
                if (((q13) this.b).U1) {
                    canvas.drawRect(q13Var.u0, 0.0f, getMeasuredWidth() - q13Var.u0, 1.0f, pqb.j0);
                    return;
                }
                return;
            case 11:
                tl tlVar = ((xf3) this.b).o4;
                tlVar.setBounds(0, 0, getWidth(), getHeight());
                tlVar.draw(canvas);
                return;
            case 20:
                super.onDraw(canvas);
                o56 o56Var = (o56) this.b;
                if (o56Var.k2 - o56Var.j2 > 1) {
                    Paint U0 = pqb.U0("paintDivider", o56Var.J0);
                    if (U0 == null) {
                        U0 = pqb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, U0);
                    return;
                }
                return;
            case 21:
                canvas.drawColor(pqb.v0(pqb.e7, ((zj7) this.b).J0));
                return;
            case 25:
                u98 u98Var = (u98) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, u98Var.c.size())));
                TextPaint textPaint = u98Var.T;
                int max2 = Math.max(gl.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), gl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(pqb.w0(null, pqb.C5, false));
                Paint paint = u98Var.V;
                paint.setColor(pqb.w0(null, pqb.h5, false));
                RectF rectF = u98Var.U;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), paint);
                paint.setColor(pqb.w0(null, pqb.B5, false));
                rectF.set(gl.M(2.0f) + i, gl.M(2.0f), i2 - gl.M(2.0f), getMeasuredHeight() - gl.M(2.0f));
                canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), gl.M(16.2f), textPaint);
                return;
            case 26:
                jb8 jb8Var = (jb8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, jb8Var.c.size())));
                TextPaint textPaint2 = jb8Var.i0;
                int max3 = Math.max(gl.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), gl.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(pqb.w0(null, pqb.C5, false));
                Paint paint2 = jb8Var.k0;
                paint2.setColor(pqb.w0(null, jb8Var.v0, false));
                RectF rectF2 = jb8Var.j0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), paint2);
                paint2.setColor(pqb.w0(null, pqb.B5, false));
                rectF2.set(gl.M(2.0f) + i3, gl.M(2.0f), i4 - gl.M(2.0f), getMeasuredHeight() - gl.M(2.0f));
                canvas.drawRoundRect(rectF2, gl.M(10.0f), gl.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), gl.M(16.2f), textPaint2);
                return;
            case 27:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                return;
            case 28:
                super.onDraw(canvas);
                ((ne8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                sr0 sr0Var = (sr0) this.b;
                if (sr0Var.G) {
                    sr0Var.e.m(motionEvent, true);
                }
                return sr0Var.G;
            default:
                return super.onHoverEvent(motionEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int round;
        int i5;
        int i6;
        int i7 = 0;
        switch (this.a) {
            case 0:
                bc bcVar = (bc) this.b;
                if (bcVar.I) {
                    i3 = (bc.z0(bcVar).getMeasuredHeight() + bcVar.J) - gl.M(16.0f);
                } else {
                    int M = gl.M(140.0f) + bcVar.J;
                    if (gl.M(24.0f) + bcVar.E.getMeasuredHeight() > M) {
                        M = gl.M(24.0f) + bcVar.E.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 1:
                a66 a66Var = ((eo0) this.b).d.G;
                if (a66Var instanceof pe4) {
                    i4 = ((pe4) a66Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                sr0 sr0Var = (sr0) this.b;
                int height = sr0Var.getHeight();
                s3d s3dVar = sr0Var.e;
                n3d n3dVar = s3dVar.p;
                if (n3dVar == null || (round = n3dVar.h) <= 0) {
                    round = Math.round(s3dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                return;
            case 3:
                oy0 oy0Var = (oy0) this.b;
                int i8 = oy0Var.q1;
                if (i8 == 0) {
                    i5 = gl.M(300.0f);
                } else {
                    i5 = (int) (i8 * oy0Var.u1);
                }
                int i9 = i5 - (((oy0Var.A1 - oy0Var.B1) - oy0Var.C1) - oy0Var.D1);
                if (i9 < 1) {
                    i9 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((a62) this.b).w.K, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((g72) ((s20) this.b).e).S0);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((c82) ((jr) this.b).d).x, 1073741824));
                return;
            case 14:
                j25 j25Var = (j25) this.b;
                if (j25Var.I) {
                    i6 = (j25Var.n0().getMeasuredHeight() + j25Var.J) - gl.M(16.0f);
                    j25Var.K = i6;
                } else {
                    int M2 = gl.M(140.0f) + j25Var.J;
                    if (gl.M(24.0f) + j25Var.E.getMeasuredHeight() > M2) {
                        M2 = Math.max(M2, (gl.M(24.0f) + j25Var.E.getMeasuredHeight()) - j25Var.M);
                    }
                    i6 = M2;
                    j25Var.K = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                j25Var.K = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(38.0f));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((enb) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((enb) this.b).h()), gl.M(26.0f)), 1073741824));
                return;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f) + ((fu5) this.b).c.i2, 1073741824));
                return;
            case 18:
                int M3 = gl.M(48.0f);
                lu5 lu5Var = ((hu5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M3 + lu5Var.i2 + lu5Var.o2, 1073741824));
                return;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                qw7 qw7Var = (qw7) this.b;
                Integer num = qw7Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    qw7Var.h = i7;
                } else {
                    qw7Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                return;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int M4 = gl.M(64.0f);
                    if (gl.M(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > M4) {
                        M4 = premiumPreviewFragment.V.getMeasuredHeight() + gl.M(8.0f);
                    }
                    premiumPreviewFragment.Z = M4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.Z, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                sr0 sr0Var = (sr0) this.b;
                if (sr0Var.G && sr0Var.e.n(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((g81) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 12:
                super.setAlpha(f);
                View view2 = ((dk3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 22:
                super.setAlpha(f);
                View view3 = ((zn7) this.b).fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setBackground(Drawable drawable) {
        switch (this.a) {
            case 13:
                if (((uy4) this.b) != null) {
                    if (isAttachedToWindow()) {
                        uy4 uy4Var = (uy4) this.b;
                        if (uy4Var.i) {
                            uy4Var.i = false;
                            uy4Var.a();
                            ik3 ik3Var = uy4Var.h;
                            HashSet hashSet = l96.n;
                            if (hashSet != null) {
                                hashSet.remove(ik3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof uy4) {
                    this.b = (uy4) drawable;
                    if (isAttachedToWindow()) {
                        uy4 uy4Var2 = (uy4) this.b;
                        if (!uy4Var2.i) {
                            uy4Var2.i = true;
                            uy4Var2.a();
                            ik3 ik3Var2 = new ik3(uy4Var2, (byte) 12);
                            uy4Var2.h = ik3Var2;
                            l96.a(ik3Var2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                super.setBackground(drawable);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 3:
                super.setTranslationY(f);
                int i = oy0.R1;
                ((oy0) this.b).b.invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public sb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public sb(oy0 oy0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = oy0Var;
        setTag(-33024);
    }

    public sb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
