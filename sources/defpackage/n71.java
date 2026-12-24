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
public final class n71 extends uuc implements f38 {
    public static ef e;

    public static int k0(ArrayList arrayList) {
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

    public static void n0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, h8c h8cVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        e R = LaunchActivity.R();
        Activity X = cn.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof i6b) && ((i6b) R.getFragmentView()).J() > cn.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ef[] efVarArr = new ef[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = xo6.M0(2131752642, null);
        ef efVar = alertDialog$Builder2.a;
        efVar.V = M0;
        k71 k71Var = new k71(activity, h8cVar);
        x57.e0(i).P(cn.H0(), true);
        k71Var.setInputType(49153);
        k71Var.setTextSize(1, 18.0f);
        k71Var.setText(tL_businessChatLink.title);
        int i2 = l8c.d5;
        n9c.X(k71Var, i2, h8cVar);
        n9c.l(k71Var, 34, l8c.Gi, h8cVar);
        n9c.l(k71Var, 30, l8c.He, null);
        k71Var.setHintText(xo6.M0(2131752644, null));
        k71Var.setSingleLine(true);
        k71Var.setFocusable(true);
        n9c.F(k71Var, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        k71Var.setImeOptions(6);
        k71Var.setBackgroundDrawable(null);
        k71Var.setPadding(0, 0, cn.M(42.0f), 0);
        LinearLayout m = rl4.m(activity, 1);
        TextView textView = new TextView(activity);
        n9c.X(textView, i2, h8cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(xo6.M0(2131752643, null));
        m.addView(textView, mgf.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(k71Var, mgf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        efVar.a = cn.M(292.0f);
        k71Var.setOnEditorActionListener(new wg(k71Var, i, tL_businessChatLink, efVarArr, view, (byte) 1));
        alertDialog$Builder2.j(xo6.M0(2131751277, null), new xg(k71Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(xo6.M0(2131752532, null), new po0((byte) 16));
        if (z) {
            e = efVar;
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new i71(view, (byte) 0));
            e.setOnShowListener(new di(k71Var, (byte) 2));
            e.r(250L);
        } else {
            efVar.S = new x0(view, k71Var, (byte) 13);
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new n1(k71Var, (byte) 9));
            efVarArr[0].setOnShowListener(new j71(view, k71Var, (byte) 0));
            efVarArr[0].show();
        }
        efVarArr[0].n0 = false;
        k71Var.setSelection(k71Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(xo6.M0(2131752653, null));
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        suc sucVar;
        if (i != j38.L1 && i != j38.m0) {
            if (i == j38.M1) {
                Bundle i3 = dg9.i(6, "chatMode");
                i3.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new yx1(i3));
                return;
            } else if (i == j38.N1) {
                r71.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
                return;
            } else {
                return;
            }
        }
        za zaVar = this.a;
        if (zaVar != null && (sucVar = zaVar.j3) != null) {
            sucVar.O(true);
        }
    }

    @Override
    public final void g0(ArrayList arrayList, suc sucVar) {
        String a0;
        String M0 = xo6.M0(2131752653, null);
        String M02 = xo6.M0(2131752646, null);
        htc htcVar = new htc(2);
        htcVar.m = M0;
        htcVar.p = M02;
        htcVar.k = 2131623940;
        arrayList.add(htcVar);
        sucVar.V();
        r71 d = r71.d(this.currentAccount);
        if (d.b.size() < pq7.v1(d.a).r4.B2.f()) {
            htc c = htc.c(1, 2131231853, xo6.M0(2131752652, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = r71.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ?? obj2 = new Object();
            obj2.a = (TL_account.TL_businessChatLink) obj;
            htc htcVar2 = new htc(29);
            htcVar2.H = obj2;
            arrayList.add(htcVar2);
        }
        sucVar.U();
        TLRPC.User f = hwc.h(this.currentAccount).f();
        String k = y50.k(new StringBuilder(), pq7.v1(this.currentAccount).S2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = uwc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = j03.r(this.currentAccount).v(6);
        ArrayList v2 = j03.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (k0(v) != 1 || k0(v2) != 2)) {
            StringBuilder l = y50.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = xo6.a0(null, null, 2131752647, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = xo6.a0(null, null, 2131752648, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    qk qkVar = new qk(y50.i("https://", str), (c7c) null);
                    qkVar.f = this;
                    spannableString.setSpan(qkVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(htc.E(spannableString));
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return xo6.M0(2131752653, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(htc htcVar, View view) {
        if (htcVar.a == 29) {
            Object obj = htcVar.H;
            if (obj instanceof m71) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((m71) obj).a;
                g76 K = g76.K(this, view);
                K.b(2131232118, xo6.M0(2131751690, null), new qu0(tL_businessChatLink, (byte) 14), false);
                K.b(2131232378, xo6.M0(2131748561, null), new Runnable(this) {
                    public final n71 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n71 n71Var = this.b;
                        switch (b) {
                            case 0:
                                n71Var.l0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n71Var.getResourceProvider(), n71Var.getParentActivity());
                                String M0 = xo6.M0(2131752650, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = xo6.M0(2131752651, null);
                                alertDialog$Builder.j(xo6.M0(2131745882, null), new g31(n71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                n71Var.showDialog(efVar);
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, n71Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(n71Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n71Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232131, xo6.M0(2131745839, null), new Runnable(this) {
                    public final n71 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n71 n71Var = this.b;
                        switch (b) {
                            case 0:
                                n71Var.l0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n71Var.getResourceProvider(), n71Var.getParentActivity());
                                String M0 = xo6.M0(2131752650, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = xo6.M0(2131752651, null);
                                alertDialog$Builder.j(xo6.M0(2131745882, null), new g31(n71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                n71Var.showDialog(efVar);
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, n71Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(n71Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n71Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232123, xo6.M0(2131751521, null), new Runnable(this) {
                    public final n71 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n71 n71Var = this.b;
                        switch (b) {
                            case 0:
                                n71Var.l0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n71Var.getResourceProvider(), n71Var.getParentActivity());
                                String M0 = xo6.M0(2131752650, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = xo6.M0(2131752651, null);
                                alertDialog$Builder.j(xo6.M0(2131745882, null), new g31(n71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                n71Var.showDialog(efVar);
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, n71Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(n71Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n71Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, true);
                K.Z(this.a.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void l0(TL_account.TL_businessChatLink tL_businessChatLink) {
        n0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final void m0(TL_account.TL_businessChatLink tL_businessChatLink) {
        r71.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ef efVar = e;
        if (efVar != null && efVar.isShowing()) {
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
        getNotificationCenter().b(this, j38.L1);
        getNotificationCenter().b(this, j38.M1);
        getNotificationCenter().b(this, j38.N1);
        getNotificationCenter().b(this, j38.m0);
        r71 d = r71.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        j03.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.L1);
        getNotificationCenter().n(this, j38.M1);
        getNotificationCenter().n(this, j38.N1);
        getNotificationCenter().n(this, j38.m0);
        w51.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
