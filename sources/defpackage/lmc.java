package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_createBusinessChatLink;
import org.telegram.ui.ActionBar.e;
public abstract class lmc extends e {
    public za a;
    public wa4 b;
    public int c;
    public int d;

    public lmc() {
        super(null);
        this.c = -1;
    }

    public void Z(ArrayList arrayList, jmc jmcVar) {
        arrayList.add(ykc.v("Contacts and chats"));
        arrayList.add(ykc.e(1, wi6.M0(2131751585, null)));
        arrayList.add(ykc.e(2, wi6.M0(2131751579, null)));
        arrayList.add(ykc.e(3, wi6.M0(2131751578, null)));
        arrayList.add(ykc.e(4, wi6.M0(2131751577, null)));
        arrayList.add(ykc.e(5, wi6.M0(2131751580, null)));
        arrayList.add(ykc.E(null));
        arrayList.add(ykc.v("Data"));
        arrayList.add(ykc.e(8, wi6.M0(2131751599, null)));
        arrayList.add(ykc.e(45, "Forget all hints"));
        arrayList.add(ykc.e(35, "Reload app config"));
        boolean z = l21.a;
        arrayList.add(ykc.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(ykc.E(null));
        arrayList.add(ykc.v("App"));
        a.t();
        a.m();
        arrayList.add(ykc.e(10, wi6.M0(2131751600, null)));
        arrayList.add(ykc.e(37, "Make Memory Dump"));
        arrayList.add(ykc.E(null));
        arrayList.add(ykc.v(wi6.M0(2131745067, null)));
        arrayList.add(ykc.e(51, wi6.M0(2131745574, null)));
        arrayList.add(ykc.e(52, wi6.M0(2131753904, null)));
        arrayList.add(ykc.e(53, wi6.M0(2131749002, null)));
        arrayList.add(ykc.e(54, "Offline map"));
        arrayList.add(ykc.E(null));
        arrayList.add(ykc.v("Interface"));
        bm.T1();
        if (Build.VERSION.SDK_INT >= 28) {
            ykc i = ykc.i(34, wi6.M0(2131751576, null));
            i.N(hqa.S0);
            arrayList.add(i);
        }
        ykc i2 = ykc.i(36, "Force Forum Tabs");
        i2.N(hqa.m);
        arrayList.add(i2);
        ykc i3 = ykc.i(39, "Frame metrics");
        i3.N(hqa.n);
        arrayList.add(i3);
        arrayList.add(ykc.E(null));
        arrayList.add(ykc.v("Camera and media"));
        ykc i4 = ykc.i(7, wi6.M0(2131751588, null));
        i4.N(hqa.t0);
        arrayList.add(i4);
        ykc i5 = ykc.i(23, wi6.M0(2131751590, null));
        i5.N(cv3.g0(getParentActivity()));
        arrayList.add(i5);
        ykc i6 = ykc.i(24, "SurfaceView in stories");
        i6.N(hqa.W);
        arrayList.add(i6);
        ykc i7 = ykc.i(33, "Video qualities debug");
        i7.N(hqa.O0);
        arrayList.add(i7);
        arrayList.add(ykc.E(null));
        arrayList.add(ykc.v("Calls"));
        arrayList.add(ykc.e(9, wi6.M0(2131751601, null)));
        arrayList.add(ykc.E(null));
        arrayList.add(ykc.v("WebView"));
        arrayList.add(ykc.e(15, wi6.M0(2131751597, null)));
        ykc i8 = ykc.i(16, wi6.M0(2131751586, null));
        i8.N(hqa.G0);
        arrayList.add(i8);
        ykc i9 = ykc.i(32, "Adaptive browser colors");
        i9.N(hqa.q0);
        arrayList.add(i9);
        ykc i10 = ykc.i(26, "Invoice Payment");
        i10.N(hqa.Y);
        arrayList.add(i10);
        arrayList.add(ykc.E(null));
    }

    public CharSequence a0() {
        return wi6.M0(2131742313, null);
    }

    public void b0(ykc ykcVar, View view) {
        if (ykcVar.d == 1) {
            x51 d = x51.d(this.currentAccount);
            TLMethod_account_createBusinessChatLink tLMethod_account_createBusinessChatLink = new TLMethod_account_createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            tLMethod_account_createBusinessChatLink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(tLMethod_account_createBusinessChatLink, new v51(d, (byte) 1));
        } else if (ykcVar.a == 29) {
            Object obj = ykcVar.H;
            if (obj instanceof s51) {
                Bundle j = j47.j(6, "chatMode");
                j.putString("business_link", ((s51) obj).a.link);
                presentFragment(new zv1(j));
            }
        }
    }

    public boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        ey8 ey8Var = new ey8(this, (byte) 25);
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.setBackButtonDrawable(new pe0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(ey8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new pe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(ey8Var);
        }
        this.b = new wa4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            r1c.h(p0c.U6, null, this.b);
        }
        za zaVar = new za(this, this, new bbb(this, (byte) 11), new kmc(this), new kmc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, n6f.c(-1.0f, -1));
        wa4 wa4Var = this.b;
        this.fragmentView = wa4Var;
        return wa4Var;
    }
}
