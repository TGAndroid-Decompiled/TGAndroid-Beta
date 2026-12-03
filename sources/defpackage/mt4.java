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
public class mt4 extends ScrollView {
    public final int a;
    public final zl6 b;
    public final ArrayList c;
    public final lt4 d;
    public int e;
    public jt4 f;
    public boolean h;
    public int n;

    public mt4(Context context, int i) {
        super(context);
        this.b = new zl6();
        this.c = new ArrayList();
        this.a = i;
        lt4 lt4Var = new lt4(this, context);
        this.d = lt4Var;
        setVerticalScrollBarEnabled(false);
        addView(lt4Var, sye.c(-2.0f, -1));
    }

    public void a(tg5 tg5Var) {
        lt4 lt4Var = this.d;
        ArrayList arrayList = lt4Var.c;
        mt4 mt4Var = lt4Var.r;
        mt4Var.c.add(tg5Var);
        if (!tg5Var.d) {
            mt4Var.b.k(tg5Var.getUid(), tg5Var);
        }
        AnimatorSet animatorSet = lt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            lt4Var.a.setupEndValues();
            lt4Var.a.cancel();
        }
        lt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        lt4Var.a = animatorSet2;
        animatorSet2.addListener(new kt4(lt4Var, (byte) 1));
        lt4Var.a.setDuration(150L);
        lt4Var.d = tg5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(lt4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(lt4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(lt4Var.d, View.ALPHA, 0.0f, 1.0f));
        lt4Var.addView(tg5Var);
    }

    public void b() {
        lt4 lt4Var = this.d;
        ArrayList arrayList = lt4Var.c;
        mt4 mt4Var = lt4Var.r;
        mt4Var.h = true;
        ArrayList arrayList2 = mt4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = lt4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((tg5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = lt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            lt4Var.a.setupEndValues();
            lt4Var.a.cancel();
        }
        lt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        lt4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(lt4Var, arrayList3, (byte) 23));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            tg5 tg5Var = (tg5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(tg5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(tg5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(tg5Var, View.ALPHA, 1.0f, 0.0f));
        }
        lt4Var.requestLayout();
    }

    public void c(tg5 tg5Var) {
        lt4 lt4Var = this.d;
        ArrayList arrayList = lt4Var.e;
        ArrayList arrayList2 = lt4Var.c;
        mt4 mt4Var = lt4Var.r;
        mt4Var.h = true;
        if (!tg5Var.d) {
            mt4Var.b.l(tg5Var.getUid());
        }
        mt4Var.c.remove(tg5Var);
        tg5Var.setOnClickListener(null);
        AnimatorSet animatorSet = lt4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            lt4Var.a.cancel();
        }
        lt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        lt4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(lt4Var, tg5Var, (byte) 22));
        lt4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(tg5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(tg5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(tg5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(tg5Var, View.ALPHA, 1.0f, 0.0f));
        lt4Var.requestLayout();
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
        rect.top = cn9.w(20.0f, this.n, rect.top);
        rect.bottom = cn9.w(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(jt4 jt4Var) {
        this.f = jt4Var;
    }
}
