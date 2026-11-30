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
public final class hf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hf(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                gr7 gr7Var = (gr7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = ce7.s1(pdc.t0).X3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                gr7Var.run();
                return;
            case 1:
                ((yf1) obj3).R0(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final jqc jqcVar = (jqc) obj2;
                ArrayList arrayList = jqcVar.b;
                bg8 bg8Var = (bg8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == jqcVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    t43 t43Var = ln3.J0;
                    arrayList2.add(new k7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            jqc jqcVar2 = jqcVar;
                            switch (b2) {
                                case 0:
                                    jqcVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    jqcVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = bg8Var.s;
                Activity activity = bg8Var.a;
                kqb kqbVar = bg8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 0, kqbVar, activity);
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, sc6.M0(2131753741, null), false, bg8Var.r).setOnClickListener(new ls7(bg8Var, (byte) 18));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(activity, kqbVar), que.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(pqb.f0(pqb.p1(0.12f, pqb.v0(pqb.E8, kqbVar)), 2, -1));
                    view2.setMinimumWidth(gl.M(220.0f));
                    view2.setOnClickListener(new ag8(bg8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, que.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final jqc jqcVar2 = (jqc) obj2;
                ArrayList arrayList4 = jqcVar2.b;
                ww4 ww4Var = (ww4) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == jqcVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    t43 t43Var2 = ln3.J0;
                    arrayList5.add(new k7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            jqc jqcVar22 = jqcVar2;
                            switch (b2) {
                                case 0:
                                    jqcVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    jqcVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                ww4Var.h(arrayList5, arrayList6);
                return;
            case 4:
                ha5 ha5Var = (ha5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) ha5Var.T2.d.f(y57.B1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    ha5Var.s1(groupCallParticipant, y57.B1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    l95 l95Var = ha5Var.U4;
                    if (l95Var != null) {
                        l95Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        ha5Var.U0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                d51 d51Var = (d51) obj3;
                Context context3 = (Context) obj2;
                nx0 nx0Var = (nx0) obj;
                if (!d51Var.R) {
                    d51Var.setLoading(true);
                    int i5 = this.b;
                    o18.a(context3, i5, new f(d51Var, context3, nx0Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.Z6;
                ((m8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    gl.g(str);
                    if (i == profileActivity.P3) {
                        e31.b0(profileActivity).i(sc6.M0(2131752734, null)).j();
                    } else {
                        e31.b0(profileActivity).i(sc6.M0(2131752666, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            default:
                k2c k2cVar = (k2c) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                ce7 messagesController = k2cVar.getMessagesController();
                long j = -k2cVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    k2cVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    k2cVar.finishPreviewFragment();
                    if (e31.a(k2cVar)) {
                        e31.z(k2cVar, 4, 0, k2cVar.getResourceProvider()).j();
                        return;
                    }
                    return;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                return;
        }
    }

    public hf(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public hf(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
