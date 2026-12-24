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

    public v0(int i, fi7 fi7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = fi7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        w51 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((kyc) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((l) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((jl2) view).c(z3, true);
                return;
            case 3:
                ((yx1) obj).s8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                a52 a52Var = ((ChatAttachAlertPhotoLayout) obj).d;
                a52Var.j2.getActionBarMenuOnItemClick().b(i3);
                a52Var.k2.x(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                ha4 ha4Var = (ha4) obj;
                if (ha4Var.n != null && i3 != ha4Var.s) {
                    htc htcVar = ha4Var.r;
                    if (htcVar != null) {
                        htcVar.A = i3;
                    }
                    ha4Var.b(i3, true);
                    ha4Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((ih4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                mi4 mi4Var = (mi4) obj;
                ki4 ki4Var = mi4Var.O;
                if (ki4Var != null && i3 < ki4Var.l.size()) {
                    ((gi4) mi4Var.O.l.get(i3)).getClass();
                    ((gi4) mi4Var.O.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((vk5) obj).k1.x(i3, true);
                return;
            case 10:
                vk5 vk5Var = (vk5) ((tn5) obj).d;
                vk5Var.A0(i3);
                vk5Var.dismiss();
                return;
            case 11:
                sw6 sw6Var = (sw6) obj;
                if (!sw6Var.c.s() && !sw6Var.c.L) {
                    int u0 = sw6Var.u0(i3);
                    if (sw6Var.c.getCurrentPosition() == u0) {
                        e j0 = sw6Var.j0();
                        if (j0 instanceof rw6) {
                            ((rw6) j0).y();
                            return;
                        }
                        return;
                    }
                    sw6Var.C0(u0, true);
                    sw6Var.c.E(u0);
                    return;
                }
                return;
            case 12:
                ((f07) obj).V.l1(i3 + 8);
                return;
            case 13:
                oub oubVar = (oub) obj;
                boolean contains = oubVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = oubVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        oubVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                cn.e0(oubVar.b, new sj7(oubVar, (byte) 2));
                return;
            case 14:
                ((c18) obj).E1(i3);
                return;
            case 15:
                pb8 pb8Var = (pb8) obj;
                if (pb8Var.e.getAdapter() instanceof j84) {
                    p94 p94Var = ((j84) pb8Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && p94Var.A1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        p94Var.O(true, false, z);
                        return;
                    } else if (i3 == 0 && p94Var.z1) {
                        p94Var.O(true, true, false);
                        return;
                    }
                }
                pb8Var.e.x(i3, false);
                return;
            case 16:
                ro8 ro8Var = (ro8) obj;
                o8 o8Var = ro8Var.O;
                if (o8Var != null && o8Var.isShowing()) {
                    ro8Var.O.d(true);
                }
                if (i3 == 0) {
                    el.J(ro8Var.getParentActivity(), ro8Var.L.a(), new no8(ro8Var, (byte) 4));
                    return;
                }
                ro8Var.h0(ro8Var.b, ro8Var.c, true, 0);
                ro8Var.finishFragment();
                return;
            case 17:
                gq8 gq8Var = (gq8) obj;
                o8 o8Var2 = gq8Var.q0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    gq8Var.q0.d(true);
                }
                if (i3 == 0) {
                    el.J(gq8Var.getParentActivity(), gq8Var.Y.a(), new xp8(gq8Var, (byte) 2));
                    return;
                } else {
                    gq8Var.q0(0, true);
                    return;
                }
            case 18:
                fi7 fi7Var = (fi7) obj;
                int i4 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    cn.g3(new ll7(eqa.B(i3), fi7.E0(fi7Var.k), fi7Var.i1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((d59) obj).b.x(i3, true);
                return;
            case 20:
                l7d l7dVar = (l7d) obj;
                if (l7dVar.b0 == null && view.getAlpha() != 0.0f) {
                    l7dVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i3 == 0) {
                    f79 f79Var = profileActivity.R;
                    if (!f79Var.r1) {
                        if (a2b.z0(f79Var.getClosestTab())) {
                            f79 f79Var2 = profileActivity.R;
                            profileActivity.R.a1(f79Var2.y1(f79Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().p5()) {
                            profileActivity.showDialog(new z19((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            svb D = svb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new n89(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (a2b.z0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    f79 f79Var3 = profileActivity.R;
                    int y1 = f79Var3.y1(f79Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().R1().v(y1, a);
                    m91 m91Var = profileActivity.M5;
                    if (m91Var != null) {
                        m91Var.run();
                        profileActivity.M5 = null;
                    }
                    w51.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<fi7> actionModeSelected = profileActivity.R.getActionModeSelected();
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
                        ll7 ll7Var = new ll7(profileActivity, a, y1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().R1().e0(y1, a, arrayList2);
                        d61.b0(profileActivity).K(2131623980, cn.W2(xo6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), xo6.M0(2131743331, null), ll7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                m91 m91Var2 = profileActivity.M5;
                if (m91Var2 != null) {
                    m91Var2.run();
                    profileActivity.M5 = null;
                }
                w51.e();
                if (profileActivity.R.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<fi7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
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
                    profileActivity.getMessagesController().R1().q0(e, arrayList3, false);
                    boolean[] zArr3 = {false};
                    boolean z5 = z2;
                    profileActivity.M5 = new m91(profileActivity, e, arrayList3, z2, (byte) 9);
                    sn7 sn7Var = new sn7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = d61.b0(profileActivity).L(2131623990, xo6.G(i, "StorySavedTitle", new Object[0]), xo6.M0(2131743931, null), xo6.M0(2131743331, null), sn7Var).j();
                    } else {
                        j = d61.b0(profileActivity).J(2131623980, xo6.G(i, "StoryArchived", new Object[0]), xo6.M0(2131743331, null), 5000, false, sn7Var).j();
                    }
                    j.w = new l49(profileActivity, zArr3, (byte) 15);
                    return;
                }
                return;
            case 22:
                kh9 kh9Var = ((wg9) obj).h;
                ai5 ai5Var = kh9Var.d;
                ArrayList arrayList4 = kh9Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    kh9Var.w = true;
                    kh9Var.h.a(i3, true);
                    int i8 = ((ug9) arrayList4.get(i3)).d;
                    int K0 = ai5Var.K0();
                    if ((ai5Var.m(i8) == null && Math.abs(i8 - K0) > kh9Var.r * 9) || !yxa.c()) {
                        kh9Var.c.I0();
                        r97 r97Var = kh9Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        r97Var.b = i2;
                        r97Var.d(i8, 0, false, false);
                        return;
                    }
                    ei6 ei6Var = new ei6(kh9Var.getContext());
                    ei6Var.a = ((ug9) arrayList4.get(i3)).d;
                    ai5Var.v0(ei6Var);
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
                ((ly9) obj).T.g4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                oab oabVar = ((pab) obj).d2;
                int i10 = oab.w;
                oabVar.a(i3);
                return;
            case 27:
                ((oab) obj).a(i3);
                return;
            default:
                llb llbVar = (llb) obj;
                llbVar.l0.E(i3);
                llbVar.x0(i3, true);
                return;
        }
    }

    public v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
