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
public final class md3 extends LinearLayout implements qrb {
    public int E;
    public final nsb a;
    public e76 b;
    public final we2 c;
    public final p59 d;
    public final pob e;
    public final pob f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public wrb w;
    public boolean x;
    public hf0 y;

    public md3(Context context, e eVar, int i) {
        super(context);
        int i2;
        e76 e76Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, rwe.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        we2 we2Var = new we2(currentAccount, 0L, null, i2);
        this.c = we2Var;
        nsb nsbVar = new nsb(getContext(), null, (byte) 5);
        this.a = nsbVar;
        nsbVar.setAdapter(we2Var);
        nsbVar.setSelectorDrawableColor(0);
        nsbVar.setClipChildren(false);
        nsbVar.setClipToPadding(false);
        nsbVar.setHasFixedSize(true);
        nsbVar.setItemAnimator(null);
        nsbVar.setNestedScrollingEnabled(false);
        b();
        nsbVar.setFocusable(false);
        nsbVar.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        nsbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        ul4 ul4Var = new ul4(getContext(), null);
        ul4Var.setViewType(14);
        ul4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(ul4Var, rwe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(nsbVar, rwe.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(ul4Var, rwe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(nsbVar, rwe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        nsbVar.setEmptyView(ul4Var);
        nsbVar.X1 = true;
        nsbVar.Y1 = false;
        if (i == 0) {
            p59 p59Var = new p59(2131624237, hl.M(28.0f), hl.M(28.0f), true, null);
            this.d = p59Var;
            p59Var.h = true;
            p59Var.a0 = true;
            p59Var.j();
            pob pobVar = new pob(context);
            this.e = pobVar;
            int i3 = xrb.i6;
            hf0 f0 = xrb.f0(xrb.w0(null, i3, false), 2, -1);
            rsb M = vsb.M(i3);
            pobVar.setBackground(f0);
            vsb.j(pobVar, f0, null, M, null);
            addView(pobVar, rwe.c(-2.0f, -1));
            pob pobVar2 = new pob(context);
            this.f = pobVar2;
            pobVar2.o(2131232105, xd6.M0(2131745211, null), false);
            addView(pobVar2, rwe.c(-2.0f, -1));
            pobVar.setOnClickListener(new kd3(this, eVar, (byte) 0));
            p59Var.h = true;
            pobVar2.setOnClickListener(new t81(eVar, (byte) 27));
            if (!xrb.i1()) {
                p59Var.H(p59Var.e[0] - 1);
                pobVar.p(xd6.M0(2131745187, null), p59Var, true);
                pobVar.x += 2;
            } else {
                pobVar.p(xd6.M0(2131745186, null), p59Var, true);
                pobVar.x += 2;
            }
        }
        if (!qu6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(qu6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                qz3 qz3Var = new qz3(eVar.getCurrentAccount());
                qz3Var.e = "🎨";
                qz3Var.c = atb.d("🎨");
                qz3Var.d = TLRPC.ChatTheme.ofEmoticon(qz3Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && xrb.O0(string) != null) {
                    if (i4 == -1) {
                        i4 = xrb.O0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    wrb O0 = xrb.O0(string);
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
                if (string2 != null && xrb.O0(string2) != null) {
                    if (i6 == -1) {
                        i6 = xrb.O0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    wrb O02 = xrb.O0(string2);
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
                pz3 pz3Var = new pz3();
                pz3Var.a = xrb.O0(str);
                pz3Var.e = i5;
                qz3Var.f.add(pz3Var);
                qz3Var.f.add(null);
                pz3 pz3Var2 = new pz3();
                pz3Var2.a = xrb.O0(str2);
                pz3Var2.e = i6;
                qz3Var.f.add(pz3Var2);
                qz3Var.f.add(null);
                qz3Var.m(eVar.getCurrentAccount());
                xe2 xe2Var = new xe2(qz3Var);
                xe2Var.c = xrb.i1() ? 0 : 2;
                arrayList.add(xe2Var);
            }
            we2Var.d = arrayList;
            we2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (e76Var = this.b) != null) {
            e76Var.g1(i7, hl.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = xrb.I;
        this.x = xrb.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (xrb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (xrb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (xrb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (xrb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (xrb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!xrb.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (xrb.i1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        we2 we2Var = this.c;
        if (we2Var.d != null) {
            int i = 0;
            while (true) {
                int size = we2Var.d.size();
                arrayList = we2Var.d;
                if (i >= size) {
                    break;
                }
                ((xe2) arrayList.get(i)).c = this.r;
                i++;
            }
            we2Var.l(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = hl.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        nsb nsbVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            e76 e76Var = this.b;
            if (e76Var instanceof u75) {
                ((u75) e76Var).x1(i);
            } else {
                nsbVar.setHasFixedSize(false);
                getContext();
                u75 u75Var = new u75(i);
                u75Var.O = new ld3((byte) 0);
                this.b = u75Var;
                nsbVar.setLayoutManager(u75Var);
            }
        } else if (this.b == null) {
            getContext();
            e76 e76Var2 = new e76(0, false);
            this.b = e76Var2;
            nsbVar.setLayoutManager(e76Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        we2 we2Var = this.c;
        if (we2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= we2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((pz3) ((xe2) we2Var.d.get(i)).a.f.get(this.r)).b;
            wrb i2 = ((xe2) we2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (xrb.I.a.equals(xrb.q0(tL_theme.settings.get(((pz3) ((xe2) we2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = xrb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    vrb vrbVar = (vrb) longSparseArray.get(tL_theme.id);
                    if (vrbVar != null && vrbVar.a == xrb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (xrb.I.a.equals(i2.k())) {
                        if (((pz3) ((xe2) we2Var.d.get(i)).a.f.get(this.r)).e == xrb.I.Z) {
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
            this.h = we2Var.d.size() - 1;
        }
        for (int i3 = 0; i3 < we2Var.d.size(); i3++) {
            xe2 xe2Var = (xe2) we2Var.d.get(i3);
            if (i3 == this.h) {
                z = true;
            } else {
                z = false;
            }
            xe2Var.d = z;
        }
        we2Var.E(this.h);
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
        wrb wrbVar;
        p59 p59Var;
        int i;
        int i2;
        if (this.c != null && (wrbVar = this.w) != null && (wrbVar != xrb.I || this.x != xrb.i1())) {
            a();
            if (this.e != null && (p59Var = this.d) != null) {
                if (!p59Var.l0) {
                    p59 p59Var2 = this.d;
                    if (xrb.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    p59Var2.H(i2);
                }
                pob pobVar = this.e;
                if (xrb.i1()) {
                    i = 2131745186;
                } else {
                    i = 2131745187;
                }
                pobVar.p(xd6.M0(i, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            p59 p59Var3 = this.d;
            if (p59Var3 != null) {
                p59Var3.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            pob pobVar2 = this.e;
            if (pobVar2 != null) {
                xrb.F1(pobVar2.getBackground(), xrb.w0(null, xrb.i6, false), true);
                this.e.g(-1, xrb.q6);
            }
            if (this.f != null) {
                int w0 = xrb.w0(null, xrb.d6, false);
                int w02 = xrb.w0(null, xrb.i6, false);
                hf0 hf0Var = this.y;
                if (tn8.A(hf0Var) && this.f.getBackground() == hf0Var && hf0Var.getNumberOfLayers() > 0 && (hf0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) hf0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        hf0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    pob pobVar3 = this.f;
                    hf0 g0 = xrb.g0(w0, w02);
                    this.y = g0;
                    pobVar3.setBackground(g0);
                    this.E = w02;
                }
                pob pobVar4 = this.f;
                int i3 = xrb.q6;
                pobVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
