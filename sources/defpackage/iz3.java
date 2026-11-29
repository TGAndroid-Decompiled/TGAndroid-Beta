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
public final class iz3 extends FrameLayout {
    public final qz3 E;
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;
    public final mn s;
    public ImageReceiver w;
    public boolean x;
    public final mn y;

    public iz3(qz3 qz3Var, Context context) {
        super(context);
        this.E = qz3Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
        r53 r53Var = r53.h;
        this.s = new mn(this, 0L, 350L, r53Var);
        this.y = new mn(this, 0L, 320L, r53Var);
    }

    public final void a() {
        hn[] hnVarArr;
        qz3 qz3Var = this.E;
        hx hxVar = qz3Var.q1;
        if (hxVar == null) {
            hnVarArr = new hn[0];
        } else {
            hn[] hnVarArr2 = new hn[hxVar.getChildCount()];
            for (int i = 0; i < hxVar.getChildCount(); i++) {
                View childAt = hxVar.getChildAt(i);
                if (childAt instanceof jz3) {
                    hnVarArr2[i] = ((jz3) childAt).c;
                }
            }
            hnVarArr = hnVarArr2;
        }
        qz3Var.l1 = hn.update(3, this, hnVarArr, qz3Var.l1);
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
        hz3 hz3Var;
        float f3;
        float f4;
        hn hnVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        qz3 qz3Var = this.E;
        kj2 kj2Var = qz3Var.z1;
        hx hxVar = qz3Var.q1;
        if (!this.d) {
            return;
        }
        int v0 = brb.v0(brb.h5, qz3Var.J0);
        Paint paint = this.a;
        paint.setColor(v0);
        brb.m(paint);
        this.b.reset();
        float E0 = qz3Var.E0();
        if (E0 <= qz3Var.b.getPaddingTop()) {
            z = true;
        } else {
            z = false;
        }
        float d = this.s.d(z);
        float f5 = 0.0f;
        float R1 = hm.R1(E0, 0.0f, d);
        if (this.w != null) {
            float L = hm.L(140.0f);
            float L2 = hm.L(20.0f);
            if (R1 < L + L2) {
                this.x = false;
            }
            f = 20.0f;
            f2 = 2.0f;
            this.w.setAlpha(this.y.d(this.x));
            int i2 = (this.w.getAlpha() > 0.0f ? 1 : (this.w.getAlpha() == 0.0f ? 0 : -1));
            ImageReceiver imageReceiver = this.w;
            if (i2 > 0) {
                float alpha = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * L;
                float f6 = (R1 - L2) - (L / 2.0f);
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
        float L3 = hm.L((1.0f - d) * 14.0f);
        RectF rectF = hm.P;
        rectF.set(getPaddingLeft(), R1, getWidth() - getPaddingRight(), getBottom() + L3);
        this.b.addRoundRect(rectF, L3, L3, Path.Direction.CW);
        canvas2.drawPath(this.b, paint);
        if (d > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = this.c;
        if (bool == null || z2 != bool.booleanValue()) {
            this.c = Boolean.valueOf(z2);
            qz3Var.K0(z2);
        }
        brb.s0.setColor(brb.v0(brb.zj, qz3Var.J0));
        brb.s0.setAlpha((int) (owe.a(R1 / hm.L(f), 0.0f, 1.0f) * brb.s0.getAlpha()));
        int L4 = hm.L(36.0f);
        float L5 = R1 + hm.L(10.0f);
        rectF.set((getMeasuredWidth() - L4) / 2, L5, (getMeasuredWidth() + L4) / 2, hm.L(4.0f) + L5);
        canvas2.drawRoundRect(rectF, hm.L(f2), hm.L(f2), brb.s0);
        View view = qz3Var.s1;
        if (!hxVar.canScrollVertically(1) && qz3Var.v1.getVisibility() != 0) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (hxVar != null) {
            canvas2.save();
            canvas2.translate(hxVar.getLeft(), hxVar.getY() + 0.0f);
            canvas2.clipRect(0, 0, hxVar.getWidth(), hxVar.getHeight());
            float f9 = 255.0f;
            canvas2.saveLayerAlpha(0.0f, 0.0f, hxVar.getWidth(), hxVar.getHeight(), (int) (hxVar.getAlpha() * 255.0f), 31);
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
            while (i4 < hxVar.getChildCount()) {
                View childAt = hxVar.getChildAt(i4);
                if (childAt instanceof jz3) {
                    jz3 jz3Var = (jz3) childAt;
                    if (jz3Var.isPressed()) {
                        float f10 = jz3Var.e;
                        if (f10 != f8) {
                            jz3Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                            jz3Var.invalidate();
                        }
                    }
                    if (qz3Var.l1 == null || (hnVar = jz3Var.c) == null) {
                        f3 = f8;
                    } else {
                        f3 = f8;
                        wm wmVar = (wm) qz3Var.l1.get(hnVar.getDocumentId());
                        if (wmVar != null) {
                            int v02 = brb.v0(brb.G6, qz3Var.J0);
                            if (v02 == qz3Var.O1 && (porterDuffColorFilter = qz3Var.N1) != null) {
                                f4 = f9;
                            } else {
                                qz3Var.O1 = v02;
                                f4 = f9;
                                porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                                qz3Var.N1 = porterDuffColorFilter;
                            }
                            wmVar.setColorFilter(porterDuffColorFilter);
                            ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                            if (arrayList4 == null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList4 = (ArrayList) te4.l(1, arrayList);
                                } else {
                                    arrayList4 = new ArrayList();
                                }
                                sparseArray.put(childAt.getTop(), arrayList4);
                            }
                            arrayList4.add(jz3Var);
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
                hxVar.getClass();
                int S = RecyclerView.S(view2);
                SparseArray sparseArray2 = sparseArray;
                int i6 = 0;
                while (true) {
                    if (i6 < arrayList5.size()) {
                        if (((hz3) arrayList5.get(i6)).N == S) {
                            hz3Var = (hz3) arrayList5.get(i6);
                            arrayList5.remove(i6);
                            break;
                        }
                        i6++;
                    } else {
                        hz3Var = null;
                        break;
                    }
                }
                if (hz3Var == null) {
                    if (!arrayList2.isEmpty()) {
                        hz3Var = (hz3) te4.l(1, arrayList2);
                    } else {
                        hz3Var = new hz3(this);
                        hz3Var.l(7);
                    }
                    hz3Var.N = S;
                    hz3Var.e();
                }
                arrayList6.add(hz3Var);
                hz3Var.O = arrayList7;
                canvas2.save();
                canvas2.translate(0.0f, view2.getY() + view2.getPaddingTop());
                hz3 hz3Var2 = hz3Var;
                Canvas canvas3 = canvas2;
                hz3Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view2.getMeasuredHeight() - view2.getPaddingBottom(), 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i5++;
                sparseArray = sparseArray2;
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((hz3) arrayList5.get(i7));
                    ((hz3) arrayList5.get(i7)).O = null;
                    ((hz3) arrayList5.get(i7)).k();
                } else {
                    ((hz3) arrayList5.get(i7)).f();
                }
            }
            arrayList5.clear();
            canvas2.restore();
            canvas2.restore();
            if (hxVar.getAlpha() < f11) {
                int width = getWidth() / 2;
                int height = (getHeight() + ((int) L5)) / 2;
                int L6 = hm.L(16.0f);
                kj2Var.setAlpha((int) ((f11 - hxVar.getAlpha()) * f12));
                kj2Var.setBounds(width - L6, height - L6, width + L6, height + L6);
                kj2Var.draw(canvas2);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            qz3 qz3Var = this.E;
            if (y < qz3Var.E0() - hm.L(6.0f)) {
                qz3Var.dismiss();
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
            ((hz3) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((hz3) arrayList2.get(i)).f();
            i++;
        }
        arrayList.clear();
        hn.release(this, this.E.l1);
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }
}
