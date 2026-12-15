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
public abstract class k9a extends ag9 {
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final jaa n3;

    public k9a(jaa jaaVar, Context context) {
        super(context, null);
        this.n3 = jaaVar;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(bm.M(4.0f));
        xyb.l(this, 20, vxb.c6, this.o2);
    }

    public static void G1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((j9a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    @Override
    public final boolean N0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9a.N0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        ImageReceiver imageReceiver;
        j9a j9aVar;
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
            jaa jaaVar = this.n3;
            int i2 = jaaVar.a0;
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
            if (jaaVar.R1 > 0 && SystemClock.elapsedRealtime() - jaaVar.R1 < jaaVar.e() && jaaVar.O1 != null && jaaVar.P1 >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.m3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof r9a) {
                        r9a r9aVar = (r9a) childAt;
                        jaa jaaVar2 = r9aVar.W;
                        int i6 = jaaVar2.a0;
                        if (r9aVar.isPressed()) {
                            float f5 = r9aVar.O;
                            if (f5 != 1.0f && i6 != i3) {
                                r9aVar.O = Utilities.i(f5 + 0.16f, 1.0f, 0.0f);
                                r9aVar.invalidate();
                            }
                        }
                        int i7 = r9aVar.c;
                        if (jaaVar.y1) {
                            top = (int) childAt.getY();
                        } else {
                            top = childAt.getTop();
                        }
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                        canvas2.save();
                        canvas2.translate(r9aVar.getX(), r9aVar.getY());
                        if (r9aVar.x != null) {
                            r9b collectionParticles = jaaVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, r9aVar.getWidth(), r9aVar.getHeight());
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
                            canvas2.scale(f4, f3, r9aVar.getWidth() / 2.0f, r9aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, r9aVar.getWidth() / 2.0f, r9aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, r9aVar.x.intValue());
                            canvas2.restore();
                            z4 = z3;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = r9aVar.M;
                        if ((z6 || r9aVar.N || r9aVar.T > 0.0f) && !r9aVar.b) {
                            if (z6 || r9aVar.N) {
                                float f6 = r9aVar.S;
                                if (f6 < 1.0f) {
                                    r9aVar.S = ((1000.0f / bm.r) / 240.0f) + f6;
                                    invalidate();
                                }
                            }
                            if (!r9aVar.M && !r9aVar.N) {
                                float f7 = r9aVar.S;
                                if (f7 > 0.0f) {
                                    r9aVar.S = f7 - ((1000.0f / bm.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            if (r9aVar.M) {
                                interpolation = f73.h.getInterpolation(r9aVar.S);
                            } else {
                                interpolation = 1.0f - f73.h.getInterpolation(1.0f - r9aVar.S);
                            }
                            r9aVar.T = Utilities.i(interpolation, 1.0f, 0.0f);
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
                            rectF.set(0.0f, 0.0f, r9aVar.getMeasuredWidth(), r9aVar.getMeasuredHeight());
                            float f8 = M;
                            rectF.inset(f8, f8);
                            if (!r9aVar.a) {
                                Drawable drawable = r9aVar.F;
                                if (!(drawable instanceof qm) || !((qm) drawable).c()) {
                                    paint = jaaVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (r9aVar.getAlpha() * alpha * r9aVar.T));
                                    float f9 = M2;
                                    canvas2.drawRoundRect(rectF, f9, f9, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = jaaVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (r9aVar.getAlpha() * alpha2 * r9aVar.T));
                            float f92 = M2;
                            canvas2.drawRoundRect(rectF, f92, f92, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (r9aVar.getBackground() != null) {
                            r9aVar.getBackground().setBounds((int) r9aVar.getX(), (int) r9aVar.getY(), r9aVar.getWidth() + ((int) r9aVar.getX()), r9aVar.getHeight() + ((int) r9aVar.getY()));
                            r9aVar.getBackground().setAlpha((int) (r9aVar.getAlpha() * 255.0f));
                            r9aVar.getBackground().draw(canvas2);
                            r9aVar.getBackground().setAlpha(255);
                        }
                        if (arrayList5 == null) {
                            if (!arrayList.isEmpty()) {
                                arrayList3 = (ArrayList) go4.l(1, arrayList);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            sparseArray.put(top, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(r9aVar);
                        q9a q9aVar = r9aVar.K;
                        if (q9aVar != null && q9aVar.getVisibility() == 0 && r9aVar.K.getImageReceiver() == null && (imageReceiver2 = r9aVar.r) != null) {
                            r9aVar.K.setImageReceiver(imageReceiver2);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z && view != null && RecyclerView.T(view) == jaaVar.P1 - 1) {
                        float interpolation2 = f73.g.getInterpolation(c4f.a(((float) (SystemClock.elapsedRealtime() - jaaVar.R1)) / 200.0f, 0.0f, 1.0f));
                        if (interpolation2 < 1.0f) {
                            float f10 = 1.0f - interpolation2;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f10 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f11 = (f10 * 0.5f) + 0.5f;
                            canvas2.scale(f11, f11, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            jaaVar.O1.draw(canvas2);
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
                r9a r9aVar2 = (r9a) arrayList8.get(0);
                int T = RecyclerView.T(r9aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 < arrayList6.size()) {
                        if (((j9a) arrayList6.get(i9)).N == T) {
                            j9aVar = (j9a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    } else {
                        j9aVar = null;
                        break;
                    }
                }
                if (j9aVar == null) {
                    if (!arrayList2.isEmpty()) {
                        j9aVar = (j9a) go4.l(1, arrayList2);
                    } else {
                        j9aVar = new j9a(this);
                        j9aVar.l(7);
                    }
                    j9aVar.N = T;
                    j9aVar.e();
                }
                arrayList7.add(j9aVar);
                j9aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(r9aVar2.getLeft(), r9aVar2.getY());
                j9aVar.O = r9aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (r9aVar2.getLeft() << 1);
                int measuredHeight = r9aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    j9aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((j9a) arrayList6.get(i10));
                    ((j9a) arrayList6.get(i10)).P = null;
                    ((j9a) arrayList6.get(i10)).k();
                } else {
                    ((j9a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof r9a) {
                    r9a r9aVar3 = (r9a) childAt2;
                    q9a q9aVar2 = r9aVar3.K;
                    if (q9aVar2 != null && q9aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((r9aVar3.getX() + r9aVar3.getMeasuredWidth()) - r9aVar3.K.getMeasuredWidth()), (int) ((r9aVar3.getY() + r9aVar3.getMeasuredHeight()) - r9aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = r9aVar3.F;
                        if (drawable2 instanceof qm) {
                            imageReceiver = ((qm) drawable2).k;
                        } else {
                            imageReceiver = r9aVar3.h;
                        }
                        q9a q9aVar3 = r9aVar3.K;
                        if (!q9aVar3.h) {
                            q9aVar3.setImageReceiver(imageReceiver);
                        }
                        r9aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (r9aVar3.L != null) {
                        canvas2.save();
                        int M3 = bm.M(17.0f);
                        float f12 = M3;
                        canvas2.translate((int) ((r9aVar3.getX() + r9aVar3.getMeasuredWidth()) - f12), (int) ((r9aVar3.getY() + r9aVar3.getMeasuredHeight()) - f12));
                        r9aVar3.L.setBounds(0, 0, M3, M3);
                        r9aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != jaaVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = yo5.c;
            if (runnable != null) {
                runnable.run();
                yo5.c = null;
            }
        }
    }

    @Override
    public final void invalidate() {
        if (yo5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override
    public final void m1() {
        if (yo5.b(this)) {
            return;
        }
        super.m1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jaa jaaVar = this.n3;
        if (this == jaaVar.i0) {
            jaaVar.W0.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jaa jaaVar = this.n3;
        if (this == jaaVar.i0) {
            jaaVar.W0.K();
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
        if (yo5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
