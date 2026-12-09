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
public final class avb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final bvb r;

    public avb(bvb bvbVar, Context context) {
        super(context);
        this.r = bvbVar;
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
        bvb bvbVar = this.r;
        if (bvbVar.w() && !bvbVar.i) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && System.currentTimeMillis() - this.d < 200 && n2f.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < bvbVar.m) {
                    bvbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                    bvbVar.t();
                    bvbVar.e(false);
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
        bvb bvbVar = this.r;
        if (bvbVar.i0 && (viewGroup = bvbVar.F) != null) {
            viewGroup.invalidate();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        psb psbVar;
        int i;
        char c;
        int i2;
        float f;
        float f2;
        int i3;
        boolean isRtlCharAt;
        pa7 pa7Var;
        boolean isRtlCharAt2;
        bvb bvbVar = this.r;
        psb psbVar2 = bvbVar.m0;
        OvershootInterpolator overshootInterpolator = bvbVar.c0;
        RectF rectF = bvbVar.S;
        RectF rectF2 = bvbVar.T;
        bl2 bl2Var = bvbVar.a0;
        if (bvbVar.w()) {
            int M = bm.M(22.0f);
            int i4 = bvbVar.x;
            bvbVar.M();
            wub wubVar = bvbVar.W;
            Paint paint = this.a;
            if (wubVar != null) {
                canvas.save();
                int[] k = bvbVar.k();
                f = 2.0f;
                float f3 = k[1] + bvbVar.b;
                c = 1;
                float f4 = k[0] + bvbVar.a;
                canvas.translate(f4, f3);
                wub wubVar2 = bvbVar.W;
                f2 = 8.0f;
                if (wubVar2 instanceof vd2) {
                    pa7Var = ((vd2) wubVar2).getMessageObject();
                } else {
                    pa7Var = null;
                }
                if (pa7Var != null && pa7Var.P3()) {
                    paint.setColor(bvbVar.s(nwb.Nc));
                } else {
                    paint.setColor(bvbVar.s(nwb.mg));
                }
                int length = bvbVar.r(bvbVar.W, false).length();
                int i5 = bvbVar.v;
                if (i5 >= 0 && i5 <= length) {
                    bvbVar.h(i5, bl2Var, false);
                    Layout layout = (Layout) bl2Var.d;
                    if (layout != null) {
                        i2 = 0;
                        int i6 = bvbVar.v - bl2Var.a;
                        int length2 = layout.getText().length();
                        if (i6 > length2) {
                            i6 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i6);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i6);
                        psbVar = psbVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + bl2Var.b);
                        float f5 = primaryHorizontal + bl2Var.c;
                        Rect rect = (Rect) bl2Var.e;
                        if (rect != null) {
                            f5 = rect.right - bvbVar.a;
                            lineBottom = rect.bottom - bvbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(bvbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 > bvbVar.d0 + i4 && f7 < bvbVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt2) {
                                canvas.save();
                                canvas.translate(f5, f6);
                                float interpolation = overshootInterpolator.getInterpolation(bvbVar.V);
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
                                float interpolation2 = overshootInterpolator.getInterpolation(bvbVar.V);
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
                psbVar = psbVar2;
                i = i4;
                i2 = 0;
                i3 = i2;
                canvas.restore();
            } else {
                psbVar = psbVar2;
                i = i4;
                c = 1;
                i2 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i3 = 0;
            }
            bvbVar.N();
            if (bvbVar.W != null) {
                canvas.save();
                int[] k2 = bvbVar.k();
                float f14 = k2[c] + bvbVar.b;
                float f15 = k2[i2] + bvbVar.a;
                canvas.translate(f15, f14);
                boolean z = i2;
                int length3 = bvbVar.r(bvbVar.W, z).length();
                int i7 = bvbVar.u;
                if (i7 >= 0 && i7 <= length3) {
                    bvbVar.h(i7, bl2Var, z);
                    Layout layout2 = (Layout) bl2Var.d;
                    if (layout2 != null) {
                        int i8 = bvbVar.u - bl2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i8);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i8);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + bl2Var.b);
                        float f16 = primaryHorizontal2 + bl2Var.c;
                        Rect rect2 = (Rect) bl2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - bvbVar.a;
                            lineBottom2 = rect2.bottom - bvbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(bvbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 > i + bvbVar.d0 && f18 < bvbVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt) {
                                canvas.save();
                                float f19 = M;
                                canvas.translate(f16 - f19, f17);
                                float interpolation3 = overshootInterpolator.getInterpolation(bvbVar.V);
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
                                float interpolation4 = overshootInterpolator.getInterpolation(bvbVar.V);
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
                            if (f18 > 0.0f && f18 - bvbVar.l() < bvbVar.F.getMeasuredHeight()) {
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
            if (i3 != 0 && bvbVar.i) {
                if (!bvbVar.j) {
                    bvbVar.M();
                }
                bvbVar.T(bvbVar.b0);
                if (bvbVar.I != bvbVar.H || bvbVar.L != bvbVar.K) {
                    invalidate();
                }
            }
            if (!bvbVar.Q) {
                bm.r(psbVar);
                bm.f3(psbVar);
            }
            ko4 ko4Var = bvbVar.Y;
            if (ko4Var != null) {
                ko4Var.invalidateContentRect();
                ko4 ko4Var2 = bvbVar.Y;
                if (ko4Var2 != null) {
                    ko4Var2.c();
                }
            }
            if (bvbVar.k) {
                invalidate();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.avb.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
