package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public class l7b extends sy0 implements ss7 {
    public t39 A1;
    public final AnimatorSet[] B1;
    public final View[] C1;
    public kna D1;
    public final e E1;
    public o22 F1;
    public final Activity G1;
    public int H1;
    public int I1;
    public boolean J1;
    public boolean K1;
    public dpd L1;
    public TLRPC.Document M1;
    public bba N1;
    public q6c O1;
    public ArrayList P1;
    public final ArrayList Q1;
    public ArrayList R1;
    public HashMap S1;
    public final String T1;
    public final i7b U1;
    public j7b V1;
    public yy W1;
    public int X1;
    public int Y1;
    public boolean Z1;
    public boolean a2;
    public boolean b2;
    public boolean c2;
    public int d2;
    public final sq e2;
    public final a7b f2;
    public lea g2;
    public String h2;
    public int i2;
    public boolean j2;
    public Pattern k1;
    public String k2;
    public u98 l1;
    public Runnable l2;
    public h7b m1;
    public ArrayList m2;
    public cy5 n1;
    public int n2;
    public TLRPC.Document o1;
    public int o2;
    public aa6 p1;
    public t7 q1;
    public c8 r1;
    public xo s1;
    public xp8 t1;
    public FrameLayout u1;
    public FrameLayout v1;
    public TextView w1;
    public View x1;
    public wf0 y1;
    public TextView z1;

    public l7b(Context context, Object obj, TLObject tLObject, wue wueVar) {
        super(1, wueVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new sq((byte) 10);
        this.f2 = new a7b(this);
        this.K0 = wueVar;
        D();
        this.G1 = (Activity) context;
        ?? tLMethod = new TLMethod();
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            ?? tLObject2 = new TLObject();
            x4c x4cVar = new x4c((byte) 0);
            tLObject2.id = x4cVar;
            x4cVar.id = photo.id;
            x4cVar.access_hash = photo.access_hash;
            byte[] bArr = photo.file_reference;
            x4cVar.file_reference = bArr;
            if (bArr == null) {
                x4cVar.file_reference = new byte[0];
            }
            tLMethod.media = tLObject2;
        } else if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            ?? tLObject3 = new TLObject();
            d1c d1cVar = new d1c((byte) 0);
            tLObject3.id = d1cVar;
            d1cVar.id = document.id;
            d1cVar.access_hash = document.access_hash;
            byte[] bArr2 = document.file_reference;
            d1cVar.file_reference = bArr2;
            if (bArr2 == null) {
                d1cVar.file_reference = new byte[0];
            }
            tLMethod.media = tLObject3;
        }
        lg8 lg8Var = (lg8) this;
        this.Y1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new gv0(lg8Var, obj, (Object) tLMethod, new boa(lg8Var, tLMethod, (byte) 11), (byte) 25));
        E0(context);
    }

    public static void B0(e eVar, dpd dpdVar, TLRPC.Document document) {
        wu1 wu1Var;
        boolean z;
        rzc rzcVar;
        if (eVar != null) {
            if (eVar instanceof wu1) {
                wu1Var = (wu1) eVar;
            } else {
                wu1Var = null;
            }
            if (dpdVar != null && (rzcVar = dpdVar.set) != null && rzcVar.creator) {
                z = true;
            } else {
                z = false;
            }
            if (document != null && document.mime_type.equals("image/webp")) {
                ArrayList arrayList = new ArrayList();
                le4.I(zhf.w0);
                File M = le4.M(document, null, true, true);
                if (M != null && M.exists()) {
                    pm.i3(new eaa(M, arrayList, eVar, wu1Var, document, z, dpdVar), 300L);
                    return;
                }
                return;
            }
            pm.i3(new sd7(eVar, (Object) dpdVar, (Object) document, (Object) wu1Var, z, (byte) 22), 300L);
        }
    }

    public final void A0() {
        if (!this.K1) {
            return;
        }
        this.n1.h(null);
        this.K1 = false;
        this.e2.s(true);
        pm.e0(this.l1, new un0((byte) 28));
        this.q1.postDelayed(new z6b(this, (byte) 0), 200L);
        this.s1.c(rf6.M0(2131751144, null), true, true);
    }

    public final void C0() {
        if (this.K1) {
            return;
        }
        this.n1.h(this.l1);
        this.K1 = true;
        sq sqVar = this.e2;
        char c = 0;
        sqVar.s(false);
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        ArrayList arrayList = (ArrayList) sqVar.d;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 6; i++) {
                arrayList.add(valueOf);
                ((ArrayList) sqVar.e).add(valueOf);
                ((ArrayList) sqVar.f).add(valueOf);
            }
        }
        int i2 = 0;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            long nextFloat = Utilities.b.nextFloat() * 300.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, -2.0f, 0.0f, 2.0f, 0.0f);
            ofFloat.addUpdateListener(new k7b(sqVar, i2, (byte) 3));
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.setCurrentPlayTime(nextFloat);
            ofFloat.setDuration(300L);
            ofFloat.start();
            float M = pm.M(0.5f);
            char c2 = c;
            float f2 = f;
            float[] fArr = new float[5];
            fArr[c2] = f2;
            fArr[1] = M;
            fArr[2] = f2;
            fArr[3] = -M;
            fArr[4] = f2;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr);
            ofFloat2.addUpdateListener(new k7b(sqVar, i2, (byte) 4));
            ofFloat2.setRepeatCount(-1);
            ofFloat2.setRepeatMode(1);
            ofFloat2.setInterpolator(new LinearInterpolator());
            ofFloat2.setCurrentPlayTime(nextFloat);
            ofFloat2.setDuration(360L);
            ofFloat2.start();
            float[] fArr2 = new float[4];
            fArr2[c2] = f2;
            fArr2[1] = M;
            fArr2[2] = f2 - M;
            fArr2[3] = f2;
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(fArr2);
            ofFloat3.addUpdateListener(new k7b(sqVar, i2, (byte) 5));
            ofFloat3.setRepeatCount(-1);
            ofFloat3.setRepeatMode(1);
            ofFloat3.setInterpolator(new LinearInterpolator());
            ofFloat3.setCurrentPlayTime(nextFloat);
            ofFloat3.setDuration(300L);
            ofFloat3.start();
            ((ArrayList) sqVar.a).add(ofFloat);
            ((ArrayList) sqVar.b).add(ofFloat2);
            ((ArrayList) sqVar.c).add(ofFloat3);
            i2++;
            c = c2;
            f = f2;
        }
        pm.e0(this.l1, new un0((byte) 29));
        this.q1.postDelayed(new z6b(this, (byte) 1), 200L);
        this.s1.c(rf6.M0(2131751277, null), true, true);
    }

    public final void D0() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.v1, View.ALPHA, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new msa(this, (byte) 5));
        animatorSet.start();
    }

    public final void E0(Context context) {
        int i;
        d7b d7bVar = new d7b(this, context);
        this.b = d7bVar;
        d7bVar.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M(48.0f);
        View view = new View(context);
        View[] viewArr = this.C1;
        viewArr[0] = view;
        int i3 = ave.P5;
        bwe.h(i3, this.K0, view);
        viewArr[0].setAlpha(0.0f);
        viewArr[0].setVisibility(4);
        viewArr[0].setTag(1);
        this.b.addView(viewArr[0], layoutParams);
        u98 u98Var = new u98((byte) 9, context, this);
        this.l1 = u98Var;
        u98Var.setTag(14);
        u98 u98Var2 = this.l1;
        getContext();
        o22 o22Var = new o22(this);
        this.F1 = o22Var;
        u98Var2.setLayoutManager(o22Var);
        this.F1.O = new rv(this, (byte) 22);
        this.n1 = new cy5(new e7b(this));
        u98 u98Var3 = this.l1;
        h7b h7bVar = new h7b(this, context);
        this.m1 = h7bVar;
        u98Var3.setAdapter(h7bVar);
        this.l1.setVerticalScrollBarEnabled(false);
        this.l1.i(new di3((byte) 15));
        this.l1.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        this.l1.setClipToPadding(false);
        this.l1.setEnabled(true);
        bwe.H(this.l1, ave.u5, this.K0);
        this.l1.setOnTouchListener(new d7(this, (byte) 15));
        this.l1.setOnScrollListener(new pma(this, (byte) 8));
        t39 t39Var = new t39(this, (byte) 19);
        this.A1 = t39Var;
        this.l1.setOnItemClickListener(t39Var);
        this.b.addView(this.l1, g2i.d(-1, -1.0f, 51, 0.0f, 48.0f, 0.0f, 48.0f));
        kna knaVar = new kna((byte) 5, context, this);
        this.D1 = knaVar;
        this.b.addView(knaVar, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.l1.setEmptyView(this.D1);
        this.D1.setOnTouchListener(new n42((byte) 22));
        aa6 aa6Var = new aa6(context, null);
        this.p1 = aa6Var;
        aa6Var.setLines(1);
        this.p1.setSingleLine(true);
        bwe.X(this.p1, ave.d5, this.K0);
        this.p1.setTextSize(1, 20.0f);
        bwe.G(this.p1, ave.e5, this.K0);
        this.p1.setEllipsize(TextUtils.TruncateAt.END);
        this.p1.setPadding(pm.M(18.0f), pm.M(6.0f), pm.M(18.0f), pm.M(6.0f));
        this.p1.setGravity(16);
        this.p1.setTypeface(pm.o());
        this.b.addView(this.p1, g2i.d(-1, 50.0f, 51, 0.0f, 0.0f, 40.0f, 0.0f));
        t7 t7Var = new t7(context, null, 0, ave.u0(ave.sj, this.K0), false, this.K0);
        this.q1 = t7Var;
        t7Var.setLongClickEnabled(false);
        this.q1.setSubMenuOpenSide(2);
        this.q1.setIcon(2131231253);
        t7 t7Var2 = this.q1;
        int i4 = ave.wj;
        bwe.R(t7Var2, ave.d0(ave.u0(i4, this.K0), 1, -1), null, bwe.M(i4), this.K0);
        this.b.addView(this.q1, g2i.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        this.q1.e(1, 2131232378, rf6.M0(2131744264, null));
        this.q1.e(2, 2131232218, rf6.M0(2131751685, null));
        this.q1.setOnClickListener(new x6b(this, (byte) 1));
        this.q1.setDelegate(new y6b(this));
        this.q1.setContentDescription(rf6.M0(2131754834, null));
        t7 t7Var3 = this.q1;
        if (this.O1 != null) {
            i = 0;
        } else {
            i = 8;
        }
        t7Var3.setVisibility(i);
        this.D1.addView(new RadialProgressView(context, null), g2i.e(-2, -2, 17));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, pm.i1(), 83);
        layoutParams2.bottomMargin = pm.M(48.0f);
        View view2 = new View(context);
        viewArr[1] = view2;
        bwe.h(i3, this.K0, view2);
        this.b.addView(viewArr[1], layoutParams2);
        xo xoVar = new xo(context, false, false, false);
        this.s1 = xoVar;
        int i5 = ave.b5;
        int u0 = ave.u0(i5, this.K0);
        int i6 = ave.c6;
        rq9 e0 = ave.e0(u0, ave.u0(i6, this.K0));
        xve M = bwe.M(i5);
        xve M2 = bwe.M(i6);
        wue wueVar = this.K0;
        xoVar.setBackground(e0);
        bwe.j(xoVar, e0, M, M2, wueVar);
        xo xoVar2 = this.s1;
        int i7 = ave.h5;
        this.d2 = i7;
        bwe.U(xoVar2, i7, this.K0);
        this.s1.setTextSize(pm.M(14.0f));
        this.s1.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        this.s1.setTypeface(pm.o());
        this.s1.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        this.u1 = frameLayout;
        frameLayout.addView(this.s1, g2i.c(48.0f, -1));
        this.b.addView(this.u1, g2i.e(-1, -2, 83));
        xp8 xp8Var = new xp8(pm.M(24.0f), this.K0, context, false);
        this.t1 = xp8Var;
        xp8Var.setIcon(2131624327);
        this.t1.setVisibility(4);
        this.b.addView(this.t1, g2i.d(-1, 48.0f, 87, 8.0f, 0.0f, 8.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.v1 = frameLayout2;
        frameLayout2.setVisibility(8);
        this.v1.setSoundEffectsEnabled(false);
        this.b.addView(this.v1, g2i.c(-1.0f, -1));
        this.v1.setOnClickListener(new x6b(this, (byte) 2));
        wf0 wf0Var = new wf0(context);
        this.y1 = wf0Var;
        wf0Var.setAspectFit(true);
        this.y1.setLayerNum(7);
        this.v1.addView(this.y1);
        TextView textView = new TextView(context);
        this.z1 = textView;
        textView.setTextSize(1, 30.0f);
        this.z1.setGravity(85);
        this.v1.addView(this.z1);
        TextView textView2 = new TextView(context);
        this.w1 = textView2;
        textView2.setTextSize(1, 14.0f);
        bwe.X(this.w1, i7, this.K0);
        bwe.R(this.w1, ave.e0(ave.u0(i5, this.K0), ave.u0(i6, this.K0)), bwe.M(i5), bwe.M(i6), this.K0);
        this.w1.setGravity(17);
        this.w1.setPadding(pm.M(29.0f), 0, pm.M(29.0f), 0);
        this.w1.setTypeface(pm.o());
        this.v1.addView(this.w1, g2i.e(-1, 48, 83));
        this.w1.setOnClickListener(new x6b(this, (byte) 3));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, pm.i1(), 83);
        layoutParams3.bottomMargin = pm.M(48.0f);
        View view3 = new View(context);
        this.x1 = view3;
        bwe.h(i3, this.K0, view3);
        this.v1.addView(this.x1, layoutParams3);
        ws7.e().b(this, ws7.r4);
        if (this.Q1 != null) {
            ws7.f(this.a).b(this, ws7.W1);
            ws7.f(this.a).b(this, ws7.X1);
        }
        ws7.f(this.a).b(this, ws7.z0);
        P0();
        R0();
        O0();
        N0(false);
        this.m1.f();
    }

    public final boolean F0() {
        rzc rzcVar;
        dpd dpdVar = this.L1;
        if (dpdVar == null || (rzcVar = dpdVar.set) == null || !rzcVar.emojis) {
            if (dpdVar == null && this.J1) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void H0() {
        String str;
        if (this.O1 != null) {
            cw6 e0 = cw6.e0(this.a);
            dpd dpdVar = this.L1;
            if (dpdVar == null && (str = this.O1.short_name) != null) {
                dpdVar = e0.r0(str);
                this.L1 = dpdVar;
            }
            dpd dpdVar2 = dpdVar;
            if (dpdVar == null) {
                dpdVar2 = e0.q0(this.O1.id);
                this.L1 = dpdVar2;
            }
            if (dpdVar2 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.stickerset = this.O1;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new boa(this, e0, (byte) 10));
            } else {
                if (this.m1 != null) {
                    R0();
                    P0();
                    this.m1.f();
                }
                O0();
                e0.t1(this.L1);
                y0();
            }
        }
        dpd dpdVar3 = this.L1;
        if (dpdVar3 != null) {
            this.a2 = !dpdVar3.set.masks;
        }
        y0();
    }

    public final void I0(bba bbaVar) {
        int indexOf = this.R1.indexOf(bbaVar);
        if (indexOf >= 0) {
            this.R1.remove(indexOf);
            this.m1.s(indexOf);
            if (this.R1.isEmpty()) {
                dismiss();
            } else {
                P0();
            }
        }
    }

    public final void J0(int i, boolean z) {
        Integer num;
        float f;
        if (this.P1 == null) {
            View[] viewArr = this.C1;
            if (z) {
                if (viewArr[i].getTag() == null) {
                    return;
                }
            } else if (viewArr[i].getTag() != null) {
                return;
            }
            View view = viewArr[i];
            if (z) {
                num = null;
            } else {
                num = 1;
            }
            view.setTag(num);
            if (z) {
                viewArr[i].setVisibility(0);
            }
            AnimatorSet[] animatorSetArr = this.B1;
            AnimatorSet animatorSet = animatorSetArr[i];
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSetArr[i] = animatorSet2;
            View view2 = viewArr[i];
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(view2, property, f));
            animatorSetArr[i].setDuration(150L);
            animatorSetArr[i].addListener(new z5(this, i, z));
            animatorSetArr[i].start();
        }
    }

    public final void K0(View.OnClickListener onClickListener, String str, int i) {
        L0(onClickListener, str, i, -1, -1);
    }

    public final void L0(View.OnClickListener onClickListener, String str, int i, int i2, int i3) {
        if (i >= 0) {
            xo xoVar = this.s1;
            this.d2 = i;
            bwe.U(xoVar, i, this.K0);
        }
        this.s1.c(str, false, true);
        this.s1.setOnClickListener(onClickListener);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.s1.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.C1[1].getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.l1.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.D1.getLayoutParams();
        if (onClickListener == null) {
            this.s1.setAlpha(0.0f);
        } else if (i2 >= 0 && i3 >= 0) {
            xo xoVar2 = this.s1;
            int M = pm.M(24.0f);
            int u0 = ave.u0(i2, this.K0);
            int u02 = ave.u0(i3, this.K0);
            bwe.R(xoVar2, ave.h0(M, M, M, M, u0, u02, u02), bwe.M(i2), bwe.M(i3), this.K0);
            bwe.h(ave.b5, this.K0, this.u1);
            int M2 = pm.M(8.0f);
            marginLayoutParams.bottomMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.topMargin = M2;
            marginLayoutParams.leftMargin = M2;
            int M3 = pm.M(64.0f);
            marginLayoutParams2.bottomMargin = M3;
            marginLayoutParams3.bottomMargin = M3;
            marginLayoutParams4.bottomMargin = M3;
            if (this.s1.getAlpha() < 1.0f) {
                qp8.u(this.s1.animate().alpha(1.0f), t43.h, 240L);
            }
        } else {
            xo xoVar3 = this.s1;
            int i4 = ave.b5;
            int u03 = ave.u0(i4, this.K0);
            int i5 = ave.k7;
            bwe.R(xoVar3, ave.e0(u03, ave.q1(0.1f, ave.u0(i5, this.K0))), bwe.M(i4), bwe.K(0.1f, i5), this.K0);
            this.u1.setBackgroundColor(0);
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            int M4 = pm.M(48.0f);
            marginLayoutParams2.bottomMargin = M4;
            marginLayoutParams3.bottomMargin = M4;
            marginLayoutParams4.bottomMargin = M4;
            if (this.s1.getAlpha() < 1.0f) {
                qp8.u(this.s1.animate().alpha(1.0f), t43.h, 240L);
            }
        }
        this.b.requestLayout();
    }

    public final void M0(int i) {
        this.X1 = i;
        if (this.P1 == null) {
            float f = i;
            this.p1.setTranslationY(f);
            if (this.Q1 == null) {
                this.q1.setTranslationY(f);
            }
            this.C1[0].setTranslationY(f);
        }
        this.b.invalidate();
    }

    @Override
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        q20 q20Var = new q20(this, (byte) 20);
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.t0};
        int i = ave.b5;
        arrayList.add(new dwe(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (cwe) null, i));
        arrayList.add(new dwe(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.rj));
        if (this.m1.r.P1 != null) {
            xa4.a(arrayList, q20Var);
        }
        arrayList.add(new dwe(this.q1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.wj));
        arrayList.add(new dwe(this.s1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        xo xoVar = this.s1;
        int i2 = ave.c6;
        arrayList.add(new dwe(xoVar, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.s1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.d2));
        arrayList.add(new dwe(this.w1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.w1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        return arrayList;
    }

    public final void N0(boolean z) {
        this.m1.getClass();
        this.p1.setHighlightColor(ave.u0(ave.f5, this.K0));
        this.v1.setBackgroundColor(ave.u0(ave.b5, this.K0) & (-536870913));
        this.q1.setIconColor(ave.u0(ave.sj, this.K0));
        this.q1.P(ave.u0(ave.y8, this.K0), false);
        this.q1.P(ave.u0(ave.z8, this.K0), true);
        this.q1.setPopupItemsSelectorColor(ave.u0(ave.C5, this.K0));
        this.q1.J(ave.u0(ave.A8, this.K0));
        if (this.r1 != null) {
            int u0 = ave.u0(ave.k7, this.K0);
            this.r1.d(u0, u0);
            this.r1.setSelectorColor(ave.q1(0.1f, u0));
            if (this.r1.getRightIcon() != null && u0 != this.n2) {
                this.n2 = u0;
                this.r1.getRightIcon().setColorFilter(u0);
            }
        }
        if (z) {
            if (ave.g1() && this.m2 == null) {
                ArrayList N = N();
                this.m2 = N;
                int size = N.size();
                for (int i = 0; i < size; i++) {
                    ((dwe) this.m2.get(i)).g = null;
                }
            }
            int size2 = this.m2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                dwe dweVar = (dwe) this.m2.get(i2);
                dweVar.e(ave.u0(dweVar.e, this.K0), false, false);
            }
        }
        if (!ave.g1() && this.m2 != null) {
            this.m2 = null;
        }
    }

    public final void O0() {
        if (this.b != null && !zhf.h(this.a).p()) {
            z77.i4(this.L1);
        }
    }

    public final void P0() {
        int size;
        int size2;
        ArrayList<TLRPC.Document> arrayList;
        boolean z;
        rzc rzcVar;
        String G;
        int i;
        int i2;
        String G2;
        ArrayList<TLRPC.Document> arrayList2;
        rzc rzcVar2;
        int size3;
        rzc rzcVar3;
        int size4;
        rzc rzcVar4;
        rzc rzcVar5;
        int i3;
        String M0;
        int i4;
        int i5;
        int i6;
        rzc rzcVar6;
        boolean z2;
        rzc rzcVar7;
        float f;
        if (this.p1 == null) {
            return;
        }
        dpd dpdVar = this.L1;
        int i7 = 1;
        if (dpdVar != null && (arrayList = dpdVar.documents) != null && !arrayList.isEmpty()) {
            CharSequence m = wx3.m(this.L1.set.title, this.p1.getPaint().getFontMetricsInt(), false, null, 0);
            try {
                Pattern pattern = this.k1;
                if (pattern == null) {
                    pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                    this.k1 = pattern;
                }
                Matcher matcher = pattern.matcher(m);
                SpannableStringBuilder spannableStringBuilder = null;
                while (matcher.find()) {
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder(m);
                    }
                    int start = matcher.start();
                    int end = matcher.end();
                    if (this.L1.set.title.charAt(start) != '@') {
                        start++;
                    }
                    spannableStringBuilder.setSpan(new lj(this, m.subSequence(start + 1, end).toString(), (byte) 6), start, end, 0);
                }
                if (spannableStringBuilder != null) {
                    m = spannableStringBuilder;
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            this.p1.setText(m);
            if (F0()) {
                int measuredWidth = this.l1.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = pm.q.x;
                }
                h7b h7bVar = this.m1;
                if (pm.S1()) {
                    f = 60.0f;
                } else {
                    f = 45.0f;
                }
                h7bVar.d = Math.max(1, measuredWidth / pm.M(f));
            } else {
                this.m1.d = 5;
            }
            this.F1.x1(this.m1.d);
            dpd dpdVar2 = this.L1;
            int i8 = -1;
            if (dpdVar2 != null && (rzcVar7 = dpdVar2.set) != null && rzcVar7.emojis && !zhf.h(this.a).p() && this.W1 == null) {
                if (this.L1.documents != null) {
                    for (int i9 = 0; i9 < this.L1.documents.size(); i9++) {
                        if (!z77.A3(this.L1.documents.get(i9))) {
                            this.t1.setVisibility(0);
                            this.s1.setBackground(null);
                            K0(null, null, -1);
                            this.t1.b(rf6.M0(2131743278, null), new x6b(this, (byte) 8), false);
                            return;
                        }
                    }
                }
            } else {
                this.t1.setVisibility(4);
            }
            cw6 e0 = cw6.e0(this.a);
            dpd dpdVar3 = this.L1;
            if (dpdVar3 != null && (rzcVar6 = dpdVar3.set) != null && rzcVar6.emojis) {
                ArrayList u0 = e0.u0(5);
                for (int i10 = 0; u0 != null && i10 < u0.size(); i10++) {
                    if (u0.get(i10) != null && ((dpd) u0.get(i10)).set != null && ((dpd) u0.get(i10)).set.id == this.L1.set.id) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                z = !z2;
            } else if (dpdVar3 != null && (rzcVar = dpdVar3.set) != null && e0.E0(rzcVar.id, true)) {
                z = false;
            } else {
                z = true;
            }
            yy yyVar = this.W1;
            if (yyVar != null) {
                x6b x6bVar = new x6b(this, (byte) 9);
                boolean z3 = ((ch5) yyVar.d).R;
                boolean z4 = yyVar.b;
                if (z3) {
                    if (z4) {
                        i6 = 2131745841;
                    } else {
                        i6 = 2131745067;
                    }
                    M0 = rf6.M0(i6, null);
                } else {
                    if (z4) {
                        i3 = 2131745840;
                    } else {
                        i3 = 2131745066;
                    }
                    M0 = rf6.M0(i3, null);
                }
                String str = M0;
                if (this.W1.b) {
                    i4 = ave.k7;
                    i5 = -1;
                } else {
                    i4 = ave.Bi;
                    i5 = ave.xi;
                    i8 = ave.zi;
                }
                L0(x6bVar, str, i4, i5, i8);
                return;
            }
            if (z) {
                dpd dpdVar4 = this.L1;
                if (dpdVar4 != null && (rzcVar5 = dpdVar4.set) != null && rzcVar5.emojis) {
                    i7 = 5;
                } else if (dpdVar4 == null || (rzcVar4 = dpdVar4.set) == null || !rzcVar4.masks) {
                    i7 = 0;
                }
                if (!e0.a0[i7]) {
                    e0.E(i7);
                    L0(null, "", -1, -1, -1);
                    return;
                }
            }
            dpd dpdVar5 = this.L1;
            if (z) {
                if (dpdVar5 != null && (rzcVar3 = dpdVar5.set) != null && rzcVar3.masks) {
                    ArrayList<TLRPC.Document> arrayList3 = dpdVar5.documents;
                    if (arrayList3 == null) {
                        size4 = 0;
                    } else {
                        size4 = arrayList3.size();
                    }
                    G2 = rf6.G(size4, "AddManyMasksCount", new Object[0]);
                } else if (dpdVar5 != null && (rzcVar2 = dpdVar5.set) != null && rzcVar2.emojis) {
                    ArrayList<TLRPC.Document> arrayList4 = dpdVar5.documents;
                    if (arrayList4 == null) {
                        size3 = 0;
                    } else {
                        size3 = arrayList4.size();
                    }
                    G2 = rf6.G(size3, "AddManyEmojiCount", new Object[0]);
                } else {
                    if (dpdVar5 != null && (arrayList2 = dpdVar5.documents) != null) {
                        i2 = arrayList2.size();
                    } else {
                        i2 = 0;
                    }
                    G2 = rf6.G(i2, "AddManyStickersCount", new Object[0]);
                }
                L0(new x6b(this, (byte) 10), G2, ave.Bi, ave.xi, ave.zi);
            } else {
                rzc rzcVar8 = dpdVar5.set;
                boolean z5 = rzcVar8.creator;
                if (z5) {
                    if (this.K1) {
                        i = 2131751277;
                    } else {
                        i = 2131751144;
                    }
                    G = rf6.M0(i, null);
                } else if (rzcVar8.masks) {
                    G = rf6.G(dpdVar5.documents.size(), "RemoveManyMasksCount", new Object[0]);
                } else {
                    boolean z6 = rzcVar8.emojis;
                    ArrayList<TLRPC.Document> arrayList5 = dpdVar5.documents;
                    if (z6) {
                        G = rf6.G(arrayList5.size(), "RemoveManyEmojiCount", new Object[0]);
                    } else {
                        G = rf6.G(arrayList5.size(), "RemoveManyStickersCount", new Object[0]);
                    }
                }
                String str2 = G;
                if (z5) {
                    L0(new x6b(this, (byte) 11), str2, ave.Bi, ave.xi, ave.zi);
                } else if (this.L1.set.official) {
                    K0(new x6b(this, (byte) 12), str2, ave.k7);
                } else {
                    K0(new x6b(this, (byte) 13), str2, ave.k7);
                }
            }
            this.m1.f();
            return;
        }
        ArrayList arrayList6 = this.Q1;
        if (arrayList6 != null) {
            aa6 aa6Var = this.p1;
            ArrayList arrayList7 = this.R1;
            if (arrayList7 != null) {
                size = arrayList7.size();
            } else {
                size = arrayList6.size();
            }
            aa6Var.setText(rf6.G(size, "Stickers", new Object[0]));
            HashMap hashMap = this.S1;
            if (hashMap != null && !hashMap.isEmpty()) {
                K0(null, rf6.M0(2131748871, null), ave.k5);
                this.s1.setEnabled(false);
                return;
            }
            x6b x6bVar2 = new x6b(this, (byte) 14);
            ArrayList arrayList8 = this.R1;
            if (arrayList8 != null) {
                size2 = arrayList8.size();
            } else {
                size2 = arrayList6.size();
            }
            K0(x6bVar2, rf6.a0("ImportStickers", null, 2131748884, rf6.G(size2, "Stickers", new Object[0])), ave.h5);
            this.s1.setEnabled(true);
            return;
        }
        K0(new x6b(this, (byte) 0), rf6.M0(2131751964, null), ave.h5);
    }

    public final void Q0() {
        if (this.l1.getChildCount() <= 0) {
            M0(this.l1.getPaddingTop());
            return;
        }
        int i = 0;
        View view = null;
        int i2 = -1;
        for (int i3 = 0; i3 < this.l1.getChildCount(); i3++) {
            View childAt = this.l1.getChildAt(i3);
            this.l1.getClass();
            int U = RecyclerView.U(childAt);
            if (i2 == -1 || i2 > U) {
                view = childAt;
                i2 = U;
            }
        }
        if (view != null && view.getTop() >= 0) {
            int top = view.getTop();
            J0(0, false);
            i = top;
        } else {
            J0(0, true);
        }
        J0(1, true);
        if (this.X1 != i) {
            M0(i);
        }
    }

    public final void R0() {
        dpd dpdVar;
        Point point = pm.q;
        int min = (int) ((Math.min(point.x, point.y) / 2) / pm.p);
        if (this.Q1 != null) {
            this.w1.setText(rf6.M0(2131748870, null));
            bwe.X(this.w1, ave.k7, this.K0);
            float f = min;
            this.y1.setLayoutParams(g2i.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.z1.setLayoutParams(g2i.d(min, f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setVisibility(0);
            this.x1.setVisibility(0);
        } else if (this.U1 != null && ((dpdVar = this.L1) == null || !dpdVar.set.masks)) {
            this.w1.setText(rf6.M0(2131745112, null));
            float f2 = min;
            this.y1.setLayoutParams(g2i.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.z1.setLayoutParams(g2i.d(min, f2, 17, 0.0f, 0.0f, 0.0f, 30.0f));
            this.w1.setVisibility(0);
            this.x1.setVisibility(0);
        } else {
            this.w1.setText(rf6.M0(2131751964, null));
            this.y1.setLayoutParams(g2i.e(min, min, 17));
            this.z1.setLayoutParams(g2i.e(min, min, 17));
            this.w1.setVisibility(8);
            this.x1.setVisibility(8);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            u98 u98Var = this.l1;
            if (u98Var != null) {
                int childCount = u98Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    this.l1.getChildAt(i3).invalidate();
                }
            }
        } else if (i == ws7.W1) {
            HashMap hashMap = this.S1;
            if (hashMap != null) {
                String str = (String) objArr[0];
                bba bbaVar = (bba) hashMap.get(str);
                if (bbaVar != null) {
                    bbaVar.a(this.a, (k1c) objArr[1], new lea(this, str, bbaVar, (byte) 26));
                }
            }
        } else if (i == ws7.X1) {
            HashMap hashMap2 = this.S1;
            if (hashMap2 != null) {
                bba bbaVar2 = (bba) hashMap2.remove((String) objArr[0]);
                if (bbaVar2 != null) {
                    I0(bbaVar2);
                }
                if (this.S1.isEmpty()) {
                    P0();
                }
            }
        } else if (i == ws7.z0) {
            dpd dpdVar = null;
            if (this.O1 != null) {
                cw6 e0 = cw6.e0(this.a);
                String str2 = this.O1.short_name;
                if (str2 != null) {
                    dpdVar = e0.r0(str2);
                }
                if (dpdVar == null) {
                    dpdVar = e0.q0(this.O1.id);
                }
            }
            if (dpdVar != null && dpdVar != this.L1) {
                this.L1 = dpdVar;
                H0();
            }
            P0();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        this.e2.s(false);
        Runnable runnable = this.l2;
        if (runnable != null) {
            runnable.run();
        }
        if (this.Y1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.Y1, true);
            this.Y1 = 0;
        }
        ws7.e().n(this, ws7.r4);
        if (this.Q1 != null) {
            ArrayList arrayList = this.R1;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    bba bbaVar = (bba) this.R1.get(i);
                    if (!bbaVar.c) {
                        le4.I(this.a).b(bbaVar.a, false);
                    }
                    if (bbaVar.e) {
                        new File(bbaVar.a).delete();
                    }
                }
            }
            ws7.f(this.a).n(this, ws7.W1);
            ws7.f(this.a).n(this, ws7.X1);
        }
        ws7.f(this.a).n(this, ws7.z0);
        ws7.e().k(ws7.m1, 4);
    }

    @Override
    public final void l0() {
        super.l0();
        N0(false);
        try {
            int u0 = ave.u0(ave.b5, this.K0);
            if (this.t0 != null && u0 != this.o2) {
                this.o2 = u0;
                o0(u0);
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void n(Runnable runnable) {
        this.l2 = runnable;
    }

    @Override
    public final void onBackPressed() {
        if (zw2.e().E) {
            zw2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onStart() {
        super.onStart();
        c41.a((FrameLayout) this.b, new pz(this, (byte) 23));
    }

    @Override
    public final void onStop() {
        super.onStop();
        c41.h((FrameLayout) this.b);
    }

    @Override
    public final void show() {
        super.show();
        ws7.e().k(ws7.l1, 4);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A8));
        hashSet.add(Integer.valueOf(ave.C5));
        hashSet.add(Integer.valueOf(ave.z8));
        hashSet.add(Integer.valueOf(ave.y8));
        hashSet.add(Integer.valueOf(ave.sj));
        hashSet.add(Integer.valueOf(ave.f5));
    }

    public final void y0() {
        if (this.L1 != null) {
            dpd x0 = gg7.w1(this.a).x0(this.L1);
            this.L1 = x0;
            if (x0 == null) {
                dismiss();
            }
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0(TextView textView, String str, boolean z) {
        if (z) {
            textView.setText(rf6.M0(2131748877, null));
            bwe.X(textView, ave.q6, this.K0);
            this.j2 = true;
            this.h2 = str;
            return;
        }
        lea leaVar = this.g2;
        if (leaVar != null) {
            pm.r(leaVar);
            this.g2 = null;
            this.h2 = null;
            if (this.i2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.i2, true);
            }
        }
        if (TextUtils.isEmpty(str)) {
            textView.setText(rf6.M0(2131748879, null));
            bwe.X(textView, ave.k5, this.K0);
            return;
        }
        this.j2 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        textView.setText(rf6.M0(2131748879, null));
                        bwe.X(textView, ave.j7, this.K0);
                        return;
                    }
                }
            } else {
                textView.setText(rf6.M0(2131748875, null));
                bwe.X(textView, ave.j7, this.K0);
                return;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 32) {
                textView.setText(rf6.M0(2131748874, null));
                bwe.X(textView, ave.j7, this.K0);
                return;
            }
            textView.setText(rf6.M0(2131748876, null));
            bwe.X(textView, ave.z6, this.K0);
            this.h2 = str;
            lea leaVar2 = new lea(this, str, textView, (byte) 28);
            this.g2 = leaVar2;
            pm.i3(leaVar2, 300L);
            return;
        }
        textView.setText(rf6.M0(2131748873, null));
        bwe.X(textView, ave.j7, this.K0);
    }

    public l7b(Context context, String str, ArrayList arrayList, ArrayList arrayList2) {
        super(1, (wue) null, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new sq((byte) 10);
        this.f2 = new a7b(this);
        D();
        this.G1 = (Activity) context;
        this.Q1 = arrayList;
        this.T1 = str;
        Utilities.e.b(new lea(this, arrayList, arrayList2, (byte) 24));
        E0(context);
    }

    public l7b(Context context, e eVar, q6c q6cVar, dpd dpdVar, i7b i7bVar, wue wueVar) {
        super(1, wueVar, context, false);
        this.B1 = new AnimatorSet[2];
        this.C1 = new View[2];
        this.c2 = true;
        this.e2 = new sq((byte) 10);
        this.f2 = new a7b(this);
        D();
        this.U1 = i7bVar;
        this.O1 = q6cVar;
        this.L1 = dpdVar;
        this.E1 = eVar;
        H0();
        E0(context);
    }
}
