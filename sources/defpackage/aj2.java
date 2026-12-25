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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getUniqueGiftChatThemes;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class aj2 extends h01 implements r28 {
    public static final int e2 = 0;
    public final View A1;
    public final kp B1;
    public final kp C1;
    public final TextView D1;
    public zi2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public eac J1;
    public float K1;
    public ValueAnimator L1;
    public ts5 M1;
    public boolean N1;
    public f64 O1;
    public e P1;
    public y42 Q1;
    public xfa R1;
    public kp S1;
    public boolean T1;
    public nr2 U1;
    public boolean V1;
    public boolean W1;
    public TL_stories.TL_premium_boostsStatus X1;
    public float Y1;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public final ImageView k1;
    public final ag0 l1;
    public final TextView m1;
    public final TextView n1;
    public TLRPC.WallPaper o1;
    public final yi2 p1;
    public final ux1 q1;
    public final f64 r1;
    public final boolean s1;
    public final wx1 t1;
    public final un9 u1;
    public final bi6 v1;
    public final nt4 w1;
    public final vi9 x1;
    public final fl1 y1;
    public final ui2 z1;

    public aj2(wx1 wx1Var, ux1 ux1Var) {
        super(1, (z6c) ux1Var, (Context) wx1Var.getParentActivity(), true);
        String str;
        boolean z;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = wx1Var;
        this.q1 = ux1Var;
        this.r1 = ux1Var.f;
        this.o1 = ux1Var.g;
        this.s1 = d7c.I.o();
        yi2 yi2Var = new yi2(this.a, wx1Var.a(), ux1Var, 0);
        this.p1 = yi2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = d7c.c5;
            this.I0 = d7c.u0(i, this.K0);
            cn.s3(this, d7c.u0(i, this.K0), false, null);
            if (cn.B(this.I0) > 0.721d) {
                z = true;
            } else {
                z = false;
            }
            cn.m3(this, z);
        } else {
            H(d7c.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(uo6.M0(2131745207, null));
        pl4.w(textView, d7c.d5, this.K0, 1, 20.0f);
        textView.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = cn.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ag0 ag0Var = new ag0(false);
        this.l1 = ag0Var;
        imageView.setImageDrawable(ag0Var);
        imageView.setOnClickListener(new ki2(this, (byte) 1));
        frameLayout.addView(imageView, eff.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, eff.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = d7c.xi;
        int u0 = d7c.u0(i2, this.K0);
        int M2 = cn.M(28.0f);
        vi9 vi9Var = new vi9(2131624252, M2, M2, false, null);
        this.x1 = vi9Var;
        this.F1 = !d7c.I.o();
        K0(d7c.I.o(), false);
        vi9Var.F(true);
        vi9Var.h = true;
        this.c2 = u0;
        vi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        fl1 fl1Var = new fl1((byte) 1, getContext(), this);
        this.y1 = fl1Var;
        fl1Var.setAnimation(vi9Var);
        fl1Var.setScaleType(ImageView.ScaleType.CENTER);
        fl1Var.setOnClickListener(new ki2(this, (byte) 2));
        frameLayout.addView(fl1Var, eff.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new ci6(getContext());
        un9 un9Var = new un9(getContext(), null);
        this.u1 = un9Var;
        un9Var.setAdapter(yi2Var);
        un9Var.setDrawSelection(false);
        un9Var.setClipChildren(false);
        un9Var.setClipToPadding(false);
        un9Var.setHasFixedSize(true);
        un9Var.setItemAnimator(null);
        un9Var.setNestedScrollingEnabled(false);
        getContext();
        bi6 bi6Var = new bi6(0, false);
        this.v1 = bi6Var;
        un9Var.setLayoutManager(bi6Var);
        un9Var.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        un9Var.setOnItemClickListener(new t(this, (byte) 13));
        un9Var.setOnScrollListener(new x(this, (byte) 28));
        nt4 nt4Var = new nt4(getContext(), this.K0);
        this.w1 = nt4Var;
        nt4Var.setViewType(14);
        nt4Var.setVisibility(0);
        frameLayout.addView(nt4Var, eff.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(un9Var, eff.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = cn.M(24.0f);
        int u02 = d7c.u0(i2, this.K0);
        int i3 = d7c.zi;
        int u03 = d7c.u0(i3, this.K0);
        Drawable h0 = d7c.h0(M3, M3, M3, M3, u02, u03, u03);
        b8c M4 = f8c.M(i2);
        b8c M5 = f8c.M(i3);
        z6c z6cVar = this.K0;
        view.setBackground(h0);
        f8c.j(view, h0, M4, M5, z6cVar);
        view.setOnClickListener(new ki2(this, (byte) 3));
        frameLayout.addView(view, eff.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(uo6.M0(2131752061, null));
        } else {
            textView2.setText(uo6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, eff.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        kp kpVar = new kp(getContext(), true, true, true);
        this.B1 = kpVar;
        kpVar.getDrawable().q(true);
        kpVar.n = false;
        kpVar.setGravity(17);
        int i4 = d7c.Bi;
        f8c.U(kpVar, i4, this.K0);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTypeface(cn.o());
        frameLayout.addView(kpVar, eff.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        kp kpVar2 = new kp(getContext(), true, true, true);
        this.C1 = kpVar2;
        kpVar2.getDrawable().q(true);
        kpVar2.n = false;
        kpVar2.setGravity(17);
        f8c.U(kpVar2, i4, this.K0);
        kpVar2.setTextSize(cn.M(12.0f));
        kpVar2.setAlpha(0.0f);
        kpVar2.setTranslationY(cn.M(11.0f));
        frameLayout.addView(kpVar2, eff.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(uo6.M0(2131745646, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new te1(this, wx1Var, (byte) 20));
            frameLayout.addView(textView3, eff.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (wx1Var.j() != null) {
                str = lvc.k(wx1Var.j(), true);
            } else {
                TLRPC.Chat chat = wx1Var.e;
                if (chat != null) {
                    str = chat.title;
                } else {
                    str = "";
                }
            }
            textView4.setText(uo6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, eff.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(eac eacVar) {
        if (eacVar == null) {
            return;
        }
        float width = eacVar.getWidth() / 2.0f;
        float max = Math.max(width, eacVar.getWidth() - width);
        float max2 = Math.max(0.0f, eacVar.getHeight() - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(eacVar, eac.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(xz3.e);
        ofFloat.addListener(new xi2(eacVar, (byte) 0));
        ofFloat.start();
    }

    public static c7c z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (d7c.Q0(string) != null && !d7c.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (d7c.Q0(string2) != null && d7c.Q0(string2).o()) {
            str2 = string2;
        }
        if (z) {
            return d7c.Q0(str2);
        }
        return d7c.Q0(str);
    }

    public final void A0(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj2.A0(boolean):void");
    }

    public final defpackage.eac B0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj2.B0():eac");
    }

    public final void C0() {
        if (F0()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = uo6.M0(2131752119, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131752120, null);
            alertDialog$Builder.j(uo6.M0(2131752122, null), new we(this) {
                public final aj2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i) {
                    byte b = r2;
                    aj2 aj2Var = this.b;
                    switch (b) {
                        case 0:
                            aj2Var.A0(false);
                            return;
                        default:
                            aj2Var.dismiss();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(uo6.M0(2131752121, null), new we(this) {
                public final aj2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i) {
                    byte b = r2;
                    aj2 aj2Var = this.b;
                    switch (b) {
                        case 0:
                            aj2Var.A0(false);
                            return;
                        default:
                            aj2Var.dismiss();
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
            int u0 = d7c.u0(d7c.xi, this.K0);
            vi9 vi9Var = this.x1;
            if (vi9Var != null && u0 != this.c2) {
                this.c2 = u0;
                vi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            ag0 ag0Var = this.l1;
            if (ag0Var != null) {
                int i = d7c.d5;
                ag0Var.a(d7c.u0(i, this.K0));
                ag0Var.b(d7c.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = d7c.u0(d7c.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                o0(u02);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void E0() {
        TLRPC.WallPaper wallPaper;
        if (!this.L && !this.G1) {
            d7c.b = false;
            if (F0()) {
                wallPaper = null;
            } else {
                wallPaper = this.q1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            f64 f64Var = this.E1.a;
            boolean z = f64Var.a;
            boolean z2 = this.F1;
            ux1 ux1Var = this.q1;
            if (z) {
                ux1Var.s(null, wallPaper2, false, Boolean.valueOf(z2), true);
            } else {
                ux1Var.s(f64Var, wallPaper2, false, Boolean.valueOf(z2), true);
            }
            y42 y42Var = this.Q1;
            if (y42Var != null) {
                w52 w52Var = y42Var.A1;
                if (w52Var != null) {
                    boolean z3 = this.F1;
                    h11 h11Var = w52Var.P;
                    ((ArrayList) h11Var.e).clear();
                    WallpapersListActivity.I0((ArrayList) h11Var.e, z3);
                    h11Var.f();
                }
                this.Q1.N();
            }
            yi2 yi2Var = this.p1;
            if (yi2Var != null && yi2Var.d != null) {
                for (int i = 0; i < yi2Var.d.size(); i++) {
                    ((zi2) yi2Var.d.get(i)).c = this.F1 ? 1 : 0;
                }
                yi2Var.f();
            }
        }
    }

    public final boolean F0() {
        k8c k8cVar;
        if (this.E1 == null) {
            return false;
        }
        f64 f64Var = this.O1;
        k8c k8cVar2 = null;
        if (f64Var != null) {
            k8cVar = f64Var.c;
        } else {
            k8cVar = null;
        }
        if (k8cVar == null) {
            k8cVar = k8c.d("❌");
        }
        f64 f64Var2 = this.E1.a;
        if (f64Var2 != null) {
            k8cVar2 = f64Var2.c;
        }
        if (k8cVar2 == null) {
            k8cVar2 = k8c.d("❌");
        }
        return !k8c.a(k8cVar, k8cVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (!this.T1) {
            mj2 e = mj2.e(this.a);
            if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
                return;
            }
            boolean z = true;
            this.T1 = true;
            if (e.f.c) {
                e.o(new vi2(this, e), false);
                return;
            }
            wi2 wi2Var = new wi2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            lj2 lj2Var = e.f;
            if (currentTimeMillis - lj2Var.b <= 7200000) {
                z = false;
            }
            if (((ArrayList) lj2Var.d) != null && lj2Var.c && !z) {
                return;
            }
            TLMethod_account_getUniqueGiftChatThemes tLMethod_account_getUniqueGiftChatThemes = new TLMethod_account_getUniqueGiftChatThemes();
            lj2 lj2Var2 = e.f;
            tLMethod_account_getUniqueGiftChatThemes.offset = (String) lj2Var2.e;
            tLMethod_account_getUniqueGiftChatThemes.hash = lj2Var2.a;
            tLMethod_account_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = e.getConnectionsManager();
            nv3 nv3Var = mj2.s;
            Objects.requireNonNull(nv3Var);
            connectionsManager.sendRequestTyped(tLMethod_account_getUniqueGiftChatThemes, new bj2(nv3Var, (byte) 0), new cj2(e, wi2Var, (byte) 0));
        }
    }

    public final void H0(ArrayList arrayList) {
        k8c k8cVar;
        if (arrayList.isEmpty()) {
            return;
        }
        zi2 zi2Var = new zi2((f64) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            f64 f64Var = this.q1.f;
            this.O1 = f64Var;
            if (f64Var != null) {
                f64Var.l();
            }
        }
        arrayList2.add(0, zi2Var);
        if (!this.N1) {
            this.E1 = zi2Var;
        }
        f64 f64Var2 = this.O1;
        if (f64Var2 != null) {
            k8cVar = f64Var2.c;
        } else {
            k8cVar = null;
        }
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            f64 f64Var3 = (f64) arrayList.get(i);
            zi2 zi2Var2 = new zi2(f64Var3);
            f64Var3.n(this.a);
            zi2Var2.c = this.F1 ? 1 : 0;
            if (k8c.a(f64Var3.c, k8cVar)) {
                arrayList2.add(1, zi2Var2);
                z = true;
            } else {
                arrayList2.add(zi2Var2);
            }
            i++;
            z = z;
        }
        f64 f64Var4 = this.O1;
        if (f64Var4 != null && !z) {
            zi2 zi2Var3 = new zi2(f64Var4);
            f64Var4.n(this.a);
            zi2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, zi2Var3);
        }
        yi2 yi2Var = this.p1;
        yi2Var.d = arrayList2;
        yi2Var.f();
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
            f64 f64Var = this.E1.a;
            boolean z = f64Var.a;
            boolean z2 = this.F1;
            ux1 ux1Var = this.q1;
            if (z) {
                ux1Var.s(null, wallPaper2, true, Boolean.valueOf(z2), false);
            } else {
                ux1Var.s(f64Var, wallPaper2, true, Boolean.valueOf(z2), false);
            }
        }
    }

    public final void J0(boolean z) {
        yi2 yi2Var = this.p1;
        ArrayList arrayList = yi2Var.d;
        f64 f64Var = this.O1;
        bi6 bi6Var = this.v1;
        un9 un9Var = this.u1;
        if (f64Var != null) {
            int i = 0;
            while (true) {
                if (i != arrayList.size()) {
                    if (k8c.a(((zi2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (zi2) arrayList.get(i);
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
                yi2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, yi2Var.d.size() - 1);
                if (z) {
                    un9Var.E0(min);
                } else {
                    bi6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (zi2) arrayList.get(0);
            yi2Var.E(0);
            if (z) {
                un9Var.E0(0);
            } else {
                bi6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        int i;
        if (this.F1 != z) {
            this.F1 = z;
            cn.q3(this.c, !z);
            fl1 fl1Var = this.y1;
            vi9 vi9Var = this.x1;
            int i2 = 0;
            if (z2) {
                if (z) {
                    i2 = vi9Var.e[0];
                }
                vi9Var.L(i2);
                if (fl1Var != null) {
                    fl1Var.d();
                    return;
                }
                return;
            }
            if (z) {
                i = vi9Var.e[0] - 1;
            } else {
                i = 0;
            }
            vi9Var.J(i, false, true);
            vi9Var.L(i);
            if (fl1Var != null) {
                fl1Var.invalidate();
            }
        }
    }

    public final void L0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj2.L0(boolean):void");
    }

    public final void M0(y9c y9cVar) {
        ?? obj = new Object();
        obj.a = true;
        wx1 wx1Var = this.t1;
        y9cVar.a.a = wx1Var.getResourceProvider();
        y9cVar.u1 = new ti2(this);
        obj.c = new wd((byte) 24);
        obj.d = new ii2(this, (byte) 5);
        obj.b = new ii2(this, (byte) 6);
        obj.e = true;
        this.P1 = y9cVar;
        wx1Var.showAsSheet(y9cVar, obj);
    }

    @Override
    public final ArrayList O() {
        mi2 mi2Var = new mi2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.A7) {
            e eVar = this.P1;
            if (eVar instanceof y9c) {
                arrayList.addAll(((y9c) eVar).c1());
                return arrayList;
            }
        }
        y42 y42Var = this.Q1;
        if (y42Var != null) {
            arrayList.addAll(y42Var.h());
        }
        int i = 0;
        arrayList.add(new h8c((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, mi2Var, d7c.b5));
        int i2 = d7c.xi;
        View view = this.A1;
        arrayList.add(new h8c(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((h8c) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(c7c c7cVar) {
        if (c7cVar != null && c7cVar != d7c.I) {
            this.a2 = true;
            try {
                v28.e().k(v28.C4, c7cVar, Boolean.FALSE, null, -1);
            } finally {
                this.a2 = false;
            }
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            f8c.X(textView, d7c.j5, this.K0);
            int M = cn.M(24.0f);
            int i = d7c.xi;
            int p = mr2.p(d7c.u0(i, this.K0), 76);
            k3a h0 = d7c.h0(M, M, M, M, 0, p, p);
            b8c g = f8c.g(i, 76);
            z6c z6cVar = this.K0;
            textView.setBackground(h0);
            f8c.j(textView, h0, null, g, z6cVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = d7c.j7;
            f8c.X(textView2, i2, this.K0);
            int M2 = cn.M(24.0f);
            int p2 = mr2.p(d7c.u0(i2, this.K0), 76);
            k3a h02 = d7c.h0(M2, M2, M2, M2, 0, p2, p2);
            b8c g2 = f8c.g(i2, 76);
            z6c z6cVar2 = this.K0;
            textView2.setBackground(h02);
            f8c.j(textView2, h02, null, g2, z6cVar2);
        }
        int i3 = d7c.d5;
        k3a d0 = d7c.d0(mr2.p(d7c.u0(i3, this.K0), 30), 1, -1);
        b8c g3 = f8c.g(i3, 30);
        z6c z6cVar3 = this.K0;
        ImageView imageView = this.k1;
        f8c.R(imageView, d0, null, g3, z6cVar3);
        int u0 = d7c.u0(i3, this.K0);
        ag0 ag0Var = this.l1;
        ag0Var.a(u0);
        ag0Var.b(d7c.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = d7c.xi;
        f8c.R(this.y1, d7c.d0(mr2.p(d7c.u0(i4, this.K0), 30), 1, -1), null, f8c.g(i4, 30), this.K0);
        int i5 = d7c.g5;
        z6c z6cVar4 = this.K0;
        TextView textView3 = this.D1;
        f8c.X(textView3, i5, z6cVar4);
        int M3 = cn.M(24.0f);
        int p3 = mr2.p(d7c.u0(i4, this.K0), 76);
        f8c.R(textView3, d7c.h0(M3, M3, M3, M3, 0, p3, p3), null, f8c.g(i4, 76), this.K0);
    }

    public final void Q0(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj2.Q0(boolean):void");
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
        ts5 ts5Var = this.M1;
        if (ts5Var != null) {
            ts5Var.a();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            v28.f(this.a).d(new ii2(this, (byte) 0));
        }
    }

    @Override
    public final void dismiss() {
        eac eacVar;
        c7c z0;
        g5b g5bVar;
        boolean z;
        v28.e().n(this, v28.r4);
        super.dismiss();
        wx1 wx1Var = this.t1;
        wx1Var.getClass();
        boolean z2 = this.G1;
        boolean z3 = this.s1;
        if (!z2 && this.F1 != z3) {
            eacVar = B0();
        } else {
            eacVar = null;
        }
        if (!this.G1) {
            ux1 ux1Var = this.q1;
            TLRPC.WallPaper wallPaper = ux1Var.g;
            if (wallPaper == null) {
                wallPaper = this.o1;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            if (eacVar == null) {
                z = true;
            } else {
                z = false;
            }
            ux1Var.s(this.r1, wallPaper2, z, Boolean.valueOf(z3), false);
        }
        if (this.F1 != z3) {
            if (d7c.I.o() == z3) {
                z0 = d7c.I;
            } else {
                z0 = z0(z3);
            }
            if (this.b2) {
                O0(z0);
            } else {
                d7c.q(z0, false, z3);
            }
            if ((wx1Var.getFragmentView() instanceof j5b) && (g5bVar = ((j5b) wx1Var.getFragmentView()).P) != null) {
                g5bVar.invalidate();
            }
        }
        this.b2 = false;
        N0(eacVar);
    }

    @Override
    public final void l0() {
        int u0;
        super.l0();
        D0();
        try {
            if (Build.VERSION.SDK_INT >= 30 && this.H0 == -1 && this.I0 != (u0 = d7c.u0(d7c.c5, this.K0))) {
                this.I0 = u0;
                boolean z = false;
                cn.s3(this, u0, false, null);
                if (cn.B(u0) > 0.721d) {
                    z = true;
                }
                cn.m3(this, z);
            }
        } catch (Exception e) {
            rk4.g(e, true);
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
        mj2 e = mj2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        v28.e().b(this, v28.r4);
        this.G1 = false;
        if (e.f.c && (arrayList = e.b) != null && !arrayList.isEmpty()) {
            H0(e.d(7));
        } else {
            G0();
        }
        if (this.t1.j() != null && xwa.a1 > 0 && !this.t1.j().self) {
            xwa.a1--;
            a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", xwa.a1).apply();
            ts5 ts5Var = new ts5(9, this.t1.getResourceProvider(), getContext(), false);
            this.M1 = ts5Var;
            ts5Var.setVisibility(4);
            this.M1.setShowingDuration(5000L);
            this.M1.setBottomOffset(-cn.M(8.0f));
            boolean z = this.F1;
            ts5 ts5Var2 = this.M1;
            if (z) {
                ts5Var2.setText(cn.W2(uo6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
            } else {
                ts5Var2.setText(cn.W2(uo6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
            }
            cn.h3(new ii2(this, (byte) 7), 1500L);
            this.c.addView(this.M1, eff.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.c5));
    }
}
