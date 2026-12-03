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
public final class af3 extends LinearLayout implements ptb {
    public int E;
    public final mub a;
    public w86 b;
    public final dg2 c;
    public final l79 d;
    public final qqb e;
    public final qqb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public vtb w;
    public boolean x;
    public fg0 y;

    public af3(Context context, e eVar, int i) {
        super(context);
        int i2;
        w86 w86Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, sye.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        dg2 dg2Var = new dg2(currentAccount, 0L, null, i2);
        this.c = dg2Var;
        mub mubVar = new mub(getContext(), null, (byte) 5);
        this.a = mubVar;
        mubVar.setAdapter(dg2Var);
        mubVar.setSelectorDrawableColor(0);
        mubVar.setClipChildren(false);
        mubVar.setClipToPadding(false);
        mubVar.setHasFixedSize(true);
        mubVar.setItemAnimator(null);
        mubVar.setNestedScrollingEnabled(false);
        b();
        mubVar.setFocusable(false);
        mubVar.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        mubVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        mn4 mn4Var = new mn4(getContext(), null);
        mn4Var.setViewType(14);
        mn4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(mn4Var, sye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(mubVar, sye.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(mn4Var, sye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(mubVar, sye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        mubVar.setEmptyView(mn4Var);
        mubVar.X1 = true;
        mubVar.Y1 = false;
        if (i == 0) {
            l79 l79Var = new l79(2131624237, pl.M(28.0f), pl.M(28.0f), true, null);
            this.d = l79Var;
            l79Var.h = true;
            l79Var.a0 = true;
            l79Var.j();
            qqb qqbVar = new qqb(context);
            this.e = qqbVar;
            int i3 = wtb.i6;
            fg0 f0 = wtb.f0(wtb.w0(null, i3, false), 2, -1);
            qub M = uub.M(i3);
            qqbVar.setBackground(f0);
            uub.j(qqbVar, f0, null, M, null);
            addView(qqbVar, sye.c(-2.0f, -1));
            qqb qqbVar2 = new qqb(context);
            this.f = qqbVar2;
            qqbVar2.o(2131232105, qf6.M0(2131745204, null), false);
            addView(qqbVar2, sye.c(-2.0f, -1));
            qqbVar.setOnClickListener(new ye3(this, eVar, (byte) 0));
            l79Var.h = true;
            qqbVar2.setOnClickListener(new s91(eVar, (byte) 27));
            if (!wtb.i1()) {
                l79Var.I(l79Var.e[0] - 1);
                qqbVar.p(qf6.M0(2131745180, null), l79Var, true);
                qqbVar.x += 2;
            } else {
                qqbVar.p(qf6.M0(2131745179, null), l79Var, true);
                qqbVar.x += 2;
            }
        }
        if (!iw6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(iw6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                i14 i14Var = new i14(eVar.getCurrentAccount());
                i14Var.e = "🎨";
                i14Var.c = zub.d("🎨");
                i14Var.d = TLRPC.ChatTheme.ofEmoticon(i14Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && wtb.O0(string) != null) {
                    if (i4 == -1) {
                        i4 = wtb.O0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    vtb O0 = wtb.O0(string);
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
                if (string2 != null && wtb.O0(string2) != null) {
                    if (i6 == -1) {
                        i6 = wtb.O0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    vtb O02 = wtb.O0(string2);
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
                h14 h14Var = new h14();
                h14Var.a = wtb.O0(str);
                h14Var.e = i5;
                i14Var.f.add(h14Var);
                i14Var.f.add(null);
                h14 h14Var2 = new h14();
                h14Var2.a = wtb.O0(str2);
                h14Var2.e = i6;
                i14Var.f.add(h14Var2);
                i14Var.f.add(null);
                i14Var.m(eVar.getCurrentAccount());
                eg2 eg2Var = new eg2(i14Var);
                eg2Var.c = wtb.i1() ? 0 : 2;
                arrayList.add(eg2Var);
            }
            dg2Var.d = arrayList;
            dg2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (w86Var = this.b) != null) {
            w86Var.g1(i7, pl.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = wtb.I;
        this.x = wtb.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (wtb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (wtb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (wtb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (wtb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (wtb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!wtb.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (wtb.i1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        dg2 dg2Var = this.c;
        if (dg2Var.d != null) {
            int i = 0;
            while (true) {
                int size = dg2Var.d.size();
                arrayList = dg2Var.d;
                if (i >= size) {
                    break;
                }
                ((eg2) arrayList.get(i)).c = this.r;
                i++;
            }
            dg2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = pl.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        mub mubVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            w86 w86Var = this.b;
            if (w86Var instanceof n95) {
                ((n95) w86Var).x1(i);
            } else {
                mubVar.setHasFixedSize(false);
                getContext();
                n95 n95Var = new n95(i);
                n95Var.O = new ze3((byte) 0);
                this.b = n95Var;
                mubVar.setLayoutManager(n95Var);
            }
        } else if (this.b == null) {
            getContext();
            w86 w86Var2 = new w86(0, false);
            this.b = w86Var2;
            mubVar.setLayoutManager(w86Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        dg2 dg2Var = this.c;
        if (dg2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= dg2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((h14) ((eg2) dg2Var.d.get(i)).a.f.get(this.r)).b;
            vtb i2 = ((eg2) dg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (wtb.I.a.equals(wtb.q0(tL_theme.settings.get(((h14) ((eg2) dg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = wtb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    utb utbVar = (utb) longSparseArray.get(tL_theme.id);
                    if (utbVar != null && utbVar.a == wtb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (wtb.I.a.equals(i2.k())) {
                        if (((h14) ((eg2) dg2Var.d.get(i)).a.f.get(this.r)).e == wtb.I.Z) {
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
            this.h = dg2Var.d.size() - 1;
        }
        for (int i3 = 0; i3 < dg2Var.d.size(); i3++) {
            eg2 eg2Var = (eg2) dg2Var.d.get(i3);
            if (i3 == this.h) {
                z = true;
            } else {
                z = false;
            }
            eg2Var.d = z;
        }
        dg2Var.E(this.h);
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
        vtb vtbVar;
        l79 l79Var;
        int i;
        int i2;
        if (this.c != null && (vtbVar = this.w) != null && (vtbVar != wtb.I || this.x != wtb.i1())) {
            a();
            if (this.e != null && (l79Var = this.d) != null) {
                if (!l79Var.l0) {
                    l79 l79Var2 = this.d;
                    if (wtb.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    l79Var2.I(i2);
                }
                qqb qqbVar = this.e;
                if (wtb.i1()) {
                    i = 2131745179;
                } else {
                    i = 2131745180;
                }
                qqbVar.p(qf6.M0(i, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            l79 l79Var3 = this.d;
            if (l79Var3 != null) {
                l79Var3.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            qqb qqbVar2 = this.e;
            if (qqbVar2 != null) {
                wtb.F1(qqbVar2.getBackground(), wtb.w0(null, wtb.i6, false), true);
                this.e.g(-1, wtb.q6);
            }
            if (this.f != null) {
                int w0 = wtb.w0(null, wtb.d6, false);
                int w02 = wtb.w0(null, wtb.i6, false);
                fg0 fg0Var = this.y;
                if (op8.A(fg0Var) && this.f.getBackground() == fg0Var && fg0Var.getNumberOfLayers() > 0 && (fg0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) fg0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        fg0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    qqb qqbVar3 = this.f;
                    fg0 g0 = wtb.g0(w0, w02);
                    this.y = g0;
                    qqbVar3.setBackground(g0);
                    this.E = w02;
                }
                qqb qqbVar4 = this.f;
                int i3 = wtb.q6;
                qqbVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
