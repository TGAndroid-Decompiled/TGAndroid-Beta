package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class b67 extends dt3 {
    public final byte E;
    public n57 F;
    public o57 G;
    public final byte y;

    public b67(Context context, boolean z) {
        super(context, z);
        if (1 == a67.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        h57 h57Var;
        int i;
        o57 o57Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                h57Var = (h57) headerViewListAdapter.getWrappedAdapter();
            } else {
                h57Var = (h57) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < h57Var.getCount()) {
                o57Var = h57Var.getItem(i2);
            } else {
                o57Var = null;
            }
            o57 o57Var2 = this.G;
            if (o57Var2 != o57Var) {
                k57 k57Var = h57Var.a;
                if (o57Var2 != null) {
                    this.F.g(k57Var, o57Var2);
                }
                this.G = o57Var;
                if (o57Var != null) {
                    this.F.o(k57Var, o57Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        h57 h57Var;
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
                    h57Var = (h57) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    h57Var = (h57) adapter;
                }
                h57Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(n57 n57Var) {
        this.F = n57Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
