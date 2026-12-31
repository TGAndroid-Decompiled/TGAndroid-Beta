package defpackage;

import java.util.ArrayList;
public abstract class l2h {
    public static void a(wu1 wu1Var, int i, iqb iqbVar, s8d s8dVar, fyb fybVar, long j, int i2, int i3) {
        fo5 parentLayout;
        if ((iqbVar != null || s8dVar != null) && (parentLayout = wu1Var.getParentLayout()) != null) {
            if (parentLayout.getPulledDialogs() == null) {
                parentLayout.setPulledDialogs(new ArrayList());
            }
            for (ye0 ye0Var : parentLayout.getPulledDialogs()) {
                if (fybVar == null) {
                    if (ye0Var.f == j) {
                        return;
                    }
                } else {
                    fyb fybVar2 = ye0Var.e;
                    if (fybVar2 != null && fybVar2.id == fybVar.id) {
                        return;
                    }
                }
            }
            ?? obj = new Object();
            obj.a = wu1.class;
            obj.b = i;
            obj.f = j;
            obj.h = i3;
            obj.g = i2;
            obj.c = iqbVar;
            obj.d = s8dVar;
            obj.e = fybVar;
            parentLayout.getPulledDialogs().add(obj);
        }
    }

    public static defpackage.o8 b(org.telegram.ui.ActionBar.e r35, android.view.View r36, long r37, long r39, defpackage.wue r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l2h.b(org.telegram.ui.ActionBar.e, android.view.View, long, long, wue):o8");
    }
}
