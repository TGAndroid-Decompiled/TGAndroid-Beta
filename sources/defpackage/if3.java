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
public final class if3 extends LinearLayout implements bwb {
    public int E;
    public final zwb a;
    public pa6 b;
    public final kg2 c;
    public final z99 d;
    public final btb e;
    public final btb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public iwb w;
    public boolean x;
    public pg0 y;

    public if3(Context context, e eVar, int i) {
        super(context);
        int i2;
        pa6 pa6Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, b1f.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        kg2 kg2Var = new kg2(currentAccount, 0L, null, i2);
        this.c = kg2Var;
        zwb zwbVar = new zwb(getContext(), null, (byte) 5);
        this.a = zwbVar;
        zwbVar.setAdapter(kg2Var);
        zwbVar.setSelectorDrawableColor(0);
        zwbVar.setClipChildren(false);
        zwbVar.setClipToPadding(false);
        zwbVar.setHasFixedSize(true);
        zwbVar.setItemAnimator(null);
        zwbVar.setNestedScrollingEnabled(false);
        b();
        zwbVar.setFocusable(false);
        zwbVar.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        zwbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        ao4 ao4Var = new ao4(getContext(), null);
        ao4Var.setViewType(14);
        ao4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(ao4Var, b1f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(zwbVar, b1f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(ao4Var, b1f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(zwbVar, b1f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        zwbVar.setEmptyView(ao4Var);
        zwbVar.X1 = true;
        zwbVar.Y1 = false;
        if (i == 0) {
            z99 z99Var = new z99(2131624238, am.M(28.0f), am.M(28.0f), true, null);
            this.d = z99Var;
            z99Var.h = true;
            z99Var.a0 = true;
            z99Var.j();
            btb btbVar = new btb(context);
            this.e = btbVar;
            int i3 = jwb.i6;
            pg0 f0 = jwb.f0(jwb.x0(null, i3, false), 2, -1);
            dxb M = hxb.M(i3);
            btbVar.setBackground(f0);
            hxb.j(btbVar, f0, null, M, null);
            addView(btbVar, b1f.c(-2.0f, -1));
            btb btbVar2 = new btb(context);
            this.f = btbVar2;
            btbVar2.o(2131232107, jh6.M0(2131745141, null), false);
            addView(btbVar2, b1f.c(-2.0f, -1));
            btbVar.setOnClickListener(new gf3(this, eVar, (byte) 0));
            z99Var.h = true;
            btbVar2.setOnClickListener(new u81(eVar, (byte) 28));
            if (!jwb.k1()) {
                z99Var.I(z99Var.e[0] - 1);
                btbVar.p(jh6.M0(2131745117, null), z99Var, true);
                btbVar.y += 2;
            } else {
                btbVar.p(jh6.M0(2131745116, null), z99Var, true);
                btbVar.y += 2;
            }
        }
        if (!rx6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(rx6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                p14 p14Var = new p14(eVar.getCurrentAccount());
                p14Var.e = "🎨";
                p14Var.c = mxb.d("🎨");
                p14Var.d = TLRPC.ChatTheme.ofEmoticon(p14Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && jwb.P0(string) != null) {
                    if (i4 == -1) {
                        i4 = jwb.P0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    iwb P0 = jwb.P0(string);
                    if (P0 == null) {
                        i4 = 99;
                        string = "Blue";
                    } else {
                        i4 = P0.Z;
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
                if (string2 != null && jwb.P0(string2) != null) {
                    if (i6 == -1) {
                        i6 = jwb.P0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    iwb P02 = jwb.P0(string2);
                    if (P02 == null) {
                        i6 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i6 = P02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                }
                if (i6 == -1) {
                    i6 = 0;
                } else {
                    str2 = string2;
                }
                o14 o14Var = new o14();
                o14Var.a = jwb.P0(str);
                o14Var.e = i5;
                p14Var.f.add(o14Var);
                p14Var.f.add(null);
                o14 o14Var2 = new o14();
                o14Var2.a = jwb.P0(str2);
                o14Var2.e = i6;
                p14Var.f.add(o14Var2);
                p14Var.f.add(null);
                p14Var.m(eVar.getCurrentAccount());
                lg2 lg2Var = new lg2(p14Var);
                lg2Var.c = jwb.k1() ? 0 : 2;
                arrayList.add(lg2Var);
            }
            kg2Var.d = arrayList;
            kg2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (pa6Var = this.b) != null) {
            pa6Var.g1(i7, am.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = jwb.I;
        this.x = jwb.k1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (jwb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (jwb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (jwb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (jwb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (jwb.k1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!jwb.k1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (jwb.k1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        kg2 kg2Var = this.c;
        if (kg2Var.d != null) {
            int i = 0;
            while (true) {
                int size = kg2Var.d.size();
                arrayList = kg2Var.d;
                if (i >= size) {
                    break;
                }
                ((lg2) arrayList.get(i)).c = this.r;
                i++;
            }
            kg2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = am.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        zwb zwbVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            pa6 pa6Var = this.b;
            if (pa6Var instanceof gb5) {
                ((gb5) pa6Var).x1(i);
            } else {
                zwbVar.setHasFixedSize(false);
                getContext();
                gb5 gb5Var = new gb5(i);
                gb5Var.O = new hf3((byte) 0);
                this.b = gb5Var;
                zwbVar.setLayoutManager(gb5Var);
            }
        } else if (this.b == null) {
            getContext();
            pa6 pa6Var2 = new pa6(0, false);
            this.b = pa6Var2;
            zwbVar.setLayoutManager(pa6Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        kg2 kg2Var = this.c;
        if (kg2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= kg2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((o14) ((lg2) kg2Var.d.get(i)).a.f.get(this.r)).b;
            iwb i2 = ((lg2) kg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (jwb.I.a.equals(jwb.q0(tL_theme.settings.get(((o14) ((lg2) kg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = jwb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    hwb hwbVar = (hwb) longSparseArray.get(tL_theme.id);
                    if (hwbVar != null && hwbVar.a == jwb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (jwb.I.a.equals(i2.k())) {
                        if (((o14) ((lg2) kg2Var.d.get(i)).a.f.get(this.r)).e == jwb.I.Z) {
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
            this.h = kg2Var.d.size() - 1;
        }
        for (int i3 = 0; i3 < kg2Var.d.size(); i3++) {
            lg2 lg2Var = (lg2) kg2Var.d.get(i3);
            if (i3 == this.h) {
                z = true;
            } else {
                z = false;
            }
            lg2Var.d = z;
        }
        kg2Var.E(this.h);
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
        iwb iwbVar;
        z99 z99Var;
        int i;
        int i2;
        if (this.c != null && (iwbVar = this.w) != null && (iwbVar != jwb.I || this.x != jwb.k1())) {
            a();
            if (this.e != null && (z99Var = this.d) != null) {
                if (!z99Var.l0) {
                    z99 z99Var2 = this.d;
                    if (jwb.k1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    z99Var2.I(i2);
                }
                btb btbVar = this.e;
                if (jwb.k1()) {
                    i = 2131745116;
                } else {
                    i = 2131745117;
                }
                btbVar.p(jh6.M0(i, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            z99 z99Var3 = this.d;
            if (z99Var3 != null) {
                z99Var3.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            btb btbVar2 = this.e;
            if (btbVar2 != null) {
                jwb.H1(btbVar2.getBackground(), jwb.x0(null, jwb.i6, false), true);
                this.e.g(-1, jwb.q6);
            }
            if (this.f != null) {
                int x0 = jwb.x0(null, jwb.d6, false);
                int x02 = jwb.x0(null, jwb.i6, false);
                pg0 pg0Var = this.y;
                if (zr8.A(pg0Var) && this.f.getBackground() == pg0Var && pg0Var.getNumberOfLayers() > 0 && (pg0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) pg0Var.getDrawable(0)).setColor(x0);
                    if (x02 != this.E) {
                        this.E = x02;
                        pg0Var.setColor(ColorStateList.valueOf(x02));
                    }
                } else {
                    btb btbVar3 = this.f;
                    pg0 g0 = jwb.g0(x0, x02);
                    this.y = g0;
                    btbVar3.setBackground(g0);
                    this.E = x02;
                }
                btb btbVar4 = this.f;
                int i3 = jwb.q6;
                btbVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
