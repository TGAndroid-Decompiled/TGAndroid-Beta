package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class q91 extends e implements ss7 {
    public long H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ze0 L;
    public int M;
    public int N;
    public int O;
    public xs P;
    public g88 Q;
    public wu1 R;
    public wj5 S;
    public int T;
    public int U;
    public ValueAnimator V;
    public final SparseArray W;
    public boolean X;
    public int Y;
    public int Z;
    public h91 a;
    public int a0;
    public pv b;
    public final byte b0;
    public l86 c;
    public boolean c0;
    public final TextPaint d;
    public final int d0;
    public final TextPaint e;
    public final int e0;
    public final TextPaint f;
    public b10 f0;
    public int g0;
    public TextView h;
    public boolean h0;
    public int i0;
    public l8b j0;
    public jt2 k0;
    public int l0;
    public uf0 m0;
    public TextView n;
    public i91 n0;
    public View o0;
    private Path p0;
    public final ssa q0;
    public final Paint r;
    public int r0;
    public final Paint s;
    public boolean s0;
    public int t0;
    public int u0;
    public int v0;
    public wb w;
    public final Paint x;
    public long y;

    public q91(int i, int i2, Bundle bundle) {
        super(bundle);
        this.d = new TextPaint(1);
        this.e = new TextPaint(1);
        this.f = new TextPaint(1);
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.x = new Paint(1);
        this.W = new SparseArray();
        this.Y = 0;
        this.p0 = new Path();
        this.q0 = new ssa();
        this.b0 = i;
        if (i2 != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(i2 * 1000);
            this.d0 = calendar.get(1);
            this.e0 = calendar.get(2);
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(pm.M(2.0f));
    }

    public final void A0() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(t43.f);
        duration.addUpdateListener(new f0(this, (byte) 25));
        duration.addListener(new hz0(this, (byte) 1));
        duration.start();
        this.V = duration;
        for (int i = 0; i < this.b.getChildCount(); i++) {
            J0((n91) this.b.getChildAt(i), true);
        }
        for (int i2 = 0; i2 < this.b.getCachedChildCount(); i2++) {
            n91 n91Var = (n91) this.b.S(i2);
            J0(n91Var, false);
            int i3 = this.T;
            int i4 = this.U;
            int i5 = n91.H;
            n91Var.c(i3, i4);
            n91Var.b(1.0f);
        }
        for (int i6 = 0; i6 < this.b.getHiddenChildCount(); i6++) {
            n91 n91Var2 = (n91) this.b.Z(i6);
            J0(n91Var2, false);
            int i7 = this.T;
            int i8 = this.U;
            int i9 = n91.H;
            n91Var2.c(i7, i8);
            n91Var2.b(1.0f);
        }
        for (int i10 = 0; i10 < this.b.getAttachedScrapChildCount(); i10++) {
            n91 n91Var3 = (n91) this.b.R(i10);
            J0(n91Var3, false);
            int i11 = this.T;
            int i12 = this.U;
            int i13 = n91.H;
            n91Var3.c(i11, i12);
            n91Var3.b(1.0f);
        }
    }

    public final void B0() {
        if (!this.I && !this.X) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
                View childAt = this.b.getChildAt(i2);
                if (childAt instanceof n91) {
                    n91 n91Var = (n91) childAt;
                    int i3 = (n91Var.b * 100) + n91Var.c;
                    if (i3 < i) {
                        i = i3;
                    }
                }
            }
            int i4 = this.a0;
            if ((i4 % 100) + ((i4 / 100) * 12) + 3 >= (i % 100) + ((i / 100) * 12)) {
                E0();
            }
        }
    }

    public final void C0(int i, int i2) {
        int i3;
        if (this.f0 != null) {
            i3 = pm.M(50.0f);
        } else {
            i3 = 0;
        }
        xh0.i(this.b, i, i2, pm.M(42.0f) + a.getCurrentActionBarHeight(), i3);
        b10 b10Var = this.f0;
        if (b10Var != null) {
            b10Var.setTranslationY((-i2) - pm.M(6.0f));
        }
    }

    public final void D0(jxb jxbVar, TLObject tLObject, Calendar calendar) {
        SparseArray sparseArray;
        long j;
        long j2;
        if (jxbVar == null) {
            vod vodVar = (vod) tLObject;
            int i = 0;
            while (true) {
                int size = vodVar.periods.size();
                sparseArray = this.W;
                j = 1000;
                if (i >= size) {
                    break;
                }
                calendar.setTimeInMillis(vodVar.periods.get(i).date * 1000);
                int i2 = calendar.get(2) + (calendar.get(1) * 100);
                SparseArray sparseArray2 = (SparseArray) sparseArray.get(i2);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    sparseArray.put(i2, sparseArray2);
                }
                o91 o91Var = new o91();
                o91Var.a = new z77(this.currentAccount, vodVar.messages.get(i), false, false);
                o91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i3 = this.Y + vodVar.periods.get(i).count;
                this.Y = i3;
                o91Var.c = i3;
                int i4 = calendar.get(5) - 1;
                if (sparseArray2.get(i4, null) == null || !((o91) sparseArray2.get(i4, null)).g) {
                    sparseArray2.put(i4, o91Var);
                }
                int i5 = this.a0;
                if (i2 < i5 || i5 == 0) {
                    this.a0 = i2;
                }
                i++;
            }
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            int i6 = vodVar.min_date;
            this.g0 = i6;
            while (true) {
                calendar.setTimeInMillis(i6 * j);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                j2 = j;
                if (calendar.getTimeInMillis() / j > currentTimeMillis) {
                    break;
                }
                int i7 = calendar.get(2) + (calendar.get(1) * 100);
                SparseArray sparseArray3 = (SparseArray) sparseArray.get(i7);
                if (sparseArray3 == null) {
                    sparseArray3 = new SparseArray();
                    sparseArray.put(i7, sparseArray3);
                }
                int i8 = calendar.get(5) - 1;
                if (sparseArray3.get(i8, null) == null) {
                    o91 o91Var2 = new o91();
                    o91Var2.g = false;
                    o91Var2.h = (int) (calendar.getTimeInMillis() / j2);
                    sparseArray3.put(i8, o91Var2);
                }
                i6 += 86400;
                j = j2;
            }
            this.I = false;
            if (!vodVar.messages.isEmpty()) {
                this.Z = ((fac) c50.g(1, vodVar.messages)).id;
                this.X = false;
                B0();
            } else {
                this.X = true;
            }
            if (this.c0) {
                this.J = true;
            }
            this.b.invalidate();
            int timeInMillis = ((int) (((calendar.getTimeInMillis() / j2) - vodVar.min_date) / 2629800)) + 1;
            this.P.m(0, this.O);
            int i9 = this.O;
            if (timeInMillis > i9) {
                this.P.p(i9 + 1, timeInMillis);
                this.O = timeInMillis;
            }
            if (this.X) {
                resumeDelayedFragmentAnimation();
            }
        }
    }

    public final void E0() {
        if (!this.I && !this.X) {
            if (this.j0 != null) {
                I0();
                this.j0.p(100, false);
                this.I = this.j0.k();
                return;
            }
            this.I = true;
            ?? tLMethod = new TLMethod();
            byte b = this.b0;
            if (b == 1) {
                tLMethod.filter = new TLObject();
            } else if (b == 2) {
                tLMethod.filter = new TLObject();
            } else {
                tLMethod.filter = new TLObject();
            }
            tLMethod.peer = getMessagesController().n1(this.y);
            if (this.H != 0 && this.y == getUserConfig().e()) {
                tLMethod.saved_peer_id = getMessagesController().n1(this.H);
            }
            tLMethod.offset_id = this.Z;
            Calendar calendar = Calendar.getInstance();
            this.b.setItemAnimator(null);
            getConnectionsManager().sendRequest(tLMethod, new ym(this, calendar, (byte) 9));
        }
    }

    public final void F0() {
        if (this.w == null) {
            return;
        }
        int measuredWidth = (int) (this.parentLayout.getView().getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (this.parentLayout.getView().getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        this.parentLayout.getView().draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / 180));
        this.w.setBackground(new BitmapDrawable(createBitmap));
        this.w.setAlpha(0.0f);
        this.w.setVisibility(0);
    }

    public final void H0() {
        this.e.setColor(-1);
        int i = ave.A6;
        this.d.setColor(ave.v0(null, i, false));
        this.f.setColor(ave.v0(null, i, false));
        this.L.a(ave.v0(null, i, false));
    }

    public final void I0() {
        this.I = this.j0.k();
        Calendar calendar = Calendar.getInstance();
        SparseArray sparseArray = this.W;
        sparseArray.clear();
        this.g0 = Integer.MAX_VALUE;
        for (int i = 0; i < this.j0.i.size(); i++) {
            z77 z77Var = (z77) this.j0.i.get(i);
            this.g0 = Math.min(this.g0, z77Var.k.date);
            calendar.setTimeInMillis(z77Var.k.date * 1000);
            int i2 = calendar.get(2) + (calendar.get(1) * 100);
            SparseArray sparseArray2 = (SparseArray) sparseArray.get(i2);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                sparseArray.put(i2, sparseArray2);
            }
            int i3 = calendar.get(5) - 1;
            o91 o91Var = (o91) sparseArray2.get(i3);
            if (o91Var == null) {
                o91Var = new o91();
                o91Var.b = new ArrayList();
            }
            o91Var.b.add(Integer.valueOf(z77Var.j1()));
            o91Var.a = z77Var;
            o91Var.h = (int) (calendar.getTimeInMillis() / 1000);
            sparseArray2.put(i3, o91Var);
            int i4 = this.a0;
            if (i2 < i4 || i4 == 0) {
                this.a0 = i2;
            }
        }
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        for (int i5 = this.g0; i5 < currentTimeMillis; i5 += 86400) {
            calendar.setTimeInMillis(i5 * 1000);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i6 = calendar.get(2) + (calendar.get(1) * 100);
            SparseArray sparseArray3 = (SparseArray) sparseArray.get(i6);
            if (sparseArray3 == null) {
                sparseArray3 = new SparseArray();
                sparseArray.put(i6, sparseArray3);
            }
            int i7 = calendar.get(5) - 1;
            if (sparseArray3.get(i7, null) == null) {
                o91 o91Var2 = new o91();
                o91Var2.g = false;
                o91Var2.h = (int) (calendar.getTimeInMillis() / 1000);
                sparseArray3.put(i7, o91Var2);
            }
        }
        this.X = this.j0.r;
        if (this.c0) {
            this.J = true;
        }
        this.b.invalidate();
        int timeInMillis = ((int) (((calendar.getTimeInMillis() / 1000) - this.g0) / 2629800)) + 1;
        this.P.m(0, this.O);
        int i8 = this.O;
        if (timeInMillis > i8) {
            this.P.p(i8 + 1, timeInMillis);
            this.O = timeInMillis;
        }
        if (this.X) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void J0(n91 n91Var, boolean z) {
        int i;
        int i2;
        if (this.T != 0 && this.U != 0) {
            if (n91Var.n != null) {
                if (!z) {
                    SparseArray sparseArray = n91Var.x;
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        n91Var.a(sparseArray.keyAt(i3), 0, 0, false, false);
                    }
                }
                int i4 = n91Var.e;
                int i5 = -1;
                int i6 = -1;
                int i7 = 0;
                for (int i8 = 0; i8 < n91Var.d; i8++) {
                    o91 o91Var = (o91) n91Var.n.get(i8, null);
                    if (o91Var != null && (i2 = o91Var.h) >= this.T && i2 <= this.U) {
                        if (i5 == -1) {
                            i5 = i4;
                        }
                        i6 = i4;
                    }
                    i4++;
                    if (i4 >= 7) {
                        if (i5 != -1 && i6 != -1) {
                            i = i7;
                            n91Var.a(i, i5, i6, true, z);
                        } else {
                            i = i7;
                            n91Var.a(i, 0, 0, false, z);
                        }
                        i7 = i + 1;
                        i5 = -1;
                        i6 = -1;
                        i4 = 0;
                    }
                }
                int i9 = i7;
                if (i5 != -1 && i6 != -1) {
                    n91Var.a(i9, i5, i6, true, z);
                    return;
                } else {
                    n91Var.a(i9, 0, 0, false, z);
                    return;
                }
            }
            return;
        }
        SparseArray sparseArray2 = n91Var.x;
        for (int i10 = 0; i10 < sparseArray2.size(); i10++) {
            n91Var.a(sparseArray2.keyAt(i10), 0, 0, false, z);
        }
    }

    public final void K0() {
        int abs;
        boolean z;
        String M0;
        TextView textView;
        wj5 wj5Var;
        if (!this.h0) {
            this.simpleActionBar.setTitle(rf6.M0(2131752585, null));
            this.L.c(true, 0.0f);
            return;
        }
        int i = this.T;
        int i2 = this.U;
        if (i == i2 && i == 0) {
            abs = 0;
        } else {
            abs = (Math.abs(i - i2) / 86400) + 1;
        }
        boolean z2 = this.s0;
        int i3 = this.r0;
        if (abs == i3 && z2 == this.K) {
            return;
        }
        if (i3 > abs) {
            z = true;
        } else {
            z = false;
        }
        this.r0 = abs;
        boolean z3 = this.K;
        this.s0 = z3;
        float f = 1.0f;
        if (abs > 0) {
            M0 = rf6.G(abs, "Days", new Object[0]);
            this.L.c(true, 1.0f);
        } else if (z3) {
            M0 = rf6.M0(2131745183, null);
            this.L.c(true, 1.0f);
        } else {
            M0 = rf6.M0(2131752585, null);
            this.L.c(true, 0.0f);
        }
        String str = M0;
        if (abs > 1) {
            this.n.setText(rf6.a0("ClearHistoryForTheseDays", null, 2131752010, new Object[0]));
        } else if (abs > 0 || this.K) {
            this.n.setText(rf6.a0("ClearHistoryForThisDay", null, 2131752009, new Object[0]));
        }
        b10 b10Var = this.f0;
        if (abs <= 0 && !this.K) {
            textView = this.h;
        } else {
            textView = this.n;
        }
        b10Var.a(textView, true);
        poa poaVar = this.simpleActionBar;
        poaVar.getClass();
        t43 t43Var = t43.h;
        if (!poaVar.N()) {
            poaVar.setTitle(str);
        } else {
            poaVar.c.f(str, z, 150L, t43Var);
        }
        if ((!this.K || abs > 0) && (wj5Var = this.S) != null) {
            wj5Var.f(true);
        }
        if (abs <= 0 && !this.K) {
            if (this.h.getVisibility() == 8) {
                this.h.setAlpha(0.0f);
                this.h.setTranslationY(pm.M(20.0f));
            }
            this.h.setVisibility(0);
            this.h.animate().setListener(null).cancel();
            this.n.animate().setListener(null).cancel();
            this.h.animate().alpha(1.0f).translationY(0.0f).start();
            this.n.animate().alpha(0.0f).translationY(-pm.M(20.0f)).setDuration(150L).setListener(new ij4(this.n)).start();
            this.h.setEnabled(true);
            this.n.setEnabled(false);
            return;
        }
        if (this.n.getVisibility() == 8) {
            this.n.setAlpha(0.0f);
            this.n.setTranslationY(-pm.M(20.0f));
        }
        this.n.setVisibility(0);
        this.h.animate().setListener(null).cancel();
        this.n.animate().setListener(null).cancel();
        this.h.animate().alpha(0.0f).translationY(pm.M(20.0f)).setDuration(150L).setListener(new ij4(this.h)).start();
        ViewPropertyAnimator animate = this.n.animate();
        if (abs == 0) {
            f = 0.5f;
        }
        animate.alpha(f).translationY(0.0f).start();
        this.h.setEnabled(false);
        this.n.setEnabled(true);
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        float f;
        TextPaint textPaint = this.d;
        textPaint.setTextSize(pm.M(16.0f));
        Paint.Align align = Paint.Align.CENTER;
        textPaint.setTextAlign(align);
        TextPaint textPaint2 = this.f;
        textPaint2.setTextSize(pm.M(11.0f));
        textPaint2.setTextAlign(align);
        textPaint2.setTypeface(pm.o());
        TextPaint textPaint3 = this.e;
        textPaint3.setTextSize(pm.M(16.0f));
        textPaint3.setTypeface(pm.o());
        textPaint3.setTextAlign(align);
        h91 h91Var = new h91(this, context);
        this.a = h91Var;
        h91Var.setBackgroundColor(getThemedColor(ave.U6));
        this.a.addView(this.simpleActionBar);
        this.simpleActionBar.setTitle(rf6.M0(2131752585, null));
        pv pvVar = new pv((byte) 4, context, this);
        this.b = pvVar;
        l86 l86Var = new l86();
        this.c = l86Var;
        pvVar.setLayoutManager(l86Var);
        this.c.j1(true);
        pv pvVar2 = this.b;
        xs xsVar = new xs(this, (byte) 3);
        this.P = xsVar;
        pvVar2.setAdapter(xsVar);
        this.b.l(new x(this, (byte) 13));
        if (this.i0 == 0 && this.h0) {
            z = true;
        } else {
            z = false;
        }
        h91 h91Var2 = this.a;
        pv pvVar3 = this.b;
        if (z) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        h91Var2.addView(pvVar3, g2i.d(-1, -1.0f, 0, 0.0f, 36.0f, 0.0f, f));
        i91 i91Var = new i91(this, context, new String[]{rf6.M0(2131752583, null), rf6.M0(2131752579, null), rf6.M0(2131752578, null), rf6.M0(2131752580, null), rf6.M0(2131752584, null), rf6.M0(2131752582, null), rf6.M0(2131752581, null)}, (byte) 0);
        this.n0 = i91Var;
        i91Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        i91 i91Var2 = this.n0;
        cn0 c = getBaseSimpleGlass().c.c(this.n0, null, false);
        c.q(u3h.m(this.resourceProvider));
        c.r(pm.M(9.66f));
        c.s(pm.M(18.0f));
        i91Var2.setBackground(c);
        this.n0.setTranslationY(xh0.h(0) - pm.M(9.66f));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 16));
        this.fragmentView = this.a;
        Calendar calendar = Calendar.getInstance();
        this.M = calendar.get(1);
        int i = calendar.get(2);
        this.N = i;
        int i2 = this.d0;
        if (i2 != 0) {
            int i3 = vp1.i(this.M, i2, 12, i) - this.e0;
            this.O = i3 + 1;
            this.c.g1(i3, pm.M(120.0f));
        }
        if (this.O < 3) {
            this.O = 3;
        }
        ze0 ze0Var = new ze0(false);
        this.L = ze0Var;
        this.simpleActionBar.setBackButtonDrawable(ze0Var);
        this.L.c(false, 0.0f);
        E0();
        H0();
        textPaint3.setColor(-1);
        if (z) {
            this.f0 = new b10(this, context);
            TextView textView = new TextView(context);
            this.h = textView;
            textView.setGravity(17);
            this.h.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
            this.h.setSingleLine();
            this.h.setTextSize(1, 15.0f);
            this.h.setTypeface(pm.o());
            this.h.setOnClickListener(new View.OnClickListener(this) {
                public final q91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    switch (r2) {
                        case 0:
                            q91 q91Var = this.b;
                            q91Var.K = true;
                            q91Var.K0();
                            return;
                        default:
                            q91 q91Var2 = this.b;
                            int i4 = q91Var2.r0;
                            if (i4 == 0) {
                                if (q91Var2.S == null) {
                                    wj5 wj5Var = new wj5(q91Var2.a.getContext(), 3);
                                    wj5Var.r(true);
                                    wj5Var.h = pm.M(310.0f);
                                    wj5Var.d = 2300L;
                                    wj5Var.a0 = true;
                                    wj5Var.e = true;
                                    wj5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                                    wj5Var.y0 = -pm.M(10.0f);
                                    q91Var2.S = wj5Var;
                                    wj5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                                    q91Var2.S.l(q91Var2.getBaseSimpleGlass().c, null);
                                    q91Var2.a.addView(q91Var2.S, g2i.e(-1, 150, 55));
                                    q91Var2.S.v(rf6.M0(2131745182, null));
                                }
                                q91Var2.S.A(q91Var2.f0, true);
                                return;
                            }
                            sk.q(q91Var2, i4, q91Var2.getMessagesController().b2(Long.valueOf(q91Var2.y)), null, false, new tm6(q91Var2, (byte) 12), null);
                            return;
                    }
                }
            });
            this.h.setText(rf6.M0(2131745183, null));
            this.f0.addView(this.h, g2i.e(-2, 38, 17));
            TextView textView2 = new TextView(context);
            this.n = textView2;
            textView2.setGravity(17);
            this.n.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
            this.n.setSingleLine();
            this.n.setTextSize(1, 15.0f);
            this.n.setTypeface(pm.o());
            this.n.setOnClickListener(new View.OnClickListener(this) {
                public final q91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    switch (r2) {
                        case 0:
                            q91 q91Var = this.b;
                            q91Var.K = true;
                            q91Var.K0();
                            return;
                        default:
                            q91 q91Var2 = this.b;
                            int i4 = q91Var2.r0;
                            if (i4 == 0) {
                                if (q91Var2.S == null) {
                                    wj5 wj5Var = new wj5(q91Var2.a.getContext(), 3);
                                    wj5Var.r(true);
                                    wj5Var.h = pm.M(310.0f);
                                    wj5Var.d = 2300L;
                                    wj5Var.a0 = true;
                                    wj5Var.e = true;
                                    wj5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                                    wj5Var.y0 = -pm.M(10.0f);
                                    q91Var2.S = wj5Var;
                                    wj5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                                    q91Var2.S.l(q91Var2.getBaseSimpleGlass().c, null);
                                    q91Var2.a.addView(q91Var2.S, g2i.e(-1, 150, 55));
                                    q91Var2.S.v(rf6.M0(2131745182, null));
                                }
                                q91Var2.S.A(q91Var2.f0, true);
                                return;
                            }
                            sk.q(q91Var2, i4, q91Var2.getMessagesController().b2(Long.valueOf(q91Var2.y)), null, false, new tm6(q91Var2, (byte) 12), null);
                            return;
                    }
                }
            });
            this.n.setVisibility(8);
            this.f0.addView(this.n, g2i.e(-2, 38, 17));
            this.a.addView(this.f0, g2i.e(-1, 50, 80));
            this.f0.a(this.h, false);
            int M = pm.M(19.0f);
            TextView textView3 = this.h;
            int i4 = ave.mf;
            bwe.R(textView3, ave.W(en2.p(ave.v0(null, i4, false), 51), M, M), null, bwe.g(i4, 51), null);
            TextView textView4 = this.n;
            int i5 = ave.k7;
            bwe.R(textView4, ave.W(en2.p(ave.v0(null, i5, false), 51), M, M), null, bwe.g(i5, 51), null);
            bwe.X(this.h, i4, null);
            bwe.X(this.n, i5, null);
        }
        View view = new View(context);
        this.o0 = view;
        this.a.addView(view, g2i.e(-1, 0, 48));
        this.o0.getLayoutParams().height = pm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.addView(this.n0, g2i.d(-1, 56.0f, 0, -4.0f, 0.0f, -4.0f, 0.0f));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.G5 && this.j0 == ((l8b) objArr[0])) {
            I0();
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        int i = ave.a;
        int i2 = ave.a;
        int i3 = ave.a;
        return super.getThemeDescriptions();
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(ave.v0(null, ave.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.K) {
            if (z) {
                this.K = false;
                this.U = 0;
                this.T = 0;
                K0();
                A0();
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        this.y = getArguments().getLong("dialog_id");
        this.H = getArguments().getLong("topic_id");
        int i = getArguments().getInt("type");
        this.i0 = i;
        if (i == 2) {
            this.j0 = gg7.w1(this.currentAccount).S1().z(0, -1, this.y, true);
        } else if (i == 3) {
            this.j0 = gg7.w1(this.currentAccount).S1().z(1, -1, this.y, true);
        }
        l8b l8bVar = this.j0;
        if (l8bVar != null) {
            this.k0 = new jt2(this, (byte) 15);
        }
        if (this.y >= 0) {
            this.h0 = true;
        } else {
            this.h0 = false;
        }
        if (l8bVar != null) {
            ws7.f(this.currentAccount).b(this, ws7.G5);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.j0 != null) {
            ws7.f(this.currentAccount).n(this, ws7.G5);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0.getLayoutParams().height = pm.M(44.0f) + a.getCurrentActionBarHeight() + i2;
        this.n0.setTranslationY(xh0.h(i2) - pm.M(9.66f));
        C0(i2, i4);
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        if (this.actionBar != null && this.L != null && this.d != null && this.f != null && this.e != null) {
            int v0 = ave.v0(null, ave.X5, false);
            int v02 = ave.v0(null, ave.A6, false);
            int v03 = ave.v0(null, ave.c6, false);
            if (v0 != this.t0 || v02 != this.u0 || v03 != this.v0) {
                this.t0 = v0;
                this.u0 = v02;
                this.v0 = v03;
                H0();
            }
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        if (z && (wbVar = this.w) != null && wbVar.getVisibility() == 0) {
            this.w.setVisibility(8);
            this.w.setBackground(null);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.w;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            wb wbVar2 = this.w;
            if (z) {
                wbVar2.setAlpha(1.0f - f);
            } else {
                wbVar2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.c0 = true;
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        this.o0.setBackground(this.simpleActionBar.getBackground());
        this.simpleActionBar.setBackground(null);
        ut5 ut5Var = this.mSystemInsets;
        C0(ut5Var.b, ut5Var.d);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
