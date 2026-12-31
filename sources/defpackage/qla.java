package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class qla extends gsf {
    public final rla h;

    public qla(rla rlaVar, t8b t8bVar, long j, int i) {
        super(i, j, t8bVar);
        this.h = rlaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        yja yjaVar;
        z77 messageObject;
        rla rlaVar = this.h;
        tla tlaVar = rlaVar.J;
        int i = 0;
        while (true) {
            wka[] wkaVarArr = tlaVar.b0;
            if (i < wkaVarArr.length) {
                yja yjaVar2 = wkaVarArr[i].h;
                if (yjaVar2 != null && yjaVar2.getAdapter() == rlaVar) {
                    yjaVar = tlaVar.b0[i].h;
                    break;
                }
                i++;
            } else {
                yjaVar = null;
                break;
            }
        }
        if (yjaVar != null) {
            for (int i2 = 0; i2 < yjaVar.getChildCount(); i2++) {
                View childAt = yjaVar.getChildAt(i2);
                if ((childAt instanceof wla) && (messageObject = ((wla) childAt).getMessageObject()) != null && messageObject.K4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override
    public final boolean d(ArrayList arrayList, ktd ktdVar) {
        e0d e0dVar;
        l8b l8bVar = this.h.s;
        ArrayList<x0d> arrayList2 = ktdVar.views;
        l8bVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                x0d x0dVar = arrayList2.get(i);
                z77 z77Var = (z77) l8bVar.j.get(num);
                if (z77Var != null && (e0dVar = z77Var.l) != null) {
                    e0dVar.views = x0dVar;
                    z = true;
                }
            }
            if (z) {
                l8bVar.x();
            }
        }
        return true;
    }
}
