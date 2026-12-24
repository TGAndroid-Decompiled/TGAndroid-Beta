package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
public final class lv1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final zv1 c;

    public lv1(zv1 zv1Var, Context context) {
        super(context);
        this.c = zv1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        zv1 zv1Var = this.c;
        arrayList.add(zv1Var.a2);
        arrayList.add(zv1Var.B0);
        arrayList.add(zv1Var.a0);
        arrayList.add(zv1Var.a4);
        arrayList.add(zv1Var.Y1);
        arrayList.add(zv1Var.n3);
        arrayList.add(zv1Var.b0);
        arrayList.add(zv1Var.z1);
        arrayList.add(zv1Var.V);
        arrayList.add(zv1Var.h2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zv1 zv1Var = this.c;
        zv1Var.Cd = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        zv1Var.Cd = false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        zv1 zv1Var = this.c;
        zv1Var.Cd = true;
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
        zv1Var.Cd = false;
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
