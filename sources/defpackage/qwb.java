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
public final class qwb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final rwb r;

    public qwb(rwb rwbVar, Context context) {
        super(context);
        this.r = rwbVar;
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
        rwb rwbVar = this.r;
        if (rwbVar.w() && !rwbVar.i) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && System.currentTimeMillis() - this.d < 200 && l4f.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < rwbVar.m) {
                    rwbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                    rwbVar.t();
                    rwbVar.e(false);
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
        rwb rwbVar = this.r;
        if (rwbVar.i0 && (viewGroup = rwbVar.F) != null) {
            viewGroup.invalidate();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cub cubVar;
        int i;
        char c;
        int i2;
        float f;
        float f2;
        int i3;
        boolean isRtlCharAt;
        ab7 ab7Var;
        boolean isRtlCharAt2;
        rwb rwbVar = this.r;
        cub cubVar2 = rwbVar.m0;
        OvershootInterpolator overshootInterpolator = rwbVar.c0;
        RectF rectF = rwbVar.S;
        RectF rectF2 = rwbVar.T;
        nl2 nl2Var = rwbVar.a0;
        if (rwbVar.w()) {
            int M = bm.M(22.0f);
            int i4 = rwbVar.x;
            rwbVar.M();
            mwb mwbVar = rwbVar.W;
            Paint paint = this.a;
            if (mwbVar != null) {
                canvas.save();
                int[] k = rwbVar.k();
                f = 2.0f;
                float f3 = k[1] + rwbVar.b;
                c = 1;
                float f4 = k[0] + rwbVar.a;
                canvas.translate(f4, f3);
                mwb mwbVar2 = rwbVar.W;
                f2 = 8.0f;
                if (mwbVar2 instanceof yd2) {
                    ab7Var = ((yd2) mwbVar2).getMessageObject();
                } else {
                    ab7Var = null;
                }
                if (ab7Var != null && ab7Var.Q3()) {
                    paint.setColor(rwbVar.s(cyb.Hc));
                } else {
                    paint.setColor(rwbVar.s(cyb.gg));
                }
                int length = rwbVar.r(rwbVar.W, false).length();
                int i5 = rwbVar.v;
                if (i5 >= 0 && i5 <= length) {
                    rwbVar.h(i5, nl2Var, false);
                    Layout layout = (Layout) nl2Var.d;
                    if (layout != null) {
                        i2 = 0;
                        int i6 = rwbVar.v - nl2Var.a;
                        int length2 = layout.getText().length();
                        if (i6 > length2) {
                            i6 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i6);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i6);
                        cubVar = cubVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + nl2Var.b);
                        float f5 = primaryHorizontal + nl2Var.c;
                        Rect rect = (Rect) nl2Var.e;
                        if (rect != null) {
                            f5 = rect.right - rwbVar.a;
                            lineBottom = rect.bottom - rwbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(rwbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 > rwbVar.d0 + i4 && f7 < rwbVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt2) {
                                canvas.save();
                                canvas.translate(f5, f6);
                                float interpolation = overshootInterpolator.getInterpolation(rwbVar.V);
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
                                rectF2.inset(-bm.M(8.0f), -bm.M(8.0f));
                                i3 = 1;
                                canvas.restore();
                            } else {
                                i = i4;
                                canvas.save();
                                float f11 = M;
                                canvas.translate(f5 - f11, f6);
                                float interpolation2 = overshootInterpolator.getInterpolation(rwbVar.V);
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
                                rectF2.inset(-bm.M(8.0f), -bm.M(8.0f));
                            }
                        } else {
                            i = i4;
                            rectF2.setEmpty();
                        }
                        i3 = i2;
                        canvas.restore();
                    }
                }
                cubVar = cubVar2;
                i = i4;
                i2 = 0;
                i3 = i2;
                canvas.restore();
            } else {
                cubVar = cubVar2;
                i = i4;
                c = 1;
                i2 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i3 = 0;
            }
            rwbVar.N();
            if (rwbVar.W != null) {
                canvas.save();
                int[] k2 = rwbVar.k();
                float f14 = k2[c] + rwbVar.b;
                float f15 = k2[i2] + rwbVar.a;
                canvas.translate(f15, f14);
                boolean z = i2;
                int length3 = rwbVar.r(rwbVar.W, z).length();
                int i7 = rwbVar.u;
                if (i7 >= 0 && i7 <= length3) {
                    rwbVar.h(i7, nl2Var, z);
                    Layout layout2 = (Layout) nl2Var.d;
                    if (layout2 != null) {
                        int i8 = rwbVar.u - nl2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i8);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i8);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + nl2Var.b);
                        float f16 = primaryHorizontal2 + nl2Var.c;
                        Rect rect2 = (Rect) nl2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - rwbVar.a;
                            lineBottom2 = rect2.bottom - rwbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(rwbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 > i + rwbVar.d0 && f18 < rwbVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt) {
                                canvas.save();
                                float f19 = M;
                                canvas.translate(f16 - f19, f17);
                                float interpolation3 = overshootInterpolator.getInterpolation(rwbVar.V);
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
                                rectF.inset(-bm.M(f2), -bm.M(f2));
                                i3++;
                            } else {
                                canvas.save();
                                canvas.translate(f16, f17);
                                float interpolation4 = overshootInterpolator.getInterpolation(rwbVar.V);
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
                                rectF.inset(-bm.M(f2), -bm.M(f2));
                            }
                        } else {
                            if (f18 > 0.0f && f18 - rwbVar.l() < rwbVar.F.getMeasuredHeight()) {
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
            if (i3 != 0 && rwbVar.i) {
                if (!rwbVar.j) {
                    rwbVar.M();
                }
                rwbVar.T(rwbVar.b0);
                if (rwbVar.I != rwbVar.H || rwbVar.L != rwbVar.K) {
                    invalidate();
                }
            }
            if (!rwbVar.Q) {
                bm.r(cubVar);
                bm.f3(cubVar);
            }
            zo4 zo4Var = rwbVar.Y;
            if (zo4Var != null) {
                zo4Var.invalidateContentRect();
                zo4 zo4Var2 = rwbVar.Y;
                if (zo4Var2 != null) {
                    zo4Var2.c();
                }
            }
            if (rwbVar.k) {
                invalidate();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qwb.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
