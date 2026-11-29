package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class u47 extends dt3 {
    public final byte E;
    public g47 F;
    public h47 G;
    public final byte y;

    public u47(Context context, boolean z) {
        super(context, z);
        if (1 == t47.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        a47 a47Var;
        int i;
        h47 h47Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                a47Var = (a47) headerViewListAdapter.getWrappedAdapter();
            } else {
                a47Var = (a47) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < a47Var.getCount()) {
                h47Var = a47Var.getItem(i2);
            } else {
                h47Var = null;
            }
            h47 h47Var2 = this.G;
            if (h47Var2 != h47Var) {
                d47 d47Var = a47Var.a;
                if (h47Var2 != null) {
                    this.F.B(d47Var, h47Var2);
                }
                this.G = h47Var;
                if (h47Var != null) {
                    this.F.f0(d47Var, h47Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        a47 a47Var;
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
                    a47Var = (a47) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    a47Var = (a47) adapter;
                }
                a47Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(g47 g47Var) {
        this.F = g47Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
