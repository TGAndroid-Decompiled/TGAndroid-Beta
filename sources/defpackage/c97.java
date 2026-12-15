package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class c97 extends vu3 {
    public final byte E;
    public o87 F;
    public p87 G;
    public final byte y;

    public c97(Context context, boolean z) {
        super(context, z);
        if (1 == b97.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        i87 i87Var;
        int i;
        p87 p87Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                i87Var = (i87) headerViewListAdapter.getWrappedAdapter();
            } else {
                i87Var = (i87) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < i87Var.getCount()) {
                p87Var = i87Var.getItem(i2);
            } else {
                p87Var = null;
            }
            p87 p87Var2 = this.G;
            if (p87Var2 != p87Var) {
                l87 l87Var = i87Var.a;
                if (p87Var2 != null) {
                    this.F.j(l87Var, p87Var2);
                }
                this.G = p87Var;
                if (p87Var != null) {
                    this.F.t(l87Var, p87Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        i87 i87Var;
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
                    i87Var = (i87) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    i87Var = (i87) adapter;
                }
                i87Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(o87 o87Var) {
        this.F = o87Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
