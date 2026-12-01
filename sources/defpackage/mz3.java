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
public final class mz3 extends FrameLayout {
    public final uz3 E;
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;
    public final lm s;
    public ImageReceiver w;
    public boolean x;
    public final lm y;

    public mz3(uz3 uz3Var, Context context) {
        super(context);
        this.E = uz3Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
        q53 q53Var = q53.h;
        this.s = new lm(this, 0L, 350L, q53Var);
        this.y = new lm(this, 0L, 320L, q53Var);
    }

    public final void a() {
        gm[] gmVarArr;
        uz3 uz3Var = this.E;
        gw gwVar = uz3Var.m1;
        if (gwVar == null) {
            gmVarArr = new gm[0];
        } else {
            gm[] gmVarArr2 = new gm[gwVar.getChildCount()];
            for (int i = 0; i < gwVar.getChildCount(); i++) {
                View childAt = gwVar.getChildAt(i);
                if (childAt instanceof nz3) {
                    gmVarArr2[i] = ((nz3) childAt).c;
                }
            }
            gmVarArr = gmVarArr2;
        }
        uz3Var.h1 = gm.update(3, this, gmVarArr, uz3Var.h1);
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
        lz3 lz3Var;
        float f3;
        float f4;
        gm gmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        uz3 uz3Var = this.E;
        fj2 fj2Var = uz3Var.v1;
        gw gwVar = uz3Var.m1;
        if (!this.d) {
            return;
        }
        int v0 = ctb.v0(ctb.h5, uz3Var.H0);
        Paint paint = this.a;
        paint.setColor(v0);
        ctb.m(paint);
        this.b.reset();
        float y0 = uz3Var.y0();
        if (y0 <= uz3Var.b.getPaddingTop()) {
            z = true;
        } else {
            z = false;
        }
        float d = this.s.d(z);
        float f5 = 0.0f;
        float S1 = gl.S1(y0, 0.0f, d);
        if (this.w != null) {
            float M = gl.M(140.0f);
            float M2 = gl.M(20.0f);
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
        float M3 = gl.M((1.0f - d) * 14.0f);
        RectF rectF = gl.P;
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
            uz3Var.E0(z2);
        }
        ctb.s0.setColor(ctb.v0(ctb.zj, uz3Var.H0));
        ctb.s0.setAlpha((int) (aze.a(S1 / gl.M(f), 0.0f, 1.0f) * ctb.s0.getAlpha()));
        int M4 = gl.M(36.0f);
        float M5 = S1 + gl.M(10.0f);
        rectF.set((getMeasuredWidth() - M4) / 2, M5, (getMeasuredWidth() + M4) / 2, gl.M(4.0f) + M5);
        canvas2.drawRoundRect(rectF, gl.M(f2), gl.M(f2), ctb.s0);
        View view = uz3Var.o1;
        if (!gwVar.canScrollVertically(1) && uz3Var.r1.getVisibility() != 0) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (gwVar != null) {
            canvas2.save();
            canvas2.translate(gwVar.getLeft(), gwVar.getY() + 0.0f);
            canvas2.clipRect(0, 0, gwVar.getWidth(), gwVar.getHeight());
            float f9 = 255.0f;
            canvas2.saveLayerAlpha(0.0f, 0.0f, gwVar.getWidth(), gwVar.getHeight(), (int) (gwVar.getAlpha() * 255.0f), 31);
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
            while (i4 < gwVar.getChildCount()) {
                View childAt = gwVar.getChildAt(i4);
                if (childAt instanceof nz3) {
                    nz3 nz3Var = (nz3) childAt;
                    if (nz3Var.isPressed()) {
                        float f10 = nz3Var.e;
                        if (f10 != f8) {
                            nz3Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                            nz3Var.invalidate();
                        }
                    }
                    if (uz3Var.h1 == null || (gmVar = nz3Var.c) == null) {
                        f3 = f8;
                    } else {
                        f3 = f8;
                        vl vlVar = (vl) uz3Var.h1.get(gmVar.getDocumentId());
                        if (vlVar != null) {
                            int v02 = ctb.v0(ctb.G6, uz3Var.H0);
                            if (v02 == uz3Var.K1 && (porterDuffColorFilter = uz3Var.J1) != null) {
                                f4 = f9;
                            } else {
                                uz3Var.K1 = v02;
                                f4 = f9;
                                porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                                uz3Var.J1 = porterDuffColorFilter;
                            }
                            vlVar.setColorFilter(porterDuffColorFilter);
                            ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                            if (arrayList4 == null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList4 = (ArrayList) of4.m(1, arrayList);
                                } else {
                                    arrayList4 = new ArrayList();
                                }
                                sparseArray.put(childAt.getTop(), arrayList4);
                            }
                            arrayList4.add(nz3Var);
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
                gwVar.getClass();
                int S = RecyclerView.S(view2);
                SparseArray sparseArray2 = sparseArray;
                int i6 = 0;
                while (true) {
                    if (i6 < arrayList5.size()) {
                        if (((lz3) arrayList5.get(i6)).N == S) {
                            lz3Var = (lz3) arrayList5.get(i6);
                            arrayList5.remove(i6);
                            break;
                        }
                        i6++;
                    } else {
                        lz3Var = null;
                        break;
                    }
                }
                if (lz3Var == null) {
                    if (!arrayList2.isEmpty()) {
                        lz3Var = (lz3) of4.m(1, arrayList2);
                    } else {
                        lz3Var = new lz3(this);
                        lz3Var.l(7);
                    }
                    lz3Var.N = S;
                    lz3Var.e();
                }
                arrayList6.add(lz3Var);
                lz3Var.O = arrayList7;
                canvas2.save();
                canvas2.translate(0.0f, view2.getY() + view2.getPaddingTop());
                lz3 lz3Var2 = lz3Var;
                Canvas canvas3 = canvas2;
                lz3Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view2.getMeasuredHeight() - view2.getPaddingBottom(), 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i5++;
                sparseArray = sparseArray2;
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((lz3) arrayList5.get(i7));
                    ((lz3) arrayList5.get(i7)).O = null;
                    ((lz3) arrayList5.get(i7)).k();
                } else {
                    ((lz3) arrayList5.get(i7)).f();
                }
            }
            arrayList5.clear();
            canvas2.restore();
            canvas2.restore();
            if (gwVar.getAlpha() < f11) {
                int width = getWidth() / 2;
                int height = (getHeight() + ((int) M5)) / 2;
                int M6 = gl.M(16.0f);
                fj2Var.setAlpha((int) ((f11 - gwVar.getAlpha()) * f12));
                fj2Var.setBounds(width - M6, height - M6, width + M6, height + M6);
                fj2Var.draw(canvas2);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            uz3 uz3Var = this.E;
            if (y < uz3Var.y0() - gl.M(6.0f)) {
                uz3Var.dismiss();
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
            ((lz3) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((lz3) arrayList2.get(i)).f();
            i++;
        }
        arrayList.clear();
        gm.release(this, this.E.h1);
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }
}
