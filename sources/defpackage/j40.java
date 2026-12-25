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
                eq3 eq3Var = (eq3) obj;
                t7 t7Var = eq3Var.I1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (eq3Var.s2 != null) {
                    eq3Var.finishFragment();
                    return false;
                }
                return true;
            case 19:
                ((op8) obj).finishFragment();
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
                eq3 eq3Var = (eq3) this.b;
                aVar = ((e) eq3Var).actionBar;
                if (!aVar.E() && eq3Var.a4 == null) {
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
                    c4b c4bVar = profileActivity.X0;
                    c4bVar.e.clearFocus();
                    cn.x1(c4bVar.e);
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
                tid tidVar = wallpapersListActivity.L;
                tidVar.n = null;
                tidVar.E(null, true);
                wallpapersListActivity.N.setSearchFieldHint(uo6.M0(2131745378, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        ia5 ia5Var;
        byte b = this.a;
        nt4 nt4Var = null;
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
                yi1 yi1Var = (yi1) obj;
                yi1Var.A0 = "";
                yi1Var.M.setVisibility(0);
                if (yi1Var.Y) {
                    yi1Var.Y = false;
                    yi1Var.f1(true);
                    return;
                }
                return;
            case 2:
                e72 e72Var = (e72) obj;
                e72Var.q0 = false;
                e72Var.V.setVisibility(0);
                s62 s62Var = e72Var.N;
                zn9 adapter = s62Var.getAdapter();
                w62 w62Var = e72Var.P;
                if (adapter != w62Var) {
                    s62Var.setAdapter(w62Var);
                    int i = e72Var.r0;
                    if (i != -1 && i < w62Var.b()) {
                        e72Var.T.g1(e72Var.r0, e72Var.s0);
                    }
                }
                e72Var.r0 = -1;
                w62Var.f();
                e72Var.S.Y(null, true);
                return;
            case 3:
                f82 f82Var = (f82) obj;
                f82Var.x0 = false;
                f82Var.y0 = false;
                f82Var.l0.G(null);
                f82Var.y0();
                f82Var.j0.setVisibility(0);
                f82Var.h0.setVisibility(0);
                f82Var.k0.setVisibility(8);
                f82Var.O.setVisibility(8);
                f82Var.z0();
                return;
            case 4:
                se2 se2Var = (se2) obj;
                se2Var.e.F(null);
                se2Var.R = false;
                se2Var.b.setAdapter(se2Var.a);
                se2Var.a.f();
                se2Var.b.setFastScrollVisible(true);
                se2Var.b.setVerticalScrollBarEnabled(false);
                se2Var.d.setShowAtCenter(false);
                se2Var.d.b();
                return;
            case 5:
                ok2 ok2Var = (ok2) obj;
                ok2Var.e.F(null);
                ok2Var.r1 = false;
                ew ewVar = ok2Var.c;
                ewVar.a2 = false;
                ewVar.b2 = false;
                ewVar.setAdapter(ok2Var.a);
                ok2Var.a.f();
                ok2Var.c.setFastScrollVisible(true);
                ok2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                ql2 ql2Var = (ql2) obj;
                ql2Var.n = null;
                za zaVar = ql2Var.a;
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
                g33 g33Var = (g33) obj;
                w62 w62Var2 = g33Var.d;
                w62Var2.getClass();
                w62Var2.e = null;
                g33Var.f = false;
                g33Var.e = false;
                g33Var.a.setAdapter(g33Var.c);
                g33Var.a.setFastScrollVisible(true);
                return;
            case 9:
                nm3 nm3Var = (nm3) obj;
                nm3Var.a.getActionBar().t(false);
                nm3Var.b.getSimpleActionBar().z(false);
                return;
            case 10:
                eq3 eq3Var = (eq3) obj;
                rp3 rp3Var = eq3Var.b0;
                if (rp3Var != null) {
                    ArrayList arrayList = rp3Var.K;
                    if (!arrayList.isEmpty() && rp3Var.M != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((lq4) arrayList.get(i2)).h) {
                                ((ip3) rp3Var.M).a((lq4) arrayList.get(i2));
                            }
                        }
                    }
                }
                eq3Var.o2 = false;
                eq3Var.p2 = false;
                dq3 dq3Var = eq3Var.i0[0];
                if (dq3Var != null) {
                    aq3 aq3Var = dq3Var.a;
                    if (eq3Var.b3 == 0) {
                        nt4Var = dq3Var.x;
                    }
                    aq3Var.setEmptyView(nt4Var);
                    eq3Var.s5(false, false, true, false);
                }
                eq3Var.E5(false, false);
                v28.e().k(278, Boolean.TRUE);
                eq3Var.b0.setCloseButtonVisible(false);
                eq3Var.D5(true);
                eq3Var.e3();
                ia5Var = ((e) eq3Var).glassEngine;
                ia5Var.g();
                return;
            case 11:
                ((e85) obj).a1(null);
                return;
            case 12:
                up5 up5Var = (up5) obj;
                if (up5Var.Q) {
                    up5Var.f.E(null);
                    up5Var.Q = false;
                    up5Var.d.setAdapter(up5Var.e);
                    return;
                }
                return;
            case 13:
                ((d56) obj).j0();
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
                bq6 bq6Var = (bq6) obj;
                bq6Var.x0 = false;
                bq6Var.y0 = false;
                bq6Var.W.G(null);
                bq6Var.W0();
                c4b c4bVar = bq6Var.Z;
                if (c4bVar != null) {
                    c4bVar.setVisibility(0);
                }
                bq6Var.U.setVisibility(0);
                bq6Var.S.setVisibility(0);
                bq6Var.V.setAdapter(null);
                bq6Var.V.setVisibility(8);
                bq6Var.V0(false);
                return;
            case 16:
                pd7 pd7Var = (pd7) ((lx0) obj).b;
                pd7Var.y = false;
                pd7Var.j(null);
                return;
            case 17:
                u08 u08Var = (u08) obj;
                u08Var.J = false;
                u08Var.o0(null);
                u08Var.q0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(uo6.M0(2131747780, "NoExceptions"));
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
                ru9 ru9Var = (ru9) obj;
                ru9Var.f = null;
                if (ru9Var.b != null) {
                    ru9Var.d.setVisibility(8);
                    ru9Var.b.setAdapter(ru9Var.a);
                    return;
                }
                return;
            case 22:
                rta rtaVar = (rta) obj;
                rtaVar.a.a(false, true);
                rtaVar.w0(false, true);
                rtaVar.c.j3.O(false);
                return;
            case 23:
                lcc lccVar = (lcc) obj;
                lccVar.d = false;
                lccVar.e = null;
                lccVar.a.j3.O(true);
                lccVar.a.B0(0);
                return;
            case 24:
                ((gjc) obj).F0(false);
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
    public final void j(lq4 lq4Var) {
        switch (this.a) {
            case 2:
                e72 e72Var = (e72) this.b;
                d72 d72Var = e72Var.S;
                d72Var.V.remove(lq4Var);
                d72Var.Y(e72Var.U.getSearchField().getText().toString(), false);
                d72Var.a0(null, null, true);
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
                yi1 yi1Var = (yi1) obj;
                yi1Var.Y = true;
                yi1Var.A0 = editTextBoldCursor.getText().toString();
                yi1Var.f1(true);
                return;
            case 19:
                op8 op8Var = (op8) obj;
                op8Var.a.getActionBar().I();
                op8Var.b.getActionBar().I();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        un9 un9Var;
        int b;
        ew ewVar;
        lp3 lp3Var;
        lea leaVar;
        zn9 zn9Var;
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
                ((e72) obj).S.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                f82 f82Var = (f82) obj;
                me meVar = f82Var.h0;
                ew ewVar2 = f82Var.j0;
                un9 un9Var2 = f82Var.k0;
                c82 c82Var = f82Var.l0;
                if (c82Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        f82Var.y0 = true;
                        f82Var.Q.setShowSearchProgress(true);
                        ewVar2.setVisibility(8);
                        meVar.setVisibility(8);
                        f82Var.z0();
                        if (un9Var2.getAdapter() != c82Var) {
                            un9Var2.setAdapter(c82Var);
                        }
                        un9Var2.setVisibility(0);
                        f82Var.z0 = c82Var.f.isEmpty();
                        f82Var.y0();
                    } else {
                        ewVar2.setVisibility(0);
                        meVar.setVisibility(0);
                        un9Var2.setAdapter(null);
                        f82Var.z0();
                        un9Var2.setVisibility(8);
                        f82Var.O.setVisibility(8);
                    }
                    c82Var.G(obj2);
                    return;
                }
                return;
            case 4:
                se2 se2Var = (se2) obj;
                if (se2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (un9Var = se2Var.b) != null) {
                        zn9 adapter = un9Var.getAdapter();
                        re2 re2Var = se2Var.e;
                        if (adapter != re2Var) {
                            se2Var.b.setAdapter(re2Var);
                            se2Var.e.f();
                            se2Var.b.setFastScrollVisible(false);
                            se2Var.b.setVerticalScrollBarEnabled(true);
                            se2Var.d.b();
                        }
                    }
                    se2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                ok2 ok2Var = (ok2) obj;
                if (ok2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (ok2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = ok2Var.c.getAdapter().b();
                    }
                    ok2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (ewVar = ok2Var.c) != null) {
                        zn9 adapter2 = ewVar.getAdapter();
                        kk2 kk2Var = ok2Var.a;
                        if (adapter2 != kk2Var) {
                            ew ewVar3 = ok2Var.c;
                            ewVar3.a2 = false;
                            ewVar3.b2 = false;
                            ewVar3.setAdapter(kk2Var);
                            if (b == 0) {
                                ok2Var.K0(0);
                            }
                        }
                    }
                    ok2Var.G1.setVisibility(8);
                    ok2Var.F1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                ql2 ql2Var = (ql2) obj;
                ql2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = ql2Var.a;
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
                        un9 un9Var3 = contactsActivity.d;
                        if (un9Var3 != null) {
                            un9Var3.setAdapter(contactsActivity.h);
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
                    un9 un9Var4 = contactsActivity.d;
                    if (un9Var4 != null) {
                        un9Var4.setAdapter(contactsActivity.b);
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
                g33 g33Var = (g33) obj;
                w62 w62Var = g33Var.d;
                if (isEmpty) {
                    w62Var.getClass();
                    w62Var.e = null;
                    g33Var.e = false;
                    g33Var.a.setAdapter(g33Var.c);
                    g33Var.a.setFastScrollVisible(true);
                    return;
                }
                w62Var.getClass();
                if (obj6 == null) {
                    w62Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) w62Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    w62Var.h = timer2;
                    timer2.schedule(new e33(w62Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    g33Var.e = true;
                    return;
                }
                return;
            case 9:
                nm3 nm3Var = (nm3) obj;
                nm3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                nm3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                eq3 eq3Var = (eq3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((lp3Var = eq3Var.G0) != null && (leaVar = lp3Var.h0) != null && leaVar.M()) || eq3Var.y3 || eq3Var.O)) {
                    eq3Var.p2 = true;
                    if (!eq3Var.v3) {
                        eq3Var.s5(true, false, true, false);
                    }
                }
                lp3 lp3Var2 = eq3Var.G0;
                if (lp3Var2 != null) {
                    View currentView = lp3Var2.getCurrentView();
                    boolean z2 = !lp3Var2.k0;
                    if (!TextUtils.isEmpty(lp3Var2.Q0)) {
                        z = z2;
                    }
                    lp3Var2.Q0 = obj7;
                    lp3Var2.P(currentView, lp3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((e85) obj).a1(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                up5 up5Var = (up5) obj;
                up5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != up5Var.Q) {
                    up5Var.Q = z3;
                    un9 un9Var5 = up5Var.d;
                    if (un9Var5 != null) {
                        if (!isEmpty2) {
                            zn9Var = up5Var.f;
                        } else {
                            zn9Var = up5Var.e;
                        }
                        un9Var5.setAdapter(zn9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                d56 d56Var = (d56) obj;
                if (editTextBoldCursor.length() != 0) {
                    d56Var.y = true;
                    a56 a56Var = d56Var.s;
                    if (!a56Var.h) {
                        a56Var.h = true;
                        a56Var.f();
                    }
                    d56Var.s.E(editTextBoldCursor.getText().toString());
                    d56Var.h.setFastScrollVisible(false);
                    d56Var.h.setVerticalScrollBarEnabled(true);
                    d56Var.r.e(true, true);
                    d56Var.r.setStickerType(1);
                    d56Var.r.d.setText(uo6.M0(2131747736, null));
                    d56Var.r.e.setText(uo6.M0(2131745369, null));
                    return;
                }
                d56Var.j0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.t0(obj9);
                int length2 = obj9.length();
                un9 un9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (un9Var6 != null) {
                        un9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (un9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                bq6 bq6Var = (bq6) obj;
                if (bq6Var.W != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        bq6Var.y0 = true;
                        bq6Var.r.setShowSearchProgress(true);
                        c4b c4bVar = bq6Var.Z;
                        if (c4bVar != null) {
                            c4bVar.setVisibility(8);
                        }
                        bq6Var.U.setVisibility(8);
                        bq6Var.S.setVisibility(8);
                        zn9 adapter3 = bq6Var.V.getAdapter();
                        c82 c82Var2 = bq6Var.W;
                        if (adapter3 != c82Var2) {
                            bq6Var.V.setAdapter(c82Var2);
                        }
                        bq6Var.V.setVisibility(0);
                        if (bq6Var.W.b() != 0) {
                            z = false;
                        }
                        bq6Var.z0 = z;
                    } else {
                        c4b c4bVar2 = bq6Var.Z;
                        if (c4bVar2 != null) {
                            c4bVar2.setVisibility(0);
                        }
                        bq6Var.U.setVisibility(0);
                        bq6Var.S.setVisibility(0);
                        bq6Var.V.setAdapter(null);
                        bq6Var.V.setVisibility(8);
                    }
                    bq6Var.W0();
                    bq6Var.X0();
                    bq6Var.W.G(obj10);
                    return;
                }
                return;
            case 16:
                ((pd7) ((lx0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((u08) obj).o0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(uo6.M0(2131747736, "NoResult"));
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
                op8 op8Var = (op8) obj;
                op8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                op8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                ru9 ru9Var = (ru9) obj;
                if (obj12 == null) {
                    ru9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = ru9Var.f;
                    if (arrayList == null) {
                        ru9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < ru9Var.h.size(); i++) {
                        qoc qocVar = (qoc) ru9Var.h.get(i);
                        if (qocVar.d.startsWith(lowerCase)) {
                            ru9Var.f.add(0, qocVar);
                        } else if (qocVar.d.contains(lowerCase)) {
                            ru9Var.f.add(qocVar);
                        }
                    }
                    ru9Var.c.f();
                }
                int length3 = obj12.length();
                un9 un9Var7 = ru9Var.b;
                if (length3 != 0) {
                    if (un9Var7 != null) {
                        un9Var7.setAdapter(ru9Var.c);
                        return;
                    }
                    return;
                } else if (un9Var7 != null) {
                    ru9Var.d.setVisibility(8);
                    ru9Var.b.setAdapter(ru9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((rta) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 23:
                lcc lccVar = (lcc) obj;
                lccVar.e = editTextBoldCursor.getText().toString();
                lccVar.a.j3.O(true);
                lccVar.a.B0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                cjc cjcVar = ((gjc) obj).v0;
                if (!cjcVar.h0.equals(obj13)) {
                    cjcVar.M(cjcVar.e[0], cjcVar.getCurrentPosition(), obj13, false);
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

    private final void r(lq4 lq4Var) {
    }
}
