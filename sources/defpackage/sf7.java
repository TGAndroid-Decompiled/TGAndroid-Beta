package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class sf7 extends py3 {
    public final byte H;
    public ef7 I;
    public ff7 J;
    public final byte y;

    public sf7(Context context, boolean z) {
        super(context, z);
        if (1 == rf7.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.H = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.H = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        ye7 ye7Var;
        int i;
        ff7 ff7Var;
        int pointToPosition;
        int i2;
        if (this.I != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                ye7Var = (ye7) headerViewListAdapter.getWrappedAdapter();
            } else {
                ye7Var = (ye7) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < ye7Var.getCount()) {
                ff7Var = ye7Var.getItem(i2);
            } else {
                ff7Var = null;
            }
            ff7 ff7Var2 = this.J;
            if (ff7Var2 != ff7Var) {
                bf7 bf7Var = ye7Var.a;
                if (ff7Var2 != null) {
                    this.I.i(bf7Var, ff7Var2);
                }
                this.J = ff7Var;
                if (ff7Var != null) {
                    this.I.G(bf7Var, ff7Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ye7 ye7Var;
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
                    ye7Var = (ye7) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    ye7Var = (ye7) adapter;
                }
                ye7Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(ef7 ef7Var) {
        this.I = ef7Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
