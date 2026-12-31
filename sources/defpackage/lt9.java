package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class lt9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final byte a;
    public rb9 b;
    public qb9 c;

    public lt9(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String e0(int i) {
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
                this.simpleActionBar.setBackButtonImage(2131231249);
                this.simpleActionBar.setTitle(rf6.M0(2131745513, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 15));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                rb9 rb9Var = new rb9(context, null);
                this.b = rb9Var;
                rb9Var.z1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new l86());
                this.b.setVerticalScrollBarEnabled(false);
                rb9 rb9Var2 = this.b;
                o40 o40Var = new o40(context, (byte) 1);
                this.c = o40Var;
                rb9Var2.setAdapter(o40Var);
                this.b.setOnItemClickListener(new t39(this, (byte) 5));
                frameLayout.addView(this.b, g2i.c(-1.0f, -1));
                return this.fragmentView;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231249);
                this.simpleActionBar.setTitle(rf6.M0(2131753872, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                rb9 rb9Var3 = new rb9(context, null);
                this.b = rb9Var3;
                rb9Var3.setSectionsDrawBackground(true);
                this.b.z1();
                this.b.setLayoutManager(new l86());
                this.b.setVerticalScrollBarEnabled(false);
                rb9 rb9Var4 = this.b;
                o40 o40Var2 = new o40(context, (byte) 0);
                this.c = o40Var2;
                rb9Var4.setAdapter(o40Var2);
                this.b.setOnItemClickListener(new t(this, (byte) 6));
                frameLayout2.addView(this.b, g2i.c(-1.0f, -1));
                return this.fragmentView;
        }
    }

    public final void f0(int i, CharSequence[] charSequenceArr, gp9 gp9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(i, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.e(charSequenceArr, new cj(this, gp9Var, (byte) 10));
        showDialog(bfVar);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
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
