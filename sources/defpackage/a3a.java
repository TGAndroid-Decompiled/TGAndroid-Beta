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
public abstract class a3a extends l99 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public boolean k3;
    public final LongSparseArray l3;
    public final y3a m3;

    public a3a(y3a y3aVar, Context context) {
        super(context, null);
        this.m3 = y3aVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.l3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(gl.M(4.0f));
        nrb.l(this, 20, pqb.i6, this.o2);
    }

    public static void C1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((z2a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    @Override
    public final boolean K0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a3a.K0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        ImageReceiver imageReceiver;
        z2a z2aVar;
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
            y3a y3aVar = this.m3;
            int i2 = y3aVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    yt2 yt2Var = this.n2;
                    if (yt2Var != null) {
                        yt2Var.accept(canvas2);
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
            if (y3aVar.R1 > 0 && SystemClock.elapsedRealtime() - y3aVar.R1 < y3aVar.e() && y3aVar.O1 != null && y3aVar.P1 >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.l3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof h3a) {
                        h3a h3aVar = (h3a) childAt;
                        y3a y3aVar2 = h3aVar.W;
                        int i6 = y3aVar2.a0;
                        if (h3aVar.isPressed()) {
                            float f5 = h3aVar.O;
                            if (f5 != 1.0f && i6 != i3) {
                                h3aVar.O = Utilities.i(f5 + 0.16f, 1.0f, 0.0f);
                                h3aVar.invalidate();
                            }
                        }
                        int i7 = h3aVar.c;
                        if (y3aVar.y1) {
                            top = (int) childAt.getY();
                        } else {
                            top = childAt.getTop();
                        }
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                        canvas2.save();
                        canvas2.translate(h3aVar.getX(), h3aVar.getY());
                        if (h3aVar.x != null) {
                            m2b collectionParticles = y3aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, h3aVar.getWidth(), h3aVar.getHeight());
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
                            canvas2.scale(f4, f3, h3aVar.getWidth() / 2.0f, h3aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, h3aVar.getWidth() / 2.0f, h3aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, h3aVar.x.intValue());
                            canvas2.restore();
                            z4 = z3;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = h3aVar.M;
                        if ((z6 || h3aVar.N || h3aVar.T > 0.0f) && !h3aVar.b) {
                            if (z6 || h3aVar.N) {
                                float f6 = h3aVar.S;
                                if (f6 < 1.0f) {
                                    h3aVar.S = ((1000.0f / gl.r) / 240.0f) + f6;
                                    invalidate();
                                }
                            }
                            if (!h3aVar.M && !h3aVar.N) {
                                float f7 = h3aVar.S;
                                if (f7 > 0.0f) {
                                    h3aVar.S = f7 - ((1000.0f / gl.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            if (h3aVar.M) {
                                interpolation = t43.h.getInterpolation(h3aVar.S);
                            } else {
                                interpolation = 1.0f - t43.h.getInterpolation(1.0f - h3aVar.S);
                            }
                            h3aVar.T = Utilities.i(interpolation, 1.0f, 0.0f);
                            if (i6 == 6) {
                                f = 1.5f;
                            } else {
                                f = 1.0f;
                            }
                            int M = gl.M(f);
                            if (i6 == 6) {
                                f2 = 6.0f;
                            } else {
                                f2 = 4.0f;
                            }
                            int M2 = gl.M(f2);
                            RectF rectF = gl.P;
                            rectF.set(0.0f, 0.0f, h3aVar.getMeasuredWidth(), h3aVar.getMeasuredHeight());
                            float f8 = M;
                            rectF.inset(f8, f8);
                            if (!h3aVar.a) {
                                Drawable drawable = h3aVar.F;
                                if (!(drawable instanceof vl) || !((vl) drawable).c()) {
                                    paint = y3aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (h3aVar.getAlpha() * alpha * h3aVar.T));
                                    float f9 = M2;
                                    canvas2.drawRoundRect(rectF, f9, f9, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = y3aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (h3aVar.getAlpha() * alpha2 * h3aVar.T));
                            float f92 = M2;
                            canvas2.drawRoundRect(rectF, f92, f92, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (h3aVar.getBackground() != null) {
                            h3aVar.getBackground().setBounds((int) h3aVar.getX(), (int) h3aVar.getY(), h3aVar.getWidth() + ((int) h3aVar.getX()), h3aVar.getHeight() + ((int) h3aVar.getY()));
                            h3aVar.getBackground().setAlpha((int) (h3aVar.getAlpha() * 255.0f));
                            h3aVar.getBackground().draw(canvas2);
                            h3aVar.getBackground().setAlpha(255);
                        }
                        if (arrayList5 == null) {
                            if (!arrayList.isEmpty()) {
                                arrayList3 = (ArrayList) me4.l(1, arrayList);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            sparseArray.put(top, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(h3aVar);
                        g3a g3aVar = h3aVar.K;
                        if (g3aVar != null && g3aVar.getVisibility() == 0 && h3aVar.K.getImageReceiver() == null && (imageReceiver2 = h3aVar.r) != null) {
                            h3aVar.K.setImageReceiver(imageReceiver2);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z && view != null && RecyclerView.S(view) == y3aVar.P1 - 1) {
                        float interpolation2 = t43.g.getInterpolation(bwe.a(((float) (SystemClock.elapsedRealtime() - y3aVar.R1)) / 200.0f, 0.0f, 1.0f));
                        if (interpolation2 < 1.0f) {
                            float f10 = 1.0f - interpolation2;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f10 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f11 = (f10 * 0.5f) + 0.5f;
                            canvas2.scale(f11, f11, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            y3aVar.O1.draw(canvas2);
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
                h3a h3aVar2 = (h3a) arrayList8.get(0);
                int S = RecyclerView.S(h3aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 < arrayList6.size()) {
                        if (((z2a) arrayList6.get(i9)).N == S) {
                            z2aVar = (z2a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    } else {
                        z2aVar = null;
                        break;
                    }
                }
                if (z2aVar == null) {
                    if (!arrayList2.isEmpty()) {
                        z2aVar = (z2a) me4.l(1, arrayList2);
                    } else {
                        z2aVar = new z2a(this);
                        z2aVar.l(7);
                    }
                    z2aVar.N = S;
                    z2aVar.e();
                }
                arrayList7.add(z2aVar);
                z2aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(h3aVar2.getLeft(), h3aVar2.getY());
                z2aVar.O = h3aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (h3aVar2.getLeft() << 1);
                int measuredHeight = h3aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    z2aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((z2a) arrayList6.get(i10));
                    ((z2a) arrayList6.get(i10)).P = null;
                    ((z2a) arrayList6.get(i10)).k();
                } else {
                    ((z2a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof h3a) {
                    h3a h3aVar3 = (h3a) childAt2;
                    g3a g3aVar2 = h3aVar3.K;
                    if (g3aVar2 != null && g3aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((h3aVar3.getX() + h3aVar3.getMeasuredWidth()) - h3aVar3.K.getMeasuredWidth()), (int) ((h3aVar3.getY() + h3aVar3.getMeasuredHeight()) - h3aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = h3aVar3.F;
                        if (drawable2 instanceof vl) {
                            imageReceiver = ((vl) drawable2).k;
                        } else {
                            imageReceiver = h3aVar3.h;
                        }
                        g3a g3aVar3 = h3aVar3.K;
                        if (!g3aVar3.h) {
                            g3aVar3.setImageReceiver(imageReceiver);
                        }
                        h3aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (h3aVar3.L != null) {
                        canvas2.save();
                        int M3 = gl.M(17.0f);
                        float f12 = M3;
                        canvas2.translate((int) ((h3aVar3.getX() + h3aVar3.getMeasuredWidth()) - f12), (int) ((h3aVar3.getY() + h3aVar3.getMeasuredHeight()) - f12));
                        h3aVar3.L.setBounds(0, 0, M3, M3);
                        h3aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != y3aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = qj5.c;
            if (runnable != null) {
                runnable.run();
                qj5.c = null;
            }
        }
    }

    @Override
    public final void invalidate() {
        if (qj5.b(this) || this.k3) {
            return;
        }
        this.k3 = true;
        super.invalidate();
    }

    @Override
    public final void k1() {
        if (qj5.b(this)) {
            return;
        }
        super.k1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y3a y3aVar = this.m3;
        if (this == y3aVar.i0) {
            y3aVar.W0.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        y3a y3aVar = this.m3;
        if (this == y3aVar.i0) {
            y3aVar.W0.K();
        }
        C1(this.h3);
        C1(this.i3);
        C1(this.j3);
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (qj5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
