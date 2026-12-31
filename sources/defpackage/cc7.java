package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class cc7 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final Serializable c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public cc7(k44 k44Var, boolean z, String str, boolean z2, k1c k1cVar, f1c f1cVar, byte[] bArr, byte[] bArr2, eg4 eg4Var) {
        this.e = k44Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = k1cVar;
        this.h = f1cVar;
        this.n = bArr;
        this.r = bArr2;
        this.s = eg4Var;
    }

    @Override
    public final void run() {
        eg4 eg4Var;
        eg4 eg4Var2;
        String str;
        qtc qtcVar;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                gg7 gg7Var = (gg7) this.e;
                a44 a44Var = (e) this.f;
                t11 t11Var = (t11) this.h;
                boolean[] zArr = (boolean[]) this.n;
                s8d s8dVar = (s8d) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                qlb[] qlbVarArr = (qlb[]) this.s;
                if (a44Var == null) {
                    a44Var = LaunchActivity.T();
                }
                if (a44Var != null) {
                    if (t11Var != null) {
                        t11Var.b();
                    }
                    if (!zArr[0]) {
                        String I1 = gg7Var.I1(s8dVar.restriction_reason);
                        if (!TextUtils.isEmpty(I1)) {
                            gg7.k5(I1, a44Var);
                            return;
                        } else if (s8dVar.bot_has_main_app) {
                            long j = s8dVar.id;
                            if (a44Var instanceof wu1) {
                                j = ((wu1) a44Var).a();
                            } else if (a44Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) a44Var).a();
                            }
                            if (a44Var.getParentLayout() instanceof ActionBarLayout) {
                                a44Var = ((ActionBarLayout) a44Var.getParentLayout()).getSheetFragment();
                            }
                            pm.x1(a44Var.getFragmentView());
                            m8g b = m8g.b(gg7Var.currentAccount, j, s8dVar.id, null, null, 4, 0, 0L, null, false, str2, s8dVar, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().m(b) == null) {
                                cy0 cy0Var = new cy0(a44Var.getContext(), a44Var.getResourceProvider());
                                cy0Var.B(true);
                                cy0Var.F0 = false;
                                cy0Var.p0 = a44Var.getParentActivity();
                                cy0Var.x(a44Var, b);
                                cy0Var.show();
                                return;
                            }
                            return;
                        } else {
                            qlb qlbVar = qlbVarArr[0];
                            if (qlbVar != null && (qlbVar.menu_button instanceof umb)) {
                                if (a44Var.getParentLayout() instanceof ActionBarLayout) {
                                    a44Var = ((ActionBarLayout) a44Var.getParentLayout()).getSheetFragment();
                                }
                                umb umbVar = (umb) qlbVarArr[0].menu_button;
                                pm.x1(a44Var.getFragmentView());
                                int i2 = gg7Var.currentAccount;
                                long j2 = s8dVar.id;
                                m8g b2 = m8g.b(i2, j2, j2, umbVar.text, umbVar.url, 2, 0, 0L, null, false, str2, s8dVar, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.N1;
                                if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.N1.P().m(b2) == null) {
                                    cy0 cy0Var2 = new cy0(a44Var.getContext(), a44Var.getResourceProvider());
                                    cy0Var2.B(false);
                                    cy0Var2.F0 = true;
                                    cy0Var2.p0 = a44Var.getParentActivity();
                                    cy0Var2.x(a44Var, b2);
                                    cy0Var2.show();
                                    return;
                                }
                                return;
                            }
                            a44Var.presentFragment(wu1.ra(s8dVar.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                k44 k44Var = (k44) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                k1c k1cVar = (k1c) this.f;
                f1c f1cVar = (f1c) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                eg4 eg4Var3 = (eg4) this.s;
                le4 le4Var = (le4) k44Var.e;
                if (z3) {
                    le4Var.n.remove(str3);
                } else {
                    le4Var.h.remove(str3);
                }
                le4 le4Var2 = (le4) k44Var.e;
                if (z4) {
                    int i3 = le4Var2.s - 1;
                    le4Var2.s = i3;
                    if (i3 < 1 && (eg4Var2 = (eg4) le4Var2.f.poll()) != null) {
                        ((le4) k44Var.e).s++;
                        eg4Var2.c();
                    }
                } else {
                    int i4 = le4Var2.r - 1;
                    le4Var2.r = i4;
                    if (i4 < 1 && (eg4Var = (eg4) le4Var2.e.poll()) != null) {
                        ((le4) k44Var.e).r++;
                        eg4Var.c();
                    }
                }
                pe peVar = ((le4) k44Var.e).I;
                if (peVar != null) {
                    Utilities.d.b(new it0(peVar, peVar.b, str3, k1cVar, f1cVar, bArr, bArr2, eg4Var3.t));
                    return;
                }
                return;
            case 2:
                sca scaVar = (sca) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                xc7 xc7Var = (xc7) this.f;
                String str4 = (String) this.c;
                z77 z77Var = (z77) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                aa6 aa6Var = (aa6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    xc7Var.run();
                    j4h.p(str4);
                    return;
                } else if (!scaVar.t(z77Var, characterStyle)) {
                    scaVar.A(aa6Var, z77Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                x68 x68Var = (x68) this.e;
                jxb jxbVar = (jxb) this.f;
                u58 u58Var = (u58) this.h;
                boolean z7 = this.b;
                duc ducVar = (duc) this.n;
                duc ducVar2 = (duc) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                r58 r58Var = (r58) this.s;
                String str5 = null;
                if (jxbVar != null) {
                    if (u58Var != null) {
                        String str6 = jxbVar.text;
                        u58Var.b.I1();
                    }
                    x68Var.X1(rf6.M0(2131689472, null), jxbVar.text);
                    return;
                }
                if (z7) {
                    if (ducVar != null) {
                        x68Var.S1(ducVar);
                    } else {
                        x68Var.S1(ducVar2);
                    }
                } else {
                    if (z8) {
                        x68Var.S1(ducVar2);
                    }
                    x68Var.S1(ducVar);
                }
                if (x68Var.b == 8) {
                    w68 w68Var = (w68) x68Var.u1.remove(ducVar2);
                    if (w68Var != null) {
                        x68Var.g0.removeView(w68Var);
                        View childAt = x68Var.g0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof w68) {
                            ((w68) childAt).setNeedDivider(false);
                        }
                    }
                    x68Var.c2();
                } else {
                    if (ducVar != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                duc ducVar3 = (duc) arrayList2.get(i5);
                                guc t1 = x68Var.t1(ducVar3, false);
                                if (t1 != null) {
                                    qtc qtcVar2 = t1.data;
                                    if (qtcVar2 != null) {
                                        str = x68.i1(qtcVar2.data, x68Var.j1(qtcVar2.secret, qtcVar2.data_hash), t1.data.data_hash);
                                    } else {
                                        str = null;
                                    }
                                    ducVar = ducVar3;
                                } else {
                                    i5++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        if (ducVar == null) {
                            ducVar = (duc) arrayList2.get(0);
                        }
                    } else {
                        str = null;
                    }
                    if (z8) {
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        x68Var.W1(ducVar2, null, null, ducVar, str, z7, i);
                    } else {
                        String str7 = str;
                        duc ducVar4 = ducVar;
                        guc t12 = x68Var.t1(ducVar2, false);
                        if (t12 != null && (qtcVar = t12.data) != null) {
                            str5 = x68.i1(qtcVar.data, x68Var.j1(qtcVar.secret, qtcVar.data_hash), t12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        x68Var.W1(ducVar2, null, str8, ducVar4, str7, z7, i);
                    }
                }
                if (r58Var != null) {
                    r58Var.run();
                    return;
                }
                return;
        }
    }

    public cc7(gg7 gg7Var, e eVar, t11 t11Var, boolean[] zArr, s8d s8dVar, String str, boolean z, boolean z2, qlb[] qlbVarArr) {
        this.e = gg7Var;
        this.f = eVar;
        this.h = t11Var;
        this.n = zArr;
        this.r = s8dVar;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = qlbVarArr;
    }

    public cc7(x68 x68Var, jxb jxbVar, u58 u58Var, boolean z, duc ducVar, duc ducVar2, boolean z2, ArrayList arrayList, r58 r58Var) {
        this.e = x68Var;
        this.f = jxbVar;
        this.h = u58Var;
        this.b = z;
        this.n = ducVar;
        this.r = ducVar2;
        this.d = z2;
        this.c = arrayList;
        this.s = r58Var;
    }

    public cc7(sca scaVar, boolean z, boolean z2, xc7 xc7Var, Activity activity, String str, z77 z77Var, CharacterStyle characterStyle, aa6 aa6Var, ArrayList arrayList) {
        this.e = scaVar;
        this.b = z;
        this.d = z2;
        this.f = xc7Var;
        this.c = str;
        this.h = z77Var;
        this.n = characterStyle;
        this.r = aa6Var;
        this.s = arrayList;
    }
}
