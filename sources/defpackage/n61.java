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
public final class n61 extends msc implements r18 {
    public static ee e;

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

    public static void n0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, f6c f6cVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        e Q = LaunchActivity.Q();
        Activity X = cm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof l4b) && ((l4b) Q.getFragmentView()).J() > cm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ee[] eeVarArr = new ee[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = on6.M0(2131752674, null);
        ee eeVar = alertDialog$Builder2.a;
        eeVar.V = M0;
        k61 k61Var = new k61(activity, f6cVar);
        l47.d0(i).O(cm.G0(), true);
        k61Var.setInputType(49153);
        k61Var.setTextSize(1, 18.0f);
        k61Var.setText(tL_businessChatLink.title);
        int i2 = j6c.d5;
        m7c.X(k61Var, i2, f6cVar);
        m7c.l(k61Var, 34, j6c.Gi, f6cVar);
        m7c.l(k61Var, 30, j6c.He, null);
        k61Var.setHintText(on6.M0(2131752676, null));
        k61Var.setSingleLine(true);
        k61Var.setFocusable(true);
        m7c.F(k61Var, j6c.e6, j6c.f6, j6c.j7, f6cVar);
        k61Var.setImeOptions(6);
        k61Var.setBackgroundDrawable(null);
        k61Var.setPadding(0, 0, cm.M(42.0f), 0);
        LinearLayout m = nk4.m(activity, 1);
        TextView textView = new TextView(activity);
        m7c.X(textView, i2, f6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(on6.M0(2131752675, null));
        m.addView(textView, zdf.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(k61Var, zdf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        eeVar.a = cm.M(292.0f);
        k61Var.setOnEditorActionListener(new wf(k61Var, i, tL_businessChatLink, eeVarArr, view, (byte) 1));
        alertDialog$Builder2.j(on6.M0(2131751313, null), new xf(k61Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(on6.M0(2131752564, null), new pn0((byte) 16));
        if (z) {
            e = eeVar;
            eeVarArr[0] = eeVar;
            eeVar.setOnDismissListener(new i61(view, (byte) 0));
            e.setOnShowListener(new dh(k61Var, (byte) 2));
            e.r(250L);
        } else {
            eeVar.S = new x0(view, k61Var, (byte) 12);
            eeVarArr[0] = eeVar;
            eeVar.setOnDismissListener(new n1(k61Var, (byte) 9));
            eeVarArr[0].setOnShowListener(new j61(view, k61Var, (byte) 0));
            eeVarArr[0].show();
        }
        eeVarArr[0].n0 = false;
        k61Var.setSelection(k61Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(on6.M0(2131752685, null));
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.k3.r = false;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ksc kscVar;
        if (i != v18.L1 && i != v18.m0) {
            if (i == v18.M1) {
                Bundle j = le9.j(6, "chatMode");
                j.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new zw1(j));
                return;
            } else if (i == v18.N1) {
                r61.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
                return;
            } else {
                return;
            }
        }
        za zaVar = this.a;
        if (zaVar != null && (kscVar = zaVar.k3) != null) {
            kscVar.O(true);
        }
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
        String a0;
        String M0 = on6.M0(2131752685, null);
        String M02 = on6.M0(2131752678, null);
        zqc zqcVar = new zqc(2);
        zqcVar.m = M0;
        zqcVar.p = M02;
        zqcVar.k = 2131623940;
        arrayList.add(zqcVar);
        kscVar.V();
        r61 d = r61.d(this.currentAccount);
        if (d.b.size() < ep7.s1(d.a).q4.w2.f()) {
            zqc c = zqc.c(1, 2131231852, on6.M0(2131752684, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = r61.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ?? obj2 = new Object();
            obj2.a = (TL_account.TL_businessChatLink) obj;
            zqc zqcVar2 = new zqc(29);
            zqcVar2.H = obj2;
            arrayList.add(zqcVar2);
        }
        kscVar.U();
        TLRPC.User f = ztc.h(this.currentAccount).f();
        String k = y40.k(new StringBuilder(), ep7.s1(this.currentAccount).S2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = muc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = gz2.r(this.currentAccount).v(6);
        ArrayList v2 = gz2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (k0(v) != 1 || k0(v2) != 2)) {
            StringBuilder l = y40.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = on6.a0(null, null, 2131752679, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = on6.a0(null, null, 2131752680, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    qj qjVar = new qj(y40.i("https://", str), (a5c) null);
                    qjVar.f = this;
                    spannableString.setSpan(qjVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(zqc.E(spannableString));
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131752685, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        if (zqcVar.a == 29) {
            Object obj = zqcVar.H;
            if (obj instanceof m61) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((m61) obj).a;
                y56 K = y56.K(this, view);
                K.b(2131232117, on6.M0(2131751726, null), new rt0(tL_businessChatLink, (byte) 12), false);
                K.b(2131232377, on6.M0(2131748607, null), new Runnable(this) {
                    public final n61 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n61 n61Var = this.b;
                        switch (b) {
                            case 0:
                                n61Var.l0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n61Var.getResourceProvider(), n61Var.getParentActivity());
                                String M0 = on6.M0(2131752682, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.M0(2131752683, null);
                                alertDialog$Builder.j(on6.M0(2131745927, null), new g21(n61Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                n61Var.showDialog(eeVar);
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, n61Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(n61Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n61Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232130, on6.M0(2131745884, null), new Runnable(this) {
                    public final n61 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n61 n61Var = this.b;
                        switch (b) {
                            case 0:
                                n61Var.l0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n61Var.getResourceProvider(), n61Var.getParentActivity());
                                String M0 = on6.M0(2131752682, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.M0(2131752683, null);
                                alertDialog$Builder.j(on6.M0(2131745927, null), new g21(n61Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                n61Var.showDialog(eeVar);
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, n61Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(n61Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n61Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232122, on6.M0(2131751557, null), new Runnable(this) {
                    public final n61 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n61 n61Var = this.b;
                        switch (b) {
                            case 0:
                                n61Var.l0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n61Var.getResourceProvider(), n61Var.getParentActivity());
                                String M0 = on6.M0(2131752682, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.M0(2131752683, null);
                                alertDialog$Builder.j(on6.M0(2131745927, null), new g21(n61Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                n61Var.showDialog(eeVar);
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, n61Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(n61Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n61Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, true);
                K.Z(this.a.b1(view, false));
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
        r61.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ee eeVar = e;
        if (eeVar != null && eeVar.isShowing()) {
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
        getNotificationCenter().b(this, v18.L1);
        getNotificationCenter().b(this, v18.M1);
        getNotificationCenter().b(this, v18.N1);
        getNotificationCenter().b(this, v18.m0);
        r61 d = r61.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        gz2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.L1);
        getNotificationCenter().n(this, v18.M1);
        getNotificationCenter().n(this, v18.N1);
        getNotificationCenter().n(this, v18.m0);
        w41.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
