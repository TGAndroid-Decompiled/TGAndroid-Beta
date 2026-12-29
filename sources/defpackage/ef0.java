package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class ef0 {
    public static void a(yv1 yv1Var, int i, bxb bxbVar, k2d k2dVar, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2, int i3) {
        lr5 parentLayout;
        if ((bxbVar != null || k2dVar != null) && (parentLayout = yv1Var.getParentLayout()) != null) {
            if (parentLayout.getPulledDialogs() == null) {
                parentLayout.setPulledDialogs(new ArrayList());
            }
            for (df0 df0Var : parentLayout.getPulledDialogs()) {
                if (tL_forumTopic == null) {
                    if (df0Var.f == j) {
                        return;
                    }
                } else {
                    TLRPC.TL_forumTopic tL_forumTopic2 = df0Var.e;
                    if (tL_forumTopic2 != null && tL_forumTopic2.id == tL_forumTopic.id) {
                        return;
                    }
                }
            }
            ?? obj = new Object();
            obj.a = yv1.class;
            obj.b = i;
            obj.f = j;
            obj.h = i3;
            obj.g = i2;
            obj.c = bxbVar;
            obj.d = k2dVar;
            obj.e = tL_forumTopic;
            parentLayout.getPulledDialogs().add(obj);
        }
    }

    public static defpackage.m8 b(org.telegram.ui.ActionBar.e r35, android.view.View r36, long r37, long r39, defpackage.ule r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef0.b(org.telegram.ui.ActionBar.e, android.view.View, long, long, ule):m8");
    }
}
