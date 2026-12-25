package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
public final class hf7 extends FrameLayout implements bq2 {
    public final CollapsibleActionView a;

    public hf7(View view) {
        super(view.getContext());
        this.a = (CollapsibleActionView) view;
        addView(view);
    }

    @Override
    public final void onActionViewCollapsed() {
        this.a.onActionViewCollapsed();
    }

    @Override
    public final void onActionViewExpanded() {
        this.a.onActionViewExpanded();
    }
}
