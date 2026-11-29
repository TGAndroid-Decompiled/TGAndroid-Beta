package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public abstract class uw8 extends FrameLayout implements kp7 {
    public static final HashMap V = new HashMap();
    public final LinearLayout E;
    public final TextView F;
    public final vh2 G;
    public final FrameLayout H;
    public int I;
    public bw5 J;
    public SpannableStringBuilder K;
    public int L;
    public int M;
    public int N;
    public o05 O;
    public boolean P;
    public int Q;
    public final uv8 R;
    public final fn0 S;
    public int T;
    public int U;
    public final e a;
    public final int b;
    public final long c;
    public final vza d;
    public final uza e;
    public final wqb f;
    public final ur0 h;
    public final wlc n;
    public final FrameLayout r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public final c61 x;
    public byte y;

    public uw8(org.telegram.ui.ActionBar.e r31, android.content.Context r32, int r33, long r34, defpackage.wqb r36, defpackage.lm0 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uw8.<init>(org.telegram.ui.ActionBar.e, android.content.Context, int, long, wqb, lm0):void");
    }

    public static void j(a8 a8Var, final vza vzaVar, final Runnable runnable, final int i) {
        a8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i2;
                vza vzaVar2 = vza.this;
                vzaVar2.getClass();
                short s = i;
                if ((s & 15) != 0) {
                    i2 = 15;
                } else if ((s & 768) != 0) {
                    i2 = 768;
                } else {
                    i2 = 0;
                }
                int i3 = vzaVar2.g & i2;
                int flag = TLObject.setFlag(i3, s, !TLObject.hasFlag(i3, s));
                if (flag == 0) {
                    flag = i2 & (~s);
                }
                int i4 = vzaVar2.g;
                int i5 = ((~i2) & i4) | flag;
                if (i4 != i5) {
                    vzaVar2.g = i5;
                    vzaVar2.k(true);
                }
                runnable.run();
            }
        });
        a8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                vza.this.g(i, true);
                runnable.run();
                return true;
            }
        });
    }

    public final void a() {
        vza vzaVar;
        qw8 currentPage = getCurrentPage();
        if (currentPage != null && (vzaVar = currentPage.e) != null && currentPage.d) {
            int i = vzaVar.d;
            new z4a(this.a, this.c, i, new i71(this, i, currentPage, (byte) 3)).show();
        }
    }

    public final boolean b() {
        uza uzaVar = this.e;
        if (uzaVar.h() && uzaVar.d().size() < ye7.t1(this.b).m4.z.f()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        long j = this.c;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.b;
        if (i >= 0) {
            if (i != 0 && j != aec.h(i2).e()) {
                return false;
            }
            return true;
        }
        return de2.w(5, ye7.t1(i2).N0(Long.valueOf(-j)));
    }

    public final boolean d() {
        if (this.c >= 0 || this.d.h == null) {
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        int i5 = op7.H3;
        LinearLayout linearLayout = this.E;
        c61 c61Var = this.x;
        long j = this.c;
        int i6 = 8;
        if (i == i5) {
            if (((Long) objArr[0]).longValue() == j) {
                if (d()) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                c61Var.setVisibility(i4);
                if (d()) {
                    i6 = 0;
                }
                linearLayout.setVisibility(i6);
                this.y = (byte) 60;
                Boolean bool = this.d.h;
                if (bool != null) {
                    this.G.a(bool.booleanValue(), true);
                }
            }
        } else if (i == op7.I3) {
            if (((Long) objArr[0]).longValue() == j) {
                f(true);
                o();
            }
        } else if (i == 2) {
            if (d()) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            c61Var.setVisibility(i3);
            if (d()) {
                i6 = 0;
            }
            linearLayout.setVisibility(i6);
            this.y = (byte) 60;
            setVisibleHeight(this.U);
        }
    }

    public final void e() {
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        if (this.Q > 0) {
            ArrayList d = this.e.d();
            int i = 0;
            while (true) {
                if (i < d.size()) {
                    if (((TL_stars.TL_starGiftCollection) d.get(i)).collection_id == this.Q) {
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i);
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    tL_starGiftCollection = null;
                    break;
                }
            }
            if (i >= 0 && tL_starGiftCollection != null) {
                this.Q = 0;
                this.n.e(tL_starGiftCollection.collection_id, i + 1);
            }
        }
    }

    public final void f(boolean z) {
        ur0 ur0Var = this.h;
        if (ur0Var != null && this.n != null) {
            ur0Var.m(z);
            e();
        }
    }

    public final boolean g() {
        if (this.P) {
            return true;
        }
        qw8 currentPage = getCurrentPage();
        if (currentPage != null && currentPage.h) {
            return true;
        }
        return false;
    }

    public int getBottomOffset() {
        FrameLayout frameLayout = this.r;
        float translationY = frameLayout.getTranslationY() - ow6.x(this.y, Math.max(hm.L(240.0f), this.U) + (-frameLayout.getTop()), 1);
        if (this.U < hm.L(240.0f)) {
            translationY += Math.min(hm.L(240.0f) - this.U, hm.L(this.y));
        }
        return (int) (hm.L(this.y) - translationY);
    }

    public vza getCurrentList() {
        qw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.e;
        }
        return this.d;
    }

    public u99 getCurrentListView() {
        qw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.f;
        }
        return null;
    }

    public qw8 getCurrentPage() {
        View currentView = this.h.getCurrentView();
        if (currentView == null) {
            return null;
        }
        return (qw8) currentView;
    }

    public int getGiftsCount() {
        int i;
        vza vzaVar;
        int i2;
        qw8 currentPage = getCurrentPage();
        vza vzaVar2 = this.d;
        if (currentPage != null && (vzaVar = currentPage.e) != vzaVar2) {
            if (vzaVar != null && (i2 = vzaVar.n) > 0) {
                return i2;
            }
        } else if (vzaVar2 != null && (i = vzaVar2.n) > 0) {
            return i;
        }
        long j = this.c;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i4 = this.b;
        if (i3 >= 0) {
            TLRPC.UserFull Z1 = ye7.t1(i4).Z1(j);
            if (Z1 == null) {
                return 0;
            }
            return Z1.stargifts_count;
        }
        TLRPC.ChatFull O0 = ye7.t1(i4).O0(-j);
        if (O0 == null) {
            return 0;
        }
        return O0.stargifts_count;
    }

    public long getLastEmojisHash() {
        long j = 0;
        vza vzaVar = this.d;
        if (vzaVar != null && !vzaVar.l.isEmpty()) {
            HashSet hashSet = new HashSet();
            int i = 0;
            for (int i2 = 0; i < 3 && i2 < vzaVar.l.size(); i2++) {
                TLRPC.Document document = ((TL_stars.SavedStarGift) vzaVar.l.get(i2)).gift.getDocument();
                if (document != null && hashSet.add(Long.valueOf(document.id))) {
                    j = Objects.hash(Long.valueOf(j), Long.valueOf(document.id));
                    i++;
                }
            }
        }
        return j;
    }

    public float getTabsHeight() {
        View[] viewPages;
        ur0 ur0Var = this.h;
        float f = 0.0f;
        if (ur0Var.getViewPages() != null) {
            for (View view : ur0Var.getViewPages()) {
                if (view instanceof qw8) {
                    f = (((qw8) view).getTabsHeight() * (1.0f - (view.getTranslationX() / view.getWidth()))) + f;
                }
            }
        }
        return f;
    }

    public float getTabsVisibility() {
        wlc wlcVar = this.n;
        if (wlcVar != null) {
            return wlcVar.getAlpha();
        }
        return 0.0f;
    }

    public final void h(rfc rfcVar, String str) {
        View view;
        int i;
        vv5 vv5Var;
        Context context = getContext();
        Activity W = hm.W(context);
        if (W != null) {
            view = W.getCurrentFocus();
        } else {
            view = null;
        }
        ie[] ieVarArr = new ie[1];
        wqb wqbVar = this.f;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        ie ieVar = alertDialog$Builder.a;
        if (str != null) {
            ieVar.S = nd6.M0(2131750142, null);
        } else {
            ieVar.S = nd6.M0(2131750022, null);
            ieVar.U = nd6.M0(2131750023, null);
        }
        ew8 ew8Var = new ew8(this, context, wqbVar);
        ew8Var.s0 = true;
        ew8Var.setOnEditorActionListener(new hw0(ew8Var, rfcVar, ieVarArr, view, (byte) 1));
        iu6.d0(this.b).O(hm.F0(), true);
        ew8Var.setTextSize(1, 18.0f);
        asb.X(ew8Var, brb.j5, wqbVar);
        asb.l(ew8Var, 34, brb.Oi, wqbVar);
        ew8Var.setHintText(nd6.M0(2131750024, null));
        ew8Var.setFocusable(true);
        ew8Var.setInputType(147457);
        asb.F(ew8Var, brb.k6, brb.l6, brb.p7, wqbVar);
        ew8Var.setImeOptions(6);
        ew8Var.setBackgroundDrawable(null);
        ew8Var.setPadding(0, hm.L(6.0f), 0, hm.L(6.0f));
        ew8Var.addTextChangedListener(new wy1(ew8Var, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ew8Var.setText(str);
        linearLayout.addView(ew8Var, dve.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        ieVar.a = hm.L(292.0f);
        if (str != null) {
            i = 2131751268;
        } else {
            i = 2131751686;
        }
        alertDialog$Builder.j(nd6.M0(i, null), new va8(ew8Var, rfcVar, (byte) 14));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new vr8((byte) 3));
        ieVarArr[0] = ieVar;
        bw5 bw5Var = this.J;
        if (bw5Var != null && (vv5Var = bw5Var.m) != null) {
            vv5Var.setSoftInputMode(48);
        }
        hm.U2(W, this.a.getClassGuid());
        ieVarArr[0].setOnDismissListener(new dg(this, ew8Var, W, (byte) 7));
        ieVarArr[0].setOnShowListener(new ih(ew8Var, (byte) 5));
        ieVarArr[0].show();
        ie ieVar2 = ieVarArr[0];
        ieVar2.k0 = false;
        ieVar2.c(-1);
        ew8Var.setSelection(ew8Var.getText().length());
    }

    public final void i() {
        qw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.e();
        }
        setReorderingCollections(false);
    }

    public final boolean k(int i) {
        vza vzaVar;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        if (i2 >= 0) {
            uza uzaVar = this.e;
            if (i2 < uzaVar.d().size()) {
                if (i2 >= 0 && i2 < uzaVar.d().size()) {
                    vzaVar = uzaVar.e(((TL_stars.TL_starGiftCollection) uzaVar.d().get(i2)).collection_id);
                } else {
                    vzaVar = null;
                }
                if (vzaVar != null) {
                    return vzaVar.l.isEmpty();
                }
            }
        }
        return true;
    }

    public final void l() {
        float f;
        float f2;
        float nextPositionAlpha;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        z21 z21Var;
        ur0 ur0Var = this.h;
        if (ur0Var != null) {
            if (ur0Var.getCurrentPosition() == ur0Var.getNextPosition()) {
                if (k(ur0Var.getCurrentPosition())) {
                    nextPositionAlpha = 1.0f;
                } else {
                    nextPositionAlpha = 0.0f;
                }
            } else {
                if (k(ur0Var.getCurrentPosition())) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float currentPositionAlpha = ur0Var.getCurrentPositionAlpha() * f;
                if (k(ur0Var.getNextPosition())) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                nextPositionAlpha = (ur0Var.getNextPositionAlpha() * f2) + currentPositionAlpha;
            }
            FrameLayout frameLayout = this.r;
            float x = ow6.x(this.y, (-frameLayout.getTop()) + this.U, 1);
            float L = ((hm.L(68.0f) + 2) * nextPositionAlpha) + x;
            int i = 0;
            if (this.U > hm.L(184.0f)) {
                z = true;
            } else {
                z = false;
            }
            fn0 fn0Var = this.S;
            fn0Var.a(z, true);
            float f3 = fn0Var.e;
            float R1 = hm.R1(hm.L(60.0f) + x, (hm.L(16.0f) * nextPositionAlpha) + x, f3);
            float f4 = (1.0f - nextPositionAlpha) * f3;
            this.H.setTranslationY(hm.R1(hm.L(60.0f) + L, L, f3) - hm.L(200.0f));
            frameLayout.setTranslationY(R1 - this.T);
            frameLayout.setAlpha(f4);
            if (f4 <= 0.0f) {
                i = 4;
            }
            frameLayout.setVisibility(i);
            if (this.e.h() && ur0Var.getPositionAnimated() >= 0.5f) {
                spannableStringBuilder = this.w;
            } else {
                spannableStringBuilder = this.s;
            }
            this.x.i(spannableStringBuilder, true, true);
            v31 v31Var = v31.x;
            if (v31Var != null && (z21Var = v31Var.e) != null) {
                z21Var.updatePosition();
            }
        }
    }

    public final void m() {
        c61 c61Var = this.x;
        c61Var.updateColors();
        int i = brb.Fi;
        wqb wqbVar = this.f;
        int c1 = ((xia) this).W.c1(brb.v0(i, wqbVar));
        if (c61Var.getBackground() instanceof ShapeDrawable) {
            if (((ShapeDrawable) c61Var.getBackground()).getPaint().getColor() != c1) {
                brb.A1(c1, c61Var.getBackground());
                c61Var.invalidate();
            }
        } else {
            c61Var.setBackground(brb.b0(hm.L(19.0f), c1));
        }
        View[] viewPages = this.h.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view != null) {
                    qw8 qw8Var = (qw8) view;
                    wqb wqbVar2 = qw8Var.c;
                    if (qw8Var.r != null) {
                        qw8Var.w.setTextColor(brb.v0(brb.G6, wqbVar2));
                        qw8Var.x.setTextColor(brb.v0(brb.Fi, wqbVar2));
                    } else {
                        qw8Var.F.setTextColor(brb.v0(brb.G6, wqbVar2));
                        qw8Var.G.setTextColor(brb.v0(brb.y6, wqbVar2));
                        qw8Var.H.updateColors();
                    }
                }
            }
        }
        this.F.setTextColor(brb.v0(brb.j5, wqbVar));
    }

    public final void n() {
        View[] viewPages;
        for (View view : this.h.getViewPages()) {
            if (view instanceof qw8) {
                qw8 qw8Var = (qw8) view;
                wa waVar = qw8Var.f;
                int paddingTop = waVar.getPaddingTop();
                qw8Var.g();
                int paddingTop2 = paddingTop - waVar.getPaddingTop();
                if (paddingTop2 != 0) {
                    hm.J(waVar, new aw8(qw8Var, paddingTop2, (byte) 0));
                }
            }
        }
    }

    public final void o() {
        boolean z;
        View[] viewPages;
        if (this.e.d().isEmpty() && !b()) {
            z = false;
        } else {
            z = true;
        }
        ur0 ur0Var = this.h;
        if (ur0Var.getViewPages() != null) {
            for (View view : ur0Var.getViewPages()) {
                if (view instanceof qw8) {
                    ((qw8) view).setHasTabs(z);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.b;
        op7.f(i).b(this, op7.H3);
        op7.f(i).b(this, op7.I3);
        op7.f(i).b(this, 2);
        qw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.f(false);
        }
        f(false);
        o();
        vza vzaVar = this.d;
        if (vzaVar != null) {
            vzaVar.o = true;
            vzaVar.a();
        }
        uza uzaVar = this.e;
        if (uzaVar != null) {
            uzaVar.j = true;
            uzaVar.i();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        qw8 currentPage = getCurrentPage();
        i();
        if (currentPage != null) {
            currentPage.e();
        }
        super.onDetachedFromWindow();
        int i = this.b;
        op7.f(i).n(this, op7.H3);
        op7.f(i).n(this, op7.I3);
        op7.f(i).n(this, 2);
        vza vzaVar = this.d;
        if (vzaVar != null) {
            vzaVar.o = false;
        }
        uza uzaVar = this.e;
        if (uzaVar != null) {
            uzaVar.j = false;
        }
    }

    public final void p() {
        float f;
        View[] viewPages;
        float f2;
        wlc wlcVar = this.n;
        if (wlcVar == null) {
            return;
        }
        float min = Math.min(this.L, getTabsHeight() - hm.L(42.0f));
        float l = Utilities.l(hm.x1(min - this.L, -hm.L(42.0f), 0.0f));
        float R1 = hm.R1(0.9f, 1.0f, l);
        wlcVar.setTranslationY(min);
        wlcVar.setScaleX(R1);
        wlcVar.setScaleY(R1);
        ur0 ur0Var = this.h;
        if (ur0Var.getViewPages() != null) {
            f = 0.0f;
            for (View view : ur0Var.getViewPages()) {
                if (view instanceof qw8) {
                    if (((qw8) view).I) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    f += f2;
                }
            }
        } else {
            f = 0.0f;
        }
        wlcVar.setAlpha(owe.a(f, 0.0f, 1.0f) * l);
    }

    public abstract void q(boolean z);

    public void setButtonOffset(int i) {
        if (this.T != i) {
            this.T = i;
            l();
        }
    }

    public void setGlassEngine(o05 o05Var) {
        View[] viewPages;
        this.O = o05Var;
        ur0 ur0Var = this.h;
        o05Var.c(ur0Var);
        for (View view : ur0Var.getViewPages()) {
            if (view instanceof qw8) {
                o05Var.b(((qw8) view).f);
            }
        }
    }

    public void setPaddingTop(int i) {
        if (this.L != i) {
            this.L = i;
            n();
            p();
            l();
        }
    }

    public void setReordering(boolean z) {
        qw8 currentPage = getCurrentPage();
        if (currentPage != null) {
            qw8.a(currentPage, z);
        }
    }

    public void setReorderingCollections(boolean z) {
        if (this.P != z) {
            this.P = z;
            q(g());
            this.n.setReordering(z);
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.n3(false);
                    hm.c3(new w76(profileActivity, (byte) 29));
                }
            }
            if (!z) {
                uv8 uv8Var = this.R;
                hm.r(uv8Var);
                hm.c3(uv8Var);
            }
        }
    }

    public void setVisibleHeight(int i) {
        View[] viewPages;
        this.U = i;
        l();
        ur0 ur0Var = this.h;
        if (ur0Var != null) {
            for (View view : ur0Var.getViewPages()) {
                if (view instanceof qw8) {
                    ((qw8) view).setVisibleHeight(this.U);
                }
            }
        }
    }
}
