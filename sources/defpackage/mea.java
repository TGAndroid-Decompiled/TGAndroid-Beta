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
public abstract class mea extends FrameLayout implements a38 {
    public static df L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final krd c;
    public final tda d;
    public final zc e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public go0 w;
    public jo0 x;
    public final Paint y;

    public mea(Context context, e eVar, int i, long j, krd krdVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = krdVar;
        this.H = j;
        km9.n(krdVar);
        tda tdaVar = new tda(this, context, krdVar, (byte) 1);
        this.d = tdaVar;
        tdaVar.setPadding(an.M(5.66f), 0, an.M(5.66f), 0);
        tdaVar.setClipToPadding(false);
        xh6 xh6Var = new xh6();
        xh6Var.i1(0);
        tdaVar.setLayoutManager(xh6Var);
        zc zcVar = new zc(this, (byte) 12);
        this.e = zcVar;
        tdaVar.setAdapter(zcVar);
        tdaVar.setOverScrollMode(2);
        addView(tdaVar, tzg.c(-1.0f, -1));
        tdaVar.setOnItemClickListener(new e29(this, i, eVar, (byte) 1));
        tdaVar.setOnItemLongClickListener(new ap(this, i, eVar, krdVar, (byte) 9));
        lh3 lh3Var = new lh3();
        lh3Var.o(d93.h);
        lh3Var.n(320L);
        tdaVar.setItemAnimator(lh3Var);
        q57.e0(i).c1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, krd krdVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        SpannableString spannableString;
        int i2;
        e R = LaunchActivity.R();
        Activity X = an.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof b6b) && ((b6b) R.getFragmentView()).J() > an.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        df[] dfVarArr = new df[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String N1 = kq7.w1(i).N1(reaction);
        jm9 d = jm9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(an.M(20.0f));
        if (!TextUtils.isEmpty(d.f)) {
            spannableString = p24.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new ao(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(N1)) {
            i2 = 2131745443;
        } else {
            i2 = 2131745431;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) qo6.M0(i2, null));
        df dfVar = alertDialog$Builder2.a;
        dfVar.V = append2;
        final gea geaVar = new gea(context, krdVar);
        geaVar.setOnEditorActionListener(new hea(geaVar, i, reaction, dfVarArr, view));
        q57.e0(i).P(an.H0(), true);
        geaVar.setTextSize(1, 18.0f);
        if (N1 == null) {
            N1 = "";
        }
        geaVar.setText(N1);
        int i3 = ord.d5;
        qsd.X(geaVar, i3, krdVar);
        qsd.l(geaVar, 34, ord.Gi, krdVar);
        geaVar.setHintText(qo6.M0(2131745444, null));
        geaVar.setSingleLine(true);
        geaVar.setFocusable(true);
        geaVar.setInputType(16384);
        qsd.F(geaVar, ord.e6, ord.f6, ord.j7, krdVar);
        geaVar.setImeOptions(6);
        geaVar.setBackgroundDrawable(null);
        geaVar.setPadding(0, 0, an.M(42.0f), 0);
        LinearLayout j = de9.j(context, 1);
        TextView textView = new TextView(context);
        qsd.X(textView, i3, krdVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(qo6.M0(2131745442, null));
        j.addView(textView, tzg.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(geaVar, tzg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(j);
        dfVar.a = an.M(292.0f);
        alertDialog$Builder2.j(qo6.M0(2131745508, null), new wg(geaVar, i, reaction, (byte) 15));
        alertDialog$Builder2.g(qo6.M0(2131752532, null), new jv9((byte) 26));
        if (z) {
            L = dfVar;
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new c71(view, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    gea geaVar2 = geaVar;
                    switch (b) {
                        case 0:
                            geaVar2.requestFocus();
                            an.J3(geaVar2);
                            return;
                        default:
                            geaVar2.requestFocus();
                            an.J3(geaVar2);
                            return;
                    }
                }
            });
            L.r(250L);
        } else {
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new ar8(geaVar, (byte) 6));
            dfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    gea geaVar2 = geaVar;
                    switch (b) {
                        case 0:
                            geaVar2.requestFocus();
                            an.J3(geaVar2);
                            return;
                        default:
                            geaVar2.requestFocus();
                            an.J3(geaVar2);
                            return;
                    }
                }
            });
            dfVarArr[0].show();
        }
        dfVarArr[0].n0 = false;
        geaVar.setSelection(geaVar.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(go0 go0Var, jo0 jo0Var) {
        this.w = go0Var;
        this.x = jo0Var;
        float O = an.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            eo0 c = go0Var.c(view, null, false);
            c.q(r1g.p(this.c));
            c.t(an.M(9.0f), an.M(15.0f), an.M(15.0f), an.M(9.0f));
            c.v(an.M(5.0f));
            c.r(an.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
            }
        } else if (i == e38.r4) {
            invalidate();
            an.e0(this.d, new wo0((byte) 12));
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.I < 0.5f) {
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

    public final void e(jm9 jm9Var, boolean z) {
        zc zcVar = this.e;
        if (jm9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            zcVar.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = jm9Var.h;
                jm9 jm9Var2 = ((jea) arrayList.get(i)).a;
                long j2 = jm9Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(jm9Var2);
                    }
                    zcVar.f();
                    this.d.B0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(jm9 jm9Var);

    public final void g(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            this.K = null;
            valueAnimator.cancel();
        }
        if (z) {
            setVisibility(0);
        }
        float f2 = this.J;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new d79(this, (byte) 26));
        this.K.setInterpolator(d93.h);
        this.K.setDuration(320L);
        this.K.addListener(new pp4((byte) 26, this, z));
        this.K.start();
    }

    public int getCurrentHeight() {
        return (int) (getMeasuredHeight() * this.I);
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
        kq7 w1 = kq7.w1(i3);
        long j = this.H;
        TLRPC.TL_messages_savedReactionsTags L1 = w1.L1(j, false);
        if (L1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < L1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = L1.tags.get(i4);
                jm9 d = jm9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = L1;
                if (!hashSet.contains(Long.valueOf(d.h)) && (j == 0 || tL_savedReactionTag.count > 0)) {
                    int i5 = tL_savedReactionTag.count;
                    if (i2 != 0) {
                        str = w1.N1(tL_savedReactionTag.reaction);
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
                L1 = tL_messages_savedReactionsTags;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        zc zcVar = this.e;
        if (z) {
            re8.a(new iea(this), true).c(zcVar);
        } else {
            zcVar.f();
        }
        boolean p = mfe.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new pz8(this, (byte) 23));
                this.f.setOrientation(0);
                m6h.b(this.f, 0.03f, 1.25f);
                eea eeaVar = new eea(this, getContext());
                int i6 = ord.i6;
                krd krdVar = this.c;
                qsd.X(eeaVar, i6, krdVar);
                eeaVar.setTextSize(1, 12.0f);
                eeaVar.setTypeface(an.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232258).mutate();
                int i7 = ord.Rc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                hr2 hr2Var = new hr2(0, mutate);
                hr2Var.s = 0.0f;
                hr2Var.r = 0.0f;
                hr2Var.L = 0.94f;
                hr2Var.M = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(hr2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.M0(2131754374, null));
                eeaVar.setText(spannableStringBuilder);
                eeaVar.setPadding(an.M(4.0f), an.M(4.0f), an.M(9.0f), an.M(4.0f));
                TextView textView = new TextView(getContext());
                qsd.X(textView, i6, krdVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(an.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232074).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                hr2 hr2Var2 = new hr2(0, mutate2);
                hr2Var2.L = 0.76f;
                hr2Var2.M = 0.76f;
                hr2Var2.r = -an.M(1.0f);
                hr2Var2.s = an.M(1.0f);
                spannableString2.setSpan(hr2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(an.M(5.66f), an.M(4.0f), an.M(9.0f), an.M(4.0f));
                this.f.addView(eeaVar, tzg.r(-2, -2, 16));
                this.f.addView(textView, tzg.r(-2, -2, 16));
                this.f.setPadding(an.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, tzg.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
                linearLayout2.animate().alpha(0.0f).withEndAction(new ay9(this, (byte) 20)).start();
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
        e38.f(i).b(this, e38.n3);
        e38.f(i).b(this, e38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        e38.f(i).n(this, e38.n3);
        e38.f(i).n(this, e38.r4);
    }

    public void setShown(float f) {
        this.I = f;
        tda tdaVar = this.d;
        tdaVar.setPivotX(tdaVar.getWidth() / 2.0f);
        tdaVar.setPivotY(0.0f);
        tdaVar.setScaleX(an.V1(0.8f, 1.0f, f));
        tdaVar.setScaleY(an.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
