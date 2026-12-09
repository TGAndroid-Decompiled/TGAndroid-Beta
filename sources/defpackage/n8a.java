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
public abstract class n8a extends hf9 {
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final m9a n3;

    public n8a(m9a m9aVar, Context context) {
        super(context, null);
        this.n3 = m9aVar;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(bm.M(4.0f));
        lxb.l(this, 20, nwb.i6, this.o2);
    }

    public static void G1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((m8a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    @Override
    public final boolean M0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n8a.M0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        ImageReceiver imageReceiver;
        m8a m8aVar;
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
            m9a m9aVar = this.n3;
            int i2 = m9aVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    vv2 vv2Var = this.n2;
                    if (vv2Var != null) {
                        vv2Var.accept(canvas2);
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
            if (m9aVar.R1 > 0 && SystemClock.elapsedRealtime() - m9aVar.R1 < m9aVar.e() && m9aVar.O1 != null && m9aVar.P1 >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.m3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof u8a) {
                        u8a u8aVar = (u8a) childAt;
                        m9a m9aVar2 = u8aVar.W;
                        int i6 = m9aVar2.a0;
                        if (u8aVar.isPressed()) {
                            float f5 = u8aVar.O;
                            if (f5 != 1.0f && i6 != i3) {
                                u8aVar.O = Utilities.i(f5 + 0.16f, 1.0f, 0.0f);
                                u8aVar.invalidate();
                            }
                        }
                        int i7 = u8aVar.c;
                        if (m9aVar.y1) {
                            top = (int) childAt.getY();
                        } else {
                            top = childAt.getTop();
                        }
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                        canvas2.save();
                        canvas2.translate(u8aVar.getX(), u8aVar.getY());
                        if (u8aVar.x != null) {
                            j8b collectionParticles = m9aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, u8aVar.getWidth(), u8aVar.getHeight());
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
                            canvas2.scale(f4, f3, u8aVar.getWidth() / 2.0f, u8aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, u8aVar.getWidth() / 2.0f, u8aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, u8aVar.x.intValue());
                            canvas2.restore();
                            z4 = z3;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = u8aVar.M;
                        if ((z6 || u8aVar.N || u8aVar.T > 0.0f) && !u8aVar.b) {
                            if (z6 || u8aVar.N) {
                                float f6 = u8aVar.S;
                                if (f6 < 1.0f) {
                                    u8aVar.S = ((1000.0f / bm.r) / 240.0f) + f6;
                                    invalidate();
                                }
                            }
                            if (!u8aVar.M && !u8aVar.N) {
                                float f7 = u8aVar.S;
                                if (f7 > 0.0f) {
                                    u8aVar.S = f7 - ((1000.0f / bm.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            if (u8aVar.M) {
                                interpolation = t63.h.getInterpolation(u8aVar.S);
                            } else {
                                interpolation = 1.0f - t63.h.getInterpolation(1.0f - u8aVar.S);
                            }
                            u8aVar.T = Utilities.i(interpolation, 1.0f, 0.0f);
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
                            rectF.set(0.0f, 0.0f, u8aVar.getMeasuredWidth(), u8aVar.getMeasuredHeight());
                            float f8 = M;
                            rectF.inset(f8, f8);
                            if (!u8aVar.a) {
                                Drawable drawable = u8aVar.F;
                                if (!(drawable instanceof qm) || !((qm) drawable).c()) {
                                    paint = m9aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (u8aVar.getAlpha() * alpha * u8aVar.T));
                                    float f9 = M2;
                                    canvas2.drawRoundRect(rectF, f9, f9, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = m9aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (u8aVar.getAlpha() * alpha2 * u8aVar.T));
                            float f92 = M2;
                            canvas2.drawRoundRect(rectF, f92, f92, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (u8aVar.getBackground() != null) {
                            u8aVar.getBackground().setBounds((int) u8aVar.getX(), (int) u8aVar.getY(), u8aVar.getWidth() + ((int) u8aVar.getX()), u8aVar.getHeight() + ((int) u8aVar.getY()));
                            u8aVar.getBackground().setAlpha((int) (u8aVar.getAlpha() * 255.0f));
                            u8aVar.getBackground().draw(canvas2);
                            u8aVar.getBackground().setAlpha(255);
                        }
                        if (arrayList5 == null) {
                            if (!arrayList.isEmpty()) {
                                arrayList3 = (ArrayList) bh4.l(1, arrayList);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            sparseArray.put(top, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(u8aVar);
                        t8a t8aVar = u8aVar.K;
                        if (t8aVar != null && t8aVar.getVisibility() == 0 && u8aVar.K.getImageReceiver() == null && (imageReceiver2 = u8aVar.r) != null) {
                            u8aVar.K.setImageReceiver(imageReceiver2);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z && view != null && RecyclerView.S(view) == m9aVar.P1 - 1) {
                        float interpolation2 = t63.g.getInterpolation(r2f.a(((float) (SystemClock.elapsedRealtime() - m9aVar.R1)) / 200.0f, 0.0f, 1.0f));
                        if (interpolation2 < 1.0f) {
                            float f10 = 1.0f - interpolation2;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f10 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f11 = (f10 * 0.5f) + 0.5f;
                            canvas2.scale(f11, f11, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            m9aVar.O1.draw(canvas2);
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
                u8a u8aVar2 = (u8a) arrayList8.get(0);
                int S = RecyclerView.S(u8aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 < arrayList6.size()) {
                        if (((m8a) arrayList6.get(i9)).N == S) {
                            m8aVar = (m8a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    } else {
                        m8aVar = null;
                        break;
                    }
                }
                if (m8aVar == null) {
                    if (!arrayList2.isEmpty()) {
                        m8aVar = (m8a) bh4.l(1, arrayList2);
                    } else {
                        m8aVar = new m8a(this);
                        m8aVar.l(7);
                    }
                    m8aVar.N = S;
                    m8aVar.e();
                }
                arrayList7.add(m8aVar);
                m8aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(u8aVar2.getLeft(), u8aVar2.getY());
                m8aVar.O = u8aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (u8aVar2.getLeft() << 1);
                int measuredHeight = u8aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    m8aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((m8a) arrayList6.get(i10));
                    ((m8a) arrayList6.get(i10)).P = null;
                    ((m8a) arrayList6.get(i10)).k();
                } else {
                    ((m8a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof u8a) {
                    u8a u8aVar3 = (u8a) childAt2;
                    t8a t8aVar2 = u8aVar3.K;
                    if (t8aVar2 != null && t8aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((u8aVar3.getX() + u8aVar3.getMeasuredWidth()) - u8aVar3.K.getMeasuredWidth()), (int) ((u8aVar3.getY() + u8aVar3.getMeasuredHeight()) - u8aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = u8aVar3.F;
                        if (drawable2 instanceof qm) {
                            imageReceiver = ((qm) drawable2).k;
                        } else {
                            imageReceiver = u8aVar3.h;
                        }
                        t8a t8aVar3 = u8aVar3.K;
                        if (!t8aVar3.h) {
                            t8aVar3.setImageReceiver(imageReceiver);
                        }
                        u8aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (u8aVar3.L != null) {
                        canvas2.save();
                        int M3 = bm.M(17.0f);
                        float f12 = M3;
                        canvas2.translate((int) ((u8aVar3.getX() + u8aVar3.getMeasuredWidth()) - f12), (int) ((u8aVar3.getY() + u8aVar3.getMeasuredHeight()) - f12));
                        u8aVar3.L.setBounds(0, 0, M3, M3);
                        u8aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != m9aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = eo5.c;
            if (runnable != null) {
                runnable.run();
                eo5.c = null;
            }
        }
    }

    @Override
    public final void invalidate() {
        if (eo5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override
    public final void m1() {
        if (eo5.b(this)) {
            return;
        }
        super.m1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m9a m9aVar = this.n3;
        if (this == m9aVar.i0) {
            m9aVar.W0.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m9a m9aVar = this.n3;
        if (this == m9aVar.i0) {
            m9aVar.W0.K();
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
        if (eo5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
