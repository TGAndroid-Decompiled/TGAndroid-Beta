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
public abstract class uea extends FrameLayout implements f38 {
    public static ef L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final h8c c;
    public final bea d;
    public final j01 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public ko0 w;
    public no0 x;
    public final Paint y;

    public uea(Context context, e eVar, int i, long j, h8c h8cVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = h8cVar;
        this.H = j;
        qm9.n(h8cVar);
        bea beaVar = new bea(this, context, h8cVar, (byte) 1);
        this.d = beaVar;
        beaVar.setPadding(cn.M(5.66f), 0, cn.M(5.66f), 0);
        beaVar.setClipToPadding(false);
        di6 di6Var = new di6();
        di6Var.i1(0);
        beaVar.setLayoutManager(di6Var);
        j01 j01Var = new j01(this, (byte) 9);
        this.e = j01Var;
        beaVar.setAdapter(j01Var);
        beaVar.setOverScrollMode(2);
        addView(beaVar, mgf.c(-1.0f, -1));
        beaVar.setOnItemClickListener(new i29(this, i, eVar, (byte) 1));
        beaVar.setOnItemLongClickListener(new cp(this, i, eVar, h8cVar, (byte) 9));
        th3 th3Var = new th3();
        th3Var.o(m93.h);
        th3Var.n(320L);
        beaVar.setItemAnimator(th3Var);
        x57.e0(i).c1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, h8c h8cVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        SpannableString spannableString;
        int i2;
        e R = LaunchActivity.R();
        Activity X = cn.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof i6b) && ((i6b) R.getFragmentView()).J() > cn.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ef[] efVarArr = new ef[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String M1 = pq7.v1(i).M1(reaction);
        pm9 d = pm9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(cn.M(20.0f));
        if (!TextUtils.isEmpty(d.f)) {
            spannableString = u24.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new co(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(M1)) {
            i2 = 2131745440;
        } else {
            i2 = 2131745428;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) xo6.M0(i2, null));
        ef efVar = alertDialog$Builder2.a;
        efVar.V = append2;
        final oea oeaVar = new oea(context, h8cVar);
        oeaVar.setOnEditorActionListener(new pea(oeaVar, i, reaction, efVarArr, view));
        x57.e0(i).P(cn.H0(), true);
        oeaVar.setTextSize(1, 18.0f);
        if (M1 == null) {
            M1 = "";
        }
        oeaVar.setText(M1);
        int i3 = l8c.d5;
        n9c.X(oeaVar, i3, h8cVar);
        n9c.l(oeaVar, 34, l8c.Gi, h8cVar);
        oeaVar.setHintText(xo6.M0(2131745441, null));
        oeaVar.setSingleLine(true);
        oeaVar.setFocusable(true);
        oeaVar.setInputType(16384);
        n9c.F(oeaVar, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        oeaVar.setImeOptions(6);
        oeaVar.setBackgroundDrawable(null);
        oeaVar.setPadding(0, 0, cn.M(42.0f), 0);
        LinearLayout j = dg9.j(context, 1);
        TextView textView = new TextView(context);
        n9c.X(textView, i3, h8cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(xo6.M0(2131745439, null));
        j.addView(textView, mgf.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(oeaVar, mgf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(j);
        efVar.a = cn.M(292.0f);
        alertDialog$Builder2.j(xo6.M0(2131745505, null), new xg(oeaVar, i, reaction, (byte) 15));
        alertDialog$Builder2.g(xo6.M0(2131752532, null), new ov9((byte) 26));
        if (z) {
            L = efVar;
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new i71(view, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    oea oeaVar2 = oeaVar;
                    switch (b) {
                        case 0:
                            oeaVar2.requestFocus();
                            cn.I3(oeaVar2);
                            return;
                        default:
                            oeaVar2.requestFocus();
                            cn.I3(oeaVar2);
                            return;
                    }
                }
            });
            L.r(250L);
        } else {
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new fr8(oeaVar, (byte) 6));
            efVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    oea oeaVar2 = oeaVar;
                    switch (b) {
                        case 0:
                            oeaVar2.requestFocus();
                            cn.I3(oeaVar2);
                            return;
                        default:
                            oeaVar2.requestFocus();
                            cn.I3(oeaVar2);
                            return;
                    }
                }
            });
            efVarArr[0].show();
        }
        efVarArr[0].n0 = false;
        oeaVar.setSelection(oeaVar.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(ko0 ko0Var, no0 no0Var) {
        this.w = ko0Var;
        this.x = no0Var;
        float O = cn.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            io0 c = ko0Var.c(view, null, false);
            c.q(fie.p(this.c));
            c.t(cn.M(9.0f), cn.M(15.0f), cn.M(15.0f), cn.M(9.0f));
            c.v(cn.M(5.0f));
            c.r(cn.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
            }
        } else if (i == j38.r4) {
            invalidate();
            cn.e0(this.d, new ap0((byte) 12));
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

    public final void e(pm9 pm9Var, boolean z) {
        j01 j01Var = this.e;
        if (pm9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            j01Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = pm9Var.h;
                pm9 pm9Var2 = ((rea) arrayList.get(i)).a;
                long j2 = pm9Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(pm9Var2);
                    }
                    j01Var.f();
                    this.d.B0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(pm9 pm9Var);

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
        ofFloat.addUpdateListener(new f99(this, (byte) 25));
        this.K.setInterpolator(m93.h);
        this.K.setDuration(320L);
        this.K.addListener(new yp4((byte) 27, this, z));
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
        pq7 v1 = pq7.v1(i3);
        long j = this.H;
        TLRPC.TL_messages_savedReactionsTags K1 = v1.K1(j, false);
        if (K1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < K1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = K1.tags.get(i4);
                pm9 d = pm9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = K1;
                if (!hashSet.contains(Long.valueOf(d.h)) && (j == 0 || tL_savedReactionTag.count > 0)) {
                    int i5 = tL_savedReactionTag.count;
                    if (i2 != 0) {
                        str = v1.M1(tL_savedReactionTag.reaction);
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
                K1 = tL_messages_savedReactionsTags;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        j01 j01Var = this.e;
        if (z) {
            v28.a(new qea(this), true).c(j01Var);
        } else {
            j01Var.f();
        }
        boolean p = hwc.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new h29(this, (byte) 22));
                this.f.setOrientation(0);
                anf.b(this.f, 0.03f, 1.25f);
                mea meaVar = new mea(this, getContext());
                int i6 = l8c.i6;
                h8c h8cVar = this.c;
                n9c.X(meaVar, i6, h8cVar);
                meaVar.setTextSize(1, 12.0f);
                meaVar.setTypeface(cn.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232258).mutate();
                int i7 = l8c.Rc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                pr2 pr2Var = new pr2(0, mutate);
                pr2Var.s = 0.0f;
                pr2Var.r = 0.0f;
                pr2Var.L = 0.94f;
                pr2Var.M = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(pr2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xo6.M0(2131754374, null));
                meaVar.setText(spannableStringBuilder);
                meaVar.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(9.0f), cn.M(4.0f));
                TextView textView = new TextView(getContext());
                n9c.X(textView, i6, h8cVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(cn.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232074).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                pr2 pr2Var2 = new pr2(0, mutate2);
                pr2Var2.L = 0.76f;
                pr2Var2.M = 0.76f;
                pr2Var2.r = -cn.M(1.0f);
                pr2Var2.s = cn.M(1.0f);
                spannableString2.setSpan(pr2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(cn.M(5.66f), cn.M(4.0f), cn.M(9.0f), cn.M(4.0f));
                this.f.addView(meaVar, mgf.r(-2, -2, 16));
                this.f.addView(textView, mgf.r(-2, -2, 16));
                this.f.setPadding(cn.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, mgf.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
                linearLayout2.animate().alpha(0.0f).withEndAction(new hy9(this, (byte) 20)).start();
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
        j38.f(i).b(this, j38.n3);
        j38.f(i).b(this, j38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        j38.f(i).n(this, j38.n3);
        j38.f(i).n(this, j38.r4);
    }

    public void setShown(float f) {
        this.I = f;
        bea beaVar = this.d;
        beaVar.setPivotX(beaVar.getWidth() / 2.0f);
        beaVar.setPivotY(0.0f);
        beaVar.setScaleX(cn.V1(0.8f, 1.0f, f));
        beaVar.setScaleY(cn.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
