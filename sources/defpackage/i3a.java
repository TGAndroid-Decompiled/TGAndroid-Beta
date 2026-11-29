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
public abstract class i3a extends u99 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public boolean k3;
    public final LongSparseArray l3;
    public final g4a m3;

    public i3a(g4a g4aVar, Context context) {
        super(context, null);
        this.m3 = g4aVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.l3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(hm.L(4.0f));
        asb.l(this, 20, brb.i6, this.o2);
    }

    public static void B1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((h3a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    @Override
    public final boolean J0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i3a.J0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        ImageReceiver imageReceiver;
        h3a h3aVar;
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
            g4a g4aVar = this.m3;
            int i2 = g4aVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    uu2 uu2Var = this.n2;
                    if (uu2Var != null) {
                        uu2Var.accept(canvas2);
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
            if (g4aVar.R1 > 0 && SystemClock.elapsedRealtime() - g4aVar.R1 < g4aVar.e() && g4aVar.O1 != null && g4aVar.P1 >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.l3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof p3a) {
                        p3a p3aVar = (p3a) childAt;
                        g4a g4aVar2 = p3aVar.W;
                        int i6 = g4aVar2.a0;
                        if (p3aVar.isPressed()) {
                            float f5 = p3aVar.O;
                            if (f5 != 1.0f && i6 != i3) {
                                p3aVar.O = Utilities.i(f5 + 0.16f, 1.0f, 0.0f);
                                p3aVar.invalidate();
                            }
                        }
                        int i7 = p3aVar.c;
                        if (g4aVar.y1) {
                            top = (int) childAt.getY();
                        } else {
                            top = childAt.getTop();
                        }
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                        canvas2.save();
                        canvas2.translate(p3aVar.getX(), p3aVar.getY());
                        if (p3aVar.x != null) {
                            s2b collectionParticles = g4aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, p3aVar.getWidth(), p3aVar.getHeight());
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
                            canvas2.scale(f4, f3, p3aVar.getWidth() / 2.0f, p3aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, p3aVar.getWidth() / 2.0f, p3aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, p3aVar.x.intValue());
                            canvas2.restore();
                            z4 = z3;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = p3aVar.M;
                        if ((z6 || p3aVar.N || p3aVar.T > 0.0f) && !p3aVar.b) {
                            if (z6 || p3aVar.N) {
                                float f6 = p3aVar.S;
                                if (f6 < 1.0f) {
                                    p3aVar.S = ((1000.0f / hm.r) / 240.0f) + f6;
                                    invalidate();
                                }
                            }
                            if (!p3aVar.M && !p3aVar.N) {
                                float f7 = p3aVar.S;
                                if (f7 > 0.0f) {
                                    p3aVar.S = f7 - ((1000.0f / hm.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            if (p3aVar.M) {
                                interpolation = r53.h.getInterpolation(p3aVar.S);
                            } else {
                                interpolation = 1.0f - r53.h.getInterpolation(1.0f - p3aVar.S);
                            }
                            p3aVar.T = Utilities.i(interpolation, 1.0f, 0.0f);
                            if (i6 == 6) {
                                f = 1.5f;
                            } else {
                                f = 1.0f;
                            }
                            int L = hm.L(f);
                            if (i6 == 6) {
                                f2 = 6.0f;
                            } else {
                                f2 = 4.0f;
                            }
                            int L2 = hm.L(f2);
                            RectF rectF = hm.P;
                            rectF.set(0.0f, 0.0f, p3aVar.getMeasuredWidth(), p3aVar.getMeasuredHeight());
                            float f8 = L;
                            rectF.inset(f8, f8);
                            if (!p3aVar.a) {
                                Drawable drawable = p3aVar.F;
                                if (!(drawable instanceof wm) || !((wm) drawable).c()) {
                                    paint = g4aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (p3aVar.getAlpha() * alpha * p3aVar.T));
                                    float f9 = L2;
                                    canvas2.drawRoundRect(rectF, f9, f9, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = g4aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (p3aVar.getAlpha() * alpha2 * p3aVar.T));
                            float f92 = L2;
                            canvas2.drawRoundRect(rectF, f92, f92, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (p3aVar.getBackground() != null) {
                            p3aVar.getBackground().setBounds((int) p3aVar.getX(), (int) p3aVar.getY(), p3aVar.getWidth() + ((int) p3aVar.getX()), p3aVar.getHeight() + ((int) p3aVar.getY()));
                            p3aVar.getBackground().setAlpha((int) (p3aVar.getAlpha() * 255.0f));
                            p3aVar.getBackground().draw(canvas2);
                            p3aVar.getBackground().setAlpha(255);
                        }
                        if (arrayList5 == null) {
                            if (!arrayList.isEmpty()) {
                                arrayList3 = (ArrayList) te4.l(1, arrayList);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            sparseArray.put(top, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(p3aVar);
                        o3a o3aVar = p3aVar.K;
                        if (o3aVar != null && o3aVar.getVisibility() == 0 && p3aVar.K.getImageReceiver() == null && (imageReceiver2 = p3aVar.r) != null) {
                            p3aVar.K.setImageReceiver(imageReceiver2);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z && view != null && RecyclerView.S(view) == g4aVar.P1 - 1) {
                        float interpolation2 = r53.g.getInterpolation(owe.a(((float) (SystemClock.elapsedRealtime() - g4aVar.R1)) / 200.0f, 0.0f, 1.0f));
                        if (interpolation2 < 1.0f) {
                            float f10 = 1.0f - interpolation2;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f10 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f11 = (f10 * 0.5f) + 0.5f;
                            canvas2.scale(f11, f11, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            g4aVar.O1.draw(canvas2);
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
                p3a p3aVar2 = (p3a) arrayList8.get(0);
                int S = RecyclerView.S(p3aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 < arrayList6.size()) {
                        if (((h3a) arrayList6.get(i9)).N == S) {
                            h3aVar = (h3a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    } else {
                        h3aVar = null;
                        break;
                    }
                }
                if (h3aVar == null) {
                    if (!arrayList2.isEmpty()) {
                        h3aVar = (h3a) te4.l(1, arrayList2);
                    } else {
                        h3aVar = new h3a(this);
                        h3aVar.l(7);
                    }
                    h3aVar.N = S;
                    h3aVar.e();
                }
                arrayList7.add(h3aVar);
                h3aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(p3aVar2.getLeft(), p3aVar2.getY());
                h3aVar.O = p3aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (p3aVar2.getLeft() << 1);
                int measuredHeight = p3aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    h3aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((h3a) arrayList6.get(i10));
                    ((h3a) arrayList6.get(i10)).P = null;
                    ((h3a) arrayList6.get(i10)).k();
                } else {
                    ((h3a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof p3a) {
                    p3a p3aVar3 = (p3a) childAt2;
                    o3a o3aVar2 = p3aVar3.K;
                    if (o3aVar2 != null && o3aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((p3aVar3.getX() + p3aVar3.getMeasuredWidth()) - p3aVar3.K.getMeasuredWidth()), (int) ((p3aVar3.getY() + p3aVar3.getMeasuredHeight()) - p3aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = p3aVar3.F;
                        if (drawable2 instanceof wm) {
                            imageReceiver = ((wm) drawable2).k;
                        } else {
                            imageReceiver = p3aVar3.h;
                        }
                        o3a o3aVar3 = p3aVar3.K;
                        if (!o3aVar3.h) {
                            o3aVar3.setImageReceiver(imageReceiver);
                        }
                        p3aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (p3aVar3.L != null) {
                        canvas2.save();
                        int L3 = hm.L(17.0f);
                        float f12 = L3;
                        canvas2.translate((int) ((p3aVar3.getX() + p3aVar3.getMeasuredWidth()) - f12), (int) ((p3aVar3.getY() + p3aVar3.getMeasuredHeight()) - f12));
                        p3aVar3.L.setBounds(0, 0, L3, L3);
                        p3aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != g4aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = lk5.c;
            if (runnable != null) {
                runnable.run();
                lk5.c = null;
            }
        }
    }

    @Override
    public final void invalidate() {
        if (lk5.b(this) || this.k3) {
            return;
        }
        this.k3 = true;
        super.invalidate();
    }

    @Override
    public final void j1() {
        if (lk5.b(this)) {
            return;
        }
        super.j1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        g4a g4aVar = this.m3;
        if (this == g4aVar.i0) {
            g4aVar.W0.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g4a g4aVar = this.m3;
        if (this == g4aVar.i0) {
            g4aVar.W0.K();
        }
        B1(this.h3);
        B1(this.i3);
        B1(this.j3);
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lk5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
