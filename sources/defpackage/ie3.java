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
public final class ie3 extends LinearLayout implements tqb {
    public int E;
    public final srb a;
    public v66 b;
    public final sf2 c;
    public final q49 d;
    public final tnb e;
    public final tnb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public arb w;
    public boolean x;
    public hg0 y;

    public ie3(Context context, e eVar, int i) {
        super(context);
        int i2;
        v66 v66Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, dve.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        sf2 sf2Var = new sf2(currentAccount, 0L, null, i2);
        this.c = sf2Var;
        srb srbVar = new srb(getContext(), null, (byte) 5);
        this.a = srbVar;
        srbVar.setAdapter(sf2Var);
        srbVar.setSelectorDrawableColor(0);
        srbVar.setClipChildren(false);
        srbVar.setClipToPadding(false);
        srbVar.setHasFixedSize(true);
        srbVar.setItemAnimator(null);
        srbVar.setNestedScrollingEnabled(false);
        b();
        srbVar.setFocusable(false);
        srbVar.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        srbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        xl4 xl4Var = new xl4(getContext(), null);
        xl4Var.setViewType(14);
        xl4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(xl4Var, dve.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(srbVar, dve.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(xl4Var, dve.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(srbVar, dve.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        srbVar.setEmptyView(xl4Var);
        srbVar.X1 = true;
        srbVar.Y1 = false;
        if (i == 0) {
            q49 q49Var = new q49(2131624235, hm.L(28.0f), hm.L(28.0f), true, null);
            this.d = q49Var;
            q49Var.h = true;
            q49Var.a0 = true;
            q49Var.j();
            tnb tnbVar = new tnb(context);
            this.e = tnbVar;
            int i3 = brb.i6;
            hg0 f0 = brb.f0(brb.w0(null, i3, false), 2, -1);
            wrb M = asb.M(i3);
            tnbVar.setBackground(f0);
            asb.j(tnbVar, f0, null, M, null);
            addView(tnbVar, dve.c(-2.0f, -1));
            tnb tnbVar2 = new tnb(context);
            this.f = tnbVar2;
            tnbVar2.o(2131232103, nd6.M0(2131745187, null), false);
            addView(tnbVar2, dve.c(-2.0f, -1));
            tnbVar.setOnClickListener(new ge3(this, eVar, (byte) 0));
            q49Var.h = true;
            tnbVar2.setOnClickListener(new l81(eVar, (byte) 28));
            if (!brb.i1()) {
                q49Var.H(q49Var.e[0] - 1);
                tnbVar.p(nd6.M0(2131745163, null), q49Var, true);
                tnbVar.x += 2;
            } else {
                tnbVar.p(nd6.M0(2131745162, null), q49Var, true);
                tnbVar.x += 2;
            }
        }
        if (!iu6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(iu6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                j04 j04Var = new j04(eVar.getCurrentAccount());
                j04Var.e = "🎨";
                j04Var.c = fsb.d("🎨");
                j04Var.d = TLRPC.ChatTheme.ofEmoticon(j04Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && brb.O0(string) != null) {
                    if (i4 == -1) {
                        i4 = brb.O0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    arb O0 = brb.O0(string);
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
                if (string2 != null && brb.O0(string2) != null) {
                    if (i6 == -1) {
                        i6 = brb.O0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    arb O02 = brb.O0(string2);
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
                i04 i04Var = new i04();
                i04Var.a = brb.O0(str);
                i04Var.e = i5;
                j04Var.f.add(i04Var);
                j04Var.f.add(null);
                i04 i04Var2 = new i04();
                i04Var2.a = brb.O0(str2);
                i04Var2.e = i6;
                j04Var.f.add(i04Var2);
                j04Var.f.add(null);
                j04Var.m(eVar.getCurrentAccount());
                tf2 tf2Var = new tf2(j04Var);
                tf2Var.c = brb.i1() ? 0 : 2;
                arrayList.add(tf2Var);
            }
            sf2Var.d = arrayList;
            sf2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (v66Var = this.b) != null) {
            v66Var.g1(i7, hm.L(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = brb.I;
        this.x = brb.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (brb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (brb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (brb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (brb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (brb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!brb.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (brb.i1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        sf2 sf2Var = this.c;
        if (sf2Var.d != null) {
            int i = 0;
            while (true) {
                int size = sf2Var.d.size();
                arrayList = sf2Var.d;
                if (i >= size) {
                    break;
                }
                ((tf2) arrayList.get(i)).c = this.r;
                i++;
            }
            sf2Var.l(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = hm.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        srb srbVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            v66 v66Var = this.b;
            if (v66Var instanceof m75) {
                ((m75) v66Var).x1(i);
            } else {
                srbVar.setHasFixedSize(false);
                getContext();
                m75 m75Var = new m75(i);
                m75Var.O = new he3((byte) 0);
                this.b = m75Var;
                srbVar.setLayoutManager(m75Var);
            }
        } else if (this.b == null) {
            getContext();
            v66 v66Var2 = new v66(0, false);
            this.b = v66Var2;
            srbVar.setLayoutManager(v66Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        sf2 sf2Var = this.c;
        if (sf2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= sf2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((i04) ((tf2) sf2Var.d.get(i)).a.f.get(this.r)).b;
            arb i2 = ((tf2) sf2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (brb.I.a.equals(brb.q0(tL_theme.settings.get(((i04) ((tf2) sf2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = brb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    zqb zqbVar = (zqb) longSparseArray.get(tL_theme.id);
                    if (zqbVar != null && zqbVar.a == brb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (brb.I.a.equals(i2.k())) {
                        if (((i04) ((tf2) sf2Var.d.get(i)).a.f.get(this.r)).e == brb.I.Z) {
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
            this.h = sf2Var.d.size() - 1;
        }
        for (int i3 = 0; i3 < sf2Var.d.size(); i3++) {
            tf2 tf2Var = (tf2) sf2Var.d.get(i3);
            if (i3 == this.h) {
                z = true;
            } else {
                z = false;
            }
            tf2Var.d = z;
        }
        sf2Var.E(this.h);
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
        arb arbVar;
        q49 q49Var;
        int i;
        int i2;
        if (this.c != null && (arbVar = this.w) != null && (arbVar != brb.I || this.x != brb.i1())) {
            a();
            if (this.e != null && (q49Var = this.d) != null) {
                if (!q49Var.l0) {
                    q49 q49Var2 = this.d;
                    if (brb.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    q49Var2.H(i2);
                }
                tnb tnbVar = this.e;
                if (brb.i1()) {
                    i = 2131745162;
                } else {
                    i = 2131745163;
                }
                tnbVar.p(nd6.M0(i, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            q49 q49Var3 = this.d;
            if (q49Var3 != null) {
                q49Var3.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            tnb tnbVar2 = this.e;
            if (tnbVar2 != null) {
                brb.F1(tnbVar2.getBackground(), brb.w0(null, brb.i6, false), true);
                this.e.g(-1, brb.q6);
            }
            if (this.f != null) {
                int w0 = brb.w0(null, brb.d6, false);
                int w02 = brb.w0(null, brb.i6, false);
                hg0 hg0Var = this.y;
                if (um8.A(hg0Var) && this.f.getBackground() == hg0Var && hg0Var.getNumberOfLayers() > 0 && (hg0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) hg0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        hg0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    tnb tnbVar3 = this.f;
                    hg0 g0 = brb.g0(w0, w02);
                    this.y = g0;
                    tnbVar3.setBackground(g0);
                    this.E = w02;
                }
                tnb tnbVar4 = this.f;
                int i3 = brb.q6;
                tnbVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
