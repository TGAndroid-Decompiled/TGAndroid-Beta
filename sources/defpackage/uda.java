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
public abstract class uda extends FrameLayout implements r28 {
    public static ef L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final z6c c;
    public final bda d;
    public final i01 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public jo0 w;
    public mo0 x;
    public final Paint y;

    public uda(Context context, e eVar, int i, long j, z6c z6cVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = z6cVar;
        this.H = j;
        ql9.n(z6cVar);
        bda bdaVar = new bda(this, context, z6cVar, (byte) 1);
        this.d = bdaVar;
        bdaVar.setPadding(cn.M(5.66f), 0, cn.M(5.66f), 0);
        bdaVar.setClipToPadding(false);
        bi6 bi6Var = new bi6();
        bi6Var.i1(0);
        bdaVar.setLayoutManager(bi6Var);
        i01 i01Var = new i01(this, (byte) 9);
        this.e = i01Var;
        bdaVar.setAdapter(i01Var);
        bdaVar.setOverScrollMode(2);
        addView(bdaVar, eff.c(-1.0f, -1));
        bdaVar.setOnItemClickListener(new i19(this, i, eVar, (byte) 1));
        bdaVar.setOnItemLongClickListener(new cp(this, i, eVar, z6cVar, (byte) 9));
        rh3 rh3Var = new rh3();
        rh3Var.o(k93.h);
        rh3Var.n(320L);
        bdaVar.setItemAnimator(rh3Var);
        i57.e0(i).c1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, z6c z6cVar) {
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
        if (R != null && (R.getFragmentView() instanceof j5b) && ((j5b) R.getFragmentView()).J() > cn.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ef[] efVarArr = new ef[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String N1 = cq7.w1(i).N1(reaction);
        pl9 d = pl9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(cn.M(20.0f));
        if (!TextUtils.isEmpty(d.f)) {
            spannableString = s24.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new co(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(N1)) {
            i2 = 2131745443;
        } else {
            i2 = 2131745431;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) uo6.M0(i2, null));
        ef efVar = alertDialog$Builder2.a;
        efVar.V = append2;
        final oda odaVar = new oda(context, z6cVar);
        odaVar.setOnEditorActionListener(new pda(odaVar, i, reaction, efVarArr, view));
        i57.e0(i).P(cn.H0(), true);
        odaVar.setTextSize(1, 18.0f);
        if (N1 == null) {
            N1 = "";
        }
        odaVar.setText(N1);
        int i3 = d7c.d5;
        f8c.X(odaVar, i3, z6cVar);
        f8c.l(odaVar, 34, d7c.Gi, z6cVar);
        odaVar.setHintText(uo6.M0(2131745444, null));
        odaVar.setSingleLine(true);
        odaVar.setFocusable(true);
        odaVar.setInputType(16384);
        f8c.F(odaVar, d7c.e6, d7c.f6, d7c.j7, z6cVar);
        odaVar.setImeOptions(6);
        odaVar.setBackgroundDrawable(null);
        odaVar.setPadding(0, 0, cn.M(42.0f), 0);
        LinearLayout j = hd9.j(context, 1);
        TextView textView = new TextView(context);
        f8c.X(textView, i3, z6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(uo6.M0(2131745442, null));
        j.addView(textView, eff.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(odaVar, eff.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(j);
        efVar.a = cn.M(292.0f);
        alertDialog$Builder2.j(uo6.M0(2131745508, null), new xg(odaVar, i, reaction, (byte) 15));
        alertDialog$Builder2.g(uo6.M0(2131752532, null), new ou9((byte) 26));
        if (z) {
            L = efVar;
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new g71(view, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    oda odaVar2 = odaVar;
                    switch (b) {
                        case 0:
                            odaVar2.requestFocus();
                            cn.I3(odaVar2);
                            return;
                        default:
                            odaVar2.requestFocus();
                            cn.I3(odaVar2);
                            return;
                    }
                }
            });
            L.r(250L);
        } else {
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new fq8(odaVar, (byte) 6));
            efVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    oda odaVar2 = odaVar;
                    switch (b) {
                        case 0:
                            odaVar2.requestFocus();
                            cn.I3(odaVar2);
                            return;
                        default:
                            odaVar2.requestFocus();
                            cn.I3(odaVar2);
                            return;
                    }
                }
            });
            efVarArr[0].show();
        }
        efVarArr[0].n0 = false;
        odaVar.setSelection(odaVar.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(jo0 jo0Var, mo0 mo0Var) {
        this.w = jo0Var;
        this.x = mo0Var;
        float O = cn.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            ho0 c = jo0Var.c(view, null, false);
            c.q(che.p(this.c));
            c.t(cn.M(9.0f), cn.M(15.0f), cn.M(15.0f), cn.M(9.0f));
            c.v(cn.M(5.0f));
            c.r(cn.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
            }
        } else if (i == v28.r4) {
            invalidate();
            cn.e0(this.d, new zo0((byte) 12));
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

    public final void e(pl9 pl9Var, boolean z) {
        i01 i01Var = this.e;
        if (pl9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            i01Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = pl9Var.h;
                pl9 pl9Var2 = ((rda) arrayList.get(i)).a;
                long j2 = pl9Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(pl9Var2);
                    }
                    i01Var.f();
                    this.d.B0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(pl9 pl9Var);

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
        ofFloat.addUpdateListener(new j69(this, (byte) 26));
        this.K.setInterpolator(k93.h);
        this.K.setDuration(320L);
        this.K.addListener(new wp4((byte) 27, this, z));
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
        cq7 w1 = cq7.w1(i3);
        long j = this.H;
        TLRPC.TL_messages_savedReactionsTags L1 = w1.L1(j, false);
        if (L1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < L1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = L1.tags.get(i4);
                pl9 d = pl9.d(tL_savedReactionTag.reaction);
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
        i01 i01Var = this.e;
        if (z) {
            wd8.a(new qda(this), true).c(i01Var);
        } else {
            i01Var.f();
        }
        boolean p = yuc.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new uy8(this, (byte) 23));
                this.f.setOrientation(0);
                slf.b(this.f, 0.03f, 1.25f);
                mda mdaVar = new mda(this, getContext());
                int i6 = d7c.i6;
                z6c z6cVar = this.c;
                f8c.X(mdaVar, i6, z6cVar);
                mdaVar.setTextSize(1, 12.0f);
                mdaVar.setTypeface(cn.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232258).mutate();
                int i7 = d7c.Rc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                nr2 nr2Var = new nr2(0, mutate);
                nr2Var.s = 0.0f;
                nr2Var.r = 0.0f;
                nr2Var.L = 0.94f;
                nr2Var.M = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(nr2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131754374, null));
                mdaVar.setText(spannableStringBuilder);
                mdaVar.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(9.0f), cn.M(4.0f));
                TextView textView = new TextView(getContext());
                f8c.X(textView, i6, z6cVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(cn.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(uo6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232074).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                nr2 nr2Var2 = new nr2(0, mutate2);
                nr2Var2.L = 0.76f;
                nr2Var2.M = 0.76f;
                nr2Var2.r = -cn.M(1.0f);
                nr2Var2.s = cn.M(1.0f);
                spannableString2.setSpan(nr2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(cn.M(5.66f), cn.M(4.0f), cn.M(9.0f), cn.M(4.0f));
                this.f.addView(mdaVar, eff.r(-2, -2, 16));
                this.f.addView(textView, eff.r(-2, -2, 16));
                this.f.setPadding(cn.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, eff.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
                linearLayout2.animate().alpha(0.0f).withEndAction(new ov9(this, (byte) 22)).start();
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
        v28.f(i).b(this, v28.n3);
        v28.f(i).b(this, v28.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v28.f(i).n(this, v28.n3);
        v28.f(i).n(this, v28.r4);
    }

    public void setShown(float f) {
        this.I = f;
        bda bdaVar = this.d;
        bdaVar.setPivotX(bdaVar.getWidth() / 2.0f);
        bdaVar.setPivotY(0.0f);
        bdaVar.setScaleX(cn.V1(0.8f, 1.0f, f));
        bdaVar.setScaleY(cn.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
