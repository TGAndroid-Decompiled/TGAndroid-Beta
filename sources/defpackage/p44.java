package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class p44 extends e {
    public long a;
    public iqb b;
    public boolean c;
    public boolean d;
    public boolean e;
    public l44 f;
    public eq0 h;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 15));
        this.simpleActionBar.setTitle(rf6.M0(2131743394, null));
        FrameLayout frameLayout = new FrameLayout(context);
        l44 l44Var = new l44(this, new z82(this, (byte) 27), new et3(this, (byte) 9), null);
        this.f = l44Var;
        l44Var.z1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, g2i.e(-1, -1, 119));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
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
