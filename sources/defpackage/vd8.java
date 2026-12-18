package defpackage;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;
public final class vd8 extends d6 {
    public final byte a;
    public final Object b;
    public final e c;

    public vd8(e eVar, Object obj, byte b) {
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
                    cm.g3(new j18(this, (c8) obj, (byte) 17), 150L);
                    passcodeActivity.h.setText("");
                    co2[] co2VarArr = passcodeActivity.n.f;
                    int length = co2VarArr.length;
                    while (i4 < length) {
                        co2VarArr[i4].setText("");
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
                                gwa gwaVar = (gwa) obj2;
                                if (sb.length() > 0) {
                                    sb.append("\n\n");
                                }
                                sb.append(gwaVar.a.e());
                            }
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", sb.toString());
                            if (arrayList.size() > 1) {
                                i3 = 2131745055;
                            } else {
                                i3 = 2131745056;
                            }
                            Intent createChooser = Intent.createChooser(intent, on6.M0(i3, null));
                            createChooser.setFlags(268435456);
                            ((Context) obj).startActivity(createChooser);
                            w92 w92Var = proxyListActivity.a;
                            if (w92Var != null) {
                                w92Var.F();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(proxyListActivity.getParentActivity());
                    if (arrayList.size() > 1) {
                        i2 = 2131751469;
                    } else {
                        i2 = 2131751470;
                    }
                    String M0 = on6.M0(i2, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.X = M0;
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    eeVar.V = on6.M0(2131751468, null);
                    alertDialog$Builder.j(on6.M0(2131751557, null), new td8(this, (byte) 24));
                    proxyListActivity.showDialog(eeVar);
                    TextView textView = (TextView) eeVar.d(-1);
                    if (textView != null) {
                        m7c.X(textView, j6c.k7, null);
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
