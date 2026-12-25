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
public final class q5c extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final r5c r;

    public q5c(r5c r5cVar, Context context) {
        super(context);
        this.r = r5cVar;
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
        r5c r5cVar = this.r;
        if (r5cVar.w() && !r5cVar.i) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && System.currentTimeMillis() - this.d < 200 && hgf.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < r5cVar.m) {
                    r5cVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                    r5cVar.t();
                    r5cVar.e(false);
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
        r5c r5cVar = this.r;
        if (r5cVar.i0 && (viewGroup = r5cVar.F) != null) {
            viewGroup.invalidate();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        tsb tsbVar;
        int i;
        char c;
        int i2;
        float f;
        float f2;
        int i3;
        boolean isRtlCharAt;
        qh7 qh7Var;
        boolean isRtlCharAt2;
        r5c r5cVar = this.r;
        tsb tsbVar2 = r5cVar.m0;
        OvershootInterpolator overshootInterpolator = r5cVar.c0;
        RectF rectF = r5cVar.S;
        RectF rectF2 = r5cVar.T;
        rn2 rn2Var = r5cVar.a0;
        if (r5cVar.w()) {
            int M = cn.M(22.0f);
            int i4 = r5cVar.x;
            r5cVar.M();
            m5c m5cVar = r5cVar.W;
            Paint paint = this.a;
            if (m5cVar != null) {
                canvas.save();
                int[] k = r5cVar.k();
                f = 2.0f;
                float f3 = k[1] + r5cVar.b;
                c = 1;
                float f4 = k[0] + r5cVar.a;
                canvas.translate(f4, f3);
                m5c m5cVar2 = r5cVar.W;
                f2 = 8.0f;
                if (m5cVar2 instanceof dg2) {
                    qh7Var = ((dg2) m5cVar2).getMessageObject();
                } else {
                    qh7Var = null;
                }
                if (qh7Var != null && qh7Var.a4()) {
                    paint.setColor(r5cVar.s(d7c.Hc));
                } else {
                    paint.setColor(r5cVar.s(d7c.gg));
                }
                int length = r5cVar.r(r5cVar.W, false).length();
                int i5 = r5cVar.v;
                if (i5 >= 0 && i5 <= length) {
                    r5cVar.h(i5, rn2Var, false);
                    Layout layout = (Layout) rn2Var.d;
                    if (layout != null) {
                        i2 = 0;
                        int i6 = r5cVar.v - rn2Var.a;
                        int length2 = layout.getText().length();
                        if (i6 > length2) {
                            i6 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i6);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i6);
                        tsbVar = tsbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + rn2Var.b);
                        float f5 = primaryHorizontal + rn2Var.c;
                        Rect rect = (Rect) rn2Var.e;
                        if (rect != null) {
                            f5 = rect.right - r5cVar.a;
                            lineBottom = rect.bottom - r5cVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(r5cVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 > r5cVar.d0 + i4 && f7 < r5cVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt2) {
                                canvas.save();
                                canvas.translate(f5, f6);
                                float interpolation = overshootInterpolator.getInterpolation(r5cVar.V);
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
                                rectF2.inset(-cn.M(8.0f), -cn.M(8.0f));
                                i3 = 1;
                                canvas.restore();
                            } else {
                                i = i4;
                                canvas.save();
                                float f11 = M;
                                canvas.translate(f5 - f11, f6);
                                float interpolation2 = overshootInterpolator.getInterpolation(r5cVar.V);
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
                                rectF2.inset(-cn.M(8.0f), -cn.M(8.0f));
                            }
                        } else {
                            i = i4;
                            rectF2.setEmpty();
                        }
                        i3 = i2;
                        canvas.restore();
                    }
                }
                tsbVar = tsbVar2;
                i = i4;
                i2 = 0;
                i3 = i2;
                canvas.restore();
            } else {
                tsbVar = tsbVar2;
                i = i4;
                c = 1;
                i2 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i3 = 0;
            }
            r5cVar.N();
            if (r5cVar.W != null) {
                canvas.save();
                int[] k2 = r5cVar.k();
                float f14 = k2[c] + r5cVar.b;
                float f15 = k2[i2] + r5cVar.a;
                canvas.translate(f15, f14);
                boolean z = i2;
                int length3 = r5cVar.r(r5cVar.W, z).length();
                int i7 = r5cVar.u;
                if (i7 >= 0 && i7 <= length3) {
                    r5cVar.h(i7, rn2Var, z);
                    Layout layout2 = (Layout) rn2Var.d;
                    if (layout2 != null) {
                        int i8 = r5cVar.u - rn2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i8);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i8);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + rn2Var.b);
                        float f16 = primaryHorizontal2 + rn2Var.c;
                        Rect rect2 = (Rect) rn2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - r5cVar.a;
                            lineBottom2 = rect2.bottom - r5cVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(r5cVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 > i + r5cVar.d0 && f18 < r5cVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt) {
                                canvas.save();
                                float f19 = M;
                                canvas.translate(f16 - f19, f17);
                                float interpolation3 = overshootInterpolator.getInterpolation(r5cVar.V);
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
                                rectF.inset(-cn.M(f2), -cn.M(f2));
                                i3++;
                            } else {
                                canvas.save();
                                canvas.translate(f16, f17);
                                float interpolation4 = overshootInterpolator.getInterpolation(r5cVar.V);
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
                                rectF.inset(-cn.M(f2), -cn.M(f2));
                            }
                        } else {
                            if (f18 > 0.0f && f18 - r5cVar.l() < r5cVar.F.getMeasuredHeight()) {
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
            if (i3 != 0 && r5cVar.i) {
                if (!r5cVar.j) {
                    r5cVar.M();
                }
                r5cVar.T(r5cVar.b0);
                if (r5cVar.I != r5cVar.H || r5cVar.L != r5cVar.K) {
                    invalidate();
                }
            }
            if (!r5cVar.Q) {
                cn.r(tsbVar);
                cn.g3(tsbVar);
            }
            wt4 wt4Var = r5cVar.Y;
            if (wt4Var != null) {
                wt4Var.invalidateContentRect();
                wt4 wt4Var2 = r5cVar.Y;
                if (wt4Var2 != null) {
                    wt4Var2.c();
                }
            }
            if (r5cVar.k) {
                invalidate();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q5c.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
