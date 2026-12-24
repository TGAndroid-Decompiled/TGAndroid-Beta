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
public final class j40 extends p7 {
    public final byte a;
    public final Object b;

    public j40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                gq3 gq3Var = (gq3) obj;
                t7 t7Var = gq3Var.I1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (gq3Var.s2 != null) {
                    gq3Var.finishFragment();
                    return false;
                }
                return true;
            case 19:
                ((oq8) obj).finishFragment();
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
                gq3 gq3Var = (gq3) this.b;
                aVar = ((e) gq3Var).actionBar;
                if (!aVar.D() && gq3Var.a4 == null) {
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
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z = profileActivity.a2;
                profileActivity.a2 = !z;
                if (z) {
                    c5b c5bVar = profileActivity.X0;
                    c5bVar.e.clearFocus();
                    cn.x1(c5bVar.e);
                }
                if (profileActivity.a2) {
                    profileActivity.X0.getSearchField().setText("");
                }
                return profileActivity.I3(profileActivity.a2);
            default:
                return super.e();
        }
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                ckd ckdVar = wallpapersListActivity.L;
                ckdVar.n = null;
                ckdVar.E(null, true);
                wallpapersListActivity.N.setSearchFieldHint(xo6.M0(2131745375, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        ka5 ka5Var;
        byte b = this.a;
        pt4 pt4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                a50 a50Var = (a50) obj;
                if (a50Var.p1) {
                    a50Var.o1 = false;
                    a50Var.p1 = false;
                    a50Var.s0 = true;
                    a50Var.s1.E(null);
                    t7 t7Var = a50Var.c2;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                aj1 aj1Var = (aj1) obj;
                aj1Var.A0 = "";
                aj1Var.M.setVisibility(0);
                if (aj1Var.Y) {
                    aj1Var.Y = false;
                    aj1Var.f1(true);
                    return;
                }
                return;
            case 2:
                g72 g72Var = (g72) obj;
                g72Var.q0 = false;
                g72Var.V.setVisibility(0);
                u62 u62Var = g72Var.N;
                zo9 adapter = u62Var.getAdapter();
                y62 y62Var = g72Var.P;
                if (adapter != y62Var) {
                    u62Var.setAdapter(y62Var);
                    int i = g72Var.r0;
                    if (i != -1 && i < y62Var.b()) {
                        g72Var.T.g1(g72Var.r0, g72Var.s0);
                    }
                }
                g72Var.r0 = -1;
                y62Var.f();
                g72Var.S.Y(null, true);
                return;
            case 3:
                h82 h82Var = (h82) obj;
                h82Var.x0 = false;
                h82Var.y0 = false;
                h82Var.l0.G(null);
                h82Var.y0();
                h82Var.j0.setVisibility(0);
                h82Var.h0.setVisibility(0);
                h82Var.k0.setVisibility(8);
                h82Var.O.setVisibility(8);
                h82Var.z0();
                return;
            case 4:
                te2 te2Var = (te2) obj;
                te2Var.e.F(null);
                te2Var.R = false;
                te2Var.b.setAdapter(te2Var.a);
                te2Var.a.f();
                te2Var.b.setFastScrollVisible(true);
                te2Var.b.setVerticalScrollBarEnabled(false);
                te2Var.d.setShowAtCenter(false);
                te2Var.d.b();
                return;
            case 5:
                qk2 qk2Var = (qk2) obj;
                qk2Var.e.F(null);
                qk2Var.r1 = false;
                ew ewVar = qk2Var.c;
                ewVar.a2 = false;
                ewVar.b2 = false;
                ewVar.setAdapter(qk2Var.a);
                qk2Var.a.f();
                qk2Var.c.setFastScrollVisible(true);
                qk2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                sl2 sl2Var = (sl2) obj;
                sl2Var.n = null;
                za zaVar = sl2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.h.G(null);
                contactsActivity.f0 = null;
                contactsActivity.H = false;
                contactsActivity.y = false;
                contactsActivity.d.setAdapter(contactsActivity.b);
                contactsActivity.d.setSectionsType(1);
                contactsActivity.b.f();
                contactsActivity.d.setFastScrollVisible(true);
                contactsActivity.d.setVerticalScrollBarEnabled(false);
                contactsActivity.l0();
                return;
            case 8:
                i33 i33Var = (i33) obj;
                y62 y62Var2 = i33Var.d;
                y62Var2.getClass();
                y62Var2.e = null;
                i33Var.f = false;
                i33Var.e = false;
                i33Var.a.setAdapter(i33Var.c);
                i33Var.a.setFastScrollVisible(true);
                return;
            case 9:
                pm3 pm3Var = (pm3) obj;
                pm3Var.a.getActionBar().s(false);
                pm3Var.b.getSimpleActionBar().y(false);
                return;
            case 10:
                gq3 gq3Var = (gq3) obj;
                tp3 tp3Var = gq3Var.b0;
                if (tp3Var != null) {
                    ArrayList arrayList = tp3Var.K;
                    if (!arrayList.isEmpty() && tp3Var.M != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((nq4) arrayList.get(i2)).h) {
                                ((kp3) tp3Var.M).a((nq4) arrayList.get(i2));
                            }
                        }
                    }
                }
                gq3Var.o2 = false;
                gq3Var.p2 = false;
                fq3 fq3Var = gq3Var.i0[0];
                if (fq3Var != null) {
                    cq3 cq3Var = fq3Var.a;
                    if (gq3Var.b3 == 0) {
                        pt4Var = fq3Var.x;
                    }
                    cq3Var.setEmptyView(pt4Var);
                    gq3Var.s5(false, false, true, false);
                }
                gq3Var.E5(false, false);
                j38.e().k(278, Boolean.TRUE);
                gq3Var.b0.setCloseButtonVisible(false);
                gq3Var.D5(true);
                gq3Var.e3();
                ka5Var = ((e) gq3Var).glassEngine;
                ka5Var.g();
                return;
            case 11:
                ((g85) obj).a1(null);
                return;
            case 12:
                yp5 yp5Var = (yp5) obj;
                if (yp5Var.Q) {
                    yp5Var.f.E(null);
                    yp5Var.Q = false;
                    yp5Var.d.setAdapter(yp5Var.e);
                    return;
                }
                return;
            case 13:
                ((g56) obj).j0();
                return;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.t0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                }
                return;
            case 15:
                eq6 eq6Var = (eq6) obj;
                eq6Var.x0 = false;
                eq6Var.y0 = false;
                eq6Var.W.G(null);
                eq6Var.W0();
                c5b c5bVar = eq6Var.Z;
                if (c5bVar != null) {
                    c5bVar.setVisibility(0);
                }
                eq6Var.U.setVisibility(0);
                eq6Var.S.setVisibility(0);
                eq6Var.V.setAdapter(null);
                eq6Var.V.setVisibility(8);
                eq6Var.V0(false);
                return;
            case 16:
                ee7 ee7Var = (ee7) ((mx0) obj).b;
                ee7Var.y = false;
                ee7Var.j(null);
                return;
            case 17:
                i18 i18Var = (i18) obj;
                i18Var.J = false;
                i18Var.o0(null);
                i18Var.q0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(xo6.M0(2131747777, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                return;
            case 19:
            case 20:
            default:
                return;
            case 21:
                rv9 rv9Var = (rv9) obj;
                rv9Var.f = null;
                if (rv9Var.b != null) {
                    rv9Var.d.setVisibility(8);
                    rv9Var.b.setAdapter(rv9Var.a);
                    return;
                }
                return;
            case 22:
                rua ruaVar = (rua) obj;
                ruaVar.a.a(false, true);
                ruaVar.w0(false, true);
                ruaVar.c.j3.O(false);
                return;
            case 23:
                vdc vdcVar = (vdc) obj;
                vdcVar.d = false;
                vdcVar.e = null;
                vdcVar.a.j3.O(true);
                vdcVar.a.B0(0);
                return;
            case 24:
                ((qkc) obj).F0(false);
                return;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.J.setAdapter(wallpapersListActivity.K);
                wallpapersListActivity.J.invalidate();
                wallpapersListActivity.L.E(null, true);
                wallpapersListActivity.N.setSearchFieldCaption(null);
                f();
                return;
        }
    }

    @Override
    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j40.i():void");
    }

    @Override
    public final void j(nq4 nq4Var) {
        switch (this.a) {
            case 2:
                g72 g72Var = (g72) this.b;
                f72 f72Var = g72Var.S;
                f72Var.V.remove(nq4Var);
                f72Var.Y(g72Var.U.getSearchField().getText().toString(), false);
                f72Var.a0(null, null, true);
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
                aj1 aj1Var = (aj1) obj;
                aj1Var.Y = true;
                aj1Var.A0 = editTextBoldCursor.getText().toString();
                aj1Var.f1(true);
                return;
            case 19:
                oq8 oq8Var = (oq8) obj;
                oq8Var.a.getActionBar().H();
                oq8Var.b.getActionBar().H();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        uo9 uo9Var;
        int b;
        ew ewVar;
        np3 np3Var;
        lfa lfaVar;
        zo9 zo9Var;
        byte b2 = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                a50 a50Var = (a50) obj;
                z40 z40Var = a50Var.s1;
                if (length > 0) {
                    z40Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                a50Var.o1 = false;
                z40Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((g72) obj).S.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                h82 h82Var = (h82) obj;
                me meVar = h82Var.h0;
                ew ewVar2 = h82Var.j0;
                uo9 uo9Var2 = h82Var.k0;
                e82 e82Var = h82Var.l0;
                if (e82Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        h82Var.y0 = true;
                        h82Var.Q.setShowSearchProgress(true);
                        ewVar2.setVisibility(8);
                        meVar.setVisibility(8);
                        h82Var.z0();
                        if (uo9Var2.getAdapter() != e82Var) {
                            uo9Var2.setAdapter(e82Var);
                        }
                        uo9Var2.setVisibility(0);
                        h82Var.z0 = e82Var.f.isEmpty();
                        h82Var.y0();
                    } else {
                        ewVar2.setVisibility(0);
                        meVar.setVisibility(0);
                        uo9Var2.setAdapter(null);
                        h82Var.z0();
                        uo9Var2.setVisibility(8);
                        h82Var.O.setVisibility(8);
                    }
                    e82Var.G(obj2);
                    return;
                }
                return;
            case 4:
                te2 te2Var = (te2) obj;
                if (te2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (uo9Var = te2Var.b) != null) {
                        zo9 adapter = uo9Var.getAdapter();
                        se2 se2Var = te2Var.e;
                        if (adapter != se2Var) {
                            te2Var.b.setAdapter(se2Var);
                            te2Var.e.f();
                            te2Var.b.setFastScrollVisible(false);
                            te2Var.b.setVerticalScrollBarEnabled(true);
                            te2Var.d.b();
                        }
                    }
                    te2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                qk2 qk2Var = (qk2) obj;
                if (qk2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (qk2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = qk2Var.c.getAdapter().b();
                    }
                    qk2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (ewVar = qk2Var.c) != null) {
                        zo9 adapter2 = ewVar.getAdapter();
                        mk2 mk2Var = qk2Var.a;
                        if (adapter2 != mk2Var) {
                            ew ewVar3 = qk2Var.c;
                            ewVar3.a2 = false;
                            ewVar3.b2 = false;
                            ewVar3.setAdapter(mk2Var);
                            if (b == 0) {
                                qk2Var.K0(0);
                            }
                        }
                    }
                    qk2Var.G1.setVisibility(8);
                    qk2Var.F1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                sl2 sl2Var = (sl2) obj;
                sl2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = sl2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (contactsActivity.h != null) {
                    String obj5 = editTextBoldCursor.getText().toString();
                    contactsActivity.f0 = obj5;
                    if (!obj5.isEmpty()) {
                        contactsActivity.y = true;
                        uo9 uo9Var3 = contactsActivity.d;
                        if (uo9Var3 != null) {
                            uo9Var3.setAdapter(contactsActivity.h);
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
                    uo9 uo9Var4 = contactsActivity.d;
                    if (uo9Var4 != null) {
                        uo9Var4.setAdapter(contactsActivity.b);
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
                i33 i33Var = (i33) obj;
                y62 y62Var = i33Var.d;
                if (isEmpty) {
                    y62Var.getClass();
                    y62Var.e = null;
                    i33Var.e = false;
                    i33Var.a.setAdapter(i33Var.c);
                    i33Var.a.setFastScrollVisible(true);
                    return;
                }
                y62Var.getClass();
                if (obj6 == null) {
                    y62Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) y62Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    y62Var.h = timer2;
                    timer2.schedule(new g33(y62Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    i33Var.e = true;
                    return;
                }
                return;
            case 9:
                pm3 pm3Var = (pm3) obj;
                pm3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                pm3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                gq3 gq3Var = (gq3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((np3Var = gq3Var.G0) != null && (lfaVar = np3Var.h0) != null && lfaVar.M()) || gq3Var.y3 || gq3Var.O)) {
                    gq3Var.p2 = true;
                    if (!gq3Var.v3) {
                        gq3Var.s5(true, false, true, false);
                    }
                }
                np3 np3Var2 = gq3Var.G0;
                if (np3Var2 != null) {
                    View currentView = np3Var2.getCurrentView();
                    boolean z2 = !np3Var2.k0;
                    if (!TextUtils.isEmpty(np3Var2.Q0)) {
                        z = z2;
                    }
                    np3Var2.Q0 = obj7;
                    np3Var2.P(currentView, np3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((g85) obj).a1(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                yp5 yp5Var = (yp5) obj;
                yp5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != yp5Var.Q) {
                    yp5Var.Q = z3;
                    uo9 uo9Var5 = yp5Var.d;
                    if (uo9Var5 != null) {
                        if (!isEmpty2) {
                            zo9Var = yp5Var.f;
                        } else {
                            zo9Var = yp5Var.e;
                        }
                        uo9Var5.setAdapter(zo9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                g56 g56Var = (g56) obj;
                if (editTextBoldCursor.length() != 0) {
                    g56Var.y = true;
                    d56 d56Var = g56Var.s;
                    if (!d56Var.h) {
                        d56Var.h = true;
                        d56Var.f();
                    }
                    g56Var.s.E(editTextBoldCursor.getText().toString());
                    g56Var.h.setFastScrollVisible(false);
                    g56Var.h.setVerticalScrollBarEnabled(true);
                    g56Var.r.e(true, true);
                    g56Var.r.setStickerType(1);
                    g56Var.r.d.setText(xo6.M0(2131747733, null));
                    g56Var.r.e.setText(xo6.M0(2131745366, null));
                    return;
                }
                g56Var.j0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.t0(obj9);
                int length2 = obj9.length();
                uo9 uo9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (uo9Var6 != null) {
                        uo9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (uo9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                eq6 eq6Var = (eq6) obj;
                if (eq6Var.W != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        eq6Var.y0 = true;
                        eq6Var.r.setShowSearchProgress(true);
                        c5b c5bVar = eq6Var.Z;
                        if (c5bVar != null) {
                            c5bVar.setVisibility(8);
                        }
                        eq6Var.U.setVisibility(8);
                        eq6Var.S.setVisibility(8);
                        zo9 adapter3 = eq6Var.V.getAdapter();
                        e82 e82Var2 = eq6Var.W;
                        if (adapter3 != e82Var2) {
                            eq6Var.V.setAdapter(e82Var2);
                        }
                        eq6Var.V.setVisibility(0);
                        if (eq6Var.W.b() != 0) {
                            z = false;
                        }
                        eq6Var.z0 = z;
                    } else {
                        c5b c5bVar2 = eq6Var.Z;
                        if (c5bVar2 != null) {
                            c5bVar2.setVisibility(0);
                        }
                        eq6Var.U.setVisibility(0);
                        eq6Var.S.setVisibility(0);
                        eq6Var.V.setAdapter(null);
                        eq6Var.V.setVisibility(8);
                    }
                    eq6Var.W0();
                    eq6Var.X0();
                    eq6Var.W.G(obj10);
                    return;
                }
                return;
            case 16:
                ((ee7) ((mx0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((i18) obj).o0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(xo6.M0(2131747733, "NoResult"));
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
            case 19:
                oq8 oq8Var = (oq8) obj;
                oq8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                oq8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                rv9 rv9Var = (rv9) obj;
                if (obj12 == null) {
                    rv9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = rv9Var.f;
                    if (arrayList == null) {
                        rv9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < rv9Var.h.size(); i++) {
                        zpc zpcVar = (zpc) rv9Var.h.get(i);
                        if (zpcVar.d.startsWith(lowerCase)) {
                            rv9Var.f.add(0, zpcVar);
                        } else if (zpcVar.d.contains(lowerCase)) {
                            rv9Var.f.add(zpcVar);
                        }
                    }
                    rv9Var.c.f();
                }
                int length3 = obj12.length();
                uo9 uo9Var7 = rv9Var.b;
                if (length3 != 0) {
                    if (uo9Var7 != null) {
                        uo9Var7.setAdapter(rv9Var.c);
                        return;
                    }
                    return;
                } else if (uo9Var7 != null) {
                    rv9Var.d.setVisibility(8);
                    rv9Var.b.setAdapter(rv9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((rua) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 23:
                vdc vdcVar = (vdc) obj;
                vdcVar.e = editTextBoldCursor.getText().toString();
                vdcVar.a.j3.O(true);
                vdcVar.a.B0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                mkc mkcVar = ((qkc) obj).v0;
                if (!mkcVar.h0.equals(obj13)) {
                    mkcVar.M(mkcVar.e[0], mkcVar.getCurrentPosition(), obj13, false);
                    return;
                }
                return;
            case 25:
                ((WallpapersListActivity) obj).L.E(editTextBoldCursor.getText().toString(), false);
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

    private final void r(nq4 nq4Var) {
    }
}
