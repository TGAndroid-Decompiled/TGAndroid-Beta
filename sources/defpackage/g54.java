package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class g54 extends FrameLayout {
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final bm2 h;
    public final io n;
    public ImageReceiver r;
    public boolean s;
    public final io w;
    public final o54 x;

    public g54(o54 o54Var, Context context) {
        super(context);
        this.x = o54Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new bm2(this);
        m93 m93Var = m93.h;
        this.n = new io(this, 0L, 350L, m93Var);
        this.w = new io(this, 0L, 320L, m93Var);
    }

    public final void a() {
        co[] coVarArr;
        o54 o54Var = this.x;
        hy hyVar = o54Var.p1;
        if (hyVar == null) {
            coVarArr = new co[0];
        } else {
            co[] coVarArr2 = new co[hyVar.getChildCount()];
            for (int i = 0; i < hyVar.getChildCount(); i++) {
                View childAt = hyVar.getChildAt(i);
                if (childAt instanceof h54) {
                    coVarArr2[i] = ((h54) childAt).a;
                }
            }
            coVarArr = coVarArr2;
        }
        o54Var.k1 = co.update(3, this, coVarArr, o54Var.k1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        boolean z2;
        int i;
        SparseArray sparseArray;
        ArrayList arrayList;
        bm2 bm2Var;
        tm2 tm2Var;
        SparseArray sparseArray2;
        long j;
        in inVar;
        long j2;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        float f4;
        float f5;
        co coVar;
        PorterDuffColorFilter porterDuffColorFilter2;
        g54 g54Var = this;
        o54 o54Var = g54Var.x;
        tm2 tm2Var2 = o54Var.y1;
        hy hyVar = o54Var.p1;
        if (!g54Var.d) {
            return;
        }
        int u0 = l8c.u0(l8c.b5, o54Var.K0);
        Paint paint = g54Var.a;
        paint.setColor(u0);
        l8c.m(paint);
        g54Var.b.reset();
        float z0 = o54Var.z0();
        if (z0 <= o54Var.b.getPaddingTop()) {
            z = true;
        } else {
            z = false;
        }
        float e = g54Var.n.e(z);
        float f6 = 0.0f;
        float V1 = cn.V1(z0, 0.0f, e);
        if (g54Var.r != null) {
            float M = cn.M(140.0f);
            float M2 = cn.M(20.0f);
            if (V1 < M + M2) {
                g54Var.s = false;
            }
            f = 20.0f;
            f2 = 2.0f;
            g54Var.r.setAlpha(g54Var.w.e(g54Var.s));
            int i2 = (g54Var.r.getAlpha() > 0.0f ? 1 : (g54Var.r.getAlpha() == 0.0f ? 0 : -1));
            ImageReceiver imageReceiver = g54Var.r;
            if (i2 > 0) {
                float alpha = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                float f7 = alpha / 2.0f;
                g54Var.r.h0((g54Var.getWidth() / 2.0f) - f7, ((V1 - M2) - (M / 2.0f)) - f7, alpha, alpha);
                g54Var.r.g(canvas);
            } else {
                imageReceiver.J();
                g54Var.r = null;
            }
        } else {
            f = 20.0f;
            f2 = 2.0f;
        }
        float f8 = 1.0f;
        float M3 = cn.M((1.0f - e) * 14.0f);
        RectF rectF = cn.P;
        rectF.set(g54Var.getPaddingLeft(), V1, g54Var.getWidth() - g54Var.getPaddingRight(), g54Var.getBottom() + M3);
        g54Var.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
        canvas.drawPath(g54Var.b, paint);
        if (e > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = g54Var.c;
        if (bool == null || z2 != bool.booleanValue()) {
            g54Var.c = Boolean.valueOf(z2);
            o54Var.F0(z2);
        }
        l8c.q0.setColor(l8c.u0(l8c.rj, o54Var.K0));
        l8c.q0.setAlpha((int) (qhf.a(V1 / cn.M(f), 0.0f, 1.0f) * l8c.q0.getAlpha()));
        int M4 = cn.M(36.0f);
        float M5 = V1 + cn.M(10.0f);
        rectF.set((g54Var.getMeasuredWidth() - M4) / 2, M5, (g54Var.getMeasuredWidth() + M4) / 2, cn.M(4.0f) + M5);
        canvas.drawRoundRect(rectF, cn.M(f2), cn.M(f2), l8c.q0);
        View view = o54Var.r1;
        if (!hyVar.canScrollVertically(1) && o54Var.u1.getVisibility() != 0) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (hyVar != null) {
            canvas.save();
            canvas.translate(hyVar.getLeft(), hyVar.getY() + 0.0f);
            canvas.clipRect(0, 0, hyVar.getWidth(), hyVar.getHeight());
            float f9 = 255.0f;
            canvas.saveLayerAlpha(0.0f, 0.0f, hyVar.getWidth(), hyVar.getHeight(), (int) (hyVar.getAlpha() * 255.0f), 31);
            int i3 = 0;
            while (true) {
                sparseArray = g54Var.e;
                int size = sparseArray.size();
                arrayList = g54Var.f;
                if (i3 >= size) {
                    break;
                }
                ArrayList arrayList2 = (ArrayList) sparseArray.valueAt(i3);
                arrayList2.clear();
                arrayList.add(arrayList2);
                i3++;
            }
            sparseArray.clear();
            int i4 = 0;
            while (i4 < hyVar.getChildCount()) {
                View childAt = hyVar.getChildAt(i4);
                if (childAt instanceof h54) {
                    h54 h54Var = (h54) childAt;
                    if (h54Var.isPressed()) {
                        float f10 = h54Var.c;
                        if (f10 != f8) {
                            h54Var.c = Utilities.i(f10 + 0.16f, f8, f6);
                            h54Var.invalidate();
                        }
                    }
                    if (o54Var.k1 == null || (coVar = h54Var.a) == null) {
                        f4 = f8;
                    } else {
                        f4 = f8;
                        rn rnVar = (rn) o54Var.k1.get(coVar.getDocumentId());
                        if (rnVar != null) {
                            int u02 = l8c.u0(l8c.A6, o54Var.K0);
                            if (u02 == o54Var.N1 && (porterDuffColorFilter2 = o54Var.M1) != null) {
                                f5 = f9;
                            } else {
                                o54Var.N1 = u02;
                                f5 = f9;
                                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                o54Var.M1 = porterDuffColorFilter2;
                            }
                            rnVar.setColorFilter(porterDuffColorFilter2);
                            ArrayList arrayList3 = (ArrayList) sparseArray.get(childAt.getTop());
                            if (arrayList3 == null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList3 = (ArrayList) rl4.n(1, arrayList);
                                } else {
                                    arrayList3 = new ArrayList();
                                }
                                sparseArray.put(childAt.getTop(), arrayList3);
                            }
                            arrayList3.add(h54Var);
                        }
                    }
                    f5 = f9;
                } else {
                    f4 = f8;
                    f5 = f9;
                    canvas.save();
                    canvas.translate(childAt.getLeft(), childAt.getTop());
                    childAt.draw(canvas);
                    canvas.restore();
                }
                i4++;
                f8 = f4;
                f9 = f5;
                f6 = 0.0f;
            }
            float f11 = f8;
            float f12 = f9;
            long currentTimeMillis = System.currentTimeMillis();
            int i5 = 0;
            while (true) {
                int size2 = sparseArray.size();
                bm2Var = g54Var.h;
                if (i5 >= size2) {
                    break;
                }
                ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i5);
                View view2 = (View) arrayList4.get(0);
                bm2Var.b = arrayList4;
                canvas.save();
                canvas.translate(0.0f, view2.getY() + view2.getPaddingTop());
                o54 o54Var2 = ((g54) bm2Var.c).x;
                if (((ArrayList) bm2Var.b) != null) {
                    int i6 = 0;
                    while (i6 < ((ArrayList) bm2Var.b).size()) {
                        h54 h54Var2 = (h54) ((ArrayList) bm2Var.b).get(i6);
                        co coVar2 = h54Var2.a;
                        if (coVar2 == null) {
                            sparseArray2 = sparseArray;
                            j = currentTimeMillis;
                            tm2Var = tm2Var2;
                        } else {
                            tm2Var = tm2Var2;
                            rn rnVar2 = (rn) o54Var2.k1.get(coVar2.getDocumentId());
                            if (rnVar2 != null && (inVar = rnVar2.k) != null) {
                                if (rnVar2.g == 8) {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                    j2 = 0;
                                } else {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                    j2 = j;
                                }
                                if (inVar.x() != null) {
                                    rnVar2.k.x().R(j2);
                                }
                                if (rnVar2.k.l() != null) {
                                    rnVar2.k.l().D(j2);
                                }
                                int u03 = l8c.u0(l8c.A6, o54Var2.K0);
                                if (u03 != o54Var2.N1 || (porterDuffColorFilter = o54Var2.M1) == null) {
                                    o54Var2.N1 = u03;
                                    porterDuffColorFilter = new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN);
                                    o54Var2.M1 = porterDuffColorFilter;
                                }
                                rnVar2.setColorFilter(porterDuffColorFilter);
                                rnVar2.setAlpha((int) (h54Var2.getAlpha() * f12));
                                float width = ((h54Var2.getWidth() - h54Var2.getPaddingLeft()) - h54Var2.getPaddingRight()) / f2;
                                float height = ((h54Var2.getHeight() - h54Var2.getPaddingTop()) - h54Var2.getPaddingBottom()) / f2;
                                float right = (h54Var2.getRight() + h54Var2.getLeft()) / f2;
                                float paddingTop = h54Var2.getPaddingTop() + height;
                                float f13 = h54Var2.c;
                                if (f13 != 0.0f) {
                                    f3 = (((f11 - f13) * 0.2f) + 0.8f) * f11;
                                } else {
                                    f3 = f11;
                                }
                                rnVar2.setBounds((int) (right - ((h54Var2.getScaleX() * width) * f3)), (int) (paddingTop - ((h54Var2.getScaleY() * height) * f3)), (int) ((h54Var2.getScaleX() * width * f3) + right), (int) ((h54Var2.getScaleY() * height * f3) + paddingTop));
                                rnVar2.draw(canvas);
                            } else {
                                sparseArray2 = sparseArray;
                                j = currentTimeMillis;
                            }
                        }
                        i6++;
                        sparseArray = sparseArray2;
                        tm2Var2 = tm2Var;
                        currentTimeMillis = j;
                    }
                }
                canvas.restore();
                i5++;
                g54Var = this;
                sparseArray = sparseArray;
                tm2Var2 = tm2Var2;
                currentTimeMillis = currentTimeMillis;
            }
            tm2 tm2Var3 = tm2Var2;
            bm2Var.b = null;
            canvas.restore();
            canvas.restore();
            if (hyVar.getAlpha() < f11) {
                int width2 = getWidth() / 2;
                int height2 = (getHeight() + ((int) M5)) / 2;
                int M6 = cn.M(16.0f);
                tm2Var3.setAlpha((int) ((f11 - hyVar.getAlpha()) * f12));
                tm2Var3.setBounds(width2 - M6, height2 - M6, width2 + M6, height2 + M6);
                tm2Var3.draw(canvas);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            o54 o54Var = this.x;
            if (y < o54Var.z0() - cn.M(6.0f)) {
                o54Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = true;
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = false;
        co.release(this, this.x.k1);
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }
}
