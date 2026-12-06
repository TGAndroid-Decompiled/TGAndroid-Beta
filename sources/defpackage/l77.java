package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class l77 extends cu3 {
    public final byte E;
    public x67 F;
    public y67 G;
    public final byte y;

    public l77(Context context, boolean z) {
        super(context, z);
        if (1 == k77.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        r67 r67Var;
        int i;
        y67 y67Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                r67Var = (r67) headerViewListAdapter.getWrappedAdapter();
            } else {
                r67Var = (r67) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < r67Var.getCount()) {
                y67Var = r67Var.getItem(i2);
            } else {
                y67Var = null;
            }
            y67 y67Var2 = this.G;
            if (y67Var2 != y67Var) {
                u67 u67Var = r67Var.a;
                if (y67Var2 != null) {
                    this.F.e(u67Var, y67Var2);
                }
                this.G = y67Var;
                if (y67Var != null) {
                    this.F.n(u67Var, y67Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        r67 r67Var;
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
                    r67Var = (r67) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    r67Var = (r67) adapter;
                }
                r67Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(x67 x67Var) {
        this.F = x67Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
