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
public final class hb2 extends c6 {
    public final byte a;
    public final Object b;
    public final e c;

    public hb2(e eVar, Object obj, byte b) {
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
                ob2 ob2Var = (ob2) eVar;
                if (i == -1) {
                    ob2Var.finishFragment();
                    return;
                } else if (i == 1) {
                    jva jvaVar = ob2Var.r;
                    if (jvaVar == null || !jvaVar.y.f) {
                        String K = qe2.K(ob2Var.b0, false);
                        if (ob2Var.Z && !TextUtils.isEmpty(K)) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ob2Var.getResourceProvider(), (Context) obj);
                            if (ob2Var.e0) {
                                i2 = 2131748308;
                            } else {
                                i2 = 2131748306;
                            }
                            String M0 = fj6.M0(i2, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (ob2Var.e0) {
                                i3 = 2131748309;
                            } else {
                                i3 = 2131748307;
                            }
                            zeVar.X = nm.X2(fj6.a0(null, null, i3, zt6.q(ob2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                            alertDialog$Builder.j(fj6.M0(2131751694, null), new md1(this, (byte) 24));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            ob2Var.showDialog(zeVar);
                            return;
                        }
                        ob2Var.n0();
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
                    nm.i3(new lv7(this, (a8) obj, (byte) 22), 150L);
                    passcodeActivity.h.setText("");
                    im2[] im2VarArr = passcodeActivity.n.f;
                    int length = im2VarArr.length;
                    while (i13 < length) {
                        im2VarArr[i13].setText("");
                        i13++;
                    }
                    passcodeActivity.G0();
                    return;
                } else {
                    return;
                }
            case 2:
                String str = (String) obj;
                j59 j59Var = (j59) eVar;
                long j = j59Var.h;
                long j2 = j59Var.f;
                if (i == -1) {
                    if (!j59Var.n && j59Var.r) {
                        i10 = ((e) j59Var).currentAccount;
                        SharedPreferences.Editor edit = mk7.w1(i10).c4.edit();
                        edit.putInt("notify2_" + str, 0).apply();
                    }
                } else if (i == 1) {
                    i4 = ((e) j59Var).currentAccount;
                    SharedPreferences sharedPreferences = mk7.w1(i4).c4;
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putBoolean("custom_" + str, true);
                    i5 = ((e) j59Var).currentAccount;
                    g0c g0cVar = (g0c) mk7.w1(i5).W.f(j2);
                    if (j59Var.r) {
                        edit2.putInt("notify2_" + str, 0);
                        if (j == 0) {
                            i9 = ((e) j59Var).currentAccount;
                            cn7.c0(i9).L1(j2, 0L);
                            if (g0cVar != null) {
                                g0cVar.notify_settings = new TLObject();
                            }
                        }
                    } else {
                        edit2.putInt("notify2_" + str, 2);
                        if (j == 0) {
                            i6 = ((e) j59Var).currentAccount;
                            dz7.n(i6).N(j2);
                            i7 = ((e) j59Var).currentAccount;
                            cn7.c0(i7).L1(j2, 1L);
                            if (g0cVar != null) {
                                ?? tLObject = new TLObject();
                                g0cVar.notify_settings = tLObject;
                                tLObject.mute_until = Integer.MAX_VALUE;
                            }
                        }
                    }
                    edit2.apply();
                    i8 = ((e) j59Var).currentAccount;
                    dz7.n(i8).c0(j59Var.f, j59Var.h, true);
                    if (j59Var.s != null) {
                        ?? obj2 = new Object();
                        obj2.d = j2;
                        obj2.b = true;
                        int h = zt6.h("notify2_", str, sharedPreferences, 0);
                        obj2.c = h;
                        if (h != 0) {
                            obj2.a = zt6.h("notifyuntil_", str, sharedPreferences, 0);
                        }
                        j59Var.s.i(obj2);
                    }
                }
                j59Var.finishFragment();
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
                                zoa zoaVar = (zoa) obj3;
                                if (sb.length() > 0) {
                                    sb.append("\n\n");
                                }
                                sb.append(zoaVar.a.e());
                            }
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", sb.toString());
                            if (arrayList.size() > 1) {
                                i12 = 2131744980;
                            } else {
                                i12 = 2131744981;
                            }
                            Intent createChooser = Intent.createChooser(intent, fj6.M0(i12, null));
                            createChooser.setFlags(268435456);
                            ((Context) obj).startActivity(createChooser);
                            n82 n82Var = proxyListActivity.a;
                            if (n82Var != null) {
                                n82Var.F();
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
                    String M02 = fj6.M0(i11, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.X = M02;
                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                    zeVar2.V = fj6.M0(2131751432, null);
                    alertDialog$Builder2.j(fj6.M0(2131751521, null), new o79(this, (byte) 0));
                    proxyListActivity.showDialog(zeVar2);
                    TextView textView = (TextView) zeVar2.d(-1);
                    if (textView != null) {
                        ane.X(textView, yle.k7, null);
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
