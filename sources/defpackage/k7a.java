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
public abstract class k7a extends FrameLayout implements tw7 {
    public static de I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final k0c c;
    public final r6a d;
    public final sy0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public sm0 w;
    public vm0 x;
    public final Paint y;

    public k7a(Context context, e eVar, int i, long j, k0c k0cVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = k0cVar;
        this.E = j;
        wf9.n(k0cVar);
        r6a r6aVar = new r6a(this, context, k0cVar, (byte) 1);
        this.d = r6aVar;
        r6aVar.setPadding(bm.M(5.66f), 0, bm.M(5.66f), 0);
        r6aVar.setClipToPadding(false);
        cc6 cc6Var = new cc6();
        cc6Var.i1(0);
        r6aVar.setLayoutManager(cc6Var);
        sy0 sy0Var = new sy0(this, (byte) 9);
        this.e = sy0Var;
        r6aVar.setAdapter(sy0Var);
        r6aVar.setOverScrollMode(2);
        addView(r6aVar, o6f.c(-1.0f, -1));
        r6aVar.setOnItemClickListener(new tv8(this, i, eVar, (byte) 1));
        r6aVar.setOnItemLongClickListener(new ao(this, i, eVar, k0cVar, (byte) 9));
        qe3 qe3Var = new qe3();
        qe3Var.o(a73.h);
        qe3Var.n(320L);
        r6aVar.setItemAnimator(qe3Var);
        uz6.e0(i).c1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, k0c k0cVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        SpannableString spannableString;
        int i2;
        e R = LaunchActivity.R();
        Activity X = bm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof oya) && ((oya) R.getFragmentView()).J() > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        de[] deVarArr = new de[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String L1 = pk7.u1(i).L1(reaction);
        vf9 d = vf9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(bm.M(20.0f));
        if (!TextUtils.isEmpty(d.f)) {
            spannableString = sy3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new bn(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(L1)) {
            i2 = 2131745471;
        } else {
            i2 = 2131745459;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) wi6.M0(i2, null));
        de deVar = alertDialog$Builder2.a;
        deVar.S = append2;
        final e7a e7aVar = new e7a(context, k0cVar);
        e7aVar.setOnEditorActionListener(new f7a(e7aVar, i, reaction, deVarArr, view));
        uz6.e0(i).P(bm.H0(), true);
        e7aVar.setTextSize(1, 18.0f);
        if (L1 == null) {
            L1 = "";
        }
        e7aVar.setText(L1);
        int i3 = p0c.d5;
        r1c.X(e7aVar, i3, k0cVar);
        r1c.l(e7aVar, 34, p0c.Gi, k0cVar);
        e7aVar.setHintText(wi6.M0(2131745472, null));
        e7aVar.setSingleLine(true);
        e7aVar.setFocusable(true);
        e7aVar.setInputType(16384);
        r1c.F(e7aVar, p0c.e6, p0c.f6, p0c.j7, k0cVar);
        e7aVar.setImeOptions(6);
        e7aVar.setBackgroundDrawable(null);
        e7aVar.setPadding(0, 0, bm.M(42.0f), 0);
        LinearLayout i4 = nu9.i(context, 1);
        TextView textView = new TextView(context);
        r1c.X(textView, i3, k0cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(wi6.M0(2131745470, null));
        i4.addView(textView, o6f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        i4.addView(e7aVar, o6f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(i4);
        deVar.a = bm.M(292.0f);
        alertDialog$Builder2.j(wi6.M0(2131745536, null), new wf(e7aVar, i, reaction, (byte) 15));
        alertDialog$Builder2.g(wi6.M0(2131752564, null), new d0a((byte) 21));
        if (z) {
            I = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new o51(view, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    e7a e7aVar2 = e7aVar;
                    switch (b) {
                        case 0:
                            e7aVar2.requestFocus();
                            bm.I3(e7aVar2);
                            return;
                        default:
                            e7aVar2.requestFocus();
                            bm.I3(e7aVar2);
                            return;
                    }
                }
            });
            I.r(250L);
        } else {
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new qk8(e7aVar, (byte) 6));
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    e7a e7aVar2 = e7aVar;
                    switch (b) {
                        case 0:
                            e7aVar2.requestFocus();
                            bm.I3(e7aVar2);
                            return;
                        default:
                            e7aVar2.requestFocus();
                            bm.I3(e7aVar2);
                            return;
                    }
                }
            });
            deVarArr[0].show();
        }
        deVarArr[0].k0 = false;
        e7aVar.setSelection(e7aVar.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(sm0 sm0Var, vm0 vm0Var) {
        this.w = sm0Var;
        this.x = vm0Var;
        float O = bm.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            qm0 c = sm0Var.c(view, null, false);
            c.q(v7e.p(this.c));
            c.t(bm.M(9.0f), bm.M(15.0f), bm.M(15.0f), bm.M(9.0f));
            c.v(bm.M(5.0f));
            c.r(bm.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
            }
        } else if (i == xw7.q4) {
            invalidate();
            bm.e0(this.d, new hn0((byte) 12));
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

    public final void e(vf9 vf9Var, boolean z) {
        sy0 sy0Var = this.e;
        if (vf9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            sy0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = vf9Var.h;
                vf9 vf9Var2 = ((h7a) arrayList.get(i)).a;
                long j2 = vf9Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(vf9Var2);
                    }
                    sy0Var.f();
                    this.d.B0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(vf9 vf9Var);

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
        ofFloat.addUpdateListener(new s39(this, (byte) 23));
        this.H.setInterpolator(a73.h);
        this.H.setDuration(320L);
        this.H.addListener(new xk4((byte) 27, this, z));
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
        pk7 u1 = pk7.u1(i3);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags J1 = u1.J1(j, false);
        if (J1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < J1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = J1.tags.get(i4);
                vf9 d = vf9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = J1;
                if (!hashSet.contains(Long.valueOf(d.h)) && (j == 0 || tL_savedReactionTag.count > 0)) {
                    int i5 = tL_savedReactionTag.count;
                    if (i2 != 0) {
                        str = u1.L1(tL_savedReactionTag.reaction);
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
                J1 = tL_messages_savedReactionsTags;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        sy0 sy0Var = this.e;
        if (z) {
            kw7.a(new g7a(this), true).c(sy0Var);
        } else {
            sy0Var.f();
        }
        boolean p = znc.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new aw8(this, (byte) 21));
                this.f.setOrientation(0);
                cdf.b(this.f, 0.03f, 1.25f);
                c7a c7aVar = new c7a(this, getContext());
                int i6 = p0c.i6;
                k0c k0cVar = this.c;
                r1c.X(c7aVar, i6, k0cVar);
                c7aVar.setTextSize(1, 12.0f);
                c7aVar.setTypeface(bm.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232257).mutate();
                int i7 = p0c.Rc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                gp2 gp2Var = new gp2(0, mutate);
                gp2Var.s = 0.0f;
                gp2Var.r = 0.0f;
                gp2Var.I = 0.94f;
                gp2Var.J = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(gp2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.M0(2131754374, null));
                c7aVar.setText(spannableStringBuilder);
                c7aVar.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(9.0f), bm.M(4.0f));
                TextView textView = new TextView(getContext());
                r1c.X(textView, i6, k0cVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(bm.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wi6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232073).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                gp2 gp2Var2 = new gp2(0, mutate2);
                gp2Var2.I = 0.76f;
                gp2Var2.J = 0.76f;
                gp2Var2.r = -bm.M(1.0f);
                gp2Var2.s = bm.M(1.0f);
                spannableString2.setSpan(gp2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(bm.M(5.66f), bm.M(4.0f), bm.M(9.0f), bm.M(4.0f));
                this.f.addView(c7aVar, o6f.r(-2, -2, 16));
                this.f.addView(textView, o6f.r(-2, -2, 16));
                this.f.setPadding(bm.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, o6f.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
                linearLayout2.animate().alpha(0.0f).withEndAction(new gx9(this, (byte) 13)).start();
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
        xw7.f(i).b(this, xw7.n3);
        xw7.f(i).b(this, xw7.q4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        xw7.f(i).n(this, xw7.n3);
        xw7.f(i).n(this, xw7.q4);
    }

    public void setShown(float f) {
        this.F = f;
        r6a r6aVar = this.d;
        r6aVar.setPivotX(r6aVar.getWidth() / 2.0f);
        r6aVar.setPivotY(0.0f);
        r6aVar.setScaleX(bm.V1(0.8f, 1.0f, f));
        r6aVar.setScaleY(bm.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
