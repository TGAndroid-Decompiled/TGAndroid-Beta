package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ow8 extends psa implements ep7 {
    public final w59 q0;
    public final ProfileActivity r0;
    public boolean s0;
    public final Paint t0;
    public boolean u0;
    public final ArrayList v0;
    public final pq7 w0;
    public final ProfileActivity x0;

    public ow8(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.x0 = profileActivity;
        this.r0 = profileActivity;
        this.q0 = new w59((byte) 3);
        this.t0 = new Paint();
        this.v0 = new ArrayList();
        this.w0 = new pq7((byte) 9);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        a aVar;
        boolean z;
        ProfileActivity profileActivity = this.x0;
        qv8 qv8Var = profileActivity.y0;
        Paint paint = profileActivity.r2;
        Paint paint2 = profileActivity.z0;
        float f2 = 0.0f;
        int i = (profileActivity.G5 > 0.0f ? 1 : (profileActivity.G5 == 0.0f ? 0 : -1));
        Paint paint3 = this.t0;
        if (i > 0) {
            paint3.setColor(xtb.v0(xtb.a7, profileActivity.A0));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), profileActivity.c2(), paint3);
        }
        int i2 = xtb.a7;
        paint.setColor(xtb.v0(i2, profileActivity.A0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(xtb.v0(i2, profileActivity.A0));
            if (profileActivity.H1) {
                paint.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            if (profileActivity.H1) {
                paint3.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            int childCount = profileActivity.a.getChildCount();
            ArrayList arrayList = this.v0;
            arrayList.clear();
            boolean z2 = false;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = profileActivity.a.getChildAt(i3);
                profileActivity.a.getClass();
                if (RecyclerView.S(childAt) != -1) {
                    arrayList.add(profileActivity.a.getChildAt(i3));
                } else {
                    z2 = true;
                }
            }
            Collections.sort(arrayList, this.w0);
            profileActivity.a.getY();
            int size = arrayList.size();
            if (!profileActivity.G1 && size > 0 && !z2) {
                ((View) arrayList.get(0)).getY();
            }
            boolean z3 = false;
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) arrayList.get(i4);
                if (view.getBackground() != null) {
                    z = true;
                } else {
                    z = false;
                }
                profileActivity.a.getY();
                view.getY();
                if (z3 == z) {
                    view.getAlpha();
                } else {
                    view.getAlpha();
                    z3 = z;
                }
            }
        }
        super.dispatchDraw(canvas);
        if (qv8Var.getAlpha() > 0) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), profileActivity.y0);
        } else {
            canvas2 = canvas;
        }
        if (profileActivity.x0 != null) {
            int save = canvas.save();
            canvas.translate(profileActivity.x0.getLeft(), profileActivity.x0.getTop());
            View view2 = profileActivity.x0;
            aVar = ((e) profileActivity).actionBar;
            if (view2 == aVar.getBackButton()) {
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (((qv8Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float max = Math.max(profileActivity.x0.getMeasuredWidth(), profileActivity.x0.getMeasuredHeight()) / 2;
                canvas.drawCircle(max, max, 0.7f * max, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.x0.draw(canvas);
            canvas.restoreToCount(save);
        }
        yv8 yv8Var = profileActivity.U;
        if (yv8Var != null && yv8Var.getVisibility() == 0) {
            int i5 = (profileActivity.U.getAlpha() > 1.0f ? 1 : (profileActivity.U.getAlpha() == 1.0f ? 0 : -1));
            yv8 yv8Var2 = profileActivity.U;
            if (i5 != 0) {
                if (yv8Var2.getAlpha() != 0.0f) {
                    canvas2.saveLayerAlpha(profileActivity.U.getLeft(), profileActivity.U.getTop(), profileActivity.U.getRight(), profileActivity.U.getBottom(), (int) (profileActivity.U.getAlpha() * 255.0f), 31);
                    canvas.translate(profileActivity.U.getLeft(), profileActivity.U.getTop());
                    profileActivity.U.draw(canvas);
                    canvas.restore();
                }
            } else {
                yv8Var2.draw(canvas);
            }
        }
        if (!profileActivity.J0) {
            canvas.save();
            iv8 iv8Var = profileActivity.a;
            if (iv8Var != null) {
                f = iv8Var.getTranslationX();
            } else {
                f = 0.0f;
            }
            canvas.translate(f, 0.0f);
            int v0 = xtb.v0(xtb.d6, profileActivity.A0);
            int i6 = profileActivity.P6;
            iv8 iv8Var2 = profileActivity.a;
            if (iv8Var2 != null) {
                f2 = iv8Var2.getAlpha();
            }
            ol.P(canvas, this, v0, i6, f2);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ona[] onaVarArr;
        ona onaVar;
        ProfileActivity profileActivity = this.x0;
        wv8 wv8Var = profileActivity.Z4;
        if (wv8Var.n) {
            return wv8Var.h(motionEvent);
        }
        qw8 qw8Var = profileActivity.O;
        if (qw8Var != null && (onaVar = (onaVarArr = qw8Var.n0)[0]) != null && onaVar.h.getFastScroll() != null && onaVarArr[0].h.getFastScroll().n) {
            qw8 qw8Var2 = profileActivity.O;
            if (qw8Var2.d) {
                return qw8Var2.I(motionEvent);
            }
        }
        qw8 qw8Var3 = profileActivity.O;
        if (qw8Var3 != null && qw8Var3.A(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        ProfileActivity profileActivity = this.x0;
        if (profileActivity.Z4.n) {
            if (view != profileActivity.Z) {
                aVar = ((e) profileActivity).actionBar;
                if (view == aVar || view == profileActivity.s) {
                    return true;
                }
            } else {
                return true;
            }
        }
        if (view == profileActivity.U) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void k(int i, View view) {
        this.q0.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.r0;
        try {
            if (view == profileActivity.a && profileActivity.Q) {
                mc9 currentListView = profileActivity.O.getCurrentListView();
                if (profileActivity.O.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            ve4.g(th, true);
            ol.d3(new nw8(this, (byte) 1));
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (this.r0.N4 != -1 && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.x0;
        profileActivity.H0 = true;
        bm bmVar = profileActivity.G;
        if (bmVar != null) {
            bmVar.a();
        }
        bm bmVar2 = profileActivity.H;
        if (bmVar2 != null) {
            bmVar2.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.x0;
        profileActivity.H0 = false;
        bm bmVar = profileActivity.G;
        if (bmVar != null) {
            bmVar.b();
        }
        bm bmVar2 = profileActivity.H;
        if (bmVar2 != null) {
            bmVar2.b();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.x0;
        profileActivity.r6 = -1;
        profileActivity.X4 = false;
        profileActivity.Y4 = false;
        profileActivity.G1();
    }

    @Override
    public final void onMeasure(int r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow8.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.x0;
        rl0.d(profileActivity.Q6, profileActivity.fragmentView);
        profileActivity.R6.d();
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.q0.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        mc9 currentListView;
        int K0;
        int max;
        ProfileActivity profileActivity = this.r0;
        if (view == profileActivity.a) {
            int i5 = -1;
            if (profileActivity.N4 != -1 && profileActivity.Q) {
                aVar = ((e) profileActivity).actionBar;
                boolean z = aVar.o0;
                int top = profileActivity.O.getTop();
                boolean z2 = false;
                if (i2 < 0) {
                    if (top <= 0 && (currentListView = profileActivity.O.getCurrentListView()) != null && (K0 = ((v86) currentListView.getLayoutManager()).K0()) != -1) {
                        pd9 L = currentListView.L(K0);
                        if (L != null) {
                            i5 = L.a.getTop();
                        }
                        int paddingTop = currentListView.getPaddingTop();
                        if (i5 != paddingTop || K0 != 0) {
                            if (K0 != 0) {
                                max = i2;
                            } else {
                                max = Math.max(i2, i5 - paddingTop);
                            }
                            iArr[1] = max;
                            currentListView.scrollBy(0, i2);
                            z2 = true;
                        }
                    }
                    if (z) {
                        if (!z2 && top < 0) {
                            iArr[1] = i2 - Math.max(top, i2);
                        } else {
                            iArr[1] = i2;
                        }
                    }
                } else if (z) {
                    mc9 currentListView2 = profileActivity.O.getCurrentListView();
                    iArr[1] = i2;
                    if (top > 0) {
                        iArr[1] = 0;
                    }
                    if (currentListView2 != null && (i4 = iArr[1]) > 0) {
                        currentListView2.scrollBy(0, i4);
                    }
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.s0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
