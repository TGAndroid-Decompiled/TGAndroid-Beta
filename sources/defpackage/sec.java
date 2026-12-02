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
public abstract class sec extends e {
    public va a;
    public h94 b;
    public int c;
    public int d;

    public sec() {
        super(null);
        this.c = -1;
    }

    public void Z(ArrayList arrayList, qec qecVar) {
        arrayList.add(hdc.v("Contacts and chats"));
        arrayList.add(hdc.e(1, ue6.M0(2131751586, null)));
        arrayList.add(hdc.e(2, ue6.M0(2131751580, null)));
        arrayList.add(hdc.e(3, ue6.M0(2131751579, null)));
        arrayList.add(hdc.e(4, ue6.M0(2131751578, null)));
        arrayList.add(hdc.e(5, ue6.M0(2131751581, null)));
        arrayList.add(hdc.D(null));
        arrayList.add(hdc.v("Data"));
        arrayList.add(hdc.e(8, ue6.M0(2131751600, null)));
        arrayList.add(hdc.e(45, "Forget all hints"));
        arrayList.add(hdc.e(35, "Reload app config"));
        boolean z = r11.a;
        arrayList.add(hdc.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(hdc.D(null));
        arrayList.add(hdc.v("App"));
        a.t();
        a.m();
        arrayList.add(hdc.e(10, ue6.M0(2131751601, null)));
        arrayList.add(hdc.e(37, "Make Memory Dump"));
        hdc i = hdc.i(42, "Experimental settings");
        tm0 tm0Var = lnd.a;
        tm0Var.a();
        i.M(tm0Var.e);
        arrayList.add(i);
        arrayList.add(hdc.D(null));
        arrayList.add(hdc.v("Interface"));
        gl.Q1();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            hdc i3 = hdc.i(34, ue6.M0(2131751577, null));
            i3.M(wja.R0);
            arrayList.add(i3);
        }
        if (wja.e() && i2 >= 31) {
            hdc i4 = hdc.i(31, "New GPU blur");
            i4.M(wja.X);
            arrayList.add(i4);
        }
        hdc i5 = hdc.i(36, "Force Forum Tabs");
        i5.M(wja.m);
        arrayList.add(i5);
        hdc i6 = hdc.i(39, "Frame metrics");
        i6.M(wja.o);
        arrayList.add(i6);
        hdc i7 = hdc.i(46, ue6.M0(2131751789, null));
        i7.M(wja.D0);
        arrayList.add(i7);
        arrayList.add(hdc.D(null));
        arrayList.add(hdc.v("Camera and media"));
        hdc i8 = hdc.i(7, ue6.M0(2131751589, null));
        i8.M(wja.v0);
        arrayList.add(i8);
        hdc i9 = hdc.i(23, ue6.M0(2131751591, null));
        i9.M(it3.g0(getParentActivity()));
        arrayList.add(i9);
        hdc i10 = hdc.i(24, "SurfaceView in stories");
        i10.M(wja.Y);
        arrayList.add(i10);
        hdc i11 = hdc.i(33, "Video qualities debug");
        i11.M(wja.N0);
        arrayList.add(i11);
        arrayList.add(hdc.D(null));
        arrayList.add(hdc.v("Calls"));
        arrayList.add(hdc.e(9, ue6.M0(2131751602, null)));
        arrayList.add(hdc.D(null));
        arrayList.add(hdc.v("WebView"));
        arrayList.add(hdc.e(15, ue6.M0(2131751598, null)));
        hdc i12 = hdc.i(16, ue6.M0(2131751587, null));
        i12.M(wja.F0);
        arrayList.add(i12);
        hdc i13 = hdc.i(32, "Adaptive browser colors");
        i13.M(wja.s0);
        arrayList.add(i13);
        hdc i14 = hdc.i(26, "Invoice Payment");
        i14.M(wja.a0);
        arrayList.add(i14);
        arrayList.add(hdc.D(null));
    }

    public CharSequence a0() {
        return ue6.M0(2131742484, null);
    }

    public void b0(hdc hdcVar, View view) {
        if (hdcVar.d == 1) {
            d51 d = d51.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new b51(d, (byte) 1));
        } else if (hdcVar.a == 29) {
            Object obj = hdcVar.H;
            if (obj instanceof y41) {
                Bundle j = rw6.j(6, "chatMode");
                j.putString("business_link", ((y41) obj).a.link);
                presentFragment(new ov1(j));
            }
        }
    }

    public boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        ms8 ms8Var = new ms8(this, (byte) 24);
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar != null) {
            lqaVar.setBackButtonDrawable(new qd0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(ms8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new qd0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(ms8Var);
        }
        this.b = new h94(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            cub.h(etb.a7, null, this.b);
        }
        va vaVar = new va(this, this, new h9b(this, (byte) 10), new rec(this), new rec(this));
        this.a = vaVar;
        this.b.addView(vaVar, vxe.c(-1.0f, -1));
        h94 h94Var = this.b;
        this.fragmentView = h94Var;
        return h94Var;
    }
}
