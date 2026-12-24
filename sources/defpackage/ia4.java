package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ia4 extends e {
    public long a;
    public TLRPC.Chat b;
    public boolean c;
    public boolean d;
    public boolean e;
    public ea4 f;
    public pr0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 15));
        this.simpleActionBar.setTitle(xo6.M0(2131743427, null));
        FrameLayout frameLayout = new FrameLayout(context);
        ea4 ea4Var = new ea4(this, new pc2(this, (byte) 27), new ay3(this, (byte) 9), null);
        this.f = ea4Var;
        ea4Var.z1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, mgf.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = getMessagesController().N0(Long.valueOf(-this.a));
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
