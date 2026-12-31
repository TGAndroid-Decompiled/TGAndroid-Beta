package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Display;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.PopupMenu;
import java.util.Arrays;
public final class in4 extends ActionMode {
    public final Context a;
    public final ActionMode.Callback2 b;
    public final Menu c;
    public final Rect d;
    public final Rect e;
    public final Rect f;
    public final int[] g;
    public final int[] h;
    public final int[] i;
    public final Rect j;
    public final Rect k;
    public final Rect l;
    public final View m;
    public final Point n;
    public final int o;
    public final gn4 p = new gn4(this, (byte) 0);
    public final gn4 q = new gn4(this, (byte) 1);
    public final so4 r;
    public final hn4 s;

    public in4(Context context, ActionMode.Callback2 callback2, View view, so4 so4Var) {
        this.a = context;
        this.b = callback2;
        PopupMenu popupMenu = new PopupMenu(context, null);
        Menu menu = popupMenu.getMenu();
        this.c = menu;
        setType(1);
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public final boolean onMenuItemClick(MenuItem menuItem) {
                in4 in4Var = in4.this;
                return in4Var.b.onActionItemClicked(in4Var, menuItem);
            }
        });
        this.d = new Rect();
        this.e = new Rect();
        this.f = new Rect();
        int[] iArr = new int[2];
        this.g = iArr;
        this.h = new int[2];
        this.i = new int[2];
        this.j = new Rect();
        this.k = new Rect();
        this.l = new Rect();
        this.m = view;
        view.getLocationOnScreen(iArr);
        this.o = pm.M(20.0f);
        this.n = new Point();
        so4Var.e = menu;
        so4Var.g = new MenuItem.OnMenuItemClickListener() {
            @Override
            public final boolean onMenuItemClick(MenuItem menuItem) {
                in4 in4Var = in4.this;
                return in4Var.b.onActionItemClicked(in4Var, menuItem);
            }
        };
        this.r = so4Var;
        hn4 hn4Var = new hn4(so4Var);
        this.s = hn4Var;
        hn4Var.b = false;
        hn4Var.c = false;
        hn4Var.d = false;
        hn4Var.e = true;
        hn4Var.f = true;
    }

    public static boolean a(Rect rect, Rect rect2) {
        if (rect.left <= rect2.right && rect2.left <= rect.right && rect.top <= rect2.bottom && rect2.top <= rect.bottom) {
            return true;
        }
        return false;
    }

    public final void b() {
        Rect rect = this.d;
        Rect rect2 = this.e;
        rect2.set(rect);
        View view = this.m;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            parent.getChildVisibleRect(view, rect2, null);
            int[] iArr = this.i;
            rect2.offset(iArr[0], iArr[1]);
        } else {
            int[] iArr2 = this.g;
            rect2.offset(iArr2[0], iArr2[1]);
        }
        Display defaultDisplay = ((WindowManager) this.a.getSystemService(WindowManager.class)).getDefaultDisplay();
        Point point = this.n;
        defaultDisplay.getRealSize(point);
        int i = point.x;
        int i2 = point.y;
        Rect rect3 = this.l;
        rect3.set(0, 0, i, i2);
        boolean a = a(rect2, rect3);
        hn4 hn4Var = this.s;
        Rect rect4 = this.f;
        if (a) {
            Rect rect5 = this.j;
            if (a(rect2, rect5)) {
                hn4Var.d = false;
                rect2.set(Math.max(rect2.left, rect5.left), Math.max(rect2.top, rect5.top), Math.min(rect2.right, rect5.right), Math.min(rect2.bottom, rect5.bottom + this.o));
                if (!rect2.equals(rect4)) {
                    gn4 gn4Var = this.p;
                    view.removeCallbacks(gn4Var);
                    hn4Var.getClass();
                    if (System.currentTimeMillis() - hn4Var.g > 500) {
                        hn4Var.c = true;
                    }
                    view.postDelayed(gn4Var, 50L);
                    so4 so4Var = this.r;
                    so4Var.c.set(rect2);
                    if (so4Var.b.e()) {
                        so4Var.c();
                    }
                }
                hn4Var.a();
                rect4.set(rect2);
            }
        }
        hn4Var.d = true;
        rect2.setEmpty();
        hn4Var.a();
        rect4.set(rect2);
    }

    public final void c() {
        View view = this.m;
        int[] iArr = this.g;
        view.getLocationOnScreen(iArr);
        View rootView = view.getRootView();
        int[] iArr2 = this.i;
        rootView.getLocationOnScreen(iArr2);
        Rect rect = this.j;
        view.getGlobalVisibleRect(rect);
        rect.offset(iArr2[0], iArr2[1]);
        int[] iArr3 = this.h;
        boolean equals = Arrays.equals(iArr, iArr3);
        Rect rect2 = this.k;
        if (equals && rect.equals(rect2)) {
            return;
        }
        b();
        iArr3[0] = iArr[0];
        iArr3[1] = iArr[1];
        rect2.set(rect);
    }

    @Override
    public final void finish() {
        so4 so4Var = this.r;
        so4Var.a.removeOnLayoutChangeListener(so4Var.l);
        qo4 qo4Var = so4Var.b;
        if (!qo4Var.F) {
            qo4Var.G = false;
            qo4Var.F = true;
            qo4Var.x.cancel();
            qo4Var.w.start();
            qo4Var.D.setEmpty();
        }
        hn4 hn4Var = this.s;
        hn4Var.f = false;
        so4 so4Var2 = hn4Var.a;
        so4Var2.a.removeOnLayoutChangeListener(so4Var2.l);
        qo4 qo4Var2 = so4Var2.b;
        if (!qo4Var2.F) {
            qo4Var2.G = false;
            qo4Var2.F = true;
            qo4Var2.x.cancel();
            qo4Var2.w.start();
            qo4Var2.D.setEmpty();
        }
        gn4 gn4Var = this.p;
        View view = this.m;
        view.removeCallbacks(gn4Var);
        view.removeCallbacks(this.q);
        this.b.onDestroyActionMode(this);
    }

    @Override
    public final View getCustomView() {
        return null;
    }

    @Override
    public final Menu getMenu() {
        return this.c;
    }

    @Override
    public final MenuInflater getMenuInflater() {
        return new MenuInflater(this.a);
    }

    @Override
    public final CharSequence getSubtitle() {
        return null;
    }

    @Override
    public final CharSequence getTitle() {
        return null;
    }

    @Override
    public final void hide(long j) {
        if (j == -1) {
            j = ViewConfiguration.getDefaultActionModeHideDuration();
        }
        long min = Math.min(3000L, j);
        View view = this.m;
        gn4 gn4Var = this.q;
        view.removeCallbacks(gn4Var);
        if (min <= 0) {
            gn4Var.run();
            return;
        }
        hn4 hn4Var = this.s;
        hn4Var.b = true;
        hn4Var.a();
        view.postDelayed(gn4Var, min);
    }

    @Override
    public final void invalidate() {
        this.b.onPrepareActionMode(this, this.c);
        invalidateContentRect();
    }

    @Override
    public final void invalidateContentRect() {
        ActionMode.Callback2 callback2 = this.b;
        View view = this.m;
        Rect rect = this.d;
        callback2.onGetContentRect(this, view, rect);
        if (rect.left == 0 && rect.right == 0) {
            rect.left = 1;
            rect.right = 1;
        }
        b();
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        hn4 hn4Var = this.s;
        hn4Var.e = z;
        hn4Var.a();
    }

    @Override
    public final void setSubtitle(int i) {
    }

    @Override
    public final void setTitle(int i) {
    }

    @Override
    public final void setCustomView(View view) {
    }

    @Override
    public final void setSubtitle(CharSequence charSequence) {
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
    }
}
