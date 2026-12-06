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
public final class r51 extends jhc implements ut7 {
    public static wd e;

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

    public static void g0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, nvb nvbVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        e Q = LaunchActivity.Q();
        Activity X = ul.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof kua) && ((kua) Q.getFragmentView()).J() > ul.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        wd[] wdVarArr = new wd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M0 = fg6.M0(2131752673, null);
        wd wdVar = alertDialog$Builder2.a;
        wdVar.S = M0;
        o51 o51Var = new o51(activity, nvbVar);
        yw6.d0(i).O(ul.G0(), true);
        o51Var.setInputType(49153);
        o51Var.setTextSize(1, 18.0f);
        o51Var.setText(tL_businessChatLink.title);
        int i2 = svb.j5;
        qwb.X(o51Var, i2, nvbVar);
        qwb.l(o51Var, 34, svb.Mi, nvbVar);
        qwb.l(o51Var, 30, svb.Ne, null);
        o51Var.setHintText(fg6.M0(2131752675, null));
        o51Var.setSingleLine(true);
        o51Var.setFocusable(true);
        qwb.F(o51Var, svb.k6, svb.l6, svb.p7, nvbVar);
        o51Var.setImeOptions(6);
        o51Var.setBackgroundDrawable(null);
        o51Var.setPadding(0, 0, ul.M(42.0f), 0);
        LinearLayout l = gu2.l(activity, 1);
        TextView textView = new TextView(activity);
        qwb.X(textView, i2, nvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(fg6.M0(2131752674, null));
        l.addView(textView, n0f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(o51Var, n0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(l);
        wdVar.a = ul.M(292.0f);
        o51Var.setOnEditorActionListener(new pf(o51Var, i, tL_businessChatLink, wdVarArr, view, (byte) 1));
        alertDialog$Builder2.j(fg6.M0(2131751312, null), new qf(o51Var, i, tL_businessChatLink, (byte) 1));
        alertDialog$Builder2.g(fg6.M0(2131752563, null), new un0((byte) 14));
        if (z) {
            e = wdVar;
            wdVarArr[0] = wdVar;
            wdVar.setOnDismissListener(new m51(view, (byte) 0));
            e.setOnShowListener(new wg(o51Var, (byte) 2));
            e.t(250L);
        } else {
            wdVar.P = new y0(view, o51Var, (byte) 11);
            wdVarArr[0] = wdVar;
            wdVar.setOnDismissListener(new o1(o51Var, (byte) 9));
            wdVarArr[0].setOnShowListener(new n51(view, o51Var, (byte) 0));
            wdVarArr[0].show();
        }
        wdVarArr[0].k0 = false;
        o51Var.setSelection(o51Var.getText().length());
    }

    @Override
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        String a0;
        String M0 = fg6.M0(2131752684, null);
        String M02 = fg6.M0(2131752677, null);
        yfc yfcVar = new yfc(2);
        yfcVar.m = M0;
        yfcVar.p = M02;
        yfcVar.k = 2131623940;
        arrayList.add(yfcVar);
        hhcVar.V();
        v51 d = v51.d(this.currentAccount);
        if (d.b.size() < qh7.s1(d.a).n4.x2.f()) {
            yfc c = yfc.c(1, 2131231847, fg6.M0(2131752683, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = v51.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ?? obj2 = new Object();
            obj2.a = (TL_account.TL_businessChatLink) obj;
            yfc yfcVar2 = new yfc(29);
            yfcVar2.H = obj2;
            arrayList.add(yfcVar2);
        }
        hhcVar.U();
        TLRPC.User f = uic.h(this.currentAccount).f();
        String k = f10.k(new StringBuilder(), qh7.s1(this.currentAccount).P2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = ijc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = nx2.r(this.currentAccount).v(6);
        ArrayList v2 = nx2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (d0(v) != 1 || d0(v2) != 2)) {
            StringBuilder l = f10.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 2) {
                a0 = fg6.a0(null, null, 2131752678, arrayList3.get(0), arrayList3.get(1));
            } else {
                a0 = fg6.a0(null, null, 2131752679, arrayList3.get(0));
            }
            SpannableString spannableString = new SpannableString(a0);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                String str = (String) obj3;
                int indexOf = a0.indexOf(str);
                if (indexOf > -1) {
                    jj jjVar = new jj(f10.i("https://", str), (jub) null);
                    jjVar.f = this;
                    spannableString.setSpan(jjVar, indexOf, str.length() + indexOf, 33);
                }
            }
            arrayList.add(yfc.D(spannableString));
        }
    }

    @Override
    public final CharSequence a0() {
        return fg6.M0(2131752684, null);
    }

    @Override
    public final boolean c0(yfc yfcVar, View view) {
        if (yfcVar.a == 29) {
            Object obj = yfcVar.H;
            if (obj instanceof q51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((q51) obj).a;
                sy5 K = sy5.K(this, view);
                K.b(2131232111, fg6.M0(2131751725, null), new ys0(tL_businessChatLink, (byte) 12), false);
                K.b(2131232371, fg6.M0(2131748669, null), new Runnable(this) {
                    public final r51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        r51 r51Var = this.b;
                        switch (b) {
                            case 0:
                                r51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, r51Var.getResourceProvider(), r51Var.getParentActivity());
                                String M0 = fg6.M0(2131752681, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                wdVar.U = fg6.M0(2131752682, null);
                                alertDialog$Builder.j(fg6.M0(2131745996, null), new l11(r51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                r51Var.showDialog(wdVar);
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, r51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(r51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                r51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232124, fg6.M0(2131745953, null), new Runnable(this) {
                    public final r51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        r51 r51Var = this.b;
                        switch (b) {
                            case 0:
                                r51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, r51Var.getResourceProvider(), r51Var.getParentActivity());
                                String M0 = fg6.M0(2131752681, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                wdVar.U = fg6.M0(2131752682, null);
                                alertDialog$Builder.j(fg6.M0(2131745996, null), new l11(r51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                r51Var.showDialog(wdVar);
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, r51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(r51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                r51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, false);
                K.b(2131232116, fg6.M0(2131751556, null), new Runnable(this) {
                    public final r51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        r51 r51Var = this.b;
                        switch (b) {
                            case 0:
                                r51Var.e0(tL_businessChatLink2);
                                return;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, r51Var.getResourceProvider(), r51Var.getParentActivity());
                                String M0 = fg6.M0(2131752681, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                wdVar.U = fg6.M0(2131752682, null);
                                alertDialog$Builder.j(fg6.M0(2131745996, null), new l11(r51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                r51Var.showDialog(wdVar);
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, r51Var.getResourceProvider());
                                    return;
                                }
                                return;
                            default:
                                Intent intent = new Intent(r51Var.getParentActivity(), LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                r51Var.startActivityForResult(intent, 500);
                                return;
                        }
                    }
                }, true);
                K.Z(this.a.a1(view, false));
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
        this.simpleActionBar.setTitle(fg6.M0(2131752684, null));
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.h3.r = false;
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hhc hhcVar;
        if (i != yt7.L1 && i != yt7.m0) {
            if (i == yt7.M1) {
                Bundle j = ez6.j(6, "chatMode");
                j.putString("business_link", ((TL_account.TL_businessChatLink) objArr[0]).link);
                presentFragment(new gw1(j));
                return;
            } else if (i == yt7.N1) {
                v51.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
                return;
            } else {
                return;
            }
        }
        ya yaVar = this.a;
        if (yaVar != null && (hhcVar = yaVar.h3) != null) {
            hhcVar.O(true);
        }
    }

    public final void e0(TL_account.TL_businessChatLink tL_businessChatLink) {
        g0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        v51.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        wd wdVar = e;
        if (wdVar != null && wdVar.isShowing()) {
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
        getNotificationCenter().b(this, yt7.L1);
        getNotificationCenter().b(this, yt7.M1);
        getNotificationCenter().b(this, yt7.N1);
        getNotificationCenter().b(this, yt7.m0);
        v51 d = v51.d(this.currentAccount);
        if (!d.d) {
            d.e(true, true);
        } else {
            d.e(false, true);
        }
        nx2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.L1);
        getNotificationCenter().n(this, yt7.M1);
        getNotificationCenter().n(this, yt7.N1);
        getNotificationCenter().n(this, yt7.m0);
        z31.e();
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
