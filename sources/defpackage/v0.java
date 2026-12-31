package defpackage;

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_keyboard;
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

    public v0(int i, z77 z77Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = z77Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        c41 j;
        byte b = this.a;
        int i2 = 1;
        int i3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((yjf) obj).a(Integer.valueOf(i3));
                return;
            case 1:
                ((l) obj).a(Integer.valueOf(i3));
                return;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = !zArr[i3];
                zArr[i3] = z3;
                ((bh2) view).c(z3, true);
                return;
            case 3:
                ((wu1) obj).w8(i3);
                return;
            case 4:
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                s12 s12Var = ((ChatAttachAlertPhotoLayout) obj).d;
                s12Var.j2.getActionBarMenuOnItemClick().b(i3);
                s12Var.k2.x(true);
                return;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                return;
            case 6:
                o44 o44Var = (o44) obj;
                if (o44Var.n != null && i3 != o44Var.s) {
                    aff affVar = o44Var.r;
                    if (affVar != null) {
                        affVar.A = i3;
                    }
                    o44Var.b(i3, true);
                    o44Var.n.a(Integer.valueOf(i3));
                    return;
                }
                return;
            case 7:
                ((ib4) obj).c.a(Integer.valueOf(i3));
                return;
            case 8:
                mc4 mc4Var = (mc4) obj;
                kc4 kc4Var = mc4Var.O;
                if (kc4Var != null && i3 < kc4Var.l.size()) {
                    ((gc4) mc4Var.O.l.get(i3)).getClass();
                    ((gc4) mc4Var.O.l.get(i3)).c.run();
                    return;
                }
                return;
            case 9:
                ((uc5) obj).k1.x(i3, true);
                return;
            case 10:
                uc5 uc5Var = (uc5) ((uw) obj).d;
                uc5Var.y0(i3);
                uc5Var.dismiss();
                return;
            case 11:
                hn6 hn6Var = (hn6) obj;
                if (!hn6Var.c.q() && !hn6Var.c.L) {
                    int u0 = hn6Var.u0(i3);
                    if (hn6Var.c.getCurrentPosition() == u0) {
                        e j0 = hn6Var.j0();
                        if (j0 instanceof gn6) {
                            ((gn6) j0).v();
                            return;
                        }
                        return;
                    }
                    hn6Var.B0(u0, true);
                    hn6Var.c.C(u0);
                    return;
                }
                return;
            case 12:
                ((jq6) obj).V.m1(i3 + 8);
                return;
            case 13:
                kdb kdbVar = (kdb) obj;
                boolean contains = kdbVar.e.contains(Integer.valueOf(i3));
                ArrayList arrayList = kdbVar.e;
                if (contains) {
                    if (arrayList.size() > 1) {
                        kdbVar.e.remove(Integer.valueOf(i3));
                    } else {
                        return;
                    }
                } else {
                    arrayList.add(Integer.valueOf(i3));
                }
                pm.e0(kdbVar.b, new i87(kdbVar, (byte) 3));
                return;
            case 14:
                ((rq7) obj).E1(i3);
                return;
            case 15:
                b18 b18Var = (b18) obj;
                if (b18Var.e.getAdapter() instanceof u24) {
                    w34 w34Var = ((u24) b18Var.e.getAdapter()).c;
                    if ((i3 == 1 || i3 == 2) && w34Var.A1) {
                        if (i3 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        w34Var.N(true, false, z);
                        return;
                    } else if (i3 == 0 && w34Var.z1) {
                        w34Var.N(true, true, false);
                        return;
                    }
                }
                b18Var.e.x(i3, false);
                return;
            case 16:
                ad8 ad8Var = (ad8) obj;
                o8 o8Var = ad8Var.O;
                if (o8Var != null && o8Var.isShowing()) {
                    ad8Var.O.d(true);
                }
                if (i3 == 0) {
                    sk.J(ad8Var.getParentActivity(), ad8Var.L.a(), new wc8(ad8Var, (byte) 4));
                    return;
                }
                ad8Var.f0(ad8Var.b, ad8Var.c, true, 0);
                ad8Var.finishFragment();
                return;
            case 17:
                pe8 pe8Var = (pe8) obj;
                o8 o8Var2 = pe8Var.q0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    pe8Var.q0.d(true);
                }
                if (i3 == 0) {
                    sk.J(pe8Var.getParentActivity(), pe8Var.Y.a(), new he8(pe8Var, (byte) 2));
                    return;
                } else {
                    pe8Var.q0(0, true);
                    return;
                }
            case 18:
                z77 z77Var = (z77) obj;
                int i4 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    pm.h3(new bb7(hba.B(i3), z77.E0(z77Var.k), z77Var.j1(), keyboardButtonProto.getData(), (byte) 17));
                    return;
                }
                return;
            case 19:
                ((ct8) obj).b.x(i3, true);
                return;
            case 20:
                itf itfVar = (itf) obj;
                if (itfVar.b0 == null && view.getAlpha() != 0.0f) {
                    itfVar.c(i3, true);
                    return;
                }
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i3 == 0) {
                    dv8 dv8Var = profileActivity.R;
                    if (!dv8Var.r1) {
                        if (tla.A0(dv8Var.getClosestTab())) {
                            dv8 dv8Var2 = profileActivity.R;
                            profileActivity.R.b1(dv8Var2.z1(dv8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            return;
                        } else if (!profileActivity.getMessagesController().p5()) {
                            profileActivity.showDialog(new gq8((e) profileActivity, 14, true));
                            return;
                        } else {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            neb D = neb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new tv8(profileActivity);
                            D.R(null);
                            return;
                        }
                    }
                }
                if (tla.A0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    dv8 dv8Var3 = profileActivity.R;
                    int z1 = dv8Var3.z1(dv8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().S1().v(z1, a);
                    q71 q71Var = profileActivity.M5;
                    if (q71Var != null) {
                        q71Var.run();
                        profileActivity.M5 = null;
                    }
                    c41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<z77> actionModeSelected = profileActivity.R.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i5 = 0; i5 < actionModeSelected.size(); i5++) {
                            e0d e0dVar = actionModeSelected.valueAt(i5).l;
                            if (e0dVar != null) {
                                arrayList2.add(e0dVar);
                            }
                        }
                    }
                    profileActivity.R.E(false);
                    if (!arrayList2.isEmpty()) {
                        bb7 bb7Var = new bb7(profileActivity, a, z1, arrayList2, (byte) 16);
                        profileActivity.getMessagesController().S1().e0(z1, a, arrayList2);
                        j41.b0(profileActivity).K(2131623980, pm.X2(rf6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), rf6.M0(2131743298, null), bb7Var).j();
                        return;
                    }
                    return;
                }
                long e = profileActivity.getUserConfig().e();
                q71 q71Var2 = profileActivity.M5;
                if (q71Var2 != null) {
                    q71Var2.run();
                    profileActivity.M5 = null;
                }
                c41.e();
                if (profileActivity.R.getClosestTab() == 9) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                SparseArray<z77> actionModeSelected2 = profileActivity.R.getActionModeSelected();
                if (actionModeSelected2 != null) {
                    i = 0;
                    for (int i6 = 0; i6 < actionModeSelected2.size(); i6++) {
                        e0d e0dVar2 = actionModeSelected2.valueAt(i6).l;
                        if (e0dVar2 != null) {
                            arrayList3.add(e0dVar2);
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
                        e0d e0dVar3 = (e0d) arrayList3.get(i7);
                        zArr2[i7] = e0dVar3.pinned;
                        e0dVar3.pinned = z2;
                    }
                    profileActivity.getMessagesController().S1().q0(e, arrayList3, false);
                    boolean[] zArr3 = {false};
                    boolean z5 = z2;
                    profileActivity.M5 = new q71(profileActivity, e, arrayList3, z2, (byte) 9);
                    fd7 fd7Var = new fd7(profileActivity, zArr3, arrayList3, zArr2, e, (byte) 13);
                    if (z5) {
                        j = j41.b0(profileActivity).L(2131623990, rf6.G(i, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743298, null), fd7Var).j();
                    } else {
                        j = j41.b0(profileActivity).J(2131623980, rf6.G(i, "StoryArchived", new Object[0]), rf6.M0(2131743298, null), 5000, false, fd7Var).j();
                    }
                    j.w = new as8(profileActivity, zArr3, (byte) 16);
                    return;
                }
                return;
            case 22:
                r49 r49Var = ((c49) obj).h;
                va5 va5Var = r49Var.d;
                ArrayList arrayList4 = r49Var.n;
                if (i3 >= 0 && i3 < arrayList4.size()) {
                    r49Var.w = true;
                    r49Var.h.a(i3, true);
                    int i8 = ((a49) arrayList4.get(i3)).d;
                    int K0 = va5Var.K0();
                    if ((va5Var.m(i8) == null && Math.abs(i8 - K0) > r49Var.r * 9) || !oia.c()) {
                        r49Var.c.I0();
                        vz6 vz6Var = r49Var.f;
                        if (K0 < i8) {
                            i2 = 0;
                        }
                        vz6Var.b = i2;
                        vz6Var.d(i8, 0, false, false);
                        return;
                    }
                    m86 m86Var = new m86(r49Var.getContext());
                    m86Var.a = ((a49) arrayList4.get(i3)).d;
                    va5Var.v0(m86Var);
                    return;
                }
                return;
            case 23:
                ik ikVar = (ik) obj;
                EditTextBoldCursor editTextBoldCursor = ikVar.l1;
                pm.x1(editTextBoldCursor);
                ikVar.m1.a(Integer.valueOf(i3), editTextBoldCursor.getText().toString());
                ikVar.dismiss();
                return;
            case 24:
                ((zk9) obj).T.h4(i3);
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i3, scrollSlidingTextTabStrip.a.indexOfChild(view));
                return;
            case 26:
                hua huaVar = ((iua) obj).d2;
                int i10 = hua.w;
                huaVar.a(i3);
                return;
            case 27:
                ((hua) obj).a(i3);
                return;
            default:
                t4b t4bVar = (t4b) obj;
                t4bVar.l0.C(i3);
                t4bVar.w0(i3, true);
                return;
        }
    }

    public v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
