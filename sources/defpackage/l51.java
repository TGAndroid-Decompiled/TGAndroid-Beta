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
public final class l51 extends nfc implements as7 {
    public static pd e;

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
        Activity X = ol.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof psa) && ((psa) Q.getFragmentView()).R() > ol.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        pd[] pdVarArr = new pd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = pf6.M0(2131752672, null);
        pd pdVar = alertDialog$Builder2.a;
        pdVar.S = M0;
        i51 i51Var = new i51(activity, stbVar);
        hw6.d0(i).O(ol.G0(), true);
        i51Var.setInputType(49153);
        i51Var.setTextSize(1, 18.0f);
        i51Var.setText(tL_businessChatLink.title);
        int i2 = xtb.j5;
        vub.X(i51Var, i2, stbVar);
        vub.l(i51Var, 34, xtb.Oi, stbVar);
        vub.l(i51Var, 30, xtb.Ne, null);
        i51Var.setHintText(pf6.M0(2131752674, null));
        i51Var.setSingleLine(true);
        i51Var.setFocusable(true);
        vub.F(i51Var, xtb.k6, xtb.l6, xtb.p7, stbVar);
        i51Var.setImeOptions(6);
        i51Var.setBackgroundDrawable(null);
        i51Var.setPadding(0, 0, ol.M(42.0f), 0);
        LinearLayout m = wt2.m(activity, 1);
        TextView textView = new TextView(activity);
        vub.X(textView, i2, stbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(pf6.M0(2131752673, null));
        m.addView(textView, tye.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(i51Var, tye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        pdVar.a = ol.M(292.0f);
        i51Var.setOnEditorActionListener(new hf(i51Var, i, tL_businessChatLink, pdVarArr, view, (byte) 1));
        alertDialog$Builder2.j(pf6.M0(2131751311, null), new jf(i51Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(pf6.M0(2131752562, null), new on0((byte) 14));
        if (z) {
            e = pdVar;
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new g51(view, (byte) 0));
            e.setOnShowListener(new pg(i51Var, (byte) 2));
            e.q(250L);
        } else {
            pdVar.P = new y0(view, i51Var, (byte) 11);
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new o1(i51Var, (byte) 9));
            pdVarArr[0].setOnShowListener(new h51(view, i51Var, (byte) 0));
            pdVarArr[0].show();
        }
        pdVarArr[0].k0 = false;
        i51Var.setSelection(i51Var.getText().length());
    }

    @Override
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        String a0;
        String M0 = pf6.M0(2131752683, null);
        String M02 = pf6.M0(2131752676, null);
        cec cecVar = new cec(2);
        cecVar.m = M0;
        cecVar.p = M02;
        cecVar.k = 2131623940;
        arrayList.add(cecVar);
        lfcVar.V();
        p51 d = p51.d(this.currentAccount);
        if (d.b.size() < zg7.s1(d.a).l4.v2.f()) {
            cec c = cec.c(1, 2131231847, pf6.M0(2131752682, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = p51.d(this.currentAccount).b;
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
        String k = z00.k(new StringBuilder(), zg7.s1(this.currentAccount).N2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = mhc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = ix2.r(this.currentAccount).v(6);
        ArrayList v2 = ix2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (d0(v) != 1 || d0(v2) != 2)) {
            StringBuilder l = z00.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = pf6.a0(null, null, 2131752677, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = pf6.a0(null, null, 2131752678, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    cj cjVar = new cj(z00.i("https://", str), (psb) null);
                    cjVar.f = this;
                    spannableString.setSpan(cjVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(cec.D(spannableString));
        }
    }

    @Override
    public final CharSequence a0() {
        return pf6.M0(2131752683, null);
    }

    @Override
    public final boolean c0(cec cecVar, View view) {
        if (cecVar.a == 29) {
            Object obj = cecVar.H;
            if (obj instanceof k51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((k51) obj).a;
                cy5 K = cy5.K(this, view);
                K.b(2131232111, pf6.M0(2131751724, null), new ss0(tL_businessChatLink, (byte) 12), false);
                K.b(2131232371, pf6.M0(2131748668, null), new Runnable(this) {
                    public final l51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        l51 l51Var = this.b;
                        switch (b) {
                            case 0:
                                l51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l51Var.getResourceProvider(), l51Var.getParentActivity());
                                String M0 = pf6.M0(2131752680, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = pf6.M0(2131752681, null);
                                alertDialog$Builder.j(pf6.M0(2131746035, null), new f11(l51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                l51Var.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, l51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(l51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                l51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232124, pf6.M0(2131745992, null), new Runnable(this) {
                    public final l51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        l51 l51Var = this.b;
                        switch (b) {
                            case 0:
                                l51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l51Var.getResourceProvider(), l51Var.getParentActivity());
                                String M0 = pf6.M0(2131752680, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = pf6.M0(2131752681, null);
                                alertDialog$Builder.j(pf6.M0(2131746035, null), new f11(l51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                l51Var.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, l51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(l51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                l51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232116, pf6.M0(2131751555, null), new Runnable(this) {
                    public final l51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        l51 l51Var = this.b;
                        switch (b) {
                            case 0:
                                l51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l51Var.getResourceProvider(), l51Var.getParentActivity());
                                String M0 = pf6.M0(2131752680, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = pf6.M0(2131752681, null);
                                alertDialog$Builder.j(pf6.M0(2131746035, null), new f11(l51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                l51Var.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, l51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(l51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                l51Var.startActivityForResult(intent, 500);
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
        this.simpleActionBar.setTitle(pf6.M0(2131752683, null));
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
                Bundle j = ny6.j(6, "chatMode");
                j.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new bw1(j));
                return;
            } else if (i == es7.L1) {
                p51.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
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
        p51.d(this.currentAccount).a(this, tL_businessChatLink.link);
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
        pd pdVar = e;
        if (pdVar != null && pdVar.isShowing()) {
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
        p51 d = p51.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        ix2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.J1);
        getNotificationCenter().n(this, es7.K1);
        getNotificationCenter().n(this, es7.L1);
        getNotificationCenter().n(this, es7.k0);
        t31.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
