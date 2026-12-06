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
public final class gl9 extends e implements ut7 {
    public static boolean s;
    public static HashSet w;
    public z36 a;
    public ce9 b;
    public z36 c;
    public j54 d;
    public int e;
    public ArrayList f;
    public ArrayList h;
    public HashSet n;
    public HashSet r;

    public gl9() {
        super(null);
        this.e = -1;
    }

    public static void Z(boolean z) {
        boolean z2 = qh7.e1().getBoolean("translate_button_restricted_languages_changed", false);
        if (qh7.e1().getInt("translate_button_restricted_languages_version", 0) == 2 && (!z || z2)) {
            return;
        }
        en0 en0Var = new en0((byte) 24);
        final HashSet hashSet = new HashSet();
        Utilities.u(0, new mkc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = fg6.D0().B.f;
                            if (jbc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (jbc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            if4.g(e2, true);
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
                                        if (jbc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            if4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new mkc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = fg6.D0().B.f;
                            if (jbc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (jbc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            if4.g(e2, true);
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
                                        if (jbc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            if4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new mkc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = fg6.D0().B.f;
                            if (jbc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (jbc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            if4.g(e2, true);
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
                                        if (jbc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            if4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new j75(en0Var, hashSet, (byte) 26));
    }

    public static void a0() {
        s = false;
        qh7.e1().edit().remove("translate_button_restricted_languages_changed").remove("translate_button_restricted_languages_version").remove("translate_button_restricted_languages").apply();
        Z(false);
    }

    public static HashSet c0() {
        if (!s) {
            HashSet hashSet = null;
            Set<String> stringSet = qh7.e1().getStringSet("translate_button_restricted_languages", null);
            if (stringSet != null) {
                hashSet = new HashSet(stringSet);
            }
            w = hashSet;
            s = true;
        }
        HashSet hashSet2 = w;
        if (hashSet2 == null) {
            HashSet hashSet3 = new HashSet(o1f.a(1));
            Collections.addAll(hashSet3, fg6.D0().B.f);
            w = hashSet3;
            return hashSet3;
        }
        return hashSet2;
    }

    public static void f0(HashSet hashSet, Boolean bool) {
        w = hashSet;
        s = true;
        SharedPreferences.Editor edit = qh7.e1().edit();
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
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    public final void b0() {
        this.h = tcc.n();
        String str = fg6.D0().B.f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.n);
        lcc lccVar = null;
        int i = 0;
        while (i < this.h.size()) {
            lcc lccVar2 = (lcc) this.h.get(i);
            if (TextUtils.equals(lccVar2.a, str)) {
                arrayList2.remove(lccVar2.a);
                this.h.remove(i);
                i--;
                lccVar = lccVar2;
            } else if (this.n.contains(lccVar2.a)) {
                arrayList.add(lccVar2);
                arrayList2.remove(lccVar2.a);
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
        if (lccVar != null) {
            this.h.add(0, lccVar);
            size = this.e + 1;
            this.e = size;
        }
        if (size <= 0) {
            this.e = -1;
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fg6.M0(2131751316, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 9));
        hta a = this.simpleActionBar.D().a(0, 2131232510);
        a.N();
        a.E0 = new u20(this, (byte) 22);
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        this.a = new z36(this, context, false, (byte) 1);
        this.c = new z36(this, context, true, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j54 j54Var = new j54(context, null);
        this.d = j54Var;
        j54Var.setText(fg6.M0(2131747846, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new l96(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        frameLayout.addView(this.d, n0f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new ua9(this, (byte) 2));
        this.b.setOnScrollListener(new wr7(this, (byte) 15));
        return this.fragmentView;
    }

    public final void d0(int i, View view) {
        boolean z;
        lcc lccVar;
        ArrayList arrayList;
        if (getParentActivity() != null && this.parentLayout != null && (view instanceof psb)) {
            int i2 = 0;
            if (this.b.getAdapter() == this.c) {
                z = true;
            } else {
                z = false;
            }
            if (z && (arrayList = this.f) != null) {
                lccVar = (lcc) arrayList.get(i);
            } else {
                int i3 = this.e;
                if (i3 >= 0 && i > i3) {
                    i--;
                }
                if (i >= 0 && i < this.h.size()) {
                    lccVar = (lcc) this.h.get(i);
                } else {
                    lccVar = null;
                }
            }
            if (lccVar != null && lccVar.a != null) {
                cg6 cg6Var = fg6.D0().B;
                String str = lccVar.a;
                boolean contains = this.r.contains(str);
                HashSet hashSet = this.r;
                if (contains) {
                    Collection.EL.removeIf(hashSet, new x36(str, (byte) 2));
                } else {
                    hashSet.add(str);
                }
                if (this.r.size() == 1 && this.r.contains(cg6Var.f)) {
                    f0(null, null);
                } else {
                    f0(this.r, Boolean.TRUE);
                }
                if (z) {
                    int i4 = 0;
                    while (i2 < this.f.size()) {
                        if (TextUtils.equals(str, ((lcc) this.f.get(i2)).a)) {
                            e0(i4);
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
                        if (TextUtils.equals(str, ((lcc) this.h.get(i2)).a)) {
                            e0(i5);
                        }
                        i2++;
                        i5++;
                    }
                }
                qh7.s1(this.currentAccount).l4.g();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.D4 && this.a != null) {
            b0();
            this.a.f();
        }
    }

    public final void e0(int i) {
        int b;
        ie9 adapter = this.b.getAdapter();
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            ef9 U = this.b.U(this.b.getChildAt(i2));
            if (U != null && (b = U.b()) != -1 && b == i) {
                adapter.t(U, i);
                return;
            }
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.b, 0, new Class[]{o36.class}, new String[]{"checkImage"}, (Drawable[]) null, (rwb) null, svb.Bi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.n = c0();
        this.r = c0();
        b0();
        fg6.D0().V0(this.currentAccount, true);
        yt7.e().b(this, yt7.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.e().n(this, yt7.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        z36 z36Var = this.a;
        if (z36Var != null) {
            z36Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
