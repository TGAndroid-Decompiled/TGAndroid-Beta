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
public class nt4 extends ScrollView {
    public final int a;
    public final am6 b;
    public final ArrayList c;
    public final mt4 d;
    public int e;
    public kt4 f;
    public boolean h;
    public int n;

    public nt4(Context context, int i) {
        super(context);
        this.b = new am6();
        this.c = new ArrayList();
        this.a = i;
        mt4 mt4Var = new mt4(this, context);
        this.d = mt4Var;
        setVerticalScrollBarEnabled(false);
        addView(mt4Var, tye.c(-2.0f, -1));
    }

    public void a(ug5 ug5Var) {
        mt4 mt4Var = this.d;
        ArrayList arrayList = mt4Var.c;
        nt4 nt4Var = mt4Var.r;
        nt4Var.c.add(ug5Var);
        if (!ug5Var.d) {
            nt4Var.b.k(ug5Var.getUid(), ug5Var);
        }
        AnimatorSet animatorSet = mt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            mt4Var.a.setupEndValues();
            mt4Var.a.cancel();
        }
        mt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        mt4Var.a = animatorSet2;
        animatorSet2.addListener(new lt4(mt4Var, (byte) 1));
        mt4Var.a.setDuration(150L);
        mt4Var.d = ug5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(mt4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(mt4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(mt4Var.d, View.ALPHA, 0.0f, 1.0f));
        mt4Var.addView(ug5Var);
    }

    public void b() {
        mt4 mt4Var = this.d;
        ArrayList arrayList = mt4Var.c;
        nt4 nt4Var = mt4Var.r;
        nt4Var.h = true;
        ArrayList arrayList2 = nt4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = mt4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((ug5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = mt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            mt4Var.a.setupEndValues();
            mt4Var.a.cancel();
        }
        mt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        mt4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(mt4Var, arrayList3, (byte) 23));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            ug5 ug5Var = (ug5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(ug5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ug5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ug5Var, View.ALPHA, 1.0f, 0.0f));
        }
        mt4Var.requestLayout();
    }

    public void c(ug5 ug5Var) {
        mt4 mt4Var = this.d;
        ArrayList arrayList = mt4Var.e;
        ArrayList arrayList2 = mt4Var.c;
        nt4 nt4Var = mt4Var.r;
        nt4Var.h = true;
        if (!ug5Var.d) {
            nt4Var.b.l(ug5Var.getUid());
        }
        nt4Var.c.remove(ug5Var);
        ug5Var.setOnClickListener(null);
        AnimatorSet animatorSet = mt4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            mt4Var.a.cancel();
        }
        mt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        mt4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(mt4Var, ug5Var, (byte) 22));
        mt4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(ug5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(ug5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ug5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ug5Var, View.ALPHA, 1.0f, 0.0f));
        mt4Var.requestLayout();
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
        rect.top = dn9.w(20.0f, this.n, rect.top);
        rect.bottom = dn9.w(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(kt4 kt4Var) {
        this.f = kt4Var;
    }
}
