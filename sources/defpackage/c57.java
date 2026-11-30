package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class c57 extends is3 {
    public final byte E;
    public o47 F;
    public p47 G;
    public final byte y;

    public c57(Context context, boolean z) {
        super(context, z);
        if (1 == b57.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        i47 i47Var;
        int i;
        p47 p47Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                i47Var = (i47) headerViewListAdapter.getWrappedAdapter();
            } else {
                i47Var = (i47) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < i47Var.getCount()) {
                p47Var = i47Var.getItem(i2);
            } else {
                p47Var = null;
            }
            p47 p47Var2 = this.G;
            if (p47Var2 != p47Var) {
                l47 l47Var = i47Var.a;
                if (p47Var2 != null) {
                    this.F.B(l47Var, p47Var2);
                }
                this.G = p47Var;
                if (p47Var != null) {
                    this.F.f0(l47Var, p47Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        i47 i47Var;
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null) {
            if (i == this.y) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (i == this.E) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    i47Var = (i47) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    i47Var = (i47) adapter;
                }
                i47Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(o47 o47Var) {
        this.F = o47Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
