package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class ga7 extends wu3 {
    public final byte E;
    public s97 F;
    public t97 G;
    public final byte y;

    public ga7(Context context, boolean z) {
        super(context, z);
        if (1 == fa7.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        m97 m97Var;
        int i;
        t97 t97Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                m97Var = (m97) headerViewListAdapter.getWrappedAdapter();
            } else {
                m97Var = (m97) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < m97Var.getCount()) {
                t97Var = m97Var.getItem(i2);
            } else {
                t97Var = null;
            }
            t97 t97Var2 = this.G;
            if (t97Var2 != t97Var) {
                p97 p97Var = m97Var.a;
                if (t97Var2 != null) {
                    this.F.r(p97Var, t97Var2);
                }
                this.G = t97Var;
                if (t97Var != null) {
                    this.F.K(p97Var, t97Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        m97 m97Var;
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
                    m97Var = (m97) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    m97Var = (m97) adapter;
                }
                m97Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(s97 s97Var) {
        this.F = s97Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
