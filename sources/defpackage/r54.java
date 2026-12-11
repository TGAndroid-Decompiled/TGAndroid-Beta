package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r54 extends e {
    public long a;
    public TLRPC.Chat b;
    public boolean c;
    public boolean d;
    public boolean e;
    public n54 f;
    public zp0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 15));
        this.simpleActionBar.setTitle(jh6.M0(2131743555, null));
        FrameLayout frameLayout = new FrameLayout(context);
        n54 n54Var = new n54(this, new ia2(this, (byte) 27), new lw3(this, (byte) 8), null);
        this.f = n54Var;
        n54Var.y1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, b1f.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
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
