package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class u67 extends wt3 {
    public final byte E;
    public g67 F;
    public h67 G;
    public final byte y;

    public u67(Context context, boolean z) {
        super(context, z);
        if (1 == t67.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        a67 a67Var;
        int i;
        h67 h67Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                a67Var = (a67) headerViewListAdapter.getWrappedAdapter();
            } else {
                a67Var = (a67) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < a67Var.getCount()) {
                h67Var = a67Var.getItem(i2);
            } else {
                h67Var = null;
            }
            h67 h67Var2 = this.G;
            if (h67Var2 != h67Var) {
                d67 d67Var = a67Var.a;
                if (h67Var2 != null) {
                    this.F.g(d67Var, h67Var2);
                }
                this.G = h67Var;
                if (h67Var != null) {
                    this.F.o(d67Var, h67Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        a67 a67Var;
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
                    a67Var = (a67) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    a67Var = (a67) adapter;
                }
                a67Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(g67 g67Var) {
        this.F = g67Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
