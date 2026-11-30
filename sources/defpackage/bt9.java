package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class bt9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final byte a;
    public ra9 b;
    public qa9 c;

    public bt9(Bundle bundle, byte b) {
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
            im0 im0Var = gmd.b;
            boolean z = !MediaController.v0(this.currentAccount);
            synchronized (im0Var) {
                im0Var.e = z;
                im0Var.d = true;
                im0Var.c = true;
                sfa.a.edit().putBoolean("audio_recorder_v2_enabled", z).apply();
            }
            ((s20) this.c).f();
        } else if (MediaController.v0(this.currentAccount) && i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.S = xd6.M0(2131753907, null);
            alertDialog$Builder.e(new CharSequence[]{xd6.M0(2131753906, null), xd6.M0(2131753905, null)}, new r20(this, (byte) 0));
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void c0(int i, CharSequence[] charSequenceArr, vd8 vd8Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xd6.M0(i, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new oh(this, vd8Var, (byte) 10));
        showDialog(idVar);
    }

    @Override
    public final View createView(Context context) {
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231246);
                this.simpleActionBar.setTitle(xd6.M0(2131745704, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 11));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                ra9 ra9Var = new ra9(context, null);
                this.b = ra9Var;
                ra9Var.u1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new e76());
                this.b.setVerticalScrollBarEnabled(false);
                ra9 ra9Var2 = this.b;
                ox0 ox0Var = new ox0(context);
                this.c = ox0Var;
                ra9Var2.setAdapter(ox0Var);
                this.b.setOnItemClickListener(new h79(this, (byte) 3));
                frameLayout.addView(this.b, rwe.c(-1.0f, -1));
                return this.fragmentView;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(2131231246);
                this.simpleActionBar.setTitle(xd6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                ra9 ra9Var3 = new ra9(context, null);
                this.b = ra9Var3;
                ra9Var3.setSectionsDrawBackground(true);
                this.b.u1();
                this.b.setLayoutManager(new e76());
                this.b.setVerticalScrollBarEnabled(false);
                ra9 ra9Var4 = this.b;
                s20 s20Var = new s20(this, context, (byte) 0);
                this.c = s20Var;
                ra9Var4.setAdapter(s20Var);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, rwe.c(-1.0f, -1));
                return this.fragmentView;
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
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
