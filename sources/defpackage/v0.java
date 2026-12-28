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

    public v0(int i, xa7 xa7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = xa7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        n41 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((d8f) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((l) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((ni2) view).c(z3, true);
                return;
            case 3:
                ((yv1) obj).w8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                v22 v22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                v22Var.j2.getActionBarMenuOnItemClick().b(i3);
                v22Var.k2.x(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                l64 l64Var = (l64) obj;
                if (l64Var.n != null && i3 != l64Var.s) {
                    d3f d3fVar = l64Var.r;
                    if (d3fVar != null) {
                        d3fVar.A = i3;
                    }
                    l64Var.b(i3, true);
                    l64Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((id4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                me4 me4Var = (me4) obj;
                ke4 ke4Var = me4Var.O;
                if (ke4Var != null && i3 < ke4Var.l.size()) {
                    ((ge4) me4Var.O.l.get(i3)).getClass();
                    ((ge4) me4Var.O.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((nf5) obj).k1.x(i3, true);
                return;
            case 10:
                nf5 nf5Var = (nf5) ((ai5) obj).d;
                nf5Var.z0(i3);
                nf5Var.dismiss();
                return;
            case 11:
                dq6 dq6Var = (dq6) obj;
                if (!dq6Var.c.s() && !dq6Var.c.L) {
                    int v0 = dq6Var.v0(i3);
                    if (dq6Var.c.getCurrentPosition() == v0) {
                        e k0 = dq6Var.k0();
                        if (k0 instanceof cq6) {
                            ((cq6) k0).y();
                            return;
                        }
                        return;
                    }
                    dq6Var.C0(v0, true);
                    dq6Var.c.E(v0);
                    return;
                }
                return;
            case 12:
                ((zs6) obj).V.m1(i3 + 8);
                return;
            case 13:
                tib tibVar = (tib) obj;
                boolean contains = tibVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = tibVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        tibVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                nm.e0(tibVar.b, new gb7(tibVar, (byte) 3));
                return;
            case 14:
                ((st7) obj).E1(i3);
                return;
            case 15:
                s38 s38Var = (s38) obj;
                if (s38Var.e.getAdapter() instanceof o44) {
                    t54 t54Var = ((o44) s38Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && t54Var.A1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        t54Var.O(true, false, z);
                        return;
                    } else if (i3 == 0 && t54Var.z1) {
                        t54Var.O(true, true, false);
                        return;
                    }
                }
                s38Var.e.x(i3, false);
                return;
            case 16:
                eg8 eg8Var = (eg8) obj;
                m8 m8Var = eg8Var.O;
                if (m8Var != null && m8Var.isShowing()) {
                    eg8Var.O.d(true);
                }
                if (i3 == 0) {
                    qk.J(eg8Var.getParentActivity(), eg8Var.L.a(), new ag8(eg8Var, (byte) 4));
                    return;
                }
                eg8Var.i0(eg8Var.b, eg8Var.c, true, 0);
                eg8Var.finishFragment();
                return;
            case 17:
                sh8 sh8Var = (sh8) obj;
                m8 m8Var2 = sh8Var.q0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    sh8Var.q0.d(true);
                }
                if (i3 == 0) {
                    qk.J(sh8Var.getParentActivity(), sh8Var.Y.a(), new lh8(sh8Var, (byte) 2));
                    return;
                } else {
                    sh8Var.r0(0, true);
                    return;
                }
            case 18:
                xa7 xa7Var = (xa7) obj;
                int i4 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    nm.h3(new xd7(vfa.B(i3), xa7.E0(xa7Var.k), xa7Var.j1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((lw8) obj).b.x(i3, true);
                return;
            case 20:
                hhf hhfVar = (hhf) obj;
                if (hhfVar.b0 == null && view.getAlpha() != 0.0f) {
                    hhfVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i3 == 0) {
                    my8 my8Var = profileActivity.R;
                    if (!my8Var.r1) {
                        if (uqa.A0(my8Var.getClosestTab())) {
                            my8 my8Var2 = profileActivity.R;
                            profileActivity.R.b1(my8Var2.z1(my8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().r5()) {
                            profileActivity.showDialog(new lt8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            xjb D = xjb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new dz8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (uqa.A0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    my8 my8Var3 = profileActivity.R;
                    int z1 = my8Var3.z1(my8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().S1().v(z1, a);
                    b81 b81Var = profileActivity.M5;
                    if (b81Var != null) {
                        b81Var.run();
                        profileActivity.M5 = null;
                    }
                    n41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<xa7> actionModeSelected = profileActivity.R.getActionModeSelected();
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
                        xd7 xd7Var = new xd7(profileActivity, a, z1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().S1().e0(z1, a, arrayList2);
                        u41.b0(profileActivity).K(2131623980, nm.X2(ki6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), ki6.M0(2131743334, null), xd7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                b81 b81Var2 = profileActivity.M5;
                if (b81Var2 != null) {
                    b81Var2.run();
                    profileActivity.M5 = null;
                }
                n41.e();
                if (profileActivity.R.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<xa7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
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
                    profileActivity.R.m1(8);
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
                    profileActivity.M5 = new b81(profileActivity, e, arrayList3, z2, (byte) 9);
                    mg7 mg7Var = new mg7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = u41.b0(profileActivity).L(2131623990, ki6.G(i, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743334, null), mg7Var).j();
                    } else {
                        j = u41.b0(profileActivity).J(2131623980, ki6.G(i, "StoryArchived", new Object[0]), ki6.M0(2131743334, null), 5000, false, mg7Var).j();
                    }
                    j.w = new fw8(profileActivity, zArr3, (byte) 12);
                    return;
                }
                return;
            case 22:
                g89 g89Var = ((r79) obj).h;
                nd5 nd5Var = g89Var.d;
                ArrayList arrayList4 = g89Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    g89Var.w = true;
                    g89Var.h.a(i3, true);
                    int i8 = ((p79) arrayList4.get(i3)).d;
                    int K0 = nd5Var.K0();
                    if ((nd5Var.m(i8) == null && Math.abs(i8 - K0) > g89Var.r * 9) || !fna.c()) {
                        g89Var.c.I0();
                        m27 m27Var = g89Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        m27Var.b = i2;
                        m27Var.d(i8, 0, false, false);
                        return;
                    }
                    ub6 ub6Var = new ub6(g89Var.getContext());
                    ub6Var.a = ((p79) arrayList4.get(i3)).d;
                    nd5Var.v0(ub6Var);
                    return;
                }
                return;
            case 23:
                gk gkVar = (gk) obj;
                EditTextBoldCursor editTextBoldCursor = gkVar.l1;
                nm.x1(editTextBoldCursor);
                gkVar.m1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                gkVar.dismiss();
                return;
            case 24:
                ((xo9) obj).T.h4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                fza fzaVar = ((gza) obj).d2;
                int i10 = fza.w;
                fzaVar.a(i3);
                return;
            case 27:
                ((fza) obj).a(i3);
                return;
            default:
                z9b z9bVar = (z9b) obj;
                z9bVar.l0.E(i3);
                z9bVar.x0(i3, true);
                return;
        }
    }

    public v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
