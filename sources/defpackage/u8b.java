package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class u8b extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final v8b c;
    public final kn0 d;

    public u8b(kn0 kn0Var, View view, ArrayList arrayList, v8b v8bVar) {
        this.d = kn0Var;
        this.a = view;
        this.b = arrayList;
        this.c = v8bVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        kn0 kn0Var = this.d;
        int i = x - kn0Var.b;
        int i2 = paddingTop - kn0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((r8b) obj).getBounds().contains(i, i2)) {
                kn0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        kn0 kn0Var = this.d;
        if (kn0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            kn0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - kn0Var.b;
            int i2 = paddingTop - kn0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                r8b r8bVar = (r8b) obj;
                if (r8bVar.getBounds().contains(i, i2)) {
                    this.c.i(r8bVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
