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

    public v0(int i, dc7 dc7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = dc7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        o41 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ubf) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((l) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((oi2) view).c(z3, true);
                return;
            case 3:
                ((yv1) obj).w8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                w22 w22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                w22Var.j2.getActionBarMenuOnItemClick().b(i3);
                w22Var.k2.x(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                m64 m64Var = (m64) obj;
                if (m64Var.n != null && i3 != m64Var.s) {
                    v6f v6fVar = m64Var.r;
                    if (v6fVar != null) {
                        v6fVar.A = i3;
                    }
                    m64Var.b(i3, true);
                    m64Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((jd4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                ne4 ne4Var = (ne4) obj;
                le4 le4Var = ne4Var.O;
                if (le4Var != null && i3 < le4Var.l.size()) {
                    ((he4) ne4Var.O.l.get(i3)).getClass();
                    ((he4) ne4Var.O.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((pf5) obj).k1.x(i3, true);
                return;
            case 10:
                pf5 pf5Var = (pf5) ((ci5) obj).d;
                pf5Var.z0(i3);
                pf5Var.dismiss();
                return;
            case 11:
                yq6 yq6Var = (yq6) obj;
                if (!yq6Var.c.s() && !yq6Var.c.L) {
                    int v0 = yq6Var.v0(i3);
                    if (yq6Var.c.getCurrentPosition() == v0) {
                        e k0 = yq6Var.k0();
                        if (k0 instanceof xq6) {
                            ((xq6) k0).y();
                            return;
                        }
                        return;
                    }
                    yq6Var.C0(v0, true);
                    yq6Var.c.E(v0);
                    return;
                }
                return;
            case 12:
                ((gu6) obj).V.m1(i3 + 8);
                return;
            case 13:
                okb okbVar = (okb) obj;
                boolean contains = okbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = okbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        okbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                nm.e0(okbVar.b, new mc7(okbVar, (byte) 3));
                return;
            case 14:
                ((xu7) obj).E1(i3);
                return;
            case 15:
                l58 l58Var = (l58) obj;
                if (l58Var.e.getAdapter() instanceof p44) {
                    u54 u54Var = ((p44) l58Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && u54Var.A1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        u54Var.O(true, false, z);
                        return;
                    } else if (i3 == 0 && u54Var.z1) {
                        u54Var.O(true, true, false);
                        return;
                    }
                }
                l58Var.e.x(i3, false);
                return;
            case 16:
                wh8 wh8Var = (wh8) obj;
                m8 m8Var = wh8Var.O;
                if (m8Var != null && m8Var.isShowing()) {
                    wh8Var.O.d(true);
                }
                if (i3 == 0) {
                    qk.J(wh8Var.getParentActivity(), wh8Var.L.a(), new sh8(wh8Var, (byte) 4));
                    return;
                }
                wh8Var.i0(wh8Var.b, wh8Var.c, true, 0);
                wh8Var.finishFragment();
                return;
            case 17:
                kj8 kj8Var = (kj8) obj;
                m8 m8Var2 = kj8Var.q0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    kj8Var.q0.d(true);
                }
                if (i3 == 0) {
                    qk.J(kj8Var.getParentActivity(), kj8Var.Y.a(), new dj8(kj8Var, (byte) 2));
                    return;
                } else {
                    kj8Var.r0(0, true);
                    return;
                }
            case 18:
                dc7 dc7Var = (dc7) obj;
                int i4 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    nm.h3(new ef7(oha.B(i3), dc7.E0(dc7Var.k), dc7Var.j1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((cy8) obj).b.x(i3, true);
                return;
            case 20:
                flf flfVar = (flf) obj;
                if (flfVar.b0 == null && view.getAlpha() != 0.0f) {
                    flfVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i3 == 0) {
                    e09 e09Var = profileActivity.R;
                    if (!e09Var.r1) {
                        if (nsa.A0(e09Var.getClosestTab())) {
                            e09 e09Var2 = profileActivity.R;
                            profileActivity.R.b1(e09Var2.z1(e09Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().p5()) {
                            profileActivity.showDialog(new dv8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            rlb D = rlb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new u09(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (nsa.A0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    e09 e09Var3 = profileActivity.R;
                    int z1 = e09Var3.z1(e09Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().S1().v(z1, a);
                    c81 c81Var = profileActivity.M5;
                    if (c81Var != null) {
                        c81Var.run();
                        profileActivity.M5 = null;
                    }
                    o41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<dc7> actionModeSelected = profileActivity.R.getActionModeSelected();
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
                        ef7 ef7Var = new ef7(profileActivity, a, z1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().S1().e0(z1, a, arrayList2);
                        v41.b0(profileActivity).K(2131623980, nm.X2(fj6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), fj6.M0(2131743300, null), ef7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                c81 c81Var2 = profileActivity.M5;
                if (c81Var2 != null) {
                    c81Var2.run();
                    profileActivity.M5 = null;
                }
                o41.e();
                if (profileActivity.R.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<dc7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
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
                    profileActivity.M5 = new c81(profileActivity, e, arrayList3, z2, (byte) 9);
                    sh7 sh7Var = new sh7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = v41.b0(profileActivity).L(2131623990, fj6.G(i, "StorySavedTitle", new Object[0]), fj6.M0(2131743900, null), fj6.M0(2131743300, null), sh7Var).j();
                    } else {
                        j = v41.b0(profileActivity).J(2131623980, fj6.G(i, "StoryArchived", new Object[0]), fj6.M0(2131743300, null), 5000, false, sh7Var).j();
                    }
                    j.w = new zw8(profileActivity, zArr3, (byte) 17);
                    return;
                }
                return;
            case 22:
                z99 z99Var = ((l99) obj).h;
                pd5 pd5Var = z99Var.d;
                ArrayList arrayList4 = z99Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    z99Var.w = true;
                    z99Var.h.a(i3, true);
                    int i8 = ((j99) arrayList4.get(i3)).d;
                    int K0 = pd5Var.K0();
                    if ((pd5Var.m(i8) == null && Math.abs(i8 - K0) > z99Var.r * 9) || !apa.c()) {
                        z99Var.c.I0();
                        t37 t37Var = z99Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        t37Var.b = i2;
                        t37Var.d(i8, 0, false, false);
                        return;
                    }
                    yb6 yb6Var = new yb6(z99Var.getContext());
                    yb6Var.a = ((j99) arrayList4.get(i3)).d;
                    pd5Var.v0(yb6Var);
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
                ((qq9) obj).T.h4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                z0b z0bVar = ((a1b) obj).d2;
                int i10 = z0b.w;
                z0bVar.a(i3);
                return;
            case 27:
                ((z0b) obj).a(i3);
                return;
            default:
                sbb sbbVar = (sbb) obj;
                sbbVar.l0.E(i3);
                sbbVar.x0(i3, true);
                return;
        }
    }

    public v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
