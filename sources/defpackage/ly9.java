package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ly9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final byte a;
    public gg9 b;
    public fg9 c;

    public ly9(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String a0(int i) {
        if (i % 1000000 == 0) {
            return (i / 1000000) + " Mbps";
        } else if (i > 1000000) {
            return String.format(Locale.US, "%.1f Mbps", Float.valueOf(i / 1000000.0f));
        } else {
            return (i / 1000) + " kbps";
        }
    }

    public final void b0(int i, CharSequence[] charSequenceArr, ky9 ky9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new ii(this, ky9Var, (byte) 10));
        showDialog(deVar);
    }

    @Override
    public final View createView(Context context) {
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231246);
                this.simpleActionBar.setTitle(ki6.M0(2131745624, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 10));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                gg9 gg9Var = new gg9(context, null);
                this.b = gg9Var;
                gg9Var.y1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new qb6());
                this.b.setVerticalScrollBarEnabled(false);
                gg9 gg9Var2 = this.b;
                z30 z30Var = new z30(context, (byte) 1);
                this.c = z30Var;
                gg9Var2.setAdapter(z30Var);
                this.b.setOnItemClickListener(new jc9(this, (byte) 4));
                frameLayout.addView(this.b, l3f.c(-1.0f, -1));
                return this.fragmentView;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231246);
                this.simpleActionBar.setTitle(ki6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                gg9 gg9Var3 = new gg9(context, null);
                this.b = gg9Var3;
                gg9Var3.setSectionsDrawBackground(true);
                this.b.y1();
                this.b.setLayoutManager(new qb6());
                this.b.setVerticalScrollBarEnabled(false);
                gg9 gg9Var4 = this.b;
                z30 z30Var2 = new z30(context, (byte) 0);
                this.c = z30Var2;
                gg9Var4.setAdapter(z30Var2);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, l3f.c(-1.0f, -1));
                return this.fragmentView;
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return this.b;
        }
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
