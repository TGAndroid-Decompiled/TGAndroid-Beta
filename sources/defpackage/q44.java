package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q44 extends e {
    public long a;
    public TLRPC.Chat b;
    public boolean c;
    public boolean d;
    public boolean e;
    public m44 f;
    public bp0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 14));
        this.simpleActionBar.setTitle(ve6.M0(2131743628, null));
        FrameLayout frameLayout = new FrameLayout(context);
        m44 m44Var = new m44(this, new o92(this, (byte) 27), new pv3(this, (byte) 7), null, (byte) 0);
        this.f = m44Var;
        m44Var.x1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, uxe.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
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
