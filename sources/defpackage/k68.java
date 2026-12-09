package defpackage;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;
public final class k68 extends d6 {
    public final byte a;
    public final Object b;
    public final e c;

    public k68(e eVar, Object obj, byte b) {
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
                    bm.g3(new y38(this, (c8) obj, (byte) 4), 150L);
                    passcodeActivity.h.setText("");
                    nm2[] nm2VarArr = passcodeActivity.n.f;
                    int length = nm2VarArr.length;
                    while (i4 < length) {
                        nm2VarArr[i4].setText("");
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
                                ana anaVar = (ana) obj2;
                                if (sb.length() > 0) {
                                    sb.append("\n\n");
                                }
                                sb.append(anaVar.a.e());
                            }
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", sb.toString());
                            if (arrayList.size() > 1) {
                                i3 = 2131745121;
                            } else {
                                i3 = 2131745122;
                            }
                            Intent createChooser = Intent.createChooser(intent, kh6.M0(i3, null));
                            createChooser.setFlags(268435456);
                            ((Context) obj).startActivity(createChooser);
                            a40 a40Var = proxyListActivity.a;
                            if (a40Var != null) {
                                a40Var.F();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(proxyListActivity.getParentActivity());
                    if (arrayList.size() > 1) {
                        i2 = 2131751468;
                    } else {
                        i2 = 2131751469;
                    }
                    String M0 = kh6.M0(i2, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    deVar.S = kh6.M0(2131751467, null);
                    alertDialog$Builder.j(kh6.M0(2131751556, null), new p68(this, (byte) 23));
                    proxyListActivity.showDialog(deVar);
                    TextView textView = (TextView) deVar.d(-1);
                    if (textView != null) {
                        lxb.X(textView, nwb.q7, null);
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
