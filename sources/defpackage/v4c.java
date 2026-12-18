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
public final class v4c extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final w4c r;

    public v4c(w4c w4cVar, Context context) {
        super(context);
        this.r = w4cVar;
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
        w4c w4cVar = this.r;
        if (w4cVar.w() && !w4cVar.i) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && System.currentTimeMillis() - this.d < 200 && cff.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < w4cVar.m) {
                    w4cVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                    w4cVar.t();
                    w4cVar.e(false);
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
        w4c w4cVar = this.r;
        if (w4cVar.i0 && (viewGroup = w4cVar.F) != null) {
            viewGroup.invalidate();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        stb stbVar;
        int i;
        char c;
        int i2;
        float f;
        float f2;
        int i3;
        boolean isRtlCharAt;
        ug7 ug7Var;
        boolean isRtlCharAt2;
        w4c w4cVar = this.r;
        stb stbVar2 = w4cVar.m0;
        OvershootInterpolator overshootInterpolator = w4cVar.c0;
        RectF rectF = w4cVar.S;
        RectF rectF2 = w4cVar.T;
        qm2 qm2Var = w4cVar.a0;
        if (w4cVar.w()) {
            int M = cm.M(22.0f);
            int i4 = w4cVar.x;
            w4cVar.M();
            r4c r4cVar = w4cVar.W;
            Paint paint = this.a;
            if (r4cVar != null) {
                canvas.save();
                int[] k = w4cVar.k();
                f = 2.0f;
                float f3 = k[1] + w4cVar.b;
                c = 1;
                float f4 = k[0] + w4cVar.a;
                canvas.translate(f4, f3);
                r4c r4cVar2 = w4cVar.W;
                f2 = 8.0f;
                if (r4cVar2 instanceof bf2) {
                    ug7Var = ((bf2) r4cVar2).getMessageObject();
                } else {
                    ug7Var = null;
                }
                if (ug7Var != null && ug7Var.T3()) {
                    paint.setColor(w4cVar.s(j6c.Hc));
                } else {
                    paint.setColor(w4cVar.s(j6c.gg));
                }
                int length = w4cVar.r(w4cVar.W, false).length();
                int i5 = w4cVar.v;
                if (i5 >= 0 && i5 <= length) {
                    w4cVar.h(i5, qm2Var, false);
                    Layout layout = (Layout) qm2Var.d;
                    if (layout != null) {
                        i2 = 0;
                        int i6 = w4cVar.v - qm2Var.a;
                        int length2 = layout.getText().length();
                        if (i6 > length2) {
                            i6 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i6);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i6);
                        stbVar = stbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + qm2Var.b);
                        float f5 = primaryHorizontal + qm2Var.c;
                        Rect rect = (Rect) qm2Var.e;
                        if (rect != null) {
                            f5 = rect.right - w4cVar.a;
                            lineBottom = rect.bottom - w4cVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(w4cVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 > w4cVar.d0 + i4 && f7 < w4cVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt2) {
                                canvas.save();
                                canvas.translate(f5, f6);
                                float interpolation = overshootInterpolator.getInterpolation(w4cVar.V);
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
                                rectF2.inset(-cm.M(8.0f), -cm.M(8.0f));
                                i3 = 1;
                                canvas.restore();
                            } else {
                                i = i4;
                                canvas.save();
                                float f11 = M;
                                canvas.translate(f5 - f11, f6);
                                float interpolation2 = overshootInterpolator.getInterpolation(w4cVar.V);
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
                                rectF2.inset(-cm.M(8.0f), -cm.M(8.0f));
                            }
                        } else {
                            i = i4;
                            rectF2.setEmpty();
                        }
                        i3 = i2;
                        canvas.restore();
                    }
                }
                stbVar = stbVar2;
                i = i4;
                i2 = 0;
                i3 = i2;
                canvas.restore();
            } else {
                stbVar = stbVar2;
                i = i4;
                c = 1;
                i2 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i3 = 0;
            }
            w4cVar.N();
            if (w4cVar.W != null) {
                canvas.save();
                int[] k2 = w4cVar.k();
                float f14 = k2[c] + w4cVar.b;
                float f15 = k2[i2] + w4cVar.a;
                canvas.translate(f15, f14);
                boolean z = i2;
                int length3 = w4cVar.r(w4cVar.W, z).length();
                int i7 = w4cVar.u;
                if (i7 >= 0 && i7 <= length3) {
                    w4cVar.h(i7, qm2Var, z);
                    Layout layout2 = (Layout) qm2Var.d;
                    if (layout2 != null) {
                        int i8 = w4cVar.u - qm2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i8);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i8);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + qm2Var.b);
                        float f16 = primaryHorizontal2 + qm2Var.c;
                        Rect rect2 = (Rect) qm2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - w4cVar.a;
                            lineBottom2 = rect2.bottom - w4cVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(w4cVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 > i + w4cVar.d0 && f18 < w4cVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt) {
                                canvas.save();
                                float f19 = M;
                                canvas.translate(f16 - f19, f17);
                                float interpolation3 = overshootInterpolator.getInterpolation(w4cVar.V);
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
                                rectF.inset(-cm.M(f2), -cm.M(f2));
                                i3++;
                            } else {
                                canvas.save();
                                canvas.translate(f16, f17);
                                float interpolation4 = overshootInterpolator.getInterpolation(w4cVar.V);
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
                                rectF.inset(-cm.M(f2), -cm.M(f2));
                            }
                        } else {
                            if (f18 > 0.0f && f18 - w4cVar.l() < w4cVar.F.getMeasuredHeight()) {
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
            if (i3 != 0 && w4cVar.i) {
                if (!w4cVar.j) {
                    w4cVar.M();
                }
                w4cVar.T(w4cVar.b0);
                if (w4cVar.I != w4cVar.H || w4cVar.L != w4cVar.K) {
                    invalidate();
                }
            }
            if (!w4cVar.Q) {
                cm.r(stbVar);
                cm.f3(stbVar);
            }
            ss4 ss4Var = w4cVar.Y;
            if (ss4Var != null) {
                ss4Var.invalidateContentRect();
                ss4 ss4Var2 = w4cVar.Y;
                if (ss4Var2 != null) {
                    ss4Var2.c();
                }
            }
            if (w4cVar.k) {
                invalidate();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4c.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
