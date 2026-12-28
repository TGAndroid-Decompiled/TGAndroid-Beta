package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;
public final class gb2 extends c6 {
    public final byte a;
    public final Object b;
    public final e c;

    public gb2(e eVar, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        byte b = this.a;
        Object obj = this.b;
        e eVar = this.c;
        int i13 = 0;
        switch (b) {
            case 0:
                nb2 nb2Var = (nb2) eVar;
                if (i == -1) {
                    nb2Var.finishFragment();
                    return;
                } else if (i == 1) {
                    pta ptaVar = nb2Var.r;
                    if (ptaVar == null || !ptaVar.y.f) {
                        String K = pe2.K(nb2Var.b0, false);
                        if (nb2Var.Z && !TextUtils.isEmpty(K)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nb2Var.getResourceProvider(), (Context) obj);
                            if (nb2Var.e0) {
                                i2 = 2131748341;
                            } else {
                                i2 = 2131748339;
                            }
                            String M0 = ki6.M0(i2, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (nb2Var.e0) {
                                i3 = 2131748342;
                            } else {
                                i3 = 2131748340;
                            }
                            zeVar.X = nm.X2(ki6.a0(null, null, i3, ss6.q(nb2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                            alertDialog$Builder.j(ki6.M0(2131751694, null), new ld1(this, (byte) 24));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            nb2Var.showDialog(zeVar);
                            return;
                        }
                        nb2Var.n0();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 1:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (i == -1) {
                    passcodeActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    passcodeActivity.H = !passcodeActivity.H;
                    nm.i3(new wu7(this, (a8) obj, (byte) 17), 150L);
                    passcodeActivity.h.setText("");
                    hm2[] hm2VarArr = passcodeActivity.n.f;
                    int length = hm2VarArr.length;
                    while (i13 < length) {
                        hm2VarArr[i13].setText("");
                        i13++;
                    }
                    passcodeActivity.G0();
                    return;
                } else {
                    return;
                }
            case 2:
                String str = (String) obj;
                r39 r39Var = (r39) eVar;
                long j = r39Var.h;
                long j2 = r39Var.f;
                if (i == -1) {
                    if (!r39Var.n && r39Var.r) {
                        i10 = ((e) r39Var).currentAccount;
                        SharedPreferences.Editor edit = gj7.w1(i10).c4.edit();
                        edit.putInt("notify2_" + str, 0).apply();
                    }
                } else if (i == 1) {
                    i4 = ((e) r39Var).currentAccount;
                    SharedPreferences sharedPreferences = gj7.w1(i4).c4;
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putBoolean("custom_" + str, true);
                    i5 = ((e) r39Var).currentAccount;
                    yxb yxbVar = (yxb) gj7.w1(i5).W.f(j2);
                    if (r39Var.r) {
                        edit2.putInt("notify2_" + str, 0);
                        if (j == 0) {
                            i9 = ((e) r39Var).currentAccount;
                            xl7.b0(i9).K1(j2, 0L);
                            if (yxbVar != null) {
                                yxbVar.notify_settings = new TLObject();
                            }
                        }
                    } else {
                        edit2.putInt("notify2_" + str, 2);
                        if (j == 0) {
                            i6 = ((e) r39Var).currentAccount;
                            xx7.n(i6).N(j2);
                            i7 = ((e) r39Var).currentAccount;
                            xl7.b0(i7).K1(j2, 1L);
                            if (yxbVar != null) {
                                ?? tLObject = new TLObject();
                                yxbVar.notify_settings = tLObject;
                                tLObject.mute_until = Integer.MAX_VALUE;
                            }
                        }
                    }
                    edit2.apply();
                    i8 = ((e) r39Var).currentAccount;
                    xx7.n(i8).c0(r39Var.f, r39Var.h, true);
                    if (r39Var.s != null) {
                        ?? obj2 = new Object();
                        obj2.d = j2;
                        obj2.b = true;
                        int h = ss6.h("notify2_", str, sharedPreferences, 0);
                        obj2.c = h;
                        if (h != 0) {
                            obj2.a = ss6.h("notifyuntil_", str, sharedPreferences, 0);
                        }
                        r39Var.s.i(obj2);
                    }
                }
                r39Var.finishFragment();
                return;
            default:
                ProxyListActivity proxyListActivity = (ProxyListActivity) eVar;
                ArrayList arrayList = proxyListActivity.I;
                if (i != -1) {
                    if (i != 0) {
                        if (i == 1) {
                            StringBuilder sb = new StringBuilder();
                            int size = arrayList.size();
                            while (i13 < size) {
                                Object obj3 = arrayList.get(i13);
                                i13++;
                                ena enaVar = (ena) obj3;
                                if (sb.length() > 0) {
                                    sb.append("\n\n");
                                }
                                sb.append(enaVar.a.e());
                            }
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", sb.toString());
                            if (arrayList.size() > 1) {
                                i12 = 2131745013;
                            } else {
                                i12 = 2131745014;
                            }
                            Intent createChooser = Intent.createChooser(intent, ki6.M0(i12, null));
                            createChooser.setFlags(268435456);
                            ((Context) obj).startActivity(createChooser);
                            m82 m82Var = proxyListActivity.a;
                            if (m82Var != null) {
                                m82Var.F();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(proxyListActivity.getParentActivity());
                    if (arrayList.size() > 1) {
                        i11 = 2131751433;
                    } else {
                        i11 = 2131751434;
                    }
                    String M02 = ki6.M0(i11, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.X = M02;
                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                    zeVar2.V = ki6.M0(2131751432, null);
                    alertDialog$Builder2.j(ki6.M0(2131751521, null), new e58(this, (byte) 26));
                    proxyListActivity.showDialog(zeVar2);
                    TextView textView = (TextView) zeVar2.d(-1);
                    if (textView != null) {
                        cke.X(textView, aje.k7, null);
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
