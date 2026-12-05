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
public final class rf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public rf(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                tv7 tv7Var = (tv7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = kh7.s1(nic.t0).Z3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                tv7Var.run();
                return;
            case 1:
                ((xg1) obj3).S0(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final ivc ivcVar = (ivc) obj2;
                ArrayList arrayList = ivcVar.b;
                mk8 mk8Var = (mk8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == ivcVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    j63 j63Var = dp3.J0;
                    arrayList2.add(new l7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            ivc ivcVar2 = ivcVar;
                            switch (b2) {
                                case 0:
                                    ivcVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    ivcVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = mk8Var.s;
                Activity activity = mk8Var.a;
                hvb hvbVar = mk8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232589, 0, hvbVar, activity);
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, ag6.M0(2131753741, null), false, mk8Var.r).setOnClickListener(new is7(mk8Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new k8(activity, hvbVar), j0f.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(lvb.f0(lvb.p1(0.12f, lvb.v0(lvb.E8, hvbVar)), 2, -1));
                    view2.setMinimumWidth(pl.M(220.0f));
                    view2.setOnClickListener(new lk8(mk8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, j0f.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final ivc ivcVar2 = (ivc) obj2;
                ArrayList arrayList4 = ivcVar2.b;
                rz4 rz4Var = (rz4) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == ivcVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j63 j63Var2 = dp3.J0;
                    arrayList5.add(new l7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            ivc ivcVar22 = ivcVar2;
                            switch (b2) {
                                case 0:
                                    ivcVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    ivcVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                rz4Var.h(arrayList5, arrayList6);
                return;
            case 4:
                nd5 nd5Var = (nd5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) nd5Var.P2.d.f(e97.C1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    nd5Var.m1(groupCallParticipant, e97.C1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    qc5 qc5Var = nd5Var.Q4;
                    if (qc5Var != null) {
                        qc5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        nd5Var.O0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                b61 b61Var = (b61) obj3;
                Context context3 = (Context) obj2;
                ly0 ly0Var = (ly0) obj;
                if (!b61Var.R) {
                    b61Var.setLoading(true);
                    int i5 = this.b;
                    z58.a(context3, i5, new f(b61Var, context3, ly0Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.a7;
                ((n8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    pl.g(str);
                    if (i == profileActivity.P3) {
                        c41.b0(profileActivity).i(ag6.M0(2131752734, null)).j();
                    } else {
                        c41.b0(profileActivity).i(ag6.M0(2131752666, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            default:
                f7c f7cVar = (f7c) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                kh7 messagesController = f7cVar.getMessagesController();
                long j = -f7cVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    f7cVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    f7cVar.finishPreviewFragment();
                    if (c41.a(f7cVar)) {
                        c41.z(f7cVar, 4, 0, f7cVar.getResourceProvider()).j();
                        return;
                    }
                    return;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                return;
        }
    }

    public rf(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public rf(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
