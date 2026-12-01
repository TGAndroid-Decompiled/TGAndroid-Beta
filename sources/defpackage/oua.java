package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class oua extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final pua c;
    public final yk0 d;

    public oua(yk0 yk0Var, View view, ArrayList arrayList, pua puaVar) {
        this.d = yk0Var;
        this.a = view;
        this.b = arrayList;
        this.c = puaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        yk0 yk0Var = this.d;
        int i = x - yk0Var.b;
        int i2 = paddingTop - yk0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((lua) obj).getBounds().contains(i, i2)) {
                yk0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        yk0 yk0Var = this.d;
        if (yk0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            yk0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - yk0Var.b;
            int i2 = paddingTop - yk0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                lua luaVar = (lua) obj;
                if (luaVar.getBounds().contains(i, i2)) {
                    this.c.e(luaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
