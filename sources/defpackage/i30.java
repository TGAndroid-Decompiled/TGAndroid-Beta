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
public final class i30 extends p7 {
    public final byte a;
    public final Object b;

    public i30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                bp3 bp3Var = (bp3) obj;
                t7 t7Var = bp3Var.I1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (bp3Var.s2 != null) {
                    bp3Var.finishFragment();
                    return false;
                }
                return true;
            case 19:
                ((ap8) obj).finishFragment();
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
                bp3 bp3Var = (bp3) this.b;
                aVar = ((e) bp3Var).actionBar;
                if (!aVar.B() && bp3Var.a4 == null) {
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
                    g3b g3bVar = profileActivity.X0;
                    g3bVar.e.clearFocus();
                    cm.w1(g3bVar.e);
                }
                if (profileActivity.a2) {
                    profileActivity.X0.getSearchField().setText("");
                }
                return profileActivity.D3(profileActivity.a2);
            default:
                return super.e();
        }
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                ohd ohdVar = wallpapersListActivity.L;
                ohdVar.n = null;
                ohdVar.E(null, true);
                wallpapersListActivity.N.setSearchFieldHint(on6.M0(2131745420, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        b95 b95Var;
        byte b = this.a;
        js4 js4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                z30 z30Var = (z30) obj;
                if (z30Var.p1) {
                    z30Var.o1 = false;
                    z30Var.p1 = false;
                    z30Var.s0 = true;
                    z30Var.s1.E(null);
                    t7 t7Var = z30Var.c2;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ci1 ci1Var = (ci1) obj;
                ci1Var.A0 = "";
                ci1Var.M.setVisibility(0);
                if (ci1Var.Y) {
                    ci1Var.Y = false;
                    ci1Var.f1(true);
                    return;
                }
                return;
            case 2:
                j62 j62Var = (j62) obj;
                j62Var.q0 = false;
                j62Var.V.setVisibility(0);
                x52 x52Var = j62Var.N;
                gn9 adapter = x52Var.getAdapter();
                b62 b62Var = j62Var.P;
                if (adapter != b62Var) {
                    x52Var.setAdapter(b62Var);
                    int i = j62Var.r0;
                    if (i != -1 && i < b62Var.b()) {
                        j62Var.T.g1(j62Var.r0, j62Var.s0);
                    }
                }
                j62Var.r0 = -1;
                b62Var.f();
                j62Var.S.Y(null, true);
                return;
            case 3:
                k72 k72Var = (k72) obj;
                k72Var.x0 = false;
                k72Var.y0 = false;
                k72Var.l0.G(null);
                k72Var.x0();
                k72Var.j0.setVisibility(0);
                k72Var.h0.setVisibility(0);
                k72Var.k0.setVisibility(8);
                k72Var.O.setVisibility(8);
                k72Var.y0();
                return;
            case 4:
                sd2 sd2Var = (sd2) obj;
                sd2Var.e.F(null);
                sd2Var.R = false;
                sd2Var.b.setAdapter(sd2Var.a);
                sd2Var.a.f();
                sd2Var.b.setFastScrollVisible(true);
                sd2Var.b.setVerticalScrollBarEnabled(false);
                sd2Var.d.setShowAtCenter(false);
                sd2Var.d.b();
                return;
            case 5:
                mj2 mj2Var = (mj2) obj;
                mj2Var.e.F(null);
                mj2Var.r1 = false;
                ev evVar = mj2Var.c;
                evVar.a2 = false;
                evVar.b2 = false;
                evVar.setAdapter(mj2Var.a);
                mj2Var.a.f();
                mj2Var.c.setFastScrollVisible(true);
                mj2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                pk2 pk2Var = (pk2) obj;
                pk2Var.n = null;
                za zaVar = pk2Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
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
                g23 g23Var = (g23) obj;
                b62 b62Var2 = g23Var.d;
                b62Var2.getClass();
                b62Var2.e = null;
                g23Var.f = false;
                g23Var.e = false;
                g23Var.a.setAdapter(g23Var.c);
                g23Var.a.setFastScrollVisible(true);
                return;
            case 9:
                ll3 ll3Var = (ll3) obj;
                ll3Var.a.getActionBar().r(false);
                ll3Var.b.getSimpleActionBar().w(false);
                return;
            case 10:
                bp3 bp3Var = (bp3) obj;
                oo3 oo3Var = bp3Var.b0;
                if (oo3Var != null) {
                    ArrayList arrayList = oo3Var.K;
                    if (!arrayList.isEmpty() && oo3Var.M != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((hp4) arrayList.get(i2)).h) {
                                ((fo3) oo3Var.M).a((hp4) arrayList.get(i2));
                            }
                        }
                    }
                }
                bp3Var.o2 = false;
                bp3Var.p2 = false;
                ap3 ap3Var = bp3Var.i0[0];
                if (ap3Var != null) {
                    xo3 xo3Var = ap3Var.a;
                    if (bp3Var.b3 == 0) {
                        js4Var = ap3Var.x;
                    }
                    xo3Var.setEmptyView(js4Var);
                    bp3Var.t5(false, false, true, false);
                }
                bp3Var.F5(false, false);
                v18.e().k(274, Boolean.TRUE);
                bp3Var.b0.setCloseButtonVisible(false);
                bp3Var.E5(true);
                bp3Var.e3();
                b95Var = ((e) bp3Var).glassEngine;
                b95Var.g();
                return;
            case 11:
                ((y65) obj).Z0(null);
                return;
            case 12:
                ro5 ro5Var = (ro5) obj;
                if (ro5Var.Q) {
                    ro5Var.f.E(null);
                    ro5Var.Q = false;
                    ro5Var.d.setAdapter(ro5Var.e);
                    return;
                }
                return;
            case 13:
                ((y36) obj).j0();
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
                vo6 vo6Var = (vo6) obj;
                vo6Var.x0 = false;
                vo6Var.y0 = false;
                vo6Var.W.G(null);
                vo6Var.W0();
                g3b g3bVar = vo6Var.Z;
                if (g3bVar != null) {
                    g3bVar.setVisibility(0);
                }
                vo6Var.U.setVisibility(0);
                vo6Var.S.setVisibility(0);
                vo6Var.V.setAdapter(null);
                vo6Var.V.setVisibility(8);
                vo6Var.V0(false);
                return;
            case 16:
                rc7 rc7Var = (rc7) ((nw0) obj).b;
                rc7Var.y = false;
                rc7Var.j(null);
                return;
            case 17:
                vz7 vz7Var = (vz7) obj;
                vz7Var.J = false;
                vz7Var.o0(null);
                vz7Var.q0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(on6.M0(2131747821, "NoExceptions"));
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
                au9 au9Var = (au9) obj;
                au9Var.f = null;
                if (au9Var.b != null) {
                    au9Var.d.setVisibility(8);
                    au9Var.b.setAdapter(au9Var.a);
                    return;
                }
                return;
            case 22:
                ata ataVar = (ata) obj;
                ataVar.a.a(false, true);
                ataVar.v0(false, true);
                ataVar.c.k3.O(false);
                return;
            case 23:
                qbc qbcVar = (qbc) obj;
                qbcVar.d = false;
                qbcVar.e = null;
                qbcVar.a.k3.O(true);
                qbcVar.a.B0(0);
                return;
            case 24:
                ((lic) obj).F0(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i30.i():void");
    }

    @Override
    public final void j(hp4 hp4Var) {
        switch (this.a) {
            case 2:
                j62 j62Var = (j62) this.b;
                i62 i62Var = j62Var.S;
                i62Var.V.remove(hp4Var);
                i62Var.Y(j62Var.U.getSearchField().getText().toString(), false);
                i62Var.a0(null, null, true);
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
                ci1 ci1Var = (ci1) obj;
                ci1Var.Y = true;
                ci1Var.A0 = editTextBoldCursor.getText().toString();
                ci1Var.f1(true);
                return;
            case 19:
                ap8 ap8Var = (ap8) obj;
                ap8Var.a.getActionBar().F();
                ap8Var.b.getActionBar().F();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        bn9 bn9Var;
        int b;
        ev evVar;
        io3 io3Var;
        wda wdaVar;
        gn9 gn9Var;
        byte b2 = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                z30 z30Var = (z30) obj;
                y30 y30Var = z30Var.s1;
                if (length > 0) {
                    y30Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                z30Var.o1 = false;
                y30Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((j62) obj).S.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                k72 k72Var = (k72) obj;
                ld ldVar = k72Var.h0;
                ev evVar2 = k72Var.j0;
                bn9 bn9Var2 = k72Var.k0;
                h72 h72Var = k72Var.l0;
                if (h72Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        k72Var.y0 = true;
                        k72Var.Q.setShowSearchProgress(true);
                        evVar2.setVisibility(8);
                        ldVar.setVisibility(8);
                        k72Var.y0();
                        if (bn9Var2.getAdapter() != h72Var) {
                            bn9Var2.setAdapter(h72Var);
                        }
                        bn9Var2.setVisibility(0);
                        k72Var.z0 = h72Var.f.isEmpty();
                        k72Var.x0();
                    } else {
                        evVar2.setVisibility(0);
                        ldVar.setVisibility(0);
                        bn9Var2.setAdapter(null);
                        k72Var.y0();
                        bn9Var2.setVisibility(8);
                        k72Var.O.setVisibility(8);
                    }
                    h72Var.G(obj2);
                    return;
                }
                return;
            case 4:
                sd2 sd2Var = (sd2) obj;
                if (sd2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (bn9Var = sd2Var.b) != null) {
                        gn9 adapter = bn9Var.getAdapter();
                        rd2 rd2Var = sd2Var.e;
                        if (adapter != rd2Var) {
                            sd2Var.b.setAdapter(rd2Var);
                            sd2Var.e.f();
                            sd2Var.b.setFastScrollVisible(false);
                            sd2Var.b.setVerticalScrollBarEnabled(true);
                            sd2Var.d.b();
                        }
                    }
                    sd2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                mj2 mj2Var = (mj2) obj;
                if (mj2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (mj2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = mj2Var.c.getAdapter().b();
                    }
                    mj2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (evVar = mj2Var.c) != null) {
                        gn9 adapter2 = evVar.getAdapter();
                        ij2 ij2Var = mj2Var.a;
                        if (adapter2 != ij2Var) {
                            ev evVar3 = mj2Var.c;
                            evVar3.a2 = false;
                            evVar3.b2 = false;
                            evVar3.setAdapter(ij2Var);
                            if (b == 0) {
                                mj2Var.K0(0);
                            }
                        }
                    }
                    mj2Var.G1.setVisibility(8);
                    mj2Var.F1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                pk2 pk2Var = (pk2) obj;
                pk2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = pk2Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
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
                        bn9 bn9Var3 = contactsActivity.d;
                        if (bn9Var3 != null) {
                            bn9Var3.setAdapter(contactsActivity.h);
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
                    bn9 bn9Var4 = contactsActivity.d;
                    if (bn9Var4 != null) {
                        bn9Var4.setAdapter(contactsActivity.b);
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
                g23 g23Var = (g23) obj;
                b62 b62Var = g23Var.d;
                if (isEmpty) {
                    b62Var.getClass();
                    b62Var.e = null;
                    g23Var.e = false;
                    g23Var.a.setAdapter(g23Var.c);
                    g23Var.a.setFastScrollVisible(true);
                    return;
                }
                b62Var.getClass();
                if (obj6 == null) {
                    b62Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) b62Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    b62Var.h = timer2;
                    timer2.schedule(new e23(b62Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    g23Var.e = true;
                    return;
                }
                return;
            case 9:
                ll3 ll3Var = (ll3) obj;
                ll3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ll3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                bp3 bp3Var = (bp3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((io3Var = bp3Var.G0) != null && (wdaVar = io3Var.h0) != null && wdaVar.M()) || bp3Var.y3 || bp3Var.O)) {
                    bp3Var.p2 = true;
                    if (!bp3Var.v3) {
                        bp3Var.t5(true, false, true, false);
                    }
                }
                io3 io3Var2 = bp3Var.G0;
                if (io3Var2 != null) {
                    View currentView = io3Var2.getCurrentView();
                    boolean z2 = !io3Var2.k0;
                    if (!TextUtils.isEmpty(io3Var2.Q0)) {
                        z = z2;
                    }
                    io3Var2.Q0 = obj7;
                    io3Var2.P(currentView, io3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((y65) obj).Z0(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                ro5 ro5Var = (ro5) obj;
                ro5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != ro5Var.Q) {
                    ro5Var.Q = z3;
                    bn9 bn9Var5 = ro5Var.d;
                    if (bn9Var5 != null) {
                        if (!isEmpty2) {
                            gn9Var = ro5Var.f;
                        } else {
                            gn9Var = ro5Var.e;
                        }
                        bn9Var5.setAdapter(gn9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                y36 y36Var = (y36) obj;
                if (editTextBoldCursor.length() != 0) {
                    y36Var.y = true;
                    v36 v36Var = y36Var.s;
                    if (!v36Var.h) {
                        v36Var.h = true;
                        v36Var.f();
                    }
                    y36Var.s.E(editTextBoldCursor.getText().toString());
                    y36Var.h.setFastScrollVisible(false);
                    y36Var.h.setVerticalScrollBarEnabled(true);
                    y36Var.r.e(true, true);
                    y36Var.r.setStickerType(1);
                    y36Var.r.d.setText(on6.M0(2131747777, null));
                    y36Var.r.e.setText(on6.M0(2131745411, null));
                    return;
                }
                y36Var.j0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.t0(obj9);
                int length2 = obj9.length();
                bn9 bn9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (bn9Var6 != null) {
                        bn9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (bn9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                vo6 vo6Var = (vo6) obj;
                if (vo6Var.W != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        vo6Var.y0 = true;
                        vo6Var.r.setShowSearchProgress(true);
                        g3b g3bVar = vo6Var.Z;
                        if (g3bVar != null) {
                            g3bVar.setVisibility(8);
                        }
                        vo6Var.U.setVisibility(8);
                        vo6Var.S.setVisibility(8);
                        gn9 adapter3 = vo6Var.V.getAdapter();
                        h72 h72Var2 = vo6Var.W;
                        if (adapter3 != h72Var2) {
                            vo6Var.V.setAdapter(h72Var2);
                        }
                        vo6Var.V.setVisibility(0);
                        if (vo6Var.W.b() != 0) {
                            z = false;
                        }
                        vo6Var.z0 = z;
                    } else {
                        g3b g3bVar2 = vo6Var.Z;
                        if (g3bVar2 != null) {
                            g3bVar2.setVisibility(0);
                        }
                        vo6Var.U.setVisibility(0);
                        vo6Var.S.setVisibility(0);
                        vo6Var.V.setAdapter(null);
                        vo6Var.V.setVisibility(8);
                    }
                    vo6Var.W0();
                    vo6Var.X0();
                    vo6Var.W.G(obj10);
                    return;
                }
                return;
            case 16:
                ((rc7) ((nw0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((vz7) obj).o0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(on6.M0(2131747777, "NoResult"));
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
                ap8 ap8Var = (ap8) obj;
                ap8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ap8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                au9 au9Var = (au9) obj;
                if (obj12 == null) {
                    au9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = au9Var.f;
                    if (arrayList == null) {
                        au9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < au9Var.h.size(); i++) {
                        tnc tncVar = (tnc) au9Var.h.get(i);
                        if (tncVar.d.startsWith(lowerCase)) {
                            au9Var.f.add(0, tncVar);
                        } else if (tncVar.d.contains(lowerCase)) {
                            au9Var.f.add(tncVar);
                        }
                    }
                    au9Var.c.f();
                }
                int length3 = obj12.length();
                bn9 bn9Var7 = au9Var.b;
                if (length3 != 0) {
                    if (bn9Var7 != null) {
                        bn9Var7.setAdapter(au9Var.c);
                        return;
                    }
                    return;
                } else if (bn9Var7 != null) {
                    au9Var.d.setVisibility(8);
                    au9Var.b.setAdapter(au9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((ata) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 23:
                qbc qbcVar = (qbc) obj;
                qbcVar.e = editTextBoldCursor.getText().toString();
                qbcVar.a.k3.O(true);
                qbcVar.a.B0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                hic hicVar = ((lic) obj).v0;
                if (!hicVar.h0.equals(obj13)) {
                    hicVar.M(hicVar.e[0], hicVar.getCurrentPosition(), obj13, false);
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

    private final void r(hp4 hp4Var) {
    }
}
