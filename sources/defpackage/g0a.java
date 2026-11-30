package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class g0a extends FrameLayout implements hq7 {
    public static id I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final trb c;
    public final yz9 d;
    public final ox0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public ll0 w;
    public ol0 x;
    public final Paint y;

    public g0a(Context context, e eVar, int i, long j, trb trbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = trbVar;
        this.E = j;
        l89.n(trbVar);
        yz9 yz9Var = new yz9(this, context, trbVar, (byte) 0);
        this.d = yz9Var;
        yz9Var.setPadding(hl.M(5.66f), 0, hl.M(5.66f), 0);
        yz9Var.setClipToPadding(false);
        e76 e76Var = new e76();
        e76Var.i1(0);
        yz9Var.setLayoutManager(e76Var);
        ox0 ox0Var = new ox0(this, (byte) 9);
        this.e = ox0Var;
        yz9Var.setAdapter(ox0Var);
        yz9Var.setOverScrollMode(2);
        addView(yz9Var, rwe.c(-1.0f, -1));
        yz9Var.setOnItemClickListener(new ro8(this, i, eVar, (byte) 1));
        yz9Var.setOnItemLongClickListener(new an(this, i, eVar, trbVar, (byte) 9));
        lc3 lc3Var = new lc3();
        lc3Var.o(v43.h);
        lc3Var.n(320L);
        yz9Var.setItemAnimator(lc3Var);
        qu6.d0(i).b1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, trb trbVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        SpannableString spannableString;
        int i2;
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = hl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof rqa) && ((rqa) Q.getFragmentView()).Q() > hl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        id[] idVarArr = new id[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String J1 = ef7.s1(i).J1(reaction);
        k89 d = k89.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(hl.M(20.0f));
        if (!TextUtils.isEmpty(d.f)) {
            z2 = z;
            spannableString = bw3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            z2 = z;
            spannableString2.setSpan(new hm(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(J1)) {
            i2 = 2131745601;
        } else {
            i2 = 2131745589;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) xd6.M0(i2, null));
        id idVar = alertDialog$Builder2.a;
        idVar.S = append2;
        final a0a a0aVar = new a0a(context, trbVar);
        a0aVar.setOnEditorActionListener(new b0a(a0aVar, i, reaction, idVarArr, view));
        qu6.d0(i).O(hl.G0(), true);
        a0aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        a0aVar.setText(J1);
        int i3 = xrb.j5;
        vsb.X(a0aVar, i3, trbVar);
        vsb.l(a0aVar, 34, xrb.Oi, trbVar);
        a0aVar.setHintText(xd6.M0(2131745602, null));
        a0aVar.setSingleLine(true);
        a0aVar.setFocusable(true);
        a0aVar.setInputType(16384);
        vsb.F(a0aVar, xrb.k6, xrb.l6, xrb.p7, trbVar);
        a0aVar.setImeOptions(6);
        a0aVar.setBackgroundDrawable(null);
        a0aVar.setPadding(0, 0, hl.M(42.0f), 0);
        LinearLayout i4 = jl9.i(context, 1);
        TextView textView = new TextView(context);
        vsb.X(textView, i3, trbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(xd6.M0(2131745600, null));
        i4.addView(textView, rwe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        i4.addView(a0aVar, rwe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(i4);
        idVar.a = hl.M(292.0f);
        alertDialog$Builder2.j(xd6.M0(2131745666, null), new bf(a0aVar, i, reaction, (byte) 15));
        alertDialog$Builder2.g(xd6.M0(2131752562, null), new bv9((byte) 17));
        if (z2) {
            I = idVar;
            r10 = 0;
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new j41(view, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    a0a a0aVar2 = a0aVar;
                    switch (b) {
                        case 0:
                            a0aVar2.requestFocus();
                            hl.F3(a0aVar2);
                            return;
                        default:
                            a0aVar2.requestFocus();
                            hl.F3(a0aVar2);
                            return;
                    }
                }
            });
            I.q(250L);
        } else {
            r10 = 0;
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new oo8(a0aVar, (byte) 5));
            idVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    a0a a0aVar2 = a0aVar;
                    switch (b) {
                        case 0:
                            a0aVar2.requestFocus();
                            hl.F3(a0aVar2);
                            return;
                        default:
                            a0aVar2.requestFocus();
                            hl.F3(a0aVar2);
                            return;
                    }
                }
            });
            idVarArr[0].show();
        }
        idVarArr[r10].k0 = r10;
        a0aVar.setSelection(a0aVar.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(ll0 ll0Var, ol0 ol0Var) {
        this.w = ll0Var;
        this.x = ol0Var;
        float O = hl.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            jl0 c = ll0Var.c(view, null, false);
            c.q(cyd.o(this.c));
            c.t(hl.M(9.0f), hl.M(15.0f), hl.M(15.0f), hl.M(9.0f));
            c.v(hl.M(5.0f));
            c.r(hl.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.i3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
            }
        } else if (i == lq7.l4) {
            invalidate();
            hl.e0(this.d, new bm0((byte) 12));
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.F < 0.5f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        LinearLayout linearLayout;
        if (view == this.d && (linearLayout = this.f) != null) {
            if (linearLayout.getAlpha() >= 1.0f) {
                return false;
            }
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.f.getAlpha()) * 255.0f), 31);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(k89 k89Var, boolean z) {
        ox0 ox0Var = this.e;
        if (k89Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            ox0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = k89Var.h;
                k89 k89Var2 = ((d0a) arrayList.get(i)).a;
                long j2 = k89Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(k89Var2);
                    }
                    ox0Var.f();
                    this.d.y0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(k89 k89Var);

    public final void g(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            this.H = null;
            valueAnimator.cancel();
        }
        if (z) {
            setVisibility(0);
        }
        float f2 = this.G;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new q79(this, (byte) 12));
        this.H.setInterpolator(v43.h);
        this.H.setDuration(320L);
        this.H.addListener(new jg4((byte) 28, this, z));
        this.H.start();
    }

    public int getCurrentHeight() {
        return (int) (getMeasuredHeight() * this.F);
    }

    public void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        String str;
        int hashCode;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.r;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        int i3 = this.a;
        ef7 s1 = ef7.s1(i3);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i4);
                k89 d = k89.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = H1;
                if (!hashSet.contains(Long.valueOf(d.h)) && (j == 0 || tL_savedReactionTag.count > 0)) {
                    int i5 = tL_savedReactionTag.count;
                    if (i2 != 0) {
                        str = s1.J1(tL_savedReactionTag.reaction);
                    } else {
                        str = tL_savedReactionTag.title;
                    }
                    ?? obj = new Object();
                    obj.a = d;
                    obj.b = i5;
                    obj.c = str;
                    if (str == null) {
                        hashCode = -233;
                    } else {
                        hashCode = str.hashCode();
                    }
                    obj.d = hashCode;
                    i = i4;
                    if (obj.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(obj);
                    hashSet.add(Long.valueOf(d.h));
                } else {
                    i = i4;
                }
                i4 = i + 1;
                H1 = tL_messages_savedReactionsTags;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        ox0 ox0Var = this.e;
        if (z) {
            g18.a(new c0a(this), true).c(ox0Var);
        } else {
            ox0Var.f();
        }
        boolean p = wec.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new cr8(this, (byte) 17));
                this.f.setOrientation(0);
                c3f.b(this.f, 0.03f, 1.25f);
                xz9 xz9Var = new xz9(this, getContext());
                int i6 = xrb.o6;
                trb trbVar = this.c;
                vsb.X(xz9Var, i6, trbVar);
                xz9Var.setTextSize(1, 12.0f);
                xz9Var.setTypeface(hl.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232251).mutate();
                int i7 = xrb.Xc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                gn2 gn2Var = new gn2(0, mutate);
                gn2Var.s = 0.0f;
                gn2Var.r = 0.0f;
                gn2Var.I = 0.94f;
                gn2Var.J = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(gn2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131754374, null));
                xz9Var.setText(spannableStringBuilder);
                xz9Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(9.0f), hl.M(4.0f));
                TextView textView = new TextView(getContext());
                vsb.X(textView, i6, trbVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(hl.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232067).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                gn2 gn2Var2 = new gn2(0, mutate2);
                gn2Var2.I = 0.76f;
                gn2Var2.J = 0.76f;
                gn2Var2.r = -hl.M(1.0f);
                gn2Var2.s = hl.M(1.0f);
                spannableString2.setSpan(gn2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(hl.M(5.66f), hl.M(4.0f), hl.M(9.0f), hl.M(4.0f));
                this.f.addView(xz9Var, rwe.r(-2, -2, 16));
                this.f.addView(textView, rwe.r(-2, -2, 16));
                this.f.setPadding(hl.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, rwe.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
            }
            if (!z) {
                this.f.setVisibility(0);
                this.f.setAlpha(0.0f);
                this.f.animate().alpha(1.0f).start();
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.f;
        if (linearLayout2 != null) {
            if (z) {
                linearLayout2.animate().alpha(0.0f).withEndAction(new j99(this, (byte) 29)).start();
                return;
            }
            linearLayout2.setAlpha(1.0f);
            this.f.setVisibility(0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        lq7.f(i).b(this, lq7.i3);
        lq7.f(i).b(this, lq7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        lq7.f(i).n(this, lq7.i3);
        lq7.f(i).n(this, lq7.l4);
    }

    public void setShown(float f) {
        this.F = f;
        yz9 yz9Var = this.d;
        yz9Var.setPivotX(yz9Var.getWidth() / 2.0f);
        yz9Var.setPivotY(0.0f);
        yz9Var.setScaleX(hl.S1(0.8f, 1.0f, f));
        yz9Var.setScaleY(hl.S1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
