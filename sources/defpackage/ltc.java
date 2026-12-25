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
public abstract class ltc extends e {
    public za a;
    public lf4 b;
    public int c;
    public int d;

    public ltc() {
        super(null);
        this.c = -1;
    }

    @Override
    public View createView(Context context) {
        y39 y39Var = new y39(this, (byte) 24);
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.setBackButtonDrawable(new ag0(false));
            this.simpleActionBar.setTitle(h0());
            this.simpleActionBar.setActionBarMenuOnItemClick(y39Var);
        } else {
            this.actionBar.setBackButtonDrawable(new ag0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(h0());
            this.actionBar.setActionBarMenuOnItemClick(y39Var);
        }
        this.b = new lf4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            f8c.h(d7c.U6, null, this.b);
        }
        za zaVar = new za(this, this, new aib(this, (byte) 11), new ktc(this), new ktc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, eff.c(-1.0f, -1));
        lf4 lf4Var = this.b;
        this.fragmentView = lf4Var;
        return lf4Var;
    }

    public void g0(ArrayList arrayList, jtc jtcVar) {
        arrayList.add(yrc.v("Contacts and chats"));
        arrayList.add(yrc.e(1, uo6.M0(2131751552, null)));
        arrayList.add(yrc.e(2, uo6.M0(2131751546, null)));
        arrayList.add(yrc.e(3, uo6.M0(2131751545, null)));
        arrayList.add(yrc.e(4, uo6.M0(2131751544, null)));
        arrayList.add(yrc.e(5, uo6.M0(2131751547, null)));
        arrayList.add(yrc.E(null));
        arrayList.add(yrc.v("Data"));
        arrayList.add(yrc.e(8, uo6.M0(2131751566, null)));
        arrayList.add(yrc.e(45, "Forget all hints"));
        arrayList.add(yrc.e(35, "Reload app config"));
        boolean z = e41.a;
        arrayList.add(yrc.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(yrc.E(null));
        arrayList.add(yrc.v("App"));
        a.t();
        a.m();
        arrayList.add(yrc.e(10, uo6.M0(2131751567, null)));
        arrayList.add(yrc.e(37, "Make Memory Dump"));
        arrayList.add(yrc.E(null));
        arrayList.add(yrc.v(uo6.M0(2131745039, null)));
        arrayList.add(yrc.e(51, uo6.M0(2131745546, null)));
        arrayList.add(yrc.e(52, uo6.M0(2131753872, null)));
        arrayList.add(yrc.e(53, uo6.M0(2131748972, null)));
        arrayList.add(yrc.E(null));
        arrayList.add(yrc.v("Interface"));
        cn.T1();
        if (Build.VERSION.SDK_INT >= 28) {
            yrc i = yrc.i(34, uo6.M0(2131751543, null));
            i.N(xwa.R0);
            arrayList.add(i);
        }
        yrc i2 = yrc.i(36, "Force Forum Tabs");
        i2.N(xwa.m);
        arrayList.add(i2);
        yrc i3 = yrc.i(39, "Frame metrics");
        i3.N(xwa.n);
        arrayList.add(i3);
        arrayList.add(yrc.E(null));
        arrayList.add(yrc.v("Camera and media"));
        yrc i4 = yrc.i(7, uo6.M0(2131751555, null));
        i4.N(xwa.t0);
        arrayList.add(i4);
        yrc i5 = yrc.i(23, uo6.M0(2131751557, null));
        i5.N(uy3.g0(getParentActivity()));
        arrayList.add(i5);
        yrc i6 = yrc.i(24, "SurfaceView in stories");
        i6.N(xwa.W);
        arrayList.add(i6);
        yrc i7 = yrc.i(33, "Video qualities debug");
        i7.N(xwa.N0);
        arrayList.add(i7);
        arrayList.add(yrc.E(null));
        arrayList.add(yrc.v("Calls"));
        arrayList.add(yrc.e(9, uo6.M0(2131751568, null)));
        arrayList.add(yrc.E(null));
        arrayList.add(yrc.v("WebView"));
        arrayList.add(yrc.e(15, uo6.M0(2131751564, null)));
        yrc i8 = yrc.i(16, uo6.M0(2131751553, null));
        i8.N(xwa.F0);
        arrayList.add(i8);
        yrc i9 = yrc.i(32, "Adaptive browser colors");
        i9.N(xwa.q0);
        arrayList.add(i9);
        yrc i10 = yrc.i(26, "Invoice Payment");
        i10.N(xwa.Y);
        arrayList.add(i10);
        arrayList.add(yrc.E(null));
    }

    public CharSequence h0() {
        return uo6.M0(2131742285, null);
    }

    public void i0(yrc yrcVar, View view) {
        if (yrcVar.d == 1) {
            p71 d = p71.d(this.currentAccount);
            TLMethod_account_createBusinessChatLink tLMethod_account_createBusinessChatLink = new TLMethod_account_createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            tLMethod_account_createBusinessChatLink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(tLMethod_account_createBusinessChatLink, new n71(d, (byte) 1));
        } else if (yrcVar.a == 29) {
            Object obj = yrcVar.H;
            if (obj instanceof k71) {
                Bundle i = hd9.i(6, "chatMode");
                i.putString("business_link", ((k71) obj).a.link);
                presentFragment(new wx1(i));
            }
        }
    }

    public boolean j0(yrc yrcVar, View view) {
        return false;
    }
}
