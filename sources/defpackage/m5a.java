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
public abstract class m5a extends FrameLayout implements ov7 {
    public static de I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final ayb c;
    public final xc9 d;
    public final wy0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public tm0 w;
    public xm0 x;
    public final Paint y;

    public m5a(Context context, e eVar, int i, long j, ayb aybVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = aybVar;
        this.E = j;
        zd9.n(aybVar);
        xc9 xc9Var = new xc9(this, context, aybVar, (byte) 2);
        this.d = xc9Var;
        xc9Var.setPadding(bm.M(5.66f), 0, bm.M(5.66f), 0);
        xc9Var.setClipToPadding(false);
        ob6 ob6Var = new ob6();
        ob6Var.i1(0);
        xc9Var.setLayoutManager(ob6Var);
        wy0 wy0Var = new wy0(this, (byte) 9);
        this.e = wy0Var;
        xc9Var.setAdapter(wy0Var);
        xc9Var.setOverScrollMode(2);
        addView(xc9Var, j3f.c(-1.0f, -1));
        xc9Var.setOnItemClickListener(new au8(this, i, eVar, (byte) 1));
        xc9Var.setOnItemLongClickListener(new ao(this, i, eVar, aybVar, (byte) 9));
        ve3 ve3Var = new ve3();
        ve3Var.o(f73.h);
        ve3Var.n(320L);
        xc9Var.setItemAnimator(ve3Var);
        qy6.d0(i).b1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, ayb aybVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        SpannableString spannableString;
        int i2;
        e Q = LaunchActivity.Q();
        Activity X = bm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof nwa) && ((nwa) Q.getFragmentView()).J() > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        de[] deVarArr = new de[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String J1 = mj7.s1(i).J1(reaction);
        yd9 d = yd9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(bm.M(20.0f));
        if (!TextUtils.isEmpty(d.f)) {
            spannableString = ry3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new bn(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(J1)) {
            i2 = 2131745521;
        } else {
            i2 = 2131745509;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) ii6.M0(i2, null));
        de deVar = alertDialog$Builder2.a;
        deVar.S = append2;
        final g5a g5aVar = new g5a(context, aybVar);
        g5aVar.setOnEditorActionListener(new h5a(g5aVar, i, reaction, deVarArr, view));
        qy6.d0(i).O(bm.G0(), true);
        g5aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        g5aVar.setText(J1);
        int i3 = eyb.d5;
        gzb.X(g5aVar, i3, aybVar);
        gzb.l(g5aVar, 34, eyb.Gi, aybVar);
        g5aVar.setHintText(ii6.M0(2131745522, null));
        g5aVar.setSingleLine(true);
        g5aVar.setFocusable(true);
        g5aVar.setInputType(16384);
        gzb.F(g5aVar, eyb.e6, eyb.f6, eyb.j7, aybVar);
        g5aVar.setImeOptions(6);
        g5aVar.setBackgroundDrawable(null);
        g5aVar.setPadding(0, 0, bm.M(42.0f), 0);
        LinearLayout i4 = qs9.i(context, 1);
        TextView textView = new TextView(context);
        gzb.X(textView, i3, aybVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ii6.M0(2131745520, null));
        i4.addView(textView, j3f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        i4.addView(g5aVar, j3f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(i4);
        deVar.a = bm.M(292.0f);
        alertDialog$Builder2.j(ii6.M0(2131745586, null), new wf(g5aVar, i, reaction, (byte) 15));
        alertDialog$Builder2.g(ii6.M0(2131752564, null), new hy9((byte) 21));
        if (z) {
            I = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(view, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    g5a g5aVar2 = g5aVar;
                    switch (b) {
                        case 0:
                            g5aVar2.requestFocus();
                            bm.H3(g5aVar2);
                            return;
                        default:
                            g5aVar2.requestFocus();
                            bm.H3(g5aVar2);
                            return;
                    }
                }
            });
            I.r(250L);
        } else {
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new zi8(g5aVar, (byte) 6));
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    g5a g5aVar2 = g5aVar;
                    switch (b) {
                        case 0:
                            g5aVar2.requestFocus();
                            bm.H3(g5aVar2);
                            return;
                        default:
                            g5aVar2.requestFocus();
                            bm.H3(g5aVar2);
                            return;
                    }
                }
            });
            deVarArr[0].show();
        }
        deVarArr[0].k0 = false;
        g5aVar.setSelection(g5aVar.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(tm0 tm0Var, xm0 xm0Var) {
        this.w = tm0Var;
        this.x = xm0Var;
        float O = bm.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            rm0 c = tm0Var.c(view, null, false);
            c.q(s4e.o(this.c));
            c.t(bm.M(9.0f), bm.M(15.0f), bm.M(15.0f), bm.M(9.0f));
            c.v(bm.M(5.0f));
            c.r(bm.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.k3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
            }
        } else if (i == sv7.n4) {
            invalidate();
            bm.e0(this.d, new jn0((byte) 12));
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

    public final void e(yd9 yd9Var, boolean z) {
        wy0 wy0Var = this.e;
        if (yd9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            wy0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = yd9Var.h;
                yd9 yd9Var2 = ((j5a) arrayList.get(i)).a;
                long j2 = yd9Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(yd9Var2);
                    }
                    wy0Var.f();
                    this.d.A0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(yd9 yd9Var);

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
        ofFloat.addUpdateListener(new f29(this, (byte) 23));
        this.H.setInterpolator(f73.h);
        this.H.setDuration(320L);
        this.H.addListener(new gj4((byte) 28, this, z));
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
        mj7 s1 = mj7.s1(i3);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i4);
                yd9 d = yd9.d(tL_savedReactionTag.reaction);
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
        wy0 wy0Var = this.e;
        if (z) {
            r68.a(new i5a(this), true).c(wy0Var);
        } else {
            wy0Var.f();
        }
        boolean p = glc.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new qu8(this, (byte) 20));
                this.f.setOrientation(0);
                t9f.b(this.f, 0.03f, 1.25f);
                e5a e5aVar = new e5a(this, getContext());
                int i6 = eyb.i6;
                ayb aybVar = this.c;
                gzb.X(e5aVar, i6, aybVar);
                e5aVar.setTextSize(1, 12.0f);
                e5aVar.setTypeface(bm.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232253).mutate();
                int i7 = eyb.Rc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                ip2 ip2Var = new ip2(0, mutate);
                ip2Var.s = 0.0f;
                ip2Var.r = 0.0f;
                ip2Var.I = 0.94f;
                ip2Var.J = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(ip2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ii6.M0(2131754374, null));
                e5aVar.setText(spannableStringBuilder);
                e5aVar.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(9.0f), bm.M(4.0f));
                TextView textView = new TextView(getContext());
                gzb.X(textView, i6, aybVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(bm.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ii6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232069).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                ip2 ip2Var2 = new ip2(0, mutate2);
                ip2Var2.I = 0.76f;
                ip2Var2.J = 0.76f;
                ip2Var2.r = -bm.M(1.0f);
                ip2Var2.s = bm.M(1.0f);
                spannableString2.setSpan(ip2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(bm.M(5.66f), bm.M(4.0f), bm.M(9.0f), bm.M(4.0f));
                this.f.addView(e5aVar, j3f.r(-2, -2, 16));
                this.f.addView(textView, j3f.r(-2, -2, 16));
                this.f.setPadding(bm.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, j3f.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
                linearLayout2.animate().alpha(0.0f).withEndAction(new jv9(this, (byte) 14)).start();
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
        sv7.f(i).b(this, sv7.k3);
        sv7.f(i).b(this, sv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        sv7.f(i).n(this, sv7.k3);
        sv7.f(i).n(this, sv7.n4);
    }

    public void setShown(float f) {
        this.F = f;
        xc9 xc9Var = this.d;
        xc9Var.setPivotX(xc9Var.getWidth() / 2.0f);
        xc9Var.setPivotY(0.0f);
        xc9Var.setScaleX(bm.U1(0.8f, 1.0f, f));
        xc9Var.setScaleY(bm.U1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
