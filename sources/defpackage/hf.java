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
                ot7 ot7Var = (ot7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = fg7.s1(yfc.t0).X3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                ot7Var.run();
                return;
            case 1:
                ((kg1) obj3).R0(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final tsc tscVar = (tsc) obj2;
                ArrayList arrayList = tscVar.b;
                ki8 ki8Var = (ki8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == tscVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q53 q53Var = ho3.J0;
                    arrayList2.add(new k7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            tsc tscVar2 = tscVar;
                            switch (b2) {
                                case 0:
                                    tscVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    tscVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ki8Var.s;
                Activity activity = ki8Var.a;
                vsb vsbVar = ki8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 0, vsbVar, activity);
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, ue6.M0(2131753741, null), false, ki8Var.r).setOnClickListener(new uu7(ki8Var, (byte) 18));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(activity, vsbVar), rxe.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(zsb.f0(zsb.p1(0.12f, zsb.v0(zsb.E8, vsbVar)), 2, -1));
                    view2.setMinimumWidth(gl.M(220.0f));
                    view2.setOnClickListener(new ji8(ki8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, rxe.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final tsc tscVar2 = (tsc) obj2;
                ArrayList arrayList4 = tscVar2.b;
                ny4 ny4Var = (ny4) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == tscVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    q53 q53Var2 = ho3.J0;
                    arrayList5.add(new k7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            tsc tscVar22 = tscVar2;
                            switch (b2) {
                                case 0:
                                    tscVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    tscVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                ny4Var.h(arrayList5, arrayList6);
                return;
            case 4:
                jc5 jc5Var = (jc5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) jc5Var.P2.d.f(z77.B1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    jc5Var.m1(groupCallParticipant, z77.B1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    mb5 mb5Var = jc5Var.Q4;
                    if (mb5Var != null) {
                        mb5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        jc5Var.O0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                o51 o51Var = (o51) obj3;
                Context context3 = (Context) obj2;
                yx0 yx0Var = (yx0) obj;
                if (!o51Var.R) {
                    o51Var.setLoading(true);
                    int i5 = this.b;
                    v38.a(context3, i5, new f(o51Var, context3, yx0Var, i5, (byte) 8));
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
                        p31.b0(profileActivity).i(ue6.M0(2131752734, null)).j();
                    } else {
                        p31.b0(profileActivity).i(ue6.M0(2131752666, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            default:
                t4c t4cVar = (t4c) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                fg7 messagesController = t4cVar.getMessagesController();
                long j = -t4cVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    t4cVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    t4cVar.finishPreviewFragment();
                    if (p31.a(t4cVar)) {
                        p31.z(t4cVar, 4, 0, t4cVar.getResourceProvider()).j();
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
