package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class ti2 extends d01 implements a38 {
    public static final int e2 = 0;
    public final View A1;
    public final ip B1;
    public final ip C1;
    public final TextView D1;
    public si2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public pud J1;
    public float K1;
    public ValueAnimator L1;
    public os5 M1;
    public boolean N1;
    public b64 O1;
    public e P1;
    public t42 Q1;
    public pga R1;
    public ip S1;
    public boolean T1;
    public hr2 U1;
    public boolean V1;
    public boolean W1;
    public opc X1;
    public float Y1;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public final ImageView k1;
    public final yf0 l1;
    public final TextView m1;
    public final TextView n1;
    public TLRPC.WallPaper o1;
    public final ri2 p1;
    public final px1 q1;
    public final b64 r1;
    public final boolean s1;
    public final rx1 t1;
    public final oo9 u1;
    public final xh6 v1;
    public final it4 w1;
    public final qj9 x1;
    public final bl1 y1;
    public final ni2 z1;

    public ti2(rx1 rx1Var, px1 px1Var) {
        super(1, (krd) px1Var, (Context) rx1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = rx1Var;
        this.q1 = px1Var;
        this.r1 = px1Var.f;
        this.o1 = px1Var.g;
        this.s1 = ord.I.o();
        ri2 ri2Var = new ri2(this.a, rx1Var.a(), px1Var, 0);
        this.p1 = ri2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = ord.c5;
            this.I0 = ord.u0(i, this.K0);
            an.t3(this, ord.u0(i, this.K0), false, null);
            if (an.B(this.I0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            an.n3(this, z);
        } else {
            G(ord.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(qo6.M0(2131745207, null));
        kl4.w(textView, ord.d5, this.K0, 1, 20.0f);
        textView.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = an.M(10.0f);
        imageView.setPadding(M, M, M, M);
        yf0 yf0Var = new yf0(false);
        this.l1 = yf0Var;
        imageView.setImageDrawable(yf0Var);
        imageView.setOnClickListener(new di2(this, (byte) 1));
        frameLayout.addView(imageView, tzg.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, tzg.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = ord.xi;
        int u0 = ord.u0(i2, this.K0);
        int M2 = an.M(28.0f);
        qj9 qj9Var = new qj9(2131624252, M2, M2, false, null);
        this.x1 = qj9Var;
        this.F1 = !ord.I.o();
        K0(ord.I.o(), false);
        qj9Var.F(true);
        qj9Var.h = true;
        this.c2 = u0;
        qj9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        bl1 bl1Var = new bl1((byte) 1, getContext(), this);
        this.y1 = bl1Var;
        bl1Var.setAnimation(qj9Var);
        bl1Var.setScaleType(ImageView.ScaleType.CENTER);
        bl1Var.setOnClickListener(new di2(this, (byte) 2));
        frameLayout.addView(bl1Var, tzg.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new yh6(getContext());
        oo9 oo9Var = new oo9(getContext(), null);
        this.u1 = oo9Var;
        oo9Var.setAdapter(ri2Var);
        oo9Var.setDrawSelection(false);
        oo9Var.setClipChildren(false);
        oo9Var.setClipToPadding(false);
        oo9Var.setHasFixedSize(true);
        oo9Var.setItemAnimator(null);
        oo9Var.setNestedScrollingEnabled(false);
        getContext();
        xh6 xh6Var = new xh6(0, false);
        this.v1 = xh6Var;
        oo9Var.setLayoutManager(xh6Var);
        oo9Var.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        oo9Var.setOnItemClickListener(new t(this, (byte) 13));
        oo9Var.setOnScrollListener(new x(this, (byte) 28));
        it4 it4Var = new it4(getContext(), this.K0);
        this.w1 = it4Var;
        it4Var.setViewType(14);
        it4Var.setVisibility(0);
        frameLayout.addView(it4Var, tzg.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(oo9Var, tzg.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = an.M(24.0f);
        int u02 = ord.u0(i2, this.K0);
        int i3 = ord.zi;
        int u03 = ord.u0(i3, this.K0);
        Drawable h0 = ord.h0(M3, M3, M3, M3, u02, u03, u03);
        msd M4 = qsd.M(i2);
        msd M5 = qsd.M(i3);
        krd krdVar = this.K0;
        view.setBackground(h0);
        qsd.j(view, h0, M4, M5, krdVar);
        view.setOnClickListener(new di2(this, (byte) 3));
        frameLayout.addView(view, tzg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(qo6.M0(2131752061, null));
        } else {
            textView2.setText(qo6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, tzg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ip ipVar = new ip(getContext(), true, true, true);
        this.B1 = ipVar;
        ipVar.getDrawable().q(true);
        ipVar.n = false;
        ipVar.setGravity(17);
        int i4 = ord.Bi;
        qsd.U(ipVar, i4, this.K0);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTypeface(an.o());
        frameLayout.addView(ipVar, tzg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ip ipVar2 = new ip(getContext(), true, true, true);
        this.C1 = ipVar2;
        ipVar2.getDrawable().q(true);
        ipVar2.n = false;
        ipVar2.setGravity(17);
        qsd.U(ipVar2, i4, this.K0);
        ipVar2.setTextSize(an.M(12.0f));
        ipVar2.setAlpha(0.0f);
        ipVar2.setTranslationY(an.M(11.0f));
        frameLayout.addView(ipVar2, tzg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(qo6.M0(2131745646, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new pe1(this, rx1Var, (byte) 20));
            frameLayout.addView(textView3, tzg.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (rx1Var.j() != null) {
                str = zfe.k(rx1Var.j(), true);
            } else {
                TLRPC.Chat chat = rx1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(qo6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, tzg.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(pud pudVar) {
        if (pudVar == null) {
            return;
        }
        float width = pudVar.getWidth() / 2.0f;
        float max = Math.max(width, pudVar.getWidth() - width);
        float max2 = Math.max(0.0f, pudVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pudVar, pud.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(tz3.e);
        ofFloat.addListener(new qi2(pudVar, (byte) 0));
        ofFloat.start();
    }

    public static nrd z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (ord.Q0(string) != null && !ord.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (ord.Q0(string2) != null && ord.Q0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return ord.Q0(str2);
        }
        return ord.Q0(str);
    }

    public final void A0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti2.A0(boolean):void");
    }

    public final defpackage.pud B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti2.B0():pud");
    }

    public final void C0() {
        if (F0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = qo6.M0(2131752119, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131752120, null);
            alertDialog$Builder.j(qo6.M0(2131752122, null), new ve(this) {
                public final ti2 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i) {
                    byte b = r2;
                    ti2 ti2Var = this.b;
                    switch (b) {
                        case 0:
                            ti2Var.A0(false);
                            return;
                        default:
                            ti2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(qo6.M0(2131752121, null), new ve(this) {
                public final ti2 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i) {
                    byte b = r2;
                    ti2 ti2Var = this.b;
                    switch (b) {
                        case 0:
                            ti2Var.A0(false);
                            return;
                        default:
                            ti2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
            return;
        }
        dismiss();
    }

    public final void D0() {
        try {
            int u0 = ord.u0(ord.xi, this.K0);
            qj9 qj9Var = this.x1;
            if (qj9Var != null && u0 != this.c2) {
                this.c2 = u0;
                qj9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            yf0 yf0Var = this.l1;
            if (yf0Var != null) {
                int i = ord.d5;
                yf0Var.a(ord.u0(i, this.K0));
                yf0Var.b(ord.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = ord.u0(ord.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                p0(u02);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void E0() {
        TLRPC.WallPaper wallPaper;
        if (!this.L && !this.G1) {
            ord.b = false;
            if (F0()) {
                wallPaper = null;
            } else {
                wallPaper = this.q1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            b64 b64Var = this.E1.a;
            boolean z = b64Var.a;
            boolean z2 = this.F1;
            px1 px1Var = this.q1;
            if (z) {
                px1Var.s(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                px1Var.s(b64Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            t42 t42Var = this.Q1;
            if (t42Var != null) {
                r52 r52Var = t42Var.A1;
                if (r52Var != null) {
                    boolean z3 = this.F1;
                    c11 c11Var = r52Var.P;
                    ((ArrayList) c11Var.e).clear();
                    WallpapersListActivity.I0((ArrayList) c11Var.e, z3);
                    c11Var.f();
                }
                this.Q1.M();
            }
            ri2 ri2Var = this.p1;
            if (ri2Var != null && ri2Var.d != null) {
                for (int i = 0; i < ri2Var.d.size(); i++) {
                    ((si2) ri2Var.d.get(i)).c = this.F1 ? 1 : 0;
                }
                ri2Var.f();
            }
        }
    }

    public final boolean F0() {
        vsd vsdVar;
        if (this.E1 == null) {
            return false;
        }
        b64 b64Var = this.O1;
        vsd vsdVar2 = null;
        if (b64Var != null) {
            vsdVar = b64Var.c;
        } else {
            vsdVar = null;
        }
        if (vsdVar == null) {
            vsdVar = vsd.d("❌");
        }
        b64 b64Var2 = this.E1.a;
        if (b64Var2 != null) {
            vsdVar2 = b64Var2.c;
        }
        if (vsdVar2 == null) {
            vsdVar2 = vsd.d("❌");
        }
        return !vsd.a(vsdVar, vsdVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (!this.T1) {
            fj2 e = fj2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.T1 = true;
            if (e.f.c) {
                e.o(new oi2(this, e), false);
                return;
            }
            pi2 pi2Var = new pi2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            ej2 ej2Var = e.f;
            if (currentTimeMillis - ej2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) ej2Var.d) != null && ej2Var.c && !z) {
                return;
            }
            ?? tLMethod = new TLMethod();
            ej2 ej2Var2 = e.f;
            tLMethod.offset = (String) ej2Var2.e;
            tLMethod.hash = ej2Var2.a;
            tLMethod.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            jv3 jv3Var = fj2.s;
            Objects.requireNonNull(jv3Var);
            connectionsManager.sendRequestTyped(tLMethod, new ui2(jv3Var, (byte) 0), new vi2(e, pi2Var, (byte) 0));
        }
    }

    public final void H0(ArrayList arrayList) {
        vsd vsdVar;
        if (arrayList.isEmpty()) {
            return;
        }
        si2 si2Var = new si2((b64) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            b64 b64Var = this.q1.f;
            this.O1 = b64Var;
            if (b64Var != null) {
                b64Var.l();
            }
        }
        arrayList2.add(0, si2Var);
        if (!this.N1) {
            this.E1 = si2Var;
        }
        b64 b64Var2 = this.O1;
        if (b64Var2 != null) {
            vsdVar = b64Var2.c;
        } else {
            vsdVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            b64 b64Var3 = (b64) arrayList.get(i);
            si2 si2Var2 = new si2(b64Var3);
            b64Var3.n(this.a);
            si2Var2.c = this.F1 ? 1 : 0;
            if (vsd.a(b64Var3.c, vsdVar)) {
                arrayList2.add(1, si2Var2);
                z = true;
            } else {
                arrayList2.add(si2Var2);
            }
            i++;
            z = z;
        }
        b64 b64Var4 = this.O1;
        if (b64Var4 != null && !z) {
            si2 si2Var3 = new si2(b64Var4);
            b64Var4.n(this.a);
            si2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, si2Var3);
        }
        ri2 ri2Var = this.p1;
        ri2Var.d = arrayList2;
        ri2Var.f();
        this.y1.setVisibility(0);
        if (!this.N1) {
            J0(false);
            this.u1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.N1 = true;
        Q0(true);
    }

    public final void I0() {
        TLRPC.WallPaper wallPaper;
        if (!this.L && !this.G1) {
            this.H1 = false;
            this.t1.getClass();
            if (F0()) {
                wallPaper = null;
            } else {
                wallPaper = this.o1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            b64 b64Var = this.E1.a;
            boolean z = b64Var.a;
            boolean z2 = this.F1;
            px1 px1Var = this.q1;
            if (z) {
                px1Var.s(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                px1Var.s(b64Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void J0(boolean z) {
        ri2 ri2Var = this.p1;
        ArrayList arrayList = ri2Var.d;
        b64 b64Var = this.O1;
        xh6 xh6Var = this.v1;
        oo9 oo9Var = this.u1;
        if (b64Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (vsd.a(((si2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (si2) arrayList.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                this.I1 = i;
                ri2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, ri2Var.d.size() - 1);
                if (z) {
                    oo9Var.E0(min);
                } else {
                    xh6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (si2) arrayList.get(0);
            ri2Var.E(0);
            if (z) {
                oo9Var.E0(0);
            } else {
                xh6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        int i;
        if (this.F1 != z) {
            this.F1 = z;
            an.r3(this.c, !z);
            bl1 bl1Var = this.y1;
            qj9 qj9Var = this.x1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = qj9Var.e[0];
                }
                qj9Var.L(i2);
                if (bl1Var != null) {
                    bl1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = qj9Var.e[0] - 1;
            } else {
                i = 0;
            }
            qj9Var.J(i, false, true);
            qj9Var.L(i);
            if (bl1Var != null) {
                bl1Var.invalidate();
            }
        }
    }

    public final void L0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti2.L0(boolean):void");
    }

    public final void M0(jud judVar) {
        ?? obj = new Object();
        obj.a = true;
        rx1 rx1Var = this.t1;
        judVar.a.a = rx1Var.getResourceProvider();
        judVar.u1 = new mi2(this);
        obj.c = new wd((byte) 24);
        obj.d = new bi2(this, (byte) 5);
        obj.b = new bi2(this, (byte) 6);
        obj.e = true;
        this.P1 = judVar;
        rx1Var.showAsSheet(judVar, obj);
    }

    @Override
    public final ArrayList N() {
        fi2 fi2Var = new fi2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.B7) {
            e eVar = this.P1;
            if (eVar instanceof jud) {
                arrayList.addAll(((jud) eVar).c1());
                return arrayList;
            }
        }
        t42 t42Var = this.Q1;
        if (t42Var != null) {
            arrayList.addAll(t42Var.h());
        }
        int i = 0;
        arrayList.add(new ssd((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, fi2Var, ord.b5));
        int i2 = ord.xi;
        View view = this.A1;
        arrayList.add(new ssd(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ssd) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(nrd nrdVar) {
        if (nrdVar != null && nrdVar != ord.I) {
            this.a2 = true;
            try {
                e38.e().k(e38.C4, nrdVar, Boolean.FALSE, null, -1);
            } finally {
                this.a2 = false;
            }
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            qsd.X(textView, ord.j5, this.K0);
            int M = an.M(24.0f);
            int i = ord.xi;
            int p = gr2.p(ord.u0(i, this.K0), 76);
            e4a h0 = ord.h0(M, M, M, M, 0, p, p);
            msd g = qsd.g(i, 76);
            krd krdVar = this.K0;
            textView.setBackground(h0);
            qsd.j(textView, h0, null, g, krdVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = ord.j7;
            qsd.X(textView2, i2, this.K0);
            int M2 = an.M(24.0f);
            int p2 = gr2.p(ord.u0(i2, this.K0), 76);
            e4a h02 = ord.h0(M2, M2, M2, M2, 0, p2, p2);
            msd g2 = qsd.g(i2, 76);
            krd krdVar2 = this.K0;
            textView2.setBackground(h02);
            qsd.j(textView2, h02, null, g2, krdVar2);
        }
        int i3 = ord.d5;
        e4a d0 = ord.d0(gr2.p(ord.u0(i3, this.K0), 30), 1, -1);
        msd g3 = qsd.g(i3, 30);
        krd krdVar3 = this.K0;
        ImageView imageView = this.k1;
        qsd.R(imageView, d0, null, g3, krdVar3);
        int u0 = ord.u0(i3, this.K0);
        yf0 yf0Var = this.l1;
        yf0Var.a(u0);
        yf0Var.b(ord.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = ord.xi;
        qsd.R(this.y1, ord.d0(gr2.p(ord.u0(i4, this.K0), 30), 1, -1), null, qsd.g(i4, 30), this.K0);
        int i5 = ord.g5;
        krd krdVar4 = this.K0;
        TextView textView3 = this.D1;
        qsd.X(textView3, i5, krdVar4);
        int M3 = an.M(24.0f);
        int p3 = gr2.p(ord.u0(i4, this.K0), 76);
        qsd.R(textView3, ord.h0(M3, M3, M3, M3, 0, p3, p3), null, qsd.g(i4, 76), this.K0);
    }

    public final void Q0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti2.Q0(boolean):void");
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        if (motionEvent != null && F0()) {
            int x = (int) motionEvent.getX();
            if (((int) motionEvent.getY()) < this.b.getTop() || x < this.b.getLeft() || x > this.b.getRight()) {
                this.t1.getFragmentView().dispatchTouchEvent(motionEvent);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void a0(float f) {
        os5 os5Var = this.M1;
        if (os5Var != null) {
            os5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            e38.f(this.a).d(new bi2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        pud pudVar;
        nrd z0;
        y5b y5bVar;
        boolean z;
        e38.e().n(this, e38.r4);
        super.dismiss();
        rx1 rx1Var = this.t1;
        rx1Var.getClass();
        boolean z2 = this.G1;
        boolean z3 = this.s1;
        if (!z2 && this.F1 != z3) {
            pudVar = B0();
        } else {
            pudVar = null;
        }
        if (!this.G1) {
            px1 px1Var = this.q1;
            TLRPC.WallPaper wallPaper = px1Var.g;
            if (wallPaper == null) {
                wallPaper = this.o1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (pudVar == null) {
                z = true;
            } else {
                z = false;
            }
            px1Var.s(this.r1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.F1 != z3) {
            if (ord.I.o() == z3) {
                z0 = ord.I;
            } else {
                z0 = z0(z3);
            }
            if (this.b2) {
                O0(z0);
            } else {
                ord.q(z0, false, z3);
            }
            if ((rx1Var.getFragmentView() instanceof b6b) && (y5bVar = ((b6b) rx1Var.getFragmentView()).P) != null) {
                y5bVar.invalidate();
            }
        }
        this.b2 = false;
        N0(pudVar);
    }

    @Override
    public final void m0() {
        int u0;
        super.m0();
        D0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.H0 == -1 && this.I0 != (u0 = ord.u0(ord.c5, this.K0))) {
                this.I0 = u0;
                boolean z = false;
                an.t3(this, u0, false, null);
                if (an.B(u0) > 0.721d) {
                    z = true;
                }
                an.n3(this, z);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        C0();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        fj2 e = fj2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e38.e().b(this, e38.r4);
        this.G1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            H0(e.d(7));
        } else {
            G0();
        }
        if (this.t1.j() != null && pxa.a1 > 0 && !this.t1.j().self) {
            pxa.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", pxa.a1).apply();
            os5 os5Var = new os5(9, this.t1.getResourceProvider(), getContext(), false);
            this.M1 = os5Var;
            os5Var.setVisibility(4);
            this.M1.setShowingDuration(5000L);
            this.M1.setBottomOffset(-an.M(8.0f));
            boolean z = this.F1;
            os5 os5Var2 = this.M1;
            if (z) {
                os5Var2.setText(an.X2(qo6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
            } else {
                os5Var2.setText(an.X2(qo6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
            }
            an.i3(new bi2(this, (byte) 7), 1500L);
            this.c.addView(this.M1, tzg.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.c5));
    }
}
