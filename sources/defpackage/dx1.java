package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
public final class dx1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final rx1 c;

    public dx1(rx1 rx1Var, Context context) {
        super(context);
        this.c = rx1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        rx1 rx1Var = this.c;
        arrayList.add(rx1Var.d2);
        arrayList.add(rx1Var.E0);
        arrayList.add(rx1Var.d0);
        arrayList.add(rx1Var.d4);
        arrayList.add(rx1Var.b2);
        arrayList.add(rx1Var.q3);
        arrayList.add(rx1Var.e0);
        arrayList.add(rx1Var.C1);
        arrayList.add(rx1Var.Y);
        arrayList.add(rx1Var.k2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rx1 rx1Var = this.c;
        rx1Var.Id = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        rx1Var.Id = false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        rx1 rx1Var = this.c;
        rx1Var.Id = true;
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
        rx1Var.Id = false;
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
