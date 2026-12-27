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
public final class h71 extends yde implements a38 {
    public static df e;

    public static int l0(ArrayList arrayList) {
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

    public static void o0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, krd krdVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        e R = LaunchActivity.R();
        Activity X = an.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof b6b) && ((b6b) R.getFragmentView()).J() > an.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        df[] dfVarArr = new df[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = qo6.M0(2131752642, null);
        df dfVar = alertDialog$Builder2.a;
        dfVar.V = M0;
        e71 e71Var = new e71(activity, krdVar);
        q57.e0(i).P(an.H0(), true);
        e71Var.setInputType(49153);
        e71Var.setTextSize(1, 18.0f);
        e71Var.setText(tL_businessChatLink.title);
        int i2 = ord.d5;
        qsd.X(e71Var, i2, krdVar);
        qsd.l(e71Var, 34, ord.Gi, krdVar);
        qsd.l(e71Var, 30, ord.He, null);
        e71Var.setHintText(qo6.M0(2131752644, null));
        e71Var.setSingleLine(true);
        e71Var.setFocusable(true);
        qsd.F(e71Var, ord.e6, ord.f6, ord.j7, krdVar);
        e71Var.setImeOptions(6);
        e71Var.setBackgroundDrawable(null);
        e71Var.setPadding(0, 0, an.M(42.0f), 0);
        LinearLayout m = kl4.m(activity, 1);
        TextView textView = new TextView(activity);
        qsd.X(textView, i2, krdVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(qo6.M0(2131752643, null));
        m.addView(textView, tzg.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(e71Var, tzg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        dfVar.a = an.M(292.0f);
        e71Var.setOnEditorActionListener(new vg(e71Var, i, tL_businessChatLink, dfVarArr, view, (byte) 1));
        alertDialog$Builder2.j(qo6.M0(2131751277, null), new wg(e71Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(qo6.M0(2131752532, null), new lo0((byte) 16));
        if (z) {
            e = dfVar;
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new c71(view, (byte) 0));
            e.setOnShowListener(new ci(e71Var, (byte) 2));
            e.r(250L);
        } else {
            dfVar.S = new x0(view, e71Var, (byte) 13);
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new n1(e71Var, (byte) 9));
            dfVarArr[0].setOnShowListener(new d71(view, e71Var, (byte) 0));
            dfVarArr[0].show();
        }
        dfVarArr[0].n0 = false;
        e71Var.setSelection(e71Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(qo6.M0(2131752653, null));
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wde wdeVar;
        if (i != e38.L1 && i != e38.m0) {
            if (i == e38.M1) {
                Bundle i3 = de9.i(6, "chatMode");
                i3.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new rx1(i3));
                return;
            } else if (i == e38.N1) {
                l71.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
                return;
            } else {
                return;
            }
        }
        za zaVar = this.a;
        if (zaVar != null && (wdeVar = zaVar.j3) != null) {
            wdeVar.O(true);
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, wde wdeVar) {
        String a0;
        String M0 = qo6.M0(2131752653, null);
        String M02 = qo6.M0(2131752646, null);
        lce lceVar = new lce(2);
        lceVar.m = M0;
        lceVar.p = M02;
        lceVar.k = 2131623940;
        arrayList.add(lceVar);
        wdeVar.V();
        l71 d = l71.d(this.currentAccount);
        if (d.b.size() < kq7.w1(d.a).r4.D2.f()) {
            lce c = lce.c(1, 2131231853, qo6.M0(2131752652, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = l71.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ?? obj2 = new Object();
            obj2.a = (TL_account.TL_businessChatLink) obj;
            lce lceVar2 = new lce(29);
            lceVar2.H = obj2;
            arrayList.add(lceVar2);
        }
        wdeVar.U();
        TLRPC.User f = mfe.h(this.currentAccount).f();
        String k = w50.k(new StringBuilder(), kq7.w1(this.currentAccount).S2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = zfe.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = b03.r(this.currentAccount).v(6);
        ArrayList v2 = b03.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (l0(v) != 1 || l0(v2) != 2)) {
            StringBuilder l = w50.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = qo6.a0(null, null, 2131752647, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = qo6.a0(null, null, 2131752648, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    pk pkVar = new pk(w50.i("https://", str), (gqd) null);
                    pkVar.f = this;
                    spannableString.setSpan(pkVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(lce.E(spannableString));
        }
    }

    @Override
    public final CharSequence i0() {
        return qo6.M0(2131752653, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean k0(lce lceVar, View view) {
        if (lceVar.a == 29) {
            Object obj = lceVar.H;
            if (obj instanceof g71) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((g71) obj).a;
                y66 K = y66.K(this, view);
                K.b(2131232118, qo6.M0(2131751690, null), new lu0(tL_businessChatLink, (byte) 14), false);
                K.b(2131232378, qo6.M0(2131748564, null), new Runnable(this) {
                    public final h71 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        h71 h71Var = this.b;
                        switch (b) {
                            case 0:
                                h71Var.m0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h71Var.getResourceProvider(), h71Var.getParentActivity());
                                String M0 = qo6.M0(2131752650, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = qo6.M0(2131752651, null);
                                alertDialog$Builder.j(qo6.M0(2131745885, null), new a31(h71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                h71Var.showDialog(dfVar);
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    qsd.X(textView, ord.k7, h71Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(h71Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                h71Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232131, qo6.M0(2131745842, null), new Runnable(this) {
                    public final h71 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        h71 h71Var = this.b;
                        switch (b) {
                            case 0:
                                h71Var.m0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h71Var.getResourceProvider(), h71Var.getParentActivity());
                                String M0 = qo6.M0(2131752650, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = qo6.M0(2131752651, null);
                                alertDialog$Builder.j(qo6.M0(2131745885, null), new a31(h71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                h71Var.showDialog(dfVar);
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    qsd.X(textView, ord.k7, h71Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(h71Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                h71Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232123, qo6.M0(2131751521, null), new Runnable(this) {
                    public final h71 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        h71 h71Var = this.b;
                        switch (b) {
                            case 0:
                                h71Var.m0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h71Var.getResourceProvider(), h71Var.getParentActivity());
                                String M0 = qo6.M0(2131752650, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = qo6.M0(2131752651, null);
                                alertDialog$Builder.j(qo6.M0(2131745885, null), new a31(h71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                h71Var.showDialog(dfVar);
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    qsd.X(textView, ord.k7, h71Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(h71Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                h71Var.startActivityForResult(intent, 500);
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

    public final void m0(TL_account.TL_businessChatLink tL_businessChatLink) {
        o0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final void n0(TL_account.TL_businessChatLink tL_businessChatLink) {
        l71.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        df dfVar = e;
        if (dfVar != null && dfVar.isShowing()) {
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
        getNotificationCenter().b(this, e38.L1);
        getNotificationCenter().b(this, e38.M1);
        getNotificationCenter().b(this, e38.N1);
        getNotificationCenter().b(this, e38.m0);
        l71 d = l71.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        b03.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.L1);
        getNotificationCenter().n(this, e38.M1);
        getNotificationCenter().n(this, e38.N1);
        getNotificationCenter().n(this, e38.m0);
        q51.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
