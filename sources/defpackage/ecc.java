package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class ecc extends e {
    public va a;
    public k84 b;
    public int c;
    public int d;

    public ecc() {
        super(null);
        this.c = -1;
    }

    public void X(java.util.ArrayList r9, defpackage.ccc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ecc.X(java.util.ArrayList, ccc):void");
    }

    public CharSequence Y() {
        return sc6.M0(2131752698, null);
    }

    public void Z(tac tacVar, View view) {
        if (tacVar.d == 1) {
            s41 d = s41.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new q41(d, (byte) 1));
        } else if (tacVar.a == 29) {
            Object obj = tacVar.H;
            if (obj instanceof n41) {
                Bundle j = uv6.j(6, "chatMode");
                j.putString("business_link", ((n41) obj).a.link);
                presentFragment(new cv1(j));
            }
        }
    }

    public boolean a0(tac tacVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        xp8 xp8Var = new xp8(this, (byte) 25);
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            vnaVar.setBackButtonDrawable(new gd0(false));
            this.simpleActionBar.setTitle(Y());
            this.simpleActionBar.setActionBarMenuOnItemClick(xp8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new gd0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(Y());
            this.actionBar.setActionBarMenuOnItemClick(xp8Var);
        }
        this.b = new k84(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            nrb.h(pqb.a7, null, this.b);
        }
        va vaVar = new va(this, this, new bbb(this, (byte) 9), new dcc(this), new dcc(this));
        this.a = vaVar;
        this.b.addView(vaVar, que.c(-1.0f, -1));
        k84 k84Var = this.b;
        this.fragmentView = k84Var;
        return k84Var;
    }
}
