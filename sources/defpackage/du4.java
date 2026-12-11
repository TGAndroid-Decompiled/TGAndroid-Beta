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
public class du4 extends ScrollView {
    public final int a;
    public final vn6 b;
    public final ArrayList c;
    public final cu4 d;
    public int e;
    public au4 f;
    public boolean h;
    public int n;

    public du4(Context context, int i) {
        super(context);
        this.b = new vn6();
        this.c = new ArrayList();
        this.a = i;
        cu4 cu4Var = new cu4(this, context);
        this.d = cu4Var;
        setVerticalScrollBarEnabled(false);
        addView(cu4Var, b1f.c(-2.0f, -1));
    }

    public void a(li5 li5Var) {
        cu4 cu4Var = this.d;
        ArrayList arrayList = cu4Var.c;
        du4 du4Var = cu4Var.r;
        du4Var.c.add(li5Var);
        if (!li5Var.d) {
            du4Var.b.k(li5Var.getUid(), li5Var);
        }
        AnimatorSet animatorSet = cu4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            cu4Var.a.setupEndValues();
            cu4Var.a.cancel();
        }
        cu4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        cu4Var.a = animatorSet2;
        animatorSet2.addListener(new bu4(cu4Var, (byte) 1));
        cu4Var.a.setDuration(150L);
        cu4Var.d = li5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(cu4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(cu4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(cu4Var.d, View.ALPHA, 0.0f, 1.0f));
        cu4Var.addView(li5Var);
    }

    public void b() {
        cu4 cu4Var = this.d;
        ArrayList arrayList = cu4Var.c;
        du4 du4Var = cu4Var.r;
        du4Var.h = true;
        ArrayList arrayList2 = du4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = cu4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((li5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = cu4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            cu4Var.a.setupEndValues();
            cu4Var.a.cancel();
        }
        cu4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        cu4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(cu4Var, arrayList3, (byte) 24));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            li5 li5Var = (li5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(li5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(li5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(li5Var, View.ALPHA, 1.0f, 0.0f));
        }
        cu4Var.requestLayout();
    }

    public void c(li5 li5Var) {
        cu4 cu4Var = this.d;
        ArrayList arrayList = cu4Var.e;
        ArrayList arrayList2 = cu4Var.c;
        du4 du4Var = cu4Var.r;
        du4Var.h = true;
        if (!li5Var.d) {
            du4Var.b.l(li5Var.getUid());
        }
        du4Var.c.remove(li5Var);
        li5Var.setOnClickListener(null);
        AnimatorSet animatorSet = cu4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            cu4Var.a.cancel();
        }
        cu4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        cu4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(cu4Var, li5Var, (byte) 23));
        cu4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(li5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(li5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(li5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(li5Var, View.ALPHA, 1.0f, 0.0f));
        cu4Var.requestLayout();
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
        rect.top = gp9.w(20.0f, this.n, rect.top);
        rect.bottom = gp9.w(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(au4 au4Var) {
        this.f = au4Var;
    }
}
