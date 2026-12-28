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
public final class uf3 extends LinearLayout implements tie {
    public int H;
    public final qje a;
    public tb6 b;
    public final fg2 c;
    public final pa9 d;
    public final tfe e;
    public final tfe f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public zie w;
    public boolean x;
    public wu9 y;

    public uf3(Context context, e eVar, int i) {
        super(context);
        int i2;
        tb6 tb6Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, nqh.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        fg2 fg2Var = new fg2(currentAccount, 0L, null, i2);
        this.c = fg2Var;
        qje qjeVar = new qje(getContext(), null, (byte) 5);
        this.a = qjeVar;
        qjeVar.setAdapter(fg2Var);
        qjeVar.setSelectorDrawableColor(0);
        qjeVar.setClipChildren(false);
        qjeVar.setClipToPadding(false);
        qjeVar.setHasFixedSize(true);
        qjeVar.setItemAnimator(null);
        qjeVar.setNestedScrollingEnabled(false);
        b();
        qjeVar.setFocusable(false);
        qjeVar.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        qjeVar.setOnItemClickListener(new k0(this, eVar, (byte) 11));
        kp4 kp4Var = new kp4(getContext(), null);
        kp4Var.setViewType(14);
        kp4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(kp4Var, nqh.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(qjeVar, nqh.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(kp4Var, nqh.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(qjeVar, nqh.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        qjeVar.setEmptyView(kp4Var);
        qjeVar.a2 = true;
        qjeVar.b2 = false;
        if (i == 0) {
            pa9 pa9Var = new pa9(2131624252, nm.M(28.0f), nm.M(28.0f), true, null);
            this.d = pa9Var;
            pa9Var.h = true;
            pa9Var.d0 = true;
            pa9Var.j();
            tfe tfeVar = new tfe(context);
            this.e = tfeVar;
            int i3 = aje.c6;
            wu9 d0 = aje.d0(aje.v0(null, i3, false), 2, -1);
            yje M = cke.M(i3);
            tfeVar.setBackground(d0);
            cke.j(tfeVar, d0, null, M, null);
            addView(tfeVar, nqh.c(-2.0f, -1));
            tfe tfeVar2 = new tfe(context);
            this.f = tfeVar2;
            tfeVar2.o(2131232112, ki6.M0(2131745047, null), false);
            addView(tfeVar2, nqh.c(-2.0f, -1));
            tfeVar.setOnClickListener(new sf3(this, eVar, (byte) 0));
            pa9Var.h = true;
            tfeVar2.setOnClickListener(new o81(eVar, (byte) 29));
            if (!aje.j1()) {
                pa9Var.I(pa9Var.e[0] - 1);
                tfeVar.p(ki6.M0(2131745023, null), pa9Var, true);
                tfeVar.y += 2;
            } else {
                tfeVar.p(ki6.M0(2131745022, null), pa9Var, true);
                tfeVar.y += 2;
            }
        }
        if (!sy6.e0(eVar.getCurrentAccount()).E0.isEmpty()) {
            ArrayList arrayList = new ArrayList(sy6.e0(eVar.getCurrentAccount()).E0);
            if (i == 0) {
                x24 x24Var = new x24(eVar.getCurrentAccount());
                x24Var.e = "🎨";
                x24Var.c = hke.d("🎨");
                x24Var.d = lzh.a(x24Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && aje.Q0(string) != null) {
                    if (i4 == -1) {
                        i4 = aje.Q0(string).j0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    zie Q0 = aje.Q0(string);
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
                if (string2 != null && aje.Q0(string2) != null) {
                    if (i6 == -1) {
                        i6 = aje.Q0(str).j0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    zie Q02 = aje.Q0(string2);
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
                w24 w24Var = new w24();
                w24Var.a = aje.Q0(str);
                w24Var.e = i5;
                x24Var.f.add(w24Var);
                x24Var.f.add(null);
                w24 w24Var2 = new w24();
                w24Var2.a = aje.Q0(str2);
                w24Var2.e = i6;
                x24Var.f.add(w24Var2);
                x24Var.f.add(null);
                x24Var.n(eVar.getCurrentAccount());
                gg2 gg2Var = new gg2(x24Var);
                gg2Var.c = aje.j1() ? 0 : 2;
                arrayList.add(gg2Var);
            }
            fg2Var.d = arrayList;
            fg2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (tb6Var = this.b) != null) {
            tb6Var.g1(i7, nm.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = aje.I;
        this.x = aje.j1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (aje.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (aje.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (aje.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (aje.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (aje.j1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!aje.j1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (aje.j1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        fg2 fg2Var = this.c;
        if (fg2Var.d != null) {
            int i = 0;
            while (true) {
                int size = fg2Var.d.size();
                arrayList = fg2Var.d;
                if (i >= size) {
                    break;
                }
                ((gg2) arrayList.get(i)).c = this.r;
                i++;
            }
            fg2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = nm.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        qje qjeVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            tb6 tb6Var = this.b;
            if (tb6Var instanceof nd5) {
                ((nd5) tb6Var).x1(i);
            } else {
                qjeVar.setHasFixedSize(false);
                getContext();
                nd5 nd5Var = new nd5(i);
                nd5Var.O = new tf3((byte) 0);
                this.b = nd5Var;
                qjeVar.setLayoutManager(nd5Var);
            }
        } else if (this.b == null) {
            getContext();
            tb6 tb6Var2 = new tb6(0, false);
            this.b = tb6Var2;
            qjeVar.setLayoutManager(tb6Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        fg2 fg2Var = this.c;
        if (fg2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= fg2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((w24) ((gg2) fg2Var.d.get(i)).a.f.get(this.r)).b;
            zie j = ((gg2) fg2Var.d.get(i)).a.j(this.r);
            if (tL_theme != null) {
                if (aje.I.a.equals(aje.p0(tL_theme.settings.get(((w24) ((gg2) fg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = aje.I.g0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    yie yieVar = (yie) longSparseArray.get(tL_theme.id);
                    if (yieVar != null && yieVar.a == aje.I.c0) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (j != null) {
                    if (aje.I.a.equals(j.k())) {
                        if (((w24) ((gg2) fg2Var.d.get(i)).a.f.get(this.r)).e == aje.I.c0) {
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
            this.h = fg2Var.d.size() - 1;
        }
        for (int i2 = 0; i2 < fg2Var.d.size(); i2++) {
            gg2 gg2Var = (gg2) fg2Var.d.get(i2);
            if (i2 == this.h) {
                z = true;
            } else {
                z = false;
            }
            gg2Var.d = z;
        }
        fg2Var.E(this.h);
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
        zie zieVar;
        pa9 pa9Var;
        int i;
        int i2;
        if (this.c != null && (zieVar = this.w) != null && (zieVar != aje.I || this.x != aje.j1())) {
            a();
            if (this.e != null && (pa9Var = this.d) != null) {
                if (!pa9Var.m0) {
                    pa9 pa9Var2 = this.d;
                    if (aje.j1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    pa9Var2.I(i2);
                }
                tfe tfeVar = this.e;
                if (aje.j1()) {
                    i = 2131745022;
                } else {
                    i = 2131745023;
                }
                tfeVar.p(ki6.M0(i, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            pa9 pa9Var3 = this.d;
            if (pa9Var3 != null) {
                pa9Var3.setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.k6, false), PorterDuff.Mode.SRC_IN));
            }
            tfe tfeVar2 = this.e;
            if (tfeVar2 != null) {
                aje.G1(tfeVar2.getBackground(), aje.v0(null, aje.c6, false), true);
                this.e.g(-1, aje.k6);
            }
            if (this.f != null) {
                int v0 = aje.v0(null, aje.X5, false);
                int v02 = aje.v0(null, aje.c6, false);
                wu9 wu9Var = this.y;
                if (vs8.B(wu9Var) && this.f.getBackground() == wu9Var && wu9Var.getNumberOfLayers() > 0 && (wu9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) wu9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.H) {
                        this.H = v02;
                        wu9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    tfe tfeVar3 = this.f;
                    wu9 e0 = aje.e0(v0, v02);
                    this.y = e0;
                    tfeVar3.setBackground(e0);
                    this.H = v02;
                }
                tfe tfeVar4 = this.f;
                int i3 = aje.k6;
                tfeVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
