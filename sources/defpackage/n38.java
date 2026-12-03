package defpackage;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;
public final class n38 extends d6 {
    public final byte a;
    public final Object b;
    public final e c;

    public n38(e eVar, Object obj, byte b) {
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
                    passcodeActivity.E = !passcodeActivity.E;
                    ol.e3(new rp7(this, (a8) obj, (byte) 22), 150L);
                    passcodeActivity.h.setText("");
                    em2[] em2VarArr = passcodeActivity.n.f;
                    int length = em2VarArr.length;
                    while (i4 < length) {
                        em2VarArr[i4].setText("");
                        i4++;
                    }
                    passcodeActivity.y0();
                    return;
                } else {
                    return;
                }
            default:
                ProxyListActivity proxyListActivity = (ProxyListActivity) eVar;
                ArrayList arrayList = proxyListActivity.F;
                if (i != -1) {
                    if (i != 0) {
                        if (i == 1) {
                            StringBuilder sb = new StringBuilder();
                            int size = arrayList.size();
                            while (i4 < size) {
                                Object obj2 = arrayList.get(i4);
                                i4++;
                                kka kkaVar = (kka) obj2;
                                if (sb.length() > 0) {
                                    sb.append("\n\n");
                                }
                                sb.append(kkaVar.a.e());
                            }
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", sb.toString());
                            if (arrayList.size() > 1) {
                                i3 = 2131745172;
                            } else {
                                i3 = 2131745173;
                            }
                            Intent createChooser = Intent.createChooser(intent, of6.M0(i3, null));
                            createChooser.setFlags(268435456);
                            ((Context) obj).startActivity(createChooser);
                            p30 p30Var = proxyListActivity.a;
                            if (p30Var != null) {
                                p30Var.F();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(proxyListActivity.getParentActivity());
                    if (arrayList.size() > 1) {
                        i2 = 2131751467;
                    } else {
                        i2 = 2131751468;
                    }
                    String M0 = of6.M0(i2, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.U = M0;
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    pdVar.S = of6.M0(2131751466, null);
                    alertDialog$Builder.j(of6.M0(2131751555, null), new h48(this, (byte) 22));
                    proxyListActivity.showDialog(pdVar);
                    TextView textView = (TextView) pdVar.c(-1);
                    if (textView != null) {
                        uub.X(textView, wtb.q7, null);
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
