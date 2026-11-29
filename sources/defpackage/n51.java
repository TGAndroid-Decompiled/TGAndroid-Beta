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
public final class n51 extends pcc implements kp7 {
    public static ie e;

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

    public static void g0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, wqb wqbVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        e Q = LaunchActivity.Q();
        Activity W = hm.W(activity);
        if (W != null) {
            view = W.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof rpa) && ((rpa) Q.getFragmentView()).Q() > hm.L(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ie[] ieVarArr = new ie[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = nd6.M0(2131752648, null);
        ie ieVar = alertDialog$Builder2.a;
        ieVar.S = M0;
        k51 k51Var = new k51(activity, wqbVar);
        iu6.d0(i).O(hm.F0(), true);
        k51Var.setInputType(49153);
        k51Var.setTextSize(1, 18.0f);
        k51Var.setText(tL_businessChatLink.title);
        int i2 = brb.j5;
        asb.X(k51Var, i2, wqbVar);
        asb.l(k51Var, 34, brb.Oi, wqbVar);
        asb.l(k51Var, 30, brb.Ne, null);
        k51Var.setHintText(nd6.M0(2131752650, null));
        k51Var.setSingleLine(true);
        k51Var.setFocusable(true);
        asb.F(k51Var, brb.k6, brb.l6, brb.p7, wqbVar);
        k51Var.setImeOptions(6);
        k51Var.setBackgroundDrawable(null);
        k51Var.setPadding(0, 0, hm.L(42.0f), 0);
        LinearLayout m = ht2.m(activity, 1);
        TextView textView = new TextView(activity);
        asb.X(textView, i2, wqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(nd6.M0(2131752649, null));
        m.addView(textView, dve.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(k51Var, dve.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        ieVar.a = hm.L(292.0f);
        k51Var.setOnEditorActionListener(new bg(k51Var, i, tL_businessChatLink, ieVarArr, view, (byte) 1));
        alertDialog$Builder2.j(nd6.M0(2131751287, null), new cg(k51Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(nd6.M0(2131752538, null), new rn0((byte) 14));
        if (z) {
            e = ieVar;
            ieVarArr[0] = ieVar;
            ieVar.setOnDismissListener(new i51(view, (byte) 0));
            e.setOnShowListener(new ih(k51Var, (byte) 2));
            e.q(250L);
        } else {
            ieVar.P = new y0(view, k51Var, (byte) 12);
            ieVarArr[0] = ieVar;
            ieVar.setOnDismissListener(new o1(k51Var, (byte) 9));
            ieVarArr[0].setOnShowListener(new j51((byte) 0, view, k51Var));
            ieVarArr[0].show();
        }
        ieVarArr[0].k0 = false;
        k51Var.setSelection(k51Var.getText().length());
    }

    @Override
    public final void Z(ArrayList arrayList, ncc nccVar) {
        String a0;
        String M0 = nd6.M0(2131752659, null);
        String M02 = nd6.M0(2131752652, null);
        ebc ebcVar = new ebc(2);
        ebcVar.m = M0;
        ebcVar.p = M02;
        ebcVar.k = 2131623940;
        arrayList.add(ebcVar);
        nccVar.V();
        r51 d = r51.d(this.currentAccount);
        if (d.b.size() < ye7.t1(d.a).m4.u2.f()) {
            ebc c = ebc.c(1, 2131231845, nd6.M0(2131752658, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = r51.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ?? obj2 = new Object();
            obj2.a = (TL_account.TL_businessChatLink) obj;
            ebc ebcVar2 = new ebc(29);
            ebcVar2.H = obj2;
            arrayList.add(ebcVar2);
        }
        nccVar.U();
        TLRPC.User f = aec.h(this.currentAccount).f();
        String k = b10.k(new StringBuilder(), ye7.t1(this.currentAccount).N2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = nec.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = rw2.r(this.currentAccount).v(6);
        ArrayList v2 = rw2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (d0(v) != 1 || d0(v2) != 2)) {
            StringBuilder l = b10.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = nd6.a0(null, null, 2131752653, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = nd6.a0(null, null, 2131752654, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    vj vjVar = new vj(b10.i("https://", str), (spb) null);
                    vjVar.f = this;
                    spannableString.setSpan(vjVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(ebc.C(spannableString));
        }
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131752659, null);
    }

    @Override
    public final boolean c0(ebc ebcVar, View view) {
        if (ebcVar.a == 29) {
            Object obj = ebcVar.H;
            if (obj instanceof m51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((m51) obj).a;
                bw5 I = bw5.I(this, view);
                I.b(2131232109, nd6.M0(2131751700, null), new vs0(tL_businessChatLink, (byte) 12), false);
                I.b(2131232369, nd6.M0(2131748647, null), new Runnable(this) {
                    public final n51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n51 n51Var = this.b;
                        switch (b) {
                            case 0:
                                n51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n51Var.getResourceProvider(), n51Var.getParentActivity());
                                String M0 = nd6.M0(2131752656, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.M0(2131752657, null);
                                alertDialog$Builder.j(nd6.M0(2131746016, null), new h11(n51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                n51Var.showDialog(ieVar);
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, n51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(n51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                I.b(2131232122, nd6.M0(2131745973, null), new Runnable(this) {
                    public final n51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n51 n51Var = this.b;
                        switch (b) {
                            case 0:
                                n51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n51Var.getResourceProvider(), n51Var.getParentActivity());
                                String M0 = nd6.M0(2131752656, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.M0(2131752657, null);
                                alertDialog$Builder.j(nd6.M0(2131746016, null), new h11(n51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                n51Var.showDialog(ieVar);
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, n51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(n51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                I.b(2131232114, nd6.M0(2131751531, null), new Runnable(this) {
                    public final n51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n51 n51Var = this.b;
                        switch (b) {
                            case 0:
                                n51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n51Var.getResourceProvider(), n51Var.getParentActivity());
                                String M0 = nd6.M0(2131752656, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.M0(2131752657, null);
                                alertDialog$Builder.j(nd6.M0(2131746016, null), new h11(n51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                n51Var.showDialog(ieVar);
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, n51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(n51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, true);
                I.X(this.a.X0(view, false));
                I.a0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(nd6.M0(2131752659, null));
        this.b.setBackground(null);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ncc nccVar;
        if (i != op7.J1 && i != op7.k0) {
            if (i == op7.K1) {
                Bundle j = ow6.j(6, "chatMode");
                j.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new zv1(j));
                return;
            } else if (i == op7.L1) {
                r51.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
                return;
            } else {
                return;
            }
        }
        wa waVar = this.a;
        if (waVar != null && (nccVar = waVar.g3) != null) {
            nccVar.O(true);
        }
    }

    public final void e0(TL_account.TL_businessChatLink tL_businessChatLink) {
        g0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        r51.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ie ieVar = e;
        if (ieVar != null && ieVar.isShowing()) {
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
        getNotificationCenter().b(this, op7.J1);
        getNotificationCenter().b(this, op7.K1);
        getNotificationCenter().b(this, op7.L1);
        getNotificationCenter().b(this, op7.k0);
        r51 d = r51.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        rw2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.J1);
        getNotificationCenter().n(this, op7.K1);
        getNotificationCenter().n(this, op7.L1);
        getNotificationCenter().n(this, op7.k0);
        v31.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
