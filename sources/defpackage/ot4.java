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
public class ot4 extends ScrollView {
    public final int a;
    public final bm6 b;
    public final ArrayList c;
    public final nt4 d;
    public int e;
    public lt4 f;
    public boolean h;
    public int n;

    public ot4(Context context, int i) {
        super(context);
        this.b = new bm6();
        this.c = new ArrayList();
        this.a = i;
        nt4 nt4Var = new nt4(this, context);
        this.d = nt4Var;
        setVerticalScrollBarEnabled(false);
        addView(nt4Var, sye.c(-2.0f, -1));
    }

    public void a(vg5 vg5Var) {
        nt4 nt4Var = this.d;
        ArrayList arrayList = nt4Var.c;
        ot4 ot4Var = nt4Var.r;
        ot4Var.c.add(vg5Var);
        if (!vg5Var.d) {
            ot4Var.b.k(vg5Var.getUid(), vg5Var);
        }
        AnimatorSet animatorSet = nt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            nt4Var.a.setupEndValues();
            nt4Var.a.cancel();
        }
        nt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        nt4Var.a = animatorSet2;
        animatorSet2.addListener(new mt4(nt4Var, (byte) 1));
        nt4Var.a.setDuration(150L);
        nt4Var.d = vg5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(nt4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(nt4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(nt4Var.d, View.ALPHA, 0.0f, 1.0f));
        nt4Var.addView(vg5Var);
    }

    public void b() {
        nt4 nt4Var = this.d;
        ArrayList arrayList = nt4Var.c;
        ot4 ot4Var = nt4Var.r;
        ot4Var.h = true;
        ArrayList arrayList2 = ot4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = nt4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((vg5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = nt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            nt4Var.a.setupEndValues();
            nt4Var.a.cancel();
        }
        nt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        nt4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(nt4Var, arrayList3, (byte) 23));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            vg5 vg5Var = (vg5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(vg5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(vg5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(vg5Var, View.ALPHA, 1.0f, 0.0f));
        }
        nt4Var.requestLayout();
    }

    public void c(vg5 vg5Var) {
        nt4 nt4Var = this.d;
        ArrayList arrayList = nt4Var.e;
        ArrayList arrayList2 = nt4Var.c;
        ot4 ot4Var = nt4Var.r;
        ot4Var.h = true;
        if (!vg5Var.d) {
            ot4Var.b.l(vg5Var.getUid());
        }
        ot4Var.c.remove(vg5Var);
        vg5Var.setOnClickListener(null);
        AnimatorSet animatorSet = nt4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            nt4Var.a.cancel();
        }
        nt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        nt4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(nt4Var, vg5Var, (byte) 22));
        nt4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(vg5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(vg5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(vg5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(vg5Var, View.ALPHA, 1.0f, 0.0f));
        nt4Var.requestLayout();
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
        rect.top = ep9.v(20.0f, this.n, rect.top);
        rect.bottom = ep9.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(lt4 lt4Var) {
        this.f = lt4Var;
    }
}
