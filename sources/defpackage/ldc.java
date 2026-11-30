package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class ldc extends e {
    public wa a;
    public m84 b;
    public int c;
    public int d;

    public ldc() {
        super(null);
        this.c = -1;
    }

    public void Y(java.util.ArrayList r9, defpackage.jdc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ldc.Y(java.util.ArrayList, jdc):void");
    }

    public CharSequence Z() {
        return xd6.M0(2131752698, null);
    }

    public void a0(acc accVar, View view) {
        if (accVar.d == 1) {
            s41 d = s41.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new q41(d, (byte) 1));
        } else if (accVar.a == 29) {
            Object obj = accVar.H;
            if (obj instanceof n41) {
                Bundle j = uv6.j(6, "chatMode");
                j.putString("business_link", ((n41) obj).a.link);
                presentFragment(new cv1(j));
            }
        }
    }

    public boolean b0(acc accVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        fr8 fr8Var = new fr8(this, (byte) 25);
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.setBackButtonDrawable(new gd0(false));
            this.simpleActionBar.setTitle(Z());
            this.simpleActionBar.setActionBarMenuOnItemClick(fr8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new gd0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(Z());
            this.actionBar.setActionBarMenuOnItemClick(fr8Var);
        }
        this.b = new m84(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            vsb.h(xrb.a7, null, this.b);
        }
        wa waVar = new wa(this, this, new b8b(this, (byte) 10), new kdc(this), new kdc(this));
        this.a = waVar;
        this.b.addView(waVar, rwe.c(-1.0f, -1));
        m84 m84Var = this.b;
        this.fragmentView = m84Var;
        return m84Var;
    }
}
