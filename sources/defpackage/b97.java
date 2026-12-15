package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class b97 extends uu3 {
    public final byte E;
    public n87 F;
    public o87 G;
    public final byte y;

    public b97(Context context, boolean z) {
        super(context, z);
        if (1 == a97.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        h87 h87Var;
        int i;
        o87 o87Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                h87Var = (h87) headerViewListAdapter.getWrappedAdapter();
            } else {
                h87Var = (h87) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < h87Var.getCount()) {
                o87Var = h87Var.getItem(i2);
            } else {
                o87Var = null;
            }
            o87 o87Var2 = this.G;
            if (o87Var2 != o87Var) {
                k87 k87Var = h87Var.a;
                if (o87Var2 != null) {
                    this.F.j(k87Var, o87Var2);
                }
                this.G = o87Var;
                if (o87Var != null) {
                    this.F.t(k87Var, o87Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        h87 h87Var;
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
                    h87Var = (h87) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    h87Var = (h87) adapter;
                }
                h87Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(n87 n87Var) {
        this.F = n87Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
