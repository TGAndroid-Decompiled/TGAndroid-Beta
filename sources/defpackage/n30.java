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
public final class n30 extends p7 {
    public final byte a;
    public final Object b;

    public n30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                jl3 jl3Var = (jl3) obj;
                t7 t7Var = jl3Var.I1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (jl3Var.s2 != null) {
                    jl3Var.finishFragment();
                    return false;
                }
                return true;
            case 19:
                ((xe8) obj).finishFragment();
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
                jl3 jl3Var = (jl3) this.b;
                aVar = ((e) jl3Var).actionBar;
                if (!aVar.D() && jl3Var.a4 == null) {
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
                    woa woaVar = profileActivity.X0;
                    woaVar.e.clearFocus();
                    pm.x1(woaVar.e);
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
                i5g i5gVar = wallpapersListActivity.L;
                i5gVar.n = null;
                i5gVar.E(null, true);
                wallpapersListActivity.N.setSearchFieldHint(rf6.M0(2131745345, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void g() {
        switch (this.a) {
            case 23:
                t7 t7Var = ((tla) this.b).e0;
                t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        j35 j35Var;
        byte b = this.a;
        zm4 zm4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                e40 e40Var = (e40) obj;
                if (e40Var.p1) {
                    e40Var.o1 = false;
                    e40Var.p1 = false;
                    e40Var.s0 = true;
                    e40Var.s1.E(null);
                    t7 t7Var = e40Var.c2;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vg1 vg1Var = (vg1) obj;
                vg1Var.A0 = "";
                vg1Var.M.setVisibility(0);
                if (vg1Var.Y) {
                    vg1Var.Y = false;
                    vg1Var.f1(true);
                    return;
                }
                return;
            case 2:
                y32 y32Var = (y32) obj;
                y32Var.q0 = false;
                y32Var.V.setVisibility(0);
                m32 m32Var = y32Var.N;
                vb9 adapter = m32Var.getAdapter();
                q32 q32Var = y32Var.P;
                if (adapter != q32Var) {
                    m32Var.setAdapter(q32Var);
                    int i = y32Var.r0;
                    if (i != -1 && i < q32Var.b()) {
                        y32Var.T.g1(y32Var.r0, y32Var.s0);
                    }
                }
                y32Var.r0 = -1;
                q32Var.f();
                y32Var.S.Y(null, true);
                return;
            case 3:
                x42 x42Var = (x42) obj;
                x42Var.x0 = false;
                x42Var.y0 = false;
                x42Var.l0.G(null);
                x42Var.x0();
                x42Var.j0.setVisibility(0);
                x42Var.h0.setVisibility(0);
                x42Var.k0.setVisibility(8);
                x42Var.O.setVisibility(8);
                x42Var.y0();
                return;
            case 4:
                wa2 wa2Var = (wa2) obj;
                wa2Var.e.G(null);
                wa2Var.R = false;
                wa2Var.b.setAdapter(wa2Var.a);
                wa2Var.a.f();
                wa2Var.b.setFastScrollVisible(true);
                wa2Var.b.setVerticalScrollBarEnabled(false);
                wa2Var.d.setShowAtCenter(false);
                wa2Var.d.b();
                return;
            case 5:
                ig2 ig2Var = (ig2) obj;
                ig2Var.e.F(null);
                ig2Var.r1 = false;
                pv pvVar = ig2Var.c;
                pvVar.a2 = false;
                pvVar.b2 = false;
                pvVar.setAdapter(ig2Var.a);
                ig2Var.a.f();
                ig2Var.c.setFastScrollVisible(true);
                ig2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                kh2 kh2Var = (kh2) obj;
                kh2Var.n = null;
                za zaVar = kh2Var.a;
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
                sy2 sy2Var = (sy2) obj;
                q32 q32Var2 = sy2Var.d;
                q32Var2.getClass();
                q32Var2.e = null;
                sy2Var.f = false;
                sy2Var.e = false;
                sy2Var.a.setAdapter(sy2Var.c);
                sy2Var.a.setFastScrollVisible(true);
                return;
            case 9:
                uh3 uh3Var = (uh3) obj;
                uh3Var.a.getActionBar().t(false);
                uh3Var.b.getSimpleActionBar().y(false);
                return;
            case 10:
                jl3 jl3Var = (jl3) obj;
                xk3 xk3Var = jl3Var.b0;
                if (xk3Var != null) {
                    ArrayList arrayList = xk3Var.K;
                    if (!arrayList.isEmpty() && xk3Var.M != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((yj4) arrayList.get(i2)).h) {
                                ((rk3) xk3Var.M).a((yj4) arrayList.get(i2));
                            }
                        }
                    }
                }
                jl3Var.o2 = false;
                jl3Var.p2 = false;
                il3 il3Var = jl3Var.i0[0];
                if (il3Var != null) {
                    fl3 fl3Var = il3Var.a;
                    if (jl3Var.b3 == 0) {
                        zm4Var = il3Var.x;
                    }
                    fl3Var.setEmptyView(zm4Var);
                    jl3Var.u5(false, false, true, false);
                }
                jl3Var.G5(false, false);
                ws7.e().k(278, Boolean.TRUE);
                jl3Var.b0.setCloseButtonVisible(false);
                jl3Var.F5(true);
                jl3Var.e3();
                j35Var = ((e) jl3Var).glassEngine;
                j35Var.g();
                return;
            case 11:
                ((i15) obj).a1(null);
                return;
            case 12:
                ch5 ch5Var = (ch5) obj;
                if (ch5Var.Q) {
                    ch5Var.f.E(null);
                    ch5Var.Q = false;
                    ch5Var.d.setAdapter(ch5Var.e);
                    return;
                }
                return;
            case 13:
                ((bw5) obj).j0();
                return;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.o0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                }
                return;
            case 15:
                vg6 vg6Var = (vg6) obj;
                vg6Var.x0 = false;
                vg6Var.y0 = false;
                vg6Var.W.G(null);
                vg6Var.W0();
                woa woaVar = vg6Var.Z;
                if (woaVar != null) {
                    woaVar.setVisibility(0);
                }
                vg6Var.U.setVisibility(0);
                vg6Var.S.setVisibility(0);
                vg6Var.V.setAdapter(null);
                vg6Var.V.setVisibility(8);
                vg6Var.V0(false);
                return;
            case 16:
                i47 i47Var = (i47) ((wv0) obj).b;
                i47Var.y = false;
                i47Var.k(null);
                return;
            case 17:
                wq7 wq7Var = (wq7) obj;
                wq7Var.J = false;
                wq7Var.o0(null);
                wq7Var.q0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(rf6.M0(2131747747, "NoExceptions"));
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
                mi9 mi9Var = (mi9) obj;
                mi9Var.f = null;
                if (mi9Var.b != null) {
                    mi9Var.d.setVisibility(8);
                    mi9Var.b.setAdapter(mi9Var.a);
                    return;
                }
                return;
            case 22:
                jfa jfaVar = (jfa) obj;
                jfaVar.a.a(false, true);
                jfaVar.v0(false, true);
                jfaVar.c.j3.O(false);
                return;
            case 23:
                tla tlaVar = (tla) obj;
                gs1 gs1Var = tlaVar.A0;
                ImageView imageView = tlaVar.i0;
                tlaVar.M0 = false;
                tlaVar.N0 = null;
                t7 t7Var2 = tlaVar.d0;
                if (t7Var2 != null) {
                    t7Var2.setVisibility(0);
                }
                if (imageView != null && tlaVar.W(0.0f) > 0.5f) {
                    imageView.setVisibility(0);
                }
                if (gs1Var != null) {
                    gs1Var.d.P(new y42((byte) 3));
                    gs1Var.h = 0L;
                    gs1Var.g(false);
                }
                kka kkaVar = tlaVar.M;
                if (kkaVar != null) {
                    hh1 hh1Var = kkaVar.a;
                    pu1 pu1Var = hh1Var.Ed;
                    if (pu1Var != null) {
                        pu1Var.h();
                    }
                    hh1Var.L3 = false;
                    hh1Var.v0 = false;
                    hh1Var.hd(false);
                    hh1Var.Ld();
                }
                tlaVar.L0 = false;
                tlaVar.setSearchItemVisibility(0);
                tlaVar.U.G(null, true);
                tlaVar.W.G(null, true);
                tlaVar.V.G(null, true);
                tlaVar.a0.F(null, true);
                hla hlaVar = tlaVar.L;
                if (hlaVar != null) {
                    hlaVar.E(null, null);
                }
                tlaVar.Y0(false);
                d79 d79Var = tlaVar.j0;
                if (d79Var != null) {
                    d79Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(t43.h).start();
                }
                if (tlaVar.q0) {
                    tlaVar.q0 = false;
                    return;
                } else {
                    tlaVar.E1(false);
                    return;
                }
            case 24:
                xz7 xz7Var = (xz7) obj;
                xz7Var.c = false;
                xz7Var.d = null;
                xz7Var.b.j3.O(true);
                xz7Var.b.B0(0);
                return;
            case 25:
                ((l6f) obj).E0(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n30.i():void");
    }

    @Override
    public final void j(yj4 yj4Var) {
        switch (this.a) {
            case 2:
                y32 y32Var = (y32) this.b;
                x32 x32Var = y32Var.S;
                x32Var.V.remove(yj4Var);
                x32Var.Y(y32Var.U.getSearchField().getText().toString(), false);
                x32Var.a0(null, null, true);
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
                vg1 vg1Var = (vg1) obj;
                vg1Var.Y = true;
                vg1Var.A0 = editTextBoldCursor.getText().toString();
                vg1Var.f1(true);
                return;
            case 19:
                xe8 xe8Var = (xe8) obj;
                xe8Var.a.getActionBar().H();
                xe8Var.b.getActionBar().H();
                return;
            case 23:
                kka kkaVar = ((tla) obj).M;
                if (kkaVar != null) {
                    kkaVar.a.U7();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        rb9 rb9Var;
        int b;
        pv pvVar;
        sk3 sk3Var;
        e1a e1aVar;
        vb9 vb9Var;
        boolean z;
        hla hlaVar;
        byte b2 = this.a;
        boolean z2 = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                e40 e40Var = (e40) obj;
                d40 d40Var = e40Var.s1;
                if (length > 0) {
                    d40Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                e40Var.o1 = false;
                d40Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((y32) obj).S.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                x42 x42Var = (x42) obj;
                ke keVar = x42Var.h0;
                pv pvVar2 = x42Var.j0;
                rb9 rb9Var2 = x42Var.k0;
                u42 u42Var = x42Var.l0;
                if (u42Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        x42Var.y0 = true;
                        x42Var.Q.setShowSearchProgress(true);
                        pvVar2.setVisibility(8);
                        keVar.setVisibility(8);
                        x42Var.y0();
                        if (rb9Var2.getAdapter() != u42Var) {
                            rb9Var2.setAdapter(u42Var);
                        }
                        rb9Var2.setVisibility(0);
                        x42Var.z0 = u42Var.f.isEmpty();
                        x42Var.x0();
                    } else {
                        pvVar2.setVisibility(0);
                        keVar.setVisibility(0);
                        rb9Var2.setAdapter(null);
                        x42Var.y0();
                        rb9Var2.setVisibility(8);
                        x42Var.O.setVisibility(8);
                    }
                    u42Var.G(obj2);
                    return;
                }
                return;
            case 4:
                wa2 wa2Var = (wa2) obj;
                if (wa2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (rb9Var = wa2Var.b) != null) {
                        vb9 adapter = rb9Var.getAdapter();
                        q32 q32Var = wa2Var.e;
                        if (adapter != q32Var) {
                            wa2Var.b.setAdapter(q32Var);
                            wa2Var.e.f();
                            wa2Var.b.setFastScrollVisible(false);
                            wa2Var.b.setVerticalScrollBarEnabled(true);
                            wa2Var.d.b();
                        }
                    }
                    wa2Var.e.G(obj3);
                    return;
                }
                return;
            case 5:
                ig2 ig2Var = (ig2) obj;
                if (ig2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (ig2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = ig2Var.c.getAdapter().b();
                    }
                    ig2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (pvVar = ig2Var.c) != null) {
                        vb9 adapter2 = pvVar.getAdapter();
                        eg2 eg2Var = ig2Var.a;
                        if (adapter2 != eg2Var) {
                            pv pvVar3 = ig2Var.c;
                            pvVar3.a2 = false;
                            pvVar3.b2 = false;
                            pvVar3.setAdapter(eg2Var);
                            if (b == 0) {
                                ig2Var.K0(0);
                            }
                        }
                    }
                    ig2Var.G1.setVisibility(8);
                    ig2Var.F1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                kh2 kh2Var = (kh2) obj;
                kh2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = kh2Var.a;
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
                        rb9 rb9Var3 = contactsActivity.d;
                        if (rb9Var3 != null) {
                            rb9Var3.setAdapter(contactsActivity.h);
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
                    rb9 rb9Var4 = contactsActivity.d;
                    if (rb9Var4 != null) {
                        rb9Var4.setAdapter(contactsActivity.b);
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
                sy2 sy2Var = (sy2) obj;
                q32 q32Var2 = sy2Var.d;
                if (isEmpty) {
                    q32Var2.getClass();
                    q32Var2.e = null;
                    sy2Var.e = false;
                    sy2Var.a.setAdapter(sy2Var.c);
                    sy2Var.a.setFastScrollVisible(true);
                    return;
                }
                q32Var2.getClass();
                if (obj6 == null) {
                    q32Var2.e = null;
                } else {
                    try {
                        Timer timer = (Timer) q32Var2.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    q32Var2.h = timer2;
                    timer2.schedule(new qy2(q32Var2, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    sy2Var.e = true;
                    return;
                }
                return;
            case 9:
                uh3 uh3Var = (uh3) obj;
                uh3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                uh3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                jl3 jl3Var = (jl3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((sk3Var = jl3Var.G0) != null && (e1aVar = sk3Var.h0) != null && e1aVar.M()) || jl3Var.y3 || jl3Var.O)) {
                    jl3Var.p2 = true;
                    if (!jl3Var.v3) {
                        jl3Var.u5(true, false, true, false);
                    }
                }
                sk3 sk3Var2 = jl3Var.G0;
                if (sk3Var2 != null) {
                    View currentView = sk3Var2.getCurrentView();
                    boolean z3 = !sk3Var2.k0;
                    if (!TextUtils.isEmpty(sk3Var2.Q0)) {
                        z2 = z3;
                    }
                    sk3Var2.Q0 = obj7;
                    sk3Var2.O(currentView, sk3Var2.getCurrentPosition(), obj7, z2);
                    return;
                }
                return;
            case 11:
                ((i15) obj).a1(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                ch5 ch5Var = (ch5) obj;
                ch5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z4 = !isEmpty2;
                if (z4 != ch5Var.Q) {
                    ch5Var.Q = z4;
                    rb9 rb9Var5 = ch5Var.d;
                    if (rb9Var5 != null) {
                        if (!isEmpty2) {
                            vb9Var = ch5Var.f;
                        } else {
                            vb9Var = ch5Var.e;
                        }
                        rb9Var5.setAdapter(vb9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                bw5 bw5Var = (bw5) obj;
                if (editTextBoldCursor.length() != 0) {
                    bw5Var.y = true;
                    xv5 xv5Var = bw5Var.s;
                    if (!xv5Var.h) {
                        xv5Var.h = true;
                        xv5Var.f();
                    }
                    bw5Var.s.E(editTextBoldCursor.getText().toString());
                    bw5Var.h.setFastScrollVisible(false);
                    bw5Var.h.setVerticalScrollBarEnabled(true);
                    bw5Var.r.e(true, true);
                    bw5Var.r.setStickerType(1);
                    bw5Var.r.d.setText(rf6.M0(2131747703, null));
                    bw5Var.r.e.setText(rf6.M0(2131745336, null));
                    return;
                }
                bw5Var.j0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.o0(obj9);
                int length2 = obj9.length();
                rb9 rb9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (rb9Var6 != null) {
                        rb9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (rb9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                vg6 vg6Var = (vg6) obj;
                if (vg6Var.W != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        vg6Var.y0 = true;
                        vg6Var.r.setShowSearchProgress(true);
                        woa woaVar = vg6Var.Z;
                        if (woaVar != null) {
                            woaVar.setVisibility(8);
                        }
                        vg6Var.U.setVisibility(8);
                        vg6Var.S.setVisibility(8);
                        vb9 adapter3 = vg6Var.V.getAdapter();
                        u42 u42Var2 = vg6Var.W;
                        if (adapter3 != u42Var2) {
                            vg6Var.V.setAdapter(u42Var2);
                        }
                        vg6Var.V.setVisibility(0);
                        if (vg6Var.W.b() != 0) {
                            z2 = false;
                        }
                        vg6Var.z0 = z2;
                    } else {
                        woa woaVar2 = vg6Var.Z;
                        if (woaVar2 != null) {
                            woaVar2.setVisibility(0);
                        }
                        vg6Var.U.setVisibility(0);
                        vg6Var.S.setVisibility(0);
                        vg6Var.V.setAdapter(null);
                        vg6Var.V.setVisibility(8);
                    }
                    vg6Var.W0();
                    vg6Var.X0();
                    vg6Var.W.G(obj10);
                    return;
                }
                return;
            case 16:
                ((i47) ((wv0) obj).b).k(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((wq7) obj).o0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(rf6.M0(2131747703, "NoResult"));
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
                xe8 xe8Var = (xe8) obj;
                xe8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                xe8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                mi9 mi9Var = (mi9) obj;
                if (obj12 == null) {
                    mi9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = mi9Var.f;
                    if (arrayList == null) {
                        mi9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < mi9Var.h.size(); i++) {
                        xbf xbfVar = (xbf) mi9Var.h.get(i);
                        if (xbfVar.d.startsWith(lowerCase)) {
                            mi9Var.f.add(0, xbfVar);
                        } else if (xbfVar.d.contains(lowerCase)) {
                            mi9Var.f.add(xbfVar);
                        }
                    }
                    mi9Var.c.f();
                }
                int length3 = obj12.length();
                rb9 rb9Var7 = mi9Var.b;
                if (length3 != 0) {
                    if (rb9Var7 != null) {
                        rb9Var7.setAdapter(mi9Var.c);
                        return;
                    }
                    return;
                } else if (rb9Var7 != null) {
                    mi9Var.d.setVisibility(8);
                    mi9Var.b.setAdapter(mi9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((jfa) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 23:
                String obj13 = editTextBoldCursor.getText().toString();
                tla tlaVar = (tla) obj;
                kka kkaVar = tlaVar.M;
                if (kkaVar != null) {
                    hh1 hh1Var = kkaVar.a;
                    t7 t7Var = hh1Var.o0;
                    if (t7Var != null) {
                        hh1Var.M3 = obj13;
                        t7Var.Q(obj13, false);
                    }
                    if (TextUtils.isEmpty(obj13) && tlaVar.N0 == null) {
                        hh1 hh1Var2 = kkaVar.a;
                        pu1 pu1Var = hh1Var2.Ed;
                        if (pu1Var != null) {
                            pu1Var.h();
                        }
                        hh1Var2.L3 = false;
                        hh1Var2.v0 = false;
                        hh1Var2.hd(false);
                        hh1Var2.Ld();
                    }
                }
                tlaVar.setSearchItemVisibility(8);
                if (obj13.length() == 0 && tlaVar.N0 == null) {
                    z = false;
                } else {
                    z = true;
                }
                tlaVar.L0 = z;
                tlaVar.post(new d5a(this, (byte) 19));
                int i2 = tlaVar.b0[0].y;
                if (i2 == 1) {
                    xka xkaVar = tlaVar.U;
                    if (xkaVar != null) {
                        xkaVar.G(obj13, true);
                        return;
                    }
                    return;
                } else if (i2 == 3) {
                    xka xkaVar2 = tlaVar.W;
                    if (xkaVar2 != null) {
                        xkaVar2.G(obj13, true);
                        return;
                    }
                    return;
                } else if (i2 == 4) {
                    xka xkaVar3 = tlaVar.V;
                    if (xkaVar3 != null) {
                        xkaVar3.G(obj13, true);
                        return;
                    }
                    return;
                } else if (i2 == 7) {
                    uka ukaVar = tlaVar.a0;
                    if (ukaVar != null) {
                        ukaVar.F(obj13, true);
                        return;
                    }
                    return;
                } else if (i2 == 11 && (hlaVar = tlaVar.L) != null) {
                    hlaVar.E(tlaVar.N0, obj13);
                    return;
                } else {
                    return;
                }
            case 24:
                xz7 xz7Var = (xz7) obj;
                xz7Var.d = editTextBoldCursor.getText().toString();
                xz7Var.b.j3.O(true);
                xz7Var.b.B0(0);
                return;
            case 25:
                String obj14 = editTextBoldCursor.getText().toString();
                i6f i6fVar = ((l6f) obj).v0;
                if (!i6fVar.h0.equals(obj14)) {
                    i6fVar.L(i6fVar.e[0], i6fVar.getCurrentPosition(), obj14, false);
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

    private final void r(yj4 yj4Var) {
    }
}
