package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
public final class eub extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final fub r;

    public eub(fub fubVar, Context context) {
        super(context);
        this.r = fubVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.d = 0L;
        this.e = new Path();
        this.f = new ArrayList();
        paint.setStyle(Paint.Style.FILL);
    }

    public final void a(RectF rectF) {
        if (rectF.isEmpty()) {
            return;
        }
        this.f.add(new Rect((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom)));
    }

    public final boolean b(MotionEvent motionEvent) {
        fub fubVar = this.r;
        if (fubVar.w() && !fubVar.i) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && System.currentTimeMillis() - this.d < 200 && s1f.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < fubVar.m) {
                    fubVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                    fubVar.t();
                    fubVar.e(false);
                    return true;
                }
            } else {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            }
        }
        return false;
    }

    public final void c() {
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.f;
            if (!arrayList.isEmpty()) {
                arrayList.clear();
                setSystemGestureExclusionRects(arrayList);
            }
        }
    }

    @Override
    public final void invalidate() {
        ViewGroup viewGroup;
        super.invalidate();
        fub fubVar = this.r;
        if (fubVar.i0 && (viewGroup = fubVar.F) != null) {
            viewGroup.invalidate();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rcb rcbVar;
        int i;
        char c;
        int i2;
        float f;
        float f2;
        int i3;
        boolean isRtlCharAt;
        k97 k97Var;
        boolean isRtlCharAt2;
        fub fubVar = this.r;
        rcb rcbVar2 = fubVar.m0;
        OvershootInterpolator overshootInterpolator = fubVar.c0;
        RectF rectF = fubVar.S;
        RectF rectF2 = fubVar.T;
        xk2 xk2Var = fubVar.a0;
        if (fubVar.w()) {
            int M = ul.M(22.0f);
            int i4 = fubVar.x;
            fubVar.M();
            aub aubVar = fubVar.W;
            Paint paint = this.a;
            if (aubVar != null) {
                canvas.save();
                int[] k = fubVar.k();
                f = 2.0f;
                float f3 = k[1] + fubVar.b;
                c = 1;
                float f4 = k[0] + fubVar.a;
                canvas.translate(f4, f3);
                aub aubVar2 = fubVar.W;
                f2 = 8.0f;
                if (aubVar2 instanceof qd2) {
                    k97Var = ((qd2) aubVar2).getMessageObject();
                } else {
                    k97Var = null;
                }
                if (k97Var != null && k97Var.P3()) {
                    paint.setColor(fubVar.s(svb.Nc));
                } else {
                    paint.setColor(fubVar.s(svb.mg));
                }
                int length = fubVar.r(fubVar.W, false).length();
                int i5 = fubVar.v;
                if (i5 >= 0 && i5 <= length) {
                    fubVar.h(i5, xk2Var, false);
                    Layout layout = (Layout) xk2Var.d;
                    if (layout != null) {
                        i2 = 0;
                        int i6 = fubVar.v - xk2Var.a;
                        int length2 = layout.getText().length();
                        if (i6 > length2) {
                            i6 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i6);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i6);
                        rcbVar = rcbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + xk2Var.b);
                        float f5 = primaryHorizontal + xk2Var.c;
                        Rect rect = (Rect) xk2Var.e;
                        if (rect != null) {
                            f5 = rect.right - fubVar.a;
                            lineBottom = rect.bottom - fubVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(fubVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 > fubVar.d0 + i4 && f7 < fubVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt2) {
                                canvas.save();
                                canvas.translate(f5, f6);
                                float interpolation = overshootInterpolator.getInterpolation(fubVar.V);
                                float f8 = M;
                                float f9 = f8 / 2.0f;
                                canvas.scale(interpolation, interpolation, f9, f9);
                                this.e.reset();
                                Path path = this.e;
                                i = i4;
                                Path.Direction direction = Path.Direction.CCW;
                                path.addCircle(f9, f9, f9, direction);
                                this.e.addRect(0.0f, 0.0f, f9, f9, direction);
                                canvas.drawPath(this.e, paint);
                                canvas.restore();
                                float f10 = f4 + f5;
                                rectF2.set(f10, f7 - f8, f10 + f8, f7 + f8);
                                rectF2.inset(-ul.M(8.0f), -ul.M(8.0f));
                                i3 = 1;
                                canvas.restore();
                            } else {
                                i = i4;
                                canvas.save();
                                float f11 = M;
                                canvas.translate(f5 - f11, f6);
                                float interpolation2 = overshootInterpolator.getInterpolation(fubVar.V);
                                float f12 = f11 / 2.0f;
                                canvas.scale(interpolation2, interpolation2, f12, f12);
                                this.e.reset();
                                Path path2 = this.e;
                                Path.Direction direction2 = Path.Direction.CCW;
                                path2.addCircle(f12, f12, f12, direction2);
                                this.e.addRect(f12, 0.0f, f11, f12, direction2);
                                canvas.drawPath(this.e, paint);
                                canvas.restore();
                                float f13 = f4 + f5;
                                rectF2.set(f13 - f11, f7 - f11, f13, f7 + f11);
                                rectF2.inset(-ul.M(8.0f), -ul.M(8.0f));
                            }
                        } else {
                            i = i4;
                            rectF2.setEmpty();
                        }
                        i3 = i2;
                        canvas.restore();
                    }
                }
                rcbVar = rcbVar2;
                i = i4;
                i2 = 0;
                i3 = i2;
                canvas.restore();
            } else {
                rcbVar = rcbVar2;
                i = i4;
                c = 1;
                i2 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i3 = 0;
            }
            fubVar.N();
            if (fubVar.W != null) {
                canvas.save();
                int[] k2 = fubVar.k();
                float f14 = k2[c] + fubVar.b;
                float f15 = k2[i2] + fubVar.a;
                canvas.translate(f15, f14);
                boolean z = i2;
                int length3 = fubVar.r(fubVar.W, z).length();
                int i7 = fubVar.u;
                if (i7 >= 0 && i7 <= length3) {
                    fubVar.h(i7, xk2Var, z);
                    Layout layout2 = (Layout) xk2Var.d;
                    if (layout2 != null) {
                        int i8 = fubVar.u - xk2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i8);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i8);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + xk2Var.b);
                        float f16 = primaryHorizontal2 + xk2Var.c;
                        Rect rect2 = (Rect) xk2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - fubVar.a;
                            lineBottom2 = rect2.bottom - fubVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(fubVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 > i + fubVar.d0 && f18 < fubVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt) {
                                canvas.save();
                                float f19 = M;
                                canvas.translate(f16 - f19, f17);
                                float interpolation3 = overshootInterpolator.getInterpolation(fubVar.V);
                                float f20 = f19 / f;
                                canvas.scale(interpolation3, interpolation3, f20, f20);
                                this.e.reset();
                                Path path3 = this.e;
                                Path.Direction direction3 = Path.Direction.CCW;
                                path3.addCircle(f20, f20, f20, direction3);
                                this.e.addRect(f20, 0.0f, f19, f20, direction3);
                                canvas.drawPath(this.e, paint);
                                canvas.restore();
                                float f21 = f15 + f16;
                                rectF.set(f21 - f19, f18 - f19, f21, f18 + f19);
                                rectF.inset(-ul.M(f2), -ul.M(f2));
                                i3++;
                            } else {
                                canvas.save();
                                canvas.translate(f16, f17);
                                float interpolation4 = overshootInterpolator.getInterpolation(fubVar.V);
                                float f22 = M;
                                float f23 = f22 / f;
                                canvas.scale(interpolation4, interpolation4, f23, f23);
                                this.e.reset();
                                Path path4 = this.e;
                                Path.Direction direction4 = Path.Direction.CCW;
                                path4.addCircle(f23, f23, f23, direction4);
                                this.e.addRect(0.0f, 0.0f, f23, f23, direction4);
                                canvas.drawPath(this.e, paint);
                                canvas.restore();
                                float f24 = f15 + f16;
                                rectF.set(f24, f18 - f22, f24 + f22, f18 + f22);
                                rectF.inset(-ul.M(f2), -ul.M(f2));
                            }
                        } else {
                            if (f18 > 0.0f && f18 - fubVar.l() < fubVar.F.getMeasuredHeight()) {
                                i3++;
                            }
                            rectF.setEmpty();
                        }
                    }
                }
                canvas.restore();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ArrayList arrayList = this.f;
                arrayList.clear();
                a(rectF);
                a(rectF2);
                setSystemGestureExclusionRects(arrayList);
            }
            if (i3 != 0 && fubVar.i) {
                if (!fubVar.j) {
                    fubVar.M();
                }
                fubVar.T(fubVar.b0);
                if (fubVar.I != fubVar.H || fubVar.L != fubVar.K) {
                    invalidate();
                }
            }
            if (!fubVar.Q) {
                ul.r(rcbVar);
                ul.e3(rcbVar);
            }
            fo4 fo4Var = fubVar.Y;
            if (fo4Var != null) {
                fo4Var.invalidateContentRect();
                fo4 fo4Var2 = fubVar.Y;
                if (fo4Var2 != null) {
                    fo4Var2.c();
                }
            }
            if (fubVar.k) {
                invalidate();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eub.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
