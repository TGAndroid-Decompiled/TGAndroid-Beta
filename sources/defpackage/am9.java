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
public final class am9 extends e implements zu7 {
    public static boolean s;
    public static HashSet w;
    public f56 a;
    public hf9 b;
    public f56 c;
    public n54 d;
    public int e;
    public ArrayList f;
    public ArrayList h;
    public HashSet n;
    public HashSet r;

    public am9() {
        super(null);
        this.e = -1;
    }

    public static void Z(boolean z) {
        boolean z2 = xi7.e1().getBoolean("translate_button_restricted_languages_changed", false);
        if (xi7.e1().getInt("translate_button_restricted_languages_version", 0) == 2 && (!z || z2)) {
            return;
        }
        jn0 jn0Var = new jn0((byte) 24);
        final HashSet hashSet = new HashSet();
        Utilities.u(0, new glc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = kh6.D0().B.f;
                            if (dcc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (dcc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            mf4.g(e2, true);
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
                                        if (dcc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            mf4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new glc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = kh6.D0().B.f;
                            if (dcc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (dcc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            mf4.g(e2, true);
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
                                        if (dcc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            mf4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new glc() {
            @Override
            public final void a(Object obj) {
                byte b = r2;
                HashSet hashSet2 = hashSet;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        try {
                            String str = kh6.D0().B.f;
                            if (dcc.F0(str, null, null, false) != null) {
                                hashSet2.add(str);
                            }
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        runnable.run();
                        return;
                    case 1:
                        try {
                            String language = Resources.getSystem().getConfiguration().locale.getLanguage();
                            if (dcc.F0(language, null, null, false) != null) {
                                hashSet2.add(language);
                            }
                        } catch (Exception e2) {
                            mf4.g(e2, true);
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
                                        if (dcc.F0(locale, null, null, false) != null) {
                                            hashSet2.add(locale);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            mf4.g(e3, true);
                        }
                        runnable.run();
                        return;
                }
            }
        }, new u75(jn0Var, hashSet, (byte) 27));
    }

    public static void a0() {
        s = false;
        xi7.e1().edit().remove("translate_button_restricted_languages_changed").remove("translate_button_restricted_languages_version").remove("translate_button_restricted_languages").apply();
        Z(false);
    }

    public static HashSet c0() {
        if (!s) {
            HashSet hashSet = null;
            Set<String> stringSet = xi7.e1().getStringSet("translate_button_restricted_languages", null);
            if (stringSet != null) {
                hashSet = new HashSet(stringSet);
            }
            w = hashSet;
            s = true;
        }
        HashSet hashSet2 = w;
        if (hashSet2 == null) {
            HashSet hashSet3 = new HashSet(j2f.a(1));
            Collections.addAll(hashSet3, kh6.D0().B.f);
            w = hashSet3;
            return hashSet3;
        }
        return hashSet2;
    }

    public static void f0(HashSet hashSet, Boolean bool) {
        w = hashSet;
        s = true;
        SharedPreferences.Editor edit = xi7.e1().edit();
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
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    public final void b0() {
        this.h = ndc.n();
        String str = kh6.D0().B.f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.n);
        fdc fdcVar = null;
        int i = 0;
        while (i < this.h.size()) {
            fdc fdcVar2 = (fdc) this.h.get(i);
            if (TextUtils.equals(fdcVar2.a, str)) {
                arrayList2.remove(fdcVar2.a);
                this.h.remove(i);
                i--;
                fdcVar = fdcVar2;
            } else if (this.n.contains(fdcVar2.a)) {
                arrayList.add(fdcVar2);
                arrayList2.remove(fdcVar2.a);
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
        if (fdcVar != null) {
            this.h.add(0, fdcVar);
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
        this.simpleActionBar.setTitle(kh6.M0(2131751316, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 9));
        eua a = this.simpleActionBar.E().a(0, 2131232512);
        a.N();
        a.E0 = new z20(this, (byte) 21);
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        this.a = new f56(this, context, false, (byte) 1);
        this.c = new f56(this, context, true, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n54 n54Var = new n54(context, null);
        this.d = n54Var;
        n54Var.setText(kh6.M0(2131747837, null));
        this.d.c();
        this.d.setShowAtCenter(true);
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        this.b.setEmptyView(this.d);
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new ra6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        frameLayout.addView(this.d, k1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new lb9(this, (byte) 3));
        this.b.setOnScrollListener(new no7(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d0(int i, View view) {
        boolean z;
        fdc fdcVar;
        ArrayList arrayList;
        if (getParentActivity() != null && this.parentLayout != null && (view instanceof ltb)) {
            int i2 = 0;
            if (this.b.getAdapter() == this.c) {
                z = true;
            } else {
                z = false;
            }
            if (z && (arrayList = this.f) != null) {
                fdcVar = (fdc) arrayList.get(i);
            } else {
                int i3 = this.e;
                if (i3 >= 0 && i > i3) {
                    i--;
                }
                if (i >= 0 && i < this.h.size()) {
                    fdcVar = (fdc) this.h.get(i);
                } else {
                    fdcVar = null;
                }
            }
            if (fdcVar != null && fdcVar.a != null) {
                hh6 hh6Var = kh6.D0().B;
                String str = fdcVar.a;
                boolean contains = this.r.contains(str);
                HashSet hashSet = this.r;
                if (contains) {
                    Collection.EL.removeIf(hashSet, new d56(str, (byte) 2));
                } else {
                    hashSet.add(str);
                }
                if (this.r.size() == 1 && this.r.contains(hh6Var.f)) {
                    f0(null, null);
                } else {
                    f0(this.r, Boolean.TRUE);
                }
                if (z) {
                    int i4 = 0;
                    while (i2 < this.f.size()) {
                        if (TextUtils.equals(str, ((fdc) this.f.get(i2)).a)) {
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
                        if (TextUtils.equals(str, ((fdc) this.h.get(i2)).a)) {
                            e0(i5);
                        }
                        i2++;
                        i5++;
                    }
                }
                xi7.s1(this.currentAccount).l4.g();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.D4 && this.a != null) {
            b0();
            this.a.f();
        }
    }

    public final void e0(int i) {
        int b;
        mf9 adapter = this.b.getAdapter();
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            ig9 U = this.b.U(this.b.getChildAt(i2));
            if (U != null && (b = U.b()) != -1 && b == i) {
                adapter.t(U, i);
                return;
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        arrayList.add(new nxb(this.b, 0, new Class[]{u46.class}, new String[]{"checkImage"}, (Drawable[]) null, (mxb) null, nwb.Bi));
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
        kh6.D0().V0(this.currentAccount, true);
        dv7.e().b(this, dv7.D4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.e().n(this, dv7.D4);
    }

    @Override
    public final void onResume() {
        super.onResume();
        f56 f56Var = this.a;
        if (f56Var != null) {
            f56Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
