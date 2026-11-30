package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q34 extends e {
    public long a;
    public TLRPC.Chat b;
    public boolean c;
    public boolean d;
    public boolean e;
    public m34 f;
    public qo0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 15));
        this.simpleActionBar.setTitle(sc6.M0(2131743628, null));
        FrameLayout frameLayout = new FrameLayout(context);
        m34 m34Var = new m34(this, new t82(this, (byte) 27), new ou3(this, (byte) 7), null, (byte) 0);
        this.f = m34Var;
        m34Var.u1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, que.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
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
