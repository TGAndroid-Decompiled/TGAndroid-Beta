package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
public final class lw1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final zw1 c;

    public lw1(zw1 zw1Var, Context context) {
        super(context);
        this.c = zw1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        zw1 zw1Var = this.c;
        arrayList.add(zw1Var.c2);
        arrayList.add(zw1Var.D0);
        arrayList.add(zw1Var.c0);
        arrayList.add(zw1Var.c4);
        arrayList.add(zw1Var.a2);
        arrayList.add(zw1Var.p3);
        arrayList.add(zw1Var.d0);
        arrayList.add(zw1Var.B1);
        arrayList.add(zw1Var.X);
        arrayList.add(zw1Var.j2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zw1 zw1Var = this.c;
        zw1Var.Dd = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        zw1Var.Dd = false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        zw1 zw1Var = this.c;
        zw1Var.Dd = true;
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
        zw1Var.Dd = false;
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
