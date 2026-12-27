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
public final class pi3 extends LinearLayout implements hrd {
    public int H;
    public final esd a;
    public xh6 b;
    public final ri2 c;
    public final qj9 d;
    public final hod e;
    public final hod f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public nrd w;
    public boolean x;
    public e4a y;

    public pi3(Context context, e eVar, int i) {
        super(context);
        int i2;
        xh6 xh6Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, tzg.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        ri2 ri2Var = new ri2(currentAccount, 0L, null, i2);
        this.c = ri2Var;
        esd esdVar = new esd(getContext(), null, (byte) 5);
        this.a = esdVar;
        esdVar.setAdapter(ri2Var);
        esdVar.setSelectorDrawableColor(0);
        esdVar.setClipChildren(false);
        esdVar.setClipToPadding(false);
        esdVar.setHasFixedSize(true);
        esdVar.setItemAnimator(null);
        esdVar.setNestedScrollingEnabled(false);
        b();
        esdVar.setFocusable(false);
        esdVar.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        esdVar.setOnItemClickListener(new k0(this, eVar, (byte) 11));
        it4 it4Var = new it4(getContext(), null);
        it4Var.setViewType(14);
        it4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(it4Var, tzg.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(esdVar, tzg.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(it4Var, tzg.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(esdVar, tzg.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        esdVar.setEmptyView(it4Var);
        esdVar.a2 = true;
        esdVar.b2 = false;
        if (i == 0) {
            qj9 qj9Var = new qj9(2131624252, an.M(28.0f), an.M(28.0f), true, null);
            this.d = qj9Var;
            qj9Var.h = true;
            qj9Var.d0 = true;
            qj9Var.j();
            hod hodVar = new hod(context);
            this.e = hodVar;
            int i3 = ord.c6;
            e4a d0 = ord.d0(ord.v0(null, i3, false), 2, -1);
            msd M = qsd.M(i3);
            hodVar.setBackground(d0);
            qsd.j(hodVar, d0, null, M, null);
            addView(hodVar, tzg.c(-2.0f, -1));
            hod hodVar2 = new hod(context);
            this.f = hodVar2;
            hodVar2.o(2131232112, qo6.M0(2131745047, null), false);
            addView(hodVar2, tzg.c(-2.0f, -1));
            hodVar.setOnClickListener(new ni3(this, eVar, (byte) 0));
            qj9Var.h = true;
            hodVar2.setOnClickListener(new t91(eVar, (byte) 29));
            if (!ord.j1()) {
                qj9Var.I(qj9Var.e[0] - 1);
                hodVar.p(qo6.M0(2131745023, null), qj9Var, true);
                hodVar.y += 2;
            } else {
                hodVar.p(qo6.M0(2131745022, null), qj9Var, true);
                hodVar.y += 2;
            }
        }
        if (!q57.e0(eVar.getCurrentAccount()).E0.isEmpty()) {
            ArrayList arrayList = new ArrayList(q57.e0(eVar.getCurrentAccount()).E0);
            if (i == 0) {
                b64 b64Var = new b64(eVar.getCurrentAccount());
                b64Var.e = "🎨";
                b64Var.c = vsd.d("🎨");
                b64Var.d = TLRPC.ChatTheme.ofEmoticon(b64Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && ord.Q0(string) != null) {
                    if (i4 == -1) {
                        i4 = ord.Q0(string).j0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    nrd Q0 = ord.Q0(string);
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
                if (string2 != null && ord.Q0(string2) != null) {
                    if (i6 == -1) {
                        i6 = ord.Q0(str).j0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    nrd Q02 = ord.Q0(string2);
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
                a64 a64Var = new a64();
                a64Var.a = ord.Q0(str);
                a64Var.e = i5;
                b64Var.f.add(a64Var);
                b64Var.f.add(null);
                a64 a64Var2 = new a64();
                a64Var2.a = ord.Q0(str2);
                a64Var2.e = i6;
                b64Var.f.add(a64Var2);
                b64Var.f.add(null);
                b64Var.n(eVar.getCurrentAccount());
                si2 si2Var = new si2(b64Var);
                si2Var.c = ord.j1() ? 0 : 2;
                arrayList.add(si2Var);
            }
            ri2Var.d = arrayList;
            ri2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (xh6Var = this.b) != null) {
            xh6Var.g1(i7, an.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = ord.I;
        this.x = ord.j1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (ord.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (ord.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (ord.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (ord.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (ord.j1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!ord.j1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (ord.j1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        ri2 ri2Var = this.c;
        if (ri2Var.d != null) {
            int i = 0;
            while (true) {
                int size = ri2Var.d.size();
                arrayList = ri2Var.d;
                if (i >= size) {
                    break;
                }
                ((si2) arrayList.get(i)).c = this.r;
                i++;
            }
            ri2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = an.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        esd esdVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            xh6 xh6Var = this.b;
            if (xh6Var instanceof rh5) {
                ((rh5) xh6Var).x1(i);
            } else {
                esdVar.setHasFixedSize(false);
                getContext();
                rh5 rh5Var = new rh5(i);
                rh5Var.O = new oi3((byte) 0);
                this.b = rh5Var;
                esdVar.setLayoutManager(rh5Var);
            }
        } else if (this.b == null) {
            getContext();
            xh6 xh6Var2 = new xh6(0, false);
            this.b = xh6Var2;
            esdVar.setLayoutManager(xh6Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        ri2 ri2Var = this.c;
        if (ri2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= ri2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((a64) ((si2) ri2Var.d.get(i)).a.f.get(this.r)).b;
            nrd j = ((si2) ri2Var.d.get(i)).a.j(this.r);
            if (tL_theme != null) {
                if (ord.I.a.equals(ord.p0(tL_theme.settings.get(((a64) ((si2) ri2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = ord.I.g0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    mrd mrdVar = (mrd) longSparseArray.get(tL_theme.id);
                    if (mrdVar != null && mrdVar.a == ord.I.c0) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (j != null) {
                    if (ord.I.a.equals(j.k())) {
                        if (((a64) ((si2) ri2Var.d.get(i)).a.f.get(this.r)).e == ord.I.c0) {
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
            this.h = ri2Var.d.size() - 1;
        }
        for (int i2 = 0; i2 < ri2Var.d.size(); i2++) {
            si2 si2Var = (si2) ri2Var.d.get(i2);
            if (i2 == this.h) {
                z = true;
            } else {
                z = false;
            }
            si2Var.d = z;
        }
        ri2Var.E(this.h);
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
        nrd nrdVar;
        qj9 qj9Var;
        int i;
        int i2;
        if (this.c != null && (nrdVar = this.w) != null && (nrdVar != ord.I || this.x != ord.j1())) {
            a();
            if (this.e != null && (qj9Var = this.d) != null) {
                if (!qj9Var.m0) {
                    qj9 qj9Var2 = this.d;
                    if (ord.j1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    qj9Var2.I(i2);
                }
                hod hodVar = this.e;
                if (ord.j1()) {
                    i = 2131745022;
                } else {
                    i = 2131745023;
                }
                hodVar.p(qo6.M0(i, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            qj9 qj9Var3 = this.d;
            if (qj9Var3 != null) {
                qj9Var3.setColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.k6, false), PorterDuff.Mode.SRC_IN));
            }
            hod hodVar2 = this.e;
            if (hodVar2 != null) {
                ord.G1(hodVar2.getBackground(), ord.v0(null, ord.c6, false), true);
                this.e.g(-1, ord.k6);
            }
            if (this.f != null) {
                int v0 = ord.v0(null, ord.X5, false);
                int v02 = ord.v0(null, ord.c6, false);
                e4a e4aVar = this.y;
                if (g19.B(e4aVar) && this.f.getBackground() == e4aVar && e4aVar.getNumberOfLayers() > 0 && (e4aVar.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) e4aVar.getDrawable(0)).setColor(v0);
                    if (v02 != this.H) {
                        this.H = v02;
                        e4aVar.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    hod hodVar3 = this.f;
                    e4a e0 = ord.e0(v0, v02);
                    this.y = e0;
                    hodVar3.setBackground(e0);
                    this.H = v02;
                }
                hod hodVar4 = this.f;
                int i3 = ord.k6;
                hodVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
