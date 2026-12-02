package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public abstract class a6a extends mc9 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public boolean k3;
    public final LongSparseArray l3;
    public final y6a m3;

    public a6a(y6a y6aVar, Context context) {
        super(context, null);
        this.m3 = y6aVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.l3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(ol.M(4.0f));
        vub.l(this, 20, xtb.i6, this.o2);
    }

    public static void G1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((z5a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    @Override
    public final boolean L0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a6a.L0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        ImageReceiver imageReceiver;
        z5a z5aVar;
        int i;
        View view;
        int top;
        float interpolation;
        float f;
        float f2;
        Paint paint;
        ArrayList arrayList3;
        ImageReceiver imageReceiver2;
        boolean z2;
        float f3;
        boolean z3;
        float f4;
        Canvas canvas2 = canvas;
        if (getVisibility() == 0) {
            this.k3 = false;
            int saveCount = canvas2.getSaveCount();
            y6a y6aVar = this.m3;
            int i2 = y6aVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    lv2 lv2Var = this.n2;
                    if (lv2Var != null) {
                        lv2Var.accept(canvas2);
                    }
                    this.C1.draw(canvas2);
                    canvas2.restore();
                }
            }
            int i4 = 0;
            while (true) {
                sparseArray = this.f3;
                int size = sparseArray.size();
                arrayList = this.g3;
                if (i4 >= size) {
                    break;
                }
                ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i4);
                arrayList4.clear();
                arrayList.add(arrayList4);
                i4++;
            }
            sparseArray.clear();
            if (y6aVar.R1 > 0 && SystemClock.elapsedRealtime() - y6aVar.R1 < y6aVar.e() && y6aVar.O1 != null && y6aVar.P1 >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.l3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof h6a) {
                        h6a h6aVar = (h6a) childAt;
                        y6a y6aVar2 = h6aVar.W;
                        int i6 = y6aVar2.a0;
                        if (h6aVar.isPressed()) {
                            float f5 = h6aVar.O;
                            if (f5 != 1.0f && i6 != i3) {
                                h6aVar.O = Utilities.i(f5 + 0.16f, 1.0f, 0.0f);
                                h6aVar.invalidate();
                            }
                        }
                        int i7 = h6aVar.c;
                        if (y6aVar.y1) {
                            top = (int) childAt.getY();
                        } else {
                            top = childAt.getTop();
                        }
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                        canvas2.save();
                        canvas2.translate(h6aVar.getX(), h6aVar.getY());
                        if (h6aVar.x != null) {
                            q5b collectionParticles = y6aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, h6aVar.getWidth(), h6aVar.getHeight());
                            if (!z5) {
                                collectionParticles.d();
                                z2 = true;
                            } else {
                                z2 = z5;
                            }
                            canvas2.save();
                            if (i7 % 6 == 2) {
                                f3 = -1.0f;
                                f4 = -1.0f;
                                z3 = z2;
                            } else {
                                f3 = 1.0f;
                                z3 = z2;
                                f4 = 1.0f;
                            }
                            view = childAt;
                            canvas2.scale(f4, f3, h6aVar.getWidth() / 2.0f, h6aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, h6aVar.getWidth() / 2.0f, h6aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, h6aVar.x.intValue());
                            canvas2.restore();
                            z4 = z3;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = h6aVar.M;
                        if ((z6 || h6aVar.N || h6aVar.T > 0.0f) && !h6aVar.b) {
                            if (z6 || h6aVar.N) {
                                float f6 = h6aVar.S;
                                if (f6 < 1.0f) {
                                    h6aVar.S = ((1000.0f / ol.r) / 240.0f) + f6;
                                    invalidate();
                                }
                            }
                            if (!h6aVar.M && !h6aVar.N) {
                                float f7 = h6aVar.S;
                                if (f7 > 0.0f) {
                                    h6aVar.S = f7 - ((1000.0f / ol.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            if (h6aVar.M) {
                                interpolation = j63.h.getInterpolation(h6aVar.S);
                            } else {
                                interpolation = 1.0f - j63.h.getInterpolation(1.0f - h6aVar.S);
                            }
                            h6aVar.T = Utilities.i(interpolation, 1.0f, 0.0f);
                            if (i6 == 6) {
                                f = 1.5f;
                            } else {
                                f = 1.0f;
                            }
                            int M = ol.M(f);
                            if (i6 == 6) {
                                f2 = 6.0f;
                            } else {
                                f2 = 4.0f;
                            }
                            int M2 = ol.M(f2);
                            RectF rectF = ol.P;
                            rectF.set(0.0f, 0.0f, h6aVar.getMeasuredWidth(), h6aVar.getMeasuredHeight());
                            float f8 = M;
                            rectF.inset(f8, f8);
                            if (!h6aVar.a) {
                                Drawable drawable = h6aVar.F;
                                if (!(drawable instanceof dm) || !((dm) drawable).c()) {
                                    paint = y6aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (h6aVar.getAlpha() * alpha * h6aVar.T));
                                    float f9 = M2;
                                    canvas2.drawRoundRect(rectF, f9, f9, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = y6aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (h6aVar.getAlpha() * alpha2 * h6aVar.T));
                            float f92 = M2;
                            canvas2.drawRoundRect(rectF, f92, f92, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (h6aVar.getBackground() != null) {
                            h6aVar.getBackground().setBounds((int) h6aVar.getX(), (int) h6aVar.getY(), h6aVar.getWidth() + ((int) h6aVar.getX()), h6aVar.getHeight() + ((int) h6aVar.getY()));
                            h6aVar.getBackground().setAlpha((int) (h6aVar.getAlpha() * 255.0f));
                            h6aVar.getBackground().draw(canvas2);
                            h6aVar.getBackground().setAlpha(255);
                        }
                        if (arrayList5 == null) {
                            if (!arrayList.isEmpty()) {
                                arrayList3 = (ArrayList) jg4.l(1, arrayList);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            sparseArray.put(top, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(h6aVar);
                        g6a g6aVar = h6aVar.K;
                        if (g6aVar != null && g6aVar.getVisibility() == 0 && h6aVar.K.getImageReceiver() == null && (imageReceiver2 = h6aVar.r) != null) {
                            h6aVar.K.setImageReceiver(imageReceiver2);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z && view != null && RecyclerView.S(view) == y6aVar.P1 - 1) {
                        float interpolation2 = j63.g.getInterpolation(zze.a(((float) (SystemClock.elapsedRealtime() - y6aVar.R1)) / 200.0f, 0.0f, 1.0f));
                        if (interpolation2 < 1.0f) {
                            float f10 = 1.0f - interpolation2;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f10 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f11 = (f10 * 0.5f) + 0.5f;
                            canvas2.scale(f11, f11, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            y6aVar.O1.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                    i5 = i + 1;
                    z4 = z7;
                    i3 = 14;
                }
            }
            ArrayList arrayList6 = this.j3;
            arrayList6.clear();
            ArrayList arrayList7 = this.i3;
            arrayList6.addAll(arrayList7);
            arrayList7.clear();
            long currentTimeMillis = System.currentTimeMillis();
            int i8 = 0;
            while (true) {
                int size2 = sparseArray.size();
                arrayList2 = this.h3;
                if (i8 >= size2) {
                    break;
                }
                ArrayList arrayList8 = (ArrayList) sparseArray.valueAt(i8);
                h6a h6aVar2 = (h6a) arrayList8.get(0);
                int S = RecyclerView.S(h6aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 < arrayList6.size()) {
                        if (((z5a) arrayList6.get(i9)).N == S) {
                            z5aVar = (z5a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    } else {
                        z5aVar = null;
                        break;
                    }
                }
                if (z5aVar == null) {
                    if (!arrayList2.isEmpty()) {
                        z5aVar = (z5a) jg4.l(1, arrayList2);
                    } else {
                        z5aVar = new z5a(this);
                        z5aVar.l(7);
                    }
                    z5aVar.N = S;
                    z5aVar.e();
                }
                arrayList7.add(z5aVar);
                z5aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(h6aVar2.getLeft(), h6aVar2.getY());
                z5aVar.O = h6aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (h6aVar2.getLeft() << 1);
                int measuredHeight = h6aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    z5aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((z5a) arrayList6.get(i10));
                    ((z5a) arrayList6.get(i10)).P = null;
                    ((z5a) arrayList6.get(i10)).k();
                } else {
                    ((z5a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof h6a) {
                    h6a h6aVar3 = (h6a) childAt2;
                    g6a g6aVar2 = h6aVar3.K;
                    if (g6aVar2 != null && g6aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((h6aVar3.getX() + h6aVar3.getMeasuredWidth()) - h6aVar3.K.getMeasuredWidth()), (int) ((h6aVar3.getY() + h6aVar3.getMeasuredHeight()) - h6aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = h6aVar3.F;
                        if (drawable2 instanceof dm) {
                            imageReceiver = ((dm) drawable2).k;
                        } else {
                            imageReceiver = h6aVar3.h;
                        }
                        g6a g6aVar3 = h6aVar3.K;
                        if (!g6aVar3.h) {
                            g6aVar3.setImageReceiver(imageReceiver);
                        }
                        h6aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (h6aVar3.L != null) {
                        canvas2.save();
                        int M3 = ol.M(17.0f);
                        float f12 = M3;
                        canvas2.translate((int) ((h6aVar3.getX() + h6aVar3.getMeasuredWidth()) - f12), (int) ((h6aVar3.getY() + h6aVar3.getMeasuredHeight()) - f12));
                        h6aVar3.L.setBounds(0, 0, M3, M3);
                        h6aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != y6aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = mm5.c;
            if (runnable != null) {
                runnable.run();
                mm5.c = null;
            }
        }
    }

    @Override
    public final void invalidate() {
        if (mm5.b(this) || this.k3) {
            return;
        }
        this.k3 = true;
        super.invalidate();
    }

    @Override
    public final void m1() {
        if (mm5.b(this)) {
            return;
        }
        super.m1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y6a y6aVar = this.m3;
        if (this == y6aVar.i0) {
            y6aVar.W0.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        y6a y6aVar = this.m3;
        if (this == y6aVar.i0) {
            y6aVar.W0.K();
        }
        G1(this.h3);
        G1(this.i3);
        G1(this.j3);
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (mm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
