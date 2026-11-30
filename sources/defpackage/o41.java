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
public final class o41 extends ldc implements hq7 {
    public static id e;

    public static int c0(ArrayList arrayList) {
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

    public static void f0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, trb trbVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        e Q = LaunchActivity.Q();
        Activity X = hl.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof rqa) && ((rqa) Q.getFragmentView()).Q() > hl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        id[] idVarArr = new id[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = xd6.M0(2131752672, null);
        id idVar = alertDialog$Builder2.a;
        idVar.S = M0;
        l41 l41Var = new l41(activity, trbVar);
        qu6.d0(i).O(hl.G0(), true);
        l41Var.setInputType(49153);
        l41Var.setTextSize(1, 18.0f);
        l41Var.setText(tL_businessChatLink.title);
        int i2 = xrb.j5;
        vsb.X(l41Var, i2, trbVar);
        vsb.l(l41Var, 34, xrb.Oi, trbVar);
        vsb.l(l41Var, 30, xrb.Ne, null);
        l41Var.setHintText(xd6.M0(2131752674, null));
        l41Var.setSingleLine(true);
        l41Var.setFocusable(true);
        vsb.F(l41Var, xrb.k6, xrb.l6, xrb.p7, trbVar);
        l41Var.setImeOptions(6);
        l41Var.setBackgroundDrawable(null);
        l41Var.setPadding(0, 0, hl.M(42.0f), 0);
        LinearLayout l = se4.l(activity, 1);
        TextView textView = new TextView(activity);
        vsb.X(textView, i2, trbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(xd6.M0(2131752673, null));
        l.addView(textView, rwe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(l41Var, rwe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(l);
        idVar.a = hl.M(292.0f);
        l41Var.setOnEditorActionListener(new af(l41Var, i, tL_businessChatLink, idVarArr, view, (byte) 1));
        alertDialog$Builder2.j(xd6.M0(2131751311, null), new bf(l41Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(xd6.M0(2131752562, null), new rm0((byte) 14));
        if (z) {
            e = idVar;
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new j41(view, (byte) 0));
            e.setOnShowListener(new ig(l41Var, (byte) 2));
            e.q(250L);
        } else {
            idVar.P = new y0(view, l41Var, (byte) 11);
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new o1(l41Var, (byte) 9));
            idVarArr[0].setOnShowListener(new k41(view, l41Var, (byte) 0));
            idVarArr[0].show();
        }
        idVarArr[0].k0 = false;
        l41Var.setSelection(l41Var.getText().length());
    }

    @Override
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        String a0;
        String M0 = xd6.M0(2131752683, null);
        String M02 = xd6.M0(2131752676, null);
        acc accVar = new acc(2);
        accVar.m = M0;
        accVar.p = M02;
        accVar.k = 2131623940;
        arrayList.add(accVar);
        jdcVar.V();
        s41 d = s41.d(this.currentAccount);
        if (d.b.size() < ef7.s1(d.a).l4.v2.f()) {
            acc c = acc.c(1, 2131231847, xd6.M0(2131752682, null));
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
            acc accVar2 = new acc(29);
            accVar2.H = obj2;
            arrayList.add(accVar2);
        }
        jdcVar.U();
        TLRPC.User f = wec.h(this.currentAccount).f();
        String k = b00.k(new StringBuilder(), ef7.s1(this.currentAccount).N2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = jfc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = wv2.r(this.currentAccount).v(6);
        ArrayList v2 = wv2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (c0(v) != 1 || c0(v2) != 2)) {
            StringBuilder l = b00.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = xd6.a0(null, null, 2131752677, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = xd6.a0(null, null, 2131752678, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    vi viVar = new vi(b00.i("https://", str), (pqb) null);
                    viVar.f = this;
                    spannableString.setSpan(viVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(acc.C(spannableString));
        }
    }

    @Override
    public final CharSequence Z() {
        return xd6.M0(2131752683, null);
    }

    @Override
    public final boolean b0(acc accVar, View view) {
        if (accVar.a == 29) {
            Object obj = accVar.H;
            if (obj instanceof n41) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((n41) obj).a;
                jw5 K = jw5.K(this, view);
                K.b(2131232111, xd6.M0(2131751724, null), new fv0(tL_businessChatLink, (byte) 10), false);
                K.b(2131232371, xd6.M0(2131748671, null), new Runnable(this) {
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
                                o41Var.d0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o41Var.getResourceProvider(), o41Var.getParentActivity());
                                String M0 = xd6.M0(2131752680, null);
                                id idVar = alertDialog$Builder.a;
                                idVar.S = M0;
                                idVar.U = xd6.M0(2131752681, null);
                                alertDialog$Builder.j(xd6.M0(2131746040, null), new i01(o41Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                o41Var.showDialog(idVar);
                                TextView textView = (TextView) idVar.c(-1);
                                if (textView != null) {
                                    vsb.X(textView, xrb.q7, o41Var.getResourceProvider());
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
                K.b(2131232124, xd6.M0(2131745997, null), new Runnable(this) {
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
                                o41Var.d0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o41Var.getResourceProvider(), o41Var.getParentActivity());
                                String M0 = xd6.M0(2131752680, null);
                                id idVar = alertDialog$Builder.a;
                                idVar.S = M0;
                                idVar.U = xd6.M0(2131752681, null);
                                alertDialog$Builder.j(xd6.M0(2131746040, null), new i01(o41Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                o41Var.showDialog(idVar);
                                TextView textView = (TextView) idVar.c(-1);
                                if (textView != null) {
                                    vsb.X(textView, xrb.q7, o41Var.getResourceProvider());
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
                K.b(2131232116, xd6.M0(2131751555, null), new Runnable(this) {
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
                                o41Var.d0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o41Var.getResourceProvider(), o41Var.getParentActivity());
                                String M0 = xd6.M0(2131752680, null);
                                id idVar = alertDialog$Builder.a;
                                idVar.S = M0;
                                idVar.U = xd6.M0(2131752681, null);
                                alertDialog$Builder.j(xd6.M0(2131746040, null), new i01(o41Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                o41Var.showDialog(idVar);
                                TextView textView = (TextView) idVar.c(-1);
                                if (textView != null) {
                                    vsb.X(textView, xrb.q7, o41Var.getResourceProvider());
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

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(xd6.M0(2131752683, null));
        this.b.setBackground(null);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        return this.fragmentView;
    }

    public final void d0(TL_account.TL_businessChatLink tL_businessChatLink) {
        f0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jdc jdcVar;
        if (i != lq7.J1 && i != lq7.k0) {
            if (i == lq7.K1) {
                Bundle j = uv6.j(6, "chatMode");
                j.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new cv1(j));
                return;
            } else if (i == lq7.L1) {
                s41.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
                return;
            } else {
                return;
            }
        }
        wa waVar = this.a;
        if (waVar != null && (jdcVar = waVar.g3) != null) {
            jdcVar.O(true);
        }
    }

    public final void e0(TL_account.TL_businessChatLink tL_businessChatLink) {
        s41.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        id idVar = e;
        if (idVar != null && idVar.isShowing()) {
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
        getNotificationCenter().b(this, lq7.J1);
        getNotificationCenter().b(this, lq7.K1);
        getNotificationCenter().b(this, lq7.L1);
        getNotificationCenter().b(this, lq7.k0);
        s41 d = s41.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        wv2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.J1);
        getNotificationCenter().n(this, lq7.K1);
        getNotificationCenter().n(this, lq7.L1);
        getNotificationCenter().n(this, lq7.k0);
        w21.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
