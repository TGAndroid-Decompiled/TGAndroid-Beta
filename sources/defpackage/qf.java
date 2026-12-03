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
public final class qf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qf(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                hu7 hu7Var = (hu7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = yg7.s1(xgc.t0).X3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                hu7Var.run();
                return;
            case 1:
                ((xg1) obj3).S0(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final stc stcVar = (stc) obj2;
                ArrayList arrayList = stcVar.b;
                dj8 dj8Var = (dj8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == stcVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    j63 j63Var = cp3.J0;
                    arrayList2.add(new k7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            stc stcVar2 = stcVar;
                            switch (b2) {
                                case 0:
                                    stcVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    stcVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = dj8Var.s;
                Activity activity = dj8Var.a;
                rtb rtbVar = dj8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232585, 0, rtbVar, activity);
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, of6.M0(2131753741, null), false, dj8Var.r).setOnClickListener(new nv7(dj8Var, (byte) 18));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(activity, rtbVar), sye.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(wtb.f0(wtb.p1(0.12f, wtb.v0(wtb.E8, rtbVar)), 2, -1));
                    view2.setMinimumWidth(ol.M(220.0f));
                    view2.setOnClickListener(new cj8(dj8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, sye.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final stc stcVar2 = (stc) obj2;
                ArrayList arrayList4 = stcVar2.b;
                hz4 hz4Var = (hz4) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == stcVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j63 j63Var2 = cp3.J0;
                    arrayList5.add(new k7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            stc stcVar22 = stcVar2;
                            switch (b2) {
                                case 0:
                                    stcVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    stcVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                hz4Var.h(arrayList5, arrayList6);
                return;
            case 4:
                dd5 dd5Var = (dd5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) dd5Var.P2.d.f(s87.B1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    dd5Var.m1(groupCallParticipant, s87.B1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    gc5 gc5Var = dd5Var.Q4;
                    if (gc5Var != null) {
                        gc5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        dd5Var.O0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                a61 a61Var = (a61) obj3;
                Context context3 = (Context) obj2;
                ky0 ky0Var = (ky0) obj;
                if (!a61Var.R) {
                    a61Var.setLoading(true);
                    int i5 = this.b;
                    o48.a(context3, i5, new f(a61Var, context3, ky0Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.Z6;
                ((m8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    ol.g(str);
                    if (i == profileActivity.P3) {
                        b41.b0(profileActivity).i(of6.M0(2131752734, null)).j();
                    } else {
                        b41.b0(profileActivity).i(of6.M0(2131752666, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            default:
                q5c q5cVar = (q5c) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                yg7 messagesController = q5cVar.getMessagesController();
                long j = -q5cVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    q5cVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    q5cVar.finishPreviewFragment();
                    if (b41.a(q5cVar)) {
                        b41.z(q5cVar, 4, 0, q5cVar.getResourceProvider()).j();
                        return;
                    }
                    return;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                return;
        }
    }

    public qf(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public qf(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
