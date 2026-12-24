package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class hg7 extends ry3 {
    public final byte H;
    public tf7 I;
    public uf7 J;
    public final byte y;

    public hg7(Context context, boolean z) {
        super(context, z);
        if (1 == gg7.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.H = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.H = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        nf7 nf7Var;
        int i;
        uf7 uf7Var;
        int pointToPosition;
        int i2;
        if (this.I != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                nf7Var = (nf7) headerViewListAdapter.getWrappedAdapter();
            } else {
                nf7Var = (nf7) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < nf7Var.getCount()) {
                uf7Var = nf7Var.getItem(i2);
            } else {
                uf7Var = null;
            }
            uf7 uf7Var2 = this.J;
            if (uf7Var2 != uf7Var) {
                qf7 qf7Var = nf7Var.a;
                if (uf7Var2 != null) {
                    this.I.i(qf7Var, uf7Var2);
                }
                this.J = uf7Var;
                if (uf7Var != null) {
                    this.I.G(qf7Var, uf7Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        nf7 nf7Var;
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null) {
            if (i == this.y) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (i == this.H) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    nf7Var = (nf7) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    nf7Var = (nf7) adapter;
                }
                nf7Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(tf7 tf7Var) {
        this.I = tf7Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
