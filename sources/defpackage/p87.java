package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class p87 extends gu3 {
    public final byte E;
    public b87 F;
    public c87 G;
    public final byte y;

    public p87(Context context, boolean z) {
        super(context, z);
        if (1 == o87.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        v77 v77Var;
        int i;
        c87 c87Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                v77Var = (v77) headerViewListAdapter.getWrappedAdapter();
            } else {
                v77Var = (v77) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < v77Var.getCount()) {
                c87Var = v77Var.getItem(i2);
            } else {
                c87Var = null;
            }
            c87 c87Var2 = this.G;
            if (c87Var2 != c87Var) {
                y77 y77Var = v77Var.a;
                if (c87Var2 != null) {
                    this.F.e(y77Var, c87Var2);
                }
                this.G = c87Var;
                if (c87Var != null) {
                    this.F.q(y77Var, c87Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        v77 v77Var;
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
                    v77Var = (v77) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    v77Var = (v77) adapter;
                }
                v77Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(b87 b87Var) {
        this.F = b87Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
