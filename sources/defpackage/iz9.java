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
public abstract class iz9 extends FrameLayout implements kp7 {
    public static ie I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final wqb c;
    public final az9 d;
    public final ny0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public lm0 w;
    public om0 x;
    public final Paint y;

    public iz9(Context context, e eVar, int i, long j, wqb wqbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = wqbVar;
        this.E = j;
        m79.n(wqbVar);
        az9 az9Var = new az9(this, context, wqbVar, (byte) 0);
        this.d = az9Var;
        az9Var.setPadding(hm.L(5.66f), 0, hm.L(5.66f), 0);
        az9Var.setClipToPadding(false);
        v66 v66Var = new v66();
        v66Var.i1(0);
        az9Var.setLayoutManager(v66Var);
        ny0 ny0Var = new ny0(this, (byte) 9);
        this.e = ny0Var;
        az9Var.setAdapter(ny0Var);
        az9Var.setOverScrollMode(2);
        addView(az9Var, dve.c(-1.0f, -1));
        az9Var.setOnItemClickListener(new rn8(this, i, eVar, (byte) 1));
        az9Var.setOnItemLongClickListener(new ao(this, i, eVar, wqbVar, (byte) 9));
        hd3 hd3Var = new hd3();
        hd3Var.o(r53.h);
        hd3Var.n(320L);
        az9Var.setItemAnimator(hd3Var);
        iu6.d0(i).b1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, wqb wqbVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        SpannableString spannableString;
        int i2;
        e Q = LaunchActivity.Q();
        Activity W = hm.W(context);
        if (W != null) {
            view = W.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof rpa) && ((rpa) Q.getFragmentView()).Q() > hm.L(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ie[] ieVarArr = new ie[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String K1 = ye7.t1(i).K1(reaction);
        l79 d = l79.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(hm.L(20.0f));
        if (!TextUtils.isEmpty(d.f)) {
            spannableString = uw3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new hn(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(K1)) {
            i2 = 2131745577;
        } else {
            i2 = 2131745565;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) nd6.M0(i2, null));
        ie ieVar = alertDialog$Builder2.a;
        ieVar.S = append2;
        final cz9 cz9Var = new cz9(context, wqbVar);
        cz9Var.setOnEditorActionListener(new dz9(cz9Var, i, reaction, ieVarArr, view));
        iu6.d0(i).O(hm.F0(), true);
        cz9Var.setTextSize(1, 18.0f);
        if (K1 == null) {
            K1 = "";
        }
        cz9Var.setText(K1);
        int i3 = brb.j5;
        asb.X(cz9Var, i3, wqbVar);
        asb.l(cz9Var, 34, brb.Oi, wqbVar);
        cz9Var.setHintText(nd6.M0(2131745578, null));
        cz9Var.setSingleLine(true);
        cz9Var.setFocusable(true);
        cz9Var.setInputType(16384);
        asb.F(cz9Var, brb.k6, brb.l6, brb.p7, wqbVar);
        cz9Var.setImeOptions(6);
        cz9Var.setBackgroundDrawable(null);
        cz9Var.setPadding(0, 0, hm.L(42.0f), 0);
        LinearLayout j = mk9.j(context, 1);
        TextView textView = new TextView(context);
        asb.X(textView, i3, wqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(nd6.M0(2131745576, null));
        j.addView(textView, dve.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(cz9Var, dve.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(j);
        ieVar.a = hm.L(292.0f);
        alertDialog$Builder2.j(nd6.M0(2131745642, null), new cg(cz9Var, i, reaction, (byte) 15));
        alertDialog$Builder2.g(nd6.M0(2131752538, null), new ou9((byte) 12));
        if (z) {
            I = ieVar;
            ieVarArr[0] = ieVar;
            ieVar.setOnDismissListener(new i51(view, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    cz9 cz9Var2 = cz9Var;
                    switch (b) {
                        case 0:
                            cz9Var2.requestFocus();
                            hm.E3(cz9Var2);
                            return;
                        default:
                            cz9Var2.requestFocus();
                            hm.E3(cz9Var2);
                            return;
                    }
                }
            });
            I.q(250L);
        } else {
            ieVarArr[0] = ieVar;
            ieVar.setOnDismissListener(new pn8(cz9Var, (byte) 5));
            ieVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    cz9 cz9Var2 = cz9Var;
                    switch (b) {
                        case 0:
                            cz9Var2.requestFocus();
                            hm.E3(cz9Var2);
                            return;
                        default:
                            cz9Var2.requestFocus();
                            hm.E3(cz9Var2);
                            return;
                    }
                }
            });
            ieVarArr[0].show();
        }
        ieVarArr[0].k0 = false;
        cz9Var.setSelection(cz9Var.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(lm0 lm0Var, om0 om0Var) {
        this.w = lm0Var;
        this.x = om0Var;
        float N = hm.N(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(N);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            jm0 c = lm0Var.c(view, null, false);
            c.q(swd.o(this.c));
            c.t(hm.L(9.0f), hm.L(15.0f), hm.L(15.0f), hm.L(9.0f));
            c.v(hm.L(5.0f));
            c.r(hm.L(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.i3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
            }
        } else if (i == op7.l4) {
            invalidate();
            hm.d0(this.d, new bn0((byte) 12));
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

    public final void e(l79 l79Var, boolean z) {
        ny0 ny0Var = this.e;
        if (l79Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            ny0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = l79Var.h;
                l79 l79Var2 = ((fz9) arrayList.get(i)).a;
                long j2 = l79Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(l79Var2);
                    }
                    ny0Var.f();
                    this.d.x0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(l79 l79Var);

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
        ofFloat.addUpdateListener(new o69(this, (byte) 14));
        this.H.setInterpolator(r53.h);
        this.H.setDuration(320L);
        this.H.addListener(new kg4((byte) 28, this, z));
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
        ye7 t1 = ye7.t1(i3);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags I1 = t1.I1(j, false);
        if (I1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < I1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = I1.tags.get(i4);
                l79 d = l79.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = I1;
                if (!hashSet.contains(Long.valueOf(d.h)) && (j == 0 || tL_savedReactionTag.count > 0)) {
                    int i5 = tL_savedReactionTag.count;
                    if (i2 != 0) {
                        str = t1.K1(tL_savedReactionTag.reaction);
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
                I1 = tL_messages_savedReactionsTags;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        ny0 ny0Var = this.e;
        if (z) {
            l08.a(new ez9(this), true).c(ny0Var);
        } else {
            ny0Var.f();
        }
        boolean p = aec.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new uo8(this, (byte) 20));
                this.f.setOrientation(0);
                s1f.b(this.f, 0.03f, 1.25f);
                zy9 zy9Var = new zy9(this, getContext());
                int i6 = brb.o6;
                wqb wqbVar = this.c;
                asb.X(zy9Var, i6, wqbVar);
                zy9Var.setTextSize(1, 12.0f);
                zy9Var.setTypeface(hm.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232249).mutate();
                int i7 = brb.Xc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                do2 do2Var = new do2(0, mutate);
                do2Var.s = 0.0f;
                do2Var.r = 0.0f;
                do2Var.I = 0.94f;
                do2Var.J = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(do2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131754374, null));
                zy9Var.setText(spannableStringBuilder);
                zy9Var.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(9.0f), hm.L(4.0f));
                TextView textView = new TextView(getContext());
                asb.X(textView, i6, wqbVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(hm.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232065).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                do2 do2Var2 = new do2(0, mutate2);
                do2Var2.I = 0.76f;
                do2Var2.J = 0.76f;
                do2Var2.r = -hm.L(1.0f);
                do2Var2.s = hm.L(1.0f);
                spannableString2.setSpan(do2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(hm.L(5.66f), hm.L(4.0f), hm.L(9.0f), hm.L(4.0f));
                this.f.addView(zy9Var, dve.r(-2, -2, 16));
                this.f.addView(textView, dve.r(-2, -2, 16));
                this.f.setPadding(hm.L(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, dve.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
                linearLayout2.animate().alpha(0.0f).withEndAction(new xy9(this, (byte) 0)).start();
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
        op7.f(i).b(this, op7.i3);
        op7.f(i).b(this, op7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        op7.f(i).n(this, op7.i3);
        op7.f(i).n(this, op7.l4);
    }

    public void setShown(float f) {
        this.F = f;
        az9 az9Var = this.d;
        az9Var.setPivotX(az9Var.getWidth() / 2.0f);
        az9Var.setPivotY(0.0f);
        az9Var.setScaleX(hm.R1(0.8f, 1.0f, f));
        az9Var.setScaleY(hm.R1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
