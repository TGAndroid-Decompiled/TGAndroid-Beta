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
public final class og9 extends e implements ap7 {
    public static boolean s;
    public static HashSet w;
    public p06 a;
    public l99 b;
    public p06 c;
    public k34 d;
    public int e;
    public ArrayList f;
    public ArrayList h;
    public HashSet n;
    public HashSet r;

    public og9() {
        super(null);
        this.e = -1;
    }

    public static void X(boolean z) {
        boolean z2 = ce7.e1().getBoolean("translate_button_restricted_languages_changed", false);
        if (ce7.e1().getInt("translate_button_restricted_languages_version", 0) == 2 && (!z || z2)) {
            return;
        }
        bm0 bm0Var = new bm0((byte) 24);
        final HashSet hashSet = new HashSet();
        Utilities.u(0, new gfc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = sc6.D0().B.f;
                            if (i6c.K0(str, null, null) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (i6c.K0(language, null, null) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            yc4.g(e2, true);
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
                                        if (i6c.K0(locale, null, null) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            yc4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new gfc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = sc6.D0().B.f;
                            if (i6c.K0(str, null, null) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (i6c.K0(language, null, null) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            yc4.g(e2, true);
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
                                        if (i6c.K0(locale, null, null) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            yc4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new gfc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = sc6.D0().B.f;
                            if (i6c.K0(str, null, null) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (i6c.K0(language, null, null) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            yc4.g(e2, true);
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
                                        if (i6c.K0(locale, null, null) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            yc4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new s45(bm0Var, hashSet, (byte) 25));
    }

    public static void Y() {
        s = false;
        ce7.e1().edit().remove("translate_button_restricted_languages_changed").remove("translate_button_restricted_languages_version").remove("translate_button_restricted_languages").apply();
        X(false);
    }

    public static HashSet a0() {
        if (!s) {
            HashSet hashSet = null;
            Set<String> stringSet = ce7.e1().getStringSet("translate_button_restricted_languages", null);
            if (stringSet != null) {
                hashSet = new HashSet(stringSet);
            }
            w = hashSet;
            s = true;
        }
        HashSet hashSet2 = w;
        if (hashSet2 == null) {
            HashSet hashSet3 = new HashSet(rve.a(1));
            Collections.addAll(hashSet3, sc6.D0().B.f);
            w = hashSet3;
            return hashSet3;
        }
        return hashSet2;
    }

    public static void d0(HashSet hashSet, Boolean bool) {
        w = hashSet;
        s = true;
        SharedPreferences.Editor edit = ce7.e1().edit();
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

    public final void Z() {
        this.h = r7c.m();
        String str = sc6.D0().B.f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.n);
        k7c k7cVar = null;
        int i = 0;
        while (i < this.h.size()) {
            k7c k7cVar2 = (k7c) this.h.get(i);
            if (TextUtils.equals(k7cVar2.a, str)) {
                arrayList2.remove(k7cVar2.a);
                this.h.remove(i);
                i--;
                k7cVar = k7cVar2;
            } else if (this.n.contains(k7cVar2.a)) {
                arrayList.add(k7cVar2);
                arrayList2.remove(k7cVar2.a);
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
        if (k7cVar != null) {
            this.h.add(0, k7cVar);
            size = this.e + 1;
            this.e = size;
        }
        if (size <= 0) {
            this.e = -1;
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void b0(int i, View view) {
        boolean z;
        k7c k7cVar;
        ArrayList arrayList;
        if (getParentActivity() != null && this.parentLayout != null && (view instanceof mnb)) {
            int i2 = 0;
            if (this.b.getAdapter() == this.c) {
                z = true;
            } else {
                z = false;
            }
            if (z && (arrayList = this.f) != null) {
                k7cVar = (k7c) arrayList.get(i);
            } else {
                int i3 = this.e;
                if (i3 >= 0 && i > i3) {
                    i--;
                }
                if (i >= 0 && i < this.h.size()) {
                    k7cVar = (k7c) this.h.get(i);
                } else {
                    k7cVar = null;
                }
            }
            if (k7cVar != null && k7cVar.a != null) {
                qc6 qc6Var = sc6.D0().B;
                String str = k7cVar.a;
                boolean contains = this.r.contains(str);
                HashSet hashSet = this.r;
                if (contains) {
                    Collection.EL.removeIf(hashSet, new n06(str, (byte) 2));
                } else {
                    hashSet.add(str);
                }
                if (this.r.size() == 1 && this.r.contains(qc6Var.f)) {
                    d0(null, null);
                } else {
                    d0(this.r, Boolean.TRUE);
                }
                if (z) {
                    int i4 = 0;
                    while (i2 < this.f.size()) {
                        if (TextUtils.equals(str, ((k7c) this.f.get(i2)).a)) {
                            c0(i4);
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
                        if (TextUtils.equals(str, ((k7c) this.h.get(i2)).a)) {
                            c0(i5);
                        }
                        i2++;
                        i5++;
                    }
                }
                ce7.s1(this.currentAccount).j4.f();
            }
        }
    }

    public final void c0(int i) {
        int b;
        r99 adapter = this.b.getAdapter();
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            na9 U = this.b.U(this.b.getChildAt(i2));
            if (U != null && (b = U.b()) != -1 && b == i) {
                adapter.t(U, i);
                return;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(sc6.M0(2131751315, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 10));
        doa a = this.simpleActionBar.v().a(0, 2131232505);
        a.N();
        a.C0 = new q10(this, (byte) 21);
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        this.a = new p06(this, context, false, (byte) 1);
        this.c = new p06(this, context, true, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k34 k34Var = new k34(context, null);
        this.d = k34Var;
        k34Var.setText(sc6.M0(2131747890, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        this.b.setEmptyView(this.d);
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new a66(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        frameLayout.addView(this.d, que.c(-1.0f, -1));
        this.b.setOnItemClickListener(new b69(this, (byte) 2));
        this.b.setOnScrollListener(new cb8(this, (byte) 13));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.B4 && this.a != null) {
            Z();
            this.a.f();
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.b, 0, new Class[]{e06.class}, new String[]{"checkImage"}, (Drawable[]) null, (orb) null, pqb.Di));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.n = a0();
        this.r = a0();
        Z();
        sc6.D0().V0(this.currentAccount, true);
        ep7.e().b(this, ep7.B4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.e().n(this, ep7.B4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        p06 p06Var = this.a;
        if (p06Var != null) {
            p06Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
