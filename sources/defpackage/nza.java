package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class nza extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final oza c;
    public final om0 d;

    public nza(om0 om0Var, View view, ArrayList arrayList, oza ozaVar) {
        this.d = om0Var;
        this.a = view;
        this.b = arrayList;
        this.c = ozaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        om0 om0Var = this.d;
        int i = x - om0Var.b;
        int i2 = paddingTop - om0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((kza) obj).getBounds().contains(i, i2)) {
                om0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        om0 om0Var = this.d;
        if (om0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            om0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - om0Var.b;
            int i2 = paddingTop - om0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                kza kzaVar = (kza) obj;
                if (kzaVar.getBounds().contains(i, i2)) {
                    this.c.i(kzaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
