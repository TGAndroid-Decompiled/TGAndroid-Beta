package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class s5a extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final byte a;
    public bn9 b;
    public an9 c;

    public s5a(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String g0(int i) {
        if (i % 1000000 == 0) {
            return (i / 1000000) + " Mbps";
        } else if (i > 1000000) {
            return String.format(Locale.US, "%.1f Mbps", Float.valueOf(i / 1000000.0f));
        } else {
            return (i / 1000) + " kbps";
        }
    }

    @Override
    public final View createView(Context context) {
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231248);
                this.simpleActionBar.setTitle(on6.M0(2131745588, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 11));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                bn9 bn9Var = new bn9(context, null);
                this.b = bn9Var;
                bn9Var.y1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new ug6());
                this.b.setVerticalScrollBarEnabled(false);
                bn9 bn9Var2 = this.b;
                j40 j40Var = new j40(context, (byte) 1);
                this.c = j40Var;
                bn9Var2.setAdapter(j40Var);
                this.b.setOnItemClickListener(new fj9(this, (byte) 4));
                frameLayout.addView(this.b, zdf.c(-1.0f, -1));
                return this.fragmentView;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231248);
                this.simpleActionBar.setTitle(on6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                bn9 bn9Var3 = new bn9(context, null);
                this.b = bn9Var3;
                bn9Var3.setSectionsDrawBackground(true);
                this.b.y1();
                this.b.setLayoutManager(new ug6());
                this.b.setVerticalScrollBarEnabled(false);
                bn9 bn9Var4 = this.b;
                j40 j40Var2 = new j40(context, (byte) 0);
                this.c = j40Var2;
                bn9Var4.setAdapter(j40Var2);
                this.b.setOnItemClickListener(new t(this, (byte) 5));
                frameLayout2.addView(this.b, zdf.c(-1.0f, -1));
                return this.fragmentView;
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return this.b;
        }
    }

    public final void h0(int i, CharSequence[] charSequenceArr, xt9 xt9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(i, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.e(charSequenceArr, new ji(this, xt9Var, (byte) 10));
        showDialog(eeVar);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        byte b = this.a;
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        byte b = this.a;
        return true;
    }
}
