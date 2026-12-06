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
public final class l04 extends FrameLayout {
    public final t04 E;
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;
    public final zm s;
    public ImageReceiver w;
    public boolean x;
    public final zm y;

    public l04(t04 t04Var, Context context) {
        super(context);
        this.E = t04Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
        n63 n63Var = n63.h;
        this.s = new zm(this, 0L, 350L, n63Var);
        this.y = new zm(this, 0L, 320L, n63Var);
    }

    public final void a() {
        um[] umVarArr;
        t04 t04Var = this.E;
        zw zwVar = t04Var.m1;
        if (zwVar == null) {
            umVarArr = new um[0];
        } else {
            um[] umVarArr2 = new um[zwVar.getChildCount()];
            for (int i = 0; i < zwVar.getChildCount(); i++) {
                View childAt = zwVar.getChildAt(i);
                if (childAt instanceof m04) {
                    umVarArr2[i] = ((m04) childAt).c;
                }
            }
            umVarArr = umVarArr2;
        }
        t04Var.h1 = um.update(3, this, umVarArr, t04Var.h1);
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
        k04 k04Var;
        float f3;
        float f4;
        um umVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        t04 t04Var = this.E;
        xj2 xj2Var = t04Var.v1;
        zw zwVar = t04Var.m1;
        if (!this.d) {
            return;
        }
        int w0 = svb.w0(svb.h5, t04Var.H0);
        Paint paint = this.a;
        paint.setColor(w0);
        svb.m(paint);
        this.b.reset();
        float y0 = t04Var.y0();
        if (y0 <= t04Var.b.getPaddingTop()) {
            z = true;
        } else {
            z = false;
        }
        float d = this.s.d(z);
        float f5 = 0.0f;
        float T1 = ul.T1(y0, 0.0f, d);
        if (this.w != null) {
            float M = ul.M(140.0f);
            float M2 = ul.M(20.0f);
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
        float M3 = ul.M((1.0f - d) * 14.0f);
        RectF rectF = ul.P;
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
            t04Var.E0(z2);
        }
        svb.s0.setColor(svb.w0(svb.xj, t04Var.H0));
        svb.s0.setAlpha((int) (t1f.a(T1 / ul.M(f), 0.0f, 1.0f) * svb.s0.getAlpha()));
        int M4 = ul.M(36.0f);
        float M5 = T1 + ul.M(10.0f);
        rectF.set((getMeasuredWidth() - M4) / 2, M5, (getMeasuredWidth() + M4) / 2, ul.M(4.0f) + M5);
        canvas2.drawRoundRect(rectF, ul.M(f2), ul.M(f2), svb.s0);
        View view = t04Var.o1;
        if (!zwVar.canScrollVertically(1) && t04Var.r1.getVisibility() != 0) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (zwVar != null) {
            canvas2.save();
            canvas2.translate(zwVar.getLeft(), zwVar.getY() + 0.0f);
            canvas2.clipRect(0, 0, zwVar.getWidth(), zwVar.getHeight());
            float f9 = 255.0f;
            canvas2.saveLayerAlpha(0.0f, 0.0f, zwVar.getWidth(), zwVar.getHeight(), (int) (zwVar.getAlpha() * 255.0f), 31);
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
            while (i4 < zwVar.getChildCount()) {
                View childAt = zwVar.getChildAt(i4);
                if (childAt instanceof m04) {
                    m04 m04Var = (m04) childAt;
                    if (m04Var.isPressed()) {
                        float f10 = m04Var.e;
                        if (f10 != f8) {
                            m04Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                            m04Var.invalidate();
                        }
                    }
                    if (t04Var.h1 == null || (umVar = m04Var.c) == null) {
                        f3 = f8;
                    } else {
                        f3 = f8;
                        jm jmVar = (jm) t04Var.h1.get(umVar.getDocumentId());
                        if (jmVar != null) {
                            int w02 = svb.w0(svb.G6, t04Var.H0);
                            if (w02 == t04Var.K1 && (porterDuffColorFilter = t04Var.J1) != null) {
                                f4 = f9;
                            } else {
                                t04Var.K1 = w02;
                                f4 = f9;
                                porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN);
                                t04Var.J1 = porterDuffColorFilter;
                            }
                            jmVar.setColorFilter(porterDuffColorFilter);
                            ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                            if (arrayList4 == null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList4 = (ArrayList) xg4.l(1, arrayList);
                                } else {
                                    arrayList4 = new ArrayList();
                                }
                                sparseArray.put(childAt.getTop(), arrayList4);
                            }
                            arrayList4.add(m04Var);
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
                zwVar.getClass();
                int S = RecyclerView.S(view2);
                SparseArray sparseArray2 = sparseArray;
                int i6 = 0;
                while (true) {
                    if (i6 < arrayList5.size()) {
                        if (((k04) arrayList5.get(i6)).N == S) {
                            k04Var = (k04) arrayList5.get(i6);
                            arrayList5.remove(i6);
                            break;
                        }
                        i6++;
                    } else {
                        k04Var = null;
                        break;
                    }
                }
                if (k04Var == null) {
                    if (!arrayList2.isEmpty()) {
                        k04Var = (k04) xg4.l(1, arrayList2);
                    } else {
                        k04Var = new k04(this);
                        k04Var.l(7);
                    }
                    k04Var.N = S;
                    k04Var.e();
                }
                arrayList6.add(k04Var);
                k04Var.O = arrayList7;
                canvas2.save();
                canvas2.translate(0.0f, view2.getY() + view2.getPaddingTop());
                k04 k04Var2 = k04Var;
                Canvas canvas3 = canvas2;
                k04Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view2.getMeasuredHeight() - view2.getPaddingBottom(), 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i5++;
                sparseArray = sparseArray2;
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((k04) arrayList5.get(i7));
                    ((k04) arrayList5.get(i7)).O = null;
                    ((k04) arrayList5.get(i7)).k();
                } else {
                    ((k04) arrayList5.get(i7)).f();
                }
            }
            arrayList5.clear();
            canvas2.restore();
            canvas2.restore();
            if (zwVar.getAlpha() < f11) {
                int width = getWidth() / 2;
                int height = (getHeight() + ((int) M5)) / 2;
                int M6 = ul.M(16.0f);
                xj2Var.setAlpha((int) ((f11 - zwVar.getAlpha()) * f12));
                xj2Var.setBounds(width - M6, height - M6, width + M6, height + M6);
                xj2Var.draw(canvas2);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            t04 t04Var = this.E;
            if (y < t04Var.y0() - ul.M(6.0f)) {
                t04Var.dismiss();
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
            ((k04) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((k04) arrayList2.get(i)).f();
            i++;
        }
        arrayList.clear();
        um.release(this, this.E.h1);
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }
}
