package defpackage;

import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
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
public final class s30 extends n7 {
    public final byte a;
    public final Object b;

    public s30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                zm3 zm3Var = (zm3) obj;
                r7 r7Var = zm3Var.I1;
                if (r7Var != null) {
                    r7Var.setVisibility(0);
                }
                if (zm3Var.s2 != null) {
                    zm3Var.finishFragment();
                    return false;
                }
                return true;
            case 19:
                ((ai8) obj).finishFragment();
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
                zm3 zm3Var = (zm3) this.b;
                aVar = ((e) zm3Var).actionBar;
                if (!aVar.D() && zm3Var.a4 == null) {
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
                    tta ttaVar = profileActivity.X0;
                    ttaVar.e.clearFocus();
                    nm.x1(ttaVar.e);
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
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                ttf ttfVar = wallpapersListActivity.L;
                ttfVar.n = null;
                ttfVar.E(null, true);
                wallpapersListActivity.N.setSearchFieldHint(ki6.M0(2131745378, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void g() {
        switch (this.a) {
            case 23:
                r7 r7Var = ((uqa) this.b).e0;
                r7Var.setTranslationX(((View) r7Var.getParent()).getMeasuredWidth() - r7Var.getRight());
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        c65 c65Var;
        byte b = this.a;
        kp4 kp4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                j40 j40Var = (j40) obj;
                if (j40Var.p1) {
                    j40Var.o1 = false;
                    j40Var.p1 = false;
                    j40Var.s0 = true;
                    j40Var.s1.E(null);
                    r7 r7Var = j40Var.c2;
                    if (r7Var != null) {
                        r7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                jh1 jh1Var = (jh1) obj;
                jh1Var.A0 = "";
                jh1Var.M.setVisibility(0);
                if (jh1Var.Y) {
                    jh1Var.Y = false;
                    jh1Var.f1(true);
                    return;
                }
                return;
            case 2:
                b52 b52Var = (b52) obj;
                b52Var.q0 = false;
                b52Var.V.setVisibility(0);
                p42 p42Var = b52Var.N;
                of9 adapter = p42Var.getAdapter();
                t42 t42Var = b52Var.P;
                if (adapter != t42Var) {
                    p42Var.setAdapter(t42Var);
                    int i = b52Var.r0;
                    if (i != -1 && i < t42Var.b()) {
                        b52Var.T.g1(b52Var.r0, b52Var.s0);
                    }
                }
                b52Var.r0 = -1;
                t42Var.f();
                b52Var.S.Y(null, true);
                return;
            case 3:
                a62 a62Var = (a62) obj;
                a62Var.x0 = false;
                a62Var.y0 = false;
                a62Var.l0.G(null);
                a62Var.y0();
                a62Var.j0.setVisibility(0);
                a62Var.h0.setVisibility(0);
                a62Var.k0.setVisibility(8);
                a62Var.O.setVisibility(8);
                a62Var.z0();
                return;
            case 4:
                dc2 dc2Var = (dc2) obj;
                dc2Var.e.G(null);
                dc2Var.R = false;
                dc2Var.b.setAdapter(dc2Var.a);
                dc2Var.a.f();
                dc2Var.b.setFastScrollVisible(true);
                dc2Var.b.setVerticalScrollBarEnabled(false);
                dc2Var.d.setShowAtCenter(false);
                dc2Var.d.b();
                return;
            case 5:
                uh2 uh2Var = (uh2) obj;
                uh2Var.e.F(null);
                uh2Var.r1 = false;
                ov ovVar = uh2Var.c;
                ovVar.a2 = false;
                ovVar.b2 = false;
                ovVar.setAdapter(uh2Var.a);
                uh2Var.a.f();
                uh2Var.c.setFastScrollVisible(true);
                uh2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                wi2 wi2Var = (wi2) obj;
                wi2Var.n = null;
                xa xaVar = wi2Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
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
                f03 f03Var = (f03) obj;
                t42 t42Var2 = f03Var.d;
                t42Var2.getClass();
                t42Var2.e = null;
                f03Var.f = false;
                f03Var.e = false;
                f03Var.a.setAdapter(f03Var.c);
                f03Var.a.setFastScrollVisible(true);
                return;
            case 9:
                kj3 kj3Var = (kj3) obj;
                kj3Var.a.getActionBar().t(false);
                kj3Var.b.getSimpleActionBar().y(false);
                return;
            case 10:
                zm3 zm3Var = (zm3) obj;
                mm3 mm3Var = zm3Var.b0;
                if (mm3Var != null) {
                    ArrayList arrayList = mm3Var.K;
                    if (!arrayList.isEmpty() && mm3Var.M != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((km4) arrayList.get(i2)).h) {
                                ((gm3) mm3Var.M).a((km4) arrayList.get(i2));
                            }
                        }
                    }
                }
                zm3Var.o2 = false;
                zm3Var.p2 = false;
                ym3 ym3Var = zm3Var.i0[0];
                if (ym3Var != null) {
                    vm3 vm3Var = ym3Var.a;
                    if (zm3Var.b3 == 0) {
                        kp4Var = ym3Var.x;
                    }
                    vm3Var.setEmptyView(kp4Var);
                    zm3Var.s5(false, false, true, false);
                }
                zm3Var.E5(false, false);
                yv7.e().k(278, Boolean.TRUE);
                zm3Var.b0.setCloseButtonVisible(false);
                zm3Var.D5(true);
                zm3Var.e3();
                c65Var = ((e) zm3Var).glassEngine;
                c65Var.g();
                return;
            case 11:
                ((z35) obj).a1(null);
                return;
            case 12:
                ck5 ck5Var = (ck5) obj;
                if (ck5Var.Q) {
                    ck5Var.f.E(null);
                    ck5Var.Q = false;
                    ck5Var.d.setAdapter(ck5Var.e);
                    return;
                }
                return;
            case 13:
                ((kz5) obj).k0();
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
                qj6 qj6Var = (qj6) obj;
                qj6Var.x0 = false;
                qj6Var.y0 = false;
                qj6Var.W.G(null);
                qj6Var.W0();
                tta ttaVar = qj6Var.Z;
                if (ttaVar != null) {
                    ttaVar.setVisibility(0);
                }
                qj6Var.U.setVisibility(0);
                qj6Var.S.setVisibility(0);
                qj6Var.V.setAdapter(null);
                qj6Var.V.setVisibility(8);
                qj6Var.V0(false);
                return;
            case 16:
                z67 z67Var = (z67) ((hw0) obj).b;
                z67Var.y = false;
                z67Var.j(null);
                return;
            case 17:
                yt7 yt7Var = (yt7) obj;
                yt7Var.J = false;
                yt7Var.p0(null);
                yt7Var.r0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(ki6.M0(2131747780, "NoExceptions"));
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
                gm9 gm9Var = (gm9) obj;
                gm9Var.f = null;
                if (gm9Var.b != null) {
                    gm9Var.d.setVisibility(8);
                    gm9Var.b.setAdapter(gm9Var.a);
                    return;
                }
                return;
            case 22:
                zja zjaVar = (zja) obj;
                zjaVar.a.a(false, true);
                zjaVar.w0(false, true);
                zjaVar.c.j3.O(false);
                return;
            case 23:
                uqa uqaVar = (uqa) obj;
                bt1 bt1Var = uqaVar.A0;
                ImageView imageView = uqaVar.i0;
                uqaVar.M0 = false;
                uqaVar.N0 = null;
                r7 r7Var2 = uqaVar.d0;
                if (r7Var2 != null) {
                    r7Var2.setVisibility(0);
                }
                if (imageView != null && uqaVar.W(0.0f) > 0.5f) {
                    imageView.setVisibility(0);
                }
                if (bt1Var != null) {
                    bt1Var.d.P(new b62((byte) 2));
                    bt1Var.h = 0L;
                    bt1Var.g(false);
                }
                gpa gpaVar = uqaVar.M;
                if (gpaVar != null) {
                    vh1 vh1Var = gpaVar.a;
                    rv1 rv1Var = vh1Var.Ed;
                    if (rv1Var != null) {
                        rv1Var.h();
                    }
                    vh1Var.L3 = false;
                    vh1Var.v0 = false;
                    vh1Var.fd(false);
                    vh1Var.Jd();
                }
                uqaVar.L0 = false;
                uqaVar.setSearchItemVisibility(0);
                uqaVar.U.G(null, true);
                uqaVar.W.G(null, true);
                uqaVar.V.G(null, true);
                uqaVar.a0.F(null, true);
                hqa hqaVar = uqaVar.L;
                if (hqaVar != null) {
                    hqaVar.E(null, null);
                }
                uqaVar.Y0(false);
                sa9 sa9Var = uqaVar.j0;
                if (sa9Var != null) {
                    sa9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(h63.h).start();
                }
                if (uqaVar.q0) {
                    uqaVar.q0 = false;
                    return;
                } else {
                    uqaVar.E1(false);
                    return;
                }
            case 24:
                boe boeVar = (boe) obj;
                boeVar.d = false;
                boeVar.e = null;
                boeVar.a.j3.O(true);
                boeVar.a.B0(0);
                return;
            case 25:
                ((uue) obj).F0(false);
                return;
            case 26:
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s30.i():void");
    }

    @Override
    public final void j(km4 km4Var) {
        switch (this.a) {
            case 2:
                b52 b52Var = (b52) this.b;
                a52 a52Var = b52Var.S;
                a52Var.V.remove(km4Var);
                a52Var.Y(b52Var.U.getSearchField().getText().toString(), false);
                a52Var.a0(null, null, true);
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
                jh1 jh1Var = (jh1) obj;
                jh1Var.Y = true;
                jh1Var.A0 = editTextBoldCursor.getText().toString();
                jh1Var.f1(true);
                return;
            case 19:
                ai8 ai8Var = (ai8) obj;
                ai8Var.a.getActionBar().I();
                ai8Var.b.getActionBar().I();
                return;
            case 23:
                gpa gpaVar = ((uqa) obj).M;
                if (gpaVar != null) {
                    gpaVar.a.U7();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        kf9 kf9Var;
        int b;
        ov ovVar;
        hm3 hm3Var;
        i5a i5aVar;
        of9 of9Var;
        boolean z;
        hqa hqaVar;
        byte b2 = this.a;
        boolean z2 = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                j40 j40Var = (j40) obj;
                i40 i40Var = j40Var.s1;
                if (length > 0) {
                    i40Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                j40Var.o1 = false;
                i40Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((b52) obj).S.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                a62 a62Var = (a62) obj;
                ie ieVar = a62Var.h0;
                ov ovVar2 = a62Var.j0;
                kf9 kf9Var2 = a62Var.k0;
                x52 x52Var = a62Var.l0;
                if (x52Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        a62Var.y0 = true;
                        a62Var.Q.setShowSearchProgress(true);
                        ovVar2.setVisibility(8);
                        ieVar.setVisibility(8);
                        a62Var.z0();
                        if (kf9Var2.getAdapter() != x52Var) {
                            kf9Var2.setAdapter(x52Var);
                        }
                        kf9Var2.setVisibility(0);
                        a62Var.z0 = x52Var.f.isEmpty();
                        a62Var.y0();
                    } else {
                        ovVar2.setVisibility(0);
                        ieVar.setVisibility(0);
                        kf9Var2.setAdapter(null);
                        a62Var.z0();
                        kf9Var2.setVisibility(8);
                        a62Var.O.setVisibility(8);
                    }
                    x52Var.G(obj2);
                    return;
                }
                return;
            case 4:
                dc2 dc2Var = (dc2) obj;
                if (dc2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (kf9Var = dc2Var.b) != null) {
                        of9 adapter = kf9Var.getAdapter();
                        t42 t42Var = dc2Var.e;
                        if (adapter != t42Var) {
                            dc2Var.b.setAdapter(t42Var);
                            dc2Var.e.f();
                            dc2Var.b.setFastScrollVisible(false);
                            dc2Var.b.setVerticalScrollBarEnabled(true);
                            dc2Var.d.b();
                        }
                    }
                    dc2Var.e.G(obj3);
                    return;
                }
                return;
            case 5:
                uh2 uh2Var = (uh2) obj;
                if (uh2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (uh2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = uh2Var.c.getAdapter().b();
                    }
                    uh2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (ovVar = uh2Var.c) != null) {
                        of9 adapter2 = ovVar.getAdapter();
                        qh2 qh2Var = uh2Var.a;
                        if (adapter2 != qh2Var) {
                            ov ovVar3 = uh2Var.c;
                            ovVar3.a2 = false;
                            ovVar3.b2 = false;
                            ovVar3.setAdapter(qh2Var);
                            if (b == 0) {
                                uh2Var.K0(0);
                            }
                        }
                    }
                    uh2Var.G1.setVisibility(8);
                    uh2Var.F1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                wi2 wi2Var = (wi2) obj;
                wi2Var.n = editTextBoldCursor.getText().toString();
                xa xaVar = wi2Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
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
                        kf9 kf9Var3 = contactsActivity.d;
                        if (kf9Var3 != null) {
                            kf9Var3.setAdapter(contactsActivity.h);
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
                    kf9 kf9Var4 = contactsActivity.d;
                    if (kf9Var4 != null) {
                        kf9Var4.setAdapter(contactsActivity.b);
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
                f03 f03Var = (f03) obj;
                t42 t42Var2 = f03Var.d;
                if (isEmpty) {
                    t42Var2.getClass();
                    t42Var2.e = null;
                    f03Var.e = false;
                    f03Var.a.setAdapter(f03Var.c);
                    f03Var.a.setFastScrollVisible(true);
                    return;
                }
                t42Var2.getClass();
                if (obj6 == null) {
                    t42Var2.e = null;
                } else {
                    try {
                        Timer timer = (Timer) t42Var2.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    t42Var2.h = timer2;
                    timer2.schedule(new d03(t42Var2, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    f03Var.e = true;
                    return;
                }
                return;
            case 9:
                kj3 kj3Var = (kj3) obj;
                kj3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                kj3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                zm3 zm3Var = (zm3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((hm3Var = zm3Var.G0) != null && (i5aVar = hm3Var.h0) != null && i5aVar.M()) || zm3Var.y3 || zm3Var.O)) {
                    zm3Var.p2 = true;
                    if (!zm3Var.v3) {
                        zm3Var.s5(true, false, true, false);
                    }
                }
                hm3 hm3Var2 = zm3Var.G0;
                if (hm3Var2 != null) {
                    View currentView = hm3Var2.getCurrentView();
                    boolean z3 = !hm3Var2.k0;
                    if (!TextUtils.isEmpty(hm3Var2.Q0)) {
                        z2 = z3;
                    }
                    hm3Var2.Q0 = obj7;
                    hm3Var2.P(currentView, hm3Var2.getCurrentPosition(), obj7, z2);
                    return;
                }
                return;
            case 11:
                ((z35) obj).a1(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                ck5 ck5Var = (ck5) obj;
                ck5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z4 = !isEmpty2;
                if (z4 != ck5Var.Q) {
                    ck5Var.Q = z4;
                    kf9 kf9Var5 = ck5Var.d;
                    if (kf9Var5 != null) {
                        if (!isEmpty2) {
                            of9Var = ck5Var.f;
                        } else {
                            of9Var = ck5Var.e;
                        }
                        kf9Var5.setAdapter(of9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                kz5 kz5Var = (kz5) obj;
                if (editTextBoldCursor.length() != 0) {
                    kz5Var.y = true;
                    hz5 hz5Var = kz5Var.s;
                    if (!hz5Var.h) {
                        hz5Var.h = true;
                        hz5Var.f();
                    }
                    kz5Var.s.E(editTextBoldCursor.getText().toString());
                    kz5Var.h.setFastScrollVisible(false);
                    kz5Var.h.setVerticalScrollBarEnabled(true);
                    kz5Var.r.e(true, true);
                    kz5Var.r.setStickerType(1);
                    kz5Var.r.d.setText(ki6.M0(2131747736, null));
                    kz5Var.r.e.setText(ki6.M0(2131745369, null));
                    return;
                }
                kz5Var.k0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.u0(obj9);
                int length2 = obj9.length();
                kf9 kf9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (kf9Var6 != null) {
                        kf9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (kf9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                qj6 qj6Var = (qj6) obj;
                if (qj6Var.W != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        qj6Var.y0 = true;
                        qj6Var.r.setShowSearchProgress(true);
                        tta ttaVar = qj6Var.Z;
                        if (ttaVar != null) {
                            ttaVar.setVisibility(8);
                        }
                        qj6Var.U.setVisibility(8);
                        qj6Var.S.setVisibility(8);
                        of9 adapter3 = qj6Var.V.getAdapter();
                        x52 x52Var2 = qj6Var.W;
                        if (adapter3 != x52Var2) {
                            qj6Var.V.setAdapter(x52Var2);
                        }
                        qj6Var.V.setVisibility(0);
                        if (qj6Var.W.b() != 0) {
                            z2 = false;
                        }
                        qj6Var.z0 = z2;
                    } else {
                        tta ttaVar2 = qj6Var.Z;
                        if (ttaVar2 != null) {
                            ttaVar2.setVisibility(0);
                        }
                        qj6Var.U.setVisibility(0);
                        qj6Var.S.setVisibility(0);
                        qj6Var.V.setAdapter(null);
                        qj6Var.V.setVisibility(8);
                    }
                    qj6Var.W0();
                    qj6Var.X0();
                    qj6Var.W.G(obj10);
                    return;
                }
                return;
            case 16:
                ((z67) ((hw0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((yt7) obj).p0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(ki6.M0(2131747736, "NoResult"));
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
                ai8 ai8Var = (ai8) obj;
                ai8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ai8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                gm9 gm9Var = (gm9) obj;
                if (obj12 == null) {
                    gm9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = gm9Var.f;
                    if (arrayList == null) {
                        gm9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < gm9Var.h.size(); i++) {
                        a0f a0fVar = (a0f) gm9Var.h.get(i);
                        if (a0fVar.d.startsWith(lowerCase)) {
                            gm9Var.f.add(0, a0fVar);
                        } else if (a0fVar.d.contains(lowerCase)) {
                            gm9Var.f.add(a0fVar);
                        }
                    }
                    gm9Var.c.f();
                }
                int length3 = obj12.length();
                kf9 kf9Var7 = gm9Var.b;
                if (length3 != 0) {
                    if (kf9Var7 != null) {
                        kf9Var7.setAdapter(gm9Var.c);
                        return;
                    }
                    return;
                } else if (kf9Var7 != null) {
                    gm9Var.d.setVisibility(8);
                    gm9Var.b.setAdapter(gm9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((zja) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 23:
                String obj13 = editTextBoldCursor.getText().toString();
                uqa uqaVar = (uqa) obj;
                gpa gpaVar = uqaVar.M;
                if (gpaVar != null) {
                    vh1 vh1Var = gpaVar.a;
                    r7 r7Var = vh1Var.o0;
                    if (r7Var != null) {
                        vh1Var.M3 = obj13;
                        r7Var.P(obj13, false);
                    }
                    if (TextUtils.isEmpty(obj13) && uqaVar.N0 == null) {
                        vh1 vh1Var2 = gpaVar.a;
                        rv1 rv1Var = vh1Var2.Ed;
                        if (rv1Var != null) {
                            rv1Var.h();
                        }
                        vh1Var2.L3 = false;
                        vh1Var2.v0 = false;
                        vh1Var2.fd(false);
                        vh1Var2.Jd();
                    }
                }
                uqaVar.setSearchItemVisibility(8);
                if (obj13.length() == 0 && uqaVar.N0 == null) {
                    z = false;
                } else {
                    z = true;
                }
                uqaVar.L0 = z;
                uqaVar.post(new i7a(this, (byte) 20));
                int i2 = uqaVar.b0[0].y;
                if (i2 == 1) {
                    tpa tpaVar = uqaVar.U;
                    if (tpaVar != null) {
                        tpaVar.G(obj13, true);
                        return;
                    }
                    return;
                } else if (i2 == 3) {
                    tpa tpaVar2 = uqaVar.W;
                    if (tpaVar2 != null) {
                        tpaVar2.G(obj13, true);
                        return;
                    }
                    return;
                } else if (i2 == 4) {
                    tpa tpaVar3 = uqaVar.V;
                    if (tpaVar3 != null) {
                        tpaVar3.G(obj13, true);
                        return;
                    }
                    return;
                } else if (i2 == 7) {
                    qpa qpaVar = uqaVar.a0;
                    if (qpaVar != null) {
                        qpaVar.F(obj13, true);
                        return;
                    }
                    return;
                } else if (i2 == 11 && (hqaVar = uqaVar.L) != null) {
                    hqaVar.E(uqaVar.N0, obj13);
                    return;
                } else {
                    return;
                }
            case 24:
                boe boeVar = (boe) obj;
                boeVar.e = editTextBoldCursor.getText().toString();
                boeVar.a.j3.O(true);
                boeVar.a.B0(0);
                return;
            case 25:
                String obj14 = editTextBoldCursor.getText().toString();
                que queVar = ((uue) obj).v0;
                if (!queVar.h0.equals(obj14)) {
                    queVar.M(queVar.e[0], queVar.getCurrentPosition(), obj14, false);
                    return;
                }
                return;
            case 26:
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

    private final void r(km4 km4Var) {
    }
}
