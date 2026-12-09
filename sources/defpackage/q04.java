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
public final class q04 extends FrameLayout {
    public final y04 E;
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;
    public final gn s;
    public ImageReceiver w;
    public boolean x;
    public final gn y;

    public q04(y04 y04Var, Context context) {
        super(context);
        this.E = y04Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
        t63 t63Var = t63.h;
        this.s = new gn(this, 0L, 350L, t63Var);
        this.y = new gn(this, 0L, 320L, t63Var);
    }

    public final void a() {
        bn[] bnVarArr;
        y04 y04Var = this.E;
        ex exVar = y04Var.m1;
        if (exVar == null) {
            bnVarArr = new bn[0];
        } else {
            bn[] bnVarArr2 = new bn[exVar.getChildCount()];
            for (int i = 0; i < exVar.getChildCount(); i++) {
                View childAt = exVar.getChildAt(i);
                if (childAt instanceof r04) {
                    bnVarArr2[i] = ((r04) childAt).c;
                }
            }
            bnVarArr = bnVarArr2;
        }
        y04Var.h1 = bn.update(3, this, bnVarArr, y04Var.h1);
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
        p04 p04Var;
        float f3;
        float f4;
        bn bnVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        y04 y04Var = this.E;
        bk2 bk2Var = y04Var.v1;
        ex exVar = y04Var.m1;
        if (!this.d) {
            return;
        }
        int w0 = nwb.w0(nwb.h5, y04Var.H0);
        Paint paint = this.a;
        paint.setColor(w0);
        nwb.m(paint);
        this.b.reset();
        float y0 = y04Var.y0();
        if (y0 <= y04Var.b.getPaddingTop()) {
            z = true;
        } else {
            z = false;
        }
        float d = this.s.d(z);
        float f5 = 0.0f;
        float U1 = bm.U1(y0, 0.0f, d);
        if (this.w != null) {
            float M = bm.M(140.0f);
            float M2 = bm.M(20.0f);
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
        float M3 = bm.M((1.0f - d) * 14.0f);
        RectF rectF = bm.P;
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
            y04Var.E0(z2);
        }
        nwb.s0.setColor(nwb.w0(nwb.xj, y04Var.H0));
        nwb.s0.setAlpha((int) (r2f.a(U1 / bm.M(f), 0.0f, 1.0f) * nwb.s0.getAlpha()));
        int M4 = bm.M(36.0f);
        float M5 = U1 + bm.M(10.0f);
        rectF.set((getMeasuredWidth() - M4) / 2, M5, (getMeasuredWidth() + M4) / 2, bm.M(4.0f) + M5);
        canvas2.drawRoundRect(rectF, bm.M(f2), bm.M(f2), nwb.s0);
        View view = y04Var.o1;
        if (!exVar.canScrollVertically(1) && y04Var.r1.getVisibility() != 0) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (exVar != null) {
            canvas2.save();
            canvas2.translate(exVar.getLeft(), exVar.getY() + 0.0f);
            canvas2.clipRect(0, 0, exVar.getWidth(), exVar.getHeight());
            float f9 = 255.0f;
            canvas2.saveLayerAlpha(0.0f, 0.0f, exVar.getWidth(), exVar.getHeight(), (int) (exVar.getAlpha() * 255.0f), 31);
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
            while (i4 < exVar.getChildCount()) {
                View childAt = exVar.getChildAt(i4);
                if (childAt instanceof r04) {
                    r04 r04Var = (r04) childAt;
                    if (r04Var.isPressed()) {
                        float f10 = r04Var.e;
                        if (f10 != f8) {
                            r04Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                            r04Var.invalidate();
                        }
                    }
                    if (y04Var.h1 == null || (bnVar = r04Var.c) == null) {
                        f3 = f8;
                    } else {
                        f3 = f8;
                        qm qmVar = (qm) y04Var.h1.get(bnVar.getDocumentId());
                        if (qmVar != null) {
                            int w02 = nwb.w0(nwb.G6, y04Var.H0);
                            if (w02 == y04Var.K1 && (porterDuffColorFilter = y04Var.J1) != null) {
                                f4 = f9;
                            } else {
                                y04Var.K1 = w02;
                                f4 = f9;
                                porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN);
                                y04Var.J1 = porterDuffColorFilter;
                            }
                            qmVar.setColorFilter(porterDuffColorFilter);
                            ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                            if (arrayList4 == null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList4 = (ArrayList) bh4.l(1, arrayList);
                                } else {
                                    arrayList4 = new ArrayList();
                                }
                                sparseArray.put(childAt.getTop(), arrayList4);
                            }
                            arrayList4.add(r04Var);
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
                exVar.getClass();
                int S = RecyclerView.S(view2);
                SparseArray sparseArray2 = sparseArray;
                int i6 = 0;
                while (true) {
                    if (i6 < arrayList5.size()) {
                        if (((p04) arrayList5.get(i6)).N == S) {
                            p04Var = (p04) arrayList5.get(i6);
                            arrayList5.remove(i6);
                            break;
                        }
                        i6++;
                    } else {
                        p04Var = null;
                        break;
                    }
                }
                if (p04Var == null) {
                    if (!arrayList2.isEmpty()) {
                        p04Var = (p04) bh4.l(1, arrayList2);
                    } else {
                        p04Var = new p04(this);
                        p04Var.l(7);
                    }
                    p04Var.N = S;
                    p04Var.e();
                }
                arrayList6.add(p04Var);
                p04Var.O = arrayList7;
                canvas2.save();
                canvas2.translate(0.0f, view2.getY() + view2.getPaddingTop());
                p04 p04Var2 = p04Var;
                Canvas canvas3 = canvas2;
                p04Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view2.getMeasuredHeight() - view2.getPaddingBottom(), 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i5++;
                sparseArray = sparseArray2;
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((p04) arrayList5.get(i7));
                    ((p04) arrayList5.get(i7)).O = null;
                    ((p04) arrayList5.get(i7)).k();
                } else {
                    ((p04) arrayList5.get(i7)).f();
                }
            }
            arrayList5.clear();
            canvas2.restore();
            canvas2.restore();
            if (exVar.getAlpha() < f11) {
                int width = getWidth() / 2;
                int height = (getHeight() + ((int) M5)) / 2;
                int M6 = bm.M(16.0f);
                bk2Var.setAlpha((int) ((f11 - exVar.getAlpha()) * f12));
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
            y04 y04Var = this.E;
            if (y < y04Var.y0() - bm.M(6.0f)) {
                y04Var.dismiss();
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
            ((p04) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((p04) arrayList2.get(i)).f();
            i++;
        }
        arrayList.clear();
        bn.release(this, this.E.h1);
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }
}
