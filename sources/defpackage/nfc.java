package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class nfc extends e {
    public wa a;
    public ca4 b;
    public int c;
    public int d;

    public nfc() {
        super(null);
        this.c = -1;
    }

    public void Z(ArrayList arrayList, lfc lfcVar) {
        arrayList.add(cec.v("Contacts and chats"));
        arrayList.add(cec.e(1, qf6.M0(2131751586, null)));
        arrayList.add(cec.e(2, qf6.M0(2131751580, null)));
        arrayList.add(cec.e(3, qf6.M0(2131751579, null)));
        arrayList.add(cec.e(4, qf6.M0(2131751578, null)));
        arrayList.add(cec.e(5, qf6.M0(2131751581, null)));
        arrayList.add(cec.D(null));
        arrayList.add(cec.v("Data"));
        arrayList.add(cec.e(8, qf6.M0(2131751600, null)));
        arrayList.add(cec.e(45, "Forget all hints"));
        arrayList.add(cec.e(35, "Reload app config"));
        boolean z = e21.a;
        arrayList.add(cec.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(cec.D(null));
        arrayList.add(cec.v("App"));
        a.t();
        a.m();
        arrayList.add(cec.e(10, qf6.M0(2131751601, null)));
        arrayList.add(cec.e(37, "Make Memory Dump"));
        cec i = cec.i(42, "Experimental settings");
        gn0 gn0Var = kod.a;
        gn0Var.a();
        i.M(gn0Var.d);
        arrayList.add(i);
        arrayList.add(cec.D(null));
        arrayList.add(cec.v("Interface"));
        pl.R1();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            cec i3 = cec.i(34, qf6.M0(2131751577, null));
            i3.M(mka.Q0);
            arrayList.add(i3);
        }
        if (mka.e() && i2 >= 31) {
            cec i4 = cec.i(31, "New GPU blur");
            i4.M(mka.W);
            arrayList.add(i4);
        }
        cec i5 = cec.i(36, "Force Forum Tabs");
        i5.M(mka.m);
        arrayList.add(i5);
        cec i6 = cec.i(39, "Frame metrics");
        i6.M(mka.n);
        arrayList.add(i6);
        cec i7 = cec.i(46, qf6.M0(2131751789, null));
        i7.M(mka.C0);
        arrayList.add(i7);
        arrayList.add(cec.D(null));
        arrayList.add(cec.v("Camera and media"));
        cec i8 = cec.i(7, qf6.M0(2131751589, null));
        i8.M(mka.u0);
        arrayList.add(i8);
        cec i9 = cec.i(23, qf6.M0(2131751591, null));
        i9.M(du3.g0(getParentActivity()));
        arrayList.add(i9);
        cec i10 = cec.i(24, "SurfaceView in stories");
        i10.M(mka.X);
        arrayList.add(i10);
        cec i11 = cec.i(33, "Video qualities debug");
        i11.M(mka.M0);
        arrayList.add(i11);
        arrayList.add(cec.D(null));
        arrayList.add(cec.v("Calls"));
        arrayList.add(cec.e(9, qf6.M0(2131751602, null)));
        arrayList.add(cec.D(null));
        arrayList.add(cec.v("WebView"));
        arrayList.add(cec.e(15, qf6.M0(2131751598, null)));
        cec i12 = cec.i(16, qf6.M0(2131751587, null));
        i12.M(mka.E0);
        arrayList.add(i12);
        cec i13 = cec.i(32, "Adaptive browser colors");
        i13.M(mka.r0);
        arrayList.add(i13);
        cec i14 = cec.i(26, "Invoice Payment");
        i14.M(mka.Z);
        arrayList.add(i14);
        arrayList.add(cec.D(null));
    }

    public CharSequence a0() {
        return qf6.M0(2131742480, null);
    }

    public void b0(cec cecVar, View view) {
        if (cecVar.d == 1) {
            q51 d = q51.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new o51(d, (byte) 1));
        } else if (cecVar.a == 29) {
            Object obj = cecVar.H;
            if (obj instanceof l51) {
                Bundle j = x07.j(6, "chatMode");
                j.putString("business_link", ((l51) obj).a.link);
                presentFragment(new cw1(j));
            }
        }
    }

    public boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        bt8 bt8Var = new bt8(this, (byte) 24);
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.setBackButtonDrawable(new ee0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(bt8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new ee0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(bt8Var);
        }
        this.b = new ca4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            uub.h(wtb.a7, null, this.b);
        }
        wa waVar = new wa(this, this, new aab(this, (byte) 10), new mfc(this), new mfc(this));
        this.a = waVar;
        this.b.addView(waVar, sye.c(-1.0f, -1));
        ca4 ca4Var = this.b;
        this.fragmentView = ca4Var;
        return ca4Var;
    }
}
