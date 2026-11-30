package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class csa extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final dsa c;
    public final nk0 d;

    public csa(nk0 nk0Var, View view, ArrayList arrayList, dsa dsaVar) {
        this.d = nk0Var;
        this.a = view;
        this.b = arrayList;
        this.c = dsaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        nk0 nk0Var = this.d;
        int i = x - nk0Var.b;
        int i2 = paddingTop - nk0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((zra) obj).getBounds().contains(i, i2)) {
                nk0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nk0 nk0Var = this.d;
        if (nk0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            nk0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - nk0Var.b;
            int i2 = paddingTop - nk0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                zra zraVar = (zra) obj;
                if (zraVar.getBounds().contains(i, i2)) {
                    this.c.k(zraVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
