package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;
public final class qma extends qb9 {
    public final byte c;
    public final Object d;
    public final Object e;

    public qma(Context context) {
        this.c = (byte) 3;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ch3 ch3Var = new ch3();
        ch3Var.a = rf6.M0(2131743584, null);
        ch3Var.b = rf6.M0(2131743576, null);
        ch3Var.c = (byte) 0;
        ch3Var.d = (byte) 0;
        ch3Var.e = true;
        ch3Var.f = false;
        ch3Var.g = (byte) 0;
        ch3Var.h = currentTimeMillis;
        ch3Var.i = false;
        ch3Var.j = false;
        ch3Var.k = 2;
        arrayList.add(ch3Var);
        ch3 ch3Var2 = new ch3();
        ch3Var2.a = rf6.M0(2131743583, null);
        ch3Var2.b = rf6.M0(2131743575, null);
        ch3Var2.c = (byte) 1;
        ch3Var2.d = (byte) 2;
        ch3Var2.e = false;
        ch3Var2.f = false;
        ch3Var2.g = (byte) 0;
        ch3Var2.h = currentTimeMillis - 3600;
        ch3Var2.i = false;
        ch3Var2.j = false;
        ch3Var2.k = -1;
        arrayList.add(ch3Var2);
        ch3 ch3Var3 = new ch3();
        ch3Var3.a = rf6.M0(2131743582, null);
        ch3Var3.b = rf6.M0(2131743574, null);
        ch3Var3.c = (byte) 2;
        ch3Var3.d = (byte) 3;
        ch3Var3.e = false;
        ch3Var3.f = true;
        ch3Var3.g = (byte) 0;
        ch3Var3.h = currentTimeMillis - 7200;
        ch3Var3.i = false;
        ch3Var3.j = true;
        ch3Var3.k = -1;
        arrayList.add(ch3Var3);
        ch3 ch3Var4 = new ch3();
        ch3Var4.a = rf6.M0(2131743581, null);
        ch3Var4.b = rf6.M0(2131743573, null);
        ch3Var4.c = (byte) 3;
        ch3Var4.d = (byte) 0;
        ch3Var4.e = false;
        ch3Var4.f = false;
        ch3Var4.g = (byte) 2;
        ch3Var4.h = currentTimeMillis - 10800;
        ch3Var4.i = false;
        ch3Var4.j = false;
        ch3Var4.k = -1;
        arrayList.add(ch3Var4);
        ch3 ch3Var5 = new ch3();
        ch3Var5.a = rf6.M0(2131743580, null);
        ch3Var5.b = rf6.M0(2131743572, null);
        ch3Var5.c = (byte) 4;
        ch3Var5.d = (byte) 0;
        ch3Var5.e = false;
        ch3Var5.f = false;
        ch3Var5.g = (byte) 1;
        ch3Var5.h = currentTimeMillis - 14400;
        ch3Var5.i = false;
        ch3Var5.j = false;
        ch3Var5.k = 2;
        arrayList.add(ch3Var5);
        ch3 ch3Var6 = new ch3();
        ch3Var6.a = rf6.M0(2131743579, null);
        ch3Var6.b = rf6.M0(2131743571, null);
        ch3Var6.c = (byte) 5;
        ch3Var6.d = (byte) 0;
        ch3Var6.e = false;
        ch3Var6.f = false;
        ch3Var6.g = (byte) 0;
        ch3Var6.h = currentTimeMillis - 18000;
        ch3Var6.i = false;
        ch3Var6.j = false;
        ch3Var6.k = -1;
        arrayList.add(ch3Var6);
        ch3 ch3Var7 = new ch3();
        ch3Var7.a = rf6.M0(2131743578, null);
        ch3Var7.b = rf6.M0(2131743570, null);
        ch3Var7.c = (byte) 6;
        ch3Var7.d = (byte) 0;
        ch3Var7.e = false;
        ch3Var7.f = false;
        ch3Var7.g = (byte) 0;
        ch3Var7.h = currentTimeMillis - 21600;
        ch3Var7.i = true;
        ch3Var7.j = false;
        ch3Var7.k = -1;
        arrayList.add(ch3Var7);
        ch3 ch3Var8 = new ch3();
        ch3Var8.a = rf6.M0(2131743577, null);
        ch3Var8.b = rf6.M0(2131743569, null);
        ch3Var8.c = (byte) 0;
        ch3Var8.d = (byte) 0;
        ch3Var8.e = false;
        ch3Var8.f = false;
        ch3Var8.g = (byte) 0;
        ch3Var8.h = currentTimeMillis - 25200;
        ch3Var8.i = true;
        ch3Var8.j = false;
        ch3Var8.k = -1;
        arrayList.add(ch3Var8);
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                if (rc9Var.f != 0) {
                    return false;
                }
                return true;
            case 1:
                return false;
            case 2:
                return true;
            case 3:
                if (rc9Var.f == 1) {
                    return false;
                }
                return true;
            case 4:
                if (rc9Var.f != 0) {
                    return false;
                }
                return true;
            case 5:
                return true;
            default:
                if (rc9Var.f != 0) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ih6.g() + 1;
            case 1:
                return ((m7b) obj).c.size();
            case 2:
                ArrayList arrayList = ((bib) this.d).x;
                if (arrayList == null) {
                    return 0;
                }
                return arrayList.size();
            case 3:
                return ((ArrayList) obj).size();
            case 4:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (twoStepVerificationActivity.x || twoStepVerificationActivity.H == null) {
                    return 0;
                }
                return twoStepVerificationActivity.Z;
            case 5:
                return ((trf) obj).h.size();
            default:
                return ((WallpapersListActivity) obj).a;
        }
    }

    @Override
    public final long c(int i) {
        switch (this.c) {
            case 2:
                ArrayList arrayList = ((bib) this.d).x;
                if (arrayList == null) {
                    return 0L;
                }
                return ((yv6) arrayList.get(i)).a.hashCode();
            case 5:
                return ((qrf) ((trf) this.e).h.get(i)).a;
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (i == 0) {
                    return 1;
                }
                return 0;
            case 1:
            case 2:
            default:
                return super.d(i);
            case 3:
                if (i == ((ArrayList) obj).size()) {
                    return 1;
                }
                return 0;
            case 4:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i == twoStepVerificationActivity.O || i == twoStepVerificationActivity.R || i == twoStepVerificationActivity.Y) {
                    return 1;
                }
                if (i == twoStepVerificationActivity.S) {
                    return 2;
                }
                if (i == twoStepVerificationActivity.U) {
                    return 3;
                }
                if (i != twoStepVerificationActivity.V) {
                    return 0;
                }
                return 4;
            case 5:
                return 0;
            case 6:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                i2 = wallpapersListActivity.uploadImageRow;
                if (i == i2 || i == wallpapersListActivity.h || i == wallpapersListActivity.b || i == wallpapersListActivity.e) {
                    return 0;
                }
                if (i == wallpapersListActivity.f || i == wallpapersListActivity.n) {
                    return 3;
                }
                return 2;
        }
    }

    @Override
    public final void t(defpackage.rc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qma.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        FrameLayout nmaVar;
        View fe6Var;
        View pteVar;
        View rreVar;
        byte b = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                sma smaVar = (sma) obj;
                if (i != 0) {
                    nmaVar = new yi8(context, (byte) 13);
                    nmaVar.setWillNotDraw(false);
                    TextView textView = new TextView(context);
                    smaVar.n1 = textView;
                    bwe.X(textView, ave.D5, smaVar.K0);
                    smaVar.n1.setTextSize(1, 14.0f);
                    smaVar.n1.setGravity(17);
                    smaVar.n1.setPadding(0, 0, 0, pm.M(8.0f));
                    nmaVar.addView(smaVar.n1, g2i.c(40.0f, -1));
                } else {
                    nmaVar = new nma(54, smaVar.K0, context, false);
                }
                return new rc9(nmaVar);
            case 1:
                rt rtVar = new rt((Activity) obj2, false);
                rtVar.setLayoutParams(new dc9(-1, pm.M(82.0f)));
                return new rc9(rtVar);
            case 2:
                return new rc9(new aib((bib) obj, ((bib) obj2).getContext()));
            case 3:
                Context context2 = (Context) obj2;
                if (i == 0) {
                    fe6Var = new hh3(context2, false);
                } else {
                    fe6Var = new fe6(context2);
                }
                fe6Var.setLayoutParams(new dc9(-1, -2));
                return new rc9(fe6Var);
            case 4:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                Context context3 = (Context) obj2;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                pteVar = new hse(context3);
                            } else {
                                pteVar = new iga(context3, (dd8) null);
                            }
                        } else {
                            pteVar = twoStepVerificationActivity.n;
                            pm.F2(pteVar);
                        }
                    } else {
                        pteVar = twoStepVerificationActivity.d;
                        pm.F2(pteVar);
                    }
                } else {
                    pteVar = new pte(context3);
                }
                rc9 rc9Var = new rc9(pteVar);
                if (i == 2 || i == 3) {
                    rc9Var.q(false);
                }
                return rc9Var;
            case 5:
                return new rc9(new rrf((trf) obj, (Context) obj2));
            default:
                Context context4 = (Context) obj2;
                if (i != 0) {
                    if (i != 3) {
                        rreVar = new p22(this, context4, (byte) 1);
                        rreVar.setTag(-33024);
                    } else {
                        rreVar = new hse(context4);
                    }
                } else {
                    rreVar = new rre(context4);
                }
                return new rc9(rreVar);
        }
    }

    public qma(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }
}
