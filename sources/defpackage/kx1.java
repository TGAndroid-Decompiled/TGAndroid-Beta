package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
public final class kx1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final yx1 c;

    public kx1(yx1 yx1Var, Context context) {
        super(context);
        this.c = yx1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        yx1 yx1Var = this.c;
        arrayList.add(yx1Var.d2);
        arrayList.add(yx1Var.E0);
        arrayList.add(yx1Var.d0);
        arrayList.add(yx1Var.d4);
        arrayList.add(yx1Var.b2);
        arrayList.add(yx1Var.q3);
        arrayList.add(yx1Var.e0);
        arrayList.add(yx1Var.C1);
        arrayList.add(yx1Var.Y);
        arrayList.add(yx1Var.k2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx1 yx1Var = this.c;
        yx1Var.Hd = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        yx1Var.Hd = false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        yx1 yx1Var = this.c;
        yx1Var.Hd = true;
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
        yx1Var.Hd = false;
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
