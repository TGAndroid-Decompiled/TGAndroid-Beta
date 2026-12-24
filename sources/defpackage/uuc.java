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
public abstract class uuc extends e {
    public za a;
    public nf4 b;
    public int c;
    public int d;

    public uuc() {
        super(null);
        this.c = -1;
    }

    @Override
    public View createView(Context context) {
        v49 v49Var = new v49(this, (byte) 25);
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            v4bVar.setBackButtonDrawable(new ag0(false));
            this.simpleActionBar.setTitle(h0());
            this.simpleActionBar.setActionBarMenuOnItemClick(v49Var);
        } else {
            this.actionBar.setBackButtonDrawable(new ag0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(h0());
            this.actionBar.setActionBarMenuOnItemClick(v49Var);
        }
        this.b = new nf4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            n9c.h(l8c.U6, null, this.b);
        }
        za zaVar = new za(this, this, new zib(this, (byte) 11), new tuc(this), new tuc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, mgf.c(-1.0f, -1));
        nf4 nf4Var = this.b;
        this.fragmentView = nf4Var;
        return nf4Var;
    }

    public void g0(ArrayList arrayList, suc sucVar) {
        arrayList.add(htc.v("Contacts and chats"));
        arrayList.add(htc.e(1, xo6.M0(2131751552, null)));
        arrayList.add(htc.e(2, xo6.M0(2131751546, null)));
        arrayList.add(htc.e(3, xo6.M0(2131751545, null)));
        arrayList.add(htc.e(4, xo6.M0(2131751544, null)));
        arrayList.add(htc.e(5, xo6.M0(2131751547, null)));
        arrayList.add(htc.E(null));
        arrayList.add(htc.v("Data"));
        arrayList.add(htc.e(8, xo6.M0(2131751566, null)));
        arrayList.add(htc.e(45, "Forget all hints"));
        arrayList.add(htc.e(35, "Reload app config"));
        boolean z = g41.a;
        arrayList.add(htc.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(htc.E(null));
        arrayList.add(htc.v("App"));
        a.t();
        a.m();
        arrayList.add(htc.e(10, xo6.M0(2131751567, null)));
        arrayList.add(htc.e(37, "Make Memory Dump"));
        arrayList.add(htc.E(null));
        arrayList.add(htc.v(xo6.M0(2131745036, null)));
        arrayList.add(htc.e(51, xo6.M0(2131745543, null)));
        arrayList.add(htc.e(52, xo6.M0(2131753872, null)));
        arrayList.add(htc.e(53, xo6.M0(2131748969, null)));
        arrayList.add(htc.e(54, "Offline map"));
        arrayList.add(htc.E(null));
        arrayList.add(htc.v("Interface"));
        cn.T1();
        if (Build.VERSION.SDK_INT >= 28) {
            htc i = htc.i(34, xo6.M0(2131751543, null));
            i.N(yxa.R0);
            arrayList.add(i);
        }
        htc i2 = htc.i(36, "Force Forum Tabs");
        i2.N(yxa.m);
        arrayList.add(i2);
        htc i3 = htc.i(39, "Frame metrics");
        i3.N(yxa.n);
        arrayList.add(i3);
        arrayList.add(htc.E(null));
        arrayList.add(htc.v("Camera and media"));
        htc i4 = htc.i(7, xo6.M0(2131751555, null));
        i4.N(yxa.t0);
        arrayList.add(i4);
        htc i5 = htc.i(23, xo6.M0(2131751557, null));
        i5.N(wy3.g0(getParentActivity()));
        arrayList.add(i5);
        htc i6 = htc.i(24, "SurfaceView in stories");
        i6.N(yxa.W);
        arrayList.add(i6);
        htc i7 = htc.i(33, "Video qualities debug");
        i7.N(yxa.N0);
        arrayList.add(i7);
        arrayList.add(htc.E(null));
        arrayList.add(htc.v("Calls"));
        arrayList.add(htc.e(9, xo6.M0(2131751568, null)));
        arrayList.add(htc.E(null));
        arrayList.add(htc.v("WebView"));
        arrayList.add(htc.e(15, xo6.M0(2131751564, null)));
        htc i8 = htc.i(16, xo6.M0(2131751553, null));
        i8.N(yxa.F0);
        arrayList.add(i8);
        htc i9 = htc.i(32, "Adaptive browser colors");
        i9.N(yxa.q0);
        arrayList.add(i9);
        htc i10 = htc.i(26, "Invoice Payment");
        i10.N(yxa.Y);
        arrayList.add(i10);
        arrayList.add(htc.E(null));
    }

    public CharSequence h0() {
        return xo6.M0(2131742282, null);
    }

    public void i0(htc htcVar, View view) {
        if (htcVar.d == 1) {
            r71 d = r71.d(this.currentAccount);
            TLMethod_account_createBusinessChatLink tLMethod_account_createBusinessChatLink = new TLMethod_account_createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            tLMethod_account_createBusinessChatLink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(tLMethod_account_createBusinessChatLink, new p71(d, (byte) 1));
        } else if (htcVar.a == 29) {
            Object obj = htcVar.H;
            if (obj instanceof m71) {
                Bundle i = dg9.i(6, "chatMode");
                i.putString("business_link", ((m71) obj).a.link);
                presentFragment(new yx1(i));
            }
        }
    }

    public boolean j0(htc htcVar, View view) {
        return false;
    }
}
