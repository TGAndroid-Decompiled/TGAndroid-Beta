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
public final class b20 extends n7 {
    public final byte a;
    public final Object b;

    public b20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                yk3 yk3Var = (yk3) obj;
                r7 r7Var = yk3Var.F1;
                if (r7Var != null) {
                    r7Var.setVisibility(0);
                }
                if (yk3Var.p2 != null) {
                    yk3Var.finishFragment();
                    return false;
                }
                return true;
            case 18:
                ((yd8) obj).finishFragment();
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
                yk3 yk3Var = (yk3) this.b;
                aVar = ((e) yk3Var).actionBar;
                if (!aVar.C() && yk3Var.X3 == null) {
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
                    oqa oqaVar = profileActivity.U0;
                    oqaVar.e.clearFocus();
                    gl.u1(oqaVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.k3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                p1d p1dVar = wallpapersListActivity.I;
                p1dVar.n = null;
                p1dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(ue6.M0(2131745536, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        j15 j15Var;
        byte b = this.a;
        rm4 rm4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                s20 s20Var = (s20) obj;
                if (s20Var.m1) {
                    s20Var.l1 = false;
                    s20Var.m1 = false;
                    s20Var.p0 = true;
                    s20Var.p1.E(null);
                    r7 r7Var = s20Var.Z1;
                    if (r7Var != null) {
                        r7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                kg1 kg1Var = (kg1) obj;
                kg1Var.x0 = "";
                kg1Var.J.setVisibility(0);
                if (kg1Var.V) {
                    kg1Var.V = false;
                    kg1Var.W0(true);
                    return;
                }
                return;
            case 2:
                p42 p42Var = (p42) obj;
                p42Var.n0 = false;
                p42Var.S.setVisibility(0);
                d42 d42Var = p42Var.K;
                yb9 adapter = d42Var.getAdapter();
                h42 h42Var = p42Var.M;
                if (adapter != h42Var) {
                    d42Var.setAdapter(h42Var);
                    int i = p42Var.o0;
                    if (i != -1 && i < h42Var.b()) {
                        p42Var.Q.g1(p42Var.o0, p42Var.p0);
                    }
                }
                p42Var.o0 = -1;
                h42Var.f();
                p42Var.P.Y(null, true);
                return;
            case 3:
                p52 p52Var = (p52) obj;
                p52Var.u0 = false;
                p52Var.v0 = false;
                p52Var.i0.G(null);
                p52Var.x0();
                p52Var.g0.setVisibility(0);
                p52Var.e0.setVisibility(0);
                p52Var.h0.setVisibility(8);
                p52Var.L.setVisibility(8);
                p52Var.y0();
                return;
            case 4:
                pb2 pb2Var = (pb2) obj;
                pb2Var.e.F(null);
                pb2Var.O = false;
                pb2Var.b.setAdapter(pb2Var.a);
                pb2Var.a.f();
                pb2Var.b.setFastScrollVisible(true);
                pb2Var.b.setVerticalScrollBarEnabled(false);
                pb2Var.d.setShowAtCenter(false);
                pb2Var.d.b();
                return;
            case 5:
                eh2 eh2Var = (eh2) obj;
                eh2Var.e.F(null);
                eh2Var.o1 = false;
                eu euVar = eh2Var.c;
                euVar.X1 = false;
                euVar.Y1 = false;
                euVar.setAdapter(eh2Var.a);
                eh2Var.a.f();
                eh2Var.c.setFastScrollVisible(true);
                eh2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                ei2 ei2Var = (ei2) obj;
                ei2Var.n = null;
                va vaVar = ei2Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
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
                oz2 oz2Var = (oz2) obj;
                h42 h42Var2 = oz2Var.d;
                h42Var2.getClass();
                h42Var2.e = null;
                oz2Var.f = false;
                oz2Var.e = false;
                oz2Var.a.setAdapter(oz2Var.c);
                oz2Var.a.setFastScrollVisible(true);
                return;
            case 9:
                gh3 gh3Var = (gh3) obj;
                gh3Var.a.getActionBar().r(false);
                gh3Var.b.getActionBar().r(false);
                return;
            case 10:
                yk3 yk3Var = (yk3) obj;
                lk3 lk3Var = yk3Var.Y;
                if (lk3Var != null) {
                    ArrayList arrayList = lk3Var.H;
                    if (!arrayList.isEmpty() && lk3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((qj4) arrayList.get(i2)).h) {
                                ((ck3) lk3Var.J).a((qj4) arrayList.get(i2));
                            }
                        }
                    }
                }
                yk3Var.l2 = false;
                yk3Var.m2 = false;
                xk3 xk3Var = yk3Var.f0[0];
                if (xk3Var != null) {
                    uk3 uk3Var = xk3Var.a;
                    if (yk3Var.Y2 == 0) {
                        rm4Var = xk3Var.x;
                    }
                    uk3Var.setEmptyView(rm4Var);
                    yk3Var.j5(false, false, true, false);
                }
                yk3Var.v5(false, false);
                kr7.e().k(272, Boolean.TRUE);
                yk3Var.Y.setCloseButtonVisible(false);
                yk3Var.u5(true);
                yk3Var.W2();
                j15Var = ((e) yk3Var).glassEngine;
                j15Var.g();
                return;
            case 11:
                ((pz4) obj).Y0(null);
                return;
            case 12:
                mg5 mg5Var = (mg5) obj;
                if (mg5Var.N) {
                    mg5Var.f.E(null);
                    mg5Var.N = false;
                    mg5Var.d.setAdapter(mg5Var.e);
                    return;
                }
                return;
            case 13:
                ((iv5) obj).b0();
                return;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.l0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                }
                return;
            case 15:
                ag6 ag6Var = (ag6) obj;
                ag6Var.u0 = false;
                ag6Var.v0 = false;
                ag6Var.T.G(null);
                ag6Var.N0();
                oqa oqaVar = ag6Var.W;
                if (oqaVar != null) {
                    oqaVar.setVisibility(0);
                }
                ag6Var.R.setVisibility(0);
                ag6Var.P.setVisibility(0);
                ag6Var.S.setAdapter(null);
                ag6Var.S.setVisibility(8);
                ag6Var.M0(false);
                return;
            case 16:
                x37 x37Var = (x37) ((cv0) obj).b;
                x37Var.y = false;
                x37Var.j(null);
                return;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(ue6.M0(2131747934, "NoExceptions"));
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
                fi9 fi9Var = (fi9) obj;
                fi9Var.o0(true);
                gl.r(fi9Var.L);
                fi9Var.K = null;
                fi9Var.e.s(null);
                return;
            case 21:
                wi9 wi9Var = (wi9) obj;
                wi9Var.f = null;
                if (wi9Var.b != null) {
                    wi9Var.d.setVisibility(8);
                    wi9Var.b.setAdapter(wi9Var.a);
                    return;
                }
                return;
            case 22:
                nga ngaVar = (nga) obj;
                ngaVar.a.a(false, true);
                ngaVar.n0(false, true);
                ngaVar.c.g3.O(false);
                return;
            case 23:
                wxb wxbVar = (wxb) obj;
                wxbVar.d = false;
                wxbVar.e = null;
                wxbVar.a.g3.O(true);
                wxbVar.a.z0(0);
                return;
            case 24:
                ((t4c) obj).w0(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b20.i():void");
    }

    @Override
    public final void j(qj4 qj4Var) {
        switch (this.a) {
            case 2:
                p42 p42Var = (p42) this.b;
                o42 o42Var = p42Var.P;
                o42Var.S.remove(qj4Var);
                o42Var.Y(p42Var.R.getSearchField().getText().toString(), false);
                o42Var.a0(null, null, true);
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
                kg1 kg1Var = (kg1) obj;
                kg1Var.V = true;
                kg1Var.x0 = editTextBoldCursor.getText().toString();
                kg1Var.W0(true);
                return;
            case 18:
                yd8 yd8Var = (yd8) obj;
                yd8Var.a.getActionBar().H();
                yd8Var.b.getActionBar().H();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        qb9 qb9Var;
        int b;
        eu euVar;
        fk3 fk3Var;
        y1a y1aVar;
        yb9 yb9Var;
        byte b2 = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                s20 s20Var = (s20) obj;
                r20 r20Var = s20Var.p1;
                if (length > 0) {
                    r20Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                s20Var.l1 = false;
                r20Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((p42) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                p52 p52Var = (p52) obj;
                yc ycVar = p52Var.e0;
                eu euVar2 = p52Var.g0;
                qb9 qb9Var2 = p52Var.h0;
                m52 m52Var = p52Var.i0;
                if (m52Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        p52Var.v0 = true;
                        p52Var.N.setShowSearchProgress(true);
                        euVar2.setVisibility(8);
                        ycVar.setVisibility(8);
                        p52Var.y0();
                        if (qb9Var2.getAdapter() != m52Var) {
                            qb9Var2.setAdapter(m52Var);
                        }
                        qb9Var2.setVisibility(0);
                        p52Var.w0 = m52Var.f.isEmpty();
                        p52Var.x0();
                    } else {
                        euVar2.setVisibility(0);
                        ycVar.setVisibility(0);
                        qb9Var2.setAdapter(null);
                        p52Var.y0();
                        qb9Var2.setVisibility(8);
                        p52Var.L.setVisibility(8);
                    }
                    m52Var.G(obj2);
                    return;
                }
                return;
            case 4:
                pb2 pb2Var = (pb2) obj;
                if (pb2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (qb9Var = pb2Var.b) != null) {
                        yb9 adapter = qb9Var.getAdapter();
                        ob2 ob2Var = pb2Var.e;
                        if (adapter != ob2Var) {
                            pb2Var.b.setAdapter(ob2Var);
                            pb2Var.e.f();
                            pb2Var.b.setFastScrollVisible(false);
                            pb2Var.b.setVerticalScrollBarEnabled(true);
                            pb2Var.d.b();
                        }
                    }
                    pb2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                eh2 eh2Var = (eh2) obj;
                if (eh2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (eh2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = eh2Var.c.getAdapter().b();
                    }
                    eh2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (euVar = eh2Var.c) != null) {
                        yb9 adapter2 = euVar.getAdapter();
                        ah2 ah2Var = eh2Var.a;
                        if (adapter2 != ah2Var) {
                            eu euVar3 = eh2Var.c;
                            euVar3.X1 = false;
                            euVar3.Y1 = false;
                            euVar3.setAdapter(ah2Var);
                            if (b == 0) {
                                eh2Var.B0(0);
                            }
                        }
                    }
                    eh2Var.D1.setVisibility(8);
                    eh2Var.C1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                ei2 ei2Var = (ei2) obj;
                ei2Var.n = editTextBoldCursor.getText().toString();
                va vaVar = ei2Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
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
                        qb9 qb9Var3 = contactsActivity.d;
                        if (qb9Var3 != null) {
                            qb9Var3.setAdapter(contactsActivity.h);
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
                    qb9 qb9Var4 = contactsActivity.d;
                    if (qb9Var4 != null) {
                        qb9Var4.setAdapter(contactsActivity.b);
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
                oz2 oz2Var = (oz2) obj;
                h42 h42Var = oz2Var.d;
                if (isEmpty) {
                    h42Var.getClass();
                    h42Var.e = null;
                    oz2Var.e = false;
                    oz2Var.a.setAdapter(oz2Var.c);
                    oz2Var.a.setFastScrollVisible(true);
                    return;
                }
                h42Var.getClass();
                if (obj6 == null) {
                    h42Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) h42Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    h42Var.h = timer2;
                    timer2.schedule(new mz2(h42Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    oz2Var.e = true;
                    return;
                }
                return;
            case 9:
                gh3 gh3Var = (gh3) obj;
                gh3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                gh3Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                yk3 yk3Var = (yk3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((fk3Var = yk3Var.D0) != null && (y1aVar = fk3Var.e0) != null && y1aVar.M()) || yk3Var.v3 || yk3Var.L)) {
                    yk3Var.m2 = true;
                    if (!yk3Var.s3) {
                        yk3Var.j5(true, false, true, false);
                    }
                }
                fk3 fk3Var2 = yk3Var.D0;
                if (fk3Var2 != null) {
                    View currentView = fk3Var2.getCurrentView();
                    boolean z2 = !fk3Var2.h0;
                    if (!TextUtils.isEmpty(fk3Var2.N0)) {
                        z = z2;
                    }
                    fk3Var2.N0 = obj7;
                    fk3Var2.P(currentView, fk3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((pz4) obj).Y0(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                mg5 mg5Var = (mg5) obj;
                mg5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != mg5Var.N) {
                    mg5Var.N = z3;
                    qb9 qb9Var5 = mg5Var.d;
                    if (qb9Var5 != null) {
                        if (!isEmpty2) {
                            yb9Var = mg5Var.f;
                        } else {
                            yb9Var = mg5Var.e;
                        }
                        qb9Var5.setAdapter(yb9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                iv5 iv5Var = (iv5) obj;
                if (editTextBoldCursor.length() != 0) {
                    iv5Var.y = true;
                    fv5 fv5Var = iv5Var.s;
                    if (!fv5Var.h) {
                        fv5Var.h = true;
                        fv5Var.f();
                    }
                    iv5Var.s.E(editTextBoldCursor.getText().toString());
                    iv5Var.h.setFastScrollVisible(false);
                    iv5Var.h.setVerticalScrollBarEnabled(true);
                    iv5Var.r.e(true, true);
                    iv5Var.r.setStickerType(1);
                    iv5Var.r.d.setText(ue6.M0(2131747890, null));
                    iv5Var.r.e.setText(ue6.M0(2131745527, null));
                    return;
                }
                iv5Var.b0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.l0(obj9);
                int length2 = obj9.length();
                qb9 qb9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (qb9Var6 != null) {
                        qb9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (qb9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                ag6 ag6Var = (ag6) obj;
                if (ag6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        ag6Var.v0 = true;
                        ag6Var.r.setShowSearchProgress(true);
                        oqa oqaVar = ag6Var.W;
                        if (oqaVar != null) {
                            oqaVar.setVisibility(8);
                        }
                        ag6Var.R.setVisibility(8);
                        ag6Var.P.setVisibility(8);
                        yb9 adapter3 = ag6Var.S.getAdapter();
                        m52 m52Var2 = ag6Var.T;
                        if (adapter3 != m52Var2) {
                            ag6Var.S.setAdapter(m52Var2);
                        }
                        ag6Var.S.setVisibility(0);
                        if (ag6Var.T.b() != 0) {
                            z = false;
                        }
                        ag6Var.w0 = z;
                    } else {
                        oqa oqaVar2 = ag6Var.W;
                        if (oqaVar2 != null) {
                            oqaVar2.setVisibility(0);
                        }
                        ag6Var.R.setVisibility(0);
                        ag6Var.P.setVisibility(0);
                        ag6Var.S.setAdapter(null);
                        ag6Var.S.setVisibility(8);
                    }
                    ag6Var.N0();
                    ag6Var.O0();
                    ag6Var.T.G(obj10);
                    return;
                }
                return;
            case 16:
                ((x37) ((cv0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(ue6.M0(2131747890, "NoResult"));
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
                yd8 yd8Var = (yd8) obj;
                yd8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                yd8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 19:
                ((ProfileActivity) obj).e.I(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 20:
                fi9 fi9Var = (fi9) obj;
                fi9Var.K = editTextBoldCursor.getText().toString();
                tg9 tg9Var = fi9Var.L;
                gl.r(tg9Var);
                gl.e3(tg9Var, 350L);
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                wi9 wi9Var = (wi9) obj;
                if (obj12 == null) {
                    wi9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = wi9Var.f;
                    if (arrayList == null) {
                        wi9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < wi9Var.h.size(); i++) {
                        t9c t9cVar = (t9c) wi9Var.h.get(i);
                        if (t9cVar.d.startsWith(lowerCase)) {
                            wi9Var.f.add(0, t9cVar);
                        } else if (t9cVar.d.contains(lowerCase)) {
                            wi9Var.f.add(t9cVar);
                        }
                    }
                    wi9Var.c.f();
                }
                int length3 = obj12.length();
                qb9 qb9Var7 = wi9Var.b;
                if (length3 != 0) {
                    if (qb9Var7 != null) {
                        qb9Var7.setAdapter(wi9Var.c);
                        return;
                    }
                    return;
                } else if (qb9Var7 != null) {
                    wi9Var.d.setVisibility(8);
                    wi9Var.b.setAdapter(wi9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((nga) obj).f.I(editTextBoldCursor.getText().toString());
                return;
            case 23:
                wxb wxbVar = (wxb) obj;
                wxbVar.e = editTextBoldCursor.getText().toString();
                wxbVar.a.g3.O(true);
                wxbVar.a.z0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                p4c p4cVar = ((t4c) obj).s0;
                if (!p4cVar.e0.equals(obj13)) {
                    p4cVar.M(p4cVar.e[0], p4cVar.getCurrentPosition(), obj13, false);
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

    private final void r(qj4 qj4Var) {
    }
}
