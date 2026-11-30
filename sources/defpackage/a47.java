package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class a47 extends fs3 {
    public final byte E;
    public m37 F;
    public n37 G;
    public final byte y;

    public a47(Context context, boolean z) {
        super(context, z);
        if (1 == z37.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        g37 g37Var;
        int i;
        n37 n37Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                g37Var = (g37) headerViewListAdapter.getWrappedAdapter();
            } else {
                g37Var = (g37) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < g37Var.getCount()) {
                n37Var = g37Var.getItem(i2);
            } else {
                n37Var = null;
            }
            n37 n37Var2 = this.G;
            if (n37Var2 != n37Var) {
                j37 j37Var = g37Var.a;
                if (n37Var2 != null) {
                    this.F.C(j37Var, n37Var2);
                }
                this.G = n37Var;
                if (n37Var != null) {
                    this.F.k0(j37Var, n37Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        g37 g37Var;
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
                    g37Var = (g37) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    g37Var = (g37) adapter;
                }
                g37Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(m37 m37Var) {
        this.F = m37Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
