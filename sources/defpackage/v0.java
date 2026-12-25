package defpackage;

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
public final class v0 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public v0(int i, qh7 qh7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = qh7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        u51 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((cxc) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((l) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((hl2) view).c(z3, true);
                return;
            case 3:
                ((wx1) obj).t8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                y42 y42Var = ((ChatAttachAlertPhotoLayout) obj).d;
                y42Var.j2.getActionBarMenuOnItemClick().b(i3);
                y42Var.k2.y(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                fa4 fa4Var = (fa4) obj;
                if (fa4Var.n != null && i3 != fa4Var.s) {
                    yrc yrcVar = fa4Var.r;
                    if (yrcVar != null) {
                        yrcVar.A = i3;
                    }
                    fa4Var.b(i3, true);
                    fa4Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((gh4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                ki4 ki4Var = (ki4) obj;
                ii4 ii4Var = ki4Var.O;
                if (ii4Var != null && i3 < ii4Var.l.size()) {
                    ((ei4) ki4Var.O.l.get(i3)).getClass();
                    ((ei4) ki4Var.O.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((rk5) obj).k1.x(i3, true);
                return;
            case 10:
                rk5 rk5Var = (rk5) ((pn5) obj).d;
                rk5Var.A0(i3);
                rk5Var.dismiss();
                return;
            case 11:
                pw6 pw6Var = (pw6) obj;
                if (!pw6Var.c.s() && !pw6Var.c.L) {
                    int v0 = pw6Var.v0(i3);
                    if (pw6Var.c.getCurrentPosition() == v0) {
                        e j0 = pw6Var.j0();
                        if (j0 instanceof ow6) {
                            ((ow6) j0).y();
                            return;
                        }
                        return;
                    }
                    pw6Var.C0(v0, true);
                    pw6Var.c.E(v0);
                    return;
                }
                return;
            case 12:
                ((qz6) obj).V.l1(i3 + 8);
                return;
            case 13:
                qtb qtbVar = (qtb) obj;
                boolean contains = qtbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = qtbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        qtbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                cn.e0(qtbVar.b, new bi7(qtbVar, (byte) 3));
                return;
            case 14:
                ((o08) obj).E1(i3);
                return;
            case 15:
                qa8 qa8Var = (qa8) obj;
                if (qa8Var.e.getAdapter() instanceof h84) {
                    n94 n94Var = ((h84) qa8Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && n94Var.A1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        n94Var.O(true, false, z);
                        return;
                    } else if (i3 == 0 && n94Var.z1) {
                        n94Var.O(true, true, false);
                        return;
                    }
                }
                qa8Var.e.x(i3, false);
                return;
            case 16:
                rn8 rn8Var = (rn8) obj;
                o8 o8Var = rn8Var.O;
                if (o8Var != null && o8Var.isShowing()) {
                    rn8Var.O.d(true);
                }
                if (i3 == 0) {
                    el.J(rn8Var.getParentActivity(), rn8Var.L.a(), new nn8(rn8Var, (byte) 4));
                    return;
                }
                rn8Var.h0(rn8Var.b, rn8Var.c, true, 0);
                rn8Var.finishFragment();
                return;
            case 17:
                gp8 gp8Var = (gp8) obj;
                o8 o8Var2 = gp8Var.q0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    gp8Var.q0.d(true);
                }
                if (i3 == 0) {
                    el.J(gp8Var.getParentActivity(), gp8Var.Y.a(), new yo8(gp8Var, (byte) 2));
                    return;
                } else {
                    gp8Var.q0(0, true);
                    return;
                }
            case 18:
                qh7 qh7Var = (qh7) obj;
                int i4 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    cn.g3(new vk7(epa.B(i3), qh7.E0(qh7Var.k), qh7Var.i1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((e49) obj).b.x(i3, true);
                return;
            case 20:
                b6d b6dVar = (b6d) obj;
                if (b6dVar.b0 == null && view.getAlpha() != 0.0f) {
                    b6dVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i3 == 0) {
                    g69 g69Var = profileActivity.R;
                    if (!g69Var.r1) {
                        if (a1b.z0(g69Var.getClosestTab())) {
                            g69 g69Var2 = profileActivity.R;
                            profileActivity.R.a1(g69Var2.y1(g69Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().q5()) {
                            profileActivity.showDialog(new a19((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            uub D = uub.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new q79(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (a1b.z0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    g69 g69Var3 = profileActivity.R;
                    int y1 = g69Var3.y1(g69Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().S1().v(y1, a);
                    k91 k91Var = profileActivity.M5;
                    if (k91Var != null) {
                        k91Var.run();
                        profileActivity.M5 = null;
                    }
                    u51.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<qh7> actionModeSelected = profileActivity.R.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i5 = 0; i5 < actionModeSelected.size(); i5++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i5).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.R.E(false);
                    if (!arrayList2.isEmpty()) {
                        vk7 vk7Var = new vk7(profileActivity, a, y1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().S1().e0(y1, a, arrayList2);
                        b61.b0(profileActivity).K(2131623980, cn.W2(uo6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), uo6.M0(2131743334, null), vk7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                k91 k91Var2 = profileActivity.M5;
                if (k91Var2 != null) {
                    k91Var2.run();
                    profileActivity.M5 = null;
                }
                u51.e();
                if (profileActivity.R.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<qh7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
                if (actionModeSelected2 != null) {
                    i = 0;
                    for (int i6 = 0; i6 < actionModeSelected2.size(); i6++) {
                        TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i6).l;
                        if (storyItem2 != null) {
                            arrayList3.add(storyItem2);
                            i++;
                        }
                    }
                } else {
                    i = 0;
                }
                profileActivity.R.E(false);
                if (z2) {
                    profileActivity.R.l1(8);
                }
                if (!arrayList3.isEmpty()) {
                    boolean[] zArr2 = new boolean[arrayList3.size()];
                    for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                        TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i7);
                        zArr2[i7] = storyItem3.pinned;
                        storyItem3.pinned = z2;
                    }
                    profileActivity.getMessagesController().S1().q0(e, arrayList3, false);
                    boolean[] zArr3 = {false};
                    boolean z5 = z2;
                    profileActivity.M5 = new k91(profileActivity, e, arrayList3, z2, (byte) 9);
                    dn7 dn7Var = new dn7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = b61.b0(profileActivity).L(2131623990, uo6.G(i, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743334, null), dn7Var).j();
                    } else {
                        j = b61.b0(profileActivity).J(2131623980, uo6.G(i, "StoryArchived", new Object[0]), uo6.M0(2131743334, null), 5000, false, dn7Var).j();
                    }
                    j.w = new x39(profileActivity, zArr3, (byte) 12);
                    return;
                }
                return;
            case 22:
                lg9 lg9Var = ((wf9) obj).h;
                wh5 wh5Var = lg9Var.d;
                ArrayList arrayList4 = lg9Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    lg9Var.w = true;
                    lg9Var.h.a(i3, true);
                    int i8 = ((uf9) arrayList4.get(i3)).d;
                    int K0 = wh5Var.K0();
                    if ((wh5Var.m(i8) == null && Math.abs(i8 - K0) > lg9Var.r * 9) || !xwa.c()) {
                        lg9Var.c.I0();
                        c97 c97Var = lg9Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        c97Var.b = i2;
                        c97Var.d(i8, 0, false, false);
                        return;
                    }
                    ci6 ci6Var = new ci6(lg9Var.getContext());
                    ci6Var.a = ((uf9) arrayList4.get(i3)).d;
                    wh5Var.v0(ci6Var);
                    return;
                }
                return;
            case 23:
                sk skVar = (sk) obj;
                EditTextBoldCursor editTextBoldCursor = skVar.l1;
                cn.x1(editTextBoldCursor);
                skVar.m1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                skVar.dismiss();
                return;
            case 24:
                ((kx9) obj).T.h4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                p9b p9bVar = ((q9b) obj).d2;
                int i10 = p9b.w;
                p9bVar.a(i3);
                return;
            case 27:
                ((p9b) obj).a(i3);
                return;
            default:
                mkb mkbVar = (mkb) obj;
                mkbVar.l0.E(i3);
                mkbVar.x0(i3, true);
                return;
        }
    }

    public v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
