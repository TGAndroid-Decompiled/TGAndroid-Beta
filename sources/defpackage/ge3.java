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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ge3 extends LinearLayout implements ssb {
    public int E;
    public final ptb a;
    public a86 b;
    public final pf2 c;
    public final o69 d;
    public final spb e;
    public final spb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public ysb w;
    public boolean x;
    public rf0 y;

    public ge3(Context context, e eVar, int i) {
        super(context);
        int i2;
        a86 a86Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, rxe.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        pf2 pf2Var = new pf2(currentAccount, 0L, null, i2);
        this.c = pf2Var;
        ptb ptbVar = new ptb(getContext(), null, (byte) 5);
        this.a = ptbVar;
        ptbVar.setAdapter(pf2Var);
        ptbVar.setSelectorDrawableColor(0);
        ptbVar.setClipChildren(false);
        ptbVar.setClipToPadding(false);
        ptbVar.setHasFixedSize(true);
        ptbVar.setItemAnimator(null);
        ptbVar.setNestedScrollingEnabled(false);
        b();
        ptbVar.setFocusable(false);
        ptbVar.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        ptbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        rm4 rm4Var = new rm4(getContext(), null);
        rm4Var.setViewType(14);
        rm4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(rm4Var, rxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(ptbVar, rxe.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(rm4Var, rxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(ptbVar, rxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        ptbVar.setEmptyView(rm4Var);
        ptbVar.X1 = true;
        ptbVar.Y1 = false;
        if (i == 0) {
            o69 o69Var = new o69(2131624237, gl.M(28.0f), gl.M(28.0f), true, null);
            this.d = o69Var;
            o69Var.h = true;
            o69Var.a0 = true;
            o69Var.j();
            spb spbVar = new spb(context);
            this.e = spbVar;
            int i3 = zsb.i6;
            rf0 f0 = zsb.f0(zsb.w0(null, i3, false), 2, -1);
            ttb M = xtb.M(i3);
            spbVar.setBackground(f0);
            xtb.j(spbVar, f0, null, M, null);
            addView(spbVar, rxe.c(-2.0f, -1));
            spb spbVar2 = new spb(context);
            this.f = spbVar2;
            spbVar2.o(2131232105, ue6.M0(2131745211, null), false);
            addView(spbVar2, rxe.c(-2.0f, -1));
            spbVar.setOnClickListener(new ee3(this, eVar, (byte) 0));
            o69Var.h = true;
            spbVar2.setOnClickListener(new f91(eVar, (byte) 27));
            if (!zsb.i1()) {
                o69Var.H(o69Var.e[0] - 1);
                spbVar.p(ue6.M0(2131745187, null), o69Var, true);
                spbVar.x += 2;
            } else {
                spbVar.p(ue6.M0(2131745186, null), o69Var, true);
                spbVar.x += 2;
            }
        }
        if (!nv6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(nv6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                m04 m04Var = new m04(eVar.getCurrentAccount());
                m04Var.e = "🎨";
                m04Var.c = cub.d("🎨");
                m04Var.d = TLRPC.ChatTheme.ofEmoticon(m04Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && zsb.O0(string) != null) {
                    if (i4 == -1) {
                        i4 = zsb.O0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    ysb O0 = zsb.O0(string);
                    if (O0 == null) {
                        i4 = 99;
                        string = "Blue";
                    } else {
                        i4 = O0.Z;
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
                if (string2 != null && zsb.O0(string2) != null) {
                    if (i6 == -1) {
                        i6 = zsb.O0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    ysb O02 = zsb.O0(string2);
                    if (O02 == null) {
                        i6 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i6 = O02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                }
                if (i6 == -1) {
                    i6 = 0;
                } else {
                    str2 = string2;
                }
                l04 l04Var = new l04();
                l04Var.a = zsb.O0(str);
                l04Var.e = i5;
                m04Var.f.add(l04Var);
                m04Var.f.add(null);
                l04 l04Var2 = new l04();
                l04Var2.a = zsb.O0(str2);
                l04Var2.e = i6;
                m04Var.f.add(l04Var2);
                m04Var.f.add(null);
                m04Var.m(eVar.getCurrentAccount());
                qf2 qf2Var = new qf2(m04Var);
                qf2Var.c = zsb.i1() ? 0 : 2;
                arrayList.add(qf2Var);
            }
            pf2Var.d = arrayList;
            pf2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (a86Var = this.b) != null) {
            a86Var.g1(i7, gl.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = zsb.I;
        this.x = zsb.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (zsb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (zsb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (zsb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (zsb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (zsb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!zsb.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (zsb.i1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        pf2 pf2Var = this.c;
        if (pf2Var.d != null) {
            int i = 0;
            while (true) {
                int size = pf2Var.d.size();
                arrayList = pf2Var.d;
                if (i >= size) {
                    break;
                }
                ((qf2) arrayList.get(i)).c = this.r;
                i++;
            }
            pf2Var.l(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = gl.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        ptb ptbVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            a86 a86Var = this.b;
            if (a86Var instanceof r85) {
                ((r85) a86Var).x1(i);
            } else {
                ptbVar.setHasFixedSize(false);
                getContext();
                r85 r85Var = new r85(i);
                r85Var.O = new fe3((byte) 0);
                this.b = r85Var;
                ptbVar.setLayoutManager(r85Var);
            }
        } else if (this.b == null) {
            getContext();
            a86 a86Var2 = new a86(0, false);
            this.b = a86Var2;
            ptbVar.setLayoutManager(a86Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        pf2 pf2Var = this.c;
        if (pf2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= pf2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((l04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).b;
            ysb i2 = ((qf2) pf2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (zsb.I.a.equals(zsb.q0(tL_theme.settings.get(((l04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = zsb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    xsb xsbVar = (xsb) longSparseArray.get(tL_theme.id);
                    if (xsbVar != null && xsbVar.a == zsb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (zsb.I.a.equals(i2.k())) {
                        if (((l04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).e == zsb.I.Z) {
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
            this.h = pf2Var.d.size() - 1;
        }
        for (int i3 = 0; i3 < pf2Var.d.size(); i3++) {
            qf2 qf2Var = (qf2) pf2Var.d.get(i3);
            if (i3 == this.h) {
                z = true;
            } else {
                z = false;
            }
            qf2Var.d = z;
        }
        pf2Var.E(this.h);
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
        ysb ysbVar;
        o69 o69Var;
        int i;
        int i2;
        if (this.c != null && (ysbVar = this.w) != null && (ysbVar != zsb.I || this.x != zsb.i1())) {
            a();
            if (this.e != null && (o69Var = this.d) != null) {
                if (!o69Var.l0) {
                    o69 o69Var2 = this.d;
                    if (zsb.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    o69Var2.H(i2);
                }
                spb spbVar = this.e;
                if (zsb.i1()) {
                    i = 2131745186;
                } else {
                    i = 2131745187;
                }
                spbVar.p(ue6.M0(i, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            o69 o69Var3 = this.d;
            if (o69Var3 != null) {
                o69Var3.setColorFilter(new PorterDuffColorFilter(zsb.w0(null, zsb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            spb spbVar2 = this.e;
            if (spbVar2 != null) {
                zsb.F1(spbVar2.getBackground(), zsb.w0(null, zsb.i6, false), true);
                this.e.g(-1, zsb.q6);
            }
            if (this.f != null) {
                int w0 = zsb.w0(null, zsb.d6, false);
                int w02 = zsb.w0(null, zsb.i6, false);
                rf0 rf0Var = this.y;
                if (vo8.A(rf0Var) && this.f.getBackground() == rf0Var && rf0Var.getNumberOfLayers() > 0 && (rf0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) rf0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        rf0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    spb spbVar3 = this.f;
                    rf0 g0 = zsb.g0(w0, w02);
                    this.y = g0;
                    spbVar3.setBackground(g0);
                    this.E = w02;
                }
                spb spbVar4 = this.f;
                int i3 = zsb.q6;
                spbVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
