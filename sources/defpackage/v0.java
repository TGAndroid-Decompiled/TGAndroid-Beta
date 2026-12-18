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

    public v0(int i, ug7 ug7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = ug7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        w41 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((yvc) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((l) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((gk2) view).c(z3, true);
                return;
            case 3:
                ((zw1) obj).p8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                d42 d42Var = ((ChatAttachAlertPhotoLayout) obj).d;
                d42Var.j2.getActionBarMenuOnItemClick().b(i3);
                d42Var.k2.v(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                a94 a94Var = (a94) obj;
                if (a94Var.n != null && i3 != a94Var.s) {
                    zqc zqcVar = a94Var.r;
                    if (zqcVar != null) {
                        zqcVar.A = i3;
                    }
                    a94Var.b(i3, true);
                    a94Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((eg4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                ih4 ih4Var = (ih4) obj;
                gh4 gh4Var = ih4Var.O;
                if (gh4Var != null && i3 < gh4Var.l.size()) {
                    ((ch4) ih4Var.O.l.get(i3)).getClass();
                    ((ch4) ih4Var.O.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((nj5) obj).k1.x(i3, true);
                return;
            case 10:
                nj5 nj5Var = (nj5) ((mm5) obj).d;
                nj5Var.y0(i3);
                nj5Var.dismiss();
                return;
            case 11:
                iv6 iv6Var = (iv6) obj;
                if (!iv6Var.c.s() && !iv6Var.c.L) {
                    int u0 = iv6Var.u0(i3);
                    if (iv6Var.c.getCurrentPosition() == u0) {
                        e j0 = iv6Var.j0();
                        if (j0 instanceof hv6) {
                            ((hv6) j0).x();
                            return;
                        }
                        return;
                    }
                    iv6Var.C0(u0, true);
                    iv6Var.c.E(u0);
                    return;
                }
                return;
            case 12:
                ((uy6) obj).V.k1(i3 + 8);
                return;
            case 13:
                nsb nsbVar = (nsb) obj;
                boolean contains = nsbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = nsbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        nsbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                cm.e0(nsbVar.b, new hi7(nsbVar, (byte) 2));
                return;
            case 14:
                ((pz7) obj).G1(i3);
                return;
            case 15:
                aa8 aa8Var = (aa8) obj;
                if (aa8Var.e.getAdapter() instanceof c74) {
                    i84 i84Var = ((c74) aa8Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && i84Var.A1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        i84Var.O(true, false, z);
                        return;
                    } else if (i3 == 0 && i84Var.z1) {
                        i84Var.O(true, true, false);
                        return;
                    }
                }
                aa8Var.e.x(i3, false);
                return;
            case 16:
                fn8 fn8Var = (fn8) obj;
                o8 o8Var = fn8Var.O;
                if (o8Var != null && o8Var.isShowing()) {
                    fn8Var.O.d(true);
                }
                if (i3 == 0) {
                    ek.J(fn8Var.getParentActivity(), fn8Var.L.a(), new bn8(fn8Var, (byte) 4));
                    return;
                }
                fn8Var.h0(fn8Var.b, fn8Var.c, true, 0);
                fn8Var.finishFragment();
                return;
            case 17:
                so8 so8Var = (so8) obj;
                o8 o8Var2 = so8Var.q0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    so8Var.q0.d(true);
                }
                if (i3 == 0) {
                    ek.J(so8Var.getParentActivity(), so8Var.Y.a(), new lo8(so8Var, (byte) 2));
                    return;
                } else {
                    so8Var.q0(0, true);
                    return;
                }
            case 18:
                ug7 ug7Var = (ug7) obj;
                int i4 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    cm.f3(new zj7(noa.B(i3), ug7.B0(ug7Var.k), ug7Var.f1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((q39) obj).b.x(i3, true);
                return;
            case 20:
                c5d c5dVar = (c5d) obj;
                if (c5dVar.b0 == null && view.getAlpha() != 0.0f) {
                    c5dVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.v7;
                if (i3 == 0) {
                    s59 s59Var = profileActivity.R;
                    if (!s59Var.p1) {
                        if (m0b.y0(s59Var.getClosestTab())) {
                            s59 s59Var2 = profileActivity.R;
                            profileActivity.R.Z0(s59Var2.x1(s59Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().l5()) {
                            profileActivity.showDialog(new m09((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            qtb D = qtb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new r59(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (m0b.y0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    s59 s59Var3 = profileActivity.R;
                    int x1 = s59Var3.x1(s59Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    m81 m81Var = profileActivity.G5;
                    if (m81Var != null) {
                        m81Var.run();
                        profileActivity.G5 = null;
                    }
                    w41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<ug7> actionModeSelected = profileActivity.R.getActionModeSelected();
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
                        zj7 zj7Var = new zj7(profileActivity, a, x1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        d51.b0(profileActivity).K(2131623980, cm.V2(on6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), on6.M0(2131743407, null), zj7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                m81 m81Var2 = profileActivity.G5;
                if (m81Var2 != null) {
                    m81Var2.run();
                    profileActivity.G5 = null;
                }
                w41.e();
                if (profileActivity.R.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<ug7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
                if (actionModeSelected2 != null) {
                    int i6 = 0;
                    for (int i7 = 0; i7 < actionModeSelected2.size(); i7++) {
                        TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i7).l;
                        if (storyItem2 != null) {
                            arrayList3.add(storyItem2);
                            i6++;
                        }
                    }
                    i = i6;
                } else {
                    i = 0;
                }
                profileActivity.R.E(false);
                if (z2) {
                    profileActivity.R.k1(8);
                }
                if (!arrayList3.isEmpty()) {
                    boolean[] zArr2 = new boolean[arrayList3.size()];
                    for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                        TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i8);
                        zArr2[i8] = storyItem3.pinned;
                        storyItem3.pinned = z2;
                    }
                    profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                    boolean[] zArr3 = {false};
                    boolean z5 = z2;
                    profileActivity.G5 = new m81(profileActivity, e, arrayList3, z2, (byte) 9);
                    lm7 lm7Var = new lm7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = d51.b0(profileActivity).L(2131623990, on6.G(i, "StorySavedTitle", new Object[0]), on6.M0(2131744005, null), on6.M0(2131743407, null), lm7Var).j();
                    } else {
                        j = d51.b0(profileActivity).J(2131623980, on6.G(i, "StoryArchived", new Object[0]), on6.M0(2131743407, null), 5000, false, lm7Var).j();
                    }
                    j.w = new k39(profileActivity, zArr3, (byte) 9);
                    return;
                }
                return;
            case 22:
                rf9 rf9Var = ((cf9) obj).h;
                tg5 tg5Var = rf9Var.d;
                ArrayList arrayList4 = rf9Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    rf9Var.w = true;
                    rf9Var.h.a(i3, true);
                    int i9 = ((af9) arrayList4.get(i3)).d;
                    int K0 = tg5Var.K0();
                    if ((tg5Var.m(i9) == null && Math.abs(i9 - K0) > rf9Var.r * 9) || !hwa.c()) {
                        rf9Var.c.I0();
                        f87 f87Var = rf9Var.f;
                        if (K0 < i9) {
                            i2 = 0;
                        }
                        f87Var.b = i2;
                        f87Var.d(i9, 0, false, false);
                        return;
                    }
                    vg6 vg6Var = new vg6(rf9Var.getContext());
                    vg6Var.a = ((af9) arrayList4.get(i3)).d;
                    tg5Var.v0(vg6Var);
                    return;
                }
                return;
            case 23:
                sj sjVar = (sj) obj;
                EditTextBoldCursor editTextBoldCursor = sjVar.l1;
                cm.w1(editTextBoldCursor);
                sjVar.m1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                sjVar.dismiss();
                return;
            case 24:
                ((tw9) obj).T.f4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i10 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                s8b s8bVar = ((t8b) obj).d2;
                int i11 = s8b.w;
                s8bVar.a(i3);
                return;
            case 27:
                ((s8b) obj).a(i3);
                return;
            default:
                njb njbVar = (njb) obj;
                njbVar.l0.E(i3);
                njbVar.w0(i3, true);
                return;
        }
    }

    public v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
