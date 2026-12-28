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
public abstract class r4a extends FrameLayout implements uv7 {
    public static ze L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final wie c;
    public final sc8 d;
    public final vc e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public kn0 w;
    public nn0 x;
    public final Paint y;

    public r4a(Context context, e eVar, int i, long j, wie wieVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = wieVar;
        this.H = j;
        jd9.n(wieVar);
        sc8 sc8Var = new sc8(this, context, wieVar, (byte) 3);
        this.d = sc8Var;
        sc8Var.setPadding(nm.M(5.66f), 0, nm.M(5.66f), 0);
        sc8Var.setClipToPadding(false);
        tb6 tb6Var = new tb6();
        tb6Var.i1(0);
        sc8Var.setLayoutManager(tb6Var);
        vc vcVar = new vc(this, (byte) 17);
        this.e = vcVar;
        sc8Var.setAdapter(vcVar);
        sc8Var.setOverScrollMode(2);
        addView(sc8Var, nqh.c(-1.0f, -1));
        sc8Var.setOnItemClickListener(new rt8(this, i, eVar, (byte) 1));
        sc8Var.setOnItemLongClickListener(new no(this, i, eVar, wieVar, (byte) 9));
        qe3 qe3Var = new qe3();
        qe3Var.o(h63.h);
        qe3Var.n(320L);
        sc8Var.setItemAnimator(qe3Var);
        sy6.e0(i).c1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, wie wieVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        SpannableString spannableString;
        int i2;
        e R = LaunchActivity.R();
        Activity X = nm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof zua) && ((zua) R.getFragmentView()).J() > nm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ze[] zeVarArr = new ze[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String N1 = gj7.w1(i).N1(reaction);
        id9 e = id9.e(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(nm.M(20.0f));
        if (!TextUtils.isEmpty(e.f)) {
            spannableString = nz3.m(e.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new nn(e.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(N1)) {
            i2 = 2131745443;
        } else {
            i2 = 2131745431;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) ki6.M0(i2, null));
        ze zeVar = alertDialog$Builder2.a;
        zeVar.V = append2;
        final m4a m4aVar = new m4a(context, wieVar);
        m4aVar.setOnEditorActionListener(new n4a(m4aVar, i, reaction, zeVarArr, view));
        sy6.e0(i).P(nm.H0(), true);
        m4aVar.setTextSize(1, 18.0f);
        if (N1 == null) {
            N1 = "";
        }
        m4aVar.setText(N1);
        int i3 = aje.d5;
        cke.X(m4aVar, i3, wieVar);
        cke.l(m4aVar, 34, aje.Gi, wieVar);
        m4aVar.setHintText(ki6.M0(2131745444, null));
        m4aVar.setSingleLine(true);
        m4aVar.setFocusable(true);
        m4aVar.setInputType(16384);
        cke.F(m4aVar, aje.e6, aje.f6, aje.j7, wieVar);
        m4aVar.setImeOptions(6);
        m4aVar.setBackgroundDrawable(null);
        m4aVar.setPadding(0, 0, nm.M(42.0f), 0);
        LinearLayout j = g59.j(context, 1);
        TextView textView = new TextView(context);
        cke.X(textView, i3, wieVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131745442, null));
        j.addView(textView, nqh.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(m4aVar, nqh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(j);
        zeVar.a = nm.M(292.0f);
        alertDialog$Builder2.j(ki6.M0(2131745508, null), new tg(m4aVar, i, reaction, (byte) 15));
        alertDialog$Builder2.g(ki6.M0(2131752532, null), new dm9((byte) 26));
        if (z) {
            L = zeVar;
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new z51(view, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    m4a m4aVar2 = m4aVar;
                    switch (b) {
                        case 0:
                            m4aVar2.requestFocus();
                            nm.J3(m4aVar2);
                            return;
                        default:
                            m4aVar2.requestFocus();
                            nm.J3(m4aVar2);
                            return;
                    }
                }
            });
            L.r(250L);
        } else {
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new ri8(m4aVar, (byte) 6));
            zeVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    m4a m4aVar2 = m4aVar;
                    switch (b) {
                        case 0:
                            m4aVar2.requestFocus();
                            nm.J3(m4aVar2);
                            return;
                        default:
                            m4aVar2.requestFocus();
                            nm.J3(m4aVar2);
                            return;
                    }
                }
            });
            zeVarArr[0].show();
        }
        zeVarArr[0].n0 = false;
        m4aVar.setSelection(m4aVar.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(kn0 kn0Var, nn0 nn0Var) {
        this.w = kn0Var;
        this.x = nn0Var;
        float O = nm.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            in0 c = kn0Var.c(view, null, false);
            c.q(ksg.p(this.c));
            c.t(nm.M(9.0f), nm.M(15.0f), nm.M(15.0f), nm.M(9.0f));
            c.v(nm.M(5.0f));
            c.r(nm.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
            }
        } else if (i == yv7.r4) {
            invalidate();
            nm.e0(this.d, new ao0((byte) 12));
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

    public final void e(id9 id9Var, boolean z) {
        vc vcVar = this.e;
        if (id9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            vcVar.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = id9Var.h;
                id9 id9Var2 = ((o4a) arrayList.get(i)).a;
                long j2 = id9Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(id9Var2);
                    }
                    vcVar.f();
                    this.d.B0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(id9 id9Var);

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
        ofFloat.addUpdateListener(new py8(this, (byte) 26));
        this.K.setInterpolator(h63.h);
        this.K.setDuration(320L);
        this.K.addListener(new vl4(this, z, (byte) 26));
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
        gj7 w1 = gj7.w1(i3);
        long j = this.H;
        pdd L1 = w1.L1(j, false);
        if (L1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < L1.tags.size()) {
                cmc cmcVar = L1.tags.get(i4);
                id9 e = id9.e(cmcVar.reaction);
                pdd pddVar = L1;
                if (!hashSet.contains(Long.valueOf(e.h)) && (j == 0 || cmcVar.count > 0)) {
                    int i5 = cmcVar.count;
                    if (i2 != 0) {
                        str = w1.N1(cmcVar.reaction);
                    } else {
                        str = cmcVar.title;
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
                L1 = pddVar;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        vc vcVar = this.e;
        if (z) {
            s2f.b(new hm4(this, (byte) 2), true).c(vcVar);
        } else {
            vcVar.f();
        }
        boolean p = b6f.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new fr8(this, (byte) 23));
                this.f.setOrientation(0);
                cxh.b(this.f, 0.03f, 1.25f);
                k4a k4aVar = new k4a(this, getContext());
                int i6 = aje.i6;
                wie wieVar = this.c;
                cke.X(k4aVar, i6, wieVar);
                k4aVar.setTextSize(1, 12.0f);
                k4aVar.setTypeface(nm.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232258).mutate();
                int i7 = aje.Rc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                so2 so2Var = new so2(0, mutate);
                so2Var.s = 0.0f;
                so2Var.r = 0.0f;
                so2Var.L = 0.94f;
                so2Var.M = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(so2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131754374, null));
                k4aVar.setText(spannableStringBuilder);
                k4aVar.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(9.0f), nm.M(4.0f));
                TextView textView = new TextView(getContext());
                cke.X(textView, i6, wieVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(nm.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232074).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                so2 so2Var2 = new so2(0, mutate2);
                so2Var2.L = 0.76f;
                so2Var2.M = 0.76f;
                so2Var2.r = -nm.M(1.0f);
                so2Var2.s = nm.M(1.0f);
                spannableString2.setSpan(so2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(nm.M(5.66f), nm.M(4.0f), nm.M(9.0f), nm.M(4.0f));
                this.f.addView(k4aVar, nqh.r(-2, -2, 16));
                this.f.addView(textView, nqh.r(-2, -2, 16));
                this.f.setPadding(nm.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, nqh.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
                linearLayout2.animate().alpha(0.0f).withEndAction(new vm9(this, (byte) 23)).start();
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
        yv7.f(i).b(this, yv7.n3);
        yv7.f(i).b(this, yv7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        yv7.f(i).n(this, yv7.n3);
        yv7.f(i).n(this, yv7.r4);
    }

    public void setShown(float f) {
        this.I = f;
        sc8 sc8Var = this.d;
        sc8Var.setPivotX(sc8Var.getWidth() / 2.0f);
        sc8Var.setPivotY(0.0f);
        sc8Var.setScaleX(nm.V1(0.8f, 1.0f, f));
        sc8Var.setScaleY(nm.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
