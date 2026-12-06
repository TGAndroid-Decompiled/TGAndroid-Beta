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
public final class u20 extends p7 {
    public final byte a;
    public final Object b;

    public u20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                xl3 xl3Var = (xl3) obj;
                t7 t7Var = xl3Var.F1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (xl3Var.p2 != null) {
                    xl3Var.finishFragment();
                    return false;
                }
                return true;
            case 19:
                ((hg8) obj).finishFragment();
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
                xl3 xl3Var = (xl3) this.b;
                aVar = ((e) xl3Var).actionBar;
                if (!aVar.C() && xl3Var.X3 == null) {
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
                boolean z = profileActivity.X1;
                profileActivity.X1 = !z;
                if (z) {
                    hta htaVar = profileActivity.U0;
                    htaVar.e.clearFocus();
                    ul.v1(htaVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.v3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                o4d o4dVar = wallpapersListActivity.I;
                o4dVar.n = null;
                o4dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(fg6.M0(2131745489, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        t25 t25Var;
        byte b = this.a;
        wn4 wn4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                l30 l30Var = (l30) obj;
                if (l30Var.m1) {
                    l30Var.l1 = false;
                    l30Var.m1 = false;
                    l30Var.p0 = true;
                    l30Var.p1.E(null);
                    t7 t7Var = l30Var.Z1;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                dh1 dh1Var = (dh1) obj;
                dh1Var.x0 = "";
                dh1Var.J.setVisibility(0);
                if (dh1Var.V) {
                    dh1Var.V = false;
                    dh1Var.X0(true);
                    return;
                }
                return;
            case 2:
                h52 h52Var = (h52) obj;
                h52Var.n0 = false;
                h52Var.S.setVisibility(0);
                v42 v42Var = h52Var.K;
                ie9 adapter = v42Var.getAdapter();
                z42 z42Var = h52Var.M;
                if (adapter != z42Var) {
                    v42Var.setAdapter(z42Var);
                    int i = h52Var.o0;
                    if (i != -1 && i < z42Var.b()) {
                        h52Var.Q.g1(h52Var.o0, h52Var.p0);
                    }
                }
                h52Var.o0 = -1;
                z42Var.f();
                h52Var.P.Y(null, true);
                return;
            case 3:
                h62 h62Var = (h62) obj;
                h62Var.u0 = false;
                h62Var.v0 = false;
                h62Var.i0.G(null);
                h62Var.x0();
                h62Var.g0.setVisibility(0);
                h62Var.e0.setVisibility(0);
                h62Var.h0.setVisibility(8);
                h62Var.L.setVisibility(8);
                h62Var.y0();
                return;
            case 4:
                hc2 hc2Var = (hc2) obj;
                hc2Var.e.F(null);
                hc2Var.O = false;
                hc2Var.b.setAdapter(hc2Var.a);
                hc2Var.a.f();
                hc2Var.b.setFastScrollVisible(true);
                hc2Var.b.setVerticalScrollBarEnabled(false);
                hc2Var.d.setShowAtCenter(false);
                hc2Var.d.b();
                return;
            case 5:
                wh2 wh2Var = (wh2) obj;
                wh2Var.e.F(null);
                wh2Var.o1 = false;
                xu xuVar = wh2Var.c;
                xuVar.X1 = false;
                xuVar.Y1 = false;
                xuVar.setAdapter(wh2Var.a);
                wh2Var.a.f();
                wh2Var.c.setFastScrollVisible(true);
                wh2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                wi2 wi2Var = (wi2) obj;
                wi2Var.n = null;
                ya yaVar = wi2Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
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
                contactsActivity.e0();
                return;
            case 8:
                m03 m03Var = (m03) obj;
                z42 z42Var2 = m03Var.d;
                z42Var2.getClass();
                z42Var2.e = null;
                m03Var.f = false;
                m03Var.e = false;
                m03Var.a.setAdapter(m03Var.c);
                m03Var.a.setFastScrollVisible(true);
                return;
            case 9:
                fi3 fi3Var = (fi3) obj;
                fi3Var.a.getActionBar().s(false);
                fi3Var.b.getSimpleActionBar().x(false);
                return;
            case 10:
                xl3 xl3Var = (xl3) obj;
                kl3 kl3Var = xl3Var.Y;
                if (kl3Var != null) {
                    ArrayList arrayList = kl3Var.H;
                    if (!arrayList.isEmpty() && kl3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((xk4) arrayList.get(i2)).h) {
                                ((bl3) kl3Var.J).a((xk4) arrayList.get(i2));
                            }
                        }
                    }
                }
                xl3Var.l2 = false;
                xl3Var.m2 = false;
                wl3 wl3Var = xl3Var.f0[0];
                if (wl3Var != null) {
                    tl3 tl3Var = wl3Var.a;
                    if (xl3Var.Y2 == 0) {
                        wn4Var = wl3Var.x;
                    }
                    tl3Var.setEmptyView(wn4Var);
                    xl3Var.k5(false, false, true, false);
                }
                xl3Var.w5(false, false);
                yt7.e().k(274, Boolean.TRUE);
                xl3Var.Y.setCloseButtonVisible(false);
                xl3Var.v5(true);
                xl3Var.W2();
                t25Var = ((e) xl3Var).glassEngine;
                t25Var.g();
                return;
            case 11:
                ((z05) obj).Y0(null);
                return;
            case 12:
                wh5 wh5Var = (wh5) obj;
                if (wh5Var.N) {
                    wh5Var.f.E(null);
                    wh5Var.N = false;
                    wh5Var.d.setAdapter(wh5Var.e);
                    return;
                }
                return;
            case 13:
                ((rw5) obj).c0();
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
                lh6 lh6Var = (lh6) obj;
                lh6Var.u0 = false;
                lh6Var.v0 = false;
                lh6Var.T.G(null);
                lh6Var.O0();
                hta htaVar = lh6Var.W;
                if (htaVar != null) {
                    htaVar.setVisibility(0);
                }
                lh6Var.R.setVisibility(0);
                lh6Var.P.setVisibility(0);
                lh6Var.S.setAdapter(null);
                lh6Var.S.setVisibility(8);
                lh6Var.N0(false);
                return;
            case 16:
                i57 i57Var = (i57) ((uv0) obj).b;
                i57Var.y = false;
                i57Var.j(null);
                return;
            case 17:
                yr7 yr7Var = (yr7) obj;
                yr7Var.G = false;
                yr7Var.h0(null);
                yr7Var.j0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(fg6.M0(2131747890, "NoExceptions"));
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
                pk9 pk9Var = (pk9) obj;
                pk9Var.p0(true);
                ul.r(pk9Var.L);
                pk9Var.K = null;
                pk9Var.e.s(null);
                return;
            case 22:
                gl9 gl9Var = (gl9) obj;
                gl9Var.f = null;
                if (gl9Var.b != null) {
                    gl9Var.d.setVisibility(8);
                    gl9Var.b.setAdapter(gl9Var.a);
                    return;
                }
                return;
            case 23:
                yia yiaVar = (yia) obj;
                yiaVar.a.a(false, true);
                yiaVar.o0(false, true);
                yiaVar.c.h3.O(false);
                return;
            case 24:
                p0c p0cVar = (p0c) obj;
                p0cVar.d = false;
                p0cVar.e = null;
                p0cVar.a.h3.O(true);
                p0cVar.a.z0(0);
                return;
            case 25:
                ((l7c) obj).x0(false);
                return;
            case 26:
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u20.i():void");
    }

    @Override
    public final void j(xk4 xk4Var) {
        switch (this.a) {
            case 2:
                h52 h52Var = (h52) this.b;
                g52 g52Var = h52Var.P;
                g52Var.S.remove(xk4Var);
                g52Var.Y(h52Var.R.getSearchField().getText().toString(), false);
                g52Var.a0(null, null, true);
                return;
            case 25:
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
                dh1 dh1Var = (dh1) obj;
                dh1Var.V = true;
                dh1Var.x0 = editTextBoldCursor.getText().toString();
                dh1Var.X0(true);
                return;
            case 19:
                hg8 hg8Var = (hg8) obj;
                hg8Var.a.getActionBar().G();
                hg8Var.b.getActionBar().G();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        ce9 ce9Var;
        int b;
        xu xuVar;
        el3 el3Var;
        j4a j4aVar;
        ie9 ie9Var;
        byte b2 = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                l30 l30Var = (l30) obj;
                k30 k30Var = l30Var.p1;
                if (length > 0) {
                    k30Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                l30Var.l1 = false;
                k30Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((h52) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                h62 h62Var = (h62) obj;
                ld ldVar = h62Var.e0;
                xu xuVar2 = h62Var.g0;
                ce9 ce9Var2 = h62Var.h0;
                e62 e62Var = h62Var.i0;
                if (e62Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        h62Var.v0 = true;
                        h62Var.N.setShowSearchProgress(true);
                        xuVar2.setVisibility(8);
                        ldVar.setVisibility(8);
                        h62Var.y0();
                        if (ce9Var2.getAdapter() != e62Var) {
                            ce9Var2.setAdapter(e62Var);
                        }
                        ce9Var2.setVisibility(0);
                        h62Var.w0 = e62Var.f.isEmpty();
                        h62Var.x0();
                    } else {
                        xuVar2.setVisibility(0);
                        ldVar.setVisibility(0);
                        ce9Var2.setAdapter(null);
                        h62Var.y0();
                        ce9Var2.setVisibility(8);
                        h62Var.L.setVisibility(8);
                    }
                    e62Var.G(obj2);
                    return;
                }
                return;
            case 4:
                hc2 hc2Var = (hc2) obj;
                if (hc2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (ce9Var = hc2Var.b) != null) {
                        ie9 adapter = ce9Var.getAdapter();
                        gc2 gc2Var = hc2Var.e;
                        if (adapter != gc2Var) {
                            hc2Var.b.setAdapter(gc2Var);
                            hc2Var.e.f();
                            hc2Var.b.setFastScrollVisible(false);
                            hc2Var.b.setVerticalScrollBarEnabled(true);
                            hc2Var.d.b();
                        }
                    }
                    hc2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                wh2 wh2Var = (wh2) obj;
                if (wh2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (wh2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = wh2Var.c.getAdapter().b();
                    }
                    wh2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (xuVar = wh2Var.c) != null) {
                        ie9 adapter2 = xuVar.getAdapter();
                        sh2 sh2Var = wh2Var.a;
                        if (adapter2 != sh2Var) {
                            xu xuVar3 = wh2Var.c;
                            xuVar3.X1 = false;
                            xuVar3.Y1 = false;
                            xuVar3.setAdapter(sh2Var);
                            if (b == 0) {
                                wh2Var.C0(0);
                            }
                        }
                    }
                    wh2Var.D1.setVisibility(8);
                    wh2Var.C1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                wi2 wi2Var = (wi2) obj;
                wi2Var.n = editTextBoldCursor.getText().toString();
                ya yaVar = wi2Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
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
                        ce9 ce9Var3 = contactsActivity.d;
                        if (ce9Var3 != null) {
                            ce9Var3.setAdapter(contactsActivity.h);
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
                    ce9 ce9Var4 = contactsActivity.d;
                    if (ce9Var4 != null) {
                        ce9Var4.setAdapter(contactsActivity.b);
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
                m03 m03Var = (m03) obj;
                z42 z42Var = m03Var.d;
                if (isEmpty) {
                    z42Var.getClass();
                    z42Var.e = null;
                    m03Var.e = false;
                    m03Var.a.setAdapter(m03Var.c);
                    m03Var.a.setFastScrollVisible(true);
                    return;
                }
                z42Var.getClass();
                if (obj6 == null) {
                    z42Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) z42Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    z42Var.h = timer2;
                    timer2.schedule(new k03(z42Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    m03Var.e = true;
                    return;
                }
                return;
            case 9:
                fi3 fi3Var = (fi3) obj;
                fi3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                fi3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                xl3 xl3Var = (xl3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((el3Var = xl3Var.D0) != null && (j4aVar = el3Var.e0) != null && j4aVar.M()) || xl3Var.v3 || xl3Var.L)) {
                    xl3Var.m2 = true;
                    if (!xl3Var.s3) {
                        xl3Var.k5(true, false, true, false);
                    }
                }
                el3 el3Var2 = xl3Var.D0;
                if (el3Var2 != null) {
                    View currentView = el3Var2.getCurrentView();
                    boolean z2 = !el3Var2.h0;
                    if (!TextUtils.isEmpty(el3Var2.N0)) {
                        z = z2;
                    }
                    el3Var2.N0 = obj7;
                    el3Var2.P(currentView, el3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((z05) obj).Y0(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                wh5 wh5Var = (wh5) obj;
                wh5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != wh5Var.N) {
                    wh5Var.N = z3;
                    ce9 ce9Var5 = wh5Var.d;
                    if (ce9Var5 != null) {
                        if (!isEmpty2) {
                            ie9Var = wh5Var.f;
                        } else {
                            ie9Var = wh5Var.e;
                        }
                        ce9Var5.setAdapter(ie9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                rw5 rw5Var = (rw5) obj;
                if (editTextBoldCursor.length() != 0) {
                    rw5Var.y = true;
                    ow5 ow5Var = rw5Var.s;
                    if (!ow5Var.h) {
                        ow5Var.h = true;
                        ow5Var.f();
                    }
                    rw5Var.s.E(editTextBoldCursor.getText().toString());
                    rw5Var.h.setFastScrollVisible(false);
                    rw5Var.h.setVerticalScrollBarEnabled(true);
                    rw5Var.r.e(true, true);
                    rw5Var.r.setStickerType(1);
                    rw5Var.r.d.setText(fg6.M0(2131747846, null));
                    rw5Var.r.e.setText(fg6.M0(2131745480, null));
                    return;
                }
                rw5Var.c0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.m0(obj9);
                int length2 = obj9.length();
                ce9 ce9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (ce9Var6 != null) {
                        ce9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (ce9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                lh6 lh6Var = (lh6) obj;
                if (lh6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        lh6Var.v0 = true;
                        lh6Var.r.setShowSearchProgress(true);
                        hta htaVar = lh6Var.W;
                        if (htaVar != null) {
                            htaVar.setVisibility(8);
                        }
                        lh6Var.R.setVisibility(8);
                        lh6Var.P.setVisibility(8);
                        ie9 adapter3 = lh6Var.S.getAdapter();
                        e62 e62Var2 = lh6Var.T;
                        if (adapter3 != e62Var2) {
                            lh6Var.S.setAdapter(e62Var2);
                        }
                        lh6Var.S.setVisibility(0);
                        if (lh6Var.T.b() != 0) {
                            z = false;
                        }
                        lh6Var.w0 = z;
                    } else {
                        hta htaVar2 = lh6Var.W;
                        if (htaVar2 != null) {
                            htaVar2.setVisibility(0);
                        }
                        lh6Var.R.setVisibility(0);
                        lh6Var.P.setVisibility(0);
                        lh6Var.S.setAdapter(null);
                        lh6Var.S.setVisibility(8);
                    }
                    lh6Var.O0();
                    lh6Var.P0();
                    lh6Var.T.G(obj10);
                    return;
                }
                return;
            case 16:
                ((i57) ((uv0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((yr7) obj).h0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(fg6.M0(2131747846, "NoResult"));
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
                hg8 hg8Var = (hg8) obj;
                hg8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                hg8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                pk9 pk9Var = (pk9) obj;
                pk9Var.K = editTextBoldCursor.getText().toString();
                dj9 dj9Var = pk9Var.L;
                ul.r(dj9Var);
                ul.f3(dj9Var, 350L);
                return;
            case 22:
                String obj12 = editTextBoldCursor.getText().toString();
                gl9 gl9Var = (gl9) obj;
                if (obj12 == null) {
                    gl9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = gl9Var.f;
                    if (arrayList == null) {
                        gl9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < gl9Var.h.size(); i++) {
                        lcc lccVar = (lcc) gl9Var.h.get(i);
                        if (lccVar.d.startsWith(lowerCase)) {
                            gl9Var.f.add(0, lccVar);
                        } else if (lccVar.d.contains(lowerCase)) {
                            gl9Var.f.add(lccVar);
                        }
                    }
                    gl9Var.c.f();
                }
                int length3 = obj12.length();
                ce9 ce9Var7 = gl9Var.b;
                if (length3 != 0) {
                    if (ce9Var7 != null) {
                        ce9Var7.setAdapter(gl9Var.c);
                        return;
                    }
                    return;
                } else if (ce9Var7 != null) {
                    gl9Var.d.setVisibility(8);
                    gl9Var.b.setAdapter(gl9Var.a);
                    return;
                } else {
                    return;
                }
            case 23:
                ((yia) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 24:
                p0c p0cVar = (p0c) obj;
                p0cVar.e = editTextBoldCursor.getText().toString();
                p0cVar.a.h3.O(true);
                p0cVar.a.z0(0);
                return;
            case 25:
                String obj13 = editTextBoldCursor.getText().toString();
                h7c h7cVar = ((l7c) obj).s0;
                if (!h7cVar.e0.equals(obj13)) {
                    h7cVar.M(h7cVar.e[0], h7cVar.getCurrentPosition(), obj13, false);
                    return;
                }
                return;
            case 26:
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

    private final void r(xk4 xk4Var) {
    }
}
