package defpackage;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;
public final class ef8 extends d6 {
    public final byte a;
    public final Object b;
    public final e c;

    public ef8(e eVar, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        int i4 = 0;
        e eVar = this.c;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (i == -1) {
                    passcodeActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    passcodeActivity.H = !passcodeActivity.H;
                    an.i3(new y18(this, (c8) obj, (byte) 20), 150L);
                    passcodeActivity.h.setText("");
                    wo2[] wo2VarArr = passcodeActivity.n.f;
                    int length = wo2VarArr.length;
                    while (i4 < length) {
                        wo2VarArr[i4].setText("");
                        i4++;
                    }
                    passcodeActivity.G0();
                    return;
                } else {
                    return;
                }
            default:
                ProxyListActivity proxyListActivity = (ProxyListActivity) eVar;
                ArrayList arrayList = proxyListActivity.I;
                if (i != -1) {
                    if (i != 0) {
                        if (i == 1) {
                            StringBuilder sb = new StringBuilder();
                            int size = arrayList.size();
                            while (i4 < size) {
                                Object obj2 = arrayList.get(i4);
                                i4++;
                                oxa oxaVar = (oxa) obj2;
                                if (sb.length() > 0) {
                                    sb.append("\n\n");
                                }
                                sb.append(oxaVar.a.e());
                            }
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", sb.toString());
                            if (arrayList.size() > 1) {
                                i3 = 2131745013;
                            } else {
                                i3 = 2131745014;
                            }
                            Intent createChooser = Intent.createChooser(intent, qo6.M0(i3, null));
                            createChooser.setFlags(268435456);
                            ((Context) obj).startActivity(createChooser);
                            ma2 ma2Var = proxyListActivity.a;
                            if (ma2Var != null) {
                                ma2Var.F();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(proxyListActivity.getParentActivity());
                    if (arrayList.size() > 1) {
                        i2 = 2131751433;
                    } else {
                        i2 = 2131751434;
                    }
                    String M0 = qo6.M0(i2, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.X = M0;
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    dfVar.V = qo6.M0(2131751432, null);
                    alertDialog$Builder.j(qo6.M0(2131751521, null), new ha8(this, (byte) 28));
                    proxyListActivity.showDialog(dfVar);
                    TextView textView = (TextView) dfVar.d(-1);
                    if (textView != null) {
                        qsd.X(textView, ord.k7, null);
                        return;
                    }
                    return;
                } else if (arrayList.isEmpty()) {
                    proxyListActivity.finishFragment();
                    return;
                } else {
                    proxyListActivity.a.F();
                    return;
                }
        }
    }
}
