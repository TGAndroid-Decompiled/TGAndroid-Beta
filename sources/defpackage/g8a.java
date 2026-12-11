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
public abstract class g8a extends ye9 {
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final e9a n3;

    public g8a(e9a e9aVar, Context context) {
        super(context, null);
        this.n3 = e9aVar;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(am.M(4.0f));
        hxb.l(this, 20, jwb.i6, this.o2);
    }

    public static void G1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((f8a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    @Override
    public final boolean M0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8a.M0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        ImageReceiver imageReceiver;
        f8a f8aVar;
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
            e9a e9aVar = this.n3;
            int i2 = e9aVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    tv2 tv2Var = this.n2;
                    if (tv2Var != null) {
                        tv2Var.accept(canvas2);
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
            if (e9aVar.R1 > 0 && SystemClock.elapsedRealtime() - e9aVar.R1 < e9aVar.e() && e9aVar.O1 != null && e9aVar.P1 >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.m3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof n8a) {
                        n8a n8aVar = (n8a) childAt;
                        e9a e9aVar2 = n8aVar.W;
                        int i6 = e9aVar2.a0;
                        if (n8aVar.isPressed()) {
                            float f5 = n8aVar.O;
                            if (f5 != 1.0f && i6 != i3) {
                                n8aVar.O = Utilities.i(f5 + 0.16f, 1.0f, 0.0f);
                                n8aVar.invalidate();
                            }
                        }
                        int i7 = n8aVar.c;
                        if (e9aVar.y1) {
                            top = (int) childAt.getY();
                        } else {
                            top = childAt.getTop();
                        }
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                        canvas2.save();
                        canvas2.translate(n8aVar.getX(), n8aVar.getY());
                        if (n8aVar.x != null) {
                            e8b collectionParticles = e9aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, n8aVar.getWidth(), n8aVar.getHeight());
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
                            canvas2.scale(f4, f3, n8aVar.getWidth() / 2.0f, n8aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, n8aVar.getWidth() / 2.0f, n8aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, n8aVar.x.intValue());
                            canvas2.restore();
                            z4 = z3;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = n8aVar.M;
                        if ((z6 || n8aVar.N || n8aVar.T > 0.0f) && !n8aVar.b) {
                            if (z6 || n8aVar.N) {
                                float f6 = n8aVar.S;
                                if (f6 < 1.0f) {
                                    n8aVar.S = ((1000.0f / am.r) / 240.0f) + f6;
                                    invalidate();
                                }
                            }
                            if (!n8aVar.M && !n8aVar.N) {
                                float f7 = n8aVar.S;
                                if (f7 > 0.0f) {
                                    n8aVar.S = f7 - ((1000.0f / am.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            if (n8aVar.M) {
                                interpolation = r63.h.getInterpolation(n8aVar.S);
                            } else {
                                interpolation = 1.0f - r63.h.getInterpolation(1.0f - n8aVar.S);
                            }
                            n8aVar.T = Utilities.i(interpolation, 1.0f, 0.0f);
                            if (i6 == 6) {
                                f = 1.5f;
                            } else {
                                f = 1.0f;
                            }
                            int M = am.M(f);
                            if (i6 == 6) {
                                f2 = 6.0f;
                            } else {
                                f2 = 4.0f;
                            }
                            int M2 = am.M(f2);
                            RectF rectF = am.P;
                            rectF.set(0.0f, 0.0f, n8aVar.getMeasuredWidth(), n8aVar.getMeasuredHeight());
                            float f8 = M;
                            rectF.inset(f8, f8);
                            if (!n8aVar.a) {
                                Drawable drawable = n8aVar.F;
                                if (!(drawable instanceof pm) || !((pm) drawable).c()) {
                                    paint = e9aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (n8aVar.getAlpha() * alpha * n8aVar.T));
                                    float f9 = M2;
                                    canvas2.drawRoundRect(rectF, f9, f9, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = e9aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (n8aVar.getAlpha() * alpha2 * n8aVar.T));
                            float f92 = M2;
                            canvas2.drawRoundRect(rectF, f92, f92, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (n8aVar.getBackground() != null) {
                            n8aVar.getBackground().setBounds((int) n8aVar.getX(), (int) n8aVar.getY(), n8aVar.getWidth() + ((int) n8aVar.getX()), n8aVar.getHeight() + ((int) n8aVar.getY()));
                            n8aVar.getBackground().setAlpha((int) (n8aVar.getAlpha() * 255.0f));
                            n8aVar.getBackground().draw(canvas2);
                            n8aVar.getBackground().setAlpha(255);
                        }
                        if (arrayList5 == null) {
                            if (!arrayList.isEmpty()) {
                                arrayList3 = (ArrayList) ah4.l(1, arrayList);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            sparseArray.put(top, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(n8aVar);
                        m8a m8aVar = n8aVar.K;
                        if (m8aVar != null && m8aVar.getVisibility() == 0 && n8aVar.K.getImageReceiver() == null && (imageReceiver2 = n8aVar.r) != null) {
                            n8aVar.K.setImageReceiver(imageReceiver2);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z && view != null && RecyclerView.S(view) == e9aVar.P1 - 1) {
                        float interpolation2 = r63.g.getInterpolation(i2f.a(((float) (SystemClock.elapsedRealtime() - e9aVar.R1)) / 200.0f, 0.0f, 1.0f));
                        if (interpolation2 < 1.0f) {
                            float f10 = 1.0f - interpolation2;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f10 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f11 = (f10 * 0.5f) + 0.5f;
                            canvas2.scale(f11, f11, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            e9aVar.O1.draw(canvas2);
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
                n8a n8aVar2 = (n8a) arrayList8.get(0);
                int S = RecyclerView.S(n8aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 < arrayList6.size()) {
                        if (((f8a) arrayList6.get(i9)).N == S) {
                            f8aVar = (f8a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    } else {
                        f8aVar = null;
                        break;
                    }
                }
                if (f8aVar == null) {
                    if (!arrayList2.isEmpty()) {
                        f8aVar = (f8a) ah4.l(1, arrayList2);
                    } else {
                        f8aVar = new f8a(this);
                        f8aVar.l(7);
                    }
                    f8aVar.N = S;
                    f8aVar.e();
                }
                arrayList7.add(f8aVar);
                f8aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(n8aVar2.getLeft(), n8aVar2.getY());
                f8aVar.O = n8aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (n8aVar2.getLeft() << 1);
                int measuredHeight = n8aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    f8aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((f8a) arrayList6.get(i10));
                    ((f8a) arrayList6.get(i10)).P = null;
                    ((f8a) arrayList6.get(i10)).k();
                } else {
                    ((f8a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof n8a) {
                    n8a n8aVar3 = (n8a) childAt2;
                    m8a m8aVar2 = n8aVar3.K;
                    if (m8aVar2 != null && m8aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((n8aVar3.getX() + n8aVar3.getMeasuredWidth()) - n8aVar3.K.getMeasuredWidth()), (int) ((n8aVar3.getY() + n8aVar3.getMeasuredHeight()) - n8aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = n8aVar3.F;
                        if (drawable2 instanceof pm) {
                            imageReceiver = ((pm) drawable2).k;
                        } else {
                            imageReceiver = n8aVar3.h;
                        }
                        m8a m8aVar3 = n8aVar3.K;
                        if (!m8aVar3.h) {
                            m8aVar3.setImageReceiver(imageReceiver);
                        }
                        n8aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (n8aVar3.L != null) {
                        canvas2.save();
                        int M3 = am.M(17.0f);
                        float f12 = M3;
                        canvas2.translate((int) ((n8aVar3.getX() + n8aVar3.getMeasuredWidth()) - f12), (int) ((n8aVar3.getY() + n8aVar3.getMeasuredHeight()) - f12));
                        n8aVar3.L.setBounds(0, 0, M3, M3);
                        n8aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != e9aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = do5.c;
            if (runnable != null) {
                runnable.run();
                do5.c = null;
            }
        }
    }

    @Override
    public final void invalidate() {
        if (do5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override
    public final void m1() {
        if (do5.b(this)) {
            return;
        }
        super.m1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e9a e9aVar = this.n3;
        if (this == e9aVar.i0) {
            e9aVar.W0.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e9a e9aVar = this.n3;
        if (this == e9aVar.i0) {
            e9aVar.W0.K();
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
        if (do5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
