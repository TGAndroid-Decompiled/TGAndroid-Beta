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
public final class ge3 extends LinearLayout implements vsb {
    public int E;
    public final stb a;
    public b86 b;
    public final pf2 c;
    public final r69 d;
    public final vpb e;
    public final vpb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public btb w;
    public boolean x;
    public rf0 y;

    public ge3(Context context, e eVar, int i) {
        super(context);
        int i2;
        b86 b86Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, uxe.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        pf2 pf2Var = new pf2(currentAccount, 0L, null, i2);
        this.c = pf2Var;
        stb stbVar = new stb(getContext(), null, (byte) 5);
        this.a = stbVar;
        stbVar.setAdapter(pf2Var);
        stbVar.setSelectorDrawableColor(0);
        stbVar.setClipChildren(false);
        stbVar.setClipToPadding(false);
        stbVar.setHasFixedSize(true);
        stbVar.setItemAnimator(null);
        stbVar.setNestedScrollingEnabled(false);
        b();
        stbVar.setFocusable(false);
        stbVar.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        stbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        sm4 sm4Var = new sm4(getContext(), null);
        sm4Var.setViewType(14);
        sm4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(sm4Var, uxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(stbVar, uxe.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(sm4Var, uxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(stbVar, uxe.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        stbVar.setEmptyView(sm4Var);
        stbVar.X1 = true;
        stbVar.Y1 = false;
        if (i == 0) {
            r69 r69Var = new r69(2131624237, gl.M(28.0f), gl.M(28.0f), true, null);
            this.d = r69Var;
            r69Var.h = true;
            r69Var.a0 = true;
            r69Var.j();
            vpb vpbVar = new vpb(context);
            this.e = vpbVar;
            int i3 = ctb.i6;
            rf0 f0 = ctb.f0(ctb.w0(null, i3, false), 2, -1);
            wtb M = aub.M(i3);
            vpbVar.setBackground(f0);
            aub.j(vpbVar, f0, null, M, null);
            addView(vpbVar, uxe.c(-2.0f, -1));
            vpb vpbVar2 = new vpb(context);
            this.f = vpbVar2;
            vpbVar2.o(2131232105, ve6.M0(2131745211, null), false);
            addView(vpbVar2, uxe.c(-2.0f, -1));
            vpbVar.setOnClickListener(new ee3(this, eVar, (byte) 0));
            r69Var.h = true;
            vpbVar2.setOnClickListener(new f91(eVar, (byte) 27));
            if (!ctb.i1()) {
                r69Var.H(r69Var.e[0] - 1);
                vpbVar.p(ve6.M0(2131745187, null), r69Var, true);
                vpbVar.x += 2;
            } else {
                vpbVar.p(ve6.M0(2131745186, null), r69Var, true);
                vpbVar.x += 2;
            }
        }
        if (!ov6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(ov6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                n04 n04Var = new n04(eVar.getCurrentAccount());
                n04Var.e = "🎨";
                n04Var.c = fub.d("🎨");
                n04Var.d = TLRPC.ChatTheme.ofEmoticon(n04Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && ctb.O0(string) != null) {
                    if (i4 == -1) {
                        i4 = ctb.O0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    btb O0 = ctb.O0(string);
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
                if (string2 != null && ctb.O0(string2) != null) {
                    if (i6 == -1) {
                        i6 = ctb.O0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    btb O02 = ctb.O0(string2);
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
                m04 m04Var = new m04();
                m04Var.a = ctb.O0(str);
                m04Var.e = i5;
                n04Var.f.add(m04Var);
                n04Var.f.add(null);
                m04 m04Var2 = new m04();
                m04Var2.a = ctb.O0(str2);
                m04Var2.e = i6;
                n04Var.f.add(m04Var2);
                n04Var.f.add(null);
                n04Var.m(eVar.getCurrentAccount());
                qf2 qf2Var = new qf2(n04Var);
                qf2Var.c = ctb.i1() ? 0 : 2;
                arrayList.add(qf2Var);
            }
            pf2Var.d = arrayList;
            pf2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (b86Var = this.b) != null) {
            b86Var.g1(i7, gl.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = ctb.I;
        this.x = ctb.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (ctb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (ctb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (ctb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (ctb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (ctb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!ctb.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (ctb.i1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        pf2 pf2Var = this.c;
        if (pf2Var.d != null) {
            int i = 0;
            while (true) {
                int size = pf2Var.d.size();
                arrayList = pf2Var.d;
                if (i >= size) {
                    break;
                }
                ((qf2) arrayList.get(i)).c = this.r;
                i++;
            }
            pf2Var.l(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = gl.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        stb stbVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            b86 b86Var = this.b;
            if (b86Var instanceof s85) {
                ((s85) b86Var).x1(i);
            } else {
                stbVar.setHasFixedSize(false);
                getContext();
                s85 s85Var = new s85(i);
                s85Var.O = new fe3((byte) 0);
                this.b = s85Var;
                stbVar.setLayoutManager(s85Var);
            }
        } else if (this.b == null) {
            getContext();
            b86 b86Var2 = new b86(0, false);
            this.b = b86Var2;
            stbVar.setLayoutManager(b86Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        pf2 pf2Var = this.c;
        if (pf2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= pf2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((m04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).b;
            btb i2 = ((qf2) pf2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (ctb.I.a.equals(ctb.q0(tL_theme.settings.get(((m04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = ctb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    atb atbVar = (atb) longSparseArray.get(tL_theme.id);
                    if (atbVar != null && atbVar.a == ctb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (ctb.I.a.equals(i2.k())) {
                        if (((m04) ((qf2) pf2Var.d.get(i)).a.f.get(this.r)).e == ctb.I.Z) {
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
            this.h = pf2Var.d.size() - 1;
        }
        for (int i3 = 0; i3 < pf2Var.d.size(); i3++) {
            qf2 qf2Var = (qf2) pf2Var.d.get(i3);
            if (i3 == this.h) {
                z = true;
            } else {
                z = false;
            }
            qf2Var.d = z;
        }
        pf2Var.E(this.h);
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
        btb btbVar;
        r69 r69Var;
        int i;
        int i2;
        if (this.c != null && (btbVar = this.w) != null && (btbVar != ctb.I || this.x != ctb.i1())) {
            a();
            if (this.e != null && (r69Var = this.d) != null) {
                if (!r69Var.l0) {
                    r69 r69Var2 = this.d;
                    if (ctb.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    r69Var2.H(i2);
                }
                vpb vpbVar = this.e;
                if (ctb.i1()) {
                    i = 2131745186;
                } else {
                    i = 2131745187;
                }
                vpbVar.p(ve6.M0(i, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            r69 r69Var3 = this.d;
            if (r69Var3 != null) {
                r69Var3.setColorFilter(new PorterDuffColorFilter(ctb.w0(null, ctb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            vpb vpbVar2 = this.e;
            if (vpbVar2 != null) {
                ctb.F1(vpbVar2.getBackground(), ctb.w0(null, ctb.i6, false), true);
                this.e.g(-1, ctb.q6);
            }
            if (this.f != null) {
                int w0 = ctb.w0(null, ctb.d6, false);
                int w02 = ctb.w0(null, ctb.i6, false);
                rf0 rf0Var = this.y;
                if (yo8.A(rf0Var) && this.f.getBackground() == rf0Var && rf0Var.getNumberOfLayers() > 0 && (rf0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) rf0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        rf0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    vpb vpbVar3 = this.f;
                    rf0 g0 = ctb.g0(w0, w02);
                    this.y = g0;
                    vpbVar3.setBackground(g0);
                    this.E = w02;
                }
                vpb vpbVar4 = this.f;
                int i3 = ctb.q6;
                vpbVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
