package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class k54 extends e {
    public long a;
    public TLRPC.Chat b;
    public boolean c;
    public boolean d;
    public boolean e;
    public g54 f;
    public np0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 14));
        this.simpleActionBar.setTitle(of6.M0(2131743622, null));
        FrameLayout frameLayout = new FrameLayout(context);
        g54 g54Var = new g54(this, new ba2(this, (byte) 27), new iw3(this, (byte) 7), null, (byte) 0);
        this.f = g54Var;
        g54Var.y1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, sye.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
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
