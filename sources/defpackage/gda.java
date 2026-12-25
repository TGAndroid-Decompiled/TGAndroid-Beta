package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
public final class gda extends FrameLayout implements r28 {
    public int H;
    public int I;
    public final Activity J;
    public final e K;
    public boolean L;
    public up4 M;
    public final mp4 N;
    public String O;
    public String P;
    public yca Q;
    public final zm9 R;
    public boolean S;
    public boolean T;
    public final plb a;
    public final bda b;
    public final i01 c;
    public final int d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public gda(int i, e eVar) {
        super(eVar.getParentActivity());
        i01 i01Var = new i01(this, (byte) 8);
        this.c = i01Var;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.N = new mp4(0, 0L);
        this.K = eVar;
        this.J = eVar.getParentActivity();
        this.d = i;
        bda bdaVar = new bda((byte) 0, getContext(), this);
        this.b = bdaVar;
        new j76(new k40(this, (byte) 6)).h(bdaVar);
        addView(bdaVar);
        eVar.getParentActivity();
        bdaVar.setLayoutManager(new au((byte) 15));
        bdaVar.setAdapter(i01Var);
        bdaVar.setOnScrollListener(new wj7(this, (byte) 19));
        rh3 rh3Var = new rh3();
        rh3Var.C = false;
        rh3Var.m = false;
        bdaVar.setItemAnimator(rh3Var);
        bdaVar.setOnItemClickListener(new ada(this, i, (byte) 0));
        bdaVar.setOnItemLongClickListener(new zj9(this, (byte) 25));
        this.R = new zm9(bdaVar, true);
        nt4 nt4Var = new nt4(getContext(), null);
        addView(nt4Var);
        nt4Var.setUseHeaderOffset(true);
        nt4Var.setViewType(3);
        nt4Var.setVisibility(8);
        plb plbVar = new plb(getContext(), nt4Var, 1, null);
        this.a = plbVar;
        addView(plbVar);
        bdaVar.setEmptyView(plbVar);
        mk4.I(i).A(arrayList);
    }

    public final void a() {
        bda bdaVar;
        qh7 message;
        boolean z;
        boolean z2;
        int i = this.d;
        if (!yuc.h(i).p() && (bdaVar = this.b) != null) {
            for (int i2 = 0; i2 < bdaVar.getChildCount(); i2++) {
                try {
                    View childAt = bdaVar.getChildAt(i2);
                    if ((childAt instanceof dda) && (message = ((dda) childAt).a.getMessage()) != null) {
                        int l = mk4.I(i).l(message.W0());
                        if (l != 0) {
                            if (l == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c(false, z2);
                        } else {
                            int n = mk4.I(i).n(message.W0());
                            if (n != 0) {
                                if (n == 2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c(true, z);
                            } else {
                                continue;
                            }
                        }
                        return;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.T = z;
        setPadding(0, i, 0, i2);
        bda bdaVar = this.b;
        if (z) {
            bdaVar.y1(0, i, 0, i2);
        } else {
            bdaVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bdaVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.T = false;
    }

    public final void c(boolean z, boolean z2) {
        double d;
        int i;
        int i2;
        if (this.K != null && this.b.K) {
            long currentTimeMillis = System.currentTimeMillis();
            if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= cq7.w1(this.d).r4.y2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!yuc.h(this.d).p() && !cq7.w1(this.d).S3()) {
                    int i3 = this.d;
                    if (z) {
                        d = cq7.w1(i3).r4.E3.i;
                    } else {
                        d = cq7.w1(i3).r4.F3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new vrc(cn.o()), 0, spannableString.length(), 33);
                    if (!this.K.hasStoryViewer()) {
                        b61 b0 = b61.b0(this.K);
                        if (z) {
                            i = 2131743251;
                        } else {
                            i = 2131751271;
                        }
                        String M0 = uo6.M0(i, null);
                        if (z) {
                            i2 = 2131743250;
                        } else {
                            i2 = 2131751270;
                        }
                        u51 I = b0.I(2131624222, M0, cn.K2(cn.R2(uo6.M0(i2, null), -1, 2, new zca(this, (byte) 1), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        i01 i01Var = this.c;
        i01Var.m(0, ((gda) i01Var.d).r);
        if (!TextUtils.isEmpty(this.O)) {
            int i = this.d;
            if (!gx3.q(i).K.isEmpty() || !gx3.q(i).L.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                mk4.I(this.d).A(arrayList);
                mk4.I(this.d).S(arrayList2);
                String lowerCase = this.O.toLowerCase();
                boolean equals = lowerCase.equals(this.P);
                this.P = lowerCase;
                Utilities.g.a(this.Q);
                nv3 nv3Var = Utilities.g;
                yca ycaVar = new yca(this, arrayList, lowerCase, arrayList2);
                this.Q = ycaVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                nv3Var.c(ycaVar, j);
                this.n.clear();
                this.h.clear();
                if (!equals) {
                    this.a.e(true, true);
                    e(this.h, this.n, z);
                    return;
                }
                return;
            }
        }
        if (this.r == 0) {
            this.R.b(0);
        }
        if (this.S) {
            this.h.clear();
            this.n.clear();
        }
        mk4.I(this.d).A(this.h);
        mk4.I(this.d).S(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((qh7) this.e.get(i2)).Y5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((qh7) this.f.get(i3)).Y5(null, true);
        }
        this.P = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(uo6.M0(2131745370, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.k5) {
            if (getVisibility() == 0) {
                gx3.q(this.d).M.clear();
            }
            d(true);
        } else if (i == v28.z3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        vo9 W;
        i01 i01Var = this.c;
        if (z) {
            int i = this.s;
            int i2 = this.w;
            int i3 = this.x;
            int i4 = this.y;
            int i5 = this.H;
            int i6 = this.I;
            int i7 = this.r;
            ArrayList arrayList3 = new ArrayList(this.e);
            ArrayList arrayList4 = new ArrayList(this.f);
            f(arrayList, arrayList2);
            wd8.a(new cda(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(i01Var);
            int i8 = 0;
            while (true) {
                bda bdaVar = this.b;
                if (i8 < bdaVar.getChildCount()) {
                    View childAt = bdaVar.getChildAt(i8);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0 && (W = bdaVar.W(childAt)) != null && !W.r()) {
                        if (childAt instanceof rh5) {
                            i01Var.t(W, U);
                        } else if (childAt instanceof dda) {
                            zwa zwaVar = ((dda) childAt).a;
                            zwaVar.f(true);
                            int i1 = zwaVar.getMessage().i1();
                            long E0 = qh7.E0(zwaVar.getMessage().k);
                            mp4 mp4Var = this.N;
                            mp4Var.a = E0;
                            mp4Var.b = i1;
                            zwaVar.b(this.M.b(mp4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            i01Var.f();
        }
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qh7 qh7Var = (qh7) obj;
            if (!qh7Var.s4() && !qh7.d5(qh7Var.k)) {
                arrayList3.add(qh7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            qh7 qh7Var2 = (qh7) obj2;
            if (!qh7Var2.s4() && !qh7.d5(qh7Var2.k)) {
                arrayList4.add(qh7Var2);
            }
        }
        this.r = 0;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.L = false;
        if (!arrayList3.isEmpty()) {
            int i4 = this.r;
            int i5 = i4 + 1;
            this.r = i5;
            this.s = i4;
            this.w = i5;
            int size3 = arrayList3.size() + i5;
            this.r = size3;
            this.x = size3;
            while (true) {
                if (i >= arrayList3.size()) {
                    break;
                } else if (mk4.I(this.d).V(((qh7) arrayList3.get(i)).W0())) {
                    this.L = true;
                    break;
                } else {
                    i++;
                }
            }
        }
        if (!arrayList4.isEmpty()) {
            int i6 = this.r;
            int i7 = i6 + 1;
            this.r = i7;
            this.y = i6;
            this.H = i7;
            int size4 = arrayList4.size() + i7;
            this.r = size4;
            this.I = size4;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.d).b(this, v28.k5);
        v28.f(this.d).b(this, v28.z3);
        if (getVisibility() == 0) {
            gx3.q(this.d).M.clear();
        }
        if (!this.S) {
            this.S = true;
            Utilities.g.b(new zca(this, (byte) 0));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        v28.f(i).n(this, v28.k5);
        v28.f(i).n(this, v28.z3);
    }

    @Override
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(up4 up4Var) {
        this.M = up4Var;
    }
}
