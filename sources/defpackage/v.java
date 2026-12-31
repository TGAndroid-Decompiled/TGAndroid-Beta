package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class v extends bia {
    public final byte T2;
    public final Object U2;

    public v(zxa zxaVar, Context context, String str, String str2, wue wueVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, wueVar);
        this.T2 = (byte) 12;
        this.U2 = zxaVar;
        this.U1 = true;
    }

    @Override
    public final void C() {
        byte b = this.T2;
        Object obj = this.U2;
        switch (b) {
            case 7:
                super.C();
                ((xb8) obj).D2 = null;
                return;
            case 13:
                super.C();
                e eVar = ((l7b) obj).E1;
                if (eVar instanceof wu1) {
                    pm.a3(eVar.getParentActivity(), eVar.getClassGuid());
                    if (((wu1) eVar).e0.getVisibility() == 0) {
                        eVar.getFragmentView().requestLayout();
                        return;
                    }
                    return;
                }
                return;
            default:
                super.C();
                return;
        }
    }

    @Override
    public final void H0(bm6 bm6Var, int i, fyb fybVar, boolean z) {
        String str;
        int m;
        String a0;
        String a02;
        boolean z2;
        String a03;
        String str2;
        String str3;
        byte b = this.T2;
        Object obj = this.U2;
        switch (b) {
            case 0:
                FrameLayout frameLayout = ((a1) obj).C2;
                if (z) {
                    j41 j41Var = new j41(frameLayout, this.K0);
                    if (bm6Var.m() == 1) {
                        long j = bm6Var.j(0);
                        if (j == zhf.h(this.a).n) {
                            c41 G = j41Var.G(2131624202, 5000, pm.X2(rf6.a0(null, null, 2131754964, new Object[0])));
                            G.s = false;
                            G.j();
                        } else {
                            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                            int i3 = this.a;
                            if (i2 < 0) {
                                iqb O0 = gg7.w1(i3).O0(Long.valueOf(-j));
                                if (fybVar != null) {
                                    str = fybVar.title;
                                } else {
                                    str = O0.title;
                                }
                                c41 G2 = j41Var.G(2131624029, 5000, pm.X2(rf6.a0(null, null, 2131754968, str)));
                                G2.s = false;
                                G2.j();
                            } else {
                                c41 G3 = j41Var.G(2131624029, 5000, pm.X2(rf6.a0(null, null, 2131754968, gg7.w1(i3).b2(Long.valueOf(j)).first_name)));
                                G3.s = false;
                                G3.j();
                            }
                        }
                    } else {
                        c41 Q = j41Var.Q(2131624029, 36, pm.X2(rf6.G(bm6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(bm6Var.m()))));
                        Q.s = false;
                        Q.j();
                    }
                    try {
                        frameLayout.performHapticFeedback(3);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 1:
                if (z) {
                    if (bm6Var != null && bm6Var.m() == 1) {
                        long j2 = ((qub) bm6Var.n(0)).id;
                        if (j2 != 0 && j2 != zhf.h(this.a).e()) {
                            a0 = rf6.a0(null, null, 2131748826, gg7.w1(this.a).E1(j2, true));
                        } else {
                            a0 = rf6.M0(2131748827, null);
                        }
                    } else {
                        if (bm6Var == null) {
                            m = 1;
                        } else {
                            m = bm6Var.m();
                        }
                        a0 = rf6.a0(null, null, 2131748829, rf6.G(m, "Chats", new Object[0]));
                    }
                    c41 Q2 = new j41(((sy0) obj).H, this.K0).Q(2131624029, 36, pm.X2(a0));
                    Q2.s = false;
                    Q2.j();
                    return;
                }
                return;
            case 2:
                if (z) {
                    pm.i3(new kv2(this, bm6Var, i), 250L);
                    return;
                }
                return;
            case 3:
                pm.i3(new rg7(this, bm6Var, i, (byte) 23), 100L);
                return;
            case 4:
                if (z) {
                    rd5 rd5Var = (rd5) obj;
                    if (bm6Var.m() == 1) {
                        rd5Var.Y0().m(((qub) bm6Var.n(0)).id, Integer.valueOf(i), 41);
                        return;
                    } else {
                        rd5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(bm6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 5:
                if (z) {
                    if (bm6Var != null && bm6Var.m() == 1) {
                        long j3 = ((qub) bm6Var.n(0)).id;
                        if (j3 != 0 && j3 != zhf.h(this.a).e()) {
                            a02 = rf6.a0(null, null, 2131748826, gg7.w1(this.a).E1(j3, true));
                        } else {
                            a02 = rf6.M0(2131748827, null);
                        }
                    } else {
                        a02 = rf6.a0(null, null, 2131748829, rf6.G(i, "Chats", new Object[0]));
                    }
                    ((w86) obj).f(pm.X2(a02));
                    return;
                }
                return;
            case 6:
                zn6 zn6Var = ((yn6) obj).O;
                if (z) {
                    if (bm6Var != null && bm6Var.m() == 1) {
                        long j4 = ((qub) bm6Var.n(0)).id;
                        if (j4 != 0 && j4 != zn6Var.getUserConfig().e()) {
                            a03 = rf6.a0(null, null, 2131748826, zn6Var.getMessagesController().E1(j4, true));
                        } else {
                            a03 = rf6.M0(2131748827, null);
                        }
                        z2 = true;
                    } else {
                        z2 = true;
                        a03 = rf6.a0(null, null, 2131748829, rf6.G(i, "Chats", new Object[0]));
                    }
                    c41 Q3 = j41.b0(zn6Var).Q(2131624029, 36, pm.X2(a03));
                    Q3.s = false;
                    Q3.k(z2);
                    return;
                }
                return;
            case 7:
                xb8 xb8Var = (xb8) obj;
                if (z) {
                    j41 j41Var2 = new j41(xb8Var.G0, this.K0);
                    if (bm6Var.m() == 1) {
                        long j5 = bm6Var.j(0);
                        if (j5 == zhf.h(this.a).n) {
                            c41 G4 = j41Var2.G(2131624202, 5000, pm.X2(rf6.a0(null, null, 2131743877, new Object[0])));
                            G4.s = false;
                            G4.j();
                        } else {
                            int i4 = (j5 > 0L ? 1 : (j5 == 0L ? 0 : -1));
                            int i5 = this.a;
                            if (i4 < 0) {
                                iqb O02 = gg7.w1(i5).O0(Long.valueOf(-j5));
                                if (fybVar != null) {
                                    str2 = fybVar.title;
                                } else {
                                    str2 = O02.title;
                                }
                                c41 G5 = j41Var2.G(2131624029, 5000, pm.X2(rf6.a0(null, null, 2131743890, str2)));
                                G5.s = false;
                                G5.j();
                            } else {
                                c41 G6 = j41Var2.G(2131624029, 5000, pm.X2(rf6.a0(null, null, 2131743890, gg7.w1(i5).b2(Long.valueOf(j5)).first_name)));
                                G6.s = false;
                                G6.j();
                            }
                        }
                    } else {
                        c41 Q4 = j41Var2.Q(2131624029, 36, pm.X2(rf6.G(bm6Var.m(), "StorySharedToManyChats", Integer.valueOf(bm6Var.m()))));
                        Q4.s = false;
                        Q4.j();
                    }
                    try {
                        xb8Var.performHapticFeedback(3);
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                return;
            case 8:
                if (z) {
                    pm.i3(new as8(this, bm6Var, i, (byte) 18), 250L);
                    return;
                }
                return;
            case 9:
                if (z) {
                    pm.i3(new as8(this, bm6Var, i, (byte) 19), 250L);
                    return;
                }
                return;
            case 10:
                if (z) {
                    int m2 = bm6Var.m();
                    UndoView undoView = ((ev9) obj).M;
                    if (m2 == 1) {
                        undoView.m(((qub) bm6Var.n(0)).id, Integer.valueOf(i), 41);
                        return;
                    } else {
                        undoView.k(0L, 41, Integer.valueOf(i), Integer.valueOf(bm6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 11:
                pm.i3(new lw8((e) obj, bm6Var, i, (byte) 11), 100L);
                return;
            case 12:
                if (z) {
                    j41 j6 = j();
                    if (bm6Var.m() == 1) {
                        long j7 = bm6Var.j(0);
                        if (j7 == zhf.h(this.a).n) {
                            c41 G7 = j6.G(2131624202, 5000, pm.X2(rf6.a0(null, null, 2131748522, new Object[0])));
                            G7.s = false;
                            G7.u = true;
                            G7.j();
                        } else {
                            int i6 = (j7 > 0L ? 1 : (j7 == 0L ? 0 : -1));
                            int i7 = this.a;
                            if (i6 < 0) {
                                iqb O03 = gg7.w1(i7).O0(Long.valueOf(-j7));
                                if (fybVar != null) {
                                    str3 = fybVar.title;
                                } else {
                                    str3 = O03.title;
                                }
                                c41 G8 = j6.G(2131624029, 5000, pm.X2(rf6.a0(null, null, 2131748526, str3)));
                                G8.s = false;
                                G8.u = true;
                                G8.j();
                            } else {
                                c41 G9 = j6.G(2131624029, 5000, pm.X2(rf6.a0(null, null, 2131748526, gg7.w1(i7).b2(Long.valueOf(j7)).first_name)));
                                G9.s = false;
                                G9.u = true;
                                G9.j();
                            }
                        }
                    } else {
                        c41 Q5 = j6.Q(2131624029, 36, pm.X2(rf6.G(bm6Var.m(), "LinkSharedToManyChats", Integer.valueOf(bm6Var.m()))));
                        Q5.s = false;
                        Q5.u = true;
                        Q5.j();
                    }
                    try {
                        this.c.performHapticFeedback(3);
                        return;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                return;
            case 13:
                if (z) {
                    pm.i3(new lw8(this, bm6Var, i, (byte) 21), 100L);
                    return;
                }
                return;
            default:
                if (z) {
                    int m3 = bm6Var.m();
                    kxe kxeVar = (kxe) ((po8) obj).b;
                    if (m3 == 1) {
                        kxeVar.q0.m(((qub) bm6Var.n(0)).id, Integer.valueOf(i), 61);
                        return;
                    } else {
                        kxeVar.q0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(bm6Var.m()), null, null);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void I0(View view) {
        heb hebVar;
        byte b = this.T2;
        Object obj = this.U2;
        switch (b) {
            case 7:
                ((xb8) obj).V0();
                return;
            case 12:
                zxa zxaVar = (zxa) obj;
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    if (view instanceof eia) {
                        hebVar = jeb.b((eia) view);
                    } else {
                        hebVar = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    z77 z77Var = zxaVar.E2;
                    if (z77Var != null) {
                        arrayList.add(z77Var);
                    } else if (zxaVar.r1() instanceof nxc) {
                        long e = zhf.h(zxaVar.a).e();
                        fac facVar = new fac();
                        facVar.peer_id = gg7.w1(zxaVar.a).C1(e);
                        facVar.from_id = gg7.w1(zxaVar.a).C1(e);
                        facVar.date = ConnectionsManager.getInstance(zxaVar.a).getCurrentTime();
                        ?? gacVar = new gac();
                        gacVar.gift = (nxc) zxaVar.r1();
                        gacVar.upgrade = true;
                        facVar.action = gacVar;
                        z77 z77Var2 = new z77(zxaVar.a, facVar, false, false);
                        z77Var2.b6();
                        arrayList.add(z77Var2);
                    } else {
                        return;
                    }
                    neb D = neb.D(launchActivity, zxaVar.a);
                    D.V = new du1(zxaVar, D, view, (byte) 1);
                    D.U(hebVar, bbb.x(arrayList));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public v(KeyEvent.Callback callback, Context context, String str, String str2, wue wueVar, byte b) {
        super(context, null, str, false, str2, false, wueVar);
        this.T2 = b;
        this.U2 = callback;
    }

    public v(Object obj, Activity activity, String str, byte b) {
        super(activity, null, str, false, null, false, null);
        this.T2 = b;
        this.U2 = obj;
    }

    public v(Object obj, Activity activity, String str, String str2, byte b) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = b;
        this.U2 = obj;
    }

    public v(Context context, String str, String str2, wue wueVar, Object obj, byte b) {
        super(context, null, str, false, str2, false, wueVar);
        this.T2 = b;
        this.U2 = obj;
    }

    public v(ev9 ev9Var, Context context, String str, String str2) {
        super(context, null, str, null, false, str2, null, true);
        this.T2 = (byte) 10;
        this.U2 = ev9Var;
    }

    public v(xb8 xb8Var, Context context, String str, String str2, boolean z, vv0 vv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, vv0Var);
        this.T2 = (byte) 7;
        this.U2 = xb8Var;
    }

    public v(rd5 rd5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = (byte) 4;
        this.U2 = rd5Var;
    }
}
