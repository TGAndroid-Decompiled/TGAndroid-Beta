package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class g67 extends vt3 {
    public final byte H;
    public s57 I;
    public t57 J;
    public final byte y;

    public g67(Context context, boolean z) {
        super(context, z);
        if (1 == f67.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.H = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.H = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        m57 m57Var;
        int i;
        t57 t57Var;
        int pointToPosition;
        int i2;
        if (this.I != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                m57Var = (m57) headerViewListAdapter.getWrappedAdapter();
            } else {
                m57Var = (m57) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < m57Var.getCount()) {
                t57Var = m57Var.getItem(i2);
            } else {
                t57Var = null;
            }
            t57 t57Var2 = this.J;
            if (t57Var2 != t57Var) {
                p57 p57Var = m57Var.a;
                if (t57Var2 != null) {
                    this.I.g(p57Var, t57Var2);
                }
                this.J = t57Var;
                if (t57Var != null) {
                    this.I.k(p57Var, t57Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        m57 m57Var;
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
                    m57Var = (m57) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    m57Var = (m57) adapter;
                }
                m57Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(s57 s57Var) {
        this.I = s57Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
