package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l54 extends e {
    public long a;
    public TLRPC.Chat b;
    public boolean c;
    public boolean d;
    public boolean e;
    public h54 f;
    public op0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 14));
        this.simpleActionBar.setTitle(qf6.M0(2131743620, null));
        FrameLayout frameLayout = new FrameLayout(context);
        h54 h54Var = new h54(this, new ca2(this, (byte) 27), new jw3(this, (byte) 7), null, (byte) 0);
        this.f = h54Var;
        h54Var.y1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, sye.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = getMessagesController().M0(Long.valueOf(-this.a));
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
