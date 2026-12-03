package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class v67 extends xt3 {
    public final byte E;
    public h67 F;
    public i67 G;
    public final byte y;

    public v67(Context context, boolean z) {
        super(context, z);
        if (1 == u67.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        b67 b67Var;
        int i;
        i67 i67Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                b67Var = (b67) headerViewListAdapter.getWrappedAdapter();
            } else {
                b67Var = (b67) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < b67Var.getCount()) {
                i67Var = b67Var.getItem(i2);
            } else {
                i67Var = null;
            }
            i67 i67Var2 = this.G;
            if (i67Var2 != i67Var) {
                e67 e67Var = b67Var.a;
                if (i67Var2 != null) {
                    this.F.g(e67Var, i67Var2);
                }
                this.G = i67Var;
                if (i67Var != null) {
                    this.F.o(e67Var, i67Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        b67 b67Var;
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
                    b67Var = (b67) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    b67Var = (b67) adapter;
                }
                b67Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(h67 h67Var) {
        this.F = h67Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
