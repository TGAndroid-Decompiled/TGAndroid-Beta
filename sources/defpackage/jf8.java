package defpackage;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;
public final class jf8 extends d6 {
    public final byte a;
    public final Object b;
    public final e c;

    public jf8(e eVar, Object obj, byte b) {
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
                    cn.h3(new d28(this, (c8) obj, (byte) 20), 150L);
                    passcodeActivity.h.setText("");
                    ep2[] ep2VarArr = passcodeActivity.n.f;
                    int length = ep2VarArr.length;
                    while (i4 < length) {
                        ep2VarArr[i4].setText("");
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
                                xxa xxaVar = (xxa) obj2;
                                if (sb.length() > 0) {
                                    sb.append("\n\n");
                                }
                                sb.append(xxaVar.a.e());
                            }
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", sb.toString());
                            if (arrayList.size() > 1) {
                                i3 = 2131745010;
                            } else {
                                i3 = 2131745011;
                            }
                            Intent createChooser = Intent.createChooser(intent, xo6.M0(i3, null));
                            createChooser.setFlags(268435456);
                            ((Context) obj).startActivity(createChooser);
                            ta2 ta2Var = proxyListActivity.a;
                            if (ta2Var != null) {
                                ta2Var.F();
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
                    String M0 = xo6.M0(i2, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.X = M0;
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    efVar.V = xo6.M0(2131751432, null);
                    alertDialog$Builder.j(xo6.M0(2131751521, null), new xc8(this, (byte) 27));
                    proxyListActivity.showDialog(efVar);
                    TextView textView = (TextView) efVar.d(-1);
                    if (textView != null) {
                        n9c.X(textView, l8c.k7, null);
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
