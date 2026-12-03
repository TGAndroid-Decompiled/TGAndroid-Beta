package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class t67 extends wt3 {
    public final byte E;
    public f67 F;
    public g67 G;
    public final byte y;

    public t67(Context context, boolean z) {
        super(context, z);
        if (1 == s67.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        z57 z57Var;
        int i;
        g67 g67Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                z57Var = (z57) headerViewListAdapter.getWrappedAdapter();
            } else {
                z57Var = (z57) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < z57Var.getCount()) {
                g67Var = z57Var.getItem(i2);
            } else {
                g67Var = null;
            }
            g67 g67Var2 = this.G;
            if (g67Var2 != g67Var) {
                c67 c67Var = z57Var.a;
                if (g67Var2 != null) {
                    this.F.g(c67Var, g67Var2);
                }
                this.G = g67Var;
                if (g67Var != null) {
                    this.F.o(c67Var, g67Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        z57 z57Var;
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
                    z57Var = (z57) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    z57Var = (z57) adapter;
                }
                z57Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(f67 f67Var) {
        this.F = f67Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
