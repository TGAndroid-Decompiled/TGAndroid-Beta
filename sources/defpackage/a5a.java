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
public final class a5a extends FrameLayout implements qv7 {
    public int E;
    public int F;
    public final Activity G;
    public final e H;
    public boolean I;
    public yk4 J;
    public final rk4 K;
    public String L;
    public String M;
    public u4a N;
    public final kf9 O;
    public boolean P;
    public boolean Q;
    public final zcb a;
    public final zc9 b;
    public final wy0 c;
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

    public a5a(int i, e eVar) {
        super(eVar.getParentActivity());
        wy0 wy0Var = new wy0(this, (byte) 8);
        this.c = wy0Var;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.K = new rk4(0, 0L);
        this.H = eVar;
        this.G = eVar.getParentActivity();
        this.d = i;
        zc9 zc9Var = new zc9((byte) 1, getContext(), this);
        this.b = zc9Var;
        new b16(new z20(this, (byte) 6)).h(zc9Var);
        addView(zc9Var);
        eVar.getParentActivity();
        zc9Var.setLayoutManager(new ys((byte) 15));
        zc9Var.setAdapter(wy0Var);
        zc9Var.setOnScrollListener(new cp7(this, (byte) 18));
        ve3 ve3Var = new ve3();
        ve3Var.C = false;
        ve3Var.m = false;
        zc9Var.setItemAnimator(ve3Var);
        zc9Var.setOnItemClickListener(new v4a(this, i, (byte) 0));
        zc9Var.setOnItemLongClickListener(new wn9(this, (byte) 21));
        this.O = new kf9(zc9Var, true);
        ro4 ro4Var = new ro4(getContext(), null);
        addView(ro4Var);
        ro4Var.setUseHeaderOffset(true);
        ro4Var.setViewType(3);
        ro4Var.setVisibility(8);
        zcb zcbVar = new zcb(getContext(), ro4Var, 1, null);
        this.a = zcbVar;
        addView(zcbVar);
        zc9Var.setEmptyView(zcbVar);
        xf4.H(i).z(arrayList);
    }

    public final void a() {
        zc9 zc9Var;
        db7 message;
        int i = this.d;
        if (!ilc.h(i).p() && (zc9Var = this.b) != null) {
            for (int i2 = 0; i2 < zc9Var.getChildCount(); i2++) {
                try {
                    View childAt = zc9Var.getChildAt(i2);
                    if ((childAt instanceof x4a) && (message = ((x4a) childAt).a.getMessage()) != null) {
                        if (xf4.H(i).l(message.T0())) {
                            c(false);
                        } else if (xf4.H(i).l(message.T0())) {
                            c(true);
                        } else {
                            continue;
                        }
                        return;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.Q = z;
        setPadding(0, i, 0, i2);
        zc9 zc9Var = this.b;
        if (z) {
            zc9Var.x1(0, i, 0, i2);
        } else {
            zc9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zc9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.Q = false;
    }

    public final void c(boolean z) {
        double d;
        int i;
        int i2;
        if (this.H != null && this.b.H) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= oj7.s1(this.d).n4.s2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!ilc.h(this.d).p() && !oj7.s1(this.d).N3()) {
                    int i3 = this.d;
                    if (z) {
                        d = oj7.s1(i3).n4.y3.i;
                    } else {
                        d = oj7.s1(i3).n4.z3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new hic(bm.o()), 0, spannableString.length(), 33);
                    if (!this.H.hasStoryViewer()) {
                        m41 b0 = m41.b0(this.H);
                        if (z) {
                            i = 2131743360;
                        } else {
                            i = 2131751307;
                        }
                        String M0 = ki6.M0(i, null);
                        if (z) {
                            i2 = 2131743359;
                        } else {
                            i2 = 2131751306;
                        }
                        e41 I = b0.I(2131624208, M0, bm.J2(bm.Q2(ki6.M0(i2, null), -1, 2, new kc8((byte) 10, this, z), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        wy0 wy0Var = this.c;
        wy0Var.m(0, ((a5a) wy0Var.d).r);
        if (!TextUtils.isEmpty(this.L)) {
            int i = this.d;
            if (!lt3.q(i).H.isEmpty() || !lt3.q(i).I.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                xf4.H(this.d).z(arrayList);
                xf4.H(this.d).R(arrayList2);
                String lowerCase = this.L.toLowerCase();
                boolean equals = lowerCase.equals(this.M);
                this.M = lowerCase;
                Utilities.g.a(this.N);
                tr3 tr3Var = Utilities.g;
                u4a u4aVar = new u4a(this, arrayList, lowerCase, arrayList2);
                this.N = u4aVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                tr3Var.c(u4aVar, j);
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
            this.O.b(0);
        }
        if (this.P) {
            this.h.clear();
            this.n.clear();
        }
        xf4.H(this.d).z(this.h);
        xf4.H(this.d).R(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((db7) this.e.get(i2)).O5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((db7) this.f.get(i3)).O5(null, true);
        }
        this.M = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(ki6.M0(2131745448, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.g5) {
            if (getVisibility() == 0) {
                lt3.q(this.d).J.clear();
            }
            d(true);
        } else if (i == uv7.w3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        hh9 V;
        wy0 wy0Var = this.c;
        if (z) {
            int i = this.s;
            int i2 = this.w;
            int i3 = this.x;
            int i4 = this.y;
            int i5 = this.E;
            int i6 = this.F;
            int i7 = this.r;
            ArrayList arrayList3 = new ArrayList(this.e);
            ArrayList arrayList4 = new ArrayList(this.f);
            f(arrayList, arrayList2);
            t68.a(new w4a(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(wy0Var);
            int i8 = 0;
            while (true) {
                zc9 zc9Var = this.b;
                if (i8 < zc9Var.getChildCount()) {
                    View childAt = zc9Var.getChildAt(i8);
                    int T = RecyclerView.T(childAt);
                    if (T >= 0 && (V = zc9Var.V(childAt)) != null && !V.r()) {
                        if (childAt instanceof yb5) {
                            wy0Var.t(V, T);
                        } else if (childAt instanceof x4a) {
                            loa loaVar = ((x4a) childAt).a;
                            loaVar.f(true);
                            int f1 = loaVar.getMessage().f1();
                            long B0 = db7.B0(loaVar.getMessage().k);
                            rk4 rk4Var = this.K;
                            rk4Var.a = B0;
                            rk4Var.b = f1;
                            loaVar.b(this.J.b(rk4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            wy0Var.f();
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
            db7 db7Var = (db7) obj;
            if (!db7Var.i4() && !db7.T4(db7Var.k)) {
                arrayList3.add(db7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            db7 db7Var2 = (db7) obj2;
            if (!db7Var2.i4() && !db7.T4(db7Var2.k)) {
                arrayList4.add(db7Var2);
            }
        }
        this.r = 0;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.I = false;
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
                } else if (xf4.H(this.d).U(((db7) arrayList3.get(i)).T0())) {
                    this.I = true;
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
            this.E = i7;
            int size4 = arrayList4.size() + i7;
            this.r = size4;
            this.F = size4;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.d).b(this, uv7.g5);
        uv7.f(this.d).b(this, uv7.w3);
        if (getVisibility() == 0) {
            lt3.q(this.d).J.clear();
        }
        if (!this.P) {
            this.P = true;
            Utilities.g.b(new du9(this, (byte) 13));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        uv7.f(i).n(this, uv7.g5);
        uv7.f(i).n(this, uv7.w3);
    }

    @Override
    public final void requestLayout() {
        if (this.Q) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(yk4 yk4Var) {
        this.J = yk4Var;
    }
}
