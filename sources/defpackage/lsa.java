package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class lsa extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final msa c;
    public final nl0 d;

    public lsa(nl0 nl0Var, View view, ArrayList arrayList, msa msaVar) {
        this.d = nl0Var;
        this.a = view;
        this.b = arrayList;
        this.c = msaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        nl0 nl0Var = this.d;
        int i = x - nl0Var.b;
        int i2 = paddingTop - nl0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((isa) obj).getBounds().contains(i, i2)) {
                nl0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nl0 nl0Var = this.d;
        if (nl0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            nl0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - nl0Var.b;
            int i2 = paddingTop - nl0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                isa isaVar = (isa) obj;
                if (isaVar.getBounds().contains(i, i2)) {
                    this.c.h(isaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
