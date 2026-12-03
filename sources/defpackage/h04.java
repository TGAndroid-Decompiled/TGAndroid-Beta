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
public final class h04 extends FrameLayout {
    public final p04 E;
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;
    public final um s;
    public ImageReceiver w;
    public boolean x;
    public final um y;

    public h04(p04 p04Var, Context context) {
        super(context);
        this.E = p04Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
        k63 k63Var = k63.h;
        this.s = new um(this, 0L, 350L, k63Var);
        this.y = new um(this, 0L, 320L, k63Var);
    }

    public final void a() {
        pm[] pmVarArr;
        p04 p04Var = this.E;
        uw uwVar = p04Var.m1;
        if (uwVar == null) {
            pmVarArr = new pm[0];
        } else {
            pm[] pmVarArr2 = new pm[uwVar.getChildCount()];
            for (int i = 0; i < uwVar.getChildCount(); i++) {
                View childAt = uwVar.getChildAt(i);
                if (childAt instanceof i04) {
                    pmVarArr2[i] = ((i04) childAt).c;
                }
            }
            pmVarArr = pmVarArr2;
        }
        p04Var.h1 = pm.update(3, this, pmVarArr, p04Var.h1);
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
        g04 g04Var;
        float f3;
        float f4;
        pm pmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        p04 p04Var = this.E;
        tj2 tj2Var = p04Var.v1;
        uw uwVar = p04Var.m1;
        if (!this.d) {
            return;
        }
        int v0 = wtb.v0(wtb.h5, p04Var.H0);
        Paint paint = this.a;
        paint.setColor(v0);
        wtb.m(paint);
        this.b.reset();
        float y0 = p04Var.y0();
        if (y0 <= p04Var.b.getPaddingTop()) {
            z = true;
        } else {
            z = false;
        }
        float d = this.s.d(z);
        float f5 = 0.0f;
        float T1 = pl.T1(y0, 0.0f, d);
        if (this.w != null) {
            float M = pl.M(140.0f);
            float M2 = pl.M(20.0f);
            if (T1 < M + M2) {
                this.x = false;
            }
            f = 20.0f;
            f2 = 2.0f;
            this.w.setAlpha(this.y.d(this.x));
            int i2 = (this.w.getAlpha() > 0.0f ? 1 : (this.w.getAlpha() == 0.0f ? 0 : -1));
            ImageReceiver imageReceiver = this.w;
            if (i2 > 0) {
                float alpha = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                float f6 = (T1 - M2) - (M / 2.0f);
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
        float M3 = pl.M((1.0f - d) * 14.0f);
        RectF rectF = pl.P;
        rectF.set(getPaddingLeft(), T1, getWidth() - getPaddingRight(), getBottom() + M3);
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
            p04Var.E0(z2);
        }
        wtb.s0.setColor(wtb.v0(wtb.zj, p04Var.H0));
        wtb.s0.setAlpha((int) (yze.a(T1 / pl.M(f), 0.0f, 1.0f) * wtb.s0.getAlpha()));
        int M4 = pl.M(36.0f);
        float M5 = T1 + pl.M(10.0f);
        rectF.set((getMeasuredWidth() - M4) / 2, M5, (getMeasuredWidth() + M4) / 2, pl.M(4.0f) + M5);
        canvas2.drawRoundRect(rectF, pl.M(f2), pl.M(f2), wtb.s0);
        View view = p04Var.o1;
        if (!uwVar.canScrollVertically(1) && p04Var.r1.getVisibility() != 0) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (uwVar != null) {
            canvas2.save();
            canvas2.translate(uwVar.getLeft(), uwVar.getY() + 0.0f);
            canvas2.clipRect(0, 0, uwVar.getWidth(), uwVar.getHeight());
            float f9 = 255.0f;
            canvas2.saveLayerAlpha(0.0f, 0.0f, uwVar.getWidth(), uwVar.getHeight(), (int) (uwVar.getAlpha() * 255.0f), 31);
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
            while (i4 < uwVar.getChildCount()) {
                View childAt = uwVar.getChildAt(i4);
                if (childAt instanceof i04) {
                    i04 i04Var = (i04) childAt;
                    if (i04Var.isPressed()) {
                        float f10 = i04Var.e;
                        if (f10 != f8) {
                            i04Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                            i04Var.invalidate();
                        }
                    }
                    if (p04Var.h1 == null || (pmVar = i04Var.c) == null) {
                        f3 = f8;
                    } else {
                        f3 = f8;
                        em emVar = (em) p04Var.h1.get(pmVar.getDocumentId());
                        if (emVar != null) {
                            int v02 = wtb.v0(wtb.G6, p04Var.H0);
                            if (v02 == p04Var.K1 && (porterDuffColorFilter = p04Var.J1) != null) {
                                f4 = f9;
                            } else {
                                p04Var.K1 = v02;
                                f4 = f9;
                                porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                                p04Var.J1 = porterDuffColorFilter;
                            }
                            emVar.setColorFilter(porterDuffColorFilter);
                            ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                            if (arrayList4 == null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList4 = (ArrayList) en4.l(1, arrayList);
                                } else {
                                    arrayList4 = new ArrayList();
                                }
                                sparseArray.put(childAt.getTop(), arrayList4);
                            }
                            arrayList4.add(i04Var);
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
                uwVar.getClass();
                int S = RecyclerView.S(view2);
                SparseArray sparseArray2 = sparseArray;
                int i6 = 0;
                while (true) {
                    if (i6 < arrayList5.size()) {
                        if (((g04) arrayList5.get(i6)).N == S) {
                            g04Var = (g04) arrayList5.get(i6);
                            arrayList5.remove(i6);
                            break;
                        }
                        i6++;
                    } else {
                        g04Var = null;
                        break;
                    }
                }
                if (g04Var == null) {
                    if (!arrayList2.isEmpty()) {
                        g04Var = (g04) en4.l(1, arrayList2);
                    } else {
                        g04Var = new g04(this);
                        g04Var.l(7);
                    }
                    g04Var.N = S;
                    g04Var.e();
                }
                arrayList6.add(g04Var);
                g04Var.O = arrayList7;
                canvas2.save();
                canvas2.translate(0.0f, view2.getY() + view2.getPaddingTop());
                g04 g04Var2 = g04Var;
                Canvas canvas3 = canvas2;
                g04Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view2.getMeasuredHeight() - view2.getPaddingBottom(), 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i5++;
                sparseArray = sparseArray2;
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((g04) arrayList5.get(i7));
                    ((g04) arrayList5.get(i7)).O = null;
                    ((g04) arrayList5.get(i7)).k();
                } else {
                    ((g04) arrayList5.get(i7)).f();
                }
            }
            arrayList5.clear();
            canvas2.restore();
            canvas2.restore();
            if (uwVar.getAlpha() < f11) {
                int width = getWidth() / 2;
                int height = (getHeight() + ((int) M5)) / 2;
                int M6 = pl.M(16.0f);
                tj2Var.setAlpha((int) ((f11 - uwVar.getAlpha()) * f12));
                tj2Var.setBounds(width - M6, height - M6, width + M6, height + M6);
                tj2Var.draw(canvas2);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            p04 p04Var = this.E;
            if (y < p04Var.y0() - pl.M(6.0f)) {
                p04Var.dismiss();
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
            ((g04) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((g04) arrayList2.get(i)).f();
            i++;
        }
        arrayList.clear();
        pm.release(this, this.E.h1);
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }
}
