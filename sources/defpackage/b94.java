package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b94 extends e {
    public long a;
    public TLRPC.Chat b;
    public boolean c;
    public boolean d;
    public boolean e;
    public x84 f;
    public pq0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 15));
        this.simpleActionBar.setTitle(on6.M0(2131743503, null));
        FrameLayout frameLayout = new FrameLayout(context);
        x84 x84Var = new x84(this, new ob2(this, (byte) 27), new b04(this, (byte) 6), null);
        this.f = x84Var;
        x84Var.y1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, zdf.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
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
