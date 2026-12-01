package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class a67 extends ct3 {
    public final byte E;
    public m57 F;
    public n57 G;
    public final byte y;

    public a67(Context context, boolean z) {
        super(context, z);
        if (1 == z57.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        g57 g57Var;
        int i;
        n57 n57Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                g57Var = (g57) headerViewListAdapter.getWrappedAdapter();
            } else {
                g57Var = (g57) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < g57Var.getCount()) {
                n57Var = g57Var.getItem(i2);
            } else {
                n57Var = null;
            }
            n57 n57Var2 = this.G;
            if (n57Var2 != n57Var) {
                j57 j57Var = g57Var.a;
                if (n57Var2 != null) {
                    this.F.g(j57Var, n57Var2);
                }
                this.G = n57Var;
                if (n57Var != null) {
                    this.F.o(j57Var, n57Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        g57 g57Var;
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
                    g57Var = (g57) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    g57Var = (g57) adapter;
                }
                g57Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(m57 m57Var) {
        this.F = m57Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
