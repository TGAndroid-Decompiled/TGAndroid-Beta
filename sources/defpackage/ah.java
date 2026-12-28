package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.ProfileActivity;
public final class ah implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ah(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                ay7 ay7Var = (ay7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = gj7.w1(b6f.w0).c4.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                ay7Var.run();
                return;
            case 1:
                ((jh1) obj3).a1(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final ukf ukfVar = (ukf) obj2;
                ArrayList arrayList = ukfVar.b;
                km8 km8Var = (km8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == ukfVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    h63 h63Var = mq3.M0;
                    arrayList2.add(new k7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            ukf ukfVar2 = ukfVar;
                            switch (b2) {
                                case 0:
                                    ukfVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    ukfVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = km8Var.s;
                Activity activity = km8Var.a;
                wie wieVar = km8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 0, wieVar, activity);
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232072, ki6.M0(2131753710, null), false, km8Var.r).setOnClickListener(new hq6(km8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(activity, wieVar), nqh.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(aje.d0(aje.q1(0.12f, aje.u0(aje.y8, wieVar)), 2, -1));
                    view2.setMinimumWidth(nm.M(220.0f));
                    view2.setOnClickListener(new jm8(km8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, nqh.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final ukf ukfVar2 = (ukf) obj2;
                ArrayList arrayList4 = ukfVar2.b;
                s25 s25Var = (s25) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == ukfVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h63 h63Var2 = mq3.M0;
                    arrayList5.add(new k7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            ukf ukfVar22 = ukfVar2;
                            switch (b2) {
                                case 0:
                                    ukfVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    ukfVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                s25Var.h(arrayList5, arrayList6);
                return;
            case 4:
                mg5 mg5Var = (mg5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                d1c d1cVar = (d1c) obj;
                if (i < arrayList7.size()) {
                    d1c d1cVar2 = (d1c) mg5Var.S2.d.f(xa7.G1(d1cVar.peer));
                    if (d1cVar2 != null) {
                        d1cVar = d1cVar2;
                    }
                    mg5Var.n1(d1cVar, xa7.G1(d1cVar.peer), ((Integer) arrayList7.get(i)).intValue());
                    tf5 tf5Var = mg5Var.T4;
                    if (tf5Var != null) {
                        tf5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        mg5Var.P0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                v61 v61Var = (v61) obj3;
                Context context3 = (Context) obj2;
                dz0 dz0Var = (dz0) obj;
                if (!v61Var.U) {
                    v61Var.setLoading(true);
                    int i5 = this.b;
                    k88.a(context3, i5, new e(v61Var, context3, dz0Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.o7;
                ((m8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    nm.g(str);
                    if (i == profileActivity.S3) {
                        u41.b0(profileActivity).i(ki6.M0(2131752704, null)).j();
                    } else {
                        u41.b0(profileActivity).i(ki6.M0(2131752636, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                uue uueVar = (uue) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                gj7 messagesController = uueVar.getMessagesController();
                long j = -uueVar.a;
                if (messagesController.t2(j, tL_forumTopic.id, null)) {
                    uueVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    uueVar.finishPreviewFragment();
                    if (u41.a(uueVar)) {
                        u41.z(uueVar, 4, 0, uueVar.getResourceProvider()).j();
                        return;
                    }
                    return;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                return;
        }
    }

    public ah(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public ah(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
