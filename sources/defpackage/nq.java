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
public final class nq extends bq implements n97, LayoutInflater.Factory2 {
    public static final qva u0 = new qva(0);
    public static final int[] v0 = {16842836};
    public static final boolean w0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView H;
    public PopupWindow I;
    public cq J;
    public ujf K;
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
    public mq[] Y;
    public mq Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final pq d;
    public boolean d0;
    public final Context e;
    public Configuration e0;
    public Window f;
    public final int f0;
    public int g0;
    public iq h;
    public int h0;
    public boolean i0;
    public jq j0;
    public jq k0;
    public boolean l0;
    public int m0;
    public e3g n;
    public final cq n0;
    public boolean o0;
    public Rect p0;
    public Rect q0;
    public CharSequence r;
    public os r0;
    public ActionBarOverlayLayout s;
    public OnBackInvokedDispatcher s0;
    public OnBackInvokedCallback t0;
    public sw9 w;
    public j75 x;
    public g9 y;

    public nq(pq pqVar, pq pqVar2) {
        Context context = pqVar.getContext();
        Window window = pqVar.getWindow();
        this.K = null;
        this.L = true;
        this.f0 = -100;
        this.n0 = new cq(this, (byte) 0);
        this.e = context;
        this.d = pqVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.f0 == -100) {
            String name = this.d.getClass().getName();
            qva qvaVar = u0;
            Integer num = (Integer) qvaVar.get(name);
            if (num != null) {
                this.f0 = num.intValue();
                qvaVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        rq.c();
    }

    @Override
    public final void a() {
        this.b0 = true;
        d(false);
        m();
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
                            x();
                            this.T = true;
                            return true;
                        }
                        x();
                        this.S = true;
                        return true;
                    }
                    x();
                    this.U = true;
                    return true;
                }
                x();
                this.R = true;
                return true;
            }
            x();
            this.Q = true;
            return true;
        }
        x();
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
            i2 = bq.a;
        }
        Context context = this.e;
        int i3 = -1;
        if (i2 != -100) {
            if (i2 != -1) {
                if (i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        if (i2 == 3) {
                            jq jqVar = this.k0;
                            if (jqVar == null) {
                                jqVar = new jq(this, context);
                                this.k0 = jqVar;
                            }
                            i3 = jqVar.e();
                        } else {
                            rfe.b("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    i3 = p(context).e();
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
            fq.b(configuration2);
        } else {
            hj6.b(eq.a(configuration2.locale));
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
                    if (!uzh.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            uzh.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        uzh.h = true;
                    }
                    Field field = uzh.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!uzh.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    uzh.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                uzh.b = true;
                            }
                            Field field2 = uzh.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                uzh.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!uzh.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            uzh.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        uzh.b = true;
                    }
                    Field field3 = uzh.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        uzh.a(obj2);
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
            p(context).l();
        } else {
            jq jqVar2 = this.j0;
            if (jqVar2 != null) {
                jqVar2.c();
            }
        }
        jq jqVar3 = this.k0;
        if (i2 == 3) {
            if (jqVar3 == null) {
                jqVar3 = new jq(this, context);
                this.k0 = jqVar3;
            }
            jqVar3.l();
        } else if (jqVar3 != null) {
            jqVar3.c();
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
            if (!(callback instanceof iq)) {
                iq iqVar = new iq(this, callback);
                this.h = iqVar;
                window.setCallback(iqVar);
                Context context = this.e;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, v0);
                if (obtainStyledAttributes.hasValue(0) && (resourceId = obtainStyledAttributes.getResourceId(0, 0)) != 0) {
                    rq a = rq.a();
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
                        hq.c(onBackInvokedDispatcher, onBackInvokedCallback);
                        this.t0 = null;
                    }
                    this.s0 = null;
                    y();
                    return;
                }
                return;
            }
            rfe.b("AppCompat has already installed itself into the Window");
            return;
        }
        rfe.b("AppCompat has already installed itself into the Window");
    }

    public final void f(int i, mq mqVar, p97 p97Var) {
        if (p97Var == null) {
            if (mqVar == null && i >= 0) {
                mq[] mqVarArr = this.Y;
                if (i < mqVarArr.length) {
                    mqVar = mqVarArr[i];
                }
            }
            if (mqVar != null) {
                p97Var = mqVar.h;
            }
        }
        if ((mqVar == null || mqVar.m) && !this.d0) {
            iq iqVar = this.h;
            Window.Callback callback = this.f.getCallback();
            iqVar.getClass();
            try {
                iqVar.d = true;
                callback.onPanelClosed(i, p97Var);
            } finally {
                iqVar.d = false;
            }
        }
    }

    public final void g(p97 p97Var) {
        c9 c9Var;
        if (this.X) {
            return;
        }
        this.X = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((nve) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (c9Var = actionMenuView.N) != null) {
            c9Var.f();
            z8 z8Var = c9Var.N;
            if (z8Var != null && z8Var.b()) {
                z8Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            callback.onPanelClosed(108, p97Var);
        }
        this.X = false;
    }

    public final void h(mq mqVar, boolean z) {
        lq lqVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        c9 c9Var;
        if (z && mqVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((nve) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (c9Var = actionMenuView.N) != null && c9Var.g()) {
                g(mqVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && mqVar.m && (lqVar = mqVar.e) != null) {
            windowManager.removeView(lqVar);
            if (z) {
                f(mqVar.a, mqVar, null);
            }
        }
        mqVar.k = false;
        mqVar.l = false;
        mqVar.m = false;
        mqVar.f = null;
        mqVar.n = true;
        if (this.Z == mqVar) {
            this.Z = null;
        }
        if (mqVar.a == 0) {
            y();
        }
    }

    public final boolean i(android.view.KeyEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nq.i(android.view.KeyEvent):boolean");
    }

    @Override
    public final boolean j(p97 p97Var, MenuItem menuItem) {
        int i;
        mq mqVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            p97 k = p97Var.k();
            mq[] mqVarArr = this.Y;
            if (mqVarArr != null) {
                i = mqVarArr.length;
            } else {
                i = 0;
            }
            int i2 = 0;
            while (true) {
                if (i2 < i) {
                    mqVar = mqVarArr[i2];
                    if (mqVar != null && mqVar.h == k) {
                        break;
                    }
                    i2++;
                } else {
                    mqVar = null;
                    break;
                }
            }
            if (mqVar != null) {
                return callback.onMenuItemSelected(mqVar.a, menuItem);
            }
        }
        return false;
    }

    public final void k(int i) {
        mq q = q(i);
        if (q.h != null) {
            Bundle bundle = new Bundle();
            q.h.t(bundle);
            if (bundle.size() > 0) {
                q.p = bundle;
            }
            q.h.w();
            q.h.clear();
        }
        q.o = true;
        q.n = true;
        if ((i == 108 || i == 0) && this.s != null) {
            mq q2 = q(0);
            q2.k = false;
            w(q2, null);
        }
    }

    public final void l() {
        ViewGroup viewGroup;
        Context context;
        if (!this.M) {
            Context context2 = this.e;
            int[] iArr = dc9.j;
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
                m();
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
                            context = new vy2(context2, typedValue.resourceId);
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
                    kq6 kq6Var = new kq6(this, (byte) 3);
                    WeakHashMap weakHashMap = cif.a;
                    uhf.i(viewGroup, kq6Var);
                    if (this.s == null) {
                        this.O = (TextView) viewGroup.findViewById(2131296716);
                    }
                    Method method = akf.a;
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
                    contentFrameLayout.setAttachListener(new oag(this));
                    this.N = viewGroup;
                    CharSequence charSequence = this.r;
                    if (!TextUtils.isEmpty(charSequence)) {
                        ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                        if (actionBarOverlayLayout2 != null) {
                            actionBarOverlayLayout2.setWindowTitle(charSequence);
                        } else {
                            e3g e3gVar = this.n;
                            if (e3gVar != null) {
                                nve nveVar = (nve) e3gVar.e;
                                if (!nveVar.g) {
                                    Toolbar toolbar = nveVar.a;
                                    nveVar.h = charSequence;
                                    if ((nveVar.b & 8) != 0) {
                                        toolbar.setTitle(charSequence);
                                        if (nveVar.g) {
                                            cif.m(toolbar.getRootView(), charSequence);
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
                    WeakHashMap weakHashMap2 = cif.a;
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
                    mq q = q(0);
                    if (!this.d0 && q.h == null) {
                        s(108);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.S + ", windowActionBarOverlay: " + this.T + ", android:windowIsFloating: " + this.V + ", windowActionModeOverlay: " + this.U + ", windowNoTitle: " + this.W + " }");
            }
            obtainStyledAttributes.recycle();
            rfe.b("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void m() {
        if (this.f != null) {
            return;
        }
        rfe.b("We have not been given a Window");
    }

    @Override
    public final void n(defpackage.p97 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nq.n(p97):void");
    }

    public final Context o() {
        Context context;
        e3g r = r();
        if (r != null) {
            if (r.b == null) {
                TypedValue typedValue = new TypedValue();
                r.a.getTheme().resolveAttribute(2130968586, typedValue, true);
                int i = typedValue.resourceId;
                if (i != 0) {
                    r.b = new ContextThemeWrapper(r.a, i);
                } else {
                    r.b = r.a;
                }
            }
            context = r.b;
        } else {
            context = null;
        }
        if (context == null) {
            return this.e;
        }
        return context;
    }

    @Override
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nq.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public final kq p(Context context) {
        jq jqVar = this.j0;
        if (jqVar == null) {
            cc7 cc7Var = cc7.e;
            if (cc7Var == null) {
                Context applicationContext = context.getApplicationContext();
                cc7Var = new cc7(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                cc7.e = cc7Var;
            }
            jqVar = new jq(this, cc7Var);
            this.j0 = jqVar;
        }
        return jqVar;
    }

    public final mq q(int i) {
        Object[] objArr = this.Y;
        if (objArr == null || objArr.length <= i) {
            mq[] mqVarArr = new mq[i + 1];
            if (objArr != null) {
                System.arraycopy(objArr, 0, mqVarArr, 0, objArr.length);
            }
            this.Y = mqVarArr;
            objArr = mqVarArr;
        }
        mq mqVar = objArr[i];
        if (mqVar == 0) {
            ?? obj = new Object();
            obj.a = i;
            obj.n = false;
            objArr[i] = obj;
            return obj;
        }
        return mqVar;
    }

    public final e3g r() {
        e3g e3gVar;
        l();
        if (this.S && (e3gVar = this.n) == null) {
            pq pqVar = this.d;
            if (nu8.B(pqVar)) {
                e3gVar = new e3g(pqVar);
                this.n = e3gVar;
            }
            if (e3gVar != null) {
                e3gVar.c(this.o0);
            }
        }
        return this.n;
    }

    public final void s(int i) {
        this.m0 |= 1 << i;
        if (!this.l0) {
            View decorView = this.f.getDecorView();
            WeakHashMap weakHashMap = cif.a;
            decorView.postOnAnimation(this.n0);
            this.l0 = true;
        }
    }

    public final boolean t() {
        ec3 ec3Var;
        ive iveVar;
        t97 t97Var;
        boolean z = this.a0;
        this.a0 = false;
        mq q = q(0);
        if (q.m) {
            if (!z) {
                h(q, true);
                return true;
            }
        } else {
            g9 g9Var = this.y;
            if (g9Var != null) {
                g9Var.b();
                return true;
            }
            e3g r = r();
            if (r == null || (ec3Var = r.e) == null || (iveVar = ((nve) ec3Var).a.i0) == null || iveVar.b == null) {
                return false;
            }
            ive iveVar2 = ((nve) ec3Var).a.i0;
            if (iveVar2 == null) {
                t97Var = null;
            } else {
                t97Var = iveVar2.b;
            }
            if (t97Var != null) {
                t97Var.collapseActionView();
            }
        }
        return true;
    }

    public final void u(defpackage.mq r14, android.view.KeyEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nq.u(mq, android.view.KeyEvent):void");
    }

    public final boolean v(mq mqVar, int i, KeyEvent keyEvent) {
        p97 p97Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((!mqVar.k && !w(mqVar, keyEvent)) || (p97Var = mqVar.h) == null) {
            return false;
        }
        return p97Var.performShortcut(i, keyEvent, 1);
    }

    public final boolean w(defpackage.mq r13, android.view.KeyEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nq.w(mq, android.view.KeyEvent):boolean");
    }

    public final void x() {
        if (!this.M) {
            return;
        }
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    public final void y() {
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.s0 != null && (q(0).m || this.y != null)) {
                z = true;
            }
            OnBackInvokedCallback onBackInvokedCallback = this.t0;
            if (z) {
                if (onBackInvokedCallback == null) {
                    this.t0 = hq.b(this.s0, this);
                }
            } else if (onBackInvokedCallback != null) {
                hq.c(this.s0, onBackInvokedCallback);
            }
        }
    }

    @Override
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
