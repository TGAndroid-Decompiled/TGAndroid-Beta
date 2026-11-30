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
public final class py3 extends FrameLayout {
    public final xy3 E;
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;
    public final mm s;
    public ImageReceiver w;
    public boolean x;
    public final mm y;

    public py3(xy3 xy3Var, Context context) {
        super(context);
        this.E = xy3Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
        v43 v43Var = v43.h;
        this.s = new mm(this, 0L, 350L, v43Var);
        this.y = new mm(this, 0L, 320L, v43Var);
    }

    public final void a() {
        hm[] hmVarArr;
        xy3 xy3Var = this.E;
        hw hwVar = xy3Var.q1;
        if (hwVar == null) {
            hmVarArr = new hm[0];
        } else {
            hm[] hmVarArr2 = new hm[hwVar.getChildCount()];
            for (int i = 0; i < hwVar.getChildCount(); i++) {
                View childAt = hwVar.getChildAt(i);
                if (childAt instanceof qy3) {
                    hmVarArr2[i] = ((qy3) childAt).c;
                }
            }
            hmVarArr = hmVarArr2;
        }
        xy3Var.l1 = hm.update(3, this, hmVarArr, xy3Var.l1);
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
        oy3 oy3Var;
        float f3;
        float f4;
        hm hmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        xy3 xy3Var = this.E;
        mi2 mi2Var = xy3Var.z1;
        hw hwVar = xy3Var.q1;
        if (!this.d) {
            return;
        }
        int v0 = xrb.v0(xrb.h5, xy3Var.J0);
        Paint paint = this.a;
        paint.setColor(v0);
        xrb.m(paint);
        this.b.reset();
        float E0 = xy3Var.E0();
        if (E0 <= xy3Var.b.getPaddingTop()) {
            z = true;
        } else {
            z = false;
        }
        float d = this.s.d(z);
        float f5 = 0.0f;
        float S1 = hl.S1(E0, 0.0f, d);
        if (this.w != null) {
            float M = hl.M(140.0f);
            float M2 = hl.M(20.0f);
            if (S1 < M + M2) {
                this.x = false;
            }
            f = 20.0f;
            f2 = 2.0f;
            this.w.setAlpha(this.y.d(this.x));
            int i2 = (this.w.getAlpha() > 0.0f ? 1 : (this.w.getAlpha() == 0.0f ? 0 : -1));
            ImageReceiver imageReceiver = this.w;
            if (i2 > 0) {
                float alpha = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                float f6 = (S1 - M2) - (M / 2.0f);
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
        float M3 = hl.M((1.0f - d) * 14.0f);
        RectF rectF = hl.P;
        rectF.set(getPaddingLeft(), S1, getWidth() - getPaddingRight(), getBottom() + M3);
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
            xy3Var.K0(z2);
        }
        xrb.s0.setColor(xrb.v0(xrb.zj, xy3Var.J0));
        xrb.s0.setAlpha((int) (xxe.a(S1 / hl.M(f), 0.0f, 1.0f) * xrb.s0.getAlpha()));
        int M4 = hl.M(36.0f);
        float M5 = S1 + hl.M(10.0f);
        rectF.set((getMeasuredWidth() - M4) / 2, M5, (getMeasuredWidth() + M4) / 2, hl.M(4.0f) + M5);
        canvas2.drawRoundRect(rectF, hl.M(f2), hl.M(f2), xrb.s0);
        View view = xy3Var.s1;
        if (!hwVar.canScrollVertically(1) && xy3Var.v1.getVisibility() != 0) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (hwVar != null) {
            canvas2.save();
            canvas2.translate(hwVar.getLeft(), hwVar.getY() + 0.0f);
            canvas2.clipRect(0, 0, hwVar.getWidth(), hwVar.getHeight());
            float f9 = 255.0f;
            canvas2.saveLayerAlpha(0.0f, 0.0f, hwVar.getWidth(), hwVar.getHeight(), (int) (hwVar.getAlpha() * 255.0f), 31);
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
            while (i4 < hwVar.getChildCount()) {
                View childAt = hwVar.getChildAt(i4);
                if (childAt instanceof qy3) {
                    qy3 qy3Var = (qy3) childAt;
                    if (qy3Var.isPressed()) {
                        float f10 = qy3Var.e;
                        if (f10 != f8) {
                            qy3Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                            qy3Var.invalidate();
                        }
                    }
                    if (xy3Var.l1 == null || (hmVar = qy3Var.c) == null) {
                        f3 = f8;
                    } else {
                        f3 = f8;
                        wl wlVar = (wl) xy3Var.l1.get(hmVar.getDocumentId());
                        if (wlVar != null) {
                            int v02 = xrb.v0(xrb.G6, xy3Var.J0);
                            if (v02 == xy3Var.O1 && (porterDuffColorFilter = xy3Var.N1) != null) {
                                f4 = f9;
                            } else {
                                xy3Var.O1 = v02;
                                f4 = f9;
                                porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                                xy3Var.N1 = porterDuffColorFilter;
                            }
                            wlVar.setColorFilter(porterDuffColorFilter);
                            ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                            if (arrayList4 == null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList4 = (ArrayList) se4.m(1, arrayList);
                                } else {
                                    arrayList4 = new ArrayList();
                                }
                                sparseArray.put(childAt.getTop(), arrayList4);
                            }
                            arrayList4.add(qy3Var);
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
                hwVar.getClass();
                int S = RecyclerView.S(view2);
                SparseArray sparseArray2 = sparseArray;
                int i6 = 0;
                while (true) {
                    if (i6 < arrayList5.size()) {
                        if (((oy3) arrayList5.get(i6)).N == S) {
                            oy3Var = (oy3) arrayList5.get(i6);
                            arrayList5.remove(i6);
                            break;
                        }
                        i6++;
                    } else {
                        oy3Var = null;
                        break;
                    }
                }
                if (oy3Var == null) {
                    if (!arrayList2.isEmpty()) {
                        oy3Var = (oy3) se4.m(1, arrayList2);
                    } else {
                        oy3Var = new oy3(this);
                        oy3Var.l(7);
                    }
                    oy3Var.N = S;
                    oy3Var.e();
                }
                arrayList6.add(oy3Var);
                oy3Var.O = arrayList7;
                canvas2.save();
                canvas2.translate(0.0f, view2.getY() + view2.getPaddingTop());
                oy3 oy3Var2 = oy3Var;
                Canvas canvas3 = canvas2;
                oy3Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view2.getMeasuredHeight() - view2.getPaddingBottom(), 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i5++;
                sparseArray = sparseArray2;
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((oy3) arrayList5.get(i7));
                    ((oy3) arrayList5.get(i7)).O = null;
                    ((oy3) arrayList5.get(i7)).k();
                } else {
                    ((oy3) arrayList5.get(i7)).f();
                }
            }
            arrayList5.clear();
            canvas2.restore();
            canvas2.restore();
            if (hwVar.getAlpha() < f11) {
                int width = getWidth() / 2;
                int height = (getHeight() + ((int) M5)) / 2;
                int M6 = hl.M(16.0f);
                mi2Var.setAlpha((int) ((f11 - hwVar.getAlpha()) * f12));
                mi2Var.setBounds(width - M6, height - M6, width + M6, height + M6);
                mi2Var.draw(canvas2);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            xy3 xy3Var = this.E;
            if (y < xy3Var.E0() - hl.M(6.0f)) {
                xy3Var.dismiss();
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
            ((oy3) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((oy3) arrayList2.get(i)).f();
            i++;
        }
        arrayList.clear();
        hm.release(this, this.E.l1);
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }
}
