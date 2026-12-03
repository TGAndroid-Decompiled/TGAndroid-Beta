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
public abstract class mfc extends e {
    public wa a;
    public ba4 b;
    public int c;
    public int d;

    public mfc() {
        super(null);
        this.c = -1;
    }

    public void Z(ArrayList arrayList, kfc kfcVar) {
        arrayList.add(bec.v("Contacts and chats"));
        arrayList.add(bec.e(1, of6.M0(2131751586, null)));
        arrayList.add(bec.e(2, of6.M0(2131751580, null)));
        arrayList.add(bec.e(3, of6.M0(2131751579, null)));
        arrayList.add(bec.e(4, of6.M0(2131751578, null)));
        arrayList.add(bec.e(5, of6.M0(2131751581, null)));
        arrayList.add(bec.D(null));
        arrayList.add(bec.v("Data"));
        arrayList.add(bec.e(8, of6.M0(2131751600, null)));
        arrayList.add(bec.e(45, "Forget all hints"));
        arrayList.add(bec.e(35, "Reload app config"));
        boolean z = d21.a;
        arrayList.add(bec.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(bec.D(null));
        arrayList.add(bec.v("App"));
        a.t();
        a.m();
        arrayList.add(bec.e(10, of6.M0(2131751601, null)));
        arrayList.add(bec.e(37, "Make Memory Dump"));
        bec i = bec.i(42, "Experimental settings");
        fn0 fn0Var = kod.a;
        fn0Var.a();
        i.M(fn0Var.d);
        arrayList.add(i);
        arrayList.add(bec.D(null));
        arrayList.add(bec.v("Interface"));
        ol.Q1();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            bec i3 = bec.i(34, of6.M0(2131751577, null));
            i3.M(lka.Q0);
            arrayList.add(i3);
        }
        if (lka.e() && i2 >= 31) {
            bec i4 = bec.i(31, "New GPU blur");
            i4.M(lka.W);
            arrayList.add(i4);
        }
        bec i5 = bec.i(36, "Force Forum Tabs");
        i5.M(lka.m);
        arrayList.add(i5);
        bec i6 = bec.i(39, "Frame metrics");
        i6.M(lka.n);
        arrayList.add(i6);
        bec i7 = bec.i(46, of6.M0(2131751789, null));
        i7.M(lka.C0);
        arrayList.add(i7);
        arrayList.add(bec.D(null));
        arrayList.add(bec.v("Camera and media"));
        bec i8 = bec.i(7, of6.M0(2131751589, null));
        i8.M(lka.u0);
        arrayList.add(i8);
        bec i9 = bec.i(23, of6.M0(2131751591, null));
        i9.M(cu3.g0(getParentActivity()));
        arrayList.add(i9);
        bec i10 = bec.i(24, "SurfaceView in stories");
        i10.M(lka.X);
        arrayList.add(i10);
        bec i11 = bec.i(33, "Video qualities debug");
        i11.M(lka.M0);
        arrayList.add(i11);
        arrayList.add(bec.D(null));
        arrayList.add(bec.v("Calls"));
        arrayList.add(bec.e(9, of6.M0(2131751602, null)));
        arrayList.add(bec.D(null));
        arrayList.add(bec.v("WebView"));
        arrayList.add(bec.e(15, of6.M0(2131751598, null)));
        bec i12 = bec.i(16, of6.M0(2131751587, null));
        i12.M(lka.E0);
        arrayList.add(i12);
        bec i13 = bec.i(32, "Adaptive browser colors");
        i13.M(lka.r0);
        arrayList.add(i13);
        bec i14 = bec.i(26, "Invoice Payment");
        i14.M(lka.Z);
        arrayList.add(i14);
        arrayList.add(bec.D(null));
    }

    public CharSequence a0() {
        return of6.M0(2131742483, null);
    }

    public void b0(bec becVar, View view) {
        if (becVar.d == 1) {
            p51 d = p51.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new n51(d, (byte) 1));
        } else if (becVar.a == 29) {
            Object obj = becVar.H;
            if (obj instanceof k51) {
                Bundle j = my6.j(6, "chatMode");
                j.putString("business_link", ((k51) obj).a.link);
                presentFragment(new bw1(j));
            }
        }
    }

    public boolean c0(bec becVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        at8 at8Var = new at8(this, (byte) 24);
        ara araVar = this.simpleActionBar;
        if (araVar != null) {
            araVar.setBackButtonDrawable(new de0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(at8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new de0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(at8Var);
        }
        this.b = new ba4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            uub.h(wtb.a7, null, this.b);
        }
        wa waVar = new wa(this, this, new z9b(this, (byte) 10), new lfc(this), new lfc(this));
        this.a = waVar;
        this.b.addView(waVar, sye.c(-1.0f, -1));
        ba4 ba4Var = this.b;
        this.fragmentView = ba4Var;
        return ba4Var;
    }
}
