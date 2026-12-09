package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class dic extends e {
    public za a;
    public ja4 b;
    public int c;
    public int d;

    public dic() {
        super(null);
        this.c = -1;
    }

    public void Z(java.util.ArrayList r9, defpackage.bic r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dic.Z(java.util.ArrayList, bic):void");
    }

    public CharSequence a0() {
        return kh6.M0(2131752699, null);
    }

    public void b0(sgc sgcVar, View view) {
        if (sgcVar.d == 1) {
            a61 d = a61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new y51(d, (byte) 1));
        } else if (sgcVar.a == 29) {
            Object obj = sgcVar.H;
            if (obj instanceof v51) {
                Bundle j = j07.j(6, "chatMode");
                j.putString("business_link", ((v51) obj).a.link);
                presentFragment(new kw1(j));
            }
        }
    }

    public boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        vv8 vv8Var = new vv8(this, (byte) 24);
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.setBackButtonDrawable(new oe0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(vv8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new oe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(vv8Var);
        }
        this.b = new ja4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            lxb.h(nwb.a7, null, this.b);
        }
        za zaVar = new za(this, this, new u7b(this, (byte) 11), new cic(this), new cic(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, k1f.c(-1.0f, -1));
        ja4 ja4Var = this.b;
        this.fragmentView = ja4Var;
        return ja4Var;
    }
}
