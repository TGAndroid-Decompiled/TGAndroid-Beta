package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class vjc extends e {
    public za a;
    public za4 b;
    public int c;
    public int d;

    public vjc() {
        super(null);
        this.c = -1;
    }

    public void a0(java.util.ArrayList r9, defpackage.tjc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjc.a0(java.util.ArrayList, tjc):void");
    }

    public CharSequence b0() {
        return ii6.M0(2131752700, null);
    }

    public void c0(iic iicVar, View view) {
        if (iicVar.d == 1) {
            a61 d = a61.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new y51(d, (byte) 1));
        } else if (iicVar.a == 29) {
            Object obj = iicVar.H;
            if (obj instanceof v51) {
                Bundle j = e37.j(6, "chatMode");
                j.putString("business_link", ((v51) obj).a.link);
                presentFragment(new gw1(j));
            }
        }
    }

    @Override
    public View createView(Context context) {
        pw8 pw8Var = new pw8(this, (byte) 24);
        cva cvaVar = this.simpleActionBar;
        if (cvaVar != null) {
            cvaVar.setBackButtonDrawable(new pe0(false));
            this.simpleActionBar.setTitle(b0());
            this.simpleActionBar.setActionBarMenuOnItemClick(pw8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new pe0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(b0());
            this.actionBar.setActionBarMenuOnItemClick(pw8Var);
        }
        this.b = new za4(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            gzb.h(eyb.U6, null, this.b);
        }
        za zaVar = new za(this, this, new g9b(this, (byte) 11), new ujc(this), new ujc(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, j3f.c(-1.0f, -1));
        za4 za4Var = this.b;
        this.fragmentView = za4Var;
        return za4Var;
    }

    public boolean d0(iic iicVar, View view) {
        return false;
    }
}
