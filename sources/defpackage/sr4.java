package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import java.util.ArrayList;
public class sr4 extends ScrollView {
    public final int a;
    public final ej6 b;
    public final ArrayList c;
    public final rr4 d;
    public int e;
    public pr4 f;
    public boolean h;
    public int n;

    public sr4(Context context, int i) {
        super(context);
        this.b = new ej6();
        this.c = new ArrayList();
        this.a = i;
        rr4 rr4Var = new rr4(this, context);
        this.d = rr4Var;
        setVerticalScrollBarEnabled(false);
        addView(rr4Var, que.c(-2.0f, -1));
    }

    public void a(xd5 xd5Var) {
        rr4 rr4Var = this.d;
        ArrayList arrayList = rr4Var.c;
        sr4 sr4Var = rr4Var.r;
        sr4Var.c.add(xd5Var);
        if (!xd5Var.d) {
            sr4Var.b.k(xd5Var.getUid(), xd5Var);
        }
        AnimatorSet animatorSet = rr4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            rr4Var.a.setupEndValues();
            rr4Var.a.cancel();
        }
        rr4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        rr4Var.a = animatorSet2;
        animatorSet2.addListener(new qr4(rr4Var, (byte) 1));
        rr4Var.a.setDuration(150L);
        rr4Var.d = xd5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(rr4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(rr4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(rr4Var.d, View.ALPHA, 0.0f, 1.0f));
        rr4Var.addView(xd5Var);
    }

    public void b() {
        rr4 rr4Var = this.d;
        ArrayList arrayList = rr4Var.c;
        sr4 sr4Var = rr4Var.r;
        sr4Var.h = true;
        ArrayList arrayList2 = sr4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = rr4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((xd5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = rr4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            rr4Var.a.setupEndValues();
            rr4Var.a.cancel();
        }
        rr4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        rr4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(rr4Var, arrayList3, (byte) 23));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            xd5 xd5Var = (xd5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(xd5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(xd5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(xd5Var, View.ALPHA, 1.0f, 0.0f));
        }
        rr4Var.requestLayout();
    }

    public void c(xd5 xd5Var) {
        rr4 rr4Var = this.d;
        ArrayList arrayList = rr4Var.e;
        ArrayList arrayList2 = rr4Var.c;
        sr4 sr4Var = rr4Var.r;
        sr4Var.h = true;
        if (!xd5Var.d) {
            sr4Var.b.l(xd5Var.getUid());
        }
        sr4Var.c.remove(xd5Var);
        xd5Var.setOnClickListener(null);
        AnimatorSet animatorSet = rr4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            rr4Var.a.cancel();
        }
        rr4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        rr4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(rr4Var, xd5Var, (byte) 22));
        rr4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(xd5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(xd5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(xd5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(xd5Var, View.ALPHA, 1.0f, 0.0f));
        rr4Var.requestLayout();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float f = this.e;
        float y = motionEvent.getY();
        if (action == 0 && y > f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public ViewGroup getSpansContainer() {
        return this.d;
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.h) {
            this.h = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = ck9.w(20.0f, this.n, rect.top);
        rect.bottom = ck9.w(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(pr4 pr4Var) {
        this.f = pr4Var;
    }
}
