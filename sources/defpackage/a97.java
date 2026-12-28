package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class a97 extends kv3 {
    public final byte H;
    public m87 I;
    public n87 J;
    public final byte y;

    public a97(Context context, boolean z) {
        super(context, z);
        if (1 == z87.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.H = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.H = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        g87 g87Var;
        int i;
        n87 n87Var;
        int pointToPosition;
        int i2;
        if (this.I != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                g87Var = (g87) headerViewListAdapter.getWrappedAdapter();
            } else {
                g87Var = (g87) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < g87Var.getCount()) {
                n87Var = g87Var.getItem(i2);
            } else {
                n87Var = null;
            }
            n87 n87Var2 = this.J;
            if (n87Var2 != n87Var) {
                j87 j87Var = g87Var.a;
                if (n87Var2 != null) {
                    this.I.c(j87Var, n87Var2);
                }
                this.J = n87Var;
                if (n87Var != null) {
                    this.I.k(j87Var, n87Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        g87 g87Var;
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
                    g87Var = (g87) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    g87Var = (g87) adapter;
                }
                g87Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(m87 m87Var) {
        this.I = m87Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
