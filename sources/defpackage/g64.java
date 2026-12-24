package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g64 extends e {
    public long a;
    public TLRPC.Chat b;
    public boolean c;
    public boolean d;
    public boolean e;
    public c64 f;
    public xp0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 15));
        this.simpleActionBar.setTitle(wi6.M0(2131743458, null));
        FrameLayout frameLayout = new FrameLayout(context);
        c64 c64Var = new c64(this, new ka2(this, (byte) 27), new dx3(this, (byte) 8), null);
        this.f = c64Var;
        c64Var.z1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, n6f.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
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
