package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class c8b extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final d8b c;
    public final nn0 d;

    public c8b(nn0 nn0Var, View view, ArrayList arrayList, d8b d8bVar) {
        this.d = nn0Var;
        this.a = view;
        this.b = arrayList;
        this.c = d8bVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        nn0 nn0Var = this.d;
        int i = x - nn0Var.b;
        int i2 = paddingTop - nn0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((z7b) obj).getBounds().contains(i, i2)) {
                nn0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nn0 nn0Var = this.d;
        if (nn0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            nn0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - nn0Var.b;
            int i2 = paddingTop - nn0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                z7b z7bVar = (z7b) obj;
                if (z7bVar.getBounds().contains(i, i2)) {
                    this.c.g(z7bVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
