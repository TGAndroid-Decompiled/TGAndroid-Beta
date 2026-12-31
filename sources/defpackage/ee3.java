package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
public final class ee3 extends LinearLayout implements tue {
    public int H;
    public final pve a;
    public l86 b;
    public final ue2 c;
    public final a79 d;
    public final rre e;
    public final rre f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public zue w;
    public boolean x;
    public rq9 y;

    public ee3(Context context, e eVar, int i) {
        super(context);
        int i2;
        l86 l86Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, g2i.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        ue2 ue2Var = new ue2(currentAccount, 0L, null, i2);
        this.c = ue2Var;
        pve pveVar = new pve(getContext(), null, (byte) 5);
        this.a = pveVar;
        pveVar.setAdapter(ue2Var);
        pveVar.setSelectorDrawableColor(0);
        pveVar.setClipChildren(false);
        pveVar.setClipToPadding(false);
        pveVar.setHasFixedSize(true);
        pveVar.setItemAnimator(null);
        pveVar.setNestedScrollingEnabled(false);
        b();
        pveVar.setFocusable(false);
        pveVar.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        pveVar.setOnItemClickListener(new k0(this, eVar, (byte) 11));
        zm4 zm4Var = new zm4(getContext(), null);
        zm4Var.setViewType(14);
        zm4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(zm4Var, g2i.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(pveVar, g2i.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(zm4Var, g2i.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(pveVar, g2i.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        pveVar.setEmptyView(zm4Var);
        pveVar.a2 = true;
        pveVar.b2 = false;
        if (i == 0) {
            a79 a79Var = new a79(2131624252, pm.M(28.0f), pm.M(28.0f), true, null);
            this.d = a79Var;
            a79Var.h = true;
            a79Var.d0 = true;
            a79Var.j();
            rre rreVar = new rre(context);
            this.e = rreVar;
            int i3 = ave.c6;
            rq9 d0 = ave.d0(ave.v0(null, i3, false), 2, -1);
            xve M = bwe.M(i3);
            rreVar.setBackground(d0);
            bwe.j(rreVar, d0, null, M, null);
            addView(rreVar, g2i.c(-2.0f, -1));
            rre rreVar2 = new rre(context);
            this.f = rreVar2;
            rreVar2.o(2131232112, rf6.M0(2131745014, null), false);
            addView(rreVar2, g2i.c(-2.0f, -1));
            rreVar.setOnClickListener(new ce3(this, eVar, (byte) 0));
            a79Var.h = true;
            rreVar2.setOnClickListener(new d81(eVar, (byte) 29));
            if (!ave.j1()) {
                a79Var.I(a79Var.e[0] - 1);
                rreVar.p(rf6.M0(2131744990, null), a79Var, true);
                rreVar.y += 2;
            } else {
                rreVar.p(rf6.M0(2131744989, null), a79Var, true);
                rreVar.y += 2;
            }
        }
        if (!cw6.e0(eVar.getCurrentAccount()).E0.isEmpty()) {
            ArrayList arrayList = new ArrayList(cw6.e0(eVar.getCurrentAccount()).E0);
            if (i == 0) {
                e14 e14Var = new e14(eVar.getCurrentAccount());
                e14Var.e = "🎨";
                e14Var.c = gwe.d("🎨");
                e14Var.d = jbi.a(e14Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && ave.Q0(string) != null) {
                    if (i4 == -1) {
                        i4 = ave.Q0(string).j0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    zue Q0 = ave.Q0(string);
                    if (Q0 == null) {
                        i4 = 99;
                        string = "Blue";
                    } else {
                        i4 = Q0.c0;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                }
                if (i4 != -1) {
                    str = string;
                    i5 = i4;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i6 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 != null && ave.Q0(string2) != null) {
                    if (i6 == -1) {
                        i6 = ave.Q0(str).j0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    zue Q02 = ave.Q0(string2);
                    if (Q02 == null) {
                        i6 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i6 = Q02.c0;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                }
                if (i6 == -1) {
                    i6 = 0;
                } else {
                    str2 = string2;
                }
                d14 d14Var = new d14();
                d14Var.a = ave.Q0(str);
                d14Var.e = i5;
                e14Var.f.add(d14Var);
                e14Var.f.add(null);
                d14 d14Var2 = new d14();
                d14Var2.a = ave.Q0(str2);
                d14Var2.e = i6;
                e14Var.f.add(d14Var2);
                e14Var.f.add(null);
                e14Var.n(eVar.getCurrentAccount());
                ve2 ve2Var = new ve2(e14Var);
                ve2Var.c = ave.j1() ? 0 : 2;
                arrayList.add(ve2Var);
            }
            ue2Var.d = arrayList;
            ue2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (l86Var = this.b) != null) {
            l86Var.g1(i7, pm.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = ave.I;
        this.x = ave.j1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (ave.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (ave.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (ave.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (ave.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (ave.j1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!ave.j1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (ave.j1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        ue2 ue2Var = this.c;
        if (ue2Var.d != null) {
            int i = 0;
            while (true) {
                int size = ue2Var.d.size();
                arrayList = ue2Var.d;
                if (i >= size) {
                    break;
                }
                ((ve2) arrayList.get(i)).c = this.r;
                i++;
            }
            ue2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = pm.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        pve pveVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            l86 l86Var = this.b;
            if (l86Var instanceof va5) {
                ((va5) l86Var).x1(i);
            } else {
                pveVar.setHasFixedSize(false);
                getContext();
                va5 va5Var = new va5(i);
                va5Var.O = new de3((byte) 0);
                this.b = va5Var;
                pveVar.setLayoutManager(va5Var);
            }
        } else if (this.b == null) {
            getContext();
            l86 l86Var2 = new l86(0, false);
            this.b = l86Var2;
            pveVar.setLayoutManager(l86Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        ue2 ue2Var = this.c;
        if (ue2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= ue2Var.d.size()) {
                break;
            }
            c1d c1dVar = ((d14) ((ve2) ue2Var.d.get(i)).a.f.get(this.r)).b;
            zue j = ((ve2) ue2Var.d.get(i)).a.j(this.r);
            if (c1dVar != null) {
                if (ave.I.a.equals(ave.p0(c1dVar.settings.get(((d14) ((ve2) ue2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = ave.I.g0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    yue yueVar = (yue) longSparseArray.get(c1dVar.id);
                    if (yueVar != null && yueVar.a == ave.I.c0) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (j != null) {
                    if (ave.I.a.equals(j.k())) {
                        if (((d14) ((ve2) ue2Var.d.get(i)).a.f.get(this.r)).e == ave.I.c0) {
                            this.h = i;
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
                i++;
            }
        }
        if (this.h == -1 && this.n != 3) {
            this.h = ue2Var.d.size() - 1;
        }
        for (int i2 = 0; i2 < ue2Var.d.size(); i2++) {
            ve2 ve2Var = (ve2) ue2Var.d.get(i2);
            if (i2 == this.h) {
                z = true;
            } else {
                z = false;
            }
            ve2Var.d = z;
        }
        ue2Var.E(this.h);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        b();
        super.onMeasure(i, i2);
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
    }

    @Override
    public final void updateColors() {
        zue zueVar;
        a79 a79Var;
        int i;
        int i2;
        if (this.c != null && (zueVar = this.w) != null && (zueVar != ave.I || this.x != ave.j1())) {
            a();
            if (this.e != null && (a79Var = this.d) != null) {
                if (!a79Var.m0) {
                    a79 a79Var2 = this.d;
                    if (ave.j1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    a79Var2.I(i2);
                }
                rre rreVar = this.e;
                if (ave.j1()) {
                    i = 2131744989;
                } else {
                    i = 2131744990;
                }
                rreVar.p(rf6.M0(i, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            a79 a79Var3 = this.d;
            if (a79Var3 != null) {
                a79Var3.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.k6, false), PorterDuff.Mode.SRC_IN));
            }
            rre rreVar2 = this.e;
            if (rreVar2 != null) {
                ave.G1(rreVar2.getBackground(), ave.v0(null, ave.c6, false), true);
                this.e.g(-1, ave.k6);
            }
            if (this.f != null) {
                int v0 = ave.v0(null, ave.X5, false);
                int v02 = ave.v0(null, ave.c6, false);
                rq9 rq9Var = this.y;
                if (qp8.B(rq9Var) && this.f.getBackground() == rq9Var && rq9Var.getNumberOfLayers() > 0 && (rq9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) rq9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.H) {
                        this.H = v02;
                        rq9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    rre rreVar3 = this.f;
                    rq9 e0 = ave.e0(v0, v02);
                    this.y = e0;
                    rreVar3.setBackground(e0);
                    this.H = v02;
                }
                rre rreVar4 = this.f;
                int i3 = ave.k6;
                rreVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
