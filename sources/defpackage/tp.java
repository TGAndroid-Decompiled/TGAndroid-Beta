package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
public final class tp extends hp implements s67, LayoutInflater.Factory2 {
    public static final kta r0 = new kta(0);
    public static final int[] s0 = {16842836};
    public static final boolean t0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView E;
    public PopupWindow F;
    public ip G;
    public xqc H;
    public final boolean I;
    public boolean J;
    public ViewGroup K;
    public TextView L;
    public View M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public sp[] V;
    public sp W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public Configuration b0;
    public final int c0;
    public final vp d;
    public int d0;
    public final Context e;
    public int e0;
    public Window f;
    public boolean f0;
    public pp g0;
    public op h;
    public pp h0;
    public boolean i0;
    public int j0;
    public final ip k0;
    public boolean l0;
    public Rect m0;
    public dad n;
    public Rect n0;
    public ur o0;
    public OnBackInvokedDispatcher p0;
    public OnBackInvokedCallback q0;
    public CharSequence r;
    public ActionBarOverlayLayout s;
    public bu9 w;
    public v35 x;
    public h9 y;

    public tp(vp vpVar, vp vpVar2) {
        Context context = vpVar.getContext();
        Window window = vpVar.getWindow();
        this.H = null;
        this.I = true;
        this.c0 = -100;
        this.k0 = new ip(this, (byte) 0);
        this.e = context;
        this.d = vpVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.c0 == -100) {
            String name = this.d.getClass().getName();
            kta ktaVar = r0;
            Integer num = (Integer) ktaVar.get(name);
            if (num != null) {
                this.c0 = num.intValue();
                ktaVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        xp.c();
    }

    @Override
    public final boolean B(u67 u67Var, MenuItem menuItem) {
        int i;
        sp spVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            u67 k = u67Var.k();
            sp[] spVarArr = this.V;
            if (spVarArr != null) {
                i = spVarArr.length;
            } else {
                i = 0;
            }
            int i2 = 0;
            while (true) {
                if (i2 < i) {
                    spVar = spVarArr[i2];
                    if (spVar != null && spVar.h == k) {
                        break;
                    }
                    i2++;
                } else {
                    spVar = null;
                    break;
                }
            }
            if (spVar != null) {
                return callback.onMenuItemSelected(spVar.a, menuItem);
            }
        }
        return false;
    }

    @Override
    public final void P1(defpackage.u67 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp.P1(u67):void");
    }

    @Override
    public final void a() {
        this.Y = true;
        d(false);
        l();
        this.b0 = new Configuration(this.e.getResources().getConfiguration());
        this.Z = true;
    }

    @Override
    public final boolean c(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.T && i == 108) {
            return false;
        }
        if (this.P && i == 1) {
            this.P = false;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 5) {
                    if (i != 10) {
                        if (i != 108) {
                            if (i != 109) {
                                return this.f.requestFeature(i);
                            }
                            v();
                            this.Q = true;
                            return true;
                        }
                        v();
                        this.P = true;
                        return true;
                    }
                    v();
                    this.R = true;
                    return true;
                }
                v();
                this.O = true;
                return true;
            }
            v();
            this.N = true;
            return true;
        }
        v();
        this.T = true;
        return true;
    }

    public final boolean d(boolean z) {
        int i;
        char c;
        Object obj;
        boolean z2 = false;
        if (this.a0) {
            return false;
        }
        int i2 = this.c0;
        if (i2 == -100) {
            i2 = hp.a;
        }
        Context context = this.e;
        int i3 = -1;
        if (i2 != -100) {
            if (i2 != -1) {
                if (i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        if (i2 == 3) {
                            pp ppVar = this.h0;
                            if (ppVar == null) {
                                ppVar = new pp(this, context);
                                this.h0 = ppVar;
                            }
                            i3 = ppVar.e();
                        } else {
                            fpb.c("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    i3 = n(context).e();
                }
            }
            i3 = i2;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                i = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
            } else {
                i = 32;
            }
        } else {
            i = 16;
        }
        Configuration configuration = new Configuration();
        configuration.fontScale = 0.0f;
        configuration.uiMode = i | (configuration.uiMode & (-49));
        this.f0 = true;
        Configuration configuration2 = this.b0;
        if (configuration2 == null) {
            configuration2 = context.getResources().getConfiguration();
        }
        int i4 = configuration2.uiMode & 48;
        int i5 = configuration.uiMode & 48;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            lp.b(configuration2);
        } else {
            hg6.b(kp.a(configuration2.locale));
        }
        if (i4 != i5) {
            c = 512;
        } else {
            c = 0;
        }
        if (c != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!e6f.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            e6f.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        e6f.h = true;
                    }
                    Field field = e6f.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!e6f.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    e6f.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                e6f.b = true;
                            }
                            Field field2 = e6f.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                e6f.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!e6f.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            e6f.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        e6f.b = true;
                    }
                    Field field3 = e6f.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        e6f.a(obj2);
                    }
                }
            }
            int i7 = this.d0;
            if (i7 != 0) {
                context.setTheme(i7);
                context.getTheme().applyStyle(this.d0, true);
            }
            z2 = true;
        }
        if (i2 == 0) {
            n(context).l();
        } else {
            pp ppVar2 = this.g0;
            if (ppVar2 != null) {
                ppVar2.c();
            }
        }
        pp ppVar3 = this.h0;
        if (i2 == 3) {
            if (ppVar3 == null) {
                ppVar3 = new pp(this, context);
                this.h0 = ppVar3;
            }
            ppVar3.l();
        } else if (ppVar3 != null) {
            ppVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof op)) {
                op opVar = new op(this, callback);
                this.h = opVar;
                window.setCallback(opVar);
                Context context = this.e;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, s0);
                if (obtainStyledAttributes.hasValue(0) && (resourceId = obtainStyledAttributes.getResourceId(0, 0)) != 0) {
                    xp a = xp.a();
                    synchronized (a) {
                        drawable = a.a.f(resourceId, context, true);
                    }
                } else {
                    drawable = null;
                }
                if (drawable != null) {
                    window.setBackgroundDrawable(drawable);
                }
                obtainStyledAttributes.recycle();
                this.f = window;
                if (Build.VERSION.SDK_INT >= 33 && (onBackInvokedDispatcher = this.p0) == null) {
                    if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.q0) != null) {
                        np.c(onBackInvokedDispatcher, onBackInvokedCallback);
                        this.q0 = null;
                    }
                    this.p0 = null;
                    w();
                    return;
                }
                return;
            }
            fpb.c("AppCompat has already installed itself into the Window");
            return;
        }
        fpb.c("AppCompat has already installed itself into the Window");
    }

    public final void f(int i, sp spVar, u67 u67Var) {
        if (u67Var == null) {
            if (spVar == null && i >= 0) {
                sp[] spVarArr = this.V;
                if (i < spVarArr.length) {
                    spVar = spVarArr[i];
                }
            }
            if (spVar != null) {
                u67Var = spVar.h;
            }
        }
        if ((spVar == null || spVar.m) && !this.a0) {
            op opVar = this.h;
            Window.Callback callback = this.f.getCallback();
            opVar.getClass();
            try {
                opVar.d = true;
                callback.onPanelClosed(i, u67Var);
            } finally {
                opVar.d = false;
            }
        }
    }

    public final void g(u67 u67Var) {
        d9 d9Var;
        if (this.U) {
            return;
        }
        this.U = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((e5c) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (d9Var = actionMenuView.K) != null) {
            d9Var.d();
            a9 a9Var = d9Var.K;
            if (a9Var != null && a9Var.b()) {
                a9Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            callback.onPanelClosed(108, u67Var);
        }
        this.U = false;
    }

    public final void h(sp spVar, boolean z) {
        rp rpVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        d9 d9Var;
        if (z && spVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((e5c) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (d9Var = actionMenuView.K) != null && d9Var.g()) {
                g(spVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && spVar.m && (rpVar = spVar.e) != null) {
            windowManager.removeView(rpVar);
            if (z) {
                f(spVar.a, spVar, null);
            }
        }
        spVar.k = false;
        spVar.l = false;
        spVar.m = false;
        spVar.f = null;
        spVar.n = true;
        if (this.W == spVar) {
            this.W = null;
        }
        if (spVar.a == 0) {
            w();
        }
    }

    public final boolean i(android.view.KeyEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp.i(android.view.KeyEvent):boolean");
    }

    public final void j(int i) {
        sp o = o(i);
        if (o.h != null) {
            Bundle bundle = new Bundle();
            o.h.t(bundle);
            if (bundle.size() > 0) {
                o.p = bundle;
            }
            o.h.w();
            o.h.clear();
        }
        o.o = true;
        o.n = true;
        if ((i == 108 || i == 0) && this.s != null) {
            sp o2 = o(0);
            o2.k = false;
            u(o2, null);
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        Context context;
        if (!this.J) {
            Context context2 = this.e;
            int[] iArr = y89.j;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            if (obtainStyledAttributes.hasValue(117)) {
                if (obtainStyledAttributes.getBoolean(126, false)) {
                    c(1);
                } else if (obtainStyledAttributes.getBoolean(117, false)) {
                    c(108);
                }
                if (obtainStyledAttributes.getBoolean(118, false)) {
                    c(109);
                }
                if (obtainStyledAttributes.getBoolean(119, false)) {
                    c(10);
                }
                this.S = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                l();
                this.f.getDecorView();
                LayoutInflater from = LayoutInflater.from(context2);
                if (!this.T) {
                    if (this.S) {
                        viewGroup = (ViewGroup) from.inflate(2131492876, (ViewGroup) null);
                        this.Q = false;
                        this.P = false;
                    } else if (this.P) {
                        TypedValue typedValue = new TypedValue();
                        context2.getTheme().resolveAttribute(2130968585, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            context = new az2(context2, typedValue.resourceId);
                        } else {
                            context = context2;
                        }
                        viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(2131492887, (ViewGroup) null);
                        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(2131296413);
                        this.s = actionBarOverlayLayout;
                        actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
                        if (this.Q) {
                            this.s.d(109);
                        }
                        if (this.N) {
                            this.s.d(2);
                        }
                        if (this.O) {
                            this.s.d(5);
                        }
                    } else {
                        viewGroup = null;
                    }
                } else {
                    viewGroup = this.R ? (ViewGroup) from.inflate(2131492886, (ViewGroup) null) : (ViewGroup) from.inflate(2131492885, (ViewGroup) null);
                }
                if (viewGroup != null) {
                    in6 in6Var = new in6(this);
                    WeakHashMap weakHashMap = gpc.a;
                    yoc.i(viewGroup, in6Var);
                    if (this.s == null) {
                        this.L = (TextView) viewGroup.findViewById(2131296716);
                    }
                    Method method = drc.a;
                    try {
                        Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
                        if (!method2.isAccessible()) {
                            method2.setAccessible(true);
                        }
                        method2.invoke(viewGroup, null);
                    } catch (IllegalAccessException e) {
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
                    } catch (NoSuchMethodException unused) {
                        Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
                    } catch (InvocationTargetException e2) {
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(2131296306);
                    ViewGroup viewGroup2 = (ViewGroup) this.f.findViewById(16908290);
                    if (viewGroup2 != null) {
                        while (viewGroup2.getChildCount() > 0) {
                            View childAt = viewGroup2.getChildAt(0);
                            viewGroup2.removeViewAt(0);
                            contentFrameLayout.addView(childAt);
                        }
                        viewGroup2.setId(-1);
                        contentFrameLayout.setId(16908290);
                        if (viewGroup2 instanceof FrameLayout) {
                            ((FrameLayout) viewGroup2).setForeground(null);
                        }
                    }
                    this.f.setContentView(viewGroup);
                    contentFrameLayout.setAttachListener(new mhd(this));
                    this.K = viewGroup;
                    CharSequence charSequence = this.r;
                    if (!TextUtils.isEmpty(charSequence)) {
                        ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                        if (actionBarOverlayLayout2 != null) {
                            actionBarOverlayLayout2.setWindowTitle(charSequence);
                        } else {
                            dad dadVar = this.n;
                            if (dadVar != null) {
                                e5c e5cVar = (e5c) dadVar.e;
                                if (!e5cVar.g) {
                                    Toolbar toolbar = e5cVar.a;
                                    e5cVar.h = charSequence;
                                    if ((e5cVar.b & 8) != 0) {
                                        toolbar.setTitle(charSequence);
                                        if (e5cVar.g) {
                                            gpc.m(toolbar.getRootView(), charSequence);
                                        }
                                    }
                                }
                            } else {
                                TextView textView = this.L;
                                if (textView != null) {
                                    textView.setText(charSequence);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.K.findViewById(16908290);
                    View decorView = this.f.getDecorView();
                    contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    WeakHashMap weakHashMap2 = gpc.a;
                    if (contentFrameLayout2.isLaidOut()) {
                        contentFrameLayout2.requestLayout();
                    }
                    TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(iArr);
                    obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
                    obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
                    if (obtainStyledAttributes2.hasValue(122)) {
                        obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(123)) {
                        obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
                    }
                    if (obtainStyledAttributes2.hasValue(120)) {
                        obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(121)) {
                        obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.J = true;
                    sp o = o(0);
                    if (!this.a0 && o.h == null) {
                        q(108);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.P + ", windowActionBarOverlay: " + this.Q + ", android:windowIsFloating: " + this.S + ", windowActionModeOverlay: " + this.R + ", windowNoTitle: " + this.T + " }");
            }
            obtainStyledAttributes.recycle();
            fpb.c("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void l() {
        if (this.f != null) {
            return;
        }
        fpb.c("We have not been given a Window");
    }

    public final Context m() {
        Context context;
        dad p = p();
        if (p != null) {
            if (p.b == null) {
                TypedValue typedValue = new TypedValue();
                p.a.getTheme().resolveAttribute(2130968586, typedValue, true);
                int i = typedValue.resourceId;
                if (i != 0) {
                    p.b = new ContextThemeWrapper(p.a, i);
                } else {
                    p.b = p.a;
                }
            }
            context = p.b;
        } else {
            context = null;
        }
        if (context == null) {
            return this.e;
        }
        return context;
    }

    public final qp n(Context context) {
        pp ppVar = this.g0;
        if (ppVar == null) {
            ou9 ou9Var = ou9.e;
            if (ou9Var == null) {
                Context applicationContext = context.getApplicationContext();
                ou9Var = new ou9(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                ou9.e = ou9Var;
            }
            ppVar = new pp(this, ou9Var);
            this.g0 = ppVar;
        }
        return ppVar;
    }

    public final sp o(int i) {
        Object[] objArr = this.V;
        if (objArr == null || objArr.length <= i) {
            sp[] spVarArr = new sp[i + 1];
            if (objArr != null) {
                System.arraycopy(objArr, 0, spVarArr, 0, objArr.length);
            }
            this.V = spVarArr;
            objArr = spVarArr;
        }
        sp spVar = objArr[i];
        if (spVar == 0) {
            ?? obj = new Object();
            obj.a = i;
            obj.n = false;
            objArr[i] = obj;
            return obj;
        }
        return spVar;
    }

    @Override
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public final dad p() {
        dad dadVar;
        k();
        if (this.P && (dadVar = this.n) == null) {
            vp vpVar = this.d;
            if (er8.A(vpVar)) {
                dadVar = new dad(vpVar);
                this.n = dadVar;
            }
            if (dadVar != null) {
                dadVar.c(this.l0);
            }
        }
        return this.n;
    }

    public final void q(int i) {
        this.j0 |= 1 << i;
        if (!this.i0) {
            View decorView = this.f.getDecorView();
            WeakHashMap weakHashMap = gpc.a;
            decorView.postOnAnimation(this.k0);
            this.i0 = true;
        }
    }

    public final boolean r() {
        dc3 dc3Var;
        z4c z4cVar;
        y67 y67Var;
        boolean z = this.X;
        this.X = false;
        sp o = o(0);
        if (o.m) {
            if (!z) {
                h(o, true);
                return true;
            }
        } else {
            h9 h9Var = this.y;
            if (h9Var != null) {
                h9Var.b();
                return true;
            }
            dad p = p();
            if (p == null || (dc3Var = p.e) == null || (z4cVar = ((e5c) dc3Var).a.f0) == null || z4cVar.b == null) {
                return false;
            }
            z4c z4cVar2 = ((e5c) dc3Var).a.f0;
            if (z4cVar2 == null) {
                y67Var = null;
            } else {
                y67Var = z4cVar2.b;
            }
            if (y67Var != null) {
                y67Var.collapseActionView();
            }
        }
        return true;
    }

    public final void s(defpackage.sp r14, android.view.KeyEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp.s(sp, android.view.KeyEvent):void");
    }

    public final boolean t(sp spVar, int i, KeyEvent keyEvent) {
        u67 u67Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((!spVar.k && !u(spVar, keyEvent)) || (u67Var = spVar.h) == null) {
            return false;
        }
        return u67Var.performShortcut(i, keyEvent, 1);
    }

    public final boolean u(defpackage.sp r13, android.view.KeyEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp.u(sp, android.view.KeyEvent):boolean");
    }

    public final void v() {
        if (!this.J) {
            return;
        }
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    public final void w() {
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.p0 != null && (o(0).m || this.y != null)) {
                z = true;
            }
            OnBackInvokedCallback onBackInvokedCallback = this.q0;
            if (z) {
                if (onBackInvokedCallback == null) {
                    this.q0 = np.b(this.p0, this);
                }
            } else if (onBackInvokedCallback != null) {
                np.c(this.p0, onBackInvokedCallback);
            }
        }
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
