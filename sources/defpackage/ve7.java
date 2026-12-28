package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ve7 implements Runnable {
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

    public ve7(h64 h64Var, boolean z, String str, boolean z2, p3c p3cVar, k3c k3cVar, byte[] bArr, byte[] bArr2, hi4 hi4Var) {
        this.e = h64Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = p3cVar;
        this.h = k3cVar;
        this.n = bArr;
        this.r = bArr2;
        this.s = hi4Var;
    }

    @Override
    public final void run() {
        hi4 hi4Var;
        hi4 hi4Var2;
        String str;
        pmc pmcVar;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                gj7 gj7Var = (gj7) this.e;
                x54 x54Var = (e) this.f;
                d21 d21Var = (d21) this.h;
                boolean[] zArr = (boolean[]) this.n;
                qzc qzcVar = (qzc) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                oqb[] oqbVarArr = (oqb[]) this.s;
                if (x54Var == null) {
                    x54Var = LaunchActivity.T();
                }
                if (x54Var != null) {
                    if (d21Var != null) {
                        d21Var.b();
                    }
                    if (!zArr[0]) {
                        String I1 = gj7Var.I1(qzcVar.restriction_reason);
                        if (!TextUtils.isEmpty(I1)) {
                            gj7.m5(I1, x54Var);
                            return;
                        } else if (qzcVar.bot_has_main_app) {
                            long j = qzcVar.id;
                            if (x54Var instanceof yv1) {
                                j = ((yv1) x54Var).a();
                            } else if (x54Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) x54Var).a();
                            }
                            if (x54Var.getParentLayout() instanceof ActionBarLayout) {
                                x54Var = ((ActionBarLayout) x54Var.getParentLayout()).getSheetFragment();
                            }
                            nm.x1(x54Var.getFragmentView());
                            zwf b = zwf.b(gj7Var.currentAccount, j, qzcVar.id, null, null, 4, 0, 0L, null, false, str2, qzcVar, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().m(b) == null) {
                                ny0 ny0Var = new ny0(x54Var.getContext(), x54Var.getResourceProvider());
                                ny0Var.B(true);
                                ny0Var.F0 = false;
                                ny0Var.p0 = x54Var.getParentActivity();
                                ny0Var.x(x54Var, b);
                                ny0Var.show();
                                return;
                            }
                            return;
                        } else {
                            oqb oqbVar = oqbVarArr[0];
                            if (oqbVar != null && (oqbVar.menu_button instanceof krb)) {
                                if (x54Var.getParentLayout() instanceof ActionBarLayout) {
                                    x54Var = ((ActionBarLayout) x54Var.getParentLayout()).getSheetFragment();
                                }
                                krb krbVar = (krb) oqbVarArr[0].menu_button;
                                nm.x1(x54Var.getFragmentView());
                                int i2 = gj7Var.currentAccount;
                                long j2 = qzcVar.id;
                                zwf b2 = zwf.b(i2, j2, j2, krbVar.text, krbVar.url, 2, 0, 0L, null, false, str2, qzcVar, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.N1;
                                if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.N1.P().m(b2) == null) {
                                    ny0 ny0Var2 = new ny0(x54Var.getContext(), x54Var.getResourceProvider());
                                    ny0Var2.B(false);
                                    ny0Var2.F0 = true;
                                    ny0Var2.p0 = x54Var.getParentActivity();
                                    ny0Var2.x(x54Var, b2);
                                    ny0Var2.show();
                                    return;
                                }
                                return;
                            }
                            x54Var.presentFragment(yv1.ra(qzcVar.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                h64 h64Var = (h64) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                p3c p3cVar = (p3c) this.f;
                k3c k3cVar = (k3c) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                hi4 hi4Var3 = (hi4) this.s;
                og4 og4Var = (og4) h64Var.e;
                if (z3) {
                    og4Var.n.remove(str3);
                } else {
                    og4Var.h.remove(str3);
                }
                og4 og4Var2 = (og4) h64Var.e;
                if (z4) {
                    int i3 = og4Var2.s - 1;
                    og4Var2.s = i3;
                    if (i3 < 1 && (hi4Var2 = (hi4) og4Var2.f.poll()) != null) {
                        ((og4) h64Var.e).s++;
                        hi4Var2.c();
                    }
                } else {
                    int i4 = og4Var2.r - 1;
                    og4Var2.r = i4;
                    if (i4 < 1 && (hi4Var = (hi4) og4Var2.e.poll()) != null) {
                        ((og4) h64Var.e).r++;
                        hi4Var.c();
                    }
                }
                ne neVar = ((og4) h64Var.e).I;
                if (neVar != null) {
                    Utilities.d.b(new tt0(neVar, neVar.b, str3, p3cVar, k3cVar, bArr, bArr2, hi4Var3.t));
                    return;
                }
                return;
            case 2:
                gu7 gu7Var = (gu7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                jg7 jg7Var = (jg7) this.f;
                String str4 = (String) this.c;
                xa7 xa7Var = (xa7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                kd6 kd6Var = (kd6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    jg7Var.run();
                    e21.p(str4);
                    return;
                } else if (!gu7Var.c(xa7Var, characterStyle)) {
                    gu7Var.f(kd6Var, xa7Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                u98 u98Var = (u98) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                p88 p88Var = (p88) this.h;
                boolean z7 = this.b;
                cnc cncVar = (cnc) this.n;
                cnc cncVar2 = (cnc) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                m88 m88Var = (m88) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (p88Var != null) {
                        String str6 = tL_error.text;
                        p88Var.b.I1();
                    }
                    u98Var.X1(ki6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (cncVar != null) {
                        u98Var.S1(cncVar);
                    } else {
                        u98Var.S1(cncVar2);
                    }
                } else {
                    if (z8) {
                        u98Var.S1(cncVar2);
                    }
                    u98Var.S1(cncVar);
                }
                if (u98Var.b == 8) {
                    t98 t98Var = (t98) u98Var.u1.remove(cncVar2);
                    if (t98Var != null) {
                        u98Var.g0.removeView(t98Var);
                        View childAt = u98Var.g0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof t98) {
                            ((t98) childAt).setNeedDivider(false);
                        }
                    }
                    u98Var.c2();
                } else {
                    if (cncVar != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                cnc cncVar3 = (cnc) arrayList2.get(i5);
                                fnc t1 = u98Var.t1(cncVar3, false);
                                if (t1 != null) {
                                    pmc pmcVar2 = t1.data;
                                    if (pmcVar2 != null) {
                                        str = u98.i1(pmcVar2.data, u98Var.j1(pmcVar2.secret, pmcVar2.data_hash), t1.data.data_hash);
                                    } else {
                                        str = null;
                                    }
                                    cncVar = cncVar3;
                                } else {
                                    i5++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        if (cncVar == null) {
                            cncVar = (cnc) arrayList2.get(0);
                        }
                    } else {
                        str = null;
                    }
                    if (z8) {
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        u98Var.W1(cncVar2, null, null, cncVar, str, z7, i);
                    } else {
                        String str7 = str;
                        cnc cncVar4 = cncVar;
                        fnc t12 = u98Var.t1(cncVar2, false);
                        if (t12 != null && (pmcVar = t12.data) != null) {
                            str5 = u98.i1(pmcVar.data, u98Var.j1(pmcVar.secret, pmcVar.data_hash), t12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        u98Var.W1(cncVar2, null, str8, cncVar4, str7, z7, i);
                    }
                }
                if (m88Var != null) {
                    m88Var.run();
                    return;
                }
                return;
        }
    }

    public ve7(gj7 gj7Var, e eVar, d21 d21Var, boolean[] zArr, qzc qzcVar, String str, boolean z, boolean z2, oqb[] oqbVarArr) {
        this.e = gj7Var;
        this.f = eVar;
        this.h = d21Var;
        this.n = zArr;
        this.r = qzcVar;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = oqbVarArr;
    }

    public ve7(gu7 gu7Var, boolean z, boolean z2, jg7 jg7Var, Activity activity, String str, xa7 xa7Var, CharacterStyle characterStyle, kd6 kd6Var, ArrayList arrayList) {
        this.e = gu7Var;
        this.b = z;
        this.d = z2;
        this.f = jg7Var;
        this.c = str;
        this.h = xa7Var;
        this.n = characterStyle;
        this.r = kd6Var;
        this.s = arrayList;
    }

    public ve7(u98 u98Var, TLRPC.TL_error tL_error, p88 p88Var, boolean z, cnc cncVar, cnc cncVar2, boolean z2, ArrayList arrayList, m88 m88Var) {
        this.e = u98Var;
        this.f = tL_error;
        this.h = p88Var;
        this.b = z;
        this.n = cncVar;
        this.r = cncVar2;
        this.d = z2;
        this.c = arrayList;
        this.s = m88Var;
    }
}
