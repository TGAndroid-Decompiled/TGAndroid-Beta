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
public final class eh implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public eh(Object obj, int i, Object obj2, Object obj3, byte b) {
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
                k58 k58Var = (k58) obj;
                iArr[0] = ((Integer) view.getTag()).intValue();
                SharedPreferences.Editor edit = pq7.v1(hwc.w0).c4.edit();
                if (i == 1) {
                    edit.putInt("popupAll", iArr[0]);
                } else if (i == 0) {
                    edit.putInt("popupGroup", iArr[0]);
                } else {
                    edit.putInt("popupChannel", iArr[0]);
                }
                edit.commit();
                alertDialog$Builder.a.M0.run();
                k58Var.run();
                return;
            case 1:
                ((aj1) obj3).a1(i, (ArrayList) obj2, (Integer) obj);
                return;
            case 2:
                c cVar = (c) obj3;
                final abd abdVar = (abd) obj2;
                ArrayList arrayList = abdVar.b;
                yu8 yu8Var = (yu8) obj;
                cVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (final int i2 = 0; i2 < arrayList.size(); i2++) {
                    Context context = cVar.a.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i2);
                    if (i2 == abdVar.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m93 m93Var = ut3.M0;
                    arrayList2.add(new m7(context, charSequence, null, this.b, z));
                    arrayList3.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i3 = i2;
                            abd abdVar2 = abdVar;
                            switch (b2) {
                                case 0:
                                    abdVar2.d.a(Integer.valueOf(i3));
                                    return;
                                default:
                                    abdVar2.d.a(Integer.valueOf(i3));
                                    return;
                            }
                        }
                    });
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = yu8Var.s;
                Activity activity = yu8Var.a;
                h8c h8cVar = yu8Var.r;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 0, h8cVar, activity);
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232072, xo6.M0(2131753710, null), false, yu8Var.r).setOnClickListener(new jx6(yu8Var, (byte) 24));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(new l8(activity, h8cVar), mgf.o(-1, 8));
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    View view2 = (View) arrayList2.get(i3);
                    view2.setBackground(l8c.d0(l8c.q1(0.12f, l8c.u0(l8c.y8, h8cVar)), 2, -1));
                    view2.setMinimumWidth(cn.M(220.0f));
                    view2.setOnClickListener(new xu8(yu8Var, (Runnable) arrayList3.get(i3), (byte) 1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.a(view2, mgf.o(-1, 44));
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(actionBarPopupWindow$ActionBarPopupWindowLayout.b(actionBarPopupWindow$ActionBarPopupWindowLayout2));
                return;
            case 3:
                c cVar2 = (c) obj3;
                final abd abdVar2 = (abd) obj2;
                ArrayList arrayList4 = abdVar2.b;
                z65 z65Var = (z65) obj;
                cVar2.getClass();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (final int i4 = 0; i4 < arrayList4.size(); i4++) {
                    Context context2 = cVar2.a.getContext();
                    CharSequence charSequence2 = (CharSequence) arrayList4.get(i4);
                    if (i4 == abdVar2.c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    m93 m93Var2 = ut3.M0;
                    arrayList5.add(new m7(context2, charSequence2, null, this.b, z2));
                    arrayList6.add(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            int i32 = i4;
                            abd abdVar22 = abdVar2;
                            switch (b2) {
                                case 0:
                                    abdVar22.d.a(Integer.valueOf(i32));
                                    return;
                                default:
                                    abdVar22.d.a(Integer.valueOf(i32));
                                    return;
                            }
                        }
                    });
                }
                z65Var.h(arrayList5, arrayList6);
                return;
            case 4:
                yl5 yl5Var = (yl5) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) obj;
                if (i < arrayList7.size()) {
                    TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) yl5Var.S2.d.f(fi7.F1(groupCallParticipant.peer));
                    if (groupCallParticipant2 != null) {
                        groupCallParticipant = groupCallParticipant2;
                    }
                    yl5Var.n1(groupCallParticipant, fi7.F1(groupCallParticipant.peer), ((Integer) arrayList7.get(i)).intValue());
                    cl5 cl5Var = yl5Var.T4;
                    if (cl5Var != null) {
                        cl5Var.dismiss();
                        return;
                    } else if (((Integer) arrayList7.get(i)).intValue() != 9 && ((Integer) arrayList7.get(i)).intValue() != 10 && ((Integer) arrayList7.get(i)).intValue() != 11) {
                        yl5Var.P0(true);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 5:
                f81 f81Var = (f81) obj3;
                Context context3 = (Context) obj2;
                i01 i01Var = (i01) obj;
                if (!f81Var.U) {
                    f81Var.setLoading(true);
                    int i5 = this.b;
                    kg8.a(context3, i5, new e(f81Var, context3, i01Var, i5, (byte) 8));
                    return;
                }
                return;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                String str = (String) obj;
                RectF rectF = ProfileActivity.o7;
                ((o8) ((AtomicReference) obj2).get()).dismiss();
                try {
                    cn.g(str);
                    if (i == profileActivity.S3) {
                        d61.b0(profileActivity).i(xo6.M0(2131752704, null)).j();
                    } else {
                        d61.b0(profileActivity).i(xo6.M0(2131752636, null)).j();
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                qkc qkcVar = (qkc) obj3;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr = (ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj;
                pq7 messagesController = qkcVar.getMessagesController();
                long j = -qkcVar.a;
                if (messagesController.s2(j, tL_forumTopic.id, null)) {
                    qkcVar.getNotificationsController().G(j, tL_forumTopic.id, false);
                    qkcVar.finishPreviewFragment();
                    if (d61.a(qkcVar)) {
                        d61.z(qkcVar, 4, 0, qkcVar.getResourceProvider()).j();
                        return;
                    }
                    return;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().e(i);
                return;
        }
    }

    public eh(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public eh(e eVar, Object obj, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = obj;
        this.e = serializable;
        this.b = i;
    }
}
