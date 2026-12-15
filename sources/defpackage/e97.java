package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class e97 extends vu3 {
    public final byte E;
    public q87 F;
    public r87 G;
    public final byte y;

    public e97(Context context, boolean z) {
        super(context, z);
        if (1 == d97.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        k87 k87Var;
        int i;
        r87 r87Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                k87Var = (k87) headerViewListAdapter.getWrappedAdapter();
            } else {
                k87Var = (k87) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < k87Var.getCount()) {
                r87Var = k87Var.getItem(i2);
            } else {
                r87Var = null;
            }
            r87 r87Var2 = this.G;
            if (r87Var2 != r87Var) {
                n87 n87Var = k87Var.a;
                if (r87Var2 != null) {
                    this.F.j(n87Var, r87Var2);
                }
                this.G = r87Var;
                if (r87Var != null) {
                    this.F.t(n87Var, r87Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        k87 k87Var;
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
                    k87Var = (k87) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    k87Var = (k87) adapter;
                }
                k87Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(q87 q87Var) {
        this.F = q87Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
