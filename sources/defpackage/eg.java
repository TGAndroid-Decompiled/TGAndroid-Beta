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
public final class eg implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public eg(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                w38 w38Var = (w38) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = ep7.s1(ztc.w0).c4.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                w38Var.run();
                return;
            case 1:
                ((ci1) obj3).a1(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final o8d o8dVar = (o8d) obj2;
                ArrayList arrayList = o8dVar.b;
                mt8 mt8Var = (mt8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == o8dVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i83 i83Var = ns3.M0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            o8d o8dVar2 = o8dVar;
                            switch (b2) {
                                case 0:
                                    o8dVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    o8dVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = mt8Var.s;
                Activity activity = mt8Var.a;
                f6c f6cVar = mt8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, f6cVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232071, on6.M0(2131753742, null), false, mt8Var.r).setOnClickListener(new k67(mt8Var, (byte) 23));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, f6cVar), zdf.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(j6c.c0(j6c.p1(0.12f, j6c.u0(j6c.y8, f6cVar)), 2, -1));
                    view2.setMinimumWidth(cm.M(220.0f));
                    view2.setOnClickListener(new lt8(mt8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, zdf.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final o8d o8dVar2 = (o8d) obj2;
                ArrayList arrayList4 = o8dVar2.b;
                s55 s55Var = (s55) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == o8dVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i83 i83Var2 = ns3.M0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            o8d o8dVar22 = o8dVar2;
                            switch (b2) {
                                case 0:
                                    o8dVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    o8dVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                s55Var.h(arrayList5, arrayList6);
                return;
            case 4:
                rk5 rk5Var = (rk5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) rk5Var.S2.d.f(ug7.C1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    rk5Var.m1(groupCallParticipant, ug7.C1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    uj5 uj5Var = rk5Var.T4;
                    if (uj5Var != null) {
                        uj5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        rk5Var.O0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                f71 f71Var = (f71) obj3;
                Context context3 = (Context) obj2;
                jz0 jz0Var = (jz0) obj;
                if (!f71Var.U) {
                    f71Var.setLoading(true);
                    int i5 = this.b;
                    we8.a(context3, i5, new e(f71Var, context3, jz0Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.v7;
                ((o8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    cm.g(str);
                    if (i == profileActivity.S3) {
                        d51.b0(profileActivity).i(on6.M0(2131752736, null)).j();
                    } else {
                        d51.b0(profileActivity).i(on6.M0(2131752668, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                lic licVar = (lic) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                ep7 messagesController = licVar.getMessagesController();
                long j = -licVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    licVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    licVar.finishPreviewFragment();
                    if (d51.a(licVar)) {
                        d51.z(licVar, 4, 0, licVar.getResourceProvider()).j();
                        return;
                    }
                    return;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                return;
        }
    }

    public eg(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public eg(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
