package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class m44 extends e {
    public long a;
    public TLRPC.Chat b;
    public boolean c;
    public boolean d;
    public boolean e;
    public i44 f;
    public qp0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 15));
        this.simpleActionBar.setTitle(nd6.M0(2131743604, null));
        FrameLayout frameLayout = new FrameLayout(context);
        i44 i44Var = new i44(this, new q92(this, (byte) 27), new ks3(this, (byte) 9), null, (byte) 0);
        this.f = i44Var;
        i44Var.t1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, dve.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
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
