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
public final class d14 extends FrameLayout {
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final a57 h;
    public final gn n;
    public ImageReceiver r;
    public boolean s;
    public final gn w;
    public final l14 x;

    public d14(l14 l14Var, Context context) {
        super(context);
        this.x = l14Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new a57(this, (byte) 24);
        a73 a73Var = a73.h;
        this.n = new gn(this, 0L, 350L, a73Var);
        this.w = new gn(this, 0L, 320L, a73Var);
    }

    public final void a() {
        bn[] bnVarArr;
        l14 l14Var = this.x;
        ex exVar = l14Var.m1;
        if (exVar == null) {
            bnVarArr = new bn[0];
        } else {
            bn[] bnVarArr2 = new bn[exVar.getChildCount()];
            for (int i = 0; i < exVar.getChildCount(); i++) {
                View childAt = exVar.getChildAt(i);
                if (childAt instanceof e14) {
                    bnVarArr2[i] = ((e14) childAt).a;
                }
            }
            bnVarArr = bnVarArr2;
        }
        l14Var.h1 = bn.update(3, this, bnVarArr, l14Var.h1);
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
        a57 a57Var;
        nk2 nk2Var;
        SparseArray sparseArray2;
        long j;
        hm hmVar;
        long j2;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        float f4;
        float f5;
        bn bnVar;
        PorterDuffColorFilter porterDuffColorFilter2;
        d14 d14Var = this;
        l14 l14Var = d14Var.x;
        nk2 nk2Var2 = l14Var.v1;
        ex exVar = l14Var.m1;
        if (!d14Var.d) {
            return;
        }
        int u0 = p0c.u0(p0c.b5, l14Var.H0);
        Paint paint = d14Var.a;
        paint.setColor(u0);
        p0c.m(paint);
        d14Var.b.reset();
        float z0 = l14Var.z0();
        if (z0 <= l14Var.b.getPaddingTop()) {
            z = true;
        } else {
            z = false;
        }
        float e = d14Var.n.e(z);
        float f6 = 0.0f;
        float V1 = bm.V1(z0, 0.0f, e);
        if (d14Var.r != null) {
            float M = bm.M(140.0f);
            float M2 = bm.M(20.0f);
            if (V1 < M + M2) {
                d14Var.s = false;
            }
            f = 20.0f;
            f2 = 2.0f;
            d14Var.r.setAlpha(d14Var.w.e(d14Var.s));
            int i2 = (d14Var.r.getAlpha() > 0.0f ? 1 : (d14Var.r.getAlpha() == 0.0f ? 0 : -1));
            ImageReceiver imageReceiver = d14Var.r;
            if (i2 > 0) {
                float alpha = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                float f7 = alpha / 2.0f;
                d14Var.r.g0((d14Var.getWidth() / 2.0f) - f7, ((V1 - M2) - (M / 2.0f)) - f7, alpha, alpha);
                d14Var.r.g(canvas);
            } else {
                imageReceiver.J();
                d14Var.r = null;
            }
        } else {
            f = 20.0f;
            f2 = 2.0f;
        }
        float f8 = 1.0f;
        float M3 = bm.M((1.0f - e) * 14.0f);
        RectF rectF = bm.P;
        rectF.set(d14Var.getPaddingLeft(), V1, d14Var.getWidth() - d14Var.getPaddingRight(), d14Var.getBottom() + M3);
        d14Var.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
        canvas.drawPath(d14Var.b, paint);
        if (e > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = d14Var.c;
        if (bool == null || z2 != bool.booleanValue()) {
            d14Var.c = Boolean.valueOf(z2);
            l14Var.F0(z2);
        }
        p0c.q0.setColor(p0c.u0(p0c.rj, l14Var.H0));
        p0c.q0.setAlpha((int) (u7f.a(V1 / bm.M(f), 0.0f, 1.0f) * p0c.q0.getAlpha()));
        int M4 = bm.M(36.0f);
        float M5 = V1 + bm.M(10.0f);
        rectF.set((d14Var.getMeasuredWidth() - M4) / 2, M5, (d14Var.getMeasuredWidth() + M4) / 2, bm.M(4.0f) + M5);
        canvas.drawRoundRect(rectF, bm.M(f2), bm.M(f2), p0c.q0);
        View view = l14Var.o1;
        if (!exVar.canScrollVertically(1) && l14Var.r1.getVisibility() != 0) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (exVar != null) {
            canvas.save();
            canvas.translate(exVar.getLeft(), exVar.getY() + 0.0f);
            canvas.clipRect(0, 0, exVar.getWidth(), exVar.getHeight());
            float f9 = 255.0f;
            canvas.saveLayerAlpha(0.0f, 0.0f, exVar.getWidth(), exVar.getHeight(), (int) (exVar.getAlpha() * 255.0f), 31);
            int i3 = 0;
            while (true) {
                sparseArray = d14Var.e;
                int size = sparseArray.size();
                arrayList = d14Var.f;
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
            while (i4 < exVar.getChildCount()) {
                View childAt = exVar.getChildAt(i4);
                if (childAt instanceof e14) {
                    e14 e14Var = (e14) childAt;
                    if (e14Var.isPressed()) {
                        float f10 = e14Var.c;
                        if (f10 != f8) {
                            e14Var.c = Utilities.i(f10 + 0.16f, f8, f6);
                            e14Var.invalidate();
                        }
                    }
                    if (l14Var.h1 == null || (bnVar = e14Var.a) == null) {
                        f4 = f8;
                    } else {
                        f4 = f8;
                        qm qmVar = (qm) l14Var.h1.get(bnVar.getDocumentId());
                        if (qmVar != null) {
                            int u02 = p0c.u0(p0c.A6, l14Var.H0);
                            if (u02 == l14Var.K1 && (porterDuffColorFilter2 = l14Var.J1) != null) {
                                f5 = f9;
                            } else {
                                l14Var.K1 = u02;
                                f5 = f9;
                                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                l14Var.J1 = porterDuffColorFilter2;
                            }
                            qmVar.setColorFilter(porterDuffColorFilter2);
                            ArrayList arrayList3 = (ArrayList) sparseArray.get(childAt.getTop());
                            if (arrayList3 == null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList3 = (ArrayList) ho4.l(1, arrayList);
                                } else {
                                    arrayList3 = new ArrayList();
                                }
                                sparseArray.put(childAt.getTop(), arrayList3);
                            }
                            arrayList3.add(e14Var);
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
                a57Var = d14Var.h;
                if (i5 >= size2) {
                    break;
                }
                ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i5);
                View view2 = (View) arrayList4.get(0);
                a57Var.b = arrayList4;
                canvas.save();
                canvas.translate(0.0f, view2.getY() + view2.getPaddingTop());
                l14 l14Var2 = ((d14) a57Var.c).x;
                if (((ArrayList) a57Var.b) != null) {
                    int i6 = 0;
                    while (i6 < ((ArrayList) a57Var.b).size()) {
                        e14 e14Var2 = (e14) ((ArrayList) a57Var.b).get(i6);
                        bn bnVar2 = e14Var2.a;
                        if (bnVar2 == null) {
                            sparseArray2 = sparseArray;
                            j = currentTimeMillis;
                            nk2Var = nk2Var2;
                        } else {
                            nk2Var = nk2Var2;
                            qm qmVar2 = (qm) l14Var2.h1.get(bnVar2.getDocumentId());
                            if (qmVar2 != null && (hmVar = qmVar2.k) != null) {
                                if (qmVar2.g == 8) {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                    j2 = 0;
                                } else {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                    j2 = j;
                                }
                                if (hmVar.x() != null) {
                                    qmVar2.k.x().R(j2);
                                }
                                if (qmVar2.k.l() != null) {
                                    qmVar2.k.l().D(j2);
                                }
                                int u03 = p0c.u0(p0c.A6, l14Var2.H0);
                                if (u03 != l14Var2.K1 || (porterDuffColorFilter = l14Var2.J1) == null) {
                                    l14Var2.K1 = u03;
                                    porterDuffColorFilter = new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN);
                                    l14Var2.J1 = porterDuffColorFilter;
                                }
                                qmVar2.setColorFilter(porterDuffColorFilter);
                                qmVar2.setAlpha((int) (e14Var2.getAlpha() * f12));
                                float width = ((e14Var2.getWidth() - e14Var2.getPaddingLeft()) - e14Var2.getPaddingRight()) / f2;
                                float height = ((e14Var2.getHeight() - e14Var2.getPaddingTop()) - e14Var2.getPaddingBottom()) / f2;
                                float right = (e14Var2.getRight() + e14Var2.getLeft()) / f2;
                                float paddingTop = e14Var2.getPaddingTop() + height;
                                float f13 = e14Var2.c;
                                if (f13 != 0.0f) {
                                    f3 = (((f11 - f13) * 0.2f) + 0.8f) * f11;
                                } else {
                                    f3 = f11;
                                }
                                qmVar2.setBounds((int) (right - ((e14Var2.getScaleX() * width) * f3)), (int) (paddingTop - ((e14Var2.getScaleY() * height) * f3)), (int) ((e14Var2.getScaleX() * width * f3) + right), (int) ((e14Var2.getScaleY() * height * f3) + paddingTop));
                                qmVar2.draw(canvas);
                            } else {
                                sparseArray2 = sparseArray;
                                j = currentTimeMillis;
                            }
                        }
                        i6++;
                        sparseArray = sparseArray2;
                        nk2Var2 = nk2Var;
                        currentTimeMillis = j;
                    }
                }
                canvas.restore();
                i5++;
                d14Var = this;
                sparseArray = sparseArray;
                nk2Var2 = nk2Var2;
                currentTimeMillis = currentTimeMillis;
            }
            nk2 nk2Var3 = nk2Var2;
            a57Var.b = null;
            canvas.restore();
            canvas.restore();
            if (exVar.getAlpha() < f11) {
                int width2 = getWidth() / 2;
                int height2 = (getHeight() + ((int) M5)) / 2;
                int M6 = bm.M(16.0f);
                nk2Var3.setAlpha((int) ((f11 - exVar.getAlpha()) * f12));
                nk2Var3.setBounds(width2 - M6, height2 - M6, width2 + M6, height2 + M6);
                nk2Var3.draw(canvas);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            l14 l14Var = this.x;
            if (y < l14Var.z0() - bm.M(6.0f)) {
                l14Var.dismiss();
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
        bn.release(this, this.x.h1);
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }
}
