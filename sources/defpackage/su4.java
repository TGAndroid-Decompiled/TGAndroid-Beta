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
    public final to6 b;
    public final ArrayList c;
    public final ru4 d;
    public int e;
    public pu4 f;
    public boolean h;
    public int n;

    public su4(Context context, int i) {
        super(context);
        this.b = new to6();
        this.c = new ArrayList();
        this.a = i;
        ru4 ru4Var = new ru4(this, context);
        this.d = ru4Var;
        setVerticalScrollBarEnabled(false);
        addView(ru4Var, h3f.c(-2.0f, -1));
    }

    public void a(ij5 ij5Var) {
        ru4 ru4Var = this.d;
        ArrayList arrayList = ru4Var.c;
        su4 su4Var = ru4Var.r;
        su4Var.c.add(ij5Var);
        if (!ij5Var.d) {
            su4Var.b.k(ij5Var.getUid(), ij5Var);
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
        ru4Var.d = ij5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(ru4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ru4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ru4Var.d, View.ALPHA, 0.0f, 1.0f));
        ru4Var.addView(ij5Var);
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
            ((ij5) arrayList3.get(i)).setOnClickListener(null);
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
            ij5 ij5Var = (ij5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(ij5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ij5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ij5Var, View.ALPHA, 1.0f, 0.0f));
        }
        ru4Var.requestLayout();
    }

    public void c(ij5 ij5Var) {
        ru4 ru4Var = this.d;
        ArrayList arrayList = ru4Var.e;
        ArrayList arrayList2 = ru4Var.c;
        su4 su4Var = ru4Var.r;
        su4Var.h = true;
        if (!ij5Var.d) {
            su4Var.b.l(ij5Var.getUid());
        }
        su4Var.c.remove(ij5Var);
        ij5Var.setOnClickListener(null);
        AnimatorSet animatorSet = ru4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ru4Var.a.cancel();
        }
        ru4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ru4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(ru4Var, ij5Var, (byte) 24));
        ru4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(ij5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(ij5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ij5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ij5Var, View.ALPHA, 1.0f, 0.0f));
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
        rect.top = ps9.v(20.0f, this.n, rect.top);
        rect.bottom = ps9.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(pu4 pu4Var) {
        this.f = pu4Var;
    }
}
