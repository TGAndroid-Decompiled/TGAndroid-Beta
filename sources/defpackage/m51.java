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
public final class m51 extends nfc implements as7 {
    public static qd e;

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

    public static void g0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, stb stbVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        e Q = LaunchActivity.Q();
        Activity X = pl.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof psa) && ((psa) Q.getFragmentView()).R() > pl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        qd[] qdVarArr = new qd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = qf6.M0(2131752672, null);
        qd qdVar = alertDialog$Builder2.a;
        qdVar.S = M0;
        j51 j51Var = new j51(activity, stbVar);
        iw6.d0(i).O(pl.G0(), true);
        j51Var.setInputType(49153);
        j51Var.setTextSize(1, 18.0f);
        j51Var.setText(tL_businessChatLink.title);
        int i2 = wtb.j5;
        uub.X(j51Var, i2, stbVar);
        uub.l(j51Var, 34, wtb.Oi, stbVar);
        uub.l(j51Var, 30, wtb.Ne, null);
        j51Var.setHintText(qf6.M0(2131752674, null));
        j51Var.setSingleLine(true);
        j51Var.setFocusable(true);
        uub.F(j51Var, wtb.k6, wtb.l6, wtb.p7, stbVar);
        j51Var.setImeOptions(6);
        j51Var.setBackgroundDrawable(null);
        j51Var.setPadding(0, 0, pl.M(42.0f), 0);
        LinearLayout l = zt2.l(activity, 1);
        TextView textView = new TextView(activity);
        uub.X(textView, i2, stbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(qf6.M0(2131752673, null));
        l.addView(textView, sye.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(j51Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(l);
        qdVar.a = pl.M(292.0f);
        j51Var.setOnEditorActionListener(new jf(j51Var, i, tL_businessChatLink, qdVarArr, view, (byte) 1));
        alertDialog$Builder2.j(qf6.M0(2131751311, null), new kf(j51Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(qf6.M0(2131752562, null), new pn0((byte) 14));
        if (z) {
            e = qdVar;
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new h51(view, (byte) 0));
            e.setOnShowListener(new qg(j51Var, (byte) 2));
            e.q(250L);
        } else {
            qdVar.P = new y0(view, j51Var, (byte) 11);
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new o1(j51Var, (byte) 9));
            qdVarArr[0].setOnShowListener(new i51(view, j51Var, (byte) 0));
            qdVarArr[0].show();
        }
        qdVarArr[0].k0 = false;
        j51Var.setSelection(j51Var.getText().length());
    }

    @Override
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        String a0;
        String M0 = qf6.M0(2131752683, null);
        String M02 = qf6.M0(2131752676, null);
        cec cecVar = new cec(2);
        cecVar.m = M0;
        cecVar.p = M02;
        cecVar.k = 2131623940;
        arrayList.add(cecVar);
        lfcVar.V();
        q51 d = q51.d(this.currentAccount);
        if (d.b.size() < ah7.s1(d.a).n4.w2.f()) {
            cec c = cec.c(1, 2131231847, qf6.M0(2131752682, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = q51.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ?? obj2 = new Object();
            obj2.a = (TL_account.TL_businessChatLink) obj;
            cec cecVar2 = new cec(29);
            cecVar2.H = obj2;
            arrayList.add(cecVar2);
        }
        lfcVar.U();
        TLRPC.User f = ygc.h(this.currentAccount).f();
        String k = a10.k(new StringBuilder(), ah7.s1(this.currentAccount).P2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = mhc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = jx2.r(this.currentAccount).v(6);
        ArrayList v2 = jx2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (d0(v) != 1 || d0(v2) != 2)) {
            StringBuilder l = a10.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = qf6.a0(null, null, 2131752677, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = qf6.a0(null, null, 2131752678, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    dj djVar = new dj(a10.i("https://", str), (psb) null);
                    djVar.f = this;
                    spannableString.setSpan(djVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(cec.D(spannableString));
        }
    }

    @Override
    public final CharSequence a0() {
        return qf6.M0(2131752683, null);
    }

    @Override
    public final boolean c0(cec cecVar, View view) {
        if (cecVar.a == 29) {
            Object obj = cecVar.H;
            if (obj instanceof l51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((l51) obj).a;
                dy5 K = dy5.K(this, view);
                K.b(2131232111, qf6.M0(2131751724, null), new ts0(tL_businessChatLink, (byte) 12), false);
                K.b(2131232371, qf6.M0(2131748668, null), new Runnable(this) {
                    public final m51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        m51 m51Var = this.b;
                        switch (b) {
                            case 0:
                                m51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m51Var.getResourceProvider(), m51Var.getParentActivity());
                                String M0 = qf6.M0(2131752680, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = qf6.M0(2131752681, null);
                                alertDialog$Builder.j(qf6.M0(2131746035, null), new g11(m51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                m51Var.showDialog(qdVar);
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, m51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(m51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                m51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232124, qf6.M0(2131745992, null), new Runnable(this) {
                    public final m51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        m51 m51Var = this.b;
                        switch (b) {
                            case 0:
                                m51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m51Var.getResourceProvider(), m51Var.getParentActivity());
                                String M0 = qf6.M0(2131752680, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = qf6.M0(2131752681, null);
                                alertDialog$Builder.j(qf6.M0(2131746035, null), new g11(m51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                m51Var.showDialog(qdVar);
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, m51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(m51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                m51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232116, qf6.M0(2131751555, null), new Runnable(this) {
                    public final m51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        m51 m51Var = this.b;
                        switch (b) {
                            case 0:
                                m51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m51Var.getResourceProvider(), m51Var.getParentActivity());
                                String M0 = qf6.M0(2131752680, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = qf6.M0(2131752681, null);
                                alertDialog$Builder.j(qf6.M0(2131746035, null), new g11(m51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                m51Var.showDialog(qdVar);
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, m51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(m51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                m51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, true);
                K.Z(this.a.Z0(view, false));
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
        this.simpleActionBar.setTitle(qf6.M0(2131752683, null));
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lfc lfcVar;
        if (i != es7.J1 && i != es7.k0) {
            if (i == es7.K1) {
                Bundle j = x07.j(6, "chatMode");
                j.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new cw1(j));
                return;
            } else if (i == es7.L1) {
                q51.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
                return;
            } else {
                return;
            }
        }
        wa waVar = this.a;
        if (waVar != null && (lfcVar = waVar.g3) != null) {
            lfcVar.O(true);
        }
    }

    public final void e0(TL_account.TL_businessChatLink tL_businessChatLink) {
        g0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        q51.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        qd qdVar = e;
        if (qdVar != null && qdVar.isShowing()) {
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
        getNotificationCenter().b(this, es7.J1);
        getNotificationCenter().b(this, es7.K1);
        getNotificationCenter().b(this, es7.L1);
        getNotificationCenter().b(this, es7.k0);
        q51 d = q51.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        jx2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.J1);
        getNotificationCenter().n(this, es7.K1);
        getNotificationCenter().n(this, es7.L1);
        getNotificationCenter().n(this, es7.k0);
        u31.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
