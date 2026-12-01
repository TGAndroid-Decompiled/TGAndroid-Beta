package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class au9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final byte a;
    public qb9 b;
    public pb9 c;

    public au9(Bundle bundle, byte b) {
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

    public final void b0(int i) {
        if (i == 1) {
            tm0 tm0Var = hnd.b;
            boolean z = !MediaController.v0(this.currentAccount);
            synchronized (tm0Var) {
                tm0Var.e = z;
                tm0Var.d = true;
                tm0Var.c = true;
                tga.a.edit().putBoolean("audio_recorder_v2_enabled", z).apply();
            }
            ((c30) this.c).f();
        } else if (MediaController.v0(this.currentAccount) && i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.S = ue6.M0(2131753907, null);
            alertDialog$Builder.e(new CharSequence[]{ue6.M0(2131753906, null), ue6.M0(2131753905, null)}, new b30(this, (byte) 0));
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void c0(int i, CharSequence[] charSequenceArr, we8 we8Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ue6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new nh(this, we8Var, (byte) 10));
        showDialog(hdVar);
    }

    @Override
    public final View createView(Context context) {
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231246);
                this.simpleActionBar.setTitle(ue6.M0(2131745704, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new is8(this, (byte) 10));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                qb9 qb9Var = new qb9(context, null);
                this.b = qb9Var;
                qb9Var.x1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new a86());
                this.b.setVerticalScrollBarEnabled(false);
                qb9 qb9Var2 = this.b;
                zx0 zx0Var = new zx0(context);
                this.c = zx0Var;
                qb9Var2.setAdapter(zx0Var);
                this.b.setOnItemClickListener(new h89(this, (byte) 3));
                frameLayout.addView(this.b, rxe.c(-1.0f, -1));
                return this.fragmentView;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231246);
                this.simpleActionBar.setTitle(ue6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                qb9 qb9Var3 = new qb9(context, null);
                this.b = qb9Var3;
                qb9Var3.setSectionsDrawBackground(true);
                this.b.x1();
                this.b.setLayoutManager(new a86());
                this.b.setVerticalScrollBarEnabled(false);
                qb9 qb9Var4 = this.b;
                c30 c30Var = new c30(this, context, (byte) 0);
                this.c = c30Var;
                qb9Var4.setAdapter(c30Var);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, rxe.c(-1.0f, -1));
                return this.fragmentView;
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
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
