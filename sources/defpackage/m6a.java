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
public abstract class m6a extends FrameLayout implements ax7 {
    public static ze L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final ule c;
    public final le8 d;
    public final vc e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public kn0 w;
    public nn0 x;
    public final Paint y;

    public m6a(Context context, e eVar, int i, long j, ule uleVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = uleVar;
        this.H = j;
        bf9.n(uleVar);
        le8 le8Var = new le8(this, context, uleVar, (byte) 3);
        this.d = le8Var;
        le8Var.setPadding(nm.M(5.66f), 0, nm.M(5.66f), 0);
        le8Var.setClipToPadding(false);
        xb6 xb6Var = new xb6();
        xb6Var.i1(0);
        le8Var.setLayoutManager(xb6Var);
        vc vcVar = new vc(this, (byte) 17);
        this.e = vcVar;
        le8Var.setAdapter(vcVar);
        le8Var.setOverScrollMode(2);
        addView(le8Var, euh.c(-1.0f, -1));
        le8Var.setOnItemClickListener(new jv8(this, i, eVar, (byte) 1));
        le8Var.setOnItemLongClickListener(new no(this, i, eVar, uleVar, (byte) 9));
        re3 re3Var = new re3();
        re3Var.o(i63.h);
        re3Var.n(320L);
        le8Var.setItemAnimator(re3Var);
        zz6.e0(i).c1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, ule uleVar) {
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
        if (R != null && (R.getFragmentView() instanceof uwa) && ((uwa) R.getFragmentView()).J() > nm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ze[] zeVarArr = new ze[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String N1 = mk7.w1(i).N1(reaction);
        af9 e = af9.e(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(nm.M(20.0f));
        if (!TextUtils.isEmpty(e.f)) {
            spannableString = oz3.m(e.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new nn(e.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(N1)) {
            i2 = 2131745410;
        } else {
            i2 = 2131745398;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) fj6.M0(i2, null));
        ze zeVar = alertDialog$Builder2.a;
        zeVar.V = append2;
        final h6a h6aVar = new h6a(context, uleVar);
        h6aVar.setOnEditorActionListener(new i6a(h6aVar, i, reaction, zeVarArr, view));
        zz6.e0(i).P(nm.H0(), true);
        h6aVar.setTextSize(1, 18.0f);
        if (N1 == null) {
            N1 = "";
        }
        h6aVar.setText(N1);
        int i3 = yle.d5;
        ane.X(h6aVar, i3, uleVar);
        ane.l(h6aVar, 34, yle.Gi, uleVar);
        h6aVar.setHintText(fj6.M0(2131745411, null));
        h6aVar.setSingleLine(true);
        h6aVar.setFocusable(true);
        h6aVar.setInputType(16384);
        ane.F(h6aVar, yle.e6, yle.f6, yle.j7, uleVar);
        h6aVar.setImeOptions(6);
        h6aVar.setBackgroundDrawable(null);
        h6aVar.setPadding(0, 0, nm.M(42.0f), 0);
        LinearLayout j = y69.j(context, 1);
        TextView textView = new TextView(context);
        ane.X(textView, i3, uleVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(fj6.M0(2131745409, null));
        j.addView(textView, euh.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(h6aVar, euh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(j);
        zeVar.a = nm.M(292.0f);
        alertDialog$Builder2.j(fj6.M0(2131745475, null), new tg(h6aVar, i, reaction, (byte) 15));
        alertDialog$Builder2.g(fj6.M0(2131752532, null), new yu9((byte) 25));
        if (z) {
            L = zeVar;
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new a61(view, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    h6a h6aVar2 = h6aVar;
                    switch (b) {
                        case 0:
                            h6aVar2.requestFocus();
                            nm.J3(h6aVar2);
                            return;
                        default:
                            h6aVar2.requestFocus();
                            nm.J3(h6aVar2);
                            return;
                    }
                }
            });
            L.r(250L);
        } else {
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new jk8(h6aVar, (byte) 6));
            zeVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    h6a h6aVar2 = h6aVar;
                    switch (b) {
                        case 0:
                            h6aVar2.requestFocus();
                            nm.J3(h6aVar2);
                            return;
                        default:
                            h6aVar2.requestFocus();
                            nm.J3(h6aVar2);
                            return;
                    }
                }
            });
            zeVarArr[0].show();
        }
        zeVarArr[0].n0 = false;
        h6aVar.setSelection(h6aVar.getText().length());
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
            c.q(awg.p(this.c));
            c.t(nm.M(9.0f), nm.M(15.0f), nm.M(15.0f), nm.M(9.0f));
            c.v(nm.M(5.0f));
            c.r(nm.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
            }
        } else if (i == ex7.r4) {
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

    public final void e(af9 af9Var, boolean z) {
        vc vcVar = this.e;
        if (af9Var == null) {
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
                long j = af9Var.h;
                af9 af9Var2 = ((j6a) arrayList.get(i)).a;
                long j2 = af9Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(af9Var2);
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

    public abstract boolean f(af9 af9Var);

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
        ofFloat.addUpdateListener(new h09(this, (byte) 26));
        this.K.setInterpolator(i63.h);
        this.K.setDuration(320L);
        this.K.addListener(new wl4(this, z, (byte) 26));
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
        mk7 w1 = mk7.w1(i3);
        long j = this.H;
        jgd L1 = w1.L1(j, false);
        if (L1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < L1.tags.size()) {
                uoc uocVar = L1.tags.get(i4);
                af9 e = af9.e(uocVar.reaction);
                jgd jgdVar = L1;
                if (!hashSet.contains(Long.valueOf(e.h)) && (j == 0 || uocVar.count > 0)) {
                    int i5 = uocVar.count;
                    if (i2 != 0) {
                        str = w1.N1(uocVar.reaction);
                    } else {
                        str = uocVar.title;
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
                L1 = jgdVar;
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
            p88.a(new im4(this, (byte) 2), true).c(vcVar);
        } else {
            vcVar.f();
        }
        boolean p = t9f.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new xs8(this, (byte) 23));
                this.f.setOrientation(0);
                u0i.b(this.f, 0.03f, 1.25f);
                f6a f6aVar = new f6a(this, getContext());
                int i6 = yle.i6;
                ule uleVar = this.c;
                ane.X(f6aVar, i6, uleVar);
                f6aVar.setTextSize(1, 12.0f);
                f6aVar.setTypeface(nm.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232258).mutate();
                int i7 = yle.Rc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                to2 to2Var = new to2(0, mutate);
                to2Var.s = 0.0f;
                to2Var.r = 0.0f;
                to2Var.L = 0.94f;
                to2Var.M = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(to2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131754374, null));
                f6aVar.setText(spannableStringBuilder);
                f6aVar.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(9.0f), nm.M(4.0f));
                TextView textView = new TextView(getContext());
                ane.X(textView, i6, uleVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(nm.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232074).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                to2 to2Var2 = new to2(0, mutate2);
                to2Var2.L = 0.76f;
                to2Var2.M = 0.76f;
                to2Var2.r = -nm.M(1.0f);
                to2Var2.s = nm.M(1.0f);
                spannableString2.setSpan(to2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(nm.M(5.66f), nm.M(4.0f), nm.M(9.0f), nm.M(4.0f));
                this.f.addView(f6aVar, euh.r(-2, -2, 16));
                this.f.addView(textView, euh.r(-2, -2, 16));
                this.f.setPadding(nm.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, euh.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
                linearLayout2.animate().alpha(0.0f).withEndAction(new um9(this, (byte) 25)).start();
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
        ex7.f(i).b(this, ex7.n3);
        ex7.f(i).b(this, ex7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ex7.f(i).n(this, ex7.n3);
        ex7.f(i).n(this, ex7.r4);
    }

    public void setShown(float f) {
        this.I = f;
        le8 le8Var = this.d;
        le8Var.setPivotX(le8Var.getWidth() / 2.0f);
        le8Var.setPivotY(0.0f);
        le8Var.setScaleX(nm.V1(0.8f, 1.0f, f));
        le8Var.setScaleY(nm.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
