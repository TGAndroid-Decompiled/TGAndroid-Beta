package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public abstract class pcc extends e {
    public wa a;
    public e94 b;
    public int c;
    public int d;

    public pcc() {
        super(null);
        this.c = -1;
    }

    public void Z(java.util.ArrayList r9, defpackage.ncc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcc.Z(java.util.ArrayList, ncc):void");
    }

    public CharSequence a0() {
        return nd6.M0(2131752674, null);
    }

    public void b0(ebc ebcVar, View view) {
        if (ebcVar.d == 1) {
            r51 d = r51.d(this.currentAccount);
            TL_account.createBusinessChatLink createbusinesschatlink = new TL_account.createBusinessChatLink();
            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
            createbusinesschatlink.link = tL_inputBusinessChatLink;
            tL_inputBusinessChatLink.message = "";
            ConnectionsManager.getInstance(d.a).sendRequest(createbusinesschatlink, new p51(d, (byte) 1));
        } else if (ebcVar.a == 29) {
            Object obj = ebcVar.H;
            if (obj instanceof m51) {
                Bundle j = ow6.j(6, "chatMode");
                j.putString("business_link", ((m51) obj).a.link);
                presentFragment(new zv1(j));
            }
        }
    }

    public boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override
    public View createView(Context context) {
        eq8 eq8Var = new eq8(this, (byte) 25);
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            eoaVar.setBackButtonDrawable(new ge0(false));
            this.simpleActionBar.setTitle(a0());
            this.simpleActionBar.setActionBarMenuOnItemClick(eq8Var);
        } else {
            this.actionBar.setBackButtonDrawable(new ge0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(a0());
            this.actionBar.setActionBarMenuOnItemClick(eq8Var);
        }
        this.b = new e94(context, null, (byte) 3);
        if (!useSimpleActionBar()) {
            asb.h(brb.a7, null, this.b);
        }
        wa waVar = new wa(this, this, new jbb(this, (byte) 9), new occ(this), new occ(this));
        this.a = waVar;
        this.b.addView(waVar, dve.c(-1.0f, -1));
        e94 e94Var = this.b;
        this.fragmentView = e94Var;
        return e94Var;
    }
}
