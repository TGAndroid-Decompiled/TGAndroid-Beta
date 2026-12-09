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
public final class kf3 extends LinearLayout implements fwb {
    public int E;
    public final dxb a;
    public ra6 b;
    public final lg2 c;
    public final ia9 d;
    public final gtb e;
    public final gtb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public mwb w;
    public boolean x;
    public pg0 y;

    public kf3(Context context, e eVar, int i) {
        super(context);
        int i2;
        ra6 ra6Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, k1f.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        lg2 lg2Var = new lg2(currentAccount, 0L, null, i2);
        this.c = lg2Var;
        dxb dxbVar = new dxb(getContext(), null, (byte) 5);
        this.a = dxbVar;
        dxbVar.setAdapter(lg2Var);
        dxbVar.setSelectorDrawableColor(0);
        dxbVar.setClipChildren(false);
        dxbVar.setClipToPadding(false);
        dxbVar.setHasFixedSize(true);
        dxbVar.setItemAnimator(null);
        dxbVar.setNestedScrollingEnabled(false);
        b();
        dxbVar.setFocusable(false);
        dxbVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        dxbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        bo4 bo4Var = new bo4(getContext(), null);
        bo4Var.setViewType(14);
        bo4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(bo4Var, k1f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(dxbVar, k1f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(bo4Var, k1f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(dxbVar, k1f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        dxbVar.setEmptyView(bo4Var);
        dxbVar.X1 = true;
        dxbVar.Y1 = false;
        if (i == 0) {
            ia9 ia9Var = new ia9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
            this.d = ia9Var;
            ia9Var.h = true;
            ia9Var.a0 = true;
            ia9Var.j();
            gtb gtbVar = new gtb(context);
            this.e = gtbVar;
            int i3 = nwb.i6;
            pg0 f0 = nwb.f0(nwb.x0(null, i3, false), 2, -1);
            hxb M = lxb.M(i3);
            gtbVar.setBackground(f0);
            lxb.j(gtbVar, f0, null, M, null);
            addView(gtbVar, k1f.c(-2.0f, -1));
            gtb gtbVar2 = new gtb(context);
            this.f = gtbVar2;
            gtbVar2.o(2131232107, kh6.M0(2131745155, null), false);
            addView(gtbVar2, k1f.c(-2.0f, -1));
            gtbVar.setOnClickListener(new if3(this, eVar, (byte) 0));
            ia9Var.h = true;
            gtbVar2.setOnClickListener(new u81(eVar, (byte) 28));
            if (!nwb.k1()) {
                ia9Var.I(ia9Var.e[0] - 1);
                gtbVar.p(kh6.M0(2131745131, null), ia9Var, true);
                gtbVar.x += 2;
            } else {
                gtbVar.p(kh6.M0(2131745130, null), ia9Var, true);
                gtbVar.x += 2;
            }
        }
        if (!dy6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(dy6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                r14 r14Var = new r14(eVar.getCurrentAccount());
                r14Var.e = "🎨";
                r14Var.c = qxb.d("🎨");
                r14Var.d = TLRPC.ChatTheme.ofEmoticon(r14Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && nwb.P0(string) != null) {
                    if (i4 == -1) {
                        i4 = nwb.P0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    mwb P0 = nwb.P0(string);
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
                if (string2 != null && nwb.P0(string2) != null) {
                    if (i6 == -1) {
                        i6 = nwb.P0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    mwb P02 = nwb.P0(string2);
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
                q14 q14Var = new q14();
                q14Var.a = nwb.P0(str);
                q14Var.e = i5;
                r14Var.f.add(q14Var);
                r14Var.f.add(null);
                q14 q14Var2 = new q14();
                q14Var2.a = nwb.P0(str2);
                q14Var2.e = i6;
                r14Var.f.add(q14Var2);
                r14Var.f.add(null);
                r14Var.m(eVar.getCurrentAccount());
                mg2 mg2Var = new mg2(r14Var);
                mg2Var.c = nwb.k1() ? 0 : 2;
                arrayList.add(mg2Var);
            }
            lg2Var.d = arrayList;
            lg2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (ra6Var = this.b) != null) {
            ra6Var.g1(i7, bm.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = nwb.I;
        this.x = nwb.k1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (nwb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (nwb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (nwb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (nwb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (nwb.k1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!nwb.k1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (nwb.k1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        lg2 lg2Var = this.c;
        if (lg2Var.d != null) {
            int i = 0;
            while (true) {
                int size = lg2Var.d.size();
                arrayList = lg2Var.d;
                if (i >= size) {
                    break;
                }
                ((mg2) arrayList.get(i)).c = this.r;
                i++;
            }
            lg2Var.m(0, arrayList.size());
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
        dxb dxbVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            ra6 ra6Var = this.b;
            if (ra6Var instanceof gb5) {
                ((gb5) ra6Var).x1(i);
            } else {
                dxbVar.setHasFixedSize(false);
                getContext();
                gb5 gb5Var = new gb5(i);
                gb5Var.O = new jf3((byte) 0);
                this.b = gb5Var;
                dxbVar.setLayoutManager(gb5Var);
            }
        } else if (this.b == null) {
            getContext();
            ra6 ra6Var2 = new ra6(0, false);
            this.b = ra6Var2;
            dxbVar.setLayoutManager(ra6Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        lg2 lg2Var = this.c;
        if (lg2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= lg2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((q14) ((mg2) lg2Var.d.get(i)).a.f.get(this.r)).b;
            mwb i2 = ((mg2) lg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (nwb.I.a.equals(nwb.q0(tL_theme.settings.get(((q14) ((mg2) lg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = nwb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    lwb lwbVar = (lwb) longSparseArray.get(tL_theme.id);
                    if (lwbVar != null && lwbVar.a == nwb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (nwb.I.a.equals(i2.k())) {
                        if (((q14) ((mg2) lg2Var.d.get(i)).a.f.get(this.r)).e == nwb.I.Z) {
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
            this.h = lg2Var.d.size() - 1;
        }
        for (int i3 = 0; i3 < lg2Var.d.size(); i3++) {
            mg2 mg2Var = (mg2) lg2Var.d.get(i3);
            if (i3 == this.h) {
                z = true;
            } else {
                z = false;
            }
            mg2Var.d = z;
        }
        lg2Var.E(this.h);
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
        mwb mwbVar;
        ia9 ia9Var;
        int i;
        int i2;
        if (this.c != null && (mwbVar = this.w) != null && (mwbVar != nwb.I || this.x != nwb.k1())) {
            a();
            if (this.e != null && (ia9Var = this.d) != null) {
                if (!ia9Var.l0) {
                    ia9 ia9Var2 = this.d;
                    if (nwb.k1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    ia9Var2.I(i2);
                }
                gtb gtbVar = this.e;
                if (nwb.k1()) {
                    i = 2131745130;
                } else {
                    i = 2131745131;
                }
                gtbVar.p(kh6.M0(i, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            ia9 ia9Var3 = this.d;
            if (ia9Var3 != null) {
                ia9Var3.setColorFilter(new PorterDuffColorFilter(nwb.x0(null, nwb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            gtb gtbVar2 = this.e;
            if (gtbVar2 != null) {
                nwb.H1(gtbVar2.getBackground(), nwb.x0(null, nwb.i6, false), true);
                this.e.g(-1, nwb.q6);
            }
            if (this.f != null) {
                int x0 = nwb.x0(null, nwb.d6, false);
                int x02 = nwb.x0(null, nwb.i6, false);
                pg0 pg0Var = this.y;
                if (js8.A(pg0Var) && this.f.getBackground() == pg0Var && pg0Var.getNumberOfLayers() > 0 && (pg0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) pg0Var.getDrawable(0)).setColor(x0);
                    if (x02 != this.E) {
                        this.E = x02;
                        pg0Var.setColor(ColorStateList.valueOf(x02));
                    }
                } else {
                    gtb gtbVar3 = this.f;
                    pg0 g0 = nwb.g0(x0, x02);
                    this.y = g0;
                    gtbVar3.setBackground(g0);
                    this.E = x02;
                }
                gtb gtbVar4 = this.f;
                int i3 = nwb.q6;
                gtbVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
