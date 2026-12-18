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
public final class th3 extends LinearLayout implements c6c {
    public int H;
    public final a7c a;
    public ug6 b;
    public final wh2 c;
    public final bi9 d;
    public final b3c e;
    public final b3c f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public i6c w;
    public boolean x;
    public w2a y;

    public th3(Context context, e eVar, int i) {
        super(context);
        int i2;
        ug6 ug6Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, zdf.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        wh2 wh2Var = new wh2(currentAccount, 0L, null, i2);
        this.c = wh2Var;
        a7c a7cVar = new a7c(getContext(), null, (byte) 5);
        this.a = a7cVar;
        a7cVar.setAdapter(wh2Var);
        a7cVar.setSelectorDrawableColor(0);
        a7cVar.setClipChildren(false);
        a7cVar.setClipToPadding(false);
        a7cVar.setHasFixedSize(true);
        a7cVar.setItemAnimator(null);
        a7cVar.setNestedScrollingEnabled(false);
        b();
        a7cVar.setFocusable(false);
        a7cVar.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        a7cVar.setOnItemClickListener(new k0(this, eVar, (byte) 11));
        js4 js4Var = new js4(getContext(), null);
        js4Var.setViewType(14);
        js4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(js4Var, zdf.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(a7cVar, zdf.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(js4Var, zdf.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(a7cVar, zdf.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        a7cVar.setEmptyView(js4Var);
        a7cVar.a2 = true;
        a7cVar.b2 = false;
        if (i == 0) {
            bi9 bi9Var = new bi9(2131624251, cm.M(28.0f), cm.M(28.0f), true, null);
            this.d = bi9Var;
            bi9Var.h = true;
            bi9Var.d0 = true;
            bi9Var.j();
            b3c b3cVar = new b3c(context);
            this.e = b3cVar;
            int i3 = j6c.c6;
            w2a c0 = j6c.c0(j6c.v0(null, i3, false), 2, -1);
            i7c M = m7c.M(i3);
            b3cVar.setBackground(c0);
            m7c.j(b3cVar, c0, null, M, null);
            addView(b3cVar, zdf.c(-2.0f, -1));
            b3c b3cVar2 = new b3c(context);
            this.f = b3cVar2;
            b3cVar2.o(2131232111, on6.M0(2131745089, null), false);
            addView(b3cVar2, zdf.c(-2.0f, -1));
            b3cVar.setOnClickListener(new rh3(this, eVar, (byte) 0));
            bi9Var.h = true;
            b3cVar2.setOnClickListener(new o91(eVar, (byte) 28));
            if (!j6c.i1()) {
                bi9Var.I(bi9Var.e[0] - 1);
                b3cVar.p(on6.M0(2131745065, null), bi9Var, true);
                b3cVar.y += 2;
            } else {
                b3cVar.p(on6.M0(2131745064, null), bi9Var, true);
                b3cVar.y += 2;
            }
        }
        if (!l47.d0(eVar.getCurrentAccount()).E0.isEmpty()) {
            ArrayList arrayList = new ArrayList(l47.d0(eVar.getCurrentAccount()).E0);
            if (i == 0) {
                a54 a54Var = new a54(eVar.getCurrentAccount());
                a54Var.e = "🎨";
                a54Var.c = r7c.d("🎨");
                a54Var.d = TLRPC.ChatTheme.ofEmoticon(a54Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && j6c.O0(string) != null) {
                    if (i4 == -1) {
                        i4 = j6c.O0(string).j0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    i6c O0 = j6c.O0(string);
                    if (O0 == null) {
                        i4 = 99;
                        string = "Blue";
                    } else {
                        i4 = O0.c0;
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
                if (string2 != null && j6c.O0(string2) != null) {
                    if (i6 == -1) {
                        i6 = j6c.O0(str).j0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    i6c O02 = j6c.O0(string2);
                    if (O02 == null) {
                        i6 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i6 = O02.c0;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                }
                if (i6 == -1) {
                    i6 = 0;
                } else {
                    str2 = string2;
                }
                z44 z44Var = new z44();
                z44Var.a = j6c.O0(str);
                z44Var.e = i5;
                a54Var.f.add(z44Var);
                a54Var.f.add(null);
                z44 z44Var2 = new z44();
                z44Var2.a = j6c.O0(str2);
                z44Var2.e = i6;
                a54Var.f.add(z44Var2);
                a54Var.f.add(null);
                a54Var.m(eVar.getCurrentAccount());
                xh2 xh2Var = new xh2(a54Var);
                xh2Var.c = j6c.i1() ? 0 : 2;
                arrayList.add(xh2Var);
            }
            wh2Var.d = arrayList;
            wh2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (ug6Var = this.b) != null) {
            ug6Var.g1(i7, cm.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = j6c.I;
        this.x = j6c.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (j6c.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (j6c.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (j6c.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (j6c.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (j6c.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!j6c.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (j6c.i1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        wh2 wh2Var = this.c;
        if (wh2Var.d != null) {
            int i = 0;
            while (true) {
                int size = wh2Var.d.size();
                arrayList = wh2Var.d;
                if (i >= size) {
                    break;
                }
                ((xh2) arrayList.get(i)).c = this.r;
                i++;
            }
            wh2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = cm.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        a7c a7cVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            ug6 ug6Var = this.b;
            if (ug6Var instanceof tg5) {
                ((tg5) ug6Var).x1(i);
            } else {
                a7cVar.setHasFixedSize(false);
                getContext();
                tg5 tg5Var = new tg5(i);
                tg5Var.O = new sh3((byte) 0);
                this.b = tg5Var;
                a7cVar.setLayoutManager(tg5Var);
            }
        } else if (this.b == null) {
            getContext();
            ug6 ug6Var2 = new ug6(0, false);
            this.b = ug6Var2;
            a7cVar.setLayoutManager(ug6Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        wh2 wh2Var = this.c;
        if (wh2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= wh2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((z44) ((xh2) wh2Var.d.get(i)).a.f.get(this.r)).b;
            i6c i2 = ((xh2) wh2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (j6c.I.a.equals(j6c.o0(tL_theme.settings.get(((z44) ((xh2) wh2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = j6c.I.g0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    h6c h6cVar = (h6c) longSparseArray.get(tL_theme.id);
                    if (h6cVar != null && h6cVar.a == j6c.I.c0) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (j6c.I.a.equals(i2.k())) {
                        if (((z44) ((xh2) wh2Var.d.get(i)).a.f.get(this.r)).e == j6c.I.c0) {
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
            this.h = wh2Var.d.size() - 1;
        }
        for (int i3 = 0; i3 < wh2Var.d.size(); i3++) {
            xh2 xh2Var = (xh2) wh2Var.d.get(i3);
            if (i3 == this.h) {
                z = true;
            } else {
                z = false;
            }
            xh2Var.d = z;
        }
        wh2Var.E(this.h);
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
        i6c i6cVar;
        bi9 bi9Var;
        int i;
        int i2;
        if (this.c != null && (i6cVar = this.w) != null && (i6cVar != j6c.I || this.x != j6c.i1())) {
            a();
            if (this.e != null && (bi9Var = this.d) != null) {
                if (!bi9Var.m0) {
                    bi9 bi9Var2 = this.d;
                    if (j6c.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    bi9Var2.I(i2);
                }
                b3c b3cVar = this.e;
                if (j6c.i1()) {
                    i = 2131745064;
                } else {
                    i = 2131745065;
                }
                b3cVar.p(on6.M0(i, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            bi9 bi9Var3 = this.d;
            if (bi9Var3 != null) {
                bi9Var3.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.k6, false), PorterDuff.Mode.SRC_IN));
            }
            b3c b3cVar2 = this.e;
            if (b3cVar2 != null) {
                j6c.F1(b3cVar2.getBackground(), j6c.v0(null, j6c.c6, false), true);
                this.e.g(-1, j6c.k6);
            }
            if (this.f != null) {
                int v0 = j6c.v0(null, j6c.X5, false);
                int v02 = j6c.v0(null, j6c.c6, false);
                w2a w2aVar = this.y;
                if (wz8.B(w2aVar) && this.f.getBackground() == w2aVar && w2aVar.getNumberOfLayers() > 0 && (w2aVar.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) w2aVar.getDrawable(0)).setColor(v0);
                    if (v02 != this.H) {
                        this.H = v02;
                        w2aVar.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    b3c b3cVar3 = this.f;
                    w2a d0 = j6c.d0(v0, v02);
                    this.y = d0;
                    b3cVar3.setBackground(d0);
                    this.H = v02;
                }
                b3c b3cVar4 = this.f;
                int i3 = j6c.k6;
                b3cVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
