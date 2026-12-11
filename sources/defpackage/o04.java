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
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class o04 extends FrameLayout {
    public final w04 E;
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;
    public final fn s;
    public ImageReceiver w;
    public boolean x;
    public final fn y;

    public o04(w04 w04Var, Context context) {
        super(context);
        this.E = w04Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
        r63 r63Var = r63.h;
        this.s = new fn(this, 0L, 350L, r63Var);
        this.y = new fn(this, 0L, 320L, r63Var);
    }

    public final void a() {
        an[] anVarArr;
        w04 w04Var = this.E;
        dx dxVar = w04Var.m1;
        if (dxVar == null) {
            anVarArr = new an[0];
        } else {
            an[] anVarArr2 = new an[dxVar.getChildCount()];
            for (int i = 0; i < dxVar.getChildCount(); i++) {
                View childAt = dxVar.getChildAt(i);
                if (childAt instanceof p04) {
                    anVarArr2[i] = ((p04) childAt).c;
                }
            }
            anVarArr = anVarArr2;
        }
        w04Var.h1 = an.update(3, this, anVarArr, w04Var.h1);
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
        ArrayList arrayList2;
        n04 n04Var;
        float f3;
        float f4;
        an anVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        w04 w04Var = this.E;
        bk2 bk2Var = w04Var.v1;
        dx dxVar = w04Var.m1;
        if (!this.d) {
            return;
        }
        int w0 = jwb.w0(jwb.h5, w04Var.H0);
        Paint paint = this.a;
        paint.setColor(w0);
        jwb.m(paint);
        this.b.reset();
        float y0 = w04Var.y0();
        if (y0 <= w04Var.b.getPaddingTop()) {
            z = true;
        } else {
            z = false;
        }
        float d = this.s.d(z);
        float f5 = 0.0f;
        float U1 = am.U1(y0, 0.0f, d);
        if (this.w != null) {
            float M = am.M(140.0f);
            float M2 = am.M(20.0f);
            if (U1 < M + M2) {
                this.x = false;
            }
            f = 20.0f;
            f2 = 2.0f;
            this.w.setAlpha(this.y.d(this.x));
            int i2 = (this.w.getAlpha() > 0.0f ? 1 : (this.w.getAlpha() == 0.0f ? 0 : -1));
            ImageReceiver imageReceiver = this.w;
            if (i2 > 0) {
                float alpha = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                float f6 = (U1 - M2) - (M / 2.0f);
                float f7 = alpha / 2.0f;
                this.w.i0((getWidth() / 2.0f) - f7, f6 - f7, alpha, alpha);
                this.w.h(canvas2, null);
            } else {
                imageReceiver.K();
                this.w = null;
            }
        } else {
            f = 20.0f;
            f2 = 2.0f;
        }
        float f8 = 1.0f;
        float M3 = am.M((1.0f - d) * 14.0f);
        RectF rectF = am.P;
        rectF.set(getPaddingLeft(), U1, getWidth() - getPaddingRight(), getBottom() + M3);
        this.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
        canvas2.drawPath(this.b, paint);
        if (d > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = this.c;
        if (bool == null || z2 != bool.booleanValue()) {
            this.c = Boolean.valueOf(z2);
            w04Var.E0(z2);
        }
        jwb.s0.setColor(jwb.w0(jwb.xj, w04Var.H0));
        jwb.s0.setAlpha((int) (i2f.a(U1 / am.M(f), 0.0f, 1.0f) * jwb.s0.getAlpha()));
        int M4 = am.M(36.0f);
        float M5 = U1 + am.M(10.0f);
        rectF.set((getMeasuredWidth() - M4) / 2, M5, (getMeasuredWidth() + M4) / 2, am.M(4.0f) + M5);
        canvas2.drawRoundRect(rectF, am.M(f2), am.M(f2), jwb.s0);
        View view = w04Var.o1;
        if (!dxVar.canScrollVertically(1) && w04Var.r1.getVisibility() != 0) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (dxVar != null) {
            canvas2.save();
            canvas2.translate(dxVar.getLeft(), dxVar.getY() + 0.0f);
            canvas2.clipRect(0, 0, dxVar.getWidth(), dxVar.getHeight());
            float f9 = 255.0f;
            canvas2.saveLayerAlpha(0.0f, 0.0f, dxVar.getWidth(), dxVar.getHeight(), (int) (dxVar.getAlpha() * 255.0f), 31);
            int i3 = 0;
            while (true) {
                sparseArray = this.e;
                int size = sparseArray.size();
                arrayList = this.n;
                if (i3 >= size) {
                    break;
                }
                ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i3);
                arrayList3.clear();
                arrayList.add(arrayList3);
                i3++;
            }
            sparseArray.clear();
            int i4 = 0;
            while (i4 < dxVar.getChildCount()) {
                View childAt = dxVar.getChildAt(i4);
                if (childAt instanceof p04) {
                    p04 p04Var = (p04) childAt;
                    if (p04Var.isPressed()) {
                        float f10 = p04Var.e;
                        if (f10 != f8) {
                            p04Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                            p04Var.invalidate();
                        }
                    }
                    if (w04Var.h1 == null || (anVar = p04Var.c) == null) {
                        f3 = f8;
                    } else {
                        f3 = f8;
                        pm pmVar = (pm) w04Var.h1.get(anVar.getDocumentId());
                        if (pmVar != null) {
                            int w02 = jwb.w0(jwb.G6, w04Var.H0);
                            if (w02 == w04Var.K1 && (porterDuffColorFilter = w04Var.J1) != null) {
                                f4 = f9;
                            } else {
                                w04Var.K1 = w02;
                                f4 = f9;
                                porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN);
                                w04Var.J1 = porterDuffColorFilter;
                            }
                            pmVar.setColorFilter(porterDuffColorFilter);
                            ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                            if (arrayList4 == null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList4 = (ArrayList) ah4.l(1, arrayList);
                                } else {
                                    arrayList4 = new ArrayList();
                                }
                                sparseArray.put(childAt.getTop(), arrayList4);
                            }
                            arrayList4.add(p04Var);
                        }
                    }
                    f4 = f9;
                } else {
                    f3 = f8;
                    f4 = f9;
                    canvas2.save();
                    canvas2.translate(childAt.getLeft(), childAt.getTop());
                    childAt.draw(canvas2);
                    canvas2.restore();
                }
                i4++;
                f8 = f3;
                f9 = f4;
                f5 = 0.0f;
            }
            float f11 = f8;
            float f12 = f9;
            ArrayList arrayList5 = this.h;
            arrayList5.clear();
            ArrayList arrayList6 = this.f;
            arrayList5.addAll(arrayList6);
            arrayList6.clear();
            long currentTimeMillis = System.currentTimeMillis();
            int i5 = 0;
            while (true) {
                int size2 = sparseArray.size();
                arrayList2 = this.r;
                if (i5 >= size2) {
                    break;
                }
                ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i5);
                View view2 = (View) arrayList7.get(0);
                dxVar.getClass();
                int S = RecyclerView.S(view2);
                SparseArray sparseArray2 = sparseArray;
                int i6 = 0;
                while (true) {
                    if (i6 < arrayList5.size()) {
                        if (((n04) arrayList5.get(i6)).N == S) {
                            n04Var = (n04) arrayList5.get(i6);
                            arrayList5.remove(i6);
                            break;
                        }
                        i6++;
                    } else {
                        n04Var = null;
                        break;
                    }
                }
                if (n04Var == null) {
                    if (!arrayList2.isEmpty()) {
                        n04Var = (n04) ah4.l(1, arrayList2);
                    } else {
                        n04Var = new n04(this);
                        n04Var.l(7);
                    }
                    n04Var.N = S;
                    n04Var.e();
                }
                arrayList6.add(n04Var);
                n04Var.O = arrayList7;
                canvas2.save();
                canvas2.translate(0.0f, view2.getY() + view2.getPaddingTop());
                n04 n04Var2 = n04Var;
                Canvas canvas3 = canvas2;
                n04Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view2.getMeasuredHeight() - view2.getPaddingBottom(), 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i5++;
                sparseArray = sparseArray2;
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((n04) arrayList5.get(i7));
                    ((n04) arrayList5.get(i7)).O = null;
                    ((n04) arrayList5.get(i7)).k();
                } else {
                    ((n04) arrayList5.get(i7)).f();
                }
            }
            arrayList5.clear();
            canvas2.restore();
            canvas2.restore();
            if (dxVar.getAlpha() < f11) {
                int width = getWidth() / 2;
                int height = (getHeight() + ((int) M5)) / 2;
                int M6 = am.M(16.0f);
                bk2Var.setAlpha((int) ((f11 - dxVar.getAlpha()) * f12));
                bk2Var.setBounds(width - M6, height - M6, width + M6, height + M6);
                bk2Var.draw(canvas2);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            w04 w04Var = this.E;
            if (y < w04Var.y0() - am.M(6.0f)) {
                w04Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = true;
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        int i = 0;
        this.d = false;
        int i2 = 0;
        while (true) {
            arrayList = this.f;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((n04) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((n04) arrayList2.get(i)).f();
            i++;
        }
        arrayList.clear();
        an.release(this, this.E.h1);
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }
}
