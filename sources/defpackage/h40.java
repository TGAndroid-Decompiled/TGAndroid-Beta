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
public final class h40 extends p7 {
    public final byte a;
    public final Object b;

    public h40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                zp3 zp3Var = (zp3) obj;
                t7 t7Var = zp3Var.I1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (zp3Var.s2 != null) {
                    zp3Var.finishFragment();
                    return false;
                }
                return true;
            case 19:
                ((jq8) obj).finishFragment();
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
                zp3 zp3Var = (zp3) this.b;
                aVar = ((e) zp3Var).actionBar;
                if (!aVar.D() && zp3Var.a4 == null) {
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
                    u4b u4bVar = profileActivity.X0;
                    u4bVar.e.clearFocus();
                    an.x1(u4bVar.e);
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
                j3f j3fVar = wallpapersListActivity.L;
                j3fVar.n = null;
                j3fVar.E(null, true);
                wallpapersListActivity.N.setSearchFieldHint(qo6.M0(2131745378, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        ea5 ea5Var;
        byte b = this.a;
        it4 it4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                y40 y40Var = (y40) obj;
                if (y40Var.p1) {
                    y40Var.o1 = false;
                    y40Var.p1 = false;
                    y40Var.s0 = true;
                    y40Var.s1.E(null);
                    t7 t7Var = y40Var.c2;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ui1 ui1Var = (ui1) obj;
                ui1Var.A0 = "";
                ui1Var.M.setVisibility(0);
                if (ui1Var.Y) {
                    ui1Var.Y = false;
                    ui1Var.f1(true);
                    return;
                }
                return;
            case 2:
                z62 z62Var = (z62) obj;
                z62Var.q0 = false;
                z62Var.V.setVisibility(0);
                n62 n62Var = z62Var.N;
                to9 adapter = n62Var.getAdapter();
                r62 r62Var = z62Var.P;
                if (adapter != r62Var) {
                    n62Var.setAdapter(r62Var);
                    int i = z62Var.r0;
                    if (i != -1 && i < r62Var.b()) {
                        z62Var.T.g1(z62Var.r0, z62Var.s0);
                    }
                }
                z62Var.r0 = -1;
                r62Var.f();
                z62Var.S.Y(null, true);
                return;
            case 3:
                a82 a82Var = (a82) obj;
                a82Var.x0 = false;
                a82Var.y0 = false;
                a82Var.l0.G(null);
                a82Var.y0();
                a82Var.j0.setVisibility(0);
                a82Var.h0.setVisibility(0);
                a82Var.k0.setVisibility(8);
                a82Var.O.setVisibility(8);
                a82Var.z0();
                return;
            case 4:
                le2 le2Var = (le2) obj;
                le2Var.e.F(null);
                le2Var.R = false;
                le2Var.b.setAdapter(le2Var.a);
                le2Var.a.f();
                le2Var.b.setFastScrollVisible(true);
                le2Var.b.setVerticalScrollBarEnabled(false);
                le2Var.d.setShowAtCenter(false);
                le2Var.d.b();
                return;
            case 5:
                hk2 hk2Var = (hk2) obj;
                hk2Var.e.F(null);
                hk2Var.r1 = false;
                cw cwVar = hk2Var.c;
                cwVar.a2 = false;
                cwVar.b2 = false;
                cwVar.setAdapter(hk2Var.a);
                hk2Var.a.f();
                hk2Var.c.setFastScrollVisible(true);
                hk2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                jl2 jl2Var = (jl2) obj;
                jl2Var.n = null;
                za zaVar = jl2Var.a;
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
                contactsActivity.m0();
                return;
            case 8:
                a33 a33Var = (a33) obj;
                r62 r62Var2 = a33Var.d;
                r62Var2.getClass();
                r62Var2.e = null;
                a33Var.f = false;
                a33Var.e = false;
                a33Var.a.setAdapter(a33Var.c);
                a33Var.a.setFastScrollVisible(true);
                return;
            case 9:
                im3 im3Var = (im3) obj;
                im3Var.a.getActionBar().t(false);
                im3Var.b.getSimpleActionBar().y(false);
                return;
            case 10:
                zp3 zp3Var = (zp3) obj;
                mp3 mp3Var = zp3Var.b0;
                if (mp3Var != null) {
                    ArrayList arrayList = mp3Var.K;
                    if (!arrayList.isEmpty() && mp3Var.M != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((eq4) arrayList.get(i2)).h) {
                                ((dp3) mp3Var.M).a((eq4) arrayList.get(i2));
                            }
                        }
                    }
                }
                zp3Var.o2 = false;
                zp3Var.p2 = false;
                yp3 yp3Var = zp3Var.i0[0];
                if (yp3Var != null) {
                    vp3 vp3Var = yp3Var.a;
                    if (zp3Var.b3 == 0) {
                        it4Var = yp3Var.x;
                    }
                    vp3Var.setEmptyView(it4Var);
                    zp3Var.s5(false, false, true, false);
                }
                zp3Var.E5(false, false);
                e38.e().k(278, Boolean.TRUE);
                zp3Var.b0.setCloseButtonVisible(false);
                zp3Var.D5(true);
                zp3Var.e3();
                ea5Var = ((e) zp3Var).glassEngine;
                ea5Var.g();
                return;
            case 11:
                ((b85) obj).a1(null);
                return;
            case 12:
                pp5 pp5Var = (pp5) obj;
                if (pp5Var.Q) {
                    pp5Var.f.E(null);
                    pp5Var.Q = false;
                    pp5Var.d.setAdapter(pp5Var.e);
                    return;
                }
                return;
            case 13:
                ((y46) obj).k0();
                return;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.u0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                }
                return;
            case 15:
                xp6 xp6Var = (xp6) obj;
                xp6Var.x0 = false;
                xp6Var.y0 = false;
                xp6Var.W.G(null);
                xp6Var.W0();
                u4b u4bVar = xp6Var.Z;
                if (u4bVar != null) {
                    u4bVar.setVisibility(0);
                }
                xp6Var.U.setVisibility(0);
                xp6Var.S.setVisibility(0);
                xp6Var.V.setAdapter(null);
                xp6Var.V.setVisibility(8);
                xp6Var.V0(false);
                return;
            case 16:
                wd7 wd7Var = (wd7) ((hx0) obj).b;
                wd7Var.y = false;
                wd7Var.j(null);
                return;
            case 17:
                e18 e18Var = (e18) obj;
                e18Var.J = false;
                e18Var.p0(null);
                e18Var.r0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(qo6.M0(2131747780, "NoExceptions"));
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
                mv9 mv9Var = (mv9) obj;
                mv9Var.f = null;
                if (mv9Var.b != null) {
                    mv9Var.d.setVisibility(8);
                    mv9Var.b.setAdapter(mv9Var.a);
                    return;
                }
                return;
            case 22:
                jua juaVar = (jua) obj;
                juaVar.a.a(false, true);
                juaVar.w0(false, true);
                juaVar.c.j3.O(false);
                return;
            case 23:
                axd axdVar = (axd) obj;
                axdVar.d = false;
                axdVar.e = null;
                axdVar.a.j3.O(true);
                axdVar.a.B0(0);
                return;
            case 24:
                ((u3e) obj).F0(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h40.i():void");
    }

    @Override
    public final void j(eq4 eq4Var) {
        switch (this.a) {
            case 2:
                z62 z62Var = (z62) this.b;
                y62 y62Var = z62Var.S;
                y62Var.V.remove(eq4Var);
                y62Var.Y(z62Var.U.getSearchField().getText().toString(), false);
                y62Var.a0(null, null, true);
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
                ui1 ui1Var = (ui1) obj;
                ui1Var.Y = true;
                ui1Var.A0 = editTextBoldCursor.getText().toString();
                ui1Var.f1(true);
                return;
            case 19:
                jq8 jq8Var = (jq8) obj;
                jq8Var.a.getActionBar().H();
                jq8Var.b.getActionBar().H();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        oo9 oo9Var;
        int b;
        cw cwVar;
        gp3 gp3Var;
        dfa dfaVar;
        to9 to9Var;
        byte b2 = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                y40 y40Var = (y40) obj;
                x40 x40Var = y40Var.s1;
                if (length > 0) {
                    x40Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                y40Var.o1 = false;
                x40Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((z62) obj).S.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                a82 a82Var = (a82) obj;
                me meVar = a82Var.h0;
                cw cwVar2 = a82Var.j0;
                oo9 oo9Var2 = a82Var.k0;
                x72 x72Var = a82Var.l0;
                if (x72Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        a82Var.y0 = true;
                        a82Var.Q.setShowSearchProgress(true);
                        cwVar2.setVisibility(8);
                        meVar.setVisibility(8);
                        a82Var.z0();
                        if (oo9Var2.getAdapter() != x72Var) {
                            oo9Var2.setAdapter(x72Var);
                        }
                        oo9Var2.setVisibility(0);
                        a82Var.z0 = x72Var.f.isEmpty();
                        a82Var.y0();
                    } else {
                        cwVar2.setVisibility(0);
                        meVar.setVisibility(0);
                        oo9Var2.setAdapter(null);
                        a82Var.z0();
                        oo9Var2.setVisibility(8);
                        a82Var.O.setVisibility(8);
                    }
                    x72Var.G(obj2);
                    return;
                }
                return;
            case 4:
                le2 le2Var = (le2) obj;
                if (le2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (oo9Var = le2Var.b) != null) {
                        to9 adapter = oo9Var.getAdapter();
                        ke2 ke2Var = le2Var.e;
                        if (adapter != ke2Var) {
                            le2Var.b.setAdapter(ke2Var);
                            le2Var.e.f();
                            le2Var.b.setFastScrollVisible(false);
                            le2Var.b.setVerticalScrollBarEnabled(true);
                            le2Var.d.b();
                        }
                    }
                    le2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                hk2 hk2Var = (hk2) obj;
                if (hk2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (hk2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = hk2Var.c.getAdapter().b();
                    }
                    hk2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (cwVar = hk2Var.c) != null) {
                        to9 adapter2 = cwVar.getAdapter();
                        dk2 dk2Var = hk2Var.a;
                        if (adapter2 != dk2Var) {
                            cw cwVar3 = hk2Var.c;
                            cwVar3.a2 = false;
                            cwVar3.b2 = false;
                            cwVar3.setAdapter(dk2Var);
                            if (b == 0) {
                                hk2Var.K0(0);
                            }
                        }
                    }
                    hk2Var.G1.setVisibility(8);
                    hk2Var.F1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                jl2 jl2Var = (jl2) obj;
                jl2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = jl2Var.a;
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
                        oo9 oo9Var3 = contactsActivity.d;
                        if (oo9Var3 != null) {
                            oo9Var3.setAdapter(contactsActivity.h);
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
                    oo9 oo9Var4 = contactsActivity.d;
                    if (oo9Var4 != null) {
                        oo9Var4.setAdapter(contactsActivity.b);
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
                a33 a33Var = (a33) obj;
                r62 r62Var = a33Var.d;
                if (isEmpty) {
                    r62Var.getClass();
                    r62Var.e = null;
                    a33Var.e = false;
                    a33Var.a.setAdapter(a33Var.c);
                    a33Var.a.setFastScrollVisible(true);
                    return;
                }
                r62Var.getClass();
                if (obj6 == null) {
                    r62Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) r62Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    r62Var.h = timer2;
                    timer2.schedule(new y23(r62Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    a33Var.e = true;
                    return;
                }
                return;
            case 9:
                im3 im3Var = (im3) obj;
                im3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                im3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                zp3 zp3Var = (zp3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((gp3Var = zp3Var.G0) != null && (dfaVar = gp3Var.h0) != null && dfaVar.M()) || zp3Var.y3 || zp3Var.O)) {
                    zp3Var.p2 = true;
                    if (!zp3Var.v3) {
                        zp3Var.s5(true, false, true, false);
                    }
                }
                gp3 gp3Var2 = zp3Var.G0;
                if (gp3Var2 != null) {
                    View currentView = gp3Var2.getCurrentView();
                    boolean z2 = !gp3Var2.k0;
                    if (!TextUtils.isEmpty(gp3Var2.Q0)) {
                        z = z2;
                    }
                    gp3Var2.Q0 = obj7;
                    gp3Var2.P(currentView, gp3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((b85) obj).a1(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                pp5 pp5Var = (pp5) obj;
                pp5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != pp5Var.Q) {
                    pp5Var.Q = z3;
                    oo9 oo9Var5 = pp5Var.d;
                    if (oo9Var5 != null) {
                        if (!isEmpty2) {
                            to9Var = pp5Var.f;
                        } else {
                            to9Var = pp5Var.e;
                        }
                        oo9Var5.setAdapter(to9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                y46 y46Var = (y46) obj;
                if (editTextBoldCursor.length() != 0) {
                    y46Var.y = true;
                    v46 v46Var = y46Var.s;
                    if (!v46Var.h) {
                        v46Var.h = true;
                        v46Var.f();
                    }
                    y46Var.s.E(editTextBoldCursor.getText().toString());
                    y46Var.h.setFastScrollVisible(false);
                    y46Var.h.setVerticalScrollBarEnabled(true);
                    y46Var.r.e(true, true);
                    y46Var.r.setStickerType(1);
                    y46Var.r.d.setText(qo6.M0(2131747736, null));
                    y46Var.r.e.setText(qo6.M0(2131745369, null));
                    return;
                }
                y46Var.k0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.u0(obj9);
                int length2 = obj9.length();
                oo9 oo9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (oo9Var6 != null) {
                        oo9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (oo9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                xp6 xp6Var = (xp6) obj;
                if (xp6Var.W != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        xp6Var.y0 = true;
                        xp6Var.r.setShowSearchProgress(true);
                        u4b u4bVar = xp6Var.Z;
                        if (u4bVar != null) {
                            u4bVar.setVisibility(8);
                        }
                        xp6Var.U.setVisibility(8);
                        xp6Var.S.setVisibility(8);
                        to9 adapter3 = xp6Var.V.getAdapter();
                        x72 x72Var2 = xp6Var.W;
                        if (adapter3 != x72Var2) {
                            xp6Var.V.setAdapter(x72Var2);
                        }
                        xp6Var.V.setVisibility(0);
                        if (xp6Var.W.b() != 0) {
                            z = false;
                        }
                        xp6Var.z0 = z;
                    } else {
                        u4b u4bVar2 = xp6Var.Z;
                        if (u4bVar2 != null) {
                            u4bVar2.setVisibility(0);
                        }
                        xp6Var.U.setVisibility(0);
                        xp6Var.S.setVisibility(0);
                        xp6Var.V.setAdapter(null);
                        xp6Var.V.setVisibility(8);
                    }
                    xp6Var.W0();
                    xp6Var.X0();
                    xp6Var.W.G(obj10);
                    return;
                }
                return;
            case 16:
                ((wd7) ((hx0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((e18) obj).p0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(qo6.M0(2131747736, "NoResult"));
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
                jq8 jq8Var = (jq8) obj;
                jq8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                jq8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                mv9 mv9Var = (mv9) obj;
                if (obj12 == null) {
                    mv9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = mv9Var.f;
                    if (arrayList == null) {
                        mv9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < mv9Var.h.size(); i++) {
                        d9e d9eVar = (d9e) mv9Var.h.get(i);
                        if (d9eVar.d.startsWith(lowerCase)) {
                            mv9Var.f.add(0, d9eVar);
                        } else if (d9eVar.d.contains(lowerCase)) {
                            mv9Var.f.add(d9eVar);
                        }
                    }
                    mv9Var.c.f();
                }
                int length3 = obj12.length();
                oo9 oo9Var7 = mv9Var.b;
                if (length3 != 0) {
                    if (oo9Var7 != null) {
                        oo9Var7.setAdapter(mv9Var.c);
                        return;
                    }
                    return;
                } else if (oo9Var7 != null) {
                    mv9Var.d.setVisibility(8);
                    mv9Var.b.setAdapter(mv9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((jua) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 23:
                axd axdVar = (axd) obj;
                axdVar.e = editTextBoldCursor.getText().toString();
                axdVar.a.j3.O(true);
                axdVar.a.B0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                q3e q3eVar = ((u3e) obj).v0;
                if (!q3eVar.h0.equals(obj13)) {
                    q3eVar.M(q3eVar.e[0], q3eVar.getCurrentPosition(), obj13, false);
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

    private final void r(eq4 eq4Var) {
    }
}
