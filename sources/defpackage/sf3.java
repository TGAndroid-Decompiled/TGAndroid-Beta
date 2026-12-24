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
public final class sf3 extends LinearLayout implements h0c {
    public int E;
    public final f1c a;
    public cc6 b;
    public final tg2 c;
    public final cd9 d;
    public final gxb e;
    public final gxb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public o0c w;
    public boolean x;
    public tx9 y;

    public sf3(Context context, e eVar, int i) {
        super(context);
        int i2;
        cc6 cc6Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, n6f.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        tg2 tg2Var = new tg2(currentAccount, 0L, null, i2);
        this.c = tg2Var;
        f1c f1cVar = new f1c(getContext(), null, (byte) 5);
        this.a = f1cVar;
        f1cVar.setAdapter(tg2Var);
        f1cVar.setSelectorDrawableColor(0);
        f1cVar.setClipChildren(false);
        f1cVar.setClipToPadding(false);
        f1cVar.setHasFixedSize(true);
        f1cVar.setItemAnimator(null);
        f1cVar.setNestedScrollingEnabled(false);
        b();
        f1cVar.setFocusable(false);
        f1cVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        f1cVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        po4 po4Var = new po4(getContext(), null);
        po4Var.setViewType(14);
        po4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(po4Var, n6f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(f1cVar, n6f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(po4Var, n6f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(f1cVar, n6f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        f1cVar.setEmptyView(po4Var);
        f1cVar.X1 = true;
        f1cVar.Y1 = false;
        if (i == 0) {
            cd9 cd9Var = new cd9(2131624239, bm.M(28.0f), bm.M(28.0f), true, null);
            this.d = cd9Var;
            cd9Var.h = true;
            cd9Var.a0 = true;
            cd9Var.j();
            gxb gxbVar = new gxb(context);
            this.e = gxbVar;
            int i3 = p0c.c6;
            tx9 d0 = p0c.d0(p0c.v0(null, i3, false), 2, -1);
            n1c M = r1c.M(i3);
            gxbVar.setBackground(d0);
            r1c.j(gxbVar, d0, null, M, null);
            addView(gxbVar, n6f.c(-2.0f, -1));
            gxb gxbVar2 = new gxb(context);
            this.f = gxbVar2;
            gxbVar2.o(2131232111, wi6.M0(2131745075, null), false);
            addView(gxbVar2, n6f.c(-2.0f, -1));
            gxbVar.setOnClickListener(new qf3(this, eVar, (byte) 0));
            cd9Var.h = true;
            gxbVar2.setOnClickListener(new u81(eVar, (byte) 28));
            if (!p0c.i1()) {
                cd9Var.I(cd9Var.e[0] - 1);
                gxbVar.p(wi6.M0(2131745051, null), cd9Var, true);
                gxbVar.y += 2;
            } else {
                gxbVar.p(wi6.M0(2131745050, null), cd9Var, true);
                gxbVar.y += 2;
            }
        }
        if (!uz6.e0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(uz6.e0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                e24 e24Var = new e24(eVar.getCurrentAccount());
                e24Var.e = "🎨";
                e24Var.c = w1c.d("🎨");
                e24Var.d = TLRPC.ChatTheme.ofEmoticon(e24Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && p0c.P0(string) != null) {
                    if (i4 == -1) {
                        i4 = p0c.P0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    o0c P0 = p0c.P0(string);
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
                if (string2 != null && p0c.P0(string2) != null) {
                    if (i6 == -1) {
                        i6 = p0c.P0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    o0c P02 = p0c.P0(string2);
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
                d24 d24Var = new d24();
                d24Var.a = p0c.P0(str);
                d24Var.e = i5;
                e24Var.f.add(d24Var);
                e24Var.f.add(null);
                d24 d24Var2 = new d24();
                d24Var2.a = p0c.P0(str2);
                d24Var2.e = i6;
                e24Var.f.add(d24Var2);
                e24Var.f.add(null);
                e24Var.m(eVar.getCurrentAccount());
                ug2 ug2Var = new ug2(e24Var);
                ug2Var.c = p0c.i1() ? 0 : 2;
                arrayList.add(ug2Var);
            }
            tg2Var.d = arrayList;
            tg2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (cc6Var = this.b) != null) {
            cc6Var.g1(i7, bm.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = p0c.I;
        this.x = p0c.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (p0c.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (p0c.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (p0c.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (p0c.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (p0c.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!p0c.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (p0c.i1()) {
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
        f1c f1cVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            cc6 cc6Var = this.b;
            if (cc6Var instanceof jc5) {
                ((jc5) cc6Var).x1(i);
            } else {
                f1cVar.setHasFixedSize(false);
                getContext();
                jc5 jc5Var = new jc5(i);
                jc5Var.O = new rf3((byte) 0);
                this.b = jc5Var;
                f1cVar.setLayoutManager(jc5Var);
            }
        } else if (this.b == null) {
            getContext();
            cc6 cc6Var2 = new cc6(0, false);
            this.b = cc6Var2;
            f1cVar.setLayoutManager(cc6Var2);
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
            TLRPC.TL_theme tL_theme = ((d24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).b;
            o0c i2 = ((ug2) tg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (p0c.I.a.equals(p0c.p0(tL_theme.settings.get(((d24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = p0c.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    n0c n0cVar = (n0c) longSparseArray.get(tL_theme.id);
                    if (n0cVar != null && n0cVar.a == p0c.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (p0c.I.a.equals(i2.k())) {
                        if (((d24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).e == p0c.I.Z) {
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
        o0c o0cVar;
        cd9 cd9Var;
        int i;
        int i2;
        if (this.c != null && (o0cVar = this.w) != null && (o0cVar != p0c.I || this.x != p0c.i1())) {
            a();
            if (this.e != null && (cd9Var = this.d) != null) {
                if (!cd9Var.j0) {
                    cd9 cd9Var2 = this.d;
                    if (p0c.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    cd9Var2.I(i2);
                }
                gxb gxbVar = this.e;
                if (p0c.i1()) {
                    i = 2131745050;
                } else {
                    i = 2131745051;
                }
                gxbVar.p(wi6.M0(i, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            cd9 cd9Var3 = this.d;
            if (cd9Var3 != null) {
                cd9Var3.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.k6, false), PorterDuff.Mode.SRC_IN));
            }
            gxb gxbVar2 = this.e;
            if (gxbVar2 != null) {
                p0c.F1(gxbVar2.getBackground(), p0c.v0(null, p0c.c6, false), true);
                this.e.g(-1, p0c.k6);
            }
            if (this.f != null) {
                int v0 = p0c.v0(null, p0c.X5, false);
                int v02 = p0c.v0(null, p0c.c6, false);
                tx9 tx9Var = this.y;
                if (vu8.B(tx9Var) && this.f.getBackground() == tx9Var && tx9Var.getNumberOfLayers() > 0 && (tx9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) tx9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.E) {
                        this.E = v02;
                        tx9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    gxb gxbVar3 = this.f;
                    tx9 e0 = p0c.e0(v0, v02);
                    this.y = e0;
                    gxbVar3.setBackground(e0);
                    this.E = v02;
                }
                gxb gxbVar4 = this.f;
                int i3 = p0c.k6;
                gxbVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
