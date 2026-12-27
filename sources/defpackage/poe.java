package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
public class poe extends ViewGroup {
    public static final int[] w0 = {16842931};
    public static final r77 x0 = new r77((byte) 10);
    public static final pl3 y0 = new pl3((byte) 5);
    public static final r77 z0 = new r77((byte) 11);
    public int H;
    public int I;
    public float J;
    public float K;
    public int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public boolean R;
    public final int S;
    public int T;
    public final int U;
    public float V;
    public float W;
    public int a;
    public float a0;
    public final ArrayList b;
    public float b0;
    public final loe c;
    public int c0;
    public final Rect d;
    public VelocityTracker d0;
    public ib8 e;
    public final int e0;
    public int f;
    public final int f0;
    public final int g0;
    public int h;
    public final int h0;
    public boolean i0;
    public EdgeEffect j0;
    public EdgeEffect k0;
    public boolean l0;
    public boolean m0;
    public Parcelable n;
    public int n0;
    public ArrayList o0;
    public noe p0;
    public qha q0;
    public Scroller r;
    public byte r0;
    public boolean s;
    public byte s0;
    public ArrayList t0;
    public final d3b u0;
    public int v0;
    public n93 w;
    public int x;
    public Drawable y;

    public poe(Context context) {
        super(context);
        this.b = new ArrayList();
        this.c = new Object();
        this.d = new Rect();
        this.h = -1;
        this.n = null;
        this.J = -3.4028235E38f;
        this.K = Float.MAX_VALUE;
        this.P = 1;
        this.c0 = -1;
        this.l0 = true;
        this.u0 = new d3b(this, (byte) 14);
        this.v0 = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.r = new Scroller(context2, y0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.U = viewConfiguration.getScaledPagingTouchSlop();
        this.e0 = (int) (400.0f * f);
        this.f0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.j0 = new EdgeEffect(context2);
        this.k0 = new EdgeEffect(context2);
        this.g0 = (int) (25.0f * f);
        this.h0 = (int) (2.0f * f);
        this.S = (int) (f * 16.0f);
        sne.l(this, new qp9(this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        kne.i(this, new x5b(this));
    }

    public static boolean d(int i, int i2, int i3, View view, boolean z) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && d(i, i5 - childAt.getLeft(), i4 - childAt.getTop(), childAt, true)) {
                    break;
                }
            }
        }
        if (z && view.canScrollHorizontally(-i)) {
            return true;
        }
        return false;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.N != z) {
            this.N = z;
        }
    }

    public final loe a(int i, int i2) {
        ?? obj = new Object();
        obj.b = i;
        obj.a = this.e.e(this, i);
        this.e.getClass();
        obj.d = 1.0f;
        ArrayList arrayList = this.b;
        if (i2 >= 0 && i2 < arrayList.size()) {
            arrayList.add(i2, obj);
            return obj;
        }
        arrayList.add(obj);
        return obj;
    }

    @Override
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        loe k;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (k = k(childAt)) != null && k.b == this.f) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override
    public final void addTouchables(ArrayList arrayList) {
        loe k;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (k = k(childAt)) != null && k.b == this.f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        boolean z;
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        moe moeVar = (moe) layoutParams;
        boolean z2 = moeVar.a;
        if (view.getClass().getAnnotation(koe.class) != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = z2 | z;
        moeVar.a = z3;
        if (this.M) {
            if (!z3) {
                moeVar.d = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            dld.b("Cannot add pager decor view during layout");
            return;
        }
        super.addView(view, i, layoutParams);
    }

    public final void b(noe noeVar) {
        ArrayList arrayList = this.o0;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.o0 = arrayList;
        }
        arrayList.add(noeVar);
    }

    public final boolean c(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poe.c(int):boolean");
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        if (this.e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            if (scrollX <= ((int) (clientWidth * this.J))) {
                return false;
            }
            return true;
        } else if (i <= 0 || scrollX >= ((int) (clientWidth * this.K))) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof moe) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override
    public final void computeScroll() {
        this.s = true;
        if (!this.r.isFinished() && this.r.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.r.getCurrX();
            int currY = this.r.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!q(currX)) {
                    this.r.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            WeakHashMap weakHashMap = sne.a;
            postInvalidateOnAnimation();
            return;
        }
        e(true);
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poe.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        loe k;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (k = k(childAt)) != null && k.b == this.f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void draw(Canvas canvas) {
        ib8 ib8Var;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (ib8Var = this.e) == null || ib8Var.b() <= 1)) {
            this.j0.finish();
            this.k0.finish();
        } else {
            if (!this.j0.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.J * width);
                this.j0.setSize(height, width);
                z = this.j0.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.k0.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.K + 1.0f)) * width2);
                this.k0.setSize(height2, width2);
                z |= this.k0.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
        if (z) {
            WeakHashMap weakHashMap = sne.a;
            postInvalidateOnAnimation();
        }
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.y;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public final void e(boolean z) {
        boolean z2;
        if (this.v0 == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.r.isFinished()) {
                this.r.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.r.getCurrX();
                int currY = this.r.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        q(currX);
                    }
                }
            }
        }
        this.O = false;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            loe loeVar = (loe) arrayList.get(i);
            if (loeVar.c) {
                loeVar.c = false;
                z2 = true;
            }
            i++;
        }
        if (z2) {
            d3b d3bVar = this.u0;
            if (z) {
                WeakHashMap weakHashMap = sne.a;
                postOnAnimation(d3bVar);
                return;
            }
            d3bVar.run();
        }
    }

    public final void f() {
        boolean z;
        int b = this.e.b();
        this.a = b;
        ArrayList arrayList = this.b;
        if (arrayList.size() < (this.P << 1) + 1 && arrayList.size() < b) {
            z = true;
        } else {
            z = false;
        }
        int i = this.f;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < arrayList.size()) {
            loe loeVar = (loe) arrayList.get(i2);
            int c = this.e.c(loeVar.a);
            if (c != -1) {
                if (c == -2) {
                    arrayList.remove(i2);
                    i2--;
                    if (!z2) {
                        this.e.getClass();
                        z2 = true;
                    }
                    this.e.a(this, loeVar.a);
                    int i3 = this.f;
                    if (i3 == loeVar.b) {
                        i = Math.max(0, Math.min(i3, b - 1));
                    }
                } else {
                    int i4 = loeVar.b;
                    if (i4 != c) {
                        if (i4 == this.f) {
                            i = c;
                        }
                        loeVar.b = c;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.e.getClass();
        }
        Collections.sort(arrayList, x0);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                moe moeVar = (moe) getChildAt(i5).getLayoutParams();
                if (!moeVar.a) {
                    moeVar.c = 0.0f;
                }
            }
            y(i, 0, false, true);
            requestLayout();
        }
    }

    public final int g(int i, int i2, float f, int i3) {
        float f2;
        if (Math.abs(i3) > this.g0 && Math.abs(i2) > this.e0) {
            if (i2 <= 0) {
                i++;
            }
        } else {
            if (i >= this.f) {
                f2 = 0.4f;
            } else {
                f2 = 0.6f;
            }
            i += (int) (f + f2);
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() > 0) {
            return Math.max(((loe) arrayList.get(0)).b, Math.min(i, ((loe) w50.g(1, arrayList)).b));
        }
        return i;
    }

    @Override
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ?? layoutParams = new ViewGroup.LayoutParams(-1, -1);
        layoutParams.c = 0.0f;
        return layoutParams;
    }

    @Override
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? layoutParams = new ViewGroup.LayoutParams(context, attributeSet);
        layoutParams.c = 0.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w0);
        layoutParams.b = obtainStyledAttributes.getInteger(0, 48);
        obtainStyledAttributes.recycle();
        return layoutParams;
    }

    public ib8 getAdapter() {
        return this.e;
    }

    @Override
    public final int getChildDrawingOrder(int i, int i2) {
        if (this.s0 == 2) {
            i2 = (i - 1) - i2;
        }
        return ((moe) ((View) this.t0.get(i2)).getLayoutParams()).f;
    }

    public int getCurrentItem() {
        return this.f;
    }

    public int getOffscreenPageLimit() {
        return this.P;
    }

    public int getPageMargin() {
        return this.x;
    }

    public final void h(int i) {
        noe noeVar = this.p0;
        if (noeVar != null) {
            noeVar.a(i);
        }
        ArrayList arrayList = this.o0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                noe noeVar2 = (noe) this.o0.get(i2);
                if (noeVar2 != null) {
                    noeVar2.a(i);
                }
            }
        }
    }

    public final void i() {
        if (this.i0) {
            if (this.e != null) {
                VelocityTracker velocityTracker = this.d0;
                velocityTracker.computeCurrentVelocity(1000, this.f0);
                int xVelocity = (int) velocityTracker.getXVelocity(this.c0);
                this.O = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                loe l = l();
                y(g(l.b, xVelocity, ((scrollX / clientWidth) - l.e) / l.d, (int) (this.V - this.a0)), xVelocity, true, true);
            }
            this.Q = false;
            this.R = false;
            VelocityTracker velocityTracker2 = this.d0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.d0 = null;
            }
            this.i0 = false;
            return;
        }
        dld.b("No fake drag in progress. Call beginFakeDrag first.");
    }

    public final Rect j(View view, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public final loe k(View view) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                loe loeVar = (loe) arrayList.get(i);
                if (this.e.f(view, loeVar.a)) {
                    return loeVar;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final defpackage.loe l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poe.l():loe");
    }

    public final loe m(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 < arrayList.size()) {
                loe loeVar = (loe) arrayList.get(i2);
                if (loeVar.b == i) {
                    return loeVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final void n(float r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poe.n(float, int, int):void");
    }

    public final void o(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.c0) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.V = motionEvent.getX(i);
            this.c0 = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.d0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l0 = true;
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.u0);
        Scroller scroller = this.r;
        if (scroller != null && !scroller.isFinished()) {
            this.r.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int width;
        int i;
        float f;
        ArrayList arrayList;
        int i2;
        super.onDraw(canvas);
        if (this.x > 0 && this.y != null) {
            ArrayList arrayList2 = this.b;
            if (arrayList2.size() > 0 && this.e != null) {
                int scrollX = getScrollX();
                float width2 = getWidth();
                float f2 = this.x / width2;
                int i3 = 0;
                loe loeVar = (loe) arrayList2.get(0);
                float f3 = loeVar.e;
                int size = arrayList2.size();
                int i4 = loeVar.b;
                int i5 = ((loe) arrayList2.get(size - 1)).b;
                while (i4 < i5) {
                    while (true) {
                        i = loeVar.b;
                        if (i4 <= i || i3 >= size) {
                            break;
                        }
                        i3++;
                        loeVar = (loe) arrayList2.get(i3);
                    }
                    if (i4 == i) {
                        float f4 = loeVar.e;
                        float f5 = loeVar.d;
                        f = (f4 + f5) * width2;
                        f3 = f4 + f5 + f2;
                    } else {
                        this.e.getClass();
                        f = (f3 + 1.0f) * width2;
                        f3 = 1.0f + f2 + f3;
                    }
                    if (this.x + f > scrollX) {
                        arrayList = arrayList2;
                        i2 = scrollX;
                        this.y.setBounds(Math.round(f), this.H, Math.round(this.x + f), this.I);
                        this.y.draw(canvas);
                    } else {
                        arrayList = arrayList2;
                        i2 = scrollX;
                    }
                    if (f <= i2 + width) {
                        i4++;
                        arrayList2 = arrayList;
                        scrollX = i2;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        int action = motionEvent.getAction() & 255;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.Q) {
                    return true;
                }
                if (this.R) {
                    return false;
                }
                if (action != 2) {
                    if (action == 6) {
                        o(motionEvent);
                    }
                } else {
                    int i = this.c0;
                    if (i != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float f2 = x - this.V;
                        float abs = Math.abs(f2);
                        float y = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y - this.b0);
                        int i2 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
                        if (i2 != 0) {
                            float f3 = this.V;
                            if ((f3 >= this.T || i2 <= 0) && ((f3 <= getWidth() - this.T || f2 >= 0.0f) && d((int) f2, (int) x, (int) y, this, false))) {
                                this.V = x;
                                this.W = y;
                                this.R = true;
                                return false;
                            }
                        }
                        int i3 = this.U;
                        float f4 = i3;
                        if (abs > f4 && abs * 0.5f > abs2) {
                            this.Q = true;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            setScrollState(1);
                            float f5 = this.a0;
                            float f6 = i3;
                            if (i2 > 0) {
                                f = f5 + f6;
                            } else {
                                f = f5 - f6;
                            }
                            this.V = f;
                            this.W = y;
                            setScrollingCacheEnabled(true);
                        } else if (abs2 > f4) {
                            this.R = true;
                        }
                        if (this.Q && r(x)) {
                            WeakHashMap weakHashMap = sne.a;
                            postInvalidateOnAnimation();
                        }
                    }
                }
            } else {
                float x2 = motionEvent.getX();
                this.a0 = x2;
                this.V = x2;
                float y2 = motionEvent.getY();
                this.b0 = y2;
                this.W = y2;
                this.c0 = motionEvent.getPointerId(0);
                this.R = false;
                this.s = true;
                this.r.computeScrollOffset();
                if (this.v0 == 2 && Math.abs(this.r.getFinalX() - this.r.getCurrX()) > this.h0) {
                    this.r.abortAnimation();
                    this.O = false;
                    s();
                    this.Q = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                } else {
                    e(false);
                    this.Q = false;
                }
            }
            VelocityTracker velocityTracker = this.d0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.d0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            return this.Q;
        }
        v();
        return false;
    }

    @Override
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poe.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        moe moeVar;
        moe moeVar2;
        boolean z;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.T = Math.min(measuredWidth / 10, this.S);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z2 = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (moeVar2 = (moe) childAt.getLayoutParams()) != null && moeVar2.a) {
                int i6 = moeVar2.b;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                if (i8 != 48 && i8 != 80) {
                    z = false;
                } else {
                    z = true;
                }
                if (i7 != 3 && i7 != 5) {
                    z2 = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else if (z2) {
                    i3 = 1073741824;
                } else {
                    i3 = Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) moeVar2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) moeVar2).height;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = measuredHeight;
                    }
                } else {
                    i11 = measuredHeight;
                    i5 = i3;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.L = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.M = true;
        s();
        this.M = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((moeVar = (moe) childAt2.getLayoutParams()) == null || !moeVar.a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * moeVar.c), 1073741824), this.L);
            }
        }
    }

    @Override
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        loe k;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (k = k(childAt)) != null && k.b == this.f && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ooe)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ooe ooeVar = (ooe) parcelable;
        super.onRestoreInstanceState(ooeVar.a);
        if (this.e != null) {
            y(ooeVar.c, 0, false, true);
            return;
        }
        this.h = ooeVar.c;
        this.n = ooeVar.d;
    }

    @Override
    public final Parcelable onSaveInstanceState() {
        ?? w1Var = new w1(super.onSaveInstanceState());
        w1Var.c = this.f;
        if (this.e != null) {
            w1Var.d = null;
        }
        return w1Var;
    }

    @Override
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.x;
            u(i, i3, i5, i5);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ib8 ib8Var;
        float f;
        if (!this.i0) {
            boolean z = false;
            if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (ib8Var = this.e) == null || ib8Var.b() == 0) {
                return false;
            }
            VelocityTracker velocityTracker = this.d0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.d0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            int action = motionEvent.getAction() & 255;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            if (action != 5) {
                                if (action == 6) {
                                    o(motionEvent);
                                    this.V = motionEvent.getX(motionEvent.findPointerIndex(this.c0));
                                }
                            } else {
                                int actionIndex = motionEvent.getActionIndex();
                                this.V = motionEvent.getX(actionIndex);
                                this.c0 = motionEvent.getPointerId(actionIndex);
                            }
                        } else if (this.Q) {
                            w(this.f, 0, true, false);
                            z = v();
                        }
                    } else {
                        if (!this.Q) {
                            int findPointerIndex = motionEvent.findPointerIndex(this.c0);
                            if (findPointerIndex == -1) {
                                z = v();
                            } else {
                                float x = motionEvent.getX(findPointerIndex);
                                float abs = Math.abs(x - this.V);
                                float y = motionEvent.getY(findPointerIndex);
                                float abs2 = Math.abs(y - this.W);
                                int i = this.U;
                                if (abs > i && abs > abs2) {
                                    this.Q = true;
                                    ViewParent parent = getParent();
                                    if (parent != null) {
                                        parent.requestDisallowInterceptTouchEvent(true);
                                    }
                                    float f2 = this.a0;
                                    if (x - f2 > 0.0f) {
                                        f = f2 + i;
                                    } else {
                                        f = f2 - i;
                                    }
                                    this.V = f;
                                    this.W = y;
                                    setScrollState(1);
                                    setScrollingCacheEnabled(true);
                                    ViewParent parent2 = getParent();
                                    if (parent2 != null) {
                                        parent2.requestDisallowInterceptTouchEvent(true);
                                    }
                                }
                            }
                        }
                        if (this.Q) {
                            z = r(motionEvent.getX(motionEvent.findPointerIndex(this.c0)));
                        }
                    }
                } else if (this.Q) {
                    VelocityTracker velocityTracker2 = this.d0;
                    velocityTracker2.computeCurrentVelocity(1000, this.f0);
                    int xVelocity = (int) velocityTracker2.getXVelocity(this.c0);
                    this.O = true;
                    int clientWidth = getClientWidth();
                    int scrollX = getScrollX();
                    loe l = l();
                    float f3 = clientWidth;
                    y(g(l.b, xVelocity, ((scrollX / f3) - l.e) / (l.d + (this.x / f3)), (int) (motionEvent.getX(motionEvent.findPointerIndex(this.c0)) - this.a0)), xVelocity, true, true);
                    z = v();
                }
            } else {
                this.r.abortAnimation();
                this.O = false;
                s();
                float x2 = motionEvent.getX();
                this.a0 = x2;
                this.V = x2;
                float y2 = motionEvent.getY();
                this.b0 = y2;
                this.W = y2;
                this.c0 = motionEvent.getPointerId(0);
            }
            if (z) {
                WeakHashMap weakHashMap = sne.a;
                postInvalidateOnAnimation();
            }
        }
        return true;
    }

    public final boolean p() {
        ib8 ib8Var = this.e;
        if (ib8Var != null && this.f < ib8Var.b() - 1) {
            x(this.f + 1, true);
            return true;
        }
        return false;
    }

    public final boolean q(int i) {
        if (this.b.size() == 0) {
            if (!this.l0) {
                this.m0 = false;
                n(0.0f, 0, 0);
                if (!this.m0) {
                    dld.b("onPageScrolled did not call superclass implementation");
                    return false;
                }
            }
            return false;
        }
        loe l = l();
        int clientWidth = getClientWidth();
        int i2 = this.x;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = l.b;
        float f2 = ((i / f) - l.e) / (l.d + (i2 / f));
        this.m0 = false;
        n(f2, i4, (int) (i3 * f2));
        if (this.m0) {
            return true;
        }
        dld.b("onPageScrolled did not call superclass implementation");
        return false;
    }

    public final boolean r(float f) {
        boolean z;
        boolean z2;
        float f2 = this.V - f;
        this.V = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.J * clientWidth;
        float f4 = this.K * clientWidth;
        ArrayList arrayList = this.b;
        boolean z3 = false;
        loe loeVar = (loe) arrayList.get(0);
        loe loeVar2 = (loe) w50.g(1, arrayList);
        if (loeVar.b != 0) {
            f3 = loeVar.e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (loeVar2.b != this.e.b() - 1) {
            f4 = loeVar2.e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.j0.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.k0.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.V = (scrollX - i) + this.V;
        scrollTo(i, getScrollY());
        q(i);
        return z3;
    }

    @Override
    public final void removeView(View view) {
        if (this.M) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final void s() {
        t(this.f);
    }

    public void setAdapter(ib8 ib8Var) {
        ArrayList arrayList = this.b;
        ib8 ib8Var2 = this.e;
        if (ib8Var2 != null) {
            synchronized (ib8Var2) {
                ib8Var2.b = null;
            }
            this.e.getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                loe loeVar = (loe) arrayList.get(i);
                ib8 ib8Var3 = this.e;
                int i2 = loeVar.b;
                ib8Var3.a(this, loeVar.a);
            }
            this.e.getClass();
            arrayList.clear();
            int i3 = 0;
            while (i3 < getChildCount()) {
                if (!((moe) getChildAt(i3).getLayoutParams()).a) {
                    removeViewAt(i3);
                    i3--;
                }
                i3++;
            }
            this.f = 0;
            scrollTo(0, 0);
        }
        this.e = ib8Var;
        this.a = 0;
        if (ib8Var != null) {
            n93 n93Var = this.w;
            if (n93Var == null) {
                n93Var = new n93(this, (byte) 3);
                this.w = n93Var;
            }
            this.e.i(n93Var);
            this.O = false;
            boolean z = this.l0;
            this.l0 = true;
            this.a = this.e.b();
            if (this.h >= 0) {
                this.e.getClass();
                y(this.h, 0, false, true);
                this.h = -1;
                this.n = null;
            } else if (!z) {
                s();
            } else {
                requestLayout();
            }
        }
    }

    public void setCurrentItem(int i) {
        this.O = false;
        y(i, 0, !this.l0, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.P) {
            this.P = i;
            s();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(noe noeVar) {
        this.p0 = noeVar;
    }

    public void setPageMargin(int i) {
        int i2 = this.x;
        this.x = i;
        int width = getWidth();
        u(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        this.y = drawable;
        if (drawable != null) {
            refreshDrawableState();
            z = false;
        } else {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public void setScrollState(int i) {
        boolean z;
        byte b;
        if (this.v0 != i) {
            this.v0 = i;
            if (this.q0 != null) {
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    if (z) {
                        b = this.r0;
                    } else {
                        b = 0;
                    }
                    getChildAt(i2).setLayerType(b, null);
                }
            }
            noe noeVar = this.p0;
            if (noeVar != null) {
                noeVar.c(i);
            }
            ArrayList arrayList = this.o0;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    noe noeVar2 = (noe) this.o0.get(i3);
                    if (noeVar2 != null) {
                        noeVar2.c(i);
                    }
                }
            }
        }
    }

    public final void t(int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poe.t(int):void");
    }

    public final void u(int i, int i2, int i3, int i4) {
        float f;
        if (i2 > 0 && !this.b.isEmpty()) {
            if (!this.r.isFinished()) {
                this.r.setFinalX(getCurrentItem() * getClientWidth());
                return;
            }
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
            return;
        }
        loe m = m(this.f);
        if (m != null) {
            f = Math.min(m.e, this.K);
        } else {
            f = 0.0f;
        }
        int paddingLeft = (int) (f * ((i - getPaddingLeft()) - getPaddingRight()));
        if (paddingLeft != getScrollX()) {
            e(false);
            scrollTo(paddingLeft, getScrollY());
        }
    }

    public final boolean v() {
        this.c0 = -1;
        this.Q = false;
        this.R = false;
        VelocityTracker velocityTracker = this.d0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.d0 = null;
        }
        this.j0.onRelease();
        this.k0.onRelease();
        if (!this.j0.isFinished() && !this.k0.isFinished()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.y) {
            return false;
        }
        return true;
    }

    public final void w(int i, int i2, boolean z, boolean z2) {
        int i3;
        int scrollX;
        int abs;
        loe m = m(i);
        if (m != null) {
            i3 = (int) (Math.max(this.J, Math.min(m.e, this.K)) * getClientWidth());
        } else {
            i3 = 0;
        }
        if (z) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                Scroller scroller = this.r;
                if (scroller != null && !scroller.isFinished()) {
                    boolean z3 = this.s;
                    Scroller scroller2 = this.r;
                    if (z3) {
                        scrollX = scroller2.getCurrX();
                    } else {
                        scrollX = scroller2.getStartX();
                    }
                    this.r.abortAnimation();
                    setScrollingCacheEnabled(false);
                } else {
                    scrollX = getScrollX();
                }
                int i4 = scrollX;
                int scrollY = getScrollY();
                int i5 = i3 - i4;
                int i6 = 0 - scrollY;
                if (i5 == 0 && i6 == 0) {
                    e(false);
                    s();
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientWidth = getClientWidth();
                    int i7 = clientWidth / 2;
                    float f = clientWidth;
                    float f2 = i7;
                    float sin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i5) * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                    int abs2 = Math.abs(i2);
                    if (abs2 > 0) {
                        abs = Math.round(Math.abs(sin / abs2) * 1000.0f) << 2;
                    } else {
                        this.e.getClass();
                        abs = (int) (((Math.abs(i5) / ((f * 1.0f) + this.x)) + 1.0f) * 100.0f);
                    }
                    int min = Math.min(abs, 600);
                    this.s = false;
                    this.r.startScroll(i4, scrollY, i5, i6, min);
                    WeakHashMap weakHashMap = sne.a;
                    postInvalidateOnAnimation();
                }
            }
            if (z2) {
                h(i);
                return;
            }
            return;
        }
        if (z2) {
            h(i);
        }
        e(false);
        scrollTo(i3, 0);
        q(i3);
    }

    public void x(int i, boolean z) {
        this.O = false;
        y(i, 0, z, false);
    }

    public final void y(int i, int i2, boolean z, boolean z2) {
        ib8 ib8Var = this.e;
        boolean z3 = false;
        if (ib8Var != null && ib8Var.b() > 0) {
            ArrayList arrayList = this.b;
            if (!z2 && this.f == i && arrayList.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.e.b()) {
                i = this.e.b() - 1;
            }
            int i3 = this.P;
            int i4 = this.f;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((loe) arrayList.get(i5)).c = true;
                }
            }
            if (this.f != i) {
                z3 = true;
            }
            if (this.l0) {
                this.f = i;
                if (z3) {
                    h(i);
                }
                requestLayout();
                return;
            }
            t(i);
            w(i, i2, z, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public final void z() {
        if (this.s0 != 0) {
            ArrayList arrayList = this.t0;
            if (arrayList == null) {
                this.t0 = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.t0.add(getChildAt(i));
            }
            Collections.sort(this.t0, z0);
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getDrawable(i));
    }

    @Override
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }
}
