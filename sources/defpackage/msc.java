package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class msc extends e {
    public za a;
    public je4 b;
    public int c;
    public int d;

    public msc() {
        super(null);
        this.c = -1;
    }

    @Override
    public View createView(Context context) {
        h39 h39Var = new h39(this, (byte) 25);
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.setBackButtonDrawable(new af0(false));
            this.simpleActionBar.setTitle(h0());
            this.simpleActionBar.setActionBarMenuOnItemClick(h39Var);
        } else {
            this.actionBar.setBackButtonDrawable(new af0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(h0());
            this.actionBar.setActionBarMenuOnItemClick(h39Var);
        }
        this.b = new je4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            m7c.h(j6c.U6, null, this.b);
        }
        za zaVar = new za(this, this, new bhb(this, (byte) 11), new lsc(this), new lsc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, zdf.c(-1.0f, -1));
        je4 je4Var = this.b;
        this.fragmentView = je4Var;
        return je4Var;
    }

    public void g0(java.util.ArrayList r9, defpackage.ksc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.msc.g0(java.util.ArrayList, ksc):void");
    }

    public CharSequence h0() {
        return on6.M0(2131752700, null);
    }

    public void i0(zqc zqcVar, View view) {
        if (zqcVar.d == 1) {
            r61 d = r61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new p61(d, (byte) 1));
        } else if (zqcVar.a == 29) {
            Object obj = zqcVar.H;
            if (obj instanceof m61) {
                Bundle j = le9.j(6, "chatMode");
                j.putString("business_link", ((m61) obj).a.link);
                presentFragment(new zw1(j));
            }
        }
    }

    public boolean j0(zqc zqcVar, View view) {
        return false;
    }
}
