package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
public final class nic implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static nic w;
    public static nic x;
    public final View a;
    public final CharSequence b;
    public final int c;
    public final mic d = new Runnable(this) {
        public final nic b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            nic nicVar = this.b;
            switch (b) {
                case 0:
                    nicVar.c(false);
                    return;
                default:
                    nicVar.a();
                    return;
            }
        }
    };
    public final mic e = new Runnable(this) {
        public final nic b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            nic nicVar = this.b;
            switch (b) {
                case 0:
                    nicVar.c(false);
                    return;
                default:
                    nicVar.a();
                    return;
            }
        }
    };
    public int f;
    public int h;
    public oic n;
    public boolean r;
    public boolean s;

    public nic(View view, CharSequence charSequence) {
        int scaledTouchSlop;
        this.a = view;
        this.b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = n4d.a;
        if (Build.VERSION.SDK_INT >= 28) {
            scaledTouchSlop = hq.q(viewConfiguration);
        } else {
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop() / 2;
        }
        this.c = scaledTouchSlop;
        this.s = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(nic nicVar) {
        nic nicVar2 = w;
        if (nicVar2 != null) {
            nicVar2.a.removeCallbacks(nicVar2.d);
        }
        w = nicVar;
        if (nicVar != null) {
            nicVar.a.postDelayed(nicVar.d, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        nic nicVar = x;
        View view = this.a;
        if (nicVar == this) {
            x = null;
            oic oicVar = this.n;
            if (oicVar != null) {
                View view2 = (View) oicVar.c;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) oicVar.b).getSystemService("window")).removeView(view2);
                }
                this.n = null;
                this.s = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (w == this) {
            b(null);
        }
        view.removeCallbacks(this.e);
    }

    public final void c(boolean z) {
        int height;
        int i;
        int i2;
        int i3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        long longPressTimeout;
        long j;
        long j2;
        WeakHashMap weakHashMap = m4d.a;
        View view = this.a;
        if (!view.isAttachedToWindow()) {
            return;
        }
        b(null);
        nic nicVar = x;
        if (nicVar != null) {
            nicVar.a();
        }
        x = this;
        this.r = z;
        oic oicVar = new oic(view.getContext());
        View view2 = (View) oicVar.c;
        Context context = (Context) oicVar.b;
        this.n = oicVar;
        int i7 = this.f;
        int i8 = this.h;
        boolean z3 = this.r;
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) oicVar.e;
        if (view2.getParent() != null && view2.getParent() != null) {
            ((WindowManager) context.getSystemService("window")).removeView(view2);
        }
        ((TextView) oicVar.d).setText(this.b);
        int[] iArr = (int[]) oicVar.h;
        int[] iArr2 = (int[]) oicVar.g;
        Rect rect = (Rect) oicVar.f;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(2131165359);
        if (view.getWidth() < dimensionPixelOffset) {
            i7 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(2131165358);
            height = i8 + dimensionPixelOffset2;
            i = i8 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i = 0;
        }
        layoutParams.gravity = 49;
        Resources resources = context.getResources();
        if (z3) {
            i2 = 2131165362;
        } else {
            i2 = 2131165361;
        }
        int dimensionPixelOffset3 = resources.getDimensionPixelOffset(i2);
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
        int i9 = i7;
        if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
            Context context2 = view.getContext();
            while (true) {
                if (!(context2 instanceof ContextWrapper)) {
                    break;
                } else if (context2 instanceof Activity) {
                    rootView = ((Activity) context2).getWindow().getDecorView();
                    break;
                } else {
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
            }
        }
        if (rootView == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            i5 = 1;
        } else {
            rootView.getWindowVisibleDisplayFrame(rect);
            if (rect.left < 0 && rect.top < 0) {
                Resources resources2 = context.getResources();
                i5 = 1;
                i3 = i;
                z2 = z3;
                int identifier = resources2.getIdentifier("status_bar_height", "dimen", "android");
                if (identifier != 0) {
                    i6 = resources2.getDimensionPixelSize(identifier);
                } else {
                    i6 = 0;
                }
                DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
                i4 = 0;
                rect.set(0, i6, displayMetrics.widthPixels, displayMetrics.heightPixels);
            } else {
                i3 = i;
                z2 = z3;
                i4 = 0;
                i5 = 1;
            }
            rootView.getLocationOnScreen(iArr);
            view.getLocationOnScreen(iArr2);
            int i10 = iArr2[i4] - iArr[i4];
            iArr2[i4] = i10;
            iArr2[i5] = iArr2[i5] - iArr[i5];
            layoutParams.x = (i10 + i9) - (rootView.getWidth() / 2);
            view2.measure(i4, i4);
            int measuredHeight = view2.getMeasuredHeight();
            int i11 = iArr2[i5];
            int i12 = ((i11 + i3) - dimensionPixelOffset3) - measuredHeight;
            int i13 = i11 + height + dimensionPixelOffset3;
            if (z2) {
                if (i12 >= 0) {
                    layoutParams.y = i12;
                } else {
                    layoutParams.y = i13;
                }
            } else if (measuredHeight + i13 <= rect.height()) {
                layoutParams.y = i13;
            } else {
                layoutParams.y = i12;
            }
        }
        ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
        view.addOnAttachStateChangeListener(this);
        if (this.r) {
            j2 = 2500;
        } else {
            if ((view.getWindowSystemUiVisibility() & 1) == i5) {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j = 3000;
            } else {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j = 15000;
            }
            j2 = j - longPressTimeout;
        }
        mic micVar = this.e;
        view.removeCallbacks(micVar);
        view.postDelayed(micVar, j2);
    }

    @Override
    public final boolean onHover(android.view.View r4, android.view.MotionEvent r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nic.onHover(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean onLongClick(View view) {
        this.f = view.getWidth() / 2;
        this.h = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
    }
}
