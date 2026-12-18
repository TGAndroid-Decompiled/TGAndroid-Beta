package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class ue7 extends jx3 {
    public final byte H;
    public ge7 I;
    public he7 J;
    public final byte y;

    public ue7(Context context, boolean z) {
        super(context, z);
        if (1 == te7.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.H = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.H = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        ae7 ae7Var;
        int i;
        he7 he7Var;
        int pointToPosition;
        int i2;
        if (this.I != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                ae7Var = (ae7) headerViewListAdapter.getWrappedAdapter();
            } else {
                ae7Var = (ae7) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < ae7Var.getCount()) {
                he7Var = ae7Var.getItem(i2);
            } else {
                he7Var = null;
            }
            he7 he7Var2 = this.J;
            if (he7Var2 != he7Var) {
                de7 de7Var = ae7Var.a;
                if (he7Var2 != null) {
                    this.I.o(de7Var, he7Var2);
                }
                this.J = he7Var;
                if (he7Var != null) {
                    this.I.G(de7Var, he7Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ae7 ae7Var;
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
                    ae7Var = (ae7) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    ae7Var = (ae7) adapter;
                }
                ae7Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(ge7 ge7Var) {
        this.I = ge7Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
