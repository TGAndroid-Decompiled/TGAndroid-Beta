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
public final class dh implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dh(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                f58 f58Var = (f58) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = kq7.w1(mfe.w0).c4.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                f58Var.run();
                return;
            case 1:
                ((ui1) obj3).a1(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final hue hueVar = (hue) obj2;
                ArrayList arrayList = hueVar.b;
                uu8 uu8Var = (uu8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == hueVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d93 d93Var = nt3.M0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            hue hueVar2 = hueVar;
                            switch (b2) {
                                case 0:
                                    hueVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    hueVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = uu8Var.s;
                Activity activity = uu8Var.a;
                krd krdVar = uu8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 0, krdVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232072, qo6.M0(2131753710, null), false, uu8Var.r).setOnClickListener(new pw6(uu8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, krdVar), tzg.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(ord.d0(ord.q1(0.12f, ord.u0(ord.y8, krdVar)), 2, -1));
                    view2.setMinimumWidth(an.M(220.0f));
                    view2.setOnClickListener(new tu8(uu8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, tzg.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final hue hueVar2 = (hue) obj2;
                ArrayList arrayList4 = hueVar2.b;
                t65 t65Var = (t65) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == hueVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    d93 d93Var2 = nt3.M0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            hue hueVar22 = hueVar2;
                            switch (b2) {
                                case 0:
                                    hueVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    hueVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                t65Var.h(arrayList5, arrayList6);
                return;
            case 4:
                pl5 pl5Var = (pl5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) pl5Var.S2.d.f(vh7.F1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    pl5Var.n1(groupCallParticipant, vh7.F1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    tk5 tk5Var = pl5Var.T4;
                    if (tk5Var != null) {
                        tk5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        pl5Var.P0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                z71 z71Var = (z71) obj3;
                Context context3 = (Context) obj2;
                d01 d01Var = (d01) obj;
                if (!z71Var.U) {
                    z71Var.setLoading(true);
                    int i5 = this.b;
                    fg8.a(context3, i5, new e(z71Var, context3, d01Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.o7;
                ((o8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    an.g(str);
                    if (i == profileActivity.S3) {
                        x51.b0(profileActivity).i(qo6.M0(2131752704, null)).j();
                    } else {
                        x51.b0(profileActivity).i(qo6.M0(2131752636, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                u3e u3eVar = (u3e) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                kq7 messagesController = u3eVar.getMessagesController();
                long j = -u3eVar.a;
                if (messagesController.t2(j, tL_forumTopic.id, null)) {
                    u3eVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    u3eVar.finishPreviewFragment();
                    if (x51.a(u3eVar)) {
                        x51.z(u3eVar, 4, 0, u3eVar.getResourceProvider()).j();
                        return;
                    }
                    return;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                return;
        }
    }

    public dh(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public dh(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
