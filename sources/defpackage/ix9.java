package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ix9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final byte a;
    public hf9 b;
    public gf9 c;

    public ix9(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String b0(int i) {
        if (i % 1000000 == 0) {
            return (i / 1000000) + " Mbps";
        } else if (i > 1000000) {
            return String.format(Locale.US, "%.1f Mbps", Float.valueOf(i / 1000000.0f));
        } else {
            return (i / 1000) + " kbps";
        }
    }

    public final void c0(int i) {
        if (i == 1) {
            xqd.a.b(!MediaController.v0(this.currentAccount));
            ((a40) this.c).f();
        } else if (MediaController.v0(this.currentAccount) && i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = kh6.M0(2131753907, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            alertDialog$Builder.e(new CharSequence[]{kh6.M0(2131753906, null), kh6.M0(2131753905, null)}, new z30(this, (byte) 0));
            showDialog(deVar);
        }
    }

    @Override
    public final View createView(Context context) {
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231246);
                this.simpleActionBar.setTitle(kh6.M0(2131745648, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 10));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                hf9 hf9Var = new hf9(context, null);
                this.b = hf9Var;
                hf9Var.y1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new ra6());
                this.b.setVerticalScrollBarEnabled(false);
                hf9 hf9Var2 = this.b;
                wy0 wy0Var = new wy0(context);
                this.c = wy0Var;
                hf9Var2.setAdapter(wy0Var);
                this.b.setOnItemClickListener(new lb9(this, (byte) 4));
                frameLayout.addView(this.b, k1f.c(-1.0f, -1));
                return this.fragmentView;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231246);
                this.simpleActionBar.setTitle(kh6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                hf9 hf9Var3 = new hf9(context, null);
                this.b = hf9Var3;
                hf9Var3.setSectionsDrawBackground(true);
                this.b.y1();
                this.b.setLayoutManager(new ra6());
                this.b.setVerticalScrollBarEnabled(false);
                hf9 hf9Var4 = this.b;
                a40 a40Var = new a40(this, context, (byte) 0);
                this.c = a40Var;
                hf9Var4.setAdapter(a40Var);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, k1f.c(-1.0f, -1));
                return this.fragmentView;
        }
    }

    public final void d0(int i, CharSequence[] charSequenceArr, hx9 hx9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new ii(this, hx9Var, (byte) 10));
        showDialog(deVar);
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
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
