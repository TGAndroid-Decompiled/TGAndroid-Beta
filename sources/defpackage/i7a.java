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
public abstract class i7a extends td9 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public boolean k3;
    public final LongSparseArray l3;
    public final g8a m3;

    public i7a(g8a g8aVar, Context context) {
        super(context, null);
        this.m3 = g8aVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.l3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(pl.M(4.0f));
        jwb.l(this, 20, lvb.i6, this.o2);
    }

    public static void F1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((h7a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    @Override
    public final boolean L0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i7a.L0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        ImageReceiver imageReceiver;
        h7a h7aVar;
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
            g8a g8aVar = this.m3;
            int i2 = g8aVar.a0;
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
            if (g8aVar.R1 > 0 && SystemClock.elapsedRealtime() - g8aVar.R1 < g8aVar.e() && g8aVar.O1 != null && g8aVar.P1 >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.l3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof p7a) {
                        p7a p7aVar = (p7a) childAt;
                        g8a g8aVar2 = p7aVar.W;
                        int i6 = g8aVar2.a0;
                        if (p7aVar.isPressed()) {
                            float f5 = p7aVar.O;
                            if (f5 != 1.0f && i6 != i3) {
                                p7aVar.O = Utilities.i(f5 + 0.16f, 1.0f, 0.0f);
                                p7aVar.invalidate();
                            }
                        }
                        int i7 = p7aVar.c;
                        if (g8aVar.y1) {
                            top = (int) childAt.getY();
                        } else {
                            top = childAt.getTop();
                        }
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                        canvas2.save();
                        canvas2.translate(p7aVar.getX(), p7aVar.getY());
                        if (p7aVar.x != null) {
                            e7b collectionParticles = g8aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, p7aVar.getWidth(), p7aVar.getHeight());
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
                            canvas2.scale(f4, f3, p7aVar.getWidth() / 2.0f, p7aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, p7aVar.getWidth() / 2.0f, p7aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, p7aVar.x.intValue());
                            canvas2.restore();
                            z4 = z3;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = p7aVar.M;
                        if ((z6 || p7aVar.N || p7aVar.T > 0.0f) && !p7aVar.b) {
                            if (z6 || p7aVar.N) {
                                float f6 = p7aVar.S;
                                if (f6 < 1.0f) {
                                    p7aVar.S = ((1000.0f / pl.r) / 240.0f) + f6;
                                    invalidate();
                                }
                            }
                            if (!p7aVar.M && !p7aVar.N) {
                                float f7 = p7aVar.S;
                                if (f7 > 0.0f) {
                                    p7aVar.S = f7 - ((1000.0f / pl.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            if (p7aVar.M) {
                                interpolation = j63.h.getInterpolation(p7aVar.S);
                            } else {
                                interpolation = 1.0f - j63.h.getInterpolation(1.0f - p7aVar.S);
                            }
                            p7aVar.T = Utilities.i(interpolation, 1.0f, 0.0f);
                            if (i6 == 6) {
                                f = 1.5f;
                            } else {
                                f = 1.0f;
                            }
                            int M = pl.M(f);
                            if (i6 == 6) {
                                f2 = 6.0f;
                            } else {
                                f2 = 4.0f;
                            }
                            int M2 = pl.M(f2);
                            RectF rectF = pl.P;
                            rectF.set(0.0f, 0.0f, p7aVar.getMeasuredWidth(), p7aVar.getMeasuredHeight());
                            float f8 = M;
                            rectF.inset(f8, f8);
                            if (!p7aVar.a) {
                                Drawable drawable = p7aVar.F;
                                if (!(drawable instanceof em) || !((em) drawable).c()) {
                                    paint = g8aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (p7aVar.getAlpha() * alpha * p7aVar.T));
                                    float f9 = M2;
                                    canvas2.drawRoundRect(rectF, f9, f9, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = g8aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (p7aVar.getAlpha() * alpha2 * p7aVar.T));
                            float f92 = M2;
                            canvas2.drawRoundRect(rectF, f92, f92, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (p7aVar.getBackground() != null) {
                            p7aVar.getBackground().setBounds((int) p7aVar.getX(), (int) p7aVar.getY(), p7aVar.getWidth() + ((int) p7aVar.getX()), p7aVar.getHeight() + ((int) p7aVar.getY()));
                            p7aVar.getBackground().setAlpha((int) (p7aVar.getAlpha() * 255.0f));
                            p7aVar.getBackground().draw(canvas2);
                            p7aVar.getBackground().setAlpha(255);
                        }
                        if (arrayList5 == null) {
                            if (!arrayList.isEmpty()) {
                                arrayList3 = (ArrayList) tg4.m(1, arrayList);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            sparseArray.put(top, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(p7aVar);
                        o7a o7aVar = p7aVar.K;
                        if (o7aVar != null && o7aVar.getVisibility() == 0 && p7aVar.K.getImageReceiver() == null && (imageReceiver2 = p7aVar.r) != null) {
                            p7aVar.K.setImageReceiver(imageReceiver2);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z && view != null && RecyclerView.S(view) == g8aVar.P1 - 1) {
                        float interpolation2 = j63.g.getInterpolation(p1f.a(((float) (SystemClock.elapsedRealtime() - g8aVar.R1)) / 200.0f, 0.0f, 1.0f));
                        if (interpolation2 < 1.0f) {
                            float f10 = 1.0f - interpolation2;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f10 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f11 = (f10 * 0.5f) + 0.5f;
                            canvas2.scale(f11, f11, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            g8aVar.O1.draw(canvas2);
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
                p7a p7aVar2 = (p7a) arrayList8.get(0);
                int S = RecyclerView.S(p7aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 < arrayList6.size()) {
                        if (((h7a) arrayList6.get(i9)).N == S) {
                            h7aVar = (h7a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    } else {
                        h7aVar = null;
                        break;
                    }
                }
                if (h7aVar == null) {
                    if (!arrayList2.isEmpty()) {
                        h7aVar = (h7a) tg4.m(1, arrayList2);
                    } else {
                        h7aVar = new h7a(this);
                        h7aVar.l(7);
                    }
                    h7aVar.N = S;
                    h7aVar.e();
                }
                arrayList7.add(h7aVar);
                h7aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(p7aVar2.getLeft(), p7aVar2.getY());
                h7aVar.O = p7aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (p7aVar2.getLeft() << 1);
                int measuredHeight = p7aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    h7aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((h7a) arrayList6.get(i10));
                    ((h7a) arrayList6.get(i10)).P = null;
                    ((h7a) arrayList6.get(i10)).k();
                } else {
                    ((h7a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof p7a) {
                    p7a p7aVar3 = (p7a) childAt2;
                    o7a o7aVar2 = p7aVar3.K;
                    if (o7aVar2 != null && o7aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((p7aVar3.getX() + p7aVar3.getMeasuredWidth()) - p7aVar3.K.getMeasuredWidth()), (int) ((p7aVar3.getY() + p7aVar3.getMeasuredHeight()) - p7aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = p7aVar3.F;
                        if (drawable2 instanceof em) {
                            imageReceiver = ((em) drawable2).k;
                        } else {
                            imageReceiver = p7aVar3.h;
                        }
                        o7a o7aVar3 = p7aVar3.K;
                        if (!o7aVar3.h) {
                            o7aVar3.setImageReceiver(imageReceiver);
                        }
                        p7aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (p7aVar3.L != null) {
                        canvas2.save();
                        int M3 = pl.M(17.0f);
                        float f12 = M3;
                        canvas2.translate((int) ((p7aVar3.getX() + p7aVar3.getMeasuredWidth()) - f12), (int) ((p7aVar3.getY() + p7aVar3.getMeasuredHeight()) - f12));
                        p7aVar3.L.setBounds(0, 0, M3, M3);
                        p7aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != g8aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = um5.c;
            if (runnable != null) {
                runnable.run();
                um5.c = null;
            }
        }
    }

    @Override
    public final void invalidate() {
        if (um5.b(this) || this.k3) {
            return;
        }
        this.k3 = true;
        super.invalidate();
    }

    @Override
    public final void l1() {
        if (um5.b(this)) {
            return;
        }
        super.l1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        g8a g8aVar = this.m3;
        if (this == g8aVar.i0) {
            g8aVar.W0.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g8a g8aVar = this.m3;
        if (this == g8aVar.i0) {
            g8aVar.W0.K();
        }
        F1(this.h3);
        F1(this.i3);
        F1(this.j3);
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (um5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
