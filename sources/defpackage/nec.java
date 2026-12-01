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
public abstract class nec extends e {
    public va a;
    public h94 b;
    public int c;
    public int d;

    public nec() {
        super(null);
        this.c = -1;
    }

    public void Y(ArrayList arrayList, lec lecVar) {
        arrayList.add(cdc.u("Contacts and chats"));
        arrayList.add(cdc.e(1, ue6.M0(2131751586, null)));
        arrayList.add(cdc.e(2, ue6.M0(2131751580, null)));
        arrayList.add(cdc.e(3, ue6.M0(2131751579, null)));
        arrayList.add(cdc.e(4, ue6.M0(2131751578, null)));
        arrayList.add(cdc.e(5, ue6.M0(2131751581, null)));
        arrayList.add(cdc.C(null));
        arrayList.add(cdc.u("Data"));
        arrayList.add(cdc.e(8, ue6.M0(2131751600, null)));
        arrayList.add(cdc.e(45, "Forget all hints"));
        arrayList.add(cdc.e(35, "Reload app config"));
        boolean z = r11.a;
        arrayList.add(cdc.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(cdc.C(null));
        arrayList.add(cdc.u("App"));
        a.t();
        a.m();
        arrayList.add(cdc.e(10, ue6.M0(2131751601, null)));
        arrayList.add(cdc.e(37, "Make Memory Dump"));
        cdc i = cdc.i(42, "Experimental settings");
        tm0 tm0Var = hnd.a;
        tm0Var.a();
        i.L(tm0Var.e);
        arrayList.add(i);
        arrayList.add(cdc.C(null));
        arrayList.add(cdc.u("Interface"));
        gl.Q1();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            cdc i3 = cdc.i(34, ue6.M0(2131751577, null));
            i3.L(sja.R0);
            arrayList.add(i3);
        }
        if (sja.e() && i2 >= 31) {
            cdc i4 = cdc.i(31, "New GPU blur");
            i4.L(sja.X);
            arrayList.add(i4);
        }
        cdc i5 = cdc.i(36, "Force Forum Tabs");
        i5.L(sja.m);
        arrayList.add(i5);
        cdc i6 = cdc.i(39, "Frame metrics");
        i6.L(sja.o);
        arrayList.add(i6);
        cdc i7 = cdc.i(46, ue6.M0(2131751789, null));
        i7.L(sja.D0);
        arrayList.add(i7);
        arrayList.add(cdc.C(null));
        arrayList.add(cdc.u("Camera and media"));
        cdc i8 = cdc.i(7, ue6.M0(2131751589, null));
        i8.L(sja.v0);
        arrayList.add(i8);
        cdc i9 = cdc.i(23, ue6.M0(2131751591, null));
        i9.L(it3.g0(getParentActivity()));
        arrayList.add(i9);
        cdc i10 = cdc.i(24, "SurfaceView in stories");
        i10.L(sja.Y);
        arrayList.add(i10);
        cdc i11 = cdc.i(33, "Video qualities debug");
        i11.L(sja.N0);
        arrayList.add(i11);
        arrayList.add(cdc.C(null));
        arrayList.add(cdc.u("Calls"));
        arrayList.add(cdc.e(9, ue6.M0(2131751602, null)));
        arrayList.add(cdc.C(null));
        arrayList.add(cdc.u("WebView"));
        arrayList.add(cdc.e(15, ue6.M0(2131751598, null)));
        cdc i12 = cdc.i(16, ue6.M0(2131751587, null));
        i12.L(sja.F0);
        arrayList.add(i12);
        cdc i13 = cdc.i(32, "Adaptive browser colors");
        i13.L(sja.s0);
        arrayList.add(i13);
        cdc i14 = cdc.i(26, "Invoice Payment");
        i14.L(sja.a0);
        arrayList.add(i14);
        arrayList.add(cdc.C(null));
    }

    public CharSequence Z() {
        return ue6.M0(2131742489, null);
    }

    public void a0(cdc cdcVar, View view) {
        if (cdcVar.d == 1) {
            d51 d = d51.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new b51(d, (byte) 1));
        } else if (cdcVar.a == 29) {
            Object obj = cdcVar.H;
            if (obj instanceof y41) {
                Bundle j = rw6.j(6, "chatMode");
                j.putString("business_link", ((y41) obj).a.link);
                presentFragment(new ov1(j));
            }
        }
    }

    public boolean b0(cdc cdcVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        is8 is8Var = new is8(this, (byte) 24);
        hqa hqaVar = this.simpleActionBar;
        if (hqaVar != null) {
            hqaVar.setBackButtonDrawable(new qd0(false));
            this.simpleActionBar.setTitle(Z());
            this.simpleActionBar.setActionBarMenuOnItemClick(is8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new qd0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(Z());
            this.actionBar.setActionBarMenuOnItemClick(is8Var);
        }
        this.b = new h94(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            xtb.h(zsb.a7, null, this.b);
        }
        va vaVar = new va(this, this, new d9b(this, (byte) 10), new mec(this), new mec(this));
        this.a = vaVar;
        this.b.addView(vaVar, rxe.c(-1.0f, -1));
        h94 h94Var = this.b;
        this.fragmentView = h94Var;
        return h94Var;
    }
}
