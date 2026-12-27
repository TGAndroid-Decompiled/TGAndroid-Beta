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
public final class ar extends oq implements ff7, LayoutInflater.Factory2 {
    public static final x4b u0 = new x4b(0);
    public static final int[] v0 = {16842836};
    public static final boolean w0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView H;
    public PopupWindow I;
    public pq J;
    public jpe K;
    public final boolean L;
    public boolean M;
    public ViewGroup N;
    public TextView O;
    public View P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public zq[] Y;
    public zq Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final cr d;
    public boolean d0;
    public final Context e;
    public Configuration e0;
    public Window f;
    public final int f0;
    public int g0;
    public vq h;
    public int h0;
    public boolean i0;
    public wq j0;
    public wq k0;
    public boolean l0;
    public int m0;
    public a9f n;
    public final pq n0;
    public boolean o0;
    public Rect p0;
    public Rect q0;
    public CharSequence r;
    public bt r0;
    public ActionBarOverlayLayout s;
    public OnBackInvokedDispatcher s0;
    public OnBackInvokedCallback t0;
    public g4a w;
    public kb5 x;
    public i9 y;

    public ar(cr crVar, cr crVar2) {
        Context context = crVar.getContext();
        Window window = crVar.getWindow();
        this.K = null;
        this.L = true;
        this.f0 = -100;
        this.n0 = new pq(this, (byte) 0);
        this.e = context;
        this.d = crVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.f0 == -100) {
            String name = this.d.getClass().getName();
            x4b x4bVar = u0;
            Integer num = (Integer) x4bVar.get(name);
            if (num != null) {
                this.f0 = num.intValue();
                x4bVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        er.c();
    }

    @Override
    public final void a() {
        this.b0 = true;
        d(false);
        l();
        this.e0 = new Configuration(this.e.getResources().getConfiguration());
        this.c0 = true;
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
        if (this.W && i == 108) {
            return false;
        }
        if (this.S && i == 1) {
            this.S = false;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 5) {
                    if (i != 10) {
                        if (i != 108) {
                            if (i != 109) {
                                return this.f.requestFeature(i);
                            }
                            w();
                            this.T = true;
                            return true;
                        }
                        w();
                        this.S = true;
                        return true;
                    }
                    w();
                    this.U = true;
                    return true;
                }
                w();
                this.R = true;
                return true;
            }
            w();
            this.Q = true;
            return true;
        }
        w();
        this.W = true;
        return true;
    }

    public final boolean d(boolean z) {
        int i;
        char c;
        Object obj;
        boolean z2 = false;
        if (this.d0) {
            return false;
        }
        int i2 = this.f0;
        if (i2 == -100) {
            i2 = oq.a;
        }
        Context context = this.e;
        int i3 = -1;
        if (i2 != -100) {
            if (i2 != -1) {
                if (i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        if (i2 == 3) {
                            wq wqVar = this.k0;
                            if (wqVar == null) {
                                wqVar = new wq(this, context);
                                this.k0 = wqVar;
                            }
                            i3 = wqVar.e();
                        } else {
                            dld.b("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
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
        this.i0 = true;
        Configuration configuration2 = this.e0;
        if (configuration2 == null) {
            configuration2 = context.getResources().getConfiguration();
        }
        int i4 = configuration2.uiMode & 48;
        int i5 = configuration.uiMode & 48;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            sq.b(configuration2);
        } else {
            so6.b(rq.a(configuration2.locale));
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
                    if (!m5h.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            m5h.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        m5h.h = true;
                    }
                    Field field = m5h.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!m5h.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    m5h.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                m5h.b = true;
                            }
                            Field field2 = m5h.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                m5h.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!m5h.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            m5h.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        m5h.b = true;
                    }
                    Field field3 = m5h.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        m5h.a(obj2);
                    }
                }
            }
            int i7 = this.g0;
            if (i7 != 0) {
                context.setTheme(i7);
                context.getTheme().applyStyle(this.g0, true);
            }
            z2 = true;
        }
        if (i2 == 0) {
            n(context).l();
        } else {
            wq wqVar2 = this.j0;
            if (wqVar2 != null) {
                wqVar2.c();
            }
        }
        wq wqVar3 = this.k0;
        if (i2 == 3) {
            if (wqVar3 == null) {
                wqVar3 = new wq(this, context);
                this.k0 = wqVar3;
            }
            wqVar3.l();
        } else if (wqVar3 != null) {
            wqVar3.c();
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
            if (!(callback instanceof vq)) {
                vq vqVar = new vq(this, callback);
                this.h = vqVar;
                window.setCallback(vqVar);
                Context context = this.e;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, v0);
                if (obtainStyledAttributes.hasValue(0) && (resourceId = obtainStyledAttributes.getResourceId(0, 0)) != 0) {
                    er a = er.a();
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
                if (Build.VERSION.SDK_INT >= 33 && (onBackInvokedDispatcher = this.s0) == null) {
                    if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.t0) != null) {
                        uq.c(onBackInvokedDispatcher, onBackInvokedCallback);
                        this.t0 = null;
                    }
                    this.s0 = null;
                    x();
                    return;
                }
                return;
            }
            dld.b("AppCompat has already installed itself into the Window");
            return;
        }
        dld.b("AppCompat has already installed itself into the Window");
    }

    public final void f(int i, zq zqVar, hf7 hf7Var) {
        if (hf7Var == null) {
            if (zqVar == null && i >= 0) {
                zq[] zqVarArr = this.Y;
                if (i < zqVarArr.length) {
                    zqVar = zqVarArr[i];
                }
            }
            if (zqVar != null) {
                hf7Var = zqVar.h;
            }
        }
        if ((zqVar == null || zqVar.m) && !this.d0) {
            vq vqVar = this.h;
            Window.Callback callback = this.f.getCallback();
            vqVar.getClass();
            try {
                vqVar.d = true;
                callback.onPanelClosed(i, hf7Var);
            } finally {
                vqVar.d = false;
            }
        }
    }

    public final void g(hf7 hf7Var) {
        e9 e9Var;
        if (this.X) {
            return;
        }
        this.X = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((m1e) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
            e9Var.d();
            b9 b9Var = e9Var.N;
            if (b9Var != null && b9Var.b()) {
                b9Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            callback.onPanelClosed(108, hf7Var);
        }
        this.X = false;
    }

    public final void h(zq zqVar, boolean z) {
        yq yqVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        e9 e9Var;
        if (z && zqVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((m1e) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (e9Var = actionMenuView.N) != null && e9Var.f()) {
                g(zqVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && zqVar.m && (yqVar = zqVar.e) != null) {
            windowManager.removeView(yqVar);
            if (z) {
                f(zqVar.a, zqVar, null);
            }
        }
        zqVar.k = false;
        zqVar.l = false;
        zqVar.m = false;
        zqVar.f = null;
        zqVar.n = true;
        if (this.Z == zqVar) {
            this.Z = null;
        }
        if (zqVar.a == 0) {
            x();
        }
    }

    public final boolean i(android.view.KeyEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar.i(android.view.KeyEvent):boolean");
    }

    public final void j(int i) {
        zq o = o(i);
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
            zq o2 = o(0);
            o2.k = false;
            v(o2, null);
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        Context context;
        if (!this.M) {
            Context context2 = this.e;
            int[] iArr = lj9.j;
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
                this.V = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                l();
                this.f.getDecorView();
                LayoutInflater from = LayoutInflater.from(context2);
                if (!this.W) {
                    if (this.V) {
                        viewGroup = (ViewGroup) from.inflate(2131492876, (ViewGroup) null);
                        this.T = false;
                        this.S = false;
                    } else if (this.S) {
                        TypedValue typedValue = new TypedValue();
                        context2.getTheme().resolveAttribute(2130968585, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            context = new o13(context2, typedValue.resourceId);
                        } else {
                            context = context2;
                        }
                        viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(2131492887, (ViewGroup) null);
                        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(2131296413);
                        this.s = actionBarOverlayLayout;
                        actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
                        if (this.T) {
                            this.s.d(109);
                        }
                        if (this.Q) {
                            this.s.d(2);
                        }
                        if (this.R) {
                            this.s.d(5);
                        }
                    } else {
                        viewGroup = null;
                    }
                } else {
                    viewGroup = this.U ? (ViewGroup) from.inflate(2131492886, (ViewGroup) null) : (ViewGroup) from.inflate(2131492885, (ViewGroup) null);
                }
                if (viewGroup != null) {
                    xv6 xv6Var = new xv6(this);
                    WeakHashMap weakHashMap = sne.a;
                    kne.i(viewGroup, xv6Var);
                    if (this.s == null) {
                        this.O = (TextView) viewGroup.findViewById(2131296716);
                    }
                    Method method = ppe.a;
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
                    contentFrameLayout.setAttachListener(new mgf(this, (byte) 5));
                    this.N = viewGroup;
                    CharSequence charSequence = this.r;
                    if (!TextUtils.isEmpty(charSequence)) {
                        ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                        if (actionBarOverlayLayout2 != null) {
                            actionBarOverlayLayout2.setWindowTitle(charSequence);
                        } else {
                            a9f a9fVar = this.n;
                            if (a9fVar != null) {
                                m1e m1eVar = (m1e) a9fVar.e;
                                if (!m1eVar.g) {
                                    Toolbar toolbar = m1eVar.a;
                                    m1eVar.h = charSequence;
                                    if ((m1eVar.b & 8) != 0) {
                                        toolbar.setTitle(charSequence);
                                        if (m1eVar.g) {
                                            sne.m(toolbar.getRootView(), charSequence);
                                        }
                                    }
                                }
                            } else {
                                TextView textView = this.O;
                                if (textView != null) {
                                    textView.setText(charSequence);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.N.findViewById(16908290);
                    View decorView = this.f.getDecorView();
                    contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    WeakHashMap weakHashMap2 = sne.a;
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
                    this.M = true;
                    zq o = o(0);
                    if (!this.d0 && o.h == null) {
                        q(108);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.S + ", windowActionBarOverlay: " + this.T + ", android:windowIsFloating: " + this.V + ", windowActionModeOverlay: " + this.U + ", windowNoTitle: " + this.W + " }");
            }
            obtainStyledAttributes.recycle();
            dld.b("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void l() {
        if (this.f != null) {
            return;
        }
        dld.b("We have not been given a Window");
    }

    public final Context m() {
        Context context;
        a9f p = p();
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

    public final xq n(Context context) {
        wq wqVar = this.j0;
        if (wqVar == null) {
            sh8 sh8Var = sh8.e;
            if (sh8Var == null) {
                Context applicationContext = context.getApplicationContext();
                sh8Var = new sh8(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                sh8.e = sh8Var;
            }
            wqVar = new wq(this, sh8Var);
            this.j0 = wqVar;
        }
        return wqVar;
    }

    public final zq o(int i) {
        Object[] objArr = this.Y;
        if (objArr == null || objArr.length <= i) {
            zq[] zqVarArr = new zq[i + 1];
            if (objArr != null) {
                System.arraycopy(objArr, 0, zqVarArr, 0, objArr.length);
            }
            this.Y = zqVarArr;
            objArr = zqVarArr;
        }
        zq zqVar = objArr[i];
        if (zqVar == 0) {
            ?? obj = new Object();
            obj.a = i;
            obj.n = false;
            objArr[i] = obj;
            return obj;
        }
        return zqVar;
    }

    @Override
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public final a9f p() {
        a9f a9fVar;
        k();
        if (this.S && (a9fVar = this.n) == null) {
            cr crVar = this.d;
            if (g19.B(crVar)) {
                a9fVar = new a9f(crVar);
                this.n = a9fVar;
            }
            if (a9fVar != null) {
                a9fVar.c(this.o0);
            }
        }
        return this.n;
    }

    public final void q(int i) {
        this.m0 |= 1 << i;
        if (!this.l0) {
            View decorView = this.f.getDecorView();
            WeakHashMap weakHashMap = sne.a;
            decorView.postOnAnimation(this.n0);
            this.l0 = true;
        }
    }

    public final boolean r() {
        af3 af3Var;
        h1e h1eVar;
        lf7 lf7Var;
        boolean z = this.a0;
        this.a0 = false;
        zq o = o(0);
        if (o.m) {
            if (!z) {
                h(o, true);
                return true;
            }
        } else {
            i9 i9Var = this.y;
            if (i9Var != null) {
                i9Var.b();
                return true;
            }
            a9f p = p();
            if (p == null || (af3Var = p.e) == null || (h1eVar = ((m1e) af3Var).a.i0) == null || h1eVar.b == null) {
                return false;
            }
            h1e h1eVar2 = ((m1e) af3Var).a.i0;
            if (h1eVar2 == null) {
                lf7Var = null;
            } else {
                lf7Var = h1eVar2.b;
            }
            if (lf7Var != null) {
                lf7Var.collapseActionView();
            }
        }
        return true;
    }

    @Override
    public final boolean s(hf7 hf7Var, MenuItem menuItem) {
        int i;
        zq zqVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            hf7 k = hf7Var.k();
            zq[] zqVarArr = this.Y;
            if (zqVarArr != null) {
                i = zqVarArr.length;
            } else {
                i = 0;
            }
            int i2 = 0;
            while (true) {
                if (i2 < i) {
                    zqVar = zqVarArr[i2];
                    if (zqVar != null && zqVar.h == k) {
                        break;
                    }
                    i2++;
                } else {
                    zqVar = null;
                    break;
                }
            }
            if (zqVar != null) {
                return callback.onMenuItemSelected(zqVar.a, menuItem);
            }
        }
        return false;
    }

    public final void t(defpackage.zq r14, android.view.KeyEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar.t(zq, android.view.KeyEvent):void");
    }

    public final boolean u(zq zqVar, int i, KeyEvent keyEvent) {
        hf7 hf7Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((!zqVar.k && !v(zqVar, keyEvent)) || (hf7Var = zqVar.h) == null) {
            return false;
        }
        return hf7Var.performShortcut(i, keyEvent, 1);
    }

    @Override
    public final void u0(defpackage.hf7 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar.u0(hf7):void");
    }

    public final boolean v(defpackage.zq r13, android.view.KeyEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar.v(zq, android.view.KeyEvent):boolean");
    }

    public final void w() {
        if (!this.M) {
            return;
        }
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    public final void x() {
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.s0 != null && (o(0).m || this.y != null)) {
                z = true;
            }
            OnBackInvokedCallback onBackInvokedCallback = this.t0;
            if (z) {
                if (onBackInvokedCallback == null) {
                    this.t0 = uq.b(this.s0, this);
                }
            } else if (onBackInvokedCallback != null) {
                uq.c(this.s0, onBackInvokedCallback);
            }
        }
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
