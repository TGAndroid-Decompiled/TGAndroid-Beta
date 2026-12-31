package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
public final class ku1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final wu1 c;

    public ku1(wu1 wu1Var, Context context) {
        super(context);
        this.c = wu1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        wu1 wu1Var = this.c;
        arrayList.add(wu1Var.d2);
        arrayList.add(wu1Var.E0);
        arrayList.add(wu1Var.d0);
        arrayList.add(wu1Var.d4);
        arrayList.add(wu1Var.b2);
        arrayList.add(wu1Var.q3);
        arrayList.add(wu1Var.e0);
        arrayList.add(wu1Var.C1);
        arrayList.add(wu1Var.Y);
        arrayList.add(wu1Var.k2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wu1 wu1Var = this.c;
        wu1Var.Id = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        wu1Var.Id = false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        wu1 wu1Var = this.c;
        wu1Var.Id = true;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view.getVisibility() == 0) {
                view.setVisibility(8);
                this.b.add(view);
            }
        }
        wu1Var.Id = false;
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        a();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view != null) {
                view.setTranslationX(f);
            }
        }
    }
}
