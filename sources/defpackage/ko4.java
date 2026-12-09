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
public final class ko4 extends ActionMode {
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
    public final io4 p = new io4(this, (byte) 0);
    public final io4 q = new io4(this, (byte) 1);
    public final vp4 r;
    public final jo4 s;

    public ko4(Context context, ActionMode.Callback2 callback2, View view, vp4 vp4Var) {
        this.a = context;
        this.b = callback2;
        PopupMenu popupMenu = new PopupMenu(context, null);
        Menu menu = popupMenu.getMenu();
        this.c = menu;
        setType(1);
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public final boolean onMenuItemClick(MenuItem menuItem) {
                ko4 ko4Var = ko4.this;
                return ko4Var.b.onActionItemClicked(ko4Var, menuItem);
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
        this.o = bm.M(20.0f);
        this.n = new Point();
        vp4Var.e = menu;
        vp4Var.g = new MenuItem.OnMenuItemClickListener() {
            @Override
            public final boolean onMenuItemClick(MenuItem menuItem) {
                ko4 ko4Var = ko4.this;
                return ko4Var.b.onActionItemClicked(ko4Var, menuItem);
            }
        };
        this.r = vp4Var;
        jo4 jo4Var = new jo4(vp4Var);
        this.s = jo4Var;
        jo4Var.b = false;
        jo4Var.c = false;
        jo4Var.d = false;
        jo4Var.e = true;
        jo4Var.f = true;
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
        jo4 jo4Var = this.s;
        Rect rect4 = this.f;
        if (a) {
            Rect rect5 = this.j;
            if (a(rect2, rect5)) {
                jo4Var.d = false;
                rect2.set(Math.max(rect2.left, rect5.left), Math.max(rect2.top, rect5.top), Math.min(rect2.right, rect5.right), Math.min(rect2.bottom, rect5.bottom + this.o));
                if (!rect2.equals(rect4)) {
                    io4 io4Var = this.p;
                    view.removeCallbacks(io4Var);
                    jo4Var.getClass();
                    if (System.currentTimeMillis() - jo4Var.g > 500) {
                        jo4Var.c = true;
                    }
                    view.postDelayed(io4Var, 50L);
                    vp4 vp4Var = this.r;
                    vp4Var.c.set(rect2);
                    if (vp4Var.b.e()) {
                        vp4Var.c();
                    }
                }
                jo4Var.a();
                rect4.set(rect2);
            }
        }
        jo4Var.d = true;
        rect2.setEmpty();
        jo4Var.a();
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
        vp4 vp4Var = this.r;
        vp4Var.a.removeOnLayoutChangeListener(vp4Var.l);
        tp4 tp4Var = vp4Var.b;
        if (!tp4Var.F) {
            tp4Var.G = false;
            tp4Var.F = true;
            tp4Var.x.cancel();
            tp4Var.w.start();
            tp4Var.D.setEmpty();
        }
        jo4 jo4Var = this.s;
        jo4Var.f = false;
        vp4 vp4Var2 = jo4Var.a;
        vp4Var2.a.removeOnLayoutChangeListener(vp4Var2.l);
        tp4 tp4Var2 = vp4Var2.b;
        if (!tp4Var2.F) {
            tp4Var2.G = false;
            tp4Var2.F = true;
            tp4Var2.x.cancel();
            tp4Var2.w.start();
            tp4Var2.D.setEmpty();
        }
        io4 io4Var = this.p;
        View view = this.m;
        view.removeCallbacks(io4Var);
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
        io4 io4Var = this.q;
        view.removeCallbacks(io4Var);
        if (min <= 0) {
            io4Var.run();
            return;
        }
        jo4 jo4Var = this.s;
        jo4Var.b = true;
        jo4Var.a();
        view.postDelayed(io4Var, min);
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
        jo4 jo4Var = this.s;
        jo4Var.e = z;
        jo4Var.a();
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
