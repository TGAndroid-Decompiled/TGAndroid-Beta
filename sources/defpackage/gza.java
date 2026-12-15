package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class gza extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final hza c;
    public final xl0 d;

    public gza(xl0 xl0Var, View view, ArrayList arrayList, hza hzaVar) {
        this.d = xl0Var;
        this.a = view;
        this.b = arrayList;
        this.c = hzaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        xl0 xl0Var = this.d;
        int i = x - xl0Var.b;
        int i2 = paddingTop - xl0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((cza) obj).getBounds().contains(i, i2)) {
                xl0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xl0 xl0Var = this.d;
        if (xl0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            xl0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - xl0Var.b;
            int i2 = paddingTop - xl0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                cza czaVar = (cza) obj;
                if (czaVar.getBounds().contains(i, i2)) {
                    this.c.e(czaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
