package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ga4 extends e {
    public long a;
    public TLRPC.Chat b;
    public boolean c;
    public boolean d;
    public boolean e;
    public ca4 f;
    public or0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 15));
        this.simpleActionBar.setTitle(uo6.M0(2131743430, null));
        FrameLayout frameLayout = new FrameLayout(context);
        ca4 ca4Var = new ca4(this, new nc2(this, (byte) 27), new yx3(this, (byte) 9), null);
        this.f = ca4Var;
        ca4Var.z1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, eff.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = getMessagesController().O0(Long.valueOf(-this.a));
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
