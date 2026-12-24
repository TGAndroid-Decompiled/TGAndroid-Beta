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
public class su4 extends ScrollView {
    public final int a;
    public final kp6 b;
    public final ArrayList c;
    public final ru4 d;
    public int e;
    public pu4 f;
    public boolean h;
    public int n;

    public su4(Context context, int i) {
        super(context);
        this.b = new kp6();
        this.c = new ArrayList();
        this.a = i;
        ru4 ru4Var = new ru4(this, context);
        this.d = ru4Var;
        setVerticalScrollBarEnabled(false);
        addView(ru4Var, n6f.c(-2.0f, -1));
    }

    public void a(wj5 wj5Var) {
        ru4 ru4Var = this.d;
        ArrayList arrayList = ru4Var.c;
        su4 su4Var = ru4Var.r;
        su4Var.c.add(wj5Var);
        if (!wj5Var.d) {
            su4Var.b.k(wj5Var.getUid(), wj5Var);
        }
        AnimatorSet animatorSet = ru4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ru4Var.a.setupEndValues();
            ru4Var.a.cancel();
        }
        ru4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ru4Var.a = animatorSet2;
        animatorSet2.addListener(new qu4(ru4Var, (byte) 1));
        ru4Var.a.setDuration(150L);
        ru4Var.d = wj5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(ru4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ru4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ru4Var.d, View.ALPHA, 0.0f, 1.0f));
        ru4Var.addView(wj5Var);
    }

    public void b() {
        ru4 ru4Var = this.d;
        ArrayList arrayList = ru4Var.c;
        su4 su4Var = ru4Var.r;
        su4Var.h = true;
        ArrayList arrayList2 = su4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = ru4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((wj5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = ru4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ru4Var.a.setupEndValues();
            ru4Var.a.cancel();
        }
        ru4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ru4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(ru4Var, arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            wj5 wj5Var = (wj5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(wj5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(wj5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(wj5Var, View.ALPHA, 1.0f, 0.0f));
        }
        ru4Var.requestLayout();
    }

    public void c(wj5 wj5Var) {
        ru4 ru4Var = this.d;
        ArrayList arrayList = ru4Var.e;
        ArrayList arrayList2 = ru4Var.c;
        su4 su4Var = ru4Var.r;
        su4Var.h = true;
        if (!wj5Var.d) {
            su4Var.b.l(wj5Var.getUid());
        }
        su4Var.c.remove(wj5Var);
        wj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = ru4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ru4Var.a.cancel();
        }
        ru4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ru4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(ru4Var, wj5Var, (byte) 24));
        ru4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(wj5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(wj5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(wj5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(wj5Var, View.ALPHA, 1.0f, 0.0f));
        ru4Var.requestLayout();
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
        rect.top = nu9.w(20.0f, this.n, rect.top);
        rect.bottom = nu9.w(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(pu4 pu4Var) {
        this.f = pu4Var;
    }
}
