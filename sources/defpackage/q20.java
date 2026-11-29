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
public final class q20 extends n7 {
    public final byte a;
    public final Object b;

    public q20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                bl3 bl3Var = (bl3) obj;
                r7 r7Var = bl3Var.F1;
                if (r7Var != null) {
                    r7Var.setVisibility(0);
                }
                if (bl3Var.p2 != null) {
                    bl3Var.finishFragment();
                    return false;
                }
                return true;
            case 18:
                ((ac8) obj).finishFragment();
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
                bl3 bl3Var = (bl3) this.b;
                aVar = ((e) bl3Var).actionBar;
                if (!aVar.z() && bl3Var.X3 == null) {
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
                    moa moaVar = profileActivity.U0;
                    moaVar.e.clearFocus();
                    hm.t1(moaVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.o3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                izc izcVar = wallpapersListActivity.I;
                izcVar.n = null;
                izcVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(nd6.M0(2131745512, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        o05 o05Var;
        byte b = this.a;
        xl4 xl4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                i30 i30Var = (i30) obj;
                if (i30Var.q1) {
                    i30Var.p1 = false;
                    i30Var.q1 = false;
                    i30Var.r0 = true;
                    i30Var.t1.E(null);
                    r7 r7Var = i30Var.d2;
                    if (r7Var != null) {
                        r7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                wg1 wg1Var = (wg1) obj;
                wg1Var.x0 = "";
                wg1Var.J.setVisibility(0);
                if (wg1Var.V) {
                    wg1Var.V = false;
                    wg1Var.X0(true);
                    return;
                }
                return;
            case 2:
                v42 v42Var = (v42) obj;
                v42Var.c0 = false;
                v42Var.H.setVisibility(0);
                j42 j42Var = v42Var.r;
                aa9 adapter = j42Var.getAdapter();
                n42 n42Var = v42Var.w;
                if (adapter != n42Var) {
                    j42Var.setAdapter(n42Var);
                }
                n42Var.f();
                v42Var.E.Y(null, true);
                return;
            case 3:
                t52 t52Var = (t52) obj;
                t52Var.d0 = false;
                t52Var.e0 = false;
                t52Var.O.G(null);
                t52Var.i0();
                t52Var.M.setVisibility(0);
                t52Var.K.setVisibility(0);
                t52Var.N.setVisibility(8);
                t52Var.s.setVisibility(8);
                return;
            case 4:
                rb2 rb2Var = (rb2) obj;
                rb2Var.e.F(null);
                rb2Var.O = false;
                rb2Var.b.setAdapter(rb2Var.a);
                rb2Var.a.f();
                rb2Var.b.setFastScrollVisible(true);
                rb2Var.b.setVerticalScrollBarEnabled(false);
                rb2Var.d.setShowAtCenter(false);
                rb2Var.d.b();
                return;
            case 5:
                hh2 hh2Var = (hh2) obj;
                hh2Var.e.F(null);
                hh2Var.o1 = false;
                fv fvVar = hh2Var.c;
                fvVar.X1 = false;
                fvVar.Y1 = false;
                fvVar.setAdapter(hh2Var.a);
                hh2Var.a.f();
                hh2Var.c.setFastScrollVisible(true);
                hh2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                ji2 ji2Var = (ji2) obj;
                ji2Var.n = null;
                wa waVar = ji2Var.a;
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
                qz2 qz2Var = (qz2) obj;
                n42 n42Var2 = qz2Var.d;
                n42Var2.getClass();
                n42Var2.e = null;
                qz2Var.f = false;
                qz2Var.e = false;
                qz2Var.a.setAdapter(qz2Var.c);
                qz2Var.a.setFastScrollVisible(true);
                return;
            case 9:
                kh3 kh3Var = (kh3) obj;
                kh3Var.a.getActionBar().p(false);
                kh3Var.b.getActionBar().p(false);
                return;
            case 10:
                bl3 bl3Var = (bl3) obj;
                nk3 nk3Var = bl3Var.Y;
                if (nk3Var != null) {
                    ArrayList arrayList = nk3Var.H;
                    if (!arrayList.isEmpty() && nk3Var.J != null) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            if (((vi4) arrayList.get(i)).h) {
                                ((ek3) nk3Var.J).a((vi4) arrayList.get(i));
                            }
                        }
                    }
                }
                bl3Var.l2 = false;
                bl3Var.m2 = false;
                al3 al3Var = bl3Var.f0[0];
                if (al3Var != null) {
                    xk3 xk3Var = al3Var.a;
                    if (bl3Var.Y2 == 0) {
                        xl4Var = al3Var.x;
                    }
                    xk3Var.setEmptyView(xl4Var);
                    bl3Var.k5(false, false, true, false);
                }
                bl3Var.w5(false, false);
                op7.e().k(272, Boolean.TRUE);
                bl3Var.Y.setCloseButtonVisible(false);
                bl3Var.v5(true);
                bl3Var.X2();
                o05Var = ((e) bl3Var).glassEngine;
                o05Var.g();
                return;
            case 11:
                ((uy4) obj).e1(null);
                return;
            case 12:
                gf5 gf5Var = (gf5) obj;
                if (gf5Var.N) {
                    gf5Var.f.E(null);
                    gf5Var.N = false;
                    gf5Var.d.setAdapter(gf5Var.e);
                    return;
                }
                return;
            case 13:
                ((cu5) obj).c0();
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
                te6 te6Var = (te6) obj;
                te6Var.u0 = false;
                te6Var.v0 = false;
                te6Var.T.G(null);
                te6Var.O0();
                moa moaVar = te6Var.W;
                if (moaVar != null) {
                    moaVar.setVisibility(0);
                }
                te6Var.R.setVisibility(0);
                te6Var.P.setVisibility(0);
                te6Var.S.setAdapter(null);
                te6Var.S.setVisibility(8);
                te6Var.N0(false);
                return;
            case 16:
                r27 r27Var = (r27) ((qv0) obj).b;
                r27Var.y = false;
                r27Var.j(null);
                return;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(nd6.M0(2131747910, "NoExceptions"));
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
                hg9 hg9Var = (hg9) obj;
                hg9Var.p0(true);
                hm.r(hg9Var.L);
                hg9Var.K = null;
                hg9Var.e.s(null);
                return;
            case 21:
                yg9 yg9Var = (yg9) obj;
                yg9Var.f = null;
                if (yg9Var.b != null) {
                    yg9Var.d.setVisibility(8);
                    yg9Var.b.setAdapter(yg9Var.a);
                    return;
                }
                return;
            case 22:
                mea meaVar = (mea) obj;
                meaVar.a.a(false, true);
                meaVar.o0(false, true);
                meaVar.c.g3.O(false);
                return;
            case 23:
                xvb xvbVar = (xvb) obj;
                xvbVar.d = false;
                xvbVar.e = null;
                xvbVar.a.g3.O(true);
                xvbVar.a.x0(0);
                return;
            case 24:
                ((u2c) obj).x0(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q20.i():void");
    }

    @Override
    public final void j(vi4 vi4Var) {
        switch (this.a) {
            case 2:
                v42 v42Var = (v42) this.b;
                u42 u42Var = v42Var.E;
                u42Var.S.remove(vi4Var);
                u42Var.Y(v42Var.G.getSearchField().getText().toString(), false);
                u42Var.a0(null, null, true);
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
                wg1 wg1Var = (wg1) obj;
                wg1Var.V = true;
                wg1Var.x0 = editTextBoldCursor.getText().toString();
                wg1Var.X0(true);
                return;
            case 18:
                ac8 ac8Var = (ac8) obj;
                ac8Var.a.getActionBar().E();
                ac8Var.b.getActionBar().E();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        u99 u99Var;
        int b;
        fv fvVar;
        hk3 hk3Var;
        a0a a0aVar;
        aa9 aa9Var;
        byte b2 = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                i30 i30Var = (i30) obj;
                h30 h30Var = i30Var.t1;
                if (length > 0) {
                    h30Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                i30Var.p1 = false;
                h30Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((v42) obj).E.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                t52 t52Var = (t52) obj;
                zd zdVar = t52Var.K;
                fv fvVar2 = t52Var.M;
                u99 u99Var2 = t52Var.N;
                r52 r52Var = t52Var.O;
                if (r52Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        t52Var.e0 = true;
                        t52Var.x.setShowSearchProgress(true);
                        fvVar2.setVisibility(8);
                        zdVar.setVisibility(8);
                        if (u99Var2.getAdapter() != r52Var) {
                            u99Var2.setAdapter(r52Var);
                        }
                        u99Var2.setVisibility(0);
                        t52Var.f0 = r52Var.f.isEmpty();
                        t52Var.i0();
                    } else {
                        fvVar2.setVisibility(0);
                        zdVar.setVisibility(0);
                        u99Var2.setAdapter(null);
                        u99Var2.setVisibility(8);
                        t52Var.s.setVisibility(8);
                    }
                    r52Var.G(obj2);
                    return;
                }
                return;
            case 4:
                rb2 rb2Var = (rb2) obj;
                if (rb2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (u99Var = rb2Var.b) != null) {
                        aa9 adapter = u99Var.getAdapter();
                        qb2 qb2Var = rb2Var.e;
                        if (adapter != qb2Var) {
                            rb2Var.b.setAdapter(qb2Var);
                            rb2Var.e.f();
                            rb2Var.b.setFastScrollVisible(false);
                            rb2Var.b.setVerticalScrollBarEnabled(true);
                            rb2Var.d.b();
                        }
                    }
                    rb2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                hh2 hh2Var = (hh2) obj;
                if (hh2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (hh2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = hh2Var.c.getAdapter().b();
                    }
                    hh2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (fvVar = hh2Var.c) != null) {
                        aa9 adapter2 = fvVar.getAdapter();
                        dh2 dh2Var = hh2Var.a;
                        if (adapter2 != dh2Var) {
                            fv fvVar3 = hh2Var.c;
                            fvVar3.X1 = false;
                            fvVar3.Y1 = false;
                            fvVar3.setAdapter(dh2Var);
                            if (b == 0) {
                                hh2Var.C0(0);
                            }
                        }
                    }
                    hh2Var.D1.setVisibility(8);
                    hh2Var.C1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                ji2 ji2Var = (ji2) obj;
                ji2Var.n = editTextBoldCursor.getText().toString();
                wa waVar = ji2Var.a;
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
                        u99 u99Var3 = contactsActivity.d;
                        if (u99Var3 != null) {
                            u99Var3.setAdapter(contactsActivity.h);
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
                    u99 u99Var4 = contactsActivity.d;
                    if (u99Var4 != null) {
                        u99Var4.setAdapter(contactsActivity.b);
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
                qz2 qz2Var = (qz2) obj;
                n42 n42Var = qz2Var.d;
                if (isEmpty) {
                    n42Var.getClass();
                    n42Var.e = null;
                    qz2Var.e = false;
                    qz2Var.a.setAdapter(qz2Var.c);
                    qz2Var.a.setFastScrollVisible(true);
                    return;
                }
                n42Var.getClass();
                if (obj6 == null) {
                    n42Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) n42Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    n42Var.h = timer2;
                    timer2.schedule(new oz2(n42Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    qz2Var.e = true;
                    return;
                }
                return;
            case 9:
                kh3 kh3Var = (kh3) obj;
                kh3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                kh3Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                bl3 bl3Var = (bl3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((hk3Var = bl3Var.D0) != null && (a0aVar = hk3Var.e0) != null && a0aVar.M()) || bl3Var.v3 || bl3Var.L)) {
                    bl3Var.m2 = true;
                    if (!bl3Var.s3) {
                        bl3Var.k5(true, false, true, false);
                    }
                }
                hk3 hk3Var2 = bl3Var.D0;
                if (hk3Var2 != null) {
                    View currentView = hk3Var2.getCurrentView();
                    boolean z2 = !hk3Var2.h0;
                    if (!TextUtils.isEmpty(hk3Var2.N0)) {
                        z = z2;
                    }
                    hk3Var2.N0 = obj7;
                    hk3Var2.Q(currentView, hk3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((uy4) obj).e1(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                gf5 gf5Var = (gf5) obj;
                gf5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != gf5Var.N) {
                    gf5Var.N = z3;
                    u99 u99Var5 = gf5Var.d;
                    if (u99Var5 != null) {
                        if (!isEmpty2) {
                            aa9Var = gf5Var.f;
                        } else {
                            aa9Var = gf5Var.e;
                        }
                        u99Var5.setAdapter(aa9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                cu5 cu5Var = (cu5) obj;
                if (editTextBoldCursor.length() != 0) {
                    cu5Var.y = true;
                    zt5 zt5Var = cu5Var.s;
                    if (!zt5Var.h) {
                        zt5Var.h = true;
                        zt5Var.f();
                    }
                    cu5Var.s.E(editTextBoldCursor.getText().toString());
                    cu5Var.h.setFastScrollVisible(false);
                    cu5Var.h.setVerticalScrollBarEnabled(true);
                    cu5Var.r.e(true, true);
                    cu5Var.r.setStickerType(1);
                    cu5Var.r.d.setText(nd6.M0(2131747866, null));
                    cu5Var.r.e.setText(nd6.M0(2131745503, null));
                    return;
                }
                cu5Var.c0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.m0(obj9);
                int length2 = obj9.length();
                u99 u99Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (u99Var6 != null) {
                        u99Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (u99Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                te6 te6Var = (te6) obj;
                if (te6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        te6Var.v0 = true;
                        te6Var.r.setShowSearchProgress(true);
                        moa moaVar = te6Var.W;
                        if (moaVar != null) {
                            moaVar.setVisibility(8);
                        }
                        te6Var.R.setVisibility(8);
                        te6Var.P.setVisibility(8);
                        aa9 adapter3 = te6Var.S.getAdapter();
                        r52 r52Var2 = te6Var.T;
                        if (adapter3 != r52Var2) {
                            te6Var.S.setAdapter(r52Var2);
                        }
                        te6Var.S.setVisibility(0);
                        if (te6Var.T.b() != 0) {
                            z = false;
                        }
                        te6Var.w0 = z;
                    } else {
                        moa moaVar2 = te6Var.W;
                        if (moaVar2 != null) {
                            moaVar2.setVisibility(0);
                        }
                        te6Var.R.setVisibility(0);
                        te6Var.P.setVisibility(0);
                        te6Var.S.setAdapter(null);
                        te6Var.S.setVisibility(8);
                    }
                    te6Var.O0();
                    te6Var.P0();
                    te6Var.T.G(obj10);
                    return;
                }
                return;
            case 16:
                ((r27) ((qv0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(nd6.M0(2131747866, "NoResult"));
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
                ac8 ac8Var = (ac8) obj;
                ac8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ac8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 19:
                ((ProfileActivity) obj).e.I(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 20:
                hg9 hg9Var = (hg9) obj;
                hg9Var.K = editTextBoldCursor.getText().toString();
                ve9 ve9Var = hg9Var.L;
                hm.r(ve9Var);
                hm.d3(ve9Var, 350L);
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                yg9 yg9Var = (yg9) obj;
                if (obj12 == null) {
                    yg9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = yg9Var.f;
                    if (arrayList == null) {
                        yg9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < yg9Var.h.size(); i++) {
                        u7c u7cVar = (u7c) yg9Var.h.get(i);
                        if (u7cVar.d.startsWith(lowerCase)) {
                            yg9Var.f.add(0, u7cVar);
                        } else if (u7cVar.d.contains(lowerCase)) {
                            yg9Var.f.add(u7cVar);
                        }
                    }
                    yg9Var.c.f();
                }
                int length3 = obj12.length();
                u99 u99Var7 = yg9Var.b;
                if (length3 != 0) {
                    if (u99Var7 != null) {
                        u99Var7.setAdapter(yg9Var.c);
                        return;
                    }
                    return;
                } else if (u99Var7 != null) {
                    yg9Var.d.setVisibility(8);
                    yg9Var.b.setAdapter(yg9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((mea) obj).f.I(editTextBoldCursor.getText().toString());
                return;
            case 23:
                xvb xvbVar = (xvb) obj;
                xvbVar.e = editTextBoldCursor.getText().toString();
                xvbVar.a.g3.O(true);
                xvbVar.a.x0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                q2c q2cVar = ((u2c) obj).s0;
                if (!q2cVar.e0.equals(obj13)) {
                    q2cVar.N(q2cVar.e[0], q2cVar.getCurrentPosition(), obj13, false);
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

    private final void r(vi4 vi4Var) {
    }
}
