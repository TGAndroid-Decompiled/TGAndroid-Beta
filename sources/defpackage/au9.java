package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.FrameLayout;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
public final class au9 extends e implements r18 {
    public static boolean s;
    public static HashSet w;
    public ib6 a;
    public bn9 b;
    public ib6 c;
    public v84 d;
    public int e;
    public ArrayList f;
    public ArrayList h;
    public HashSet n;
    public HashSet r;

    public au9() {
        super(null);
        this.e = -1;
    }

    public static void g0(boolean z) {
        boolean z2 = ep7.e1().getBoolean("translate_button_restricted_languages_changed", false);
        if (ep7.e1().getInt("translate_button_restricted_languages_version", 0) == 2 && (!z || z2)) {
            return;
        }
        ao0 ao0Var = new ao0((byte) 23);
        final HashSet hashSet = new HashSet();
        Utilities.u(0, new yvc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = on6.D0().B.f;
                            if (rmc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (rmc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                        }
                        runnable.run();
                        return;
                    default:
                        try {
                            InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                            for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                                for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                                        String locale = inputMethodSubtype.getLocale();
                                        if (locale != null && locale.contains("_")) {
                                            locale = locale.split("_")[0];
                                        }
                                        if (rmc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new yvc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = on6.D0().B.f;
                            if (rmc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (rmc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                        }
                        runnable.run();
                        return;
                    default:
                        try {
                            InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                            for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                                for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                                        String locale = inputMethodSubtype.getLocale();
                                        if (locale != null && locale.contains("_")) {
                                            locale = locale.split("_")[0];
                                        }
                                        if (rmc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new yvc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = on6.D0().B.f;
                            if (rmc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (rmc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                        }
                        runnable.run();
                        return;
                    default:
                        try {
                            InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                            for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                                for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                                        String locale = inputMethodSubtype.getLocale();
                                        if (locale != null && locale.contains("_")) {
                                            locale = locale.split("_")[0];
                                        }
                                        if (rmc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new cd5(ao0Var, hashSet, (byte) 29));
    }

    public static void h0() {
        s = false;
        ep7.e1().edit().remove("translate_button_restricted_languages_changed").remove("translate_button_restricted_languages_version").remove("translate_button_restricted_languages").apply();
        g0(false);
    }

    public static HashSet j0() {
        if (!s) {
            HashSet hashSet = null;
            Set<String> stringSet = ep7.e1().getStringSet("translate_button_restricted_languages", null);
            if (stringSet != null) {
                hashSet = new HashSet(stringSet);
            }
            w = hashSet;
            s = true;
        }
        HashSet hashSet2 = w;
        if (hashSet2 == null) {
            HashSet hashSet3 = new HashSet(xef.a(1));
            Collections.addAll(hashSet3, on6.D0().B.f);
            w = hashSet3;
            return hashSet3;
        }
        return hashSet2;
    }

    public static void m0(HashSet hashSet, Boolean bool) {
        w = hashSet;
        s = true;
        SharedPreferences.Editor edit = ep7.e1().edit();
        if (hashSet == null) {
            edit.remove("translate_button_restricted_languages");
        } else {
            edit.putStringSet("translate_button_restricted_languages", hashSet);
        }
        if (bool == null) {
            edit.remove("translate_button_restricted_languages_changed");
        } else if (bool.booleanValue()) {
            edit.putBoolean("translate_button_restricted_languages_changed", true);
        }
        edit.apply();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131751317, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 10));
        g3b a = this.simpleActionBar.C().a(0, 2131232516);
        a.N();
        a.H0 = new i30(this, (byte) 21);
        a.setSearchFieldHint(on6.M0(2131745440, null));
        this.a = new ib6(this, context, false, (byte) 1);
        this.c = new ib6(this, context, true, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v84 v84Var = new v84(context, null);
        this.d = v84Var;
        v84Var.setText(on6.M0(2131747777, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new ug6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        frameLayout.addView(this.d, zdf.c(-1.0f, -1));
        this.b.setOnItemClickListener(new fj9(this, (byte) 3));
        this.b.setOnScrollListener(new xu7(this, (byte) 16));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.D4 && this.a != null) {
            i0();
            this.a.f();
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.b, 0, new Class[]{xa6.class}, new String[]{"checkImage"}, (Drawable[]) null, (n7c) null, j6c.vi));
        return arrayList;
    }

    public final void i0() {
        this.h = boc.n();
        String str = on6.D0().B.f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.n);
        tnc tncVar = null;
        int i = 0;
        while (i < this.h.size()) {
            tnc tncVar2 = (tnc) this.h.get(i);
            if (TextUtils.equals(tncVar2.a, str)) {
                arrayList2.remove(tncVar2.a);
                this.h.remove(i);
                i--;
                tncVar = tncVar2;
            } else if (this.n.contains(tncVar2.a)) {
                arrayList.add(tncVar2);
                arrayList2.remove(tncVar2.a);
                this.h.remove(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ?? obj = new Object();
            String str2 = (String) arrayList2.get(i2);
            obj.a = str2;
            String upperCase = str2.toUpperCase();
            obj.b = upperCase;
            obj.c = upperCase;
            obj.d = obj.a.toLowerCase();
            arrayList.add(obj);
        }
        this.e = 0;
        this.h.addAll(0, arrayList);
        int size = arrayList.size() + this.e;
        this.e = size;
        if (tncVar != null) {
            this.h.add(0, tncVar);
            size = this.e + 1;
            this.e = size;
        }
        if (size <= 0) {
            this.e = -1;
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(int i, View view) {
        boolean z;
        tnc tncVar;
        ArrayList arrayList;
        if (getParentActivity() != null && this.parentLayout != null && (view instanceof g3c)) {
            int i2 = 0;
            if (this.b.getAdapter() == this.c) {
                z = true;
            } else {
                z = false;
            }
            if (z && (arrayList = this.f) != null) {
                tncVar = (tnc) arrayList.get(i);
            } else {
                int i3 = this.e;
                if (i3 >= 0 && i > i3) {
                    i--;
                }
                if (i >= 0 && i < this.h.size()) {
                    tncVar = (tnc) this.h.get(i);
                } else {
                    tncVar = null;
                }
            }
            if (tncVar != null && tncVar.a != null) {
                ln6 ln6Var = on6.D0().B;
                String str = tncVar.a;
                boolean contains = this.r.contains(str);
                HashSet hashSet = this.r;
                if (contains) {
                    Collection.EL.removeIf(hashSet, new gb6(str, (byte) 2));
                } else {
                    hashSet.add(str);
                }
                if (this.r.size() == 1 && this.r.contains(ln6Var.f)) {
                    m0(null, null);
                } else {
                    m0(this.r, Boolean.TRUE);
                }
                if (z) {
                    int i4 = 0;
                    while (i2 < this.f.size()) {
                        if (TextUtils.equals(str, ((tnc) this.f.get(i2)).a)) {
                            l0(i4);
                        }
                        i2++;
                        i4++;
                    }
                } else {
                    int i5 = 0;
                    while (i2 < this.h.size()) {
                        if (i5 == this.e) {
                            i5++;
                        }
                        if (TextUtils.equals(str, ((tnc) this.h.get(i2)).a)) {
                            l0(i5);
                        }
                        i2++;
                        i5++;
                    }
                }
                ep7.s1(this.currentAccount).o4.g();
            }
        }
    }

    public final void l0(int i) {
        int b;
        gn9 adapter = this.b.getAdapter();
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            co9 W = this.b.W(this.b.getChildAt(i2));
            if (W != null && (b = W.b()) != -1 && b == i) {
                adapter.t(W, i);
                return;
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.n = j0();
        this.r = j0();
        i0();
        on6.D0().V0(this.currentAccount, true);
        v18.e().b(this, v18.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.e().n(this, v18.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ib6 ib6Var = this.a;
        if (ib6Var != null) {
            ib6Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
