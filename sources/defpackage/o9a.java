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
public abstract class o9a extends eg9 {
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final naa n3;

    public o9a(naa naaVar, Context context) {
        super(context, null);
        this.n3 = naaVar;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(bm.M(4.0f));
        gzb.l(this, 20, eyb.c6, this.o2);
    }

    public static void G1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((n9a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    @Override
    public final boolean N0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o9a.N0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        ImageReceiver imageReceiver;
        n9a n9aVar;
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
            this.l3 = false;
            int saveCount = canvas2.getSaveCount();
            naa naaVar = this.n3;
            int i2 = naaVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    fw2 fw2Var = this.n2;
                    if (fw2Var != null) {
                        fw2Var.accept(canvas2);
                    }
                    this.C1.draw(canvas2);
                    canvas2.restore();
                }
            }
            int i4 = 0;
            while (true) {
                sparseArray = this.g3;
                int size = sparseArray.size();
                arrayList = this.h3;
                if (i4 >= size) {
                    break;
                }
                ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i4);
                arrayList4.clear();
                arrayList.add(arrayList4);
                i4++;
            }
            sparseArray.clear();
            if (naaVar.R1 > 0 && SystemClock.elapsedRealtime() - naaVar.R1 < naaVar.e() && naaVar.O1 != null && naaVar.P1 >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.m3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof v9a) {
                        v9a v9aVar = (v9a) childAt;
                        naa naaVar2 = v9aVar.W;
                        int i6 = naaVar2.a0;
                        if (v9aVar.isPressed()) {
                            float f5 = v9aVar.O;
                            if (f5 != 1.0f && i6 != i3) {
                                v9aVar.O = Utilities.i(f5 + 0.16f, 1.0f, 0.0f);
                                v9aVar.invalidate();
                            }
                        }
                        int i7 = v9aVar.c;
                        if (naaVar.y1) {
                            top = (int) childAt.getY();
                        } else {
                            top = childAt.getTop();
                        }
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                        canvas2.save();
                        canvas2.translate(v9aVar.getX(), v9aVar.getY());
                        if (v9aVar.x != null) {
                            v9b collectionParticles = naaVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, v9aVar.getWidth(), v9aVar.getHeight());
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
                            canvas2.scale(f4, f3, v9aVar.getWidth() / 2.0f, v9aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, v9aVar.getWidth() / 2.0f, v9aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, v9aVar.x.intValue());
                            canvas2.restore();
                            z4 = z3;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = v9aVar.M;
                        if ((z6 || v9aVar.N || v9aVar.T > 0.0f) && !v9aVar.b) {
                            if (z6 || v9aVar.N) {
                                float f6 = v9aVar.S;
                                if (f6 < 1.0f) {
                                    v9aVar.S = ((1000.0f / bm.r) / 240.0f) + f6;
                                    invalidate();
                                }
                            }
                            if (!v9aVar.M && !v9aVar.N) {
                                float f7 = v9aVar.S;
                                if (f7 > 0.0f) {
                                    v9aVar.S = f7 - ((1000.0f / bm.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            if (v9aVar.M) {
                                interpolation = f73.h.getInterpolation(v9aVar.S);
                            } else {
                                interpolation = 1.0f - f73.h.getInterpolation(1.0f - v9aVar.S);
                            }
                            v9aVar.T = Utilities.i(interpolation, 1.0f, 0.0f);
                            if (i6 == 6) {
                                f = 1.5f;
                            } else {
                                f = 1.0f;
                            }
                            int M = bm.M(f);
                            if (i6 == 6) {
                                f2 = 6.0f;
                            } else {
                                f2 = 4.0f;
                            }
                            int M2 = bm.M(f2);
                            RectF rectF = bm.P;
                            rectF.set(0.0f, 0.0f, v9aVar.getMeasuredWidth(), v9aVar.getMeasuredHeight());
                            float f8 = M;
                            rectF.inset(f8, f8);
                            if (!v9aVar.a) {
                                Drawable drawable = v9aVar.F;
                                if (!(drawable instanceof qm) || !((qm) drawable).c()) {
                                    paint = naaVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (v9aVar.getAlpha() * alpha * v9aVar.T));
                                    float f9 = M2;
                                    canvas2.drawRoundRect(rectF, f9, f9, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = naaVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (v9aVar.getAlpha() * alpha2 * v9aVar.T));
                            float f92 = M2;
                            canvas2.drawRoundRect(rectF, f92, f92, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (v9aVar.getBackground() != null) {
                            v9aVar.getBackground().setBounds((int) v9aVar.getX(), (int) v9aVar.getY(), v9aVar.getWidth() + ((int) v9aVar.getX()), v9aVar.getHeight() + ((int) v9aVar.getY()));
                            v9aVar.getBackground().setAlpha((int) (v9aVar.getAlpha() * 255.0f));
                            v9aVar.getBackground().draw(canvas2);
                            v9aVar.getBackground().setAlpha(255);
                        }
                        if (arrayList5 == null) {
                            if (!arrayList.isEmpty()) {
                                arrayList3 = (ArrayList) jo4.l(1, arrayList);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            sparseArray.put(top, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(v9aVar);
                        u9a u9aVar = v9aVar.K;
                        if (u9aVar != null && u9aVar.getVisibility() == 0 && v9aVar.K.getImageReceiver() == null && (imageReceiver2 = v9aVar.r) != null) {
                            v9aVar.K.setImageReceiver(imageReceiver2);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z && view != null && RecyclerView.T(view) == naaVar.P1 - 1) {
                        float interpolation2 = f73.g.getInterpolation(o4f.a(((float) (SystemClock.elapsedRealtime() - naaVar.R1)) / 200.0f, 0.0f, 1.0f));
                        if (interpolation2 < 1.0f) {
                            float f10 = 1.0f - interpolation2;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f10 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f11 = (f10 * 0.5f) + 0.5f;
                            canvas2.scale(f11, f11, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            naaVar.O1.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                    i5 = i + 1;
                    z4 = z7;
                    i3 = 14;
                }
            }
            ArrayList arrayList6 = this.k3;
            arrayList6.clear();
            ArrayList arrayList7 = this.j3;
            arrayList6.addAll(arrayList7);
            arrayList7.clear();
            long currentTimeMillis = System.currentTimeMillis();
            int i8 = 0;
            while (true) {
                int size2 = sparseArray.size();
                arrayList2 = this.i3;
                if (i8 >= size2) {
                    break;
                }
                ArrayList arrayList8 = (ArrayList) sparseArray.valueAt(i8);
                v9a v9aVar2 = (v9a) arrayList8.get(0);
                int T = RecyclerView.T(v9aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 < arrayList6.size()) {
                        if (((n9a) arrayList6.get(i9)).N == T) {
                            n9aVar = (n9a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    } else {
                        n9aVar = null;
                        break;
                    }
                }
                if (n9aVar == null) {
                    if (!arrayList2.isEmpty()) {
                        n9aVar = (n9a) jo4.l(1, arrayList2);
                    } else {
                        n9aVar = new n9a(this);
                        n9aVar.l(7);
                    }
                    n9aVar.N = T;
                    n9aVar.e();
                }
                arrayList7.add(n9aVar);
                n9aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(v9aVar2.getLeft(), v9aVar2.getY());
                n9aVar.O = v9aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (v9aVar2.getLeft() << 1);
                int measuredHeight = v9aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    n9aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((n9a) arrayList6.get(i10));
                    ((n9a) arrayList6.get(i10)).P = null;
                    ((n9a) arrayList6.get(i10)).k();
                } else {
                    ((n9a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof v9a) {
                    v9a v9aVar3 = (v9a) childAt2;
                    u9a u9aVar2 = v9aVar3.K;
                    if (u9aVar2 != null && u9aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((v9aVar3.getX() + v9aVar3.getMeasuredWidth()) - v9aVar3.K.getMeasuredWidth()), (int) ((v9aVar3.getY() + v9aVar3.getMeasuredHeight()) - v9aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = v9aVar3.F;
                        if (drawable2 instanceof qm) {
                            imageReceiver = ((qm) drawable2).k;
                        } else {
                            imageReceiver = v9aVar3.h;
                        }
                        u9a u9aVar3 = v9aVar3.K;
                        if (!u9aVar3.h) {
                            u9aVar3.setImageReceiver(imageReceiver);
                        }
                        v9aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (v9aVar3.L != null) {
                        canvas2.save();
                        int M3 = bm.M(17.0f);
                        float f12 = M3;
                        canvas2.translate((int) ((v9aVar3.getX() + v9aVar3.getMeasuredWidth()) - f12), (int) ((v9aVar3.getY() + v9aVar3.getMeasuredHeight()) - f12));
                        v9aVar3.L.setBounds(0, 0, M3, M3);
                        v9aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != naaVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = bp5.c;
            if (runnable != null) {
                runnable.run();
                bp5.c = null;
            }
        }
    }

    @Override
    public final void invalidate() {
        if (bp5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override
    public final void m1() {
        if (bp5.b(this)) {
            return;
        }
        super.m1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        naa naaVar = this.n3;
        if (this == naaVar.i0) {
            naaVar.W0.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        naa naaVar = this.n3;
        if (this == naaVar.i0) {
            naaVar.W0.K();
        }
        G1(this.i3);
        G1(this.j3);
        G1(this.k3);
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (bp5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
