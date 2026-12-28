package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class m64 extends e {
    public long a;
    public tub b;
    public boolean c;
    public boolean d;
    public boolean e;
    public i64 f;
    public mq0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 15));
        this.simpleActionBar.setTitle(ki6.M0(2131743430, null));
        FrameLayout frameLayout = new FrameLayout(context);
        i64 i64Var = new i64(this, new fa2(this, (byte) 27), new tu3(this, (byte) 9), null);
        this.f = i64Var;
        i64Var.z1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, nqh.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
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
