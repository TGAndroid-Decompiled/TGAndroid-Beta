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
public final class vf3 extends LinearLayout implements xxb {
    public int E;
    public final uyb a;
    public ob6 b;
    public final tg2 c;
    public final eb9 d;
    public final yub e;
    public final yub f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public dyb w;
    public boolean x;
    public xv9 y;

    public vf3(Context context, e eVar, int i) {
        super(context);
        int i2;
        ob6 ob6Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, j3f.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        tg2 tg2Var = new tg2(currentAccount, 0L, null, i2);
        this.c = tg2Var;
        uyb uybVar = new uyb(getContext(), null, (byte) 5);
        this.a = uybVar;
        uybVar.setAdapter(tg2Var);
        uybVar.setSelectorDrawableColor(0);
        uybVar.setClipChildren(false);
        uybVar.setClipToPadding(false);
        uybVar.setHasFixedSize(true);
        uybVar.setItemAnimator(null);
        uybVar.setNestedScrollingEnabled(false);
        b();
        uybVar.setFocusable(false);
        uybVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        uybVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        ro4 ro4Var = new ro4(getContext(), null);
        ro4Var.setViewType(14);
        ro4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(ro4Var, j3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(uybVar, j3f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(ro4Var, j3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(uybVar, j3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        uybVar.setEmptyView(ro4Var);
        uybVar.X1 = true;
        uybVar.Y1 = false;
        if (i == 0) {
            eb9 eb9Var = new eb9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
            this.d = eb9Var;
            eb9Var.h = true;
            eb9Var.a0 = true;
            eb9Var.j();
            yub yubVar = new yub(context);
            this.e = yubVar;
            int i3 = eyb.c6;
            xv9 c0 = eyb.c0(eyb.v0(null, i3, false), 2, -1);
            czb M = gzb.M(i3);
            yubVar.setBackground(c0);
            gzb.j(yubVar, c0, null, M, null);
            addView(yubVar, j3f.c(-2.0f, -1));
            yub yubVar2 = new yub(context);
            this.f = yubVar2;
            yubVar2.o(2131232107, ii6.M0(2131745125, null), false);
            addView(yubVar2, j3f.c(-2.0f, -1));
            yubVar.setOnClickListener(new tf3(this, eVar, (byte) 0));
            eb9Var.h = true;
            yubVar2.setOnClickListener(new x81(eVar, (byte) 28));
            if (!eyb.i1()) {
                eb9Var.I(eb9Var.e[0] - 1);
                yubVar.p(ii6.M0(2131745101, null), eb9Var, true);
                yubVar.y += 2;
            } else {
                yubVar.p(ii6.M0(2131745100, null), eb9Var, true);
                yubVar.y += 2;
            }
        }
        if (!qy6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(qy6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                f24 f24Var = new f24(eVar.getCurrentAccount());
                f24Var.e = "🎨";
                f24Var.c = lzb.d("🎨");
                f24Var.d = TLRPC.ChatTheme.ofEmoticon(f24Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && eyb.O0(string) != null) {
                    if (i4 == -1) {
                        i4 = eyb.O0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    dyb O0 = eyb.O0(string);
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
                if (string2 != null && eyb.O0(string2) != null) {
                    if (i6 == -1) {
                        i6 = eyb.O0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    dyb O02 = eyb.O0(string2);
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
                e24Var.a = eyb.O0(str);
                e24Var.e = i5;
                f24Var.f.add(e24Var);
                f24Var.f.add(null);
                e24 e24Var2 = new e24();
                e24Var2.a = eyb.O0(str2);
                e24Var2.e = i6;
                f24Var.f.add(e24Var2);
                f24Var.f.add(null);
                f24Var.m(eVar.getCurrentAccount());
                ug2 ug2Var = new ug2(f24Var);
                ug2Var.c = eyb.i1() ? 0 : 2;
                arrayList.add(ug2Var);
            }
            tg2Var.d = arrayList;
            tg2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (ob6Var = this.b) != null) {
            ob6Var.g1(i7, bm.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = eyb.I;
        this.x = eyb.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (eyb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (eyb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (eyb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (eyb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (eyb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!eyb.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (eyb.i1()) {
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
        uyb uybVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            ob6 ob6Var = this.b;
            if (ob6Var instanceof bc5) {
                ((bc5) ob6Var).x1(i);
            } else {
                uybVar.setHasFixedSize(false);
                getContext();
                bc5 bc5Var = new bc5(i);
                bc5Var.O = new uf3((byte) 0);
                this.b = bc5Var;
                uybVar.setLayoutManager(bc5Var);
            }
        } else if (this.b == null) {
            getContext();
            ob6 ob6Var2 = new ob6(0, false);
            this.b = ob6Var2;
            uybVar.setLayoutManager(ob6Var2);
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
            dyb i2 = ((ug2) tg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (eyb.I.a.equals(eyb.o0(tL_theme.settings.get(((e24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = eyb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    cyb cybVar = (cyb) longSparseArray.get(tL_theme.id);
                    if (cybVar != null && cybVar.a == eyb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (eyb.I.a.equals(i2.k())) {
                        if (((e24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).e == eyb.I.Z) {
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
        dyb dybVar;
        eb9 eb9Var;
        int i;
        int i2;
        if (this.c != null && (dybVar = this.w) != null && (dybVar != eyb.I || this.x != eyb.i1())) {
            a();
            if (this.e != null && (eb9Var = this.d) != null) {
                if (!eb9Var.l0) {
                    eb9 eb9Var2 = this.d;
                    if (eyb.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    eb9Var2.I(i2);
                }
                yub yubVar = this.e;
                if (eyb.i1()) {
                    i = 2131745100;
                } else {
                    i = 2131745101;
                }
                yubVar.p(ii6.M0(i, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            eb9 eb9Var3 = this.d;
            if (eb9Var3 != null) {
                eb9Var3.setColorFilter(new PorterDuffColorFilter(eyb.v0(null, eyb.k6, false), PorterDuff.Mode.SRC_IN));
            }
            yub yubVar2 = this.e;
            if (yubVar2 != null) {
                eyb.F1(yubVar2.getBackground(), eyb.v0(null, eyb.c6, false), true);
                this.e.g(-1, eyb.k6);
            }
            if (this.f != null) {
                int v0 = eyb.v0(null, eyb.X5, false);
                int v02 = eyb.v0(null, eyb.c6, false);
                xv9 xv9Var = this.y;
                if (dt8.B(xv9Var) && this.f.getBackground() == xv9Var && xv9Var.getNumberOfLayers() > 0 && (xv9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) xv9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.E) {
                        this.E = v02;
                        xv9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    yub yubVar3 = this.f;
                    xv9 d0 = eyb.d0(v0, v02);
                    this.y = d0;
                    yubVar3.setBackground(d0);
                    this.E = v02;
                }
                yub yubVar4 = this.f;
                int i3 = eyb.k6;
                yubVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
