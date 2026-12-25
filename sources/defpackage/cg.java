package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class cg implements vwc {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;

    public cg(j31 j31Var, hs7 hs7Var, boolean z, boolean[] zArr, e eVar, TLRPC.Chat chat, Activity activity, int i, z6c z6cVar) {
        this.d = j31Var;
        this.e = hs7Var;
        this.c = z;
        this.f = zArr;
        this.g = eVar;
        this.h = chat;
        this.i = activity;
        this.b = i;
        this.j = z6cVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TLRPC.User user;
        int i;
        int i2;
        int i3;
        String str;
        byte b = this.a;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        boolean z = this.c;
        Object obj9 = this.d;
        boolean z2 = false;
        switch (b) {
            case 0:
                hs7 hs7Var = (hs7) obj8;
                boolean[] zArr = (boolean[]) obj7;
                e eVar = (e) obj6;
                TLRPC.Chat chat = (TLRPC.Chat) obj5;
                Activity activity = (Activity) obj4;
                z6c z6cVar = (z6c) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((j31) obj9).c(false);
                if (user2 instanceof TLRPC.TL_userEmpty) {
                    user = null;
                } else {
                    user = user2;
                }
                if (user == null) {
                    hs7Var.p((z || zArr[0]) ? true : true);
                    return;
                }
                pg pgVar = new pg(activity, chat, user, this.b, hs7Var, z6cVar, (byte) 0);
                qg qgVar = new qg(hs7Var, (byte) 0);
                if (eVar != null && eVar.getParentActivity() != null && chat != null) {
                    Context context = eVar.getContext();
                    TLRPC.User f = yuc.h(eVar.getCurrentAccount()).f();
                    boolean V = fh2.V(chat);
                    FrameLayout frameLayout = new FrameLayout(context);
                    frameLayout.setClipToPadding(false);
                    frameLayout.setClipChildren(false);
                    yg0 yg0Var = new yg0(context);
                    le0 le0Var = new le0((z6c) null);
                    le0Var.q(f);
                    yg0Var.setRoundRadius(cn.M(30.0f));
                    yg0Var.g(f, le0Var);
                    frameLayout.addView(yg0Var, eff.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131232071);
                    f8c.s(imageView, d7c.X6, eVar.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                    frameLayout.addView(imageView, eff.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                    mj mjVar = new mj(context);
                    le0 le0Var2 = new le0((z6c) null);
                    le0Var2.q(user);
                    mjVar.setRoundRadius(cn.M(30.0f));
                    mjVar.g(user, le0Var2);
                    frameLayout.addView(mjVar, eff.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                    yg0 yg0Var2 = new yg0(context);
                    le0 le0Var3 = new le0((z6c) null);
                    le0Var3.p(chat);
                    yg0Var2.setRoundRadius(cn.M(12.0f));
                    yg0Var2.g(chat, le0Var3);
                    frameLayout.addView(yg0Var2, eff.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                    ef efVar = alertDialog$Builder.a;
                    efVar.P0 = -1.0f;
                    efVar.Z = frameLayout;
                    if (V) {
                        i = 2131748639;
                    } else {
                        i = 2131748631;
                    }
                    efVar.V = uo6.M0(i, null);
                    if (V) {
                        i2 = 2131748640;
                    } else {
                        i2 = 2131748632;
                    }
                    efVar.X = cn.W2(uo6.a0(null, null, i2, lvc.r(user), chat.title));
                    alertDialog$Builder.g(uo6.M0(2131754163, null), new l0(pgVar, (byte) 13));
                    alertDialog$Builder.h(uo6.M0(2131752532, null), null);
                    if (V) {
                        i3 = 2131748643;
                    } else {
                        i3 = 2131748629;
                    }
                    alertDialog$Builder.j(uo6.M0(i3, null), new l0(qgVar, (byte) 14));
                    efVar.show();
                    View d = efVar.d(-1);
                    if (d instanceof TextView) {
                        f8c.X((TextView) d, d7c.k7, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                hf5 hf5Var = (hf5) obj9;
                TLMethod tLMethod = (TLMethod) obj8;
                ff5 ff5Var = (ff5) obj7;
                df5 df5Var = (df5) obj6;
                ef5 ef5Var = (ef5) obj5;
                ygd ygdVar = (ygd) obj4;
                fe5 fe5Var = (fe5) obj3;
                TL_wallet.walletStakingPrepared walletstakingprepared = (TL_wallet.walletStakingPrepared) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (this.b == hf5Var.n) {
                    hf5Var.o = -1;
                    if (tL_error2 == null) {
                        if (walletstakingprepared == null) {
                            str = "NULL_RESPONSE";
                        } else {
                            String mo4a = ff5Var.mo4a(walletstakingprepared);
                            if (mo4a != null) {
                                rk4.d("wallet staking: prepared value " + walletstakingprepared.value + " refused");
                                fe5Var.a(mo4a);
                                return;
                            }
                            c F = c.F(hf5Var.a);
                            if (F.K()) {
                                fe5Var.a("WALLET_STAKING_TRANSFER_PENDING");
                                return;
                            } else if (walletstakingprepared.value + 5000000 > F.C()) {
                                fe5Var.a("WALLET_STAKING_BALANCE_LOW");
                                return;
                            } else {
                                se5 se5Var = new se5(walletstakingprepared.destination, walletstakingprepared.value, walletstakingprepared.body, null, 3);
                                TL_wallet.WalletStakingAction run = df5Var.run();
                                long a = ef5Var.a(walletstakingprepared);
                                se5Var.k = run;
                                se5Var.l = a;
                                TL_wallet.walletStakingInfo walletstakinginfo = hf5Var.b;
                                F.w0(se5Var, fe5Var, new se(hf5Var, walletstakinginfo, F, (byte) 21), new af5(hf5Var, walletstakinginfo, (byte) 0));
                                return;
                            }
                        }
                    } else {
                        str = tL_error2.text;
                    }
                    if (z && "WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                        ol7 ol7Var = new ol7(hf5Var, tLMethod, ff5Var, df5Var, ef5Var, ygdVar, (byte) 12);
                        hf5Var.p = ol7Var;
                        cn.h3(ol7Var, 1500L);
                        return;
                    }
                    fe5Var.a(str);
                    return;
                }
                return;
        }
    }

    public cg(hf5 hf5Var, int i, boolean z, TLMethod tLMethod, ff5 ff5Var, df5 df5Var, ef5 ef5Var, ygd ygdVar, fe5 fe5Var) {
        this.d = hf5Var;
        this.b = i;
        this.c = z;
        this.e = tLMethod;
        this.f = ff5Var;
        this.g = df5Var;
        this.h = ef5Var;
        this.i = ygdVar;
        this.j = fe5Var;
    }
}
