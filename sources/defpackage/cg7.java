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
public final class cg7 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final Serializable c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public cg7(i64 i64Var, boolean z, String str, boolean z2, g6c g6cVar, b6c b6cVar, byte[] bArr, byte[] bArr2, ii4 ii4Var) {
        this.e = i64Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = g6cVar;
        this.h = b6cVar;
        this.n = bArr;
        this.r = bArr2;
        this.s = ii4Var;
    }

    @Override
    public final void run() {
        ii4 ii4Var;
        ii4 ii4Var2;
        String str;
        hpc hpcVar;
        LinearLayout linearLayout;
        int i = 0;
        switch (this.a) {
            case 0:
                mk7 mk7Var = (mk7) this.e;
                y54 y54Var = (e) this.f;
                e21 e21Var = (e21) this.h;
                boolean[] zArr = (boolean[]) this.n;
                k2d k2dVar = (k2d) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                wsb[] wsbVarArr = (wsb[]) this.s;
                if (y54Var == null) {
                    y54Var = LaunchActivity.T();
                }
                if (y54Var != null) {
                    if (e21Var != null) {
                        e21Var.b();
                    }
                    if (!zArr[0]) {
                        String I1 = mk7Var.I1(k2dVar.restriction_reason);
                        if (!TextUtils.isEmpty(I1)) {
                            mk7.k5(I1, y54Var);
                            return;
                        } else if (k2dVar.bot_has_main_app) {
                            long j = k2dVar.id;
                            if (y54Var instanceof yv1) {
                                j = ((yv1) y54Var).a();
                            } else if (y54Var instanceof ProfileActivity) {
                                j = ((ProfileActivity) y54Var).a();
                            }
                            if (y54Var.getParentLayout() instanceof ActionBarLayout) {
                                y54Var = ((ActionBarLayout) y54Var.getParentLayout()).getSheetFragment();
                            }
                            nm.x1(y54Var.getFragmentView());
                            t0g b = t0g.b(mk7Var.currentAccount, j, k2dVar.id, null, null, 4, 0, 0L, null, false, str2, k2dVar, 0, z, z2);
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().m(b) == null) {
                                ny0 ny0Var = new ny0(y54Var.getContext(), y54Var.getResourceProvider());
                                ny0Var.B(true);
                                ny0Var.F0 = false;
                                ny0Var.p0 = y54Var.getParentActivity();
                                ny0Var.x(y54Var, b);
                                ny0Var.show();
                                return;
                            }
                            return;
                        } else {
                            wsb wsbVar = wsbVarArr[0];
                            if (wsbVar != null && (wsbVar.menu_button instanceof stb)) {
                                if (y54Var.getParentLayout() instanceof ActionBarLayout) {
                                    y54Var = ((ActionBarLayout) y54Var.getParentLayout()).getSheetFragment();
                                }
                                stb stbVar = (stb) wsbVarArr[0].menu_button;
                                nm.x1(y54Var.getFragmentView());
                                int i2 = mk7Var.currentAccount;
                                long j2 = k2dVar.id;
                                t0g b2 = t0g.b(i2, j2, j2, stbVar.text, stbVar.url, 2, 0, 0L, null, false, str2, k2dVar, 0, z, z2);
                                LaunchActivity launchActivity2 = LaunchActivity.N1;
                                if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.N1.P().m(b2) == null) {
                                    ny0 ny0Var2 = new ny0(y54Var.getContext(), y54Var.getResourceProvider());
                                    ny0Var2.B(false);
                                    ny0Var2.F0 = true;
                                    ny0Var2.p0 = y54Var.getParentActivity();
                                    ny0Var2.x(y54Var, b2);
                                    ny0Var2.show();
                                    return;
                                }
                                return;
                            }
                            y54Var.presentFragment(yv1.ra(k2dVar.id));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                i64 i64Var = (i64) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                g6c g6cVar = (g6c) this.f;
                b6c b6cVar = (b6c) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                ii4 ii4Var3 = (ii4) this.s;
                pg4 pg4Var = (pg4) i64Var.e;
                if (z3) {
                    pg4Var.n.remove(str3);
                } else {
                    pg4Var.h.remove(str3);
                }
                pg4 pg4Var2 = (pg4) i64Var.e;
                if (z4) {
                    int i3 = pg4Var2.s - 1;
                    pg4Var2.s = i3;
                    if (i3 < 1 && (ii4Var2 = (ii4) pg4Var2.f.poll()) != null) {
                        ((pg4) i64Var.e).s++;
                        ii4Var2.c();
                    }
                } else {
                    int i4 = pg4Var2.r - 1;
                    pg4Var2.r = i4;
                    if (i4 < 1 && (ii4Var = (ii4) pg4Var2.e.poll()) != null) {
                        ((pg4) i64Var.e).r++;
                        ii4Var.c();
                    }
                }
                ne neVar = ((pg4) i64Var.e).I;
                if (neVar != null) {
                    Utilities.d.b(new tt0(neVar, neVar.b, str3, g6cVar, b6cVar, bArr, bArr2, ii4Var3.t));
                    return;
                }
                return;
            case 2:
                ov7 ov7Var = (ov7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                kh7 kh7Var = (kh7) this.f;
                String str4 = (String) this.c;
                dc7 dc7Var = (dc7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                od6 od6Var = (od6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    kh7Var.run();
                    f21.p(str4);
                    return;
                } else if (!ov7Var.f(dc7Var, characterStyle)) {
                    ov7Var.j(od6Var, dc7Var, arrayList, characterStyle, true);
                    return;
                } else {
                    return;
                }
            default:
                mb8 mb8Var = (mb8) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                ha8 ha8Var = (ha8) this.h;
                boolean z7 = this.b;
                upc upcVar = (upc) this.n;
                upc upcVar2 = (upc) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                ea8 ea8Var = (ea8) this.s;
                String str5 = null;
                if (tL_error != null) {
                    if (ha8Var != null) {
                        String str6 = tL_error.text;
                        ha8Var.b.I1();
                    }
                    mb8Var.X1(fj6.M0(2131689472, null), tL_error.text);
                    return;
                }
                if (z7) {
                    if (upcVar != null) {
                        mb8Var.S1(upcVar);
                    } else {
                        mb8Var.S1(upcVar2);
                    }
                } else {
                    if (z8) {
                        mb8Var.S1(upcVar2);
                    }
                    mb8Var.S1(upcVar);
                }
                if (mb8Var.b == 8) {
                    lb8 lb8Var = (lb8) mb8Var.u1.remove(upcVar2);
                    if (lb8Var != null) {
                        mb8Var.g0.removeView(lb8Var);
                        View childAt = mb8Var.g0.getChildAt(linearLayout.getChildCount() - 6);
                        if (childAt instanceof lb8) {
                            ((lb8) childAt).setNeedDivider(false);
                        }
                    }
                    mb8Var.c2();
                } else {
                    if (upcVar != null && arrayList2 != null && arrayList2.size() > 1) {
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size) {
                                upc upcVar3 = (upc) arrayList2.get(i5);
                                xpc t1 = mb8Var.t1(upcVar3, false);
                                if (t1 != null) {
                                    hpc hpcVar2 = t1.data;
                                    if (hpcVar2 != null) {
                                        str = mb8.i1(hpcVar2.data, mb8Var.j1(hpcVar2.secret, hpcVar2.data_hash), t1.data.data_hash);
                                    } else {
                                        str = null;
                                    }
                                    upcVar = upcVar3;
                                } else {
                                    i5++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        if (upcVar == null) {
                            upcVar = (upc) arrayList2.get(0);
                        }
                    } else {
                        str = null;
                    }
                    if (z8) {
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        mb8Var.W1(upcVar2, null, null, upcVar, str, z7, i);
                    } else {
                        String str7 = str;
                        upc upcVar4 = upcVar;
                        xpc t12 = mb8Var.t1(upcVar2, false);
                        if (t12 != null && (hpcVar = t12.data) != null) {
                            str5 = mb8.i1(hpcVar.data, mb8Var.j1(hpcVar.secret, hpcVar.data_hash), t12.data.data_hash);
                        }
                        String str8 = str5;
                        if (arrayList2 != null) {
                            i = arrayList2.size();
                        }
                        mb8Var.W1(upcVar2, null, str8, upcVar4, str7, z7, i);
                    }
                }
                if (ea8Var != null) {
                    ea8Var.run();
                    return;
                }
                return;
        }
    }

    public cg7(mk7 mk7Var, e eVar, e21 e21Var, boolean[] zArr, k2d k2dVar, String str, boolean z, boolean z2, wsb[] wsbVarArr) {
        this.e = mk7Var;
        this.f = eVar;
        this.h = e21Var;
        this.n = zArr;
        this.r = k2dVar;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = wsbVarArr;
    }

    public cg7(ov7 ov7Var, boolean z, boolean z2, kh7 kh7Var, Activity activity, String str, dc7 dc7Var, CharacterStyle characterStyle, od6 od6Var, ArrayList arrayList) {
        this.e = ov7Var;
        this.b = z;
        this.d = z2;
        this.f = kh7Var;
        this.c = str;
        this.h = dc7Var;
        this.n = characterStyle;
        this.r = od6Var;
        this.s = arrayList;
    }

    public cg7(mb8 mb8Var, TLRPC.TL_error tL_error, ha8 ha8Var, boolean z, upc upcVar, upc upcVar2, boolean z2, ArrayList arrayList, ea8 ea8Var) {
        this.e = mb8Var;
        this.f = tL_error;
        this.h = ha8Var;
        this.b = z;
        this.n = upcVar;
        this.r = upcVar2;
        this.d = z2;
        this.c = arrayList;
        this.s = ea8Var;
    }
}
