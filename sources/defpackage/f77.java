package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class f77 extends yt3 {
    public final byte E;
    public r67 F;
    public s67 G;
    public final byte y;

    public f77(Context context, boolean z) {
        super(context, z);
        if (1 == e77.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        l67 l67Var;
        int i;
        s67 s67Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                l67Var = (l67) headerViewListAdapter.getWrappedAdapter();
            } else {
                l67Var = (l67) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < l67Var.getCount()) {
                s67Var = l67Var.getItem(i2);
            } else {
                s67Var = null;
            }
            s67 s67Var2 = this.G;
            if (s67Var2 != s67Var) {
                o67 o67Var = l67Var.a;
                if (s67Var2 != null) {
                    this.F.d(o67Var, s67Var2);
                }
                this.G = s67Var;
                if (s67Var != null) {
                    this.F.o(o67Var, s67Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        l67 l67Var;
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
                    l67Var = (l67) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    l67Var = (l67) adapter;
                }
                l67Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(r67 r67Var) {
        this.F = r67Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
