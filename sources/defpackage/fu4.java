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
public class fu4 extends ScrollView {
    public final int a;
    public final wn6 b;
    public final ArrayList c;
    public final eu4 d;
    public int e;
    public cu4 f;
    public boolean h;
    public int n;

    public fu4(Context context, int i) {
        super(context);
        this.b = new wn6();
        this.c = new ArrayList();
        this.a = i;
        eu4 eu4Var = new eu4(this, context);
        this.d = eu4Var;
        setVerticalScrollBarEnabled(false);
        addView(eu4Var, k1f.c(-2.0f, -1));
    }

    public void a(mi5 mi5Var) {
        eu4 eu4Var = this.d;
        ArrayList arrayList = eu4Var.c;
        fu4 fu4Var = eu4Var.r;
        fu4Var.c.add(mi5Var);
        if (!mi5Var.d) {
            fu4Var.b.k(mi5Var.getUid(), mi5Var);
        }
        AnimatorSet animatorSet = eu4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            eu4Var.a.setupEndValues();
            eu4Var.a.cancel();
        }
        eu4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        eu4Var.a = animatorSet2;
        animatorSet2.addListener(new du4(eu4Var, (byte) 1));
        eu4Var.a.setDuration(150L);
        eu4Var.d = mi5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(eu4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(eu4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(eu4Var.d, View.ALPHA, 0.0f, 1.0f));
        eu4Var.addView(mi5Var);
    }

    public void b() {
        eu4 eu4Var = this.d;
        ArrayList arrayList = eu4Var.c;
        fu4 fu4Var = eu4Var.r;
        fu4Var.h = true;
        ArrayList arrayList2 = fu4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = eu4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((mi5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = eu4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            eu4Var.a.setupEndValues();
            eu4Var.a.cancel();
        }
        eu4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        eu4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(eu4Var, arrayList3, (byte) 24));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            mi5 mi5Var = (mi5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(mi5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(mi5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(mi5Var, View.ALPHA, 1.0f, 0.0f));
        }
        eu4Var.requestLayout();
    }

    public void c(mi5 mi5Var) {
        eu4 eu4Var = this.d;
        ArrayList arrayList = eu4Var.e;
        ArrayList arrayList2 = eu4Var.c;
        fu4 fu4Var = eu4Var.r;
        fu4Var.h = true;
        if (!mi5Var.d) {
            fu4Var.b.l(mi5Var.getUid());
        }
        fu4Var.c.remove(mi5Var);
        mi5Var.setOnClickListener(null);
        AnimatorSet animatorSet = eu4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            eu4Var.a.cancel();
        }
        eu4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        eu4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(eu4Var, mi5Var, (byte) 23));
        eu4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(mi5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(mi5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(mi5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(mi5Var, View.ALPHA, 1.0f, 0.0f));
        eu4Var.requestLayout();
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
        rect.top = op9.w(20.0f, this.n, rect.top);
        rect.bottom = op9.w(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(cu4 cu4Var) {
        this.f = cu4Var;
    }
}
