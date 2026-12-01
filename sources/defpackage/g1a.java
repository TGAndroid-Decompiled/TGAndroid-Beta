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
public abstract class g1a extends FrameLayout implements gr7 {
    public static hd I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final vsb c;
    public final y0a d;
    public final zx0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public wl0 w;
    public zl0 x;
    public final Paint y;

    public g1a(Context context, e eVar, int i, long j, vsb vsbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = vsbVar;
        this.E = j;
        l99.n(vsbVar);
        y0a y0aVar = new y0a(this, context, vsbVar, (byte) 0);
        this.d = y0aVar;
        y0aVar.setPadding(gl.M(5.66f), 0, gl.M(5.66f), 0);
        y0aVar.setClipToPadding(false);
        a86 a86Var = new a86();
        a86Var.i1(0);
        y0aVar.setLayoutManager(a86Var);
        zx0 zx0Var = new zx0(this, (byte) 9);
        this.e = zx0Var;
        y0aVar.setAdapter(zx0Var);
        y0aVar.setOverScrollMode(2);
        addView(y0aVar, rxe.c(-1.0f, -1));
        y0aVar.setOnItemClickListener(new sp8(this, i, eVar, (byte) 1));
        y0aVar.setOnItemLongClickListener(new zm(this, i, eVar, vsbVar, (byte) 9));
        fd3 fd3Var = new fd3();
        fd3Var.o(q53.h);
        fd3Var.n(320L);
        y0aVar.setItemAnimator(fd3Var);
        nv6.d0(i).b1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, vsb vsbVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        boolean z2;
        SpannableString spannableString;
        int i2;
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = gl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof sra) && ((sra) Q.getFragmentView()).Q() > gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        hd[] hdVarArr = new hd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String J1 = fg7.s1(i).J1(reaction);
        k99 d = k99.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(gl.M(20.0f));
        if (!TextUtils.isEmpty(d.f)) {
            z2 = z;
            spannableString = yw3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            z2 = z;
            spannableString2.setSpan(new gm(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(J1)) {
            i2 = 2131745601;
        } else {
            i2 = 2131745589;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) ue6.M0(i2, null));
        hd hdVar = alertDialog$Builder2.a;
        hdVar.S = append2;
        final a1a a1aVar = new a1a(context, vsbVar);
        a1aVar.setOnEditorActionListener(new b1a(a1aVar, i, reaction, hdVarArr, view));
        nv6.d0(i).O(gl.G0(), true);
        a1aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        a1aVar.setText(J1);
        int i3 = zsb.j5;
        xtb.X(a1aVar, i3, vsbVar);
        xtb.l(a1aVar, 34, zsb.Oi, vsbVar);
        a1aVar.setHintText(ue6.M0(2131745602, null));
        a1aVar.setSingleLine(true);
        a1aVar.setFocusable(true);
        a1aVar.setInputType(16384);
        xtb.F(a1aVar, zsb.k6, zsb.l6, zsb.p7, vsbVar);
        a1aVar.setImeOptions(6);
        a1aVar.setBackgroundDrawable(null);
        a1aVar.setPadding(0, 0, gl.M(42.0f), 0);
        LinearLayout i4 = jm9.i(context, 1);
        TextView textView = new TextView(context);
        xtb.X(textView, i3, vsbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ue6.M0(2131745600, null));
        i4.addView(textView, rxe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        i4.addView(a1aVar, rxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(i4);
        hdVar.a = gl.M(292.0f);
        alertDialog$Builder2.j(ue6.M0(2131745666, null), new af(a1aVar, i, reaction, (byte) 15));
        alertDialog$Builder2.g(ue6.M0(2131752562, null), new aw9((byte) 17));
        if (z2) {
            I = hdVar;
            r10 = 0;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new u41(view, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    a1a a1aVar2 = a1aVar;
                    switch (b) {
                        case 0:
                            a1aVar2.requestFocus();
                            gl.F3(a1aVar2);
                            return;
                        default:
                            a1aVar2.requestFocus();
                            gl.F3(a1aVar2);
                            return;
                    }
                }
            });
            I.q(250L);
        } else {
            r10 = 0;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new pe8(a1aVar, (byte) 6));
            hdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    a1a a1aVar2 = a1aVar;
                    switch (b) {
                        case 0:
                            a1aVar2.requestFocus();
                            gl.F3(a1aVar2);
                            return;
                        default:
                            a1aVar2.requestFocus();
                            gl.F3(a1aVar2);
                            return;
                    }
                }
            });
            hdVarArr[0].show();
        }
        hdVarArr[r10].k0 = r10;
        a1aVar.setSelection(a1aVar.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(wl0 wl0Var, zl0 zl0Var) {
        this.w = wl0Var;
        this.x = zl0Var;
        float O = gl.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            ul0 c = wl0Var.c(view, null, false);
            c.q(ezd.o(this.c));
            c.t(gl.M(9.0f), gl.M(15.0f), gl.M(15.0f), gl.M(9.0f));
            c.v(gl.M(5.0f));
            c.r(gl.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.i3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
            }
        } else if (i == kr7.l4) {
            invalidate();
            gl.e0(this.d, new mm0((byte) 12));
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

    public final void e(k99 k99Var, boolean z) {
        zx0 zx0Var = this.e;
        if (k99Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            zx0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = k99Var.h;
                k99 k99Var2 = ((d1a) arrayList.get(i)).a;
                long j2 = k99Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(k99Var2);
                    }
                    zx0Var.f();
                    this.d.z0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(k99 k99Var);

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
        ofFloat.addUpdateListener(new t79(this, (byte) 16));
        this.H.setInterpolator(q53.h);
        this.H.setDuration(320L);
        this.H.addListener(new eh4((byte) 28, this, z));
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
        fg7 s1 = fg7.s1(i3);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i4);
                k99 d = k99.d(tL_savedReactionTag.reaction);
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
        zx0 zx0Var = this.e;
        if (z) {
            h28.a(new c1a(this), true).c(zx0Var);
        } else {
            zx0Var.f();
        }
        boolean p = yfc.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new ds8(this, (byte) 17));
                this.f.setOrientation(0);
                c4f.b(this.f, 0.03f, 1.25f);
                x0a x0aVar = new x0a(this, getContext());
                int i6 = zsb.o6;
                vsb vsbVar = this.c;
                xtb.X(x0aVar, i6, vsbVar);
                x0aVar.setTextSize(1, 12.0f);
                x0aVar.setTypeface(gl.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232251).mutate();
                int i7 = zsb.Xc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                zn2 zn2Var = new zn2(0, mutate);
                zn2Var.s = 0.0f;
                zn2Var.r = 0.0f;
                zn2Var.I = 0.94f;
                zn2Var.J = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(zn2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ue6.M0(2131754374, null));
                x0aVar.setText(spannableStringBuilder);
                x0aVar.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(9.0f), gl.M(4.0f));
                TextView textView = new TextView(getContext());
                xtb.X(textView, i6, vsbVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(gl.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232067).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                zn2 zn2Var2 = new zn2(0, mutate2);
                zn2Var2.I = 0.76f;
                zn2Var2.J = 0.76f;
                zn2Var2.r = -gl.M(1.0f);
                zn2Var2.s = gl.M(1.0f);
                spannableString2.setSpan(zn2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(gl.M(5.66f), gl.M(4.0f), gl.M(9.0f), gl.M(4.0f));
                this.f.addView(x0aVar, rxe.r(-2, -2, 16));
                this.f.addView(textView, rxe.r(-2, -2, 16));
                this.f.setPadding(gl.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, rxe.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
                linearLayout2.animate().alpha(0.0f).withEndAction(new j0a(this, (byte) 3)).start();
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
        kr7.f(i).b(this, kr7.i3);
        kr7.f(i).b(this, kr7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        kr7.f(i).n(this, kr7.i3);
        kr7.f(i).n(this, kr7.l4);
    }

    public void setShown(float f) {
        this.F = f;
        y0a y0aVar = this.d;
        y0aVar.setPivotX(y0aVar.getWidth() / 2.0f);
        y0aVar.setPivotY(0.0f);
        y0aVar.setScaleX(gl.S1(0.8f, 1.0f, f));
        y0aVar.setScaleY(gl.S1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
