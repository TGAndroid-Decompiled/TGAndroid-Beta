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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getSearchResultsCalendar;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ob1 extends e implements f38 {
    public long H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ag0 L;
    public int M;
    public int N;
    public int O;
    public lt P;
    public r39 Q;
    public yx1 R;
    public ws5 S;
    public int T;
    public int U;
    public ValueAnimator V;
    public final SparseArray W;
    public boolean X;
    public int Y;
    public int Z;
    public db1 a;
    public int a0;
    public ew b;
    public final byte b0;
    public di6 c;
    public boolean c0;
    public final TextPaint d;
    public final int d0;
    public final TextPaint e;
    public final int e0;
    public final TextPaint f;
    public fb1 f0;
    public int g0;
    public TextView h;
    public boolean h0;
    public int i0;
    public mpb j0;
    public fxd k0;
    public int l0;
    public wg0 m0;
    public TextView n;
    public eb1 n0;
    public View o0;
    private Path p0;
    public final y8b q0;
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

    public ob1(int i, int i2, Bundle bundle) {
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
        this.q0 = new y8b();
        this.b0 = i;
        if (i2 != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(i2 * 1000);
            this.d0 = calendar.get(1);
            this.e0 = calendar.get(2);
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(cn.M(2.0f));
    }

    public static hx5 s0(ob1 ob1Var) {
        return ob1Var.parentLayout;
    }

    public static hx5 t0(ob1 ob1Var) {
        return ob1Var.parentLayout;
    }

    public static hx5 u0(ob1 ob1Var) {
        return ob1Var.parentLayout;
    }

    public static hx5 w0(ob1 ob1Var) {
        return ob1Var.parentLayout;
    }

    public static hx5 x0(ob1 ob1Var) {
        return ob1Var.parentLayout;
    }

    public static hx5 y0(ob1 ob1Var) {
        return ob1Var.parentLayout;
    }

    public final void B0() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(m93.f);
        duration.addUpdateListener(new f0(this, (byte) 25));
        duration.addListener(new q01(this, (byte) 2));
        duration.start();
        this.V = duration;
        for (int i = 0; i < this.b.getChildCount(); i++) {
            J0((lb1) this.b.getChildAt(i), true);
        }
        for (int i2 = 0; i2 < this.b.getCachedChildCount(); i2++) {
            lb1 lb1Var = (lb1) this.b.S(i2);
            J0(lb1Var, false);
            int i3 = this.T;
            int i4 = this.U;
            int i5 = lb1.H;
            lb1Var.c(i3, i4);
            lb1Var.b(1.0f);
        }
        for (int i6 = 0; i6 < this.b.getHiddenChildCount(); i6++) {
            lb1 lb1Var2 = (lb1) this.b.Z(i6);
            J0(lb1Var2, false);
            int i7 = this.T;
            int i8 = this.U;
            int i9 = lb1.H;
            lb1Var2.c(i7, i8);
            lb1Var2.b(1.0f);
        }
        for (int i10 = 0; i10 < this.b.getAttachedScrapChildCount(); i10++) {
            lb1 lb1Var3 = (lb1) this.b.R(i10);
            J0(lb1Var3, false);
            int i11 = this.T;
            int i12 = this.U;
            int i13 = lb1.H;
            lb1Var3.c(i11, i12);
            lb1Var3.b(1.0f);
        }
    }

    public final void C0() {
        if (!this.I && !this.X) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
                View childAt = this.b.getChildAt(i2);
                if (childAt instanceof lb1) {
                    lb1 lb1Var = (lb1) childAt;
                    int i3 = (lb1Var.b * 100) + lb1Var.c;
                    if (i3 < i) {
                        i = i3;
                    }
                }
            }
            int i4 = this.a0;
            if ((i4 % 100) + ((i4 / 100) * 12) + 3 >= (i % 100) + ((i / 100) * 12)) {
                F0();
            }
        }
    }

    public final void D0(int i, int i2) {
        int i3;
        if (this.f0 != null) {
            i3 = cn.M(50.0f);
        } else {
            i3 = 0;
        }
        zi0.i(this.b, i, i2, cn.M(42.0f) + a.getCurrentActionBarHeight(), i3);
        fb1 fb1Var = this.f0;
        if (fb1Var != null) {
            fb1Var.setTranslationY((-i2) - cn.M(6.0f));
        }
    }

    public final void E0(TLRPC.TL_error tL_error, TLObject tLObject, Calendar calendar) {
        SparseArray sparseArray;
        long j;
        long j2;
        if (tL_error == null) {
            TLRPC.TL_messages_searchResultsCalendar tL_messages_searchResultsCalendar = (TLRPC.TL_messages_searchResultsCalendar) tLObject;
            int i = 0;
            while (true) {
                int size = tL_messages_searchResultsCalendar.periods.size();
                sparseArray = this.W;
                j = 1000;
                if (i >= size) {
                    break;
                }
                calendar.setTimeInMillis(tL_messages_searchResultsCalendar.periods.get(i).date * 1000);
                int i2 = calendar.get(2) + (calendar.get(1) * 100);
                SparseArray sparseArray2 = (SparseArray) sparseArray.get(i2);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    sparseArray.put(i2, sparseArray2);
                }
                mb1 mb1Var = new mb1();
                mb1Var.a = new fi7(this.currentAccount, tL_messages_searchResultsCalendar.messages.get(i), false, false);
                mb1Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i3 = this.Y + tL_messages_searchResultsCalendar.periods.get(i).count;
                this.Y = i3;
                mb1Var.c = i3;
                int i4 = calendar.get(5) - 1;
                if (sparseArray2.get(i4, null) == null || !((mb1) sparseArray2.get(i4, null)).g) {
                    sparseArray2.put(i4, mb1Var);
                }
                int i5 = this.a0;
                if (i2 < i5 || i5 == 0) {
                    this.a0 = i2;
                }
                i++;
            }
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            int i6 = tL_messages_searchResultsCalendar.min_date;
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
                    mb1 mb1Var2 = new mb1();
                    mb1Var2.g = false;
                    mb1Var2.h = (int) (calendar.getTimeInMillis() / j2);
                    sparseArray3.put(i8, mb1Var2);
                }
                i6 += 86400;
                j = j2;
            }
            this.I = false;
            if (!tL_messages_searchResultsCalendar.messages.isEmpty()) {
                this.Z = ((TLRPC.Message) y50.g(1, tL_messages_searchResultsCalendar.messages)).id;
                this.X = false;
                C0();
            } else {
                this.X = true;
            }
            if (this.c0) {
                this.J = true;
            }
            this.b.invalidate();
            int timeInMillis = ((int) (((calendar.getTimeInMillis() / j2) - tL_messages_searchResultsCalendar.min_date) / 2629800)) + 1;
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

    public final void F0() {
        if (!this.I && !this.X) {
            if (this.j0 != null) {
                I0();
                this.j0.p(100, false);
                this.I = this.j0.k();
                return;
            }
            this.I = true;
            TLMethod_messages_getSearchResultsCalendar tLMethod_messages_getSearchResultsCalendar = new TLMethod_messages_getSearchResultsCalendar();
            byte b = this.b0;
            if (b == 1) {
                tLMethod_messages_getSearchResultsCalendar.filter = new TLRPC.TL_inputMessagesFilterPhotos();
            } else if (b == 2) {
                tLMethod_messages_getSearchResultsCalendar.filter = new TLRPC.TL_inputMessagesFilterVideo();
            } else {
                tLMethod_messages_getSearchResultsCalendar.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
            }
            tLMethod_messages_getSearchResultsCalendar.peer = getMessagesController().m1(this.y);
            if (this.H != 0 && this.y == getUserConfig().e()) {
                tLMethod_messages_getSearchResultsCalendar.saved_peer_id = getMessagesController().m1(this.H);
            }
            tLMethod_messages_getSearchResultsCalendar.offset_id = this.Z;
            Calendar calendar = Calendar.getInstance();
            this.b.setItemAnimator(null);
            getConnectionsManager().sendRequest(tLMethod_messages_getSearchResultsCalendar, new ln(this, calendar, (byte) 9));
        }
    }

    public final void G0() {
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
        int i = l8c.A6;
        this.d.setColor(l8c.v0(null, i, false));
        this.f.setColor(l8c.v0(null, i, false));
        this.L.a(l8c.v0(null, i, false));
    }

    public final void I0() {
        this.I = this.j0.k();
        Calendar calendar = Calendar.getInstance();
        SparseArray sparseArray = this.W;
        sparseArray.clear();
        this.g0 = Integer.MAX_VALUE;
        for (int i = 0; i < this.j0.i.size(); i++) {
            fi7 fi7Var = (fi7) this.j0.i.get(i);
            this.g0 = Math.min(this.g0, fi7Var.k.date);
            calendar.setTimeInMillis(fi7Var.k.date * 1000);
            int i2 = calendar.get(2) + (calendar.get(1) * 100);
            SparseArray sparseArray2 = (SparseArray) sparseArray.get(i2);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                sparseArray.put(i2, sparseArray2);
            }
            int i3 = calendar.get(5) - 1;
            mb1 mb1Var = (mb1) sparseArray2.get(i3);
            if (mb1Var == null) {
                mb1Var = new mb1();
                mb1Var.b = new ArrayList();
            }
            mb1Var.b.add(Integer.valueOf(fi7Var.i1()));
            mb1Var.a = fi7Var;
            mb1Var.h = (int) (calendar.getTimeInMillis() / 1000);
            sparseArray2.put(i3, mb1Var);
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
                mb1 mb1Var2 = new mb1();
                mb1Var2.g = false;
                mb1Var2.h = (int) (calendar.getTimeInMillis() / 1000);
                sparseArray3.put(i7, mb1Var2);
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

    public final void J0(lb1 lb1Var, boolean z) {
        int i;
        int i2;
        if (this.T != 0 && this.U != 0) {
            if (lb1Var.n != null) {
                if (!z) {
                    SparseArray sparseArray = lb1Var.x;
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        lb1Var.a(sparseArray.keyAt(i3), 0, 0, false, false);
                    }
                }
                int i4 = lb1Var.e;
                int i5 = -1;
                int i6 = -1;
                int i7 = 0;
                for (int i8 = 0; i8 < lb1Var.d; i8++) {
                    mb1 mb1Var = (mb1) lb1Var.n.get(i8, null);
                    if (mb1Var != null && (i2 = mb1Var.h) >= this.T && i2 <= this.U) {
                        if (i5 == -1) {
                            i5 = i4;
                        }
                        i6 = i4;
                    }
                    i4++;
                    if (i4 >= 7) {
                        if (i5 != -1 && i6 != -1) {
                            i = i7;
                            lb1Var.a(i, i5, i6, true, z);
                        } else {
                            i = i7;
                            lb1Var.a(i, 0, 0, false, z);
                        }
                        i7 = i + 1;
                        i5 = -1;
                        i6 = -1;
                        i4 = 0;
                    }
                }
                int i9 = i7;
                if (i5 != -1 && i6 != -1) {
                    lb1Var.a(i9, i5, i6, true, z);
                    return;
                } else {
                    lb1Var.a(i9, 0, 0, false, z);
                    return;
                }
            }
            return;
        }
        SparseArray sparseArray2 = lb1Var.x;
        for (int i10 = 0; i10 < sparseArray2.size(); i10++) {
            lb1Var.a(sparseArray2.keyAt(i10), 0, 0, false, z);
        }
    }

    public final void K0() {
        int abs;
        boolean z;
        String M0;
        TextView textView;
        ws5 ws5Var;
        if (!this.h0) {
            this.simpleActionBar.setTitle(xo6.M0(2131752585, null));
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
            M0 = xo6.G(abs, "Days", new Object[0]);
            this.L.c(true, 1.0f);
        } else if (z3) {
            M0 = xo6.M0(2131745213, null);
            this.L.c(true, 1.0f);
        } else {
            M0 = xo6.M0(2131752585, null);
            this.L.c(true, 0.0f);
        }
        String str = M0;
        if (abs > 1) {
            this.n.setText(xo6.a0("ClearHistoryForTheseDays", null, 2131752010, new Object[0]));
        } else if (abs > 0 || this.K) {
            this.n.setText(xo6.a0("ClearHistoryForThisDay", null, 2131752009, new Object[0]));
        }
        fb1 fb1Var = this.f0;
        if (abs <= 0 && !this.K) {
            textView = this.h;
        } else {
            textView = this.n;
        }
        fb1Var.a(textView, true);
        v4b v4bVar = this.simpleActionBar;
        v4bVar.getClass();
        m93 m93Var = m93.h;
        if (!v4bVar.N()) {
            v4bVar.setTitle(str);
        } else {
            v4bVar.c.f(str, z, 150L, m93Var);
        }
        if ((!this.K || abs > 0) && (ws5Var = this.S) != null) {
            ws5Var.f(true);
        }
        if (abs <= 0 && !this.K) {
            if (this.h.getVisibility() == 8) {
                this.h.setAlpha(0.0f);
                this.h.setTranslationY(cn.M(20.0f));
            }
            this.h.setVisibility(0);
            this.h.animate().setListener(null).cancel();
            this.n.animate().setListener(null).cancel();
            this.h.animate().alpha(1.0f).translationY(0.0f).start();
            this.n.animate().alpha(0.0f).translationY(-cn.M(20.0f)).setDuration(150L).setListener(new yp4(this.n)).start();
            this.h.setEnabled(true);
            this.n.setEnabled(false);
            return;
        }
        if (this.n.getVisibility() == 8) {
            this.n.setAlpha(0.0f);
            this.n.setTranslationY(-cn.M(20.0f));
        }
        this.n.setVisibility(0);
        this.h.animate().setListener(null).cancel();
        this.n.animate().setListener(null).cancel();
        this.h.animate().alpha(0.0f).translationY(cn.M(20.0f)).setDuration(150L).setListener(new yp4(this.h)).start();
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
        textPaint.setTextSize(cn.M(16.0f));
        Paint.Align align = Paint.Align.CENTER;
        textPaint.setTextAlign(align);
        TextPaint textPaint2 = this.f;
        textPaint2.setTextSize(cn.M(11.0f));
        textPaint2.setTextAlign(align);
        textPaint2.setTypeface(cn.o());
        TextPaint textPaint3 = this.e;
        textPaint3.setTextSize(cn.M(16.0f));
        textPaint3.setTypeface(cn.o());
        textPaint3.setTextAlign(align);
        db1 db1Var = new db1(this, context);
        this.a = db1Var;
        db1Var.setBackgroundColor(getThemedColor(l8c.U6));
        this.a.addView(this.simpleActionBar);
        this.simpleActionBar.setTitle(xo6.M0(2131752585, null));
        ew ewVar = new ew((byte) 4, context, this);
        this.b = ewVar;
        di6 di6Var = new di6();
        this.c = di6Var;
        ewVar.setLayoutManager(di6Var);
        this.c.j1(true);
        ew ewVar2 = this.b;
        lt ltVar = new lt(this, (byte) 2);
        this.P = ltVar;
        ewVar2.setAdapter(ltVar);
        this.b.l(new x(this, (byte) 13));
        if (this.i0 == 0 && this.h0) {
            z = true;
        } else {
            z = false;
        }
        db1 db1Var2 = this.a;
        ew ewVar3 = this.b;
        if (z) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        db1Var2.addView(ewVar3, mgf.d(-1, -1.0f, 0, 0.0f, 36.0f, 0.0f, f));
        eb1 eb1Var = new eb1(this, context, new String[]{xo6.M0(2131752583, null), xo6.M0(2131752579, null), xo6.M0(2131752578, null), xo6.M0(2131752580, null), xo6.M0(2131752584, null), xo6.M0(2131752582, null), xo6.M0(2131752581, null)}, (byte) 0);
        this.n0 = eb1Var;
        eb1Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        eb1 eb1Var2 = this.n0;
        io0 c = getBaseSimpleGlass().c.c(this.n0, null, false);
        c.q(fie.m(this.resourceProvider));
        c.r(cn.M(9.66f));
        c.s(cn.M(18.0f));
        eb1Var2.setBackground(c);
        this.n0.setTranslationY(zi0.h(0) - cn.M(9.66f));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 16));
        this.fragmentView = this.a;
        Calendar calendar = Calendar.getInstance();
        this.M = calendar.get(1);
        int i = calendar.get(2);
        this.N = i;
        int i2 = this.d0;
        if (i2 != 0) {
            int i3 = ds1.i(this.M, i2, 12, i) - this.e0;
            this.O = i3 + 1;
            this.c.g1(i3, cn.M(120.0f));
        }
        if (this.O < 3) {
            this.O = 3;
        }
        ag0 ag0Var = new ag0(false);
        this.L = ag0Var;
        this.simpleActionBar.setBackButtonDrawable(ag0Var);
        this.L.c(false, 0.0f);
        F0();
        H0();
        textPaint3.setColor(-1);
        if (z) {
            this.f0 = new fb1(this, context);
            TextView textView = new TextView(context);
            this.h = textView;
            textView.setGravity(17);
            this.h.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
            this.h.setSingleLine();
            this.h.setTextSize(1, 15.0f);
            this.h.setTypeface(cn.o());
            this.h.setOnClickListener(new View.OnClickListener(this) {
                public final ob1 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    switch (r2) {
                        case 0:
                            ob1 ob1Var = this.b;
                            ob1Var.K = true;
                            ob1Var.K0();
                            return;
                        default:
                            ob1 ob1Var2 = this.b;
                            int i4 = ob1Var2.r0;
                            if (i4 == 0) {
                                if (ob1Var2.S == null) {
                                    ws5 ws5Var = new ws5(ob1Var2.a.getContext(), 3);
                                    ws5Var.r(true);
                                    ws5Var.h = cn.M(310.0f);
                                    ws5Var.d = 2300L;
                                    ws5Var.a0 = true;
                                    ws5Var.e = true;
                                    ws5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                                    ws5Var.y0 = -cn.M(10.0f);
                                    ob1Var2.S = ws5Var;
                                    ws5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                                    ob1Var2.S.l(ob1Var2.getBaseSimpleGlass().c, null);
                                    ob1Var2.a.addView(ob1Var2.S, mgf.e(-1, 150, 55));
                                    ob1Var2.S.v(xo6.M0(2131745212, null));
                                }
                                ob1Var2.S.A(ob1Var2.f0, true);
                                return;
                            }
                            el.q(ob1Var2, i4, ob1Var2.getMessagesController().a2(Long.valueOf(ob1Var2.y)), null, false, new n4a(ob1Var2, (byte) 15), null);
                            return;
                    }
                }
            });
            this.h.setText(xo6.M0(2131745213, null));
            this.f0.addView(this.h, mgf.e(-2, 38, 17));
            TextView textView2 = new TextView(context);
            this.n = textView2;
            textView2.setGravity(17);
            this.n.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
            this.n.setSingleLine();
            this.n.setTextSize(1, 15.0f);
            this.n.setTypeface(cn.o());
            this.n.setOnClickListener(new View.OnClickListener(this) {
                public final ob1 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    switch (r2) {
                        case 0:
                            ob1 ob1Var = this.b;
                            ob1Var.K = true;
                            ob1Var.K0();
                            return;
                        default:
                            ob1 ob1Var2 = this.b;
                            int i4 = ob1Var2.r0;
                            if (i4 == 0) {
                                if (ob1Var2.S == null) {
                                    ws5 ws5Var = new ws5(ob1Var2.a.getContext(), 3);
                                    ws5Var.r(true);
                                    ws5Var.h = cn.M(310.0f);
                                    ws5Var.d = 2300L;
                                    ws5Var.a0 = true;
                                    ws5Var.e = true;
                                    ws5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                                    ws5Var.y0 = -cn.M(10.0f);
                                    ob1Var2.S = ws5Var;
                                    ws5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                                    ob1Var2.S.l(ob1Var2.getBaseSimpleGlass().c, null);
                                    ob1Var2.a.addView(ob1Var2.S, mgf.e(-1, 150, 55));
                                    ob1Var2.S.v(xo6.M0(2131745212, null));
                                }
                                ob1Var2.S.A(ob1Var2.f0, true);
                                return;
                            }
                            el.q(ob1Var2, i4, ob1Var2.getMessagesController().a2(Long.valueOf(ob1Var2.y)), null, false, new n4a(ob1Var2, (byte) 15), null);
                            return;
                    }
                }
            });
            this.n.setVisibility(8);
            this.f0.addView(this.n, mgf.e(-2, 38, 17));
            this.a.addView(this.f0, mgf.e(-1, 50, 80));
            this.f0.a(this.h, false);
            int M = cn.M(19.0f);
            TextView textView3 = this.h;
            int i4 = l8c.mf;
            n9c.R(textView3, l8c.W(or2.p(l8c.v0(null, i4, false), 51), M, M), null, n9c.g(i4, 51), null);
            TextView textView4 = this.n;
            int i5 = l8c.k7;
            n9c.R(textView4, l8c.W(or2.p(l8c.v0(null, i5, false), 51), M, M), null, n9c.g(i5, 51), null);
            n9c.X(this.h, i4, null);
            n9c.X(this.n, i5, null);
        }
        View view = new View(context);
        this.o0 = view;
        this.a.addView(view, mgf.e(-1, 0, 48));
        this.o0.getLayoutParams().height = cn.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.addView(this.n0, mgf.d(-1, 56.0f, 0, -4.0f, 0.0f, -4.0f, 0.0f));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.G5 && this.j0 == ((mpb) objArr[0])) {
            I0();
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        int i = l8c.a;
        int i2 = l8c.a;
        int i3 = l8c.a;
        return super.getThemeDescriptions();
    }

    @Override
    public final boolean isLightStatusBar() {
        if (or2.h(l8c.v0(null, l8c.X5, true)) > 0.699999988079071d) {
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
                B0();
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
            this.j0 = pq7.v1(this.currentAccount).R1().z(0, -1, this.y, true);
        } else if (i == 3) {
            this.j0 = pq7.v1(this.currentAccount).R1().z(1, -1, this.y, true);
        }
        mpb mpbVar = this.j0;
        if (mpbVar != null) {
            this.k0 = new fxd(this, (byte) 14);
        }
        if (this.y >= 0) {
            this.h0 = true;
        } else {
            this.h0 = false;
        }
        if (mpbVar != null) {
            j38.f(this.currentAccount).b(this, j38.G5);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.j0 != null) {
            j38.f(this.currentAccount).n(this, j38.G5);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0.getLayoutParams().height = cn.M(44.0f) + a.getCurrentActionBarHeight() + i2;
        this.n0.setTranslationY(zi0.h(i2) - cn.M(9.66f));
        D0(i2, i4);
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        if (this.actionBar != null && this.L != null && this.d != null && this.f != null && this.e != null) {
            int v0 = l8c.v0(null, l8c.X5, false);
            int v02 = l8c.v0(null, l8c.A6, false);
            int v03 = l8c.v0(null, l8c.c6, false);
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
        b36 b36Var = this.mSystemInsets;
        D0(b36Var.b, b36Var.d);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
