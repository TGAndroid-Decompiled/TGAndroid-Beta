package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
public final class ix1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final wx1 c;

    public ix1(wx1 wx1Var, Context context) {
        super(context);
        this.c = wx1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        wx1 wx1Var = this.c;
        arrayList.add(wx1Var.d2);
        arrayList.add(wx1Var.E0);
        arrayList.add(wx1Var.d0);
        arrayList.add(wx1Var.d4);
        arrayList.add(wx1Var.b2);
        arrayList.add(wx1Var.q3);
        arrayList.add(wx1Var.e0);
        arrayList.add(wx1Var.C1);
        arrayList.add(wx1Var.Y);
        arrayList.add(wx1Var.k2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wx1 wx1Var = this.c;
        wx1Var.Hd = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        wx1Var.Hd = false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        wx1 wx1Var = this.c;
        wx1Var.Hd = true;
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
        wx1Var.Hd = false;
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
