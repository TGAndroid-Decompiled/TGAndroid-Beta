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
public final class ff3 extends LinearLayout implements kvb {
    public int E;
    public final iwb a;
    public l96 b;
    public final hg2 c;
    public final d99 d;
    public final ksb e;
    public final ksb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public rvb w;
    public boolean x;
    public kg0 y;

    public ff3(Context context, e eVar, int i) {
        super(context);
        int i2;
        l96 l96Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, n0f.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        hg2 hg2Var = new hg2(currentAccount, 0L, null, i2);
        this.c = hg2Var;
        iwb iwbVar = new iwb(getContext(), null, (byte) 5);
        this.a = iwbVar;
        iwbVar.setAdapter(hg2Var);
        iwbVar.setSelectorDrawableColor(0);
        iwbVar.setClipChildren(false);
        iwbVar.setClipToPadding(false);
        iwbVar.setHasFixedSize(true);
        iwbVar.setItemAnimator(null);
        iwbVar.setNestedScrollingEnabled(false);
        b();
        iwbVar.setFocusable(false);
        iwbVar.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        iwbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        wn4 wn4Var = new wn4(getContext(), null);
        wn4Var.setViewType(14);
        wn4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(wn4Var, n0f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(iwbVar, n0f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(wn4Var, n0f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(iwbVar, n0f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        iwbVar.setEmptyView(wn4Var);
        iwbVar.X1 = true;
        iwbVar.Y1 = false;
        if (i == 0) {
            d99 d99Var = new d99(2131624238, ul.M(28.0f), ul.M(28.0f), true, null);
            this.d = d99Var;
            d99Var.h = true;
            d99Var.a0 = true;
            d99Var.j();
            ksb ksbVar = new ksb(context);
            this.e = ksbVar;
            int i3 = svb.i6;
            kg0 f0 = svb.f0(svb.x0(null, i3, false), 2, -1);
            mwb M = qwb.M(i3);
            ksbVar.setBackground(f0);
            qwb.j(ksbVar, f0, null, M, null);
            addView(ksbVar, n0f.c(-2.0f, -1));
            ksb ksbVar2 = new ksb(context);
            this.f = ksbVar2;
            ksbVar2.o(2131232105, fg6.M0(2131745164, null), false);
            addView(ksbVar2, n0f.c(-2.0f, -1));
            ksbVar.setOnClickListener(new df3(this, eVar, (byte) 0));
            d99Var.h = true;
            ksbVar2.setOnClickListener(new x91(eVar, (byte) 27));
            if (!svb.k1()) {
                d99Var.I(d99Var.e[0] - 1);
                ksbVar.p(fg6.M0(2131745140, null), d99Var, true);
                ksbVar.x += 2;
            } else {
                ksbVar.p(fg6.M0(2131745139, null), d99Var, true);
                ksbVar.x += 2;
            }
        }
        if (!yw6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(yw6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                m14 m14Var = new m14(eVar.getCurrentAccount());
                m14Var.e = "🎨";
                m14Var.c = vwb.d("🎨");
                m14Var.d = TLRPC.ChatTheme.ofEmoticon(m14Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && svb.P0(string) != null) {
                    if (i4 == -1) {
                        i4 = svb.P0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    rvb P0 = svb.P0(string);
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
                if (string2 != null && svb.P0(string2) != null) {
                    if (i6 == -1) {
                        i6 = svb.P0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    rvb P02 = svb.P0(string2);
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
                l14 l14Var = new l14();
                l14Var.a = svb.P0(str);
                l14Var.e = i5;
                m14Var.f.add(l14Var);
                m14Var.f.add(null);
                l14 l14Var2 = new l14();
                l14Var2.a = svb.P0(str2);
                l14Var2.e = i6;
                m14Var.f.add(l14Var2);
                m14Var.f.add(null);
                m14Var.m(eVar.getCurrentAccount());
                ig2 ig2Var = new ig2(m14Var);
                ig2Var.c = svb.k1() ? 0 : 2;
                arrayList.add(ig2Var);
            }
            hg2Var.d = arrayList;
            hg2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (l96Var = this.b) != null) {
            l96Var.g1(i7, ul.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = svb.I;
        this.x = svb.k1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (svb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (svb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (svb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (svb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (svb.k1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!svb.k1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (svb.k1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        hg2 hg2Var = this.c;
        if (hg2Var.d != null) {
            int i = 0;
            while (true) {
                int size = hg2Var.d.size();
                arrayList = hg2Var.d;
                if (i >= size) {
                    break;
                }
                ((ig2) arrayList.get(i)).c = this.r;
                i++;
            }
            hg2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = ul.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        iwb iwbVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            l96 l96Var = this.b;
            if (l96Var instanceof ba5) {
                ((ba5) l96Var).x1(i);
            } else {
                iwbVar.setHasFixedSize(false);
                getContext();
                ba5 ba5Var = new ba5(i);
                ba5Var.O = new ef3((byte) 0);
                this.b = ba5Var;
                iwbVar.setLayoutManager(ba5Var);
            }
        } else if (this.b == null) {
            getContext();
            l96 l96Var2 = new l96(0, false);
            this.b = l96Var2;
            iwbVar.setLayoutManager(l96Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        hg2 hg2Var = this.c;
        if (hg2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= hg2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((l14) ((ig2) hg2Var.d.get(i)).a.f.get(this.r)).b;
            rvb i2 = ((ig2) hg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (svb.I.a.equals(svb.q0(tL_theme.settings.get(((l14) ((ig2) hg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = svb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    qvb qvbVar = (qvb) longSparseArray.get(tL_theme.id);
                    if (qvbVar != null && qvbVar.a == svb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (svb.I.a.equals(i2.k())) {
                        if (((l14) ((ig2) hg2Var.d.get(i)).a.f.get(this.r)).e == svb.I.Z) {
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
            this.h = hg2Var.d.size() - 1;
        }
        for (int i3 = 0; i3 < hg2Var.d.size(); i3++) {
            ig2 ig2Var = (ig2) hg2Var.d.get(i3);
            if (i3 == this.h) {
                z = true;
            } else {
                z = false;
            }
            ig2Var.d = z;
        }
        hg2Var.E(this.h);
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
        rvb rvbVar;
        d99 d99Var;
        int i;
        int i2;
        if (this.c != null && (rvbVar = this.w) != null && (rvbVar != svb.I || this.x != svb.k1())) {
            a();
            if (this.e != null && (d99Var = this.d) != null) {
                if (!d99Var.l0) {
                    d99 d99Var2 = this.d;
                    if (svb.k1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    d99Var2.I(i2);
                }
                ksb ksbVar = this.e;
                if (svb.k1()) {
                    i = 2131745139;
                } else {
                    i = 2131745140;
                }
                ksbVar.p(fg6.M0(i, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            d99 d99Var3 = this.d;
            if (d99Var3 != null) {
                d99Var3.setColorFilter(new PorterDuffColorFilter(svb.x0(null, svb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            ksb ksbVar2 = this.e;
            if (ksbVar2 != null) {
                svb.H1(ksbVar2.getBackground(), svb.x0(null, svb.i6, false), true);
                this.e.g(-1, svb.q6);
            }
            if (this.f != null) {
                int x0 = svb.x0(null, svb.d6, false);
                int x02 = svb.x0(null, svb.i6, false);
                kg0 kg0Var = this.y;
                if (er8.A(kg0Var) && this.f.getBackground() == kg0Var && kg0Var.getNumberOfLayers() > 0 && (kg0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) kg0Var.getDrawable(0)).setColor(x0);
                    if (x02 != this.E) {
                        this.E = x02;
                        kg0Var.setColor(ColorStateList.valueOf(x02));
                    }
                } else {
                    ksb ksbVar3 = this.f;
                    kg0 g0 = svb.g0(x0, x02);
                    this.y = g0;
                    ksbVar3.setBackground(g0);
                    this.E = x02;
                }
                ksb ksbVar4 = this.f;
                int i3 = svb.q6;
                ksbVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
