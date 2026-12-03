package defpackage;

import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.WallpapersListActivity;
public final class o20 extends n7 {
    public final byte a;
    public final Object b;

    public o20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                rl3 rl3Var = (rl3) obj;
                r7 r7Var = rl3Var.F1;
                if (r7Var != null) {
                    r7Var.setVisibility(0);
                }
                if (rl3Var.p2 != null) {
                    rl3Var.finishFragment();
                    return false;
                }
                return true;
            case 18:
                ((re8) obj).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override
    public final boolean c() {
        a aVar;
        switch (this.a) {
            case 10:
                rl3 rl3Var = (rl3) this.b;
                aVar = ((e) rl3Var).actionBar;
                if (!aVar.B() && rl3Var.X3 == null) {
                    return true;
                }
                return false;
            default:
                return super.c();
        }
    }

    @Override
    public final Animator e() {
        switch (this.a) {
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z = profileActivity.X1;
                profileActivity.X1 = !z;
                if (z) {
                    hra hraVar = profileActivity.U0;
                    hraVar.e.clearFocus();
                    ol.u1(hraVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.l3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                r2d r2dVar = wallpapersListActivity.I;
                r2dVar.n = null;
                r2dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(of6.M0(2131745531, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        d25 d25Var;
        byte b = this.a;
        kn4 kn4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                f30 f30Var = (f30) obj;
                if (f30Var.m1) {
                    f30Var.l1 = false;
                    f30Var.m1 = false;
                    f30Var.p0 = true;
                    f30Var.p1.E(null);
                    r7 r7Var = f30Var.Z1;
                    if (r7Var != null) {
                        r7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xg1 xg1Var = (xg1) obj;
                xg1Var.x0 = "";
                xg1Var.J.setVisibility(0);
                if (xg1Var.V) {
                    xg1Var.V = false;
                    xg1Var.X0(true);
                    return;
                }
                return;
            case 2:
                c52 c52Var = (c52) obj;
                c52Var.n0 = false;
                c52Var.S.setVisibility(0);
                q42 q42Var = c52Var.K;
                rc9 adapter = q42Var.getAdapter();
                u42 u42Var = c52Var.M;
                if (adapter != u42Var) {
                    q42Var.setAdapter(u42Var);
                    int i = c52Var.o0;
                    if (i != -1 && i < u42Var.b()) {
                        c52Var.Q.g1(c52Var.o0, c52Var.p0);
                    }
                }
                c52Var.o0 = -1;
                u42Var.f();
                c52Var.P.Y(null, true);
                return;
            case 3:
                c62 c62Var = (c62) obj;
                c62Var.u0 = false;
                c62Var.v0 = false;
                c62Var.i0.G(null);
                c62Var.x0();
                c62Var.g0.setVisibility(0);
                c62Var.e0.setVisibility(0);
                c62Var.h0.setVisibility(8);
                c62Var.L.setVisibility(8);
                c62Var.y0();
                return;
            case 4:
                cc2 cc2Var = (cc2) obj;
                cc2Var.e.F(null);
                cc2Var.O = false;
                cc2Var.b.setAdapter(cc2Var.a);
                cc2Var.a.f();
                cc2Var.b.setFastScrollVisible(true);
                cc2Var.b.setVerticalScrollBarEnabled(false);
                cc2Var.d.setShowAtCenter(false);
                cc2Var.d.b();
                return;
            case 5:
                rh2 rh2Var = (rh2) obj;
                rh2Var.e.F(null);
                rh2Var.o1 = false;
                ru ruVar = rh2Var.c;
                ruVar.X1 = false;
                ruVar.Y1 = false;
                ruVar.setAdapter(rh2Var.a);
                rh2Var.a.f();
                rh2Var.c.setFastScrollVisible(true);
                rh2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                ri2 ri2Var = (ri2) obj;
                ri2Var.n = null;
                wa waVar = ri2Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.h.G(null);
                contactsActivity.c0 = null;
                contactsActivity.E = false;
                contactsActivity.y = false;
                contactsActivity.d.setAdapter(contactsActivity.b);
                contactsActivity.d.setSectionsType(1);
                contactsActivity.b.f();
                contactsActivity.d.setFastScrollVisible(true);
                contactsActivity.d.setVerticalScrollBarEnabled(false);
                contactsActivity.f0();
                return;
            case 8:
                h03 h03Var = (h03) obj;
                u42 u42Var2 = h03Var.d;
                u42Var2.getClass();
                u42Var2.e = null;
                h03Var.f = false;
                h03Var.e = false;
                h03Var.a.setAdapter(h03Var.c);
                h03Var.a.setFastScrollVisible(true);
                return;
            case 9:
                zh3 zh3Var = (zh3) obj;
                zh3Var.a.getActionBar().r(false);
                zh3Var.b.getActionBar().r(false);
                return;
            case 10:
                rl3 rl3Var = (rl3) obj;
                el3 el3Var = rl3Var.Y;
                if (el3Var != null) {
                    ArrayList arrayList = el3Var.H;
                    if (!arrayList.isEmpty() && el3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((jk4) arrayList.get(i2)).h) {
                                ((vk3) el3Var.J).a((jk4) arrayList.get(i2));
                            }
                        }
                    }
                }
                rl3Var.l2 = false;
                rl3Var.m2 = false;
                ql3 ql3Var = rl3Var.f0[0];
                if (ql3Var != null) {
                    nl3 nl3Var = ql3Var.a;
                    if (rl3Var.Y2 == 0) {
                        kn4Var = ql3Var.x;
                    }
                    nl3Var.setEmptyView(kn4Var);
                    rl3Var.k5(false, false, true, false);
                }
                rl3Var.w5(false, false);
                ds7.e().k(272, Boolean.TRUE);
                rl3Var.Y.setCloseButtonVisible(false);
                rl3Var.v5(true);
                rl3Var.X2();
                d25Var = ((e) rl3Var).glassEngine;
                d25Var.g();
                return;
            case 11:
                ((j05) obj).Y0(null);
                return;
            case 12:
                gh5 gh5Var = (gh5) obj;
                if (gh5Var.N) {
                    gh5Var.f.E(null);
                    gh5Var.N = false;
                    gh5Var.d.setAdapter(gh5Var.e);
                    return;
                }
                return;
            case 13:
                ((cw5) obj).c0();
                return;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.m0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                }
                return;
            case 15:
                ug6 ug6Var = (ug6) obj;
                ug6Var.u0 = false;
                ug6Var.v0 = false;
                ug6Var.T.G(null);
                ug6Var.O0();
                hra hraVar = ug6Var.W;
                if (hraVar != null) {
                    hraVar.setVisibility(0);
                }
                ug6Var.R.setVisibility(0);
                ug6Var.P.setVisibility(0);
                ug6Var.S.setAdapter(null);
                ug6Var.S.setVisibility(8);
                ug6Var.N0(false);
                return;
            case 16:
                q47 q47Var = (q47) ((ov0) obj).b;
                q47Var.y = false;
                q47Var.j(null);
                return;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(of6.M0(2131747929, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                return;
            case 18:
            case 19:
            default:
                return;
            case 20:
                xi9 xi9Var = (xi9) obj;
                xi9Var.p0(true);
                ol.r(xi9Var.L);
                xi9Var.K = null;
                xi9Var.e.s(null);
                return;
            case 21:
                oj9 oj9Var = (oj9) obj;
                oj9Var.f = null;
                if (oj9Var.b != null) {
                    oj9Var.d.setVisibility(8);
                    oj9Var.b.setAdapter(oj9Var.a);
                    return;
                }
                return;
            case 22:
                fha fhaVar = (fha) obj;
                fhaVar.a.a(false, true);
                fhaVar.o0(false, true);
                fhaVar.c.g3.O(false);
                return;
            case 23:
                syb sybVar = (syb) obj;
                sybVar.d = false;
                sybVar.e = null;
                sybVar.a.g3.O(true);
                sybVar.a.z0(0);
                return;
            case 24:
                ((q5c) obj).x0(false);
                return;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.H);
                wallpapersListActivity.G.invalidate();
                wallpapersListActivity.I.E(null, true);
                wallpapersListActivity.K.setSearchFieldCaption(null);
                f();
                return;
        }
    }

    @Override
    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o20.i():void");
    }

    @Override
    public final void j(jk4 jk4Var) {
        switch (this.a) {
            case 2:
                c52 c52Var = (c52) this.b;
                b52 b52Var = c52Var.P;
                b52Var.S.remove(jk4Var);
                b52Var.Y(c52Var.R.getSearchField().getText().toString(), false);
                b52Var.a0(null, null, true);
                return;
            case 24:
            default:
                return;
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                xg1 xg1Var = (xg1) obj;
                xg1Var.V = true;
                xg1Var.x0 = editTextBoldCursor.getText().toString();
                xg1Var.X0(true);
                return;
            case 18:
                re8 re8Var = (re8) obj;
                re8Var.a.getActionBar().H();
                re8Var.b.getActionBar().H();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        lc9 lc9Var;
        int b;
        ru ruVar;
        yk3 yk3Var;
        r2a r2aVar;
        rc9 rc9Var;
        byte b2 = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                f30 f30Var = (f30) obj;
                e30 e30Var = f30Var.p1;
                if (length > 0) {
                    e30Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                f30Var.l1 = false;
                e30Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((c52) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                c62 c62Var = (c62) obj;
                gd gdVar = c62Var.e0;
                ru ruVar2 = c62Var.g0;
                lc9 lc9Var2 = c62Var.h0;
                z52 z52Var = c62Var.i0;
                if (z52Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        c62Var.v0 = true;
                        c62Var.N.setShowSearchProgress(true);
                        ruVar2.setVisibility(8);
                        gdVar.setVisibility(8);
                        c62Var.y0();
                        if (lc9Var2.getAdapter() != z52Var) {
                            lc9Var2.setAdapter(z52Var);
                        }
                        lc9Var2.setVisibility(0);
                        c62Var.w0 = z52Var.f.isEmpty();
                        c62Var.x0();
                    } else {
                        ruVar2.setVisibility(0);
                        gdVar.setVisibility(0);
                        lc9Var2.setAdapter(null);
                        c62Var.y0();
                        lc9Var2.setVisibility(8);
                        c62Var.L.setVisibility(8);
                    }
                    z52Var.G(obj2);
                    return;
                }
                return;
            case 4:
                cc2 cc2Var = (cc2) obj;
                if (cc2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (lc9Var = cc2Var.b) != null) {
                        rc9 adapter = lc9Var.getAdapter();
                        bc2 bc2Var = cc2Var.e;
                        if (adapter != bc2Var) {
                            cc2Var.b.setAdapter(bc2Var);
                            cc2Var.e.f();
                            cc2Var.b.setFastScrollVisible(false);
                            cc2Var.b.setVerticalScrollBarEnabled(true);
                            cc2Var.d.b();
                        }
                    }
                    cc2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                rh2 rh2Var = (rh2) obj;
                if (rh2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (rh2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = rh2Var.c.getAdapter().b();
                    }
                    rh2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (ruVar = rh2Var.c) != null) {
                        rc9 adapter2 = ruVar.getAdapter();
                        nh2 nh2Var = rh2Var.a;
                        if (adapter2 != nh2Var) {
                            ru ruVar3 = rh2Var.c;
                            ruVar3.X1 = false;
                            ruVar3.Y1 = false;
                            ruVar3.setAdapter(nh2Var);
                            if (b == 0) {
                                rh2Var.C0(0);
                            }
                        }
                    }
                    rh2Var.D1.setVisibility(8);
                    rh2Var.C1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                ri2 ri2Var = (ri2) obj;
                ri2Var.n = editTextBoldCursor.getText().toString();
                wa waVar = ri2Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (contactsActivity.h != null) {
                    String obj5 = editTextBoldCursor.getText().toString();
                    contactsActivity.c0 = obj5;
                    if (!obj5.isEmpty()) {
                        contactsActivity.y = true;
                        lc9 lc9Var3 = contactsActivity.d;
                        if (lc9Var3 != null) {
                            lc9Var3.setAdapter(contactsActivity.h);
                            contactsActivity.d.setSectionsType(0);
                            contactsActivity.h.f();
                            contactsActivity.d.setFastScrollVisible(false);
                            contactsActivity.d.setVerticalScrollBarEnabled(true);
                        }
                        contactsActivity.c.e(true, true);
                        contactsActivity.h.G(obj5);
                        return;
                    }
                    contactsActivity.y = false;
                    contactsActivity.h.G(null);
                    lc9 lc9Var4 = contactsActivity.d;
                    if (lc9Var4 != null) {
                        lc9Var4.setAdapter(contactsActivity.b);
                        contactsActivity.d.setSectionsType(1);
                        contactsActivity.d.setFastScrollVisible(true);
                        contactsActivity.d.setVerticalScrollBarEnabled(false);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                String obj6 = editTextBoldCursor.getText().toString();
                boolean isEmpty = TextUtils.isEmpty(obj6);
                h03 h03Var = (h03) obj;
                u42 u42Var = h03Var.d;
                if (isEmpty) {
                    u42Var.getClass();
                    u42Var.e = null;
                    h03Var.e = false;
                    h03Var.a.setAdapter(h03Var.c);
                    h03Var.a.setFastScrollVisible(true);
                    return;
                }
                u42Var.getClass();
                if (obj6 == null) {
                    u42Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) u42Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    u42Var.h = timer2;
                    timer2.schedule(new f03(u42Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    h03Var.e = true;
                    return;
                }
                return;
            case 9:
                zh3 zh3Var = (zh3) obj;
                zh3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                zh3Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                rl3 rl3Var = (rl3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((yk3Var = rl3Var.D0) != null && (r2aVar = yk3Var.e0) != null && r2aVar.M()) || rl3Var.v3 || rl3Var.L)) {
                    rl3Var.m2 = true;
                    if (!rl3Var.s3) {
                        rl3Var.k5(true, false, true, false);
                    }
                }
                yk3 yk3Var2 = rl3Var.D0;
                if (yk3Var2 != null) {
                    View currentView = yk3Var2.getCurrentView();
                    boolean z2 = !yk3Var2.h0;
                    if (!TextUtils.isEmpty(yk3Var2.N0)) {
                        z = z2;
                    }
                    yk3Var2.N0 = obj7;
                    yk3Var2.O(currentView, yk3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((j05) obj).Y0(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                gh5 gh5Var = (gh5) obj;
                gh5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != gh5Var.N) {
                    gh5Var.N = z3;
                    lc9 lc9Var5 = gh5Var.d;
                    if (lc9Var5 != null) {
                        if (!isEmpty2) {
                            rc9Var = gh5Var.f;
                        } else {
                            rc9Var = gh5Var.e;
                        }
                        lc9Var5.setAdapter(rc9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                cw5 cw5Var = (cw5) obj;
                if (editTextBoldCursor.length() != 0) {
                    cw5Var.y = true;
                    zv5 zv5Var = cw5Var.s;
                    if (!zv5Var.h) {
                        zv5Var.h = true;
                        zv5Var.f();
                    }
                    cw5Var.s.E(editTextBoldCursor.getText().toString());
                    cw5Var.h.setFastScrollVisible(false);
                    cw5Var.h.setVerticalScrollBarEnabled(true);
                    cw5Var.r.e(true, true);
                    cw5Var.r.setStickerType(1);
                    cw5Var.r.d.setText(of6.M0(2131747885, null));
                    cw5Var.r.e.setText(of6.M0(2131745522, null));
                    return;
                }
                cw5Var.c0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.m0(obj9);
                int length2 = obj9.length();
                lc9 lc9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (lc9Var6 != null) {
                        lc9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (lc9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                ug6 ug6Var = (ug6) obj;
                if (ug6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        ug6Var.v0 = true;
                        ug6Var.r.setShowSearchProgress(true);
                        hra hraVar = ug6Var.W;
                        if (hraVar != null) {
                            hraVar.setVisibility(8);
                        }
                        ug6Var.R.setVisibility(8);
                        ug6Var.P.setVisibility(8);
                        rc9 adapter3 = ug6Var.S.getAdapter();
                        z52 z52Var2 = ug6Var.T;
                        if (adapter3 != z52Var2) {
                            ug6Var.S.setAdapter(z52Var2);
                        }
                        ug6Var.S.setVisibility(0);
                        if (ug6Var.T.b() != 0) {
                            z = false;
                        }
                        ug6Var.w0 = z;
                    } else {
                        hra hraVar2 = ug6Var.W;
                        if (hraVar2 != null) {
                            hraVar2.setVisibility(0);
                        }
                        ug6Var.R.setVisibility(0);
                        ug6Var.P.setVisibility(0);
                        ug6Var.S.setAdapter(null);
                        ug6Var.S.setVisibility(8);
                    }
                    ug6Var.O0();
                    ug6Var.P0();
                    ug6Var.T.G(obj10);
                    return;
                }
                return;
            case 16:
                ((q47) ((ov0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(of6.M0(2131747885, "NoResult"));
                        notificationsCustomSettingsActivity.c.b();
                        notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.d);
                        notificationsCustomSettingsActivity.d.f();
                        notificationsCustomSettingsActivity.a.setFastScrollVisible(false);
                        notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(true);
                    }
                    notificationsCustomSettingsActivity.d.F(obj11);
                    return;
                }
                return;
            case 18:
                re8 re8Var = (re8) obj;
                re8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                re8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 19:
                ((ProfileActivity) obj).e.I(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 20:
                xi9 xi9Var = (xi9) obj;
                xi9Var.K = editTextBoldCursor.getText().toString();
                lh9 lh9Var = xi9Var.L;
                ol.r(lh9Var);
                ol.e3(lh9Var, 350L);
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                oj9 oj9Var = (oj9) obj;
                if (obj12 == null) {
                    oj9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = oj9Var.f;
                    if (arrayList == null) {
                        oj9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < oj9Var.h.size(); i++) {
                        rac racVar = (rac) oj9Var.h.get(i);
                        if (racVar.d.startsWith(lowerCase)) {
                            oj9Var.f.add(0, racVar);
                        } else if (racVar.d.contains(lowerCase)) {
                            oj9Var.f.add(racVar);
                        }
                    }
                    oj9Var.c.f();
                }
                int length3 = obj12.length();
                lc9 lc9Var7 = oj9Var.b;
                if (length3 != 0) {
                    if (lc9Var7 != null) {
                        lc9Var7.setAdapter(oj9Var.c);
                        return;
                    }
                    return;
                } else if (lc9Var7 != null) {
                    oj9Var.d.setVisibility(8);
                    oj9Var.b.setAdapter(oj9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((fha) obj).f.I(editTextBoldCursor.getText().toString());
                return;
            case 23:
                syb sybVar = (syb) obj;
                sybVar.e = editTextBoldCursor.getText().toString();
                sybVar.a.g3.O(true);
                sybVar.a.z0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                m5c m5cVar = ((q5c) obj).s0;
                if (!m5cVar.e0.equals(obj13)) {
                    m5cVar.L(m5cVar.e[0], m5cVar.getCurrentPosition(), obj13, false);
                    return;
                }
                return;
            case 25:
                ((WallpapersListActivity) obj).I.E(editTextBoldCursor.getText().toString(), false);
                return;
        }
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r(jk4 jk4Var) {
    }
}
