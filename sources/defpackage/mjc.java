package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class mjc extends e {
    public za a;
    public wa4 b;
    public int c;
    public int d;

    public mjc() {
        super(null);
        this.c = -1;
    }

    public void a0(java.util.ArrayList r9, defpackage.kjc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mjc.a0(java.util.ArrayList, kjc):void");
    }

    public CharSequence b0() {
        return fi6.M0(2131752700, null);
    }

    public void c0(zhc zhcVar, View view) {
        if (zhcVar.d == 1) {
            a61 d = a61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new y51(d, (byte) 1));
        } else if (zhcVar.a == 29) {
            Object obj = zhcVar.H;
            if (obj instanceof v51) {
                Bundle j = a37.j(6, "chatMode");
                j.putString("business_link", ((v51) obj).a.link);
                presentFragment(new gw1(j));
            }
        }
    }

    @Override
    public View createView(Context context) {
        lw8 lw8Var = new lw8(this, (byte) 24);
        yua yuaVar = this.simpleActionBar;
        if (yuaVar != null) {
            yuaVar.setBackButtonDrawable(new pe0(false));
            this.simpleActionBar.setTitle(b0());
            this.simpleActionBar.setActionBarMenuOnItemClick(lw8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new pe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(b0());
            this.actionBar.setActionBarMenuOnItemClick(lw8Var);
        }
        this.b = new wa4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            xyb.h(vxb.U6, null, this.b);
        }
        za zaVar = new za(this, this, new c9b(this, (byte) 11), new ljc(this), new ljc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, x2f.c(-1.0f, -1));
        wa4 wa4Var = this.b;
        this.fragmentView = wa4Var;
        return wa4Var;
    }

    public boolean d0(zhc zhcVar, View view) {
        return false;
    }
}
