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
public abstract class g3a extends FrameLayout implements nt7 {
    public static qd I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final hvb c;
    public final y2a d;
    public final my0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public jm0 w;
    public mm0 x;
    public final Paint y;

    public g3a(Context context, e eVar, int i, long j, hvb hvbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = hvbVar;
        this.E = j;
        ob9.n(hvbVar);
        y2a y2aVar = new y2a(this, context, hvbVar, (byte) 0);
        this.d = y2aVar;
        y2aVar.setPadding(pl.M(5.66f), 0, pl.M(5.66f), 0);
        y2aVar.setClipToPadding(false);
        g96 g96Var = new g96();
        g96Var.i1(0);
        y2aVar.setLayoutManager(g96Var);
        my0 my0Var = new my0(this, (byte) 9);
        this.e = my0Var;
        y2aVar.setAdapter(my0Var);
        y2aVar.setOverScrollMode(2);
        addView(y2aVar, j0f.c(-1.0f, -1));
        y2aVar.setOnItemClickListener(new ur8(this, i, eVar, (byte) 1));
        y2aVar.setOnItemLongClickListener(new nn(this, i, eVar, hvbVar, (byte) 9));
        yd3 yd3Var = new yd3();
        yd3Var.o(j63.h);
        yd3Var.n(320L);
        y2aVar.setItemAnimator(yd3Var);
        sw6.d0(i).b1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, hvb hvbVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        SpannableString spannableString;
        int i2;
        e Q = LaunchActivity.Q();
        Activity X = pl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof bua) && ((bua) Q.getFragmentView()).R() > pl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        qd[] qdVarArr = new qd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String J1 = kh7.s1(i).J1(reaction);
        nb9 d = nb9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(pl.M(20.0f));
        if (!TextUtils.isEmpty(d.f)) {
            spannableString = ux3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new pm(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(J1)) {
            i2 = 2131745553;
        } else {
            i2 = 2131745541;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) ag6.M0(i2, null));
        qd qdVar = alertDialog$Builder2.a;
        qdVar.S = append2;
        final a3a a3aVar = new a3a(context, hvbVar);
        a3aVar.setOnEditorActionListener(new b3a(a3aVar, i, reaction, qdVarArr, view));
        sw6.d0(i).O(pl.G0(), true);
        a3aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        a3aVar.setText(J1);
        int i3 = lvb.j5;
        jwb.X(a3aVar, i3, hvbVar);
        jwb.l(a3aVar, 34, lvb.Oi, hvbVar);
        a3aVar.setHintText(ag6.M0(2131745554, null));
        a3aVar.setSingleLine(true);
        a3aVar.setFocusable(true);
        a3aVar.setInputType(16384);
        jwb.F(a3aVar, lvb.k6, lvb.l6, lvb.p7, hvbVar);
        a3aVar.setImeOptions(6);
        a3aVar.setBackgroundDrawable(null);
        a3aVar.setPadding(0, 0, pl.M(42.0f), 0);
        LinearLayout i4 = io9.i(context, 1);
        TextView textView = new TextView(context);
        jwb.X(textView, i3, hvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ag6.M0(2131745552, null));
        i4.addView(textView, j0f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        i4.addView(a3aVar, j0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(i4);
        qdVar.a = pl.M(292.0f);
        alertDialog$Builder2.j(ag6.M0(2131745618, null), new kf(a3aVar, i, reaction, (byte) 15));
        alertDialog$Builder2.g(ag6.M0(2131752562, null), new zv9((byte) 21));
        if (z) {
            I = qdVar;
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new h51(view, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    a3a a3aVar2 = a3aVar;
                    switch (b) {
                        case 0:
                            a3aVar2.requestFocus();
                            pl.G3(a3aVar2);
                            return;
                        default:
                            a3aVar2.requestFocus();
                            pl.G3(a3aVar2);
                            return;
                    }
                }
            });
            I.q(250L);
        } else {
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new rg8(a3aVar, (byte) 6));
            qdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    a3a a3aVar2 = a3aVar;
                    switch (b) {
                        case 0:
                            a3aVar2.requestFocus();
                            pl.G3(a3aVar2);
                            return;
                        default:
                            a3aVar2.requestFocus();
                            pl.G3(a3aVar2);
                            return;
                    }
                }
            });
            qdVarArr[0].show();
        }
        qdVarArr[0].k0 = false;
        a3aVar.setSelection(a3aVar.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(jm0 jm0Var, mm0 mm0Var) {
        this.w = jm0Var;
        this.x = mm0Var;
        float O = pl.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            hm0 c = jm0Var.c(view, null, false);
            c.q(x1e.o(this.c));
            c.t(pl.M(9.0f), pl.M(15.0f), pl.M(15.0f), pl.M(9.0f));
            c.v(pl.M(5.0f));
            c.r(pl.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.k3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
            }
        } else if (i == rt7.n4) {
            invalidate();
            pl.e0(this.d, new zm0((byte) 12));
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

    public final void e(nb9 nb9Var, boolean z) {
        my0 my0Var = this.e;
        if (nb9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            my0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = nb9Var.h;
                nb9 nb9Var2 = ((d3a) arrayList.get(i)).a;
                long j2 = nb9Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(nb9Var2);
                    }
                    my0Var.f();
                    this.d.z0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(nb9 nb9Var);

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
        ofFloat.addUpdateListener(new e49(this, (byte) 20));
        this.H.setInterpolator(j63.h);
        this.H.setDuration(320L);
        this.H.addListener(new ki4((byte) 28, this, z));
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
        kh7 s1 = kh7.s1(i3);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i4);
                nb9 d = nb9.d(tL_savedReactionTag.reaction);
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
        my0 my0Var = this.e;
        if (z) {
            j48.a(new c3a(this), true).c(my0Var);
        } else {
            my0Var.f();
        }
        boolean p = nic.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new au8(this, (byte) 18));
                this.f.setOrientation(0);
                x6f.b(this.f, 0.03f, 1.25f);
                x2a x2aVar = new x2a(this, getContext());
                int i6 = lvb.o6;
                hvb hvbVar = this.c;
                jwb.X(x2aVar, i6, hvbVar);
                x2aVar.setTextSize(1, 12.0f);
                x2aVar.setTypeface(pl.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232251).mutate();
                int i7 = lvb.Xc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                no2 no2Var = new no2(0, mutate);
                no2Var.s = 0.0f;
                no2Var.r = 0.0f;
                no2Var.I = 0.94f;
                no2Var.J = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(no2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ag6.M0(2131754374, null));
                x2aVar.setText(spannableStringBuilder);
                x2aVar.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(9.0f), pl.M(4.0f));
                TextView textView = new TextView(getContext());
                jwb.X(textView, i6, hvbVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(pl.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ag6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232067).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                no2 no2Var2 = new no2(0, mutate2);
                no2Var2.I = 0.76f;
                no2Var2.J = 0.76f;
                no2Var2.r = -pl.M(1.0f);
                no2Var2.s = pl.M(1.0f);
                spannableString2.setSpan(no2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(pl.M(5.66f), pl.M(4.0f), pl.M(9.0f), pl.M(4.0f));
                this.f.addView(x2aVar, j0f.r(-2, -2, 16));
                this.f.addView(textView, j0f.r(-2, -2, 16));
                this.f.setPadding(pl.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, j0f.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
                linearLayout2.animate().alpha(0.0f).withEndAction(new ax9(this, (byte) 7)).start();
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
        rt7.f(i).b(this, rt7.k3);
        rt7.f(i).b(this, rt7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        rt7.f(i).n(this, rt7.k3);
        rt7.f(i).n(this, rt7.n4);
    }

    public void setShown(float f) {
        this.F = f;
        y2a y2aVar = this.d;
        y2aVar.setPivotX(y2aVar.getWidth() / 2.0f);
        y2aVar.setPivotY(0.0f);
        y2aVar.setScaleX(pl.T1(0.8f, 1.0f, f));
        y2aVar.setScaleY(pl.T1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
