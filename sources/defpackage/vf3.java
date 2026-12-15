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
public final class vf3 extends LinearLayout implements oxb {
    public int E;
    public final lyb a;
    public lb6 b;
    public final tg2 c;
    public final ab9 d;
    public final pub e;
    public final pub f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public uxb w;
    public boolean x;
    public tv9 y;

    public vf3(Context context, e eVar, int i) {
        super(context);
        int i2;
        lb6 lb6Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, x2f.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        tg2 tg2Var = new tg2(currentAccount, 0L, null, i2);
        this.c = tg2Var;
        lyb lybVar = new lyb(getContext(), null, (byte) 5);
        this.a = lybVar;
        lybVar.setAdapter(tg2Var);
        lybVar.setSelectorDrawableColor(0);
        lybVar.setClipChildren(false);
        lybVar.setClipToPadding(false);
        lybVar.setHasFixedSize(true);
        lybVar.setItemAnimator(null);
        lybVar.setNestedScrollingEnabled(false);
        b();
        lybVar.setFocusable(false);
        lybVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        lybVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        oo4 oo4Var = new oo4(getContext(), null);
        oo4Var.setViewType(14);
        oo4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(oo4Var, x2f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(lybVar, x2f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(oo4Var, x2f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(lybVar, x2f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        lybVar.setEmptyView(oo4Var);
        lybVar.X1 = true;
        lybVar.Y1 = false;
        if (i == 0) {
            ab9 ab9Var = new ab9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
            this.d = ab9Var;
            ab9Var.h = true;
            ab9Var.a0 = true;
            ab9Var.j();
            pub pubVar = new pub(context);
            this.e = pubVar;
            int i3 = vxb.c6;
            tv9 c0 = vxb.c0(vxb.v0(null, i3, false), 2, -1);
            tyb M = xyb.M(i3);
            pubVar.setBackground(c0);
            xyb.j(pubVar, c0, null, M, null);
            addView(pubVar, x2f.c(-2.0f, -1));
            pub pubVar2 = new pub(context);
            this.f = pubVar2;
            pubVar2.o(2131232107, fi6.M0(2131745125, null), false);
            addView(pubVar2, x2f.c(-2.0f, -1));
            pubVar.setOnClickListener(new tf3(this, eVar, (byte) 0));
            ab9Var.h = true;
            pubVar2.setOnClickListener(new x81(eVar, (byte) 28));
            if (!vxb.i1()) {
                ab9Var.I(ab9Var.e[0] - 1);
                pubVar.p(fi6.M0(2131745101, null), ab9Var, true);
                pubVar.y += 2;
            } else {
                pubVar.p(fi6.M0(2131745100, null), ab9Var, true);
                pubVar.y += 2;
            }
        }
        if (!my6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(my6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                c24 c24Var = new c24(eVar.getCurrentAccount());
                c24Var.e = "🎨";
                c24Var.c = czb.d("🎨");
                c24Var.d = TLRPC.ChatTheme.ofEmoticon(c24Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && vxb.O0(string) != null) {
                    if (i4 == -1) {
                        i4 = vxb.O0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    uxb O0 = vxb.O0(string);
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
                if (string2 != null && vxb.O0(string2) != null) {
                    if (i6 == -1) {
                        i6 = vxb.O0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    uxb O02 = vxb.O0(string2);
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
                b24 b24Var = new b24();
                b24Var.a = vxb.O0(str);
                b24Var.e = i5;
                c24Var.f.add(b24Var);
                c24Var.f.add(null);
                b24 b24Var2 = new b24();
                b24Var2.a = vxb.O0(str2);
                b24Var2.e = i6;
                c24Var.f.add(b24Var2);
                c24Var.f.add(null);
                c24Var.m(eVar.getCurrentAccount());
                ug2 ug2Var = new ug2(c24Var);
                ug2Var.c = vxb.i1() ? 0 : 2;
                arrayList.add(ug2Var);
            }
            tg2Var.d = arrayList;
            tg2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (lb6Var = this.b) != null) {
            lb6Var.g1(i7, bm.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = vxb.I;
        this.x = vxb.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (vxb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (vxb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (vxb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (vxb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (vxb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!vxb.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (vxb.i1()) {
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
        lyb lybVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            lb6 lb6Var = this.b;
            if (lb6Var instanceof yb5) {
                ((yb5) lb6Var).x1(i);
            } else {
                lybVar.setHasFixedSize(false);
                getContext();
                yb5 yb5Var = new yb5(i);
                yb5Var.O = new uf3((byte) 0);
                this.b = yb5Var;
                lybVar.setLayoutManager(yb5Var);
            }
        } else if (this.b == null) {
            getContext();
            lb6 lb6Var2 = new lb6(0, false);
            this.b = lb6Var2;
            lybVar.setLayoutManager(lb6Var2);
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
            TLRPC.TL_theme tL_theme = ((b24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).b;
            uxb i2 = ((ug2) tg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (vxb.I.a.equals(vxb.o0(tL_theme.settings.get(((b24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = vxb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    txb txbVar = (txb) longSparseArray.get(tL_theme.id);
                    if (txbVar != null && txbVar.a == vxb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (vxb.I.a.equals(i2.k())) {
                        if (((b24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).e == vxb.I.Z) {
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
        uxb uxbVar;
        ab9 ab9Var;
        int i;
        int i2;
        if (this.c != null && (uxbVar = this.w) != null && (uxbVar != vxb.I || this.x != vxb.i1())) {
            a();
            if (this.e != null && (ab9Var = this.d) != null) {
                if (!ab9Var.l0) {
                    ab9 ab9Var2 = this.d;
                    if (vxb.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    ab9Var2.I(i2);
                }
                pub pubVar = this.e;
                if (vxb.i1()) {
                    i = 2131745100;
                } else {
                    i = 2131745101;
                }
                pubVar.p(fi6.M0(i, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            ab9 ab9Var3 = this.d;
            if (ab9Var3 != null) {
                ab9Var3.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.k6, false), PorterDuff.Mode.SRC_IN));
            }
            pub pubVar2 = this.e;
            if (pubVar2 != null) {
                vxb.F1(pubVar2.getBackground(), vxb.v0(null, vxb.c6, false), true);
                this.e.g(-1, vxb.k6);
            }
            if (this.f != null) {
                int v0 = vxb.v0(null, vxb.X5, false);
                int v02 = vxb.v0(null, vxb.c6, false);
                tv9 tv9Var = this.y;
                if (zs8.B(tv9Var) && this.f.getBackground() == tv9Var && tv9Var.getNumberOfLayers() > 0 && (tv9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) tv9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.E) {
                        this.E = v02;
                        tv9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    pub pubVar3 = this.f;
                    tv9 d0 = vxb.d0(v0, v02);
                    this.y = d0;
                    pubVar3.setBackground(d0);
                    this.E = v02;
                }
                pub pubVar4 = this.f;
                int i3 = vxb.k6;
                pubVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
