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
public final class dvc extends boc {
    public boolean W;
    public final cvc a0;
    public final ArrayList b0;
    public final b c0;
    public final int d0;
    public final Rect e0;
    public final View[] f0;

    public dvc(Context context, atb atbVar, final ArrayList arrayList, final b bVar, int i, Rect rect, View[] viewArr) {
        super(context, atbVar);
        this.b0 = arrayList;
        this.c0 = bVar;
        this.d0 = i;
        this.e0 = rect;
        this.f0 = viewArr;
        this.a0 = new kr7() {
            @Override
            public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                int i4;
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = bVar.c;
                c[] cVarArr = c.T;
                IdentityHashMap identityHashMap = new IdentityHashMap();
                HashMap hashMap = new HashMap();
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    c.L(identityHashMap, hashMap, i5, (TL_wallet.walletTransaction) arrayList2.get(i5), true);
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
                    ArrayList y0 = c.y0(wallettransaction);
                    int size2 = y0.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = y0.get(i7);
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
                            c.L(identityHashMap, hashMap, i4, wallettransaction2, false);
                            arrayList2.set(i4, wallettransaction);
                            c.L(identityHashMap, hashMap, i4, wallettransaction, true);
                        }
                    } else {
                        arrayList2.add(wallettransaction);
                        c.L(identityHashMap, hashMap, arrayList2.size() - 1, wallettransaction, true);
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
            view.setTranslationX(f - ((2.0f * i) * this.e0.left));
            if (i > 0.0f) {
                measuredWidth = 0.0f;
            } else {
                measuredWidth = view.getMeasuredWidth();
            }
            view.setPivotX(measuredWidth);
            view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
            view.setScaleX(1.0f - Math.abs(0.25f * i));
            view.setRotationY(10.0f * i);
            jxc jxcVar = (jxc) view.findViewWithTag(jxc.class);
            if (jxcVar != null) {
                boolean z = this.W;
                long nanoTime = System.nanoTime();
                if (!jxcVar.T) {
                    jxcVar.T = true;
                    jxcVar.O = i;
                    jxcVar.S = nanoTime;
                    return;
                }
                float f2 = i - jxcVar.O;
                jxcVar.O = i;
                if (!z) {
                    jxcVar.R = 0.0f;
                    jxcVar.S = nanoTime;
                } else if (f2 != 0.0f) {
                    float x = rw6.x((float) (nanoTime - jxcVar.S), 1.0E9f, 0.033333335f, 0.008333334f);
                    jxcVar.S = nanoTime;
                    float f3 = f2 / x;
                    float M = (-(f3 - jxcVar.R)) * gl.M(140.0f);
                    jxcVar.R = f3;
                    if (jxcVar.P == null) {
                        uua uuaVar = new uua(jxcVar, uua.o);
                        jxcVar.P = uuaVar;
                        vua vuaVar = new vua(0.0f);
                        vuaVar.a(0.32f);
                        vuaVar.b(300.0f);
                        uuaVar.m = vuaVar;
                        jxcVar.P.b(new dxc(jxcVar, (byte) 1));
                    }
                    float f4 = psb.f(jxcVar.Q, M, gl.M(1600.0f), -gl.M(1600.0f));
                    jxcVar.Q = f4;
                    uua uuaVar2 = jxcVar.P;
                    uuaVar2.a = f4;
                    uuaVar2.c(0.0f);
                }
                if (f2 != 0.0f) {
                    jxcVar.V = Math.max(-720.0f, Math.min(720.0f, jxcVar.V - (f2 * 300.0f)));
                    if (!jxcVar.a0 && jxcVar.n) {
                        jxcVar.a0 = true;
                        jxcVar.W = 0L;
                        Choreographer.getInstance().postFrameCallback(jxcVar.b0);
                    }
                }
            }
        }
    }

    public final void L() {
        if (this.b >= this.b0.size() - 2) {
            b bVar = this.c0;
            if (!bVar.l && !bVar.i) {
                bVar.i();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        Rect rect = this.e0;
        canvas.clipRect(rect.left, -getHeight(), getWidth() - rect.right, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.W = true;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.W = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final float getAvailableTranslationX() {
        int measuredWidth = getMeasuredWidth();
        Rect rect = this.e0;
        return Math.max(1, (measuredWidth - rect.left) - rect.right);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.d0).b(this.a0, or7.d4);
        L();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.d0).n(this.a0, or7.d4);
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
                measuredHeight = gl.V1(Utilities.i(Math.abs(view.getTranslationX()) / getAvailableTranslationX(), 1.0f, 0.0f), measuredHeight, view2.getMeasuredHeight());
            }
            i2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void r(View view, View view2, int i, int i2) {
        requestLayout();
        View childAt = ((FrameLayout) view).getChildAt(0);
        if (childAt != null && (childAt.getTag() instanceof Runnable)) {
            ((Runnable) childAt.getTag()).run();
        }
        L();
        h31 h31Var = h31.x;
        if (h31Var != null) {
            h31Var.c(0L, false);
        }
    }

    @Override
    public final void v(boolean z) {
        requestLayout();
        View view = this.f0[0];
        if (view != null) {
            view.invalidate();
        }
    }
}
