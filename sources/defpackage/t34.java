package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class t34 extends e {
    public long a;
    public TLRPC.Chat b;
    public boolean c;
    public boolean d;
    public boolean e;
    public p34 f;
    public qo0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 15));
        this.simpleActionBar.setTitle(xd6.M0(2131743628, null));
        FrameLayout frameLayout = new FrameLayout(context);
        p34 p34Var = new p34(this, new u82(this, (byte) 27), new yu3(this, (byte) 6), null, (byte) 0);
        this.f = p34Var;
        p34Var.u1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, rwe.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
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
