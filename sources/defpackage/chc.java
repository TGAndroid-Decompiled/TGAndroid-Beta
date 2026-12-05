package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class chc extends e {
    public wa a;
    public ba4 b;
    public int c;
    public int d;

    public chc() {
        super(null);
        this.c = -1;
    }

    public void Z(java.util.ArrayList r9, defpackage.ahc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.chc.Z(java.util.ArrayList, ahc):void");
    }

    public CharSequence a0() {
        return ag6.M0(2131752698, null);
    }

    public void b0(rfc rfcVar, View view) {
        if (rfcVar.d == 1) {
            q51 d = q51.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new o51(d, (byte) 1));
        } else if (rfcVar.a == 29) {
            Object obj = rfcVar.H;
            if (obj instanceof l51) {
                Bundle j = wx6.j(6, "chatMode");
                j.putString("business_link", ((l51) obj).a.link);
                presentFragment(new bw1(j));
            }
        }
    }

    public boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        ku8 ku8Var = new ku8(this, (byte) 24);
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            nsaVar.setBackButtonDrawable(new ee0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(ku8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new ee0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(ku8Var);
        }
        this.b = new ba4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            jwb.h(lvb.a7, null, this.b);
        }
        wa waVar = new wa(this, this, new o6b(this, (byte) 11), new bhc(this), new bhc(this));
        this.a = waVar;
        this.b.addView(waVar, j0f.c(-1.0f, -1));
        ba4 ba4Var = this.b;
        this.fragmentView = ba4Var;
        return ba4Var;
    }
}
