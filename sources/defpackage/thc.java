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
public abstract class thc extends e {
    public ya a;
    public ia4 b;
    public int c;
    public int d;

    public thc() {
        super(null);
        this.c = -1;
    }

    public void a0(ArrayList arrayList, rhc rhcVar) {
        arrayList.add(ggc.v("Contacts and chats"));
        arrayList.add(ggc.e(1, jh6.M0(2131751588, null)));
        arrayList.add(ggc.e(2, jh6.M0(2131751582, null)));
        arrayList.add(ggc.e(3, jh6.M0(2131751581, null)));
        arrayList.add(ggc.e(4, jh6.M0(2131751580, null)));
        arrayList.add(ggc.e(5, jh6.M0(2131751583, null)));
        arrayList.add(ggc.D(null));
        arrayList.add(ggc.v("Data"));
        arrayList.add(ggc.e(8, jh6.M0(2131751602, null)));
        arrayList.add(ggc.e(45, "Forget all hints"));
        arrayList.add(ggc.e(35, "Reload app config"));
        boolean z = o21.a;
        arrayList.add(ggc.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(ggc.D(null));
        arrayList.add(ggc.v("App"));
        a.t();
        a.m();
        arrayList.add(ggc.e(10, jh6.M0(2131751603, null)));
        arrayList.add(ggc.e(37, "Make Memory Dump"));
        arrayList.add(ggc.D(null));
        arrayList.add(ggc.v(jh6.M0(2131745133, null)));
        arrayList.add(ggc.e(51, jh6.M0(2131745640, null)));
        arrayList.add(ggc.e(52, jh6.M0(2131753904, null)));
        arrayList.add(ggc.e(53, jh6.M0(2131749060, null)));
        arrayList.add(ggc.D(null));
        arrayList.add(ggc.v("Interface"));
        am.S1();
        if (Build.VERSION.SDK_INT >= 28) {
            ggc i = ggc.i(34, jh6.M0(2131751579, null));
            i.M(uma.Q0);
            arrayList.add(i);
        }
        ggc i2 = ggc.i(36, "Force Forum Tabs");
        i2.M(uma.m);
        arrayList.add(i2);
        ggc i3 = ggc.i(50, "New profile design");
        i3.M(uma.n);
        arrayList.add(i3);
        ggc i4 = ggc.i(39, "Frame metrics");
        i4.M(uma.o);
        arrayList.add(i4);
        ggc i5 = ggc.i(46, jh6.M0(2131751791, null));
        i5.M(uma.C0);
        arrayList.add(i5);
        arrayList.add(ggc.D(null));
        arrayList.add(ggc.v("Camera and media"));
        ggc i6 = ggc.i(7, jh6.M0(2131751591, null));
        i6.M(uma.u0);
        arrayList.add(i6);
        ggc i7 = ggc.i(23, jh6.M0(2131751593, null));
        i7.M(ku3.g0(getParentActivity()));
        arrayList.add(i7);
        ggc i8 = ggc.i(24, "SurfaceView in stories");
        i8.M(uma.X);
        arrayList.add(i8);
        ggc i9 = ggc.i(33, "Video qualities debug");
        i9.M(uma.M0);
        arrayList.add(i9);
        arrayList.add(ggc.D(null));
        arrayList.add(ggc.v("Calls"));
        arrayList.add(ggc.e(9, jh6.M0(2131751604, null)));
        arrayList.add(ggc.D(null));
        arrayList.add(ggc.v("WebView"));
        arrayList.add(ggc.e(15, jh6.M0(2131751600, null)));
        ggc i10 = ggc.i(16, jh6.M0(2131751589, null));
        i10.M(uma.E0);
        arrayList.add(i10);
        ggc i11 = ggc.i(32, "Adaptive browser colors");
        i11.M(uma.r0);
        arrayList.add(i11);
        ggc i12 = ggc.i(26, "Invoice Payment");
        i12.M(uma.Z);
        arrayList.add(i12);
        arrayList.add(ggc.D(null));
    }

    public CharSequence b0() {
        return jh6.M0(2131742416, null);
    }

    public void c0(ggc ggcVar, View view) {
        if (ggcVar.d == 1) {
            a61 d = a61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new y51(d, (byte) 1));
        } else if (ggcVar.a == 29) {
            Object obj = ggcVar.H;
            if (obj instanceof v51) {
                Bundle j = xz6.j(6, "chatMode");
                j.putString("business_link", ((v51) obj).a.link);
                presentFragment(new hw1(j));
            }
        }
    }

    @Override
    public View createView(Context context) {
        mv8 mv8Var = new mv8(this, (byte) 24);
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            qtaVar.setBackButtonDrawable(new oe0(false));
            this.simpleActionBar.setTitle(b0());
            this.simpleActionBar.setActionBarMenuOnItemClick(mv8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new oe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(b0());
            this.actionBar.setActionBarMenuOnItemClick(mv8Var);
        }
        this.b = new ia4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            hxb.h(jwb.a7, null, this.b);
        }
        ya yaVar = new ya(this, this, new p7b(this, (byte) 11), new shc(this), new shc(this), (byte) 5);
        this.a = yaVar;
        this.b.addView(yaVar, b1f.c(-1.0f, -1));
        ia4 ia4Var = this.b;
        this.fragmentView = ia4Var;
        return ia4Var;
    }

    public boolean d0(ggc ggcVar, View view) {
        return false;
    }
}
