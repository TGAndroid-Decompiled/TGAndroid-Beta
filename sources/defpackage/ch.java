package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.ProfileActivity;
public final class ch implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ch(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        byte b = this.a;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                int[] iArr = (int[]) obj3;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj2;
                yu7 yu7Var = (yu7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = gg7.w1(zhf.w0).c4.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                yu7Var.run();
                return;
            case 1:
                ((vg1) obj3).a1(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final rwf rwfVar = (rwf) obj2;
                ArrayList arrayList = rwfVar.b;
                ij8 ij8Var = (ij8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == rwfVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    t43 t43Var = xo3.M0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            rwf rwfVar2 = rwfVar;
                            switch (b2) {
                                case 0:
                                    rwfVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    rwfVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ij8Var.s;
                Activity activity = ij8Var.a;
                wue wueVar = ij8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 0, wueVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232072, rf6.M0(2131753710, null), false, ij8Var.r).setOnClickListener(new ln6(ij8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, wueVar), g2i.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(ave.d0(ave.q1(0.12f, ave.u0(ave.y8, wueVar)), 2, -1));
                    view2.setMinimumWidth(pm.M(220.0f));
                    view2.setOnClickListener(new hj8(ij8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, g2i.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final rwf rwfVar2 = (rwf) obj2;
                ArrayList arrayList4 = rwfVar2.b;
                d05 d05Var = (d05) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == rwfVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    t43 t43Var2 = xo3.M0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            rwf rwfVar22 = rwfVar2;
                            switch (b2) {
                                case 0:
                                    rwfVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    rwfVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                d05Var.h(arrayList5, arrayList6);
                return;
            case 4:
                rd5 rd5Var = (rd5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                xyb xybVar = (xyb) obj;
                if (i < arrayList7.size()) {
                    xyb xybVar2 = (xyb) rd5Var.S2.d.f(z77.G1(xybVar.peer));
                    if (xybVar2 != null) {
                        xybVar = xybVar2;
                    }
                    rd5Var.n1(xybVar, z77.G1(xybVar.peer), ((Integer) arrayList7.get(i)).intValue());
                    yc5 yc5Var = rd5Var.T4;
                    if (yc5Var != null) {
                        yc5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        rd5Var.P0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                k61 k61Var = (k61) obj3;
                Context context3 = (Context) obj2;
                sy0 sy0Var = (sy0) obj;
                if (!k61Var.U) {
                    k61Var.setLoading(true);
                    int i5 = this.b;
                    up.c(context3, i5, new e(k61Var, context3, sy0Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.o7;
                ((o8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    pm.g(str);
                    if (i == profileActivity.S3) {
                        j41.b0(profileActivity).i(rf6.M0(2131752704, null)).j();
                    } else {
                        j41.b0(profileActivity).i(rf6.M0(2131752636, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                l6f l6fVar = (l6f) obj3;
                fyb fybVar = (fyb) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                gg7 messagesController = l6fVar.getMessagesController();
                long j = -l6fVar.a;
                if (messagesController.t2(j, fybVar.id, null)) {
                    l6fVar.getNotificationsController().J(j, fybVar.id, false);
                    l6fVar.finishPreviewFragment();
                    if (j41.a(l6fVar)) {
                        j41.z(l6fVar, 4, 0, l6fVar.getResourceProvider()).j();
                        return;
                    }
                    return;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                return;
        }
    }

    public ch(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public ch(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
