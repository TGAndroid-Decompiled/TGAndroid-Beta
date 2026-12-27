package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.TreeSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class owe extends fpe {
    public boolean c0;
    public final nwe d0;
    public final ArrayList e0;
    public final b f0;
    public final int g0;
    public final Rect h0;
    public final View[] i0;

    public owe(Context context, krd krdVar, final ArrayList arrayList, final b bVar, int i, Rect rect, View[] viewArr) {
        super(context, krdVar);
        this.e0 = arrayList;
        this.f0 = bVar;
        this.g0 = i;
        this.h0 = rect;
        this.i0 = viewArr;
        this.d0 = new a38() {
            @Override
            public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                int i4;
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = bVar.c;
                c[] cVarArr = c.U;
                IdentityHashMap identityHashMap = new IdentityHashMap();
                HashMap hashMap = new HashMap();
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    c.N(identityHashMap, hashMap, i5, (TL_wallet.walletTransaction) arrayList2.get(i5), true);
                }
                int size = arrayList3.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList3.get(i6);
                    i6++;
                    TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                    TreeSet treeSet = (TreeSet) identityHashMap.get(wallettransaction);
                    if (treeSet != null && !treeSet.isEmpty()) {
                        i4 = ((Integer) treeSet.first()).intValue();
                    } else {
                        i4 = -1;
                    }
                    ArrayList C0 = c.C0(wallettransaction);
                    int size2 = C0.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = C0.get(i7);
                        i7++;
                        TreeSet treeSet2 = (TreeSet) hashMap.get((String) obj2);
                        if (treeSet2 != null && !treeSet2.isEmpty()) {
                            int intValue = ((Integer) treeSet2.first()).intValue();
                            if (i4 < 0) {
                                i4 = intValue;
                            } else {
                                i4 = Math.min(i4, intValue);
                            }
                        }
                    }
                    if (i4 >= 0) {
                        TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) arrayList2.get(i4);
                        if (wallettransaction2 != wallettransaction) {
                            c.N(identityHashMap, hashMap, i4, wallettransaction2, false);
                            arrayList2.set(i4, wallettransaction);
                            c.N(identityHashMap, hashMap, i4, wallettransaction, true);
                        }
                    } else {
                        arrayList2.add(wallettransaction);
                        c.N(identityHashMap, hashMap, arrayList2.size() - 1, wallettransaction, true);
                    }
                }
            }
        };
    }

    @Override
    public final void F(View view, float f) {
        float measuredWidth;
        view.setTranslationX(f);
        if (getMeasuredWidth() > 0) {
            float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
            view.setTranslationX(f - ((2.0f * i) * this.h0.left));
            if (i > 0.0f) {
                measuredWidth = 0.0f;
            } else {
                measuredWidth = view.getMeasuredWidth();
            }
            view.setPivotX(measuredWidth);
            view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
            view.setScaleX(1.0f - Math.abs(0.25f * i));
            view.setRotationY(10.0f * i);
            vye vyeVar = (vye) view.findViewWithTag(vye.class);
            if (vyeVar != null) {
                boolean z = this.c0;
                long nanoTime = System.nanoTime();
                if (!vyeVar.W) {
                    vyeVar.W = true;
                    vyeVar.R = i;
                    vyeVar.V = nanoTime;
                    return;
                }
                float f2 = i - vyeVar.R;
                vyeVar.R = i;
                if (!z) {
                    vyeVar.U = 0.0f;
                    vyeVar.V = nanoTime;
                } else if (f2 != 0.0f) {
                    float y = qz6.y((float) (nanoTime - vyeVar.V), 1.0E9f, 0.033333335f, 0.008333334f);
                    vyeVar.V = nanoTime;
                    float f3 = f2 / y;
                    float M = (-(f3 - vyeVar.U)) * an.M(140.0f);
                    vyeVar.U = f3;
                    if (vyeVar.S == null) {
                        z8b z8bVar = new z8b(vyeVar, z8b.o);
                        vyeVar.S = z8bVar;
                        a9b a9bVar = new a9b(0.0f);
                        a9bVar.a(0.32f);
                        a9bVar.b(300.0f);
                        z8bVar.m = a9bVar;
                        vyeVar.S.b(new qye(vyeVar, (byte) 1));
                    }
                    float y2 = ayb.y(vyeVar.T, M, an.M(1600.0f), -an.M(1600.0f));
                    vyeVar.T = y2;
                    z8b z8bVar2 = vyeVar.S;
                    z8bVar2.a = y2;
                    z8bVar2.c(0.0f);
                }
                if (f2 != 0.0f) {
                    vyeVar.b0 = Math.max(-720.0f, Math.min(720.0f, vyeVar.b0 - (f2 * 300.0f)));
                    if (!vyeVar.d0 && vyeVar.n) {
                        vyeVar.d0 = true;
                        vyeVar.c0 = 0L;
                        Choreographer.getInstance().postFrameCallback(vyeVar.e0);
                    }
                }
            }
        }
    }

    public final void L() {
        if (this.b >= this.e0.size() - 2) {
            b bVar = this.f0;
            if (!bVar.l && !bVar.i) {
                bVar.i();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        Rect rect = this.h0;
        canvas.clipRect(rect.left, -getHeight(), getWidth() - rect.right, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c0 = true;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.c0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final float getAvailableTranslationX() {
        int measuredWidth = getMeasuredWidth();
        Rect rect = this.h0;
        return Math.max(1, (measuredWidth - rect.left) - rect.right);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.g0).b(this.d0, e38.j4);
        L();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.g0).n(this.d0, e38.j4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = getViewPages()[0];
        if (view != null) {
            view.measure(i, 0);
            int measuredHeight = view.getMeasuredHeight();
            View view2 = getViewPages()[1];
            if (view2 != null && view2.getVisibility() == 0 && getMeasuredWidth() > 0) {
                view2.measure(i, 0);
                measuredHeight = an.Y1(Utilities.i(Math.abs(view.getTranslationX()) / getAvailableTranslationX(), 1.0f, 0.0f), measuredHeight, view2.getMeasuredHeight());
            }
            i2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void s(View view, View view2, int i, int i2) {
        requestLayout();
        View childAt = ((FrameLayout) view).getChildAt(0);
        if (childAt != null && (childAt.getTag() instanceof Runnable)) {
            ((Runnable) childAt.getTag()).run();
        }
        L();
        q51 q51Var = q51.x;
        if (q51Var != null) {
            q51Var.c(0L, false);
        }
    }

    @Override
    public final void v(boolean z) {
        requestLayout();
        View view = this.i0[0];
        if (view != null) {
            view.invalidate();
        }
    }
}
