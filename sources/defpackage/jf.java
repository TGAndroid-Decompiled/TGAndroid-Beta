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
public final class jf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jf(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                os7 os7Var = (os7) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = ef7.s1(wec.t0).X3.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                os7Var.run();
                return;
            case 1:
                ((yf1) obj3).R0(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final trc trcVar = (trc) obj2;
                ArrayList arrayList = trcVar.b;
                jh8 jh8Var = (jh8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == trcVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v43 v43Var = on3.J0;
                    arrayList2.add(new k7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            trc trcVar2 = trcVar;
                            switch (b2) {
                                case 0:
                                    trcVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    trcVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = jh8Var.s;
                Activity activity = jh8Var.a;
                trb trbVar = jh8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 0, trbVar, activity);
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, xd6.M0(2131753741, null), false, jh8Var.r).setOnClickListener(new tt7(jh8Var, (byte) 18));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new j8(activity, trbVar), rwe.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(xrb.f0(xrb.p1(0.12f, xrb.v0(xrb.E8, trbVar)), 2, -1));
                    view2.setMinimumWidth(hl.M(220.0f));
                    view2.setOnClickListener(new ih8(jh8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, rwe.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final trc trcVar2 = (trc) obj2;
                ArrayList arrayList4 = trcVar2.b;
                rx4 rx4Var = (rx4) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == trcVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v43 v43Var2 = on3.J0;
                    arrayList5.add(new k7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            trc trcVar22 = trcVar2;
                            switch (b2) {
                                case 0:
                                    trcVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    trcVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                rx4Var.h(arrayList5, arrayList6);
                return;
            case 4:
                lb5 lb5Var = (lb5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) lb5Var.T2.d.f(a77.B1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    lb5Var.s1(groupCallParticipant, a77.B1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    pa5 pa5Var = lb5Var.U4;
                    if (pa5Var != null) {
                        pa5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        lb5Var.U0(true);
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
                    v28.a(context3, i5, new f(d51Var, context3, nx0Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.Z6;
                ((m8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    hl.g(str);
                    if (i == profileActivity.P3) {
                        e31.b0(profileActivity).i(xd6.M0(2131752734, null)).j();
                    } else {
                        e31.b0(profileActivity).i(xd6.M0(2131752666, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            default:
                r3c r3cVar = (r3c) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                ef7 messagesController = r3cVar.getMessagesController();
                long j = -r3cVar.a;
                if (messagesController.p2(j, tL_forumTopic.id, null)) {
                    r3cVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    r3cVar.finishPreviewFragment();
                    if (e31.a(r3cVar)) {
                        e31.z(r3cVar, 4, 0, r3cVar.getResourceProvider()).j();
                        return;
                    }
                    return;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                return;
        }
    }

    public jf(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public jf(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
