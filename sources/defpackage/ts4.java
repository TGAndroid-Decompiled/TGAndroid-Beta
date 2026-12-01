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
public class ts4 extends ScrollView {
    public final int a;
    public final fl6 b;
    public final ArrayList c;
    public final ss4 d;
    public int e;
    public qs4 f;
    public boolean h;
    public int n;

    public ts4(Context context, int i) {
        super(context);
        this.b = new fl6();
        this.c = new ArrayList();
        this.a = i;
        ss4 ss4Var = new ss4(this, context);
        this.d = ss4Var;
        setVerticalScrollBarEnabled(false);
        addView(ss4Var, rxe.c(-2.0f, -1));
    }

    public void a(zf5 zf5Var) {
        ss4 ss4Var = this.d;
        ArrayList arrayList = ss4Var.c;
        ts4 ts4Var = ss4Var.r;
        ts4Var.c.add(zf5Var);
        if (!zf5Var.d) {
            ts4Var.b.k(zf5Var.getUid(), zf5Var);
        }
        AnimatorSet animatorSet = ss4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ss4Var.a.setupEndValues();
            ss4Var.a.cancel();
        }
        ss4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ss4Var.a = animatorSet2;
        animatorSet2.addListener(new rs4(ss4Var, (byte) 1));
        ss4Var.a.setDuration(150L);
        ss4Var.d = zf5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(ss4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ss4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ss4Var.d, View.ALPHA, 0.0f, 1.0f));
        ss4Var.addView(zf5Var);
    }

    public void b() {
        ss4 ss4Var = this.d;
        ArrayList arrayList = ss4Var.c;
        ts4 ts4Var = ss4Var.r;
        ts4Var.h = true;
        ArrayList arrayList2 = ts4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = ss4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((zf5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = ss4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ss4Var.a.setupEndValues();
            ss4Var.a.cancel();
        }
        ss4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ss4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(ss4Var, arrayList3, (byte) 23));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            zf5 zf5Var = (zf5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(zf5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(zf5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(zf5Var, View.ALPHA, 1.0f, 0.0f));
        }
        ss4Var.requestLayout();
    }

    public void c(zf5 zf5Var) {
        ss4 ss4Var = this.d;
        ArrayList arrayList = ss4Var.e;
        ArrayList arrayList2 = ss4Var.c;
        ts4 ts4Var = ss4Var.r;
        ts4Var.h = true;
        if (!zf5Var.d) {
            ts4Var.b.l(zf5Var.getUid());
        }
        ts4Var.c.remove(zf5Var);
        zf5Var.setOnClickListener(null);
        AnimatorSet animatorSet = ss4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ss4Var.a.cancel();
        }
        ss4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ss4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(ss4Var, zf5Var, (byte) 22));
        ss4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(zf5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(zf5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(zf5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(zf5Var, View.ALPHA, 1.0f, 0.0f));
        ss4Var.requestLayout();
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
        rect.top = jm9.v(20.0f, this.n, rect.top);
        rect.bottom = jm9.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(qs4 qs4Var) {
        this.f = qs4Var;
    }
}
