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
public final class eo4 extends ActionMode {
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
    public final co4 p = new co4(this, (byte) 0);
    public final co4 q = new co4(this, (byte) 1);
    public final np4 r;
    public final do4 s;

    public eo4(Context context, ActionMode.Callback2 callback2, View view, np4 np4Var) {
        this.a = context;
        this.b = callback2;
        PopupMenu popupMenu = new PopupMenu(context, null);
        Menu menu = popupMenu.getMenu();
        this.c = menu;
        setType(1);
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public final boolean onMenuItemClick(MenuItem menuItem) {
                eo4 eo4Var = eo4.this;
                return eo4Var.b.onActionItemClicked(eo4Var, menuItem);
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
        this.o = pl.M(20.0f);
        this.n = new Point();
        np4Var.e = menu;
        np4Var.g = new MenuItem.OnMenuItemClickListener() {
            @Override
            public final boolean onMenuItemClick(MenuItem menuItem) {
                eo4 eo4Var = eo4.this;
                return eo4Var.b.onActionItemClicked(eo4Var, menuItem);
            }
        };
        this.r = np4Var;
        do4 do4Var = new do4(np4Var);
        this.s = do4Var;
        do4Var.b = false;
        do4Var.c = false;
        do4Var.d = false;
        do4Var.e = true;
        do4Var.f = true;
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
        do4 do4Var = this.s;
        Rect rect4 = this.f;
        if (a) {
            Rect rect5 = this.j;
            if (a(rect2, rect5)) {
                do4Var.d = false;
                rect2.set(Math.max(rect2.left, rect5.left), Math.max(rect2.top, rect5.top), Math.min(rect2.right, rect5.right), Math.min(rect2.bottom, rect5.bottom + this.o));
                if (!rect2.equals(rect4)) {
                    co4 co4Var = this.p;
                    view.removeCallbacks(co4Var);
                    do4Var.getClass();
                    if (System.currentTimeMillis() - do4Var.g > 500) {
                        do4Var.c = true;
                    }
                    view.postDelayed(co4Var, 50L);
                    np4 np4Var = this.r;
                    np4Var.c.set(rect2);
                    if (np4Var.b.e()) {
                        np4Var.c();
                    }
                }
                do4Var.a();
                rect4.set(rect2);
            }
        }
        do4Var.d = true;
        rect2.setEmpty();
        do4Var.a();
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
        np4 np4Var = this.r;
        np4Var.a.removeOnLayoutChangeListener(np4Var.l);
        lp4 lp4Var = np4Var.b;
        if (!lp4Var.F) {
            lp4Var.G = false;
            lp4Var.F = true;
            lp4Var.x.cancel();
            lp4Var.w.start();
            lp4Var.D.setEmpty();
        }
        do4 do4Var = this.s;
        do4Var.f = false;
        np4 np4Var2 = do4Var.a;
        np4Var2.a.removeOnLayoutChangeListener(np4Var2.l);
        lp4 lp4Var2 = np4Var2.b;
        if (!lp4Var2.F) {
            lp4Var2.G = false;
            lp4Var2.F = true;
            lp4Var2.x.cancel();
            lp4Var2.w.start();
            lp4Var2.D.setEmpty();
        }
        co4 co4Var = this.p;
        View view = this.m;
        view.removeCallbacks(co4Var);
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
        co4 co4Var = this.q;
        view.removeCallbacks(co4Var);
        if (min <= 0) {
            co4Var.run();
            return;
        }
        do4 do4Var = this.s;
        do4Var.b = true;
        do4Var.a();
        view.postDelayed(co4Var, min);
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
        do4 do4Var = this.s;
        do4Var.e = z;
        do4Var.a();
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
