package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class o41 extends ecc implements ap7 {
    public static hd e;

    public static int b0(ArrayList arrayList) {
        boolean z = true;
        boolean z2 = false;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) arrayList.get(i);
            if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowChatParticipants)) {
                if (!(privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants)) {
                    if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowUsers)) {
                        if (!(privacyRule instanceof TLRPC.TL_privacyValueDisallowUsers)) {
                            if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowPremium) && z) {
                                if (privacyRule instanceof TLRPC.TL_privacyValueAllowAll) {
                                    z = false;
                                } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowAll) {
                                    z = true;
                                } else {
                                    z = true;
                                }
                            }
                        }
                    }
                }
                z2 = true;
            }
        }
        if (!z || (z && z2)) {
            return 0;
        }
        if (z) {
            return 2;
        }
        return 1;
    }

    public static void e0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, kqb kqbVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        e Q = LaunchActivity.Q();
        Activity X = gl.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof jpa) && ((jpa) Q.getFragmentView()).Q() > gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        hd[] hdVarArr = new hd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = sc6.M0(2131752672, null);
        hd hdVar = alertDialog$Builder2.a;
        hdVar.S = M0;
        l41 l41Var = new l41(activity, kqbVar);
        ot6.d0(i).O(gl.G0(), true);
        l41Var.setInputType(49153);
        l41Var.setTextSize(1, 18.0f);
        l41Var.setText(tL_businessChatLink.title);
        int i2 = pqb.j5;
        nrb.X(l41Var, i2, kqbVar);
        nrb.l(l41Var, 34, pqb.Oi, kqbVar);
        nrb.l(l41Var, 30, pqb.Ne, null);
        l41Var.setHintText(sc6.M0(2131752674, null));
        l41Var.setSingleLine(true);
        l41Var.setFocusable(true);
        nrb.F(l41Var, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        l41Var.setImeOptions(6);
        l41Var.setBackgroundDrawable(null);
        l41Var.setPadding(0, 0, gl.M(42.0f), 0);
        LinearLayout m = ks2.m(activity, 1);
        TextView textView = new TextView(activity);
        nrb.X(textView, i2, kqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(sc6.M0(2131752673, null));
        m.addView(textView, que.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(l41Var, que.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        hdVar.a = gl.M(292.0f);
        l41Var.setOnEditorActionListener(new ze(l41Var, i, tL_businessChatLink, hdVarArr, view, (byte) 1));
        alertDialog$Builder2.j(sc6.M0(2131751311, null), new af(l41Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(sc6.M0(2131752562, null), new rm0((byte) 14));
        if (z) {
            e = hdVar;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new j41(view, (byte) 0));
            e.setOnShowListener(new hg(l41Var, (byte) 2));
            e.q(250L);
        } else {
            hdVar.P = new y0(view, l41Var, (byte) 11);
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new o1(l41Var, (byte) 9));
            hdVarArr[0].setOnShowListener(new k41(view, l41Var, (byte) 0));
            hdVarArr[0].show();
        }
        hdVarArr[0].k0 = false;
        l41Var.setSelection(l41Var.getText().length());
    }

    @Override
    public final void X(ArrayList arrayList, ccc cccVar) {
        String a0;
        String M0 = sc6.M0(2131752683, null);
        String M02 = sc6.M0(2131752676, null);
        tac tacVar = new tac(2);
        tacVar.m = M0;
        tacVar.p = M02;
        tacVar.k = 2131623940;
        arrayList.add(tacVar);
        cccVar.V();
        s41 d = s41.d(this.currentAccount);
        if (d.b.size() < ce7.s1(d.a).l4.u2.f()) {
            tac c = tac.c(1, 2131231847, sc6.M0(2131752682, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = s41.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ?? obj2 = new Object();
            obj2.a = (TL_account.TL_businessChatLink) obj;
            tac tacVar2 = new tac(29);
            tacVar2.H = obj2;
            arrayList.add(tacVar2);
        }
        cccVar.U();
        TLRPC.User f = pdc.h(this.currentAccount).f();
        String k = b00.k(new StringBuilder(), ce7.s1(this.currentAccount).N2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = cec.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = uv2.r(this.currentAccount).v(6);
        ArrayList v2 = uv2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (b0(v) != 1 || b0(v2) != 2)) {
            StringBuilder l = b00.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = sc6.a0(null, null, 2131752677, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = sc6.a0(null, null, 2131752678, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    ui uiVar = new ui(b00.i("https://", str), (hpb) null);
                    uiVar.f = this;
                    spannableString.setSpan(uiVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(tac.C(spannableString));
        }
    }

    @Override
    public final CharSequence Y() {
        return sc6.M0(2131752683, null);
    }

    @Override
    public final boolean a0(tac tacVar, View view) {
        if (tacVar.a == 29) {
            Object obj = tacVar.H;
            if (obj instanceof n41) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((n41) obj).a;
                gv5 K = gv5.K(this, view);
                K.b(2131232111, sc6.M0(2131751724, null), new fv0(tL_businessChatLink, (byte) 10), false);
                K.b(2131232371, sc6.M0(2131748671, null), new Runnable(this) {
                    public final o41 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        o41 o41Var = this.b;
                        switch (b) {
                            case 0:
                                o41Var.c0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o41Var.getResourceProvider(), o41Var.getParentActivity());
                                String M0 = sc6.M0(2131752680, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.M0(2131752681, null);
                                alertDialog$Builder.j(sc6.M0(2131746040, null), new i01(o41Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                o41Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, o41Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(o41Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                o41Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232124, sc6.M0(2131745997, null), new Runnable(this) {
                    public final o41 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        o41 o41Var = this.b;
                        switch (b) {
                            case 0:
                                o41Var.c0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o41Var.getResourceProvider(), o41Var.getParentActivity());
                                String M0 = sc6.M0(2131752680, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.M0(2131752681, null);
                                alertDialog$Builder.j(sc6.M0(2131746040, null), new i01(o41Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                o41Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, o41Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(o41Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                o41Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232116, sc6.M0(2131751555, null), new Runnable(this) {
                    public final o41 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        o41 o41Var = this.b;
                        switch (b) {
                            case 0:
                                o41Var.c0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o41Var.getResourceProvider(), o41Var.getParentActivity());
                                String M0 = sc6.M0(2131752680, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.M0(2131752681, null);
                                alertDialog$Builder.j(sc6.M0(2131746040, null), new i01(o41Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                o41Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, o41Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(o41Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                o41Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, true);
                K.Z(this.a.Y0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void c0(TL_account.TL_businessChatLink tL_businessChatLink) {
        e0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(sc6.M0(2131752683, null));
        this.b.setBackground(null);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        return this.fragmentView;
    }

    public final void d0(TL_account.TL_businessChatLink tL_businessChatLink) {
        s41.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ccc cccVar;
        if (i != ep7.J1 && i != ep7.k0) {
            if (i == ep7.K1) {
                Bundle j = uv6.j(6, "chatMode");
                j.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new cv1(j));
                return;
            } else if (i == ep7.L1) {
                s41.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
                return;
            } else {
                return;
            }
        }
        va vaVar = this.a;
        if (vaVar != null && (cccVar = vaVar.g3) != null) {
            cccVar.O(true);
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        hd hdVar = e;
        if (hdVar != null && hdVar.isShowing()) {
            if (z) {
                e.dismiss();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ep7.J1);
        getNotificationCenter().b(this, ep7.K1);
        getNotificationCenter().b(this, ep7.L1);
        getNotificationCenter().b(this, ep7.k0);
        s41 d = s41.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        uv2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.J1);
        getNotificationCenter().n(this, ep7.K1);
        getNotificationCenter().n(this, ep7.L1);
        getNotificationCenter().n(this, ep7.k0);
        w21.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
