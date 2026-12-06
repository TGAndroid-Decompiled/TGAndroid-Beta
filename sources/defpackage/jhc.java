package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class jhc extends e {
    public ya a;
    public fa4 b;
    public int c;
    public int d;

    public jhc() {
        super(null);
        this.c = -1;
    }

    public void Z(java.util.ArrayList r9, defpackage.hhc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jhc.Z(java.util.ArrayList, hhc):void");
    }

    public CharSequence a0() {
        return fg6.M0(2131752699, null);
    }

    public void b0(yfc yfcVar, View view) {
        if (yfcVar.d == 1) {
            v51 d = v51.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new t51(d, (byte) 1));
        } else if (yfcVar.a == 29) {
            Object obj = yfcVar.H;
            if (obj instanceof q51) {
                Bundle j = ez6.j(6, "chatMode");
                j.putString("business_link", ((q51) obj).a.link);
                presentFragment(new gw1(j));
            }
        }
    }

    public boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        qu8 qu8Var = new qu8(this, (byte) 24);
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.setBackButtonDrawable(new je0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(qu8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new je0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(qu8Var);
        }
        this.b = new fa4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            qwb.h(svb.a7, null, this.b);
        }
        ya yaVar = new ya(this, this, new x6b(this, (byte) 11), new ihc(this), new ihc(this));
        this.a = yaVar;
        this.b.addView(yaVar, n0f.c(-1.0f, -1));
        fa4 fa4Var = this.b;
        this.fragmentView = fa4Var;
        return fa4Var;
    }
}
