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
public final class tp4 extends ActionMode {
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
    public final rp4 p = new rp4(this, (byte) 0);
    public final rp4 q = new rp4(this, (byte) 1);
    public final dr4 r;
    public final sp4 s;

    public tp4(Context context, ActionMode.Callback2 callback2, View view, dr4 dr4Var) {
        this.a = context;
        this.b = callback2;
        PopupMenu popupMenu = new PopupMenu(context, null);
        Menu menu = popupMenu.getMenu();
        this.c = menu;
        setType(1);
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public final boolean onMenuItemClick(MenuItem menuItem) {
                tp4 tp4Var = tp4.this;
                return tp4Var.b.onActionItemClicked(tp4Var, menuItem);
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
        this.o = nm.M(20.0f);
        this.n = new Point();
        dr4Var.e = menu;
        dr4Var.g = new MenuItem.OnMenuItemClickListener() {
            @Override
            public final boolean onMenuItemClick(MenuItem menuItem) {
                tp4 tp4Var = tp4.this;
                return tp4Var.b.onActionItemClicked(tp4Var, menuItem);
            }
        };
        this.r = dr4Var;
        sp4 sp4Var = new sp4(dr4Var);
        this.s = sp4Var;
        sp4Var.b = false;
        sp4Var.c = false;
        sp4Var.d = false;
        sp4Var.e = true;
        sp4Var.f = true;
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
        sp4 sp4Var = this.s;
        Rect rect4 = this.f;
        if (a) {
            Rect rect5 = this.j;
            if (a(rect2, rect5)) {
                sp4Var.d = false;
                rect2.set(Math.max(rect2.left, rect5.left), Math.max(rect2.top, rect5.top), Math.min(rect2.right, rect5.right), Math.min(rect2.bottom, rect5.bottom + this.o));
                if (!rect2.equals(rect4)) {
                    rp4 rp4Var = this.p;
                    view.removeCallbacks(rp4Var);
                    sp4Var.getClass();
                    if (System.currentTimeMillis() - sp4Var.g > 500) {
                        sp4Var.c = true;
                    }
                    view.postDelayed(rp4Var, 50L);
                    dr4 dr4Var = this.r;
                    dr4Var.c.set(rect2);
                    if (dr4Var.b.e()) {
                        dr4Var.c();
                    }
                }
                sp4Var.a();
                rect4.set(rect2);
            }
        }
        sp4Var.d = true;
        rect2.setEmpty();
        sp4Var.a();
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
        dr4 dr4Var = this.r;
        dr4Var.a.removeOnLayoutChangeListener(dr4Var.l);
        br4 br4Var = dr4Var.b;
        if (!br4Var.F) {
            br4Var.G = false;
            br4Var.F = true;
            br4Var.x.cancel();
            br4Var.w.start();
            br4Var.D.setEmpty();
        }
        sp4 sp4Var = this.s;
        sp4Var.f = false;
        dr4 dr4Var2 = sp4Var.a;
        dr4Var2.a.removeOnLayoutChangeListener(dr4Var2.l);
        br4 br4Var2 = dr4Var2.b;
        if (!br4Var2.F) {
            br4Var2.G = false;
            br4Var2.F = true;
            br4Var2.x.cancel();
            br4Var2.w.start();
            br4Var2.D.setEmpty();
        }
        rp4 rp4Var = this.p;
        View view = this.m;
        view.removeCallbacks(rp4Var);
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
        rp4 rp4Var = this.q;
        view.removeCallbacks(rp4Var);
        if (min <= 0) {
            rp4Var.run();
            return;
        }
        sp4 sp4Var = this.s;
        sp4Var.b = true;
        sp4Var.a();
        view.postDelayed(rp4Var, min);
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
        sp4 sp4Var = this.s;
        sp4Var.e = z;
        sp4Var.a();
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
