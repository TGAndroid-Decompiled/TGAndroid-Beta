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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.b0;
public final class tb extends View {
    public final byte a;
    public Object b;

    public tb(LaunchActivity launchActivity, ra5 ra5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = ra5Var;
        op7.i(this);
        setOnClickListener(new sf3(this, launchActivity, (byte) 24));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                rm0 rm0Var = ((db2) this.b).M;
                if (rm0Var != null) {
                    rm0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                super.dispatchDraw(canvas);
                ra5 ra5Var = (ra5) this.b;
                if (ra5Var != null && ra5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    return;
                }
                return;
            case 19:
                super.dispatchDraw(canvas);
                m06 m06Var = ((re8) this.b).M0;
                if (m06Var != null) {
                    m06Var.d(canvas);
                    return;
                }
                return;
            case 23:
                super.dispatchDraw(canvas);
                gz7 gz7Var = ((wdb) this.b).E0;
                if (gz7Var != null) {
                    gz7Var.d(canvas);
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
                ((qnb) this.b).e(canvas, (getMeasuredWidth() - ((qnb) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                qz4 qz4Var = (qz4) this.b;
                if (qz4Var != null && !qz4Var.i) {
                    qz4Var.i = true;
                    qz4Var.a();
                    gl3 gl3Var = new gl3(qz4Var, (byte) 12);
                    qz4Var.h = gl3Var;
                    ga6.a(gl3Var);
                    return;
                }
                return;
            case 15:
                super.onAttachedToWindow();
                ra5 ra5Var = (ra5) this.b;
                if (ra5Var != null) {
                    ra5Var.g = this;
                    int i = 0;
                    while (true) {
                        sa5[] sa5VarArr = ra5Var.c;
                        if (i < sa5VarArr.length) {
                            sa5 sa5Var = sa5VarArr[i];
                            sa5Var.i.add(this);
                            sa5Var.a();
                            i++;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 22:
                super.onAttachedToWindow();
                ((ax7) this.b).f = true;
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
                qz4 qz4Var = (qz4) this.b;
                if (qz4Var != null && qz4Var.i) {
                    qz4Var.i = false;
                    qz4Var.a();
                    gl3 gl3Var = qz4Var.h;
                    HashSet hashSet = ga6.n;
                    if (hashSet != null) {
                        hashSet.remove(gl3Var);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                super.onDetachedFromWindow();
                ra5 ra5Var = (ra5) this.b;
                if (ra5Var == null || ra5Var.g == this) {
                    return;
                }
                while (true) {
                    sa5[] sa5VarArr = ra5Var.c;
                    if (i < sa5VarArr.length) {
                        sa5 sa5Var = sa5VarArr[i];
                        sa5Var.i.remove(this);
                        sa5Var.a();
                        i++;
                    } else {
                        ra5Var.g = null;
                        return;
                    }
                }
                break;
            case 22:
                super.onDetachedFromWindow();
                ((ax7) this.b).f = false;
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        n23 n23Var;
        int ceil;
        int i;
        int i2;
        int ceil2;
        int i3;
        int i4;
        switch (this.a) {
            case 2:
                ss0 ss0Var = (ss0) this.b;
                canvas.drawColor(ss0Var.s);
                if (ss0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    return;
                }
                return;
            case 9:
                super.onDraw(canvas);
                dq2 dq2Var = (dq2) this.b;
                f35 f35Var = dq2Var.E1;
                float max = Math.max(dq2Var.l1.e, dq2Var.m1.e);
                f35 f35Var2 = dq2Var.D1;
                f35Var2.c(hm.L(42.0f) + dq2Var.O1.b, 0);
                f35Var2.setBounds(0, 0, getWidth(), hm.L(56.0f) + dq2Var.O1.b);
                int i5 = brb.a7;
                f35Var2.b(brb.p1(hm.R1(1.0f, 0.8f, max), brb.v0(i5, dq2Var.J0)));
                f35Var2.draw(canvas);
                if (dq2Var.H1) {
                    max = 1.0f;
                }
                int U1 = hm.U1(max, hm.L(48.0f) + dq2Var.O1.d, 0);
                int U12 = hm.U1(max, hm.L(72.0f), 0) + dq2Var.O1.d;
                float R1 = hm.R1(0.8f, hm.Q0(dq2Var.O1.d), max);
                f35Var.c(0, U1);
                f35Var.setBounds(0, getHeight() - U12, getWidth(), getHeight());
                f35Var.b(brb.p1(R1, brb.v0(i5, dq2Var.J0)));
                f35Var.draw(canvas);
                return;
            case 10:
                if (((n23) this.b).U1) {
                    canvas.drawRect(n23Var.u0, 0.0f, getMeasuredWidth() - n23Var.u0, 1.0f, brb.j0);
                    return;
                }
                return;
            case 11:
                um umVar = ((xg3) this.b).o4;
                umVar.setBounds(0, 0, getWidth(), getHeight());
                umVar.draw(canvas);
                return;
            case 20:
                super.onDraw(canvas);
                j66 j66Var = (j66) this.b;
                if (j66Var.k2 - j66Var.j2 > 1) {
                    Paint U0 = brb.U0("paintDivider", j66Var.J0);
                    if (U0 == null) {
                        U0 = brb.j0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, U0);
                    return;
                }
                return;
            case 21:
                canvas.drawColor(brb.v0(brb.e7, ((uk7) this.b).J0));
                return;
            case 24:
                fa8 fa8Var = (fa8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, fa8Var.c.size())));
                TextPaint textPaint = fa8Var.V;
                int max2 = Math.max(hm.L(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), hm.L(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(brb.w0(null, brb.C5, false));
                Paint paint = fa8Var.X;
                paint.setColor(brb.w0(null, brb.h5, false));
                RectF rectF = fa8Var.W;
                int i6 = max2 / 2;
                rectF.set(measuredWidth - i6, 0.0f, i6 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), paint);
                paint.setColor(brb.w0(null, brb.B5, false));
                rectF.set(hm.L(2.0f) + i, hm.L(2.0f), i2 - hm.L(2.0f), getMeasuredHeight() - hm.L(2.0f));
                canvas.drawRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), hm.L(16.2f), textPaint);
                return;
            case 25:
                sb8 sb8Var = (sb8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, sb8Var.c.size())));
                TextPaint textPaint2 = sb8Var.i0;
                int max3 = Math.max(hm.L(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), hm.L(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(brb.w0(null, brb.C5, false));
                Paint paint2 = sb8Var.k0;
                paint2.setColor(brb.w0(null, sb8Var.v0, false));
                RectF rectF2 = sb8Var.j0;
                int i7 = max3 / 2;
                rectF2.set(measuredWidth2 - i7, 0.0f, i7 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, hm.L(12.0f), hm.L(12.0f), paint2);
                paint2.setColor(brb.w0(null, brb.B5, false));
                rectF2.set(hm.L(2.0f) + i3, hm.L(2.0f), i4 - hm.L(2.0f), getMeasuredHeight() - hm.L(2.0f));
                canvas.drawRoundRect(rectF2, hm.L(10.0f), hm.L(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (ceil2 / 2), hm.L(16.2f), textPaint2);
                return;
            case 26:
                ((PhotoViewer) this.b).q3.a(canvas, this);
                return;
            case 27:
                super.onDraw(canvas);
                ((xe8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                ss0 ss0Var = (ss0) this.b;
                if (ss0Var.G) {
                    ss0Var.e.m(motionEvent, true);
                }
                return ss0Var.G;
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
                cc ccVar = (cc) this.b;
                if (ccVar.I) {
                    i3 = (cc.A0(ccVar).getMeasuredHeight() + ccVar.J) - hm.L(16.0f);
                } else {
                    int L = hm.L(140.0f) + ccVar.J;
                    if (hm.L(24.0f) + ccVar.E.getMeasuredHeight() > L) {
                        L = hm.L(24.0f) + ccVar.E.getMeasuredHeight();
                    }
                    i3 = L;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), 1073741824));
                return;
            case 1:
                v66 v66Var = ((ep0) this.b).d.G;
                if (v66Var instanceof we4) {
                    i4 = ((we4) v66Var).J;
                } else {
                    i4 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i4), 1073741824));
                return;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                ss0 ss0Var = (ss0) this.b;
                int height = ss0Var.getHeight();
                d4d d4dVar = ss0Var.e;
                y3d y3dVar = d4dVar.p;
                if (y3dVar == null || (round = y3dVar.h) <= 0) {
                    round = Math.round(d4dVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                return;
            case 3:
                nz0 nz0Var = (nz0) this.b;
                int i8 = nz0Var.q1;
                if (i8 == 0) {
                    i5 = hm.L(300.0f);
                } else {
                    i5 = (int) (i8 * nz0Var.u1);
                }
                int i9 = i5 - (((nz0Var.A1 - nz0Var.B1) - nz0Var.C1) - nz0Var.D1);
                if (i9 < 1) {
                    i9 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((x62) this.b).w.K, 1073741824));
                return;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((d82) ((s30) this.b).e).S0);
                return;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(((z82) ((js) this.b).d).x, 1073741824));
                return;
            case 14:
                e35 e35Var = (e35) this.b;
                if (e35Var.I) {
                    i6 = (e35Var.p0().getMeasuredHeight() + e35Var.J) - hm.L(16.0f);
                    e35Var.K = i6;
                } else {
                    int L2 = hm.L(140.0f) + e35Var.J;
                    if (hm.L(24.0f) + e35Var.E.getMeasuredHeight() > L2) {
                        L2 = Math.max(L2, (hm.L(24.0f) + e35Var.E.getMeasuredHeight()) - e35Var.M);
                    }
                    i6 = L2;
                    e35Var.K = i6;
                }
                int i10 = (int) (i6 - 0.0f);
                e35Var.K = i10;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                return;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(38.0f));
                return;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((qnb) this.b).j()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((qnb) this.b).h()), hm.L(26.0f)), 1073741824));
                return;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(48.0f) + ((av5) this.b).c.i2, 1073741824));
                return;
            case 18:
                int L3 = hm.L(48.0f);
                gv5 gv5Var = ((cv5) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(L3 + gv5Var.i2 + gv5Var.o2, 1073741824));
                return;
            case 22:
                ((View) getParent()).getMeasuredHeight();
                ax7 ax7Var = (ax7) this.b;
                Integer num = ax7Var.d;
                if (num != null) {
                    i7 = num.intValue();
                    ax7Var.h = i7;
                } else {
                    ax7Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                return;
            case 28:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.X) {
                    premiumPreviewFragment.Z = 0;
                } else {
                    int L4 = hm.L(64.0f);
                    if (hm.L(8.0f) + premiumPreviewFragment.V.getMeasuredHeight() > L4) {
                        L4 = premiumPreviewFragment.V.getMeasuredHeight() + hm.L(8.0f);
                    }
                    premiumPreviewFragment.Z = L4;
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
                ss0 ss0Var = (ss0) this.b;
                if (ss0Var.G && ss0Var.e.n(motionEvent)) {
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
                View view = ((h91) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 12:
                super.setAlpha(f);
                View view2 = ((bl3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 29:
                super.setAlpha(f);
                View view3 = ((ProfileActivity) this.b).fragmentView;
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
                if (((qz4) this.b) != null) {
                    if (isAttachedToWindow()) {
                        qz4 qz4Var = (qz4) this.b;
                        if (qz4Var.i) {
                            qz4Var.i = false;
                            qz4Var.a();
                            gl3 gl3Var = qz4Var.h;
                            HashSet hashSet = ga6.n;
                            if (hashSet != null) {
                                hashSet.remove(gl3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof qz4) {
                    this.b = (qz4) drawable;
                    if (isAttachedToWindow()) {
                        qz4 qz4Var2 = (qz4) this.b;
                        if (!qz4Var2.i) {
                            qz4Var2.i = true;
                            qz4Var2.a();
                            gl3 gl3Var2 = new gl3(qz4Var2, (byte) 12);
                            qz4Var2.h = gl3Var2;
                            ga6.a(gl3Var2);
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
                int i = nz0.R1;
                ((nz0) this.b).b.invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public tb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public tb(nz0 nz0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = nz0Var;
        setTag(-33024);
    }

    public tb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
