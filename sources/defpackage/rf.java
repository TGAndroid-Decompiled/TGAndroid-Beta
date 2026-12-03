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
                iu7 iu7Var = (iu7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = ah7.s1(ygc.t0).Z3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                iu7Var.run();
                return;
            case 1:
                ((yg1) obj3).S0(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final ttc ttcVar = (ttc) obj2;
                ArrayList arrayList = ttcVar.b;
                ej8 ej8Var = (ej8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == ttcVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    k63 k63Var = dp3.J0;
                    arrayList2.add(new k7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            ttc ttcVar2 = ttcVar;
                            switch (b2) {
                                case 0:
                                    ttcVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    ttcVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ej8Var.s;
                Activity activity = ej8Var.a;
                stb stbVar = ej8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232585, 0, stbVar, activity);
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, qf6.M0(2131753741, null), false, ej8Var.r).setOnClickListener(new ov7(ej8Var, (byte) 18));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(activity, stbVar), sye.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(wtb.f0(wtb.p1(0.12f, wtb.v0(wtb.E8, stbVar)), 2, -1));
                    view2.setMinimumWidth(pl.M(220.0f));
                    view2.setOnClickListener(new dj8(ej8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, sye.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final ttc ttcVar2 = (ttc) obj2;
                ArrayList arrayList4 = ttcVar2.b;
                jz4 jz4Var = (jz4) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == ttcVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    k63 k63Var2 = dp3.J0;
                    arrayList5.add(new k7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            ttc ttcVar22 = ttcVar2;
                            switch (b2) {
                                case 0:
                                    ttcVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    ttcVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                jz4Var.h(arrayList5, arrayList6);
                return;
            case 4:
                fd5 fd5Var = (fd5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) fd5Var.P2.d.f(u87.C1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    fd5Var.m1(groupCallParticipant, u87.C1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    ic5 ic5Var = fd5Var.Q4;
                    if (ic5Var != null) {
                        ic5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        fd5Var.O0(true);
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
                    p48.a(context3, i5, new f(b61Var, context3, ly0Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.a7;
                ((m8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    pl.g(str);
                    if (i == profileActivity.P3) {
                        c41.b0(profileActivity).i(qf6.M0(2131752734, null)).j();
                    } else {
                        c41.b0(profileActivity).i(qf6.M0(2131752666, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                r5c r5cVar = (r5c) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                ah7 messagesController = r5cVar.getMessagesController();
                long j = -r5cVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    r5cVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    r5cVar.finishPreviewFragment();
                    if (c41.a(r5cVar)) {
                        c41.z(r5cVar, 4, 0, r5cVar.getResourceProvider()).j();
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
