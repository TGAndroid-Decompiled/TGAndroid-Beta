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
public final class jg implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jg(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                qr7 qr7Var = (qr7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = ye7.t1(aec.t0).X3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                qr7Var.run();
                return;
            case 1:
                ((wg1) obj3).S0(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final tqc tqcVar = (tqc) obj2;
                ArrayList arrayList = tqcVar.b;
                kg8 kg8Var = (kg8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == tqcVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r53 r53Var = io3.J0;
                    arrayList2.add(new k7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            tqc tqcVar2 = tqcVar;
                            switch (b2) {
                                case 0:
                                    tqcVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    tqcVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = kg8Var.s;
                Activity activity = kg8Var.a;
                wqb wqbVar = kg8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232582, 0, wqbVar, activity);
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232063, nd6.M0(2131753717, null), false, kg8Var.r).setOnClickListener(new b97(kg8Var, (byte) 20));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(activity, wqbVar), dve.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(brb.f0(brb.p1(0.12f, brb.v0(brb.E8, wqbVar)), 2, -1));
                    view2.setMinimumWidth(hm.L(220.0f));
                    view2.setOnClickListener(new jg8(kg8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, dve.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final tqc tqcVar2 = (tqc) obj2;
                ArrayList arrayList4 = tqcVar2.b;
                rx4 rx4Var = (rx4) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == tqcVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r53 r53Var2 = io3.J0;
                    arrayList5.add(new k7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            tqc tqcVar22 = tqcVar2;
                            switch (b2) {
                                case 0:
                                    tqcVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    tqcVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                rx4Var.h(arrayList5, arrayList6);
                return;
            case 4:
                db5 db5Var = (db5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) db5Var.T2.d.f(s67.B1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    db5Var.s1(groupCallParticipant, s67.B1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    ga5 ga5Var = db5Var.U4;
                    if (ga5Var != null) {
                        ga5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        db5Var.U0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                c61 c61Var = (c61) obj3;
                Context context3 = (Context) obj2;
                my0 my0Var = (my0) obj;
                if (!c61Var.R) {
                    c61Var.setLoading(true);
                    int i5 = this.b;
                    y18.a(context3, i5, new f(c61Var, context3, my0Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.e7;
                ((m8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    hm.g(str);
                    if (i == profileActivity.P3) {
                        d41.b0(profileActivity).i(nd6.M0(2131752710, null)).j();
                    } else {
                        d41.b0(profileActivity).i(nd6.M0(2131752642, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                u2c u2cVar = (u2c) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                ye7 messagesController = u2cVar.getMessagesController();
                long j = -u2cVar.a;
                if (messagesController.q2(j, tL_forumTopic.id, null)) {
                    u2cVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    u2cVar.finishPreviewFragment();
                    if (d41.a(u2cVar)) {
                        d41.z(u2cVar, 4, 0, u2cVar.getResourceProvider()).j();
                        return;
                    }
                    return;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                return;
        }
    }

    public jg(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public jg(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
