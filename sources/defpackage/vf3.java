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
public final class vf3 extends LinearLayout implements zxb {
    public int E;
    public final wyb a;
    public qb6 b;
    public final tg2 c;
    public final gb9 d;
    public final avb e;
    public final avb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public fyb w;
    public boolean x;
    public zv9 y;

    public vf3(Context context, e eVar, int i) {
        super(context);
        int i2;
        qb6 qb6Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, l3f.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        tg2 tg2Var = new tg2(currentAccount, 0L, null, i2);
        this.c = tg2Var;
        wyb wybVar = new wyb(getContext(), null, (byte) 5);
        this.a = wybVar;
        wybVar.setAdapter(tg2Var);
        wybVar.setSelectorDrawableColor(0);
        wybVar.setClipChildren(false);
        wybVar.setClipToPadding(false);
        wybVar.setHasFixedSize(true);
        wybVar.setItemAnimator(null);
        wybVar.setNestedScrollingEnabled(false);
        b();
        wybVar.setFocusable(false);
        wybVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        wybVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        ro4 ro4Var = new ro4(getContext(), null);
        ro4Var.setViewType(14);
        ro4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(ro4Var, l3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(wybVar, l3f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(ro4Var, l3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(wybVar, l3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        wybVar.setEmptyView(ro4Var);
        wybVar.X1 = true;
        wybVar.Y1 = false;
        if (i == 0) {
            gb9 gb9Var = new gb9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
            this.d = gb9Var;
            gb9Var.h = true;
            gb9Var.a0 = true;
            gb9Var.j();
            avb avbVar = new avb(context);
            this.e = avbVar;
            int i3 = gyb.c6;
            zv9 c0 = gyb.c0(gyb.v0(null, i3, false), 2, -1);
            ezb M = izb.M(i3);
            avbVar.setBackground(c0);
            izb.j(avbVar, c0, null, M, null);
            addView(avbVar, l3f.c(-2.0f, -1));
            avb avbVar2 = new avb(context);
            this.f = avbVar2;
            avbVar2.o(2131232107, ki6.M0(2131745125, null), false);
            addView(avbVar2, l3f.c(-2.0f, -1));
            avbVar.setOnClickListener(new tf3(this, eVar, (byte) 0));
            gb9Var.h = true;
            avbVar2.setOnClickListener(new x81(eVar, (byte) 28));
            if (!gyb.i1()) {
                gb9Var.I(gb9Var.e[0] - 1);
                avbVar.p(ki6.M0(2131745101, null), gb9Var, true);
                avbVar.y += 2;
            } else {
                avbVar.p(ki6.M0(2131745100, null), gb9Var, true);
                avbVar.y += 2;
            }
        }
        if (!sy6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(sy6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                f24 f24Var = new f24(eVar.getCurrentAccount());
                f24Var.e = "🎨";
                f24Var.c = nzb.d("🎨");
                f24Var.d = TLRPC.ChatTheme.ofEmoticon(f24Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && gyb.O0(string) != null) {
                    if (i4 == -1) {
                        i4 = gyb.O0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    fyb O0 = gyb.O0(string);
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
                if (string2 != null && gyb.O0(string2) != null) {
                    if (i6 == -1) {
                        i6 = gyb.O0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    fyb O02 = gyb.O0(string2);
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
                e24 e24Var = new e24();
                e24Var.a = gyb.O0(str);
                e24Var.e = i5;
                f24Var.f.add(e24Var);
                f24Var.f.add(null);
                e24 e24Var2 = new e24();
                e24Var2.a = gyb.O0(str2);
                e24Var2.e = i6;
                f24Var.f.add(e24Var2);
                f24Var.f.add(null);
                f24Var.m(eVar.getCurrentAccount());
                ug2 ug2Var = new ug2(f24Var);
                ug2Var.c = gyb.i1() ? 0 : 2;
                arrayList.add(ug2Var);
            }
            tg2Var.d = arrayList;
            tg2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (qb6Var = this.b) != null) {
            qb6Var.g1(i7, bm.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = gyb.I;
        this.x = gyb.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (gyb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (gyb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (gyb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (gyb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (gyb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!gyb.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (gyb.i1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        tg2 tg2Var = this.c;
        if (tg2Var.d != null) {
            int i = 0;
            while (true) {
                int size = tg2Var.d.size();
                arrayList = tg2Var.d;
                if (i >= size) {
                    break;
                }
                ((ug2) arrayList.get(i)).c = this.r;
                i++;
            }
            tg2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = bm.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        wyb wybVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            qb6 qb6Var = this.b;
            if (qb6Var instanceof dc5) {
                ((dc5) qb6Var).x1(i);
            } else {
                wybVar.setHasFixedSize(false);
                getContext();
                dc5 dc5Var = new dc5(i);
                dc5Var.O = new uf3((byte) 0);
                this.b = dc5Var;
                wybVar.setLayoutManager(dc5Var);
            }
        } else if (this.b == null) {
            getContext();
            qb6 qb6Var2 = new qb6(0, false);
            this.b = qb6Var2;
            wybVar.setLayoutManager(qb6Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        tg2 tg2Var = this.c;
        if (tg2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= tg2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((e24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).b;
            fyb i2 = ((ug2) tg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (gyb.I.a.equals(gyb.o0(tL_theme.settings.get(((e24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = gyb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    eyb eybVar = (eyb) longSparseArray.get(tL_theme.id);
                    if (eybVar != null && eybVar.a == gyb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (gyb.I.a.equals(i2.k())) {
                        if (((e24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).e == gyb.I.Z) {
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
            this.h = tg2Var.d.size() - 1;
        }
        for (int i3 = 0; i3 < tg2Var.d.size(); i3++) {
            ug2 ug2Var = (ug2) tg2Var.d.get(i3);
            if (i3 == this.h) {
                z = true;
            } else {
                z = false;
            }
            ug2Var.d = z;
        }
        tg2Var.E(this.h);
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
        fyb fybVar;
        gb9 gb9Var;
        int i;
        int i2;
        if (this.c != null && (fybVar = this.w) != null && (fybVar != gyb.I || this.x != gyb.i1())) {
            a();
            if (this.e != null && (gb9Var = this.d) != null) {
                if (!gb9Var.l0) {
                    gb9 gb9Var2 = this.d;
                    if (gyb.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    gb9Var2.I(i2);
                }
                avb avbVar = this.e;
                if (gyb.i1()) {
                    i = 2131745100;
                } else {
                    i = 2131745101;
                }
                avbVar.p(ki6.M0(i, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            gb9 gb9Var3 = this.d;
            if (gb9Var3 != null) {
                gb9Var3.setColorFilter(new PorterDuffColorFilter(gyb.v0(null, gyb.k6, false), PorterDuff.Mode.SRC_IN));
            }
            avb avbVar2 = this.e;
            if (avbVar2 != null) {
                gyb.F1(avbVar2.getBackground(), gyb.v0(null, gyb.c6, false), true);
                this.e.g(-1, gyb.k6);
            }
            if (this.f != null) {
                int v0 = gyb.v0(null, gyb.X5, false);
                int v02 = gyb.v0(null, gyb.c6, false);
                zv9 zv9Var = this.y;
                if (ft8.B(zv9Var) && this.f.getBackground() == zv9Var && zv9Var.getNumberOfLayers() > 0 && (zv9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) zv9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.E) {
                        this.E = v02;
                        zv9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    avb avbVar3 = this.f;
                    zv9 d0 = gyb.d0(v0, v02);
                    this.y = d0;
                    avbVar3.setBackground(d0);
                    this.E = v02;
                }
                avb avbVar4 = this.f;
                int i3 = gyb.k6;
                avbVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
