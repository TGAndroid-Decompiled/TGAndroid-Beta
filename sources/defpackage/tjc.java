package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class tjc extends e {
    public za a;
    public ya4 b;
    public int c;
    public int d;

    public tjc() {
        super(null);
        this.c = -1;
    }

    public void a0(java.util.ArrayList r9, defpackage.rjc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tjc.a0(java.util.ArrayList, rjc):void");
    }

    public CharSequence b0() {
        return hi6.M0(2131752700, null);
    }

    public void c0(gic gicVar, View view) {
        if (gicVar.d == 1) {
            a61 d = a61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new y51(d, (byte) 1));
        } else if (gicVar.a == 29) {
            Object obj = gicVar.H;
            if (obj instanceof v51) {
                Bundle j = d37.j(6, "chatMode");
                j.putString("business_link", ((v51) obj).a.link);
                presentFragment(new gw1(j));
            }
        }
    }

    @Override
    public View createView(Context context) {
        ow8 ow8Var = new ow8(this, (byte) 24);
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null) {
            bvaVar.setBackButtonDrawable(new pe0(false));
            this.simpleActionBar.setTitle(b0());
            this.simpleActionBar.setActionBarMenuOnItemClick(ow8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new pe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(b0());
            this.actionBar.setActionBarMenuOnItemClick(ow8Var);
        }
        this.b = new ya4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            ezb.h(cyb.U6, null, this.b);
        }
        za zaVar = new za(this, this, new f9b(this, (byte) 11), new sjc(this), new sjc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, h3f.c(-1.0f, -1));
        ya4 ya4Var = this.b;
        this.fragmentView = ya4Var;
        return ya4Var;
    }

    public boolean d0(gic gicVar, View view) {
        return false;
    }
}
