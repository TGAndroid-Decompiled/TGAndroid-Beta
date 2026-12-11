package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class d87 extends eu3 {
    public final byte E;
    public p77 F;
    public q77 G;
    public final byte y;

    public d87(Context context, boolean z) {
        super(context, z);
        if (1 == c87.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        j77 j77Var;
        int i;
        q77 q77Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                j77Var = (j77) headerViewListAdapter.getWrappedAdapter();
            } else {
                j77Var = (j77) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < j77Var.getCount()) {
                q77Var = j77Var.getItem(i2);
            } else {
                q77Var = null;
            }
            q77 q77Var2 = this.G;
            if (q77Var2 != q77Var) {
                m77 m77Var = j77Var.a;
                if (q77Var2 != null) {
                    this.F.g(m77Var, q77Var2);
                }
                this.G = q77Var;
                if (q77Var != null) {
                    this.F.p(m77Var, q77Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        j77 j77Var;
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
                    j77Var = (j77) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    j77Var = (j77) adapter;
                }
                j77Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(p77 p77Var) {
        this.F = p77Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
