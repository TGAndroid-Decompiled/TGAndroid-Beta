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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class n0a extends FrameLayout implements ss7 {
    public static bf L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final wue c;
    public final u98 d;
    public final xc e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public en0 w;
    public hn0 x;
    public final Paint y;

    public n0a(Context context, e eVar, int i, long j, wue wueVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = wueVar;
        this.H = j;
        q99.n(wueVar);
        u98 u98Var = new u98(this, context, wueVar, (byte) 4);
        this.d = u98Var;
        u98Var.setPadding(pm.M(5.66f), 0, pm.M(5.66f), 0);
        u98Var.setClipToPadding(false);
        l86 l86Var = new l86();
        l86Var.i1(0);
        u98Var.setLayoutManager(l86Var);
        xc xcVar = new xc(this, (byte) 19);
        this.e = xcVar;
        u98Var.setAdapter(xcVar);
        u98Var.setOverScrollMode(2);
        addView(u98Var, g2i.c(-1.0f, -1));
        u98Var.setOnItemClickListener(new oq8(this, i, eVar, (byte) 1));
        u98Var.setOnItemLongClickListener(new po(this, i, eVar, wueVar, (byte) 9));
        ad3 ad3Var = new ad3();
        ad3Var.o(t43.h);
        ad3Var.n(320L);
        u98Var.setItemAnimator(ad3Var);
        cw6.e0(i).c1(false);
        h(false);
    }

    public static void c(Context context, int i, qqc qqcVar, wue wueVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        SpannableString spannableString;
        int i2;
        e R = LaunchActivity.R();
        Activity X = pm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof cqa) && ((cqa) R.getFragmentView()).J() > pm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        bf[] bfVarArr = new bf[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String N1 = gg7.w1(i).N1(qqcVar);
        p99 e = p99.e(qqcVar);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(pm.M(20.0f));
        if (!TextUtils.isEmpty(e.f)) {
            spannableString = wx3.m(e.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new pn(e.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(N1)) {
            i2 = 2131745410;
        } else {
            i2 = 2131745398;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) rf6.M0(i2, null));
        bf bfVar = alertDialog$Builder2.a;
        bfVar.V = append2;
        final q51 q51Var = new q51(context, wueVar);
        q51Var.setOnEditorActionListener(new j0a(q51Var, i, qqcVar, bfVarArr, view));
        cw6.e0(i).P(pm.H0(), true);
        q51Var.setTextSize(1, 18.0f);
        if (N1 == null) {
            N1 = "";
        }
        q51Var.setText(N1);
        int i3 = ave.d5;
        bwe.X(q51Var, i3, wueVar);
        bwe.l(q51Var, 34, ave.Gi, wueVar);
        q51Var.setHintText(rf6.M0(2131745411, null));
        q51Var.setSingleLine(true);
        q51Var.setFocusable(true);
        q51Var.setInputType(16384);
        bwe.F(q51Var, ave.e6, ave.f6, ave.j7, wueVar);
        q51Var.setImeOptions(6);
        q51Var.setBackgroundDrawable(null);
        q51Var.setPadding(0, 0, pm.M(42.0f), 0);
        LinearLayout j = dd8.j(context, 1);
        TextView textView = new TextView(context);
        bwe.X(textView, i3, wueVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(rf6.M0(2131745409, null));
        j.addView(textView, g2i.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(q51Var, g2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(j);
        bfVar.a = pm.M(292.0f);
        alertDialog$Builder2.j(rf6.M0(2131745475, null), new ug(q51Var, i, qqcVar, (byte) 15));
        alertDialog$Builder2.g(rf6.M0(2131752532, null), new gp9((byte) 25));
        if (z) {
            L = bfVar;
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new o51(view, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    q51 q51Var2 = q51Var;
                    switch (b) {
                        case 0:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            return;
                        default:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            return;
                    }
                }
            });
            L.r(250L);
        } else {
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new of8(q51Var, (byte) 6));
            bfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    q51 q51Var2 = q51Var;
                    switch (b) {
                        case 0:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            return;
                        default:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            return;
                    }
                }
            });
            bfVarArr[0].show();
        }
        bfVarArr[0].n0 = false;
        q51Var.setSelection(q51Var.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(en0 en0Var, hn0 hn0Var) {
        this.w = en0Var;
        this.x = hn0Var;
        float O = pm.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            cn0 c = en0Var.c(view, null, false);
            c.q(u3h.p(this.c));
            c.t(pm.M(9.0f), pm.M(15.0f), pm.M(15.0f), pm.M(9.0f));
            c.v(pm.M(5.0f));
            c.r(pm.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
            }
        } else if (i == ws7.r4) {
            invalidate();
            pm.e0(this.d, new un0((byte) 12));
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

    public final void e(p99 p99Var, boolean z) {
        xc xcVar = this.e;
        if (p99Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            xcVar.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = p99Var.h;
                p99 p99Var2 = ((k0a) arrayList.get(i)).a;
                long j2 = p99Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(p99Var2);
                    }
                    xcVar.f();
                    this.d.B0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(p99 p99Var);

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
        ofFloat.addUpdateListener(new gv8(this, (byte) 26));
        this.K.setInterpolator(t43.h);
        this.K.setDuration(320L);
        this.K.addListener(new ij4(this, z, (byte) 26));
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
        gg7 w1 = gg7.w1(i3);
        long j = this.H;
        sod L1 = w1.L1(j, false);
        if (L1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < L1.tags.size()) {
                dtc dtcVar = L1.tags.get(i4);
                p99 e = p99.e(dtcVar.reaction);
                sod sodVar = L1;
                if (!hashSet.contains(Long.valueOf(e.h)) && (j == 0 || dtcVar.count > 0)) {
                    int i5 = dtcVar.count;
                    if (i2 != 0) {
                        str = w1.N1(dtcVar.reaction);
                    } else {
                        str = dtcVar.title;
                    }
                    ?? obj = new Object();
                    obj.a = e;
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
                    hashSet.add(Long.valueOf(e.h));
                } else {
                    i = i4;
                }
                i4 = i + 1;
                L1 = sodVar;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        xc xcVar = this.e;
        if (z) {
            f48.a(new vj4(this, (byte) 2), true).c(xcVar);
        } else {
            xcVar.f();
        }
        boolean p = zhf.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new bo8(this, (byte) 23));
                this.f.setOrientation(0);
                u8i.b(this.f, 0.03f, 1.25f);
                h0a h0aVar = new h0a(this, getContext());
                int i6 = ave.i6;
                wue wueVar = this.c;
                bwe.X(h0aVar, i6, wueVar);
                h0aVar.setTextSize(1, 12.0f);
                h0aVar.setTypeface(pm.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232258).mutate();
                int i7 = ave.Rc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                fn2 fn2Var = new fn2(0, mutate);
                fn2Var.s = 0.0f;
                fn2Var.r = 0.0f;
                fn2Var.L = 0.94f;
                fn2Var.M = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(fn2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131754374, null));
                h0aVar.setText(spannableStringBuilder);
                h0aVar.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(9.0f), pm.M(4.0f));
                TextView textView = new TextView(getContext());
                bwe.X(textView, i6, wueVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(pm.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232074).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                fn2 fn2Var2 = new fn2(0, mutate2);
                fn2Var2.L = 0.76f;
                fn2Var2.M = 0.76f;
                fn2Var2.r = -pm.M(1.0f);
                fn2Var2.s = pm.M(1.0f);
                spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(pm.M(5.66f), pm.M(4.0f), pm.M(9.0f), pm.M(4.0f));
                this.f.addView(h0aVar, g2i.r(-2, -2, 16));
                this.f.addView(textView, g2i.r(-2, -2, 16));
                this.f.setPadding(pm.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, g2i.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
                linearLayout2.animate().alpha(0.0f).withEndAction(new jj9(this, (byte) 22)).start();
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
        ws7.f(i).b(this, ws7.n3);
        ws7.f(i).b(this, ws7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ws7.f(i).n(this, ws7.n3);
        ws7.f(i).n(this, ws7.r4);
    }

    public void setShown(float f) {
        this.I = f;
        u98 u98Var = this.d;
        u98Var.setPivotX(u98Var.getWidth() / 2.0f);
        u98Var.setPivotY(0.0f);
        u98Var.setScaleX(pm.V1(0.8f, 1.0f, f));
        u98Var.setScaleY(pm.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
