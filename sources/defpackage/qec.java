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
public abstract class qec extends e {
    public va a;
    public i94 b;
    public int c;
    public int d;

    public qec() {
        super(null);
        this.c = -1;
    }

    public void Y(ArrayList arrayList, oec oecVar) {
        arrayList.add(fdc.v("Contacts and chats"));
        arrayList.add(fdc.e(1, ve6.M0(2131751586, null)));
        arrayList.add(fdc.e(2, ve6.M0(2131751580, null)));
        arrayList.add(fdc.e(3, ve6.M0(2131751579, null)));
        arrayList.add(fdc.e(4, ve6.M0(2131751578, null)));
        arrayList.add(fdc.e(5, ve6.M0(2131751581, null)));
        arrayList.add(fdc.D(null));
        arrayList.add(fdc.v("Data"));
        arrayList.add(fdc.e(8, ve6.M0(2131751600, null)));
        arrayList.add(fdc.e(45, "Forget all hints"));
        arrayList.add(fdc.e(35, "Reload app config"));
        boolean z = r11.a;
        arrayList.add(fdc.e(29, "Clear Mini Apps Permissions and Files"));
        arrayList.add(fdc.D(null));
        arrayList.add(fdc.v("App"));
        a.t();
        a.m();
        arrayList.add(fdc.e(10, ve6.M0(2131751601, null)));
        arrayList.add(fdc.e(37, "Make Memory Dump"));
        fdc i = fdc.i(42, "Experimental settings");
        tm0 tm0Var = knd.a;
        tm0Var.a();
        i.M(tm0Var.e);
        arrayList.add(i);
        arrayList.add(fdc.D(null));
        arrayList.add(fdc.v("Interface"));
        gl.Q1();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            fdc i3 = fdc.i(34, ve6.M0(2131751577, null));
            i3.M(vja.R0);
            arrayList.add(i3);
        }
        if (vja.e() && i2 >= 31) {
            fdc i4 = fdc.i(31, "New GPU blur");
            i4.M(vja.X);
            arrayList.add(i4);
        }
        fdc i5 = fdc.i(36, "Force Forum Tabs");
        i5.M(vja.m);
        arrayList.add(i5);
        fdc i6 = fdc.i(39, "Frame metrics");
        i6.M(vja.o);
        arrayList.add(i6);
        fdc i7 = fdc.i(46, ve6.M0(2131751789, null));
        i7.M(vja.D0);
        arrayList.add(i7);
        arrayList.add(fdc.D(null));
        arrayList.add(fdc.v("Camera and media"));
        fdc i8 = fdc.i(7, ve6.M0(2131751589, null));
        i8.M(vja.v0);
        arrayList.add(i8);
        fdc i9 = fdc.i(23, ve6.M0(2131751591, null));
        i9.M(jt3.g0(getParentActivity()));
        arrayList.add(i9);
        fdc i10 = fdc.i(24, "SurfaceView in stories");
        i10.M(vja.Y);
        arrayList.add(i10);
        fdc i11 = fdc.i(33, "Video qualities debug");
        i11.M(vja.N0);
        arrayList.add(i11);
        arrayList.add(fdc.D(null));
        arrayList.add(fdc.v("Calls"));
        arrayList.add(fdc.e(9, ve6.M0(2131751602, null)));
        arrayList.add(fdc.D(null));
        arrayList.add(fdc.v("WebView"));
        arrayList.add(fdc.e(15, ve6.M0(2131751598, null)));
        fdc i12 = fdc.i(16, ve6.M0(2131751587, null));
        i12.M(vja.F0);
        arrayList.add(i12);
        fdc i13 = fdc.i(32, "Adaptive browser colors");
        i13.M(vja.s0);
        arrayList.add(i13);
        fdc i14 = fdc.i(26, "Invoice Payment");
        i14.M(vja.a0);
        arrayList.add(i14);
        arrayList.add(fdc.D(null));
    }

    public CharSequence Z() {
        return ve6.M0(2131742489, null);
    }

    public void a0(fdc fdcVar, View view) {
        if (fdcVar.d == 1) {
            d51 d = d51.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new b51(d, (byte) 1));
        } else if (fdcVar.a == 29) {
            Object obj = fdcVar.H;
            if (obj instanceof y41) {
                Bundle j = sw6.j(6, "chatMode");
                j.putString("business_link", ((y41) obj).a.link);
                presentFragment(new ov1(j));
            }
        }
    }

    public boolean b0(fdc fdcVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        ls8 ls8Var = new ls8(this, (byte) 24);
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            kqaVar.setBackButtonDrawable(new qd0(false));
            this.simpleActionBar.setTitle(Z());
            this.simpleActionBar.setActionBarMenuOnItemClick(ls8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new qd0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(Z());
            this.actionBar.setActionBarMenuOnItemClick(ls8Var);
        }
        this.b = new i94(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            aub.h(ctb.a7, null, this.b);
        }
        va vaVar = new va(this, this, new g9b(this, (byte) 10), new pec(this), new pec(this));
        this.a = vaVar;
        this.b.addView(vaVar, uxe.c(-1.0f, -1));
        i94 i94Var = this.b;
        this.fragmentView = i94Var;
        return i94Var;
    }
}
