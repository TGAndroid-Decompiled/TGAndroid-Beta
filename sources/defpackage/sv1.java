package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
public final class sv1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final gw1 c;

    public sv1(gw1 gw1Var, Context context) {
        super(context);
        this.c = gw1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        gw1 gw1Var = this.c;
        arrayList.add(gw1Var.Z1);
        arrayList.add(gw1Var.A0);
        arrayList.add(gw1Var.Z);
        arrayList.add(gw1Var.Z3);
        arrayList.add(gw1Var.X1);
        arrayList.add(gw1Var.m3);
        arrayList.add(gw1Var.a0);
        arrayList.add(gw1Var.y1);
        arrayList.add(gw1Var.U);
        arrayList.add(gw1Var.g2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gw1 gw1Var = this.c;
        gw1Var.zd = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        gw1Var.zd = false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        gw1 gw1Var = this.c;
        gw1Var.zd = true;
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
        gw1Var.zd = false;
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
