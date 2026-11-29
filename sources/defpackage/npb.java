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
public final class npb extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final opb r;

    public npb(opb opbVar, Context context) {
        super(context);
        this.r = opbVar;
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
        opb opbVar = this.r;
        if (opbVar.w() && !opbVar.i) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && System.currentTimeMillis() - this.d < 200 && nwe.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < opbVar.m) {
                    opbVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                    opbVar.t();
                    opbVar.e(false);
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
        opb opbVar = this.r;
        if (opbVar.i0 && (viewGroup = opbVar.F) != null) {
            viewGroup.invalidate();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        bab babVar;
        int i;
        char c;
        int i2;
        float f;
        float f2;
        int i3;
        boolean isRtlCharAt;
        s67 s67Var;
        boolean isRtlCharAt2;
        opb opbVar = this.r;
        bab babVar2 = opbVar.m0;
        OvershootInterpolator overshootInterpolator = opbVar.c0;
        RectF rectF = opbVar.S;
        RectF rectF2 = opbVar.T;
        kk2 kk2Var = opbVar.a0;
        if (opbVar.w()) {
            int L = hm.L(22.0f);
            int i4 = opbVar.x;
            opbVar.M();
            jpb jpbVar = opbVar.W;
            Paint paint = this.a;
            if (jpbVar != null) {
                canvas.save();
                int[] k = opbVar.k();
                f = 2.0f;
                float f3 = k[1] + opbVar.b;
                c = 1;
                float f4 = k[0] + opbVar.a;
                canvas.translate(f4, f3);
                jpb jpbVar2 = opbVar.W;
                f2 = 8.0f;
                if (jpbVar2 instanceof bd2) {
                    s67Var = ((bd2) jpbVar2).getMessageObject();
                } else {
                    s67Var = null;
                }
                if (s67Var != null && s67Var.O3()) {
                    paint.setColor(opbVar.s(brb.Nc));
                } else {
                    paint.setColor(opbVar.s(brb.mg));
                }
                int length = opbVar.r(opbVar.W, false).length();
                int i5 = opbVar.v;
                if (i5 >= 0 && i5 <= length) {
                    opbVar.h(i5, kk2Var, false);
                    Layout layout = (Layout) kk2Var.d;
                    if (layout != null) {
                        i2 = 0;
                        int i6 = opbVar.v - kk2Var.a;
                        int length2 = layout.getText().length();
                        if (i6 > length2) {
                            i6 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i6);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i6);
                        babVar = babVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + kk2Var.b);
                        float f5 = primaryHorizontal + kk2Var.c;
                        Rect rect = (Rect) kk2Var.e;
                        if (rect != null) {
                            f5 = rect.right - opbVar.a;
                            lineBottom = rect.bottom - opbVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(opbVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 > opbVar.d0 + i4 && f7 < opbVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt2) {
                                canvas.save();
                                canvas.translate(f5, f6);
                                float interpolation = overshootInterpolator.getInterpolation(opbVar.V);
                                float f8 = L;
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
                                rectF2.inset(-hm.L(8.0f), -hm.L(8.0f));
                                i3 = 1;
                                canvas.restore();
                            } else {
                                i = i4;
                                canvas.save();
                                float f11 = L;
                                canvas.translate(f5 - f11, f6);
                                float interpolation2 = overshootInterpolator.getInterpolation(opbVar.V);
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
                                rectF2.inset(-hm.L(8.0f), -hm.L(8.0f));
                            }
                        } else {
                            i = i4;
                            rectF2.setEmpty();
                        }
                        i3 = i2;
                        canvas.restore();
                    }
                }
                babVar = babVar2;
                i = i4;
                i2 = 0;
                i3 = i2;
                canvas.restore();
            } else {
                babVar = babVar2;
                i = i4;
                c = 1;
                i2 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i3 = 0;
            }
            opbVar.N();
            if (opbVar.W != null) {
                canvas.save();
                int[] k2 = opbVar.k();
                float f14 = k2[c] + opbVar.b;
                float f15 = k2[i2] + opbVar.a;
                canvas.translate(f15, f14);
                boolean z = i2;
                int length3 = opbVar.r(opbVar.W, z).length();
                int i7 = opbVar.u;
                if (i7 >= 0 && i7 <= length3) {
                    opbVar.h(i7, kk2Var, z);
                    Layout layout2 = (Layout) kk2Var.d;
                    if (layout2 != null) {
                        int i8 = opbVar.u - kk2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i8);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i8);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + kk2Var.b);
                        float f16 = primaryHorizontal2 + kk2Var.c;
                        Rect rect2 = (Rect) kk2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - opbVar.a;
                            lineBottom2 = rect2.bottom - opbVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(opbVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 > i + opbVar.d0 && f18 < opbVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt) {
                                canvas.save();
                                float f19 = L;
                                canvas.translate(f16 - f19, f17);
                                float interpolation3 = overshootInterpolator.getInterpolation(opbVar.V);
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
                                rectF.inset(-hm.L(f2), -hm.L(f2));
                                i3++;
                            } else {
                                canvas.save();
                                canvas.translate(f16, f17);
                                float interpolation4 = overshootInterpolator.getInterpolation(opbVar.V);
                                float f22 = L;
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
                                rectF.inset(-hm.L(f2), -hm.L(f2));
                            }
                        } else {
                            if (f18 > 0.0f && f18 - opbVar.l() < opbVar.F.getMeasuredHeight()) {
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
            if (i3 != 0 && opbVar.i) {
                if (!opbVar.j) {
                    opbVar.M();
                }
                opbVar.T(opbVar.b0);
                if (opbVar.I != opbVar.H || opbVar.L != opbVar.K) {
                    invalidate();
                }
            }
            if (!opbVar.Q) {
                hm.r(babVar);
                hm.c3(babVar);
            }
            gm4 gm4Var = opbVar.Y;
            if (gm4Var != null) {
                gm4Var.invalidateContentRect();
                gm4 gm4Var2 = opbVar.Y;
                if (gm4Var2 != null) {
                    gm4Var2.c();
                }
            }
            if (opbVar.k) {
                invalidate();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.npb.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
