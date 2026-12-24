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
public final class t51 extends lmc implements tw7 {
    public static de e;

    public static int d0(ArrayList arrayList) {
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

    public static void g0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, k0c k0cVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        e R = LaunchActivity.R();
        Activity X = bm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof oya) && ((oya) R.getFragmentView()).J() > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        de[] deVarArr = new de[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = wi6.M0(2131752674, null);
        de deVar = alertDialog$Builder2.a;
        deVar.S = M0;
        q51 q51Var = new q51(activity, k0cVar);
        uz6.e0(i).P(bm.H0(), true);
        q51Var.setInputType(49153);
        q51Var.setTextSize(1, 18.0f);
        q51Var.setText(tL_businessChatLink.title);
        int i2 = p0c.d5;
        r1c.X(q51Var, i2, k0cVar);
        r1c.l(q51Var, 34, p0c.Gi, k0cVar);
        r1c.l(q51Var, 30, p0c.He, null);
        q51Var.setHintText(wi6.M0(2131752676, null));
        q51Var.setSingleLine(true);
        q51Var.setFocusable(true);
        r1c.F(q51Var, p0c.e6, p0c.f6, p0c.j7, k0cVar);
        q51Var.setImeOptions(6);
        q51Var.setBackgroundDrawable(null);
        q51Var.setPadding(0, 0, bm.M(42.0f), 0);
        LinearLayout k = xu2.k(activity, 1);
        TextView textView = new TextView(activity);
        r1c.X(textView, i2, k0cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(wi6.M0(2131752675, null));
        k.addView(textView, n6f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        k.addView(q51Var, n6f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(k);
        deVar.a = bm.M(292.0f);
        q51Var.setOnEditorActionListener(new vf(q51Var, i, tL_businessChatLink, deVarArr, view, (byte) 1));
        alertDialog$Builder2.j(wi6.M0(2131751310, null), new wf(q51Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(wi6.M0(2131752564, null), new yn0((byte) 14));
        if (z) {
            e = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new o51(view, (byte) 0));
            e.setOnShowListener(new ch(q51Var, (byte) 2));
            e.r(250L);
        } else {
            deVar.P = new y0(view, q51Var, (byte) 12);
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new o1(q51Var, (byte) 9));
            deVarArr[0].setOnShowListener(new p51(view, q51Var, (byte) 0));
            deVarArr[0].show();
        }
        deVarArr[0].k0 = false;
        q51Var.setSelection(q51Var.getText().length());
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        String a0;
        String M0 = wi6.M0(2131752685, null);
        String M02 = wi6.M0(2131752678, null);
        ykc ykcVar = new ykc(2);
        ykcVar.m = M0;
        ykcVar.p = M02;
        ykcVar.k = 2131623940;
        arrayList.add(ykcVar);
        jmcVar.V();
        x51 d = x51.d(this.currentAccount);
        if (d.b.size() < pk7.u1(d.a).n4.B2.f()) {
            ykc c = ykc.c(1, 2131231852, wi6.M0(2131752684, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = x51.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ?? obj2 = new Object();
            obj2.a = (TL_account.TL_businessChatLink) obj;
            ykc ykcVar2 = new ykc(29);
            ykcVar2.H = obj2;
            arrayList.add(ykcVar2);
        }
        jmcVar.U();
        TLRPC.User f = znc.h(this.currentAccount).f();
        String l = o40.l(new StringBuilder(), pk7.u1(this.currentAccount).P2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = moc.p(f);
        if (p != null) {
            arrayList3.add(l.concat(p));
        }
        ArrayList v = yx2.r(this.currentAccount).v(6);
        ArrayList v2 = yx2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (d0(v) != 1 || d0(v2) != 2)) {
            StringBuilder m = o40.m(l, "+");
            m.append(f.phone);
            arrayList3.add(m.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = wi6.a0(null, null, 2131752679, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = wi6.a0(null, null, 2131752680, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    pj pjVar = new pj(o40.j("https://", str), (gzb) null);
                    pjVar.f = this;
                    spannableString.setSpan(pjVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(ykc.E(spannableString));
        }
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131752685, null);
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        if (ykcVar.a == 29) {
            Object obj = ykcVar.H;
            if (obj instanceof s51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((s51) obj).a;
                g16 K = g16.K(this, view);
                K.b(2131232117, wi6.M0(2131751723, null), new ys0(tL_businessChatLink, (byte) 13), false);
                K.b(2131232377, wi6.M0(2131748594, null), new Runnable(this) {
                    public final t51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        t51 t51Var = this.b;
                        switch (b) {
                            case 0:
                                t51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t51Var.getResourceProvider(), t51Var.getParentActivity());
                                String M0 = wi6.M0(2131752682, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = wi6.M0(2131752683, null);
                                alertDialog$Builder.j(wi6.M0(2131745913, null), new n11(t51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                t51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, t51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(t51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                t51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232130, wi6.M0(2131745870, null), new Runnable(this) {
                    public final t51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        t51 t51Var = this.b;
                        switch (b) {
                            case 0:
                                t51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t51Var.getResourceProvider(), t51Var.getParentActivity());
                                String M0 = wi6.M0(2131752682, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = wi6.M0(2131752683, null);
                                alertDialog$Builder.j(wi6.M0(2131745913, null), new n11(t51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                t51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, t51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(t51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                t51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232122, wi6.M0(2131751554, null), new Runnable(this) {
                    public final t51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        t51 t51Var = this.b;
                        switch (b) {
                            case 0:
                                t51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t51Var.getResourceProvider(), t51Var.getParentActivity());
                                String M0 = wi6.M0(2131752682, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = wi6.M0(2131752683, null);
                                alertDialog$Builder.j(wi6.M0(2131745913, null), new n11(t51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                t51Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, t51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(t51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                t51Var.startActivityForResult(intent, 500);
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

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(wi6.M0(2131752685, null));
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jmc jmcVar;
        if (i != xw7.L1 && i != xw7.m0) {
            if (i == xw7.M1) {
                Bundle j = j47.j(6, "chatMode");
                j.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new zv1(j));
                return;
            } else if (i == xw7.N1) {
                x51.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
                return;
            } else {
                return;
            }
        }
        za zaVar = this.a;
        if (zaVar != null && (jmcVar = zaVar.g3) != null) {
            jmcVar.O(true);
        }
    }

    public final void e0(TL_account.TL_businessChatLink tL_businessChatLink) {
        g0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        x51.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        de deVar = e;
        if (deVar != null && deVar.isShowing()) {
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
        getNotificationCenter().b(this, xw7.L1);
        getNotificationCenter().b(this, xw7.M1);
        getNotificationCenter().b(this, xw7.N1);
        getNotificationCenter().b(this, xw7.m0);
        x51 d = x51.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        yx2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.L1);
        getNotificationCenter().n(this, xw7.M1);
        getNotificationCenter().n(this, xw7.N1);
        getNotificationCenter().n(this, xw7.m0);
        b41.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
