package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.AsyncTask;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.net.URLEncoder;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hb extends FrameLayout {
    public final fb E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public float K;
    public boolean L;
    public qd M;
    public tt N;
    public tt O;
    public AsyncTask P;
    public final gq5 a;
    public boolean b;
    public final pg0 c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final ImageView f;
    public final pg0 h;
    public final ImageView n;
    public final TextView r;
    public final TextView s;
    public final n82 w;
    public final ya x;
    public final ArrayList y;

    public hb(Activity activity) {
        super(activity);
        int i = djc.t0;
        this.y = new ArrayList();
        this.K = 0.0f;
        setWillNotDraw(false);
        int i2 = djc.t0;
        c cVar = new c(this, (byte) 5);
        wa waVar = new wa(this);
        gq5 gq5Var = new gq5((ewb) null);
        this.a = gq5Var;
        ya yaVar = new ya(this, activity, i2, cVar, waVar, gq5Var);
        this.x = yaVar;
        yaVar.h3.r = false;
        yaVar.setOverScrollMode(2);
        yaVar.setPadding(0, 0, 0, 0);
        addView(yaVar, b1f.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.e = frameLayout2;
        pg0 Z = jwb.Z(this.H, this.J, 15, 15);
        this.c = Z;
        frameLayout2.setBackground(Z);
        n7f.b(frameLayout2, 0.04f, 1.25f);
        frameLayout.addView(frameLayout2, b1f.d(-1, -2.0f, 7, 12.0f, 0.0f, 12.0f, 15.0f));
        ImageView imageView = new ImageView(activity);
        this.f = imageView;
        frameLayout2.addView(imageView, b1f.d(24, 24.0f, 19, 16.0f, 16.0f, 16.0f, 16.0f));
        ImageView imageView2 = new ImageView(activity);
        this.n = imageView2;
        n7f.a(imageView2);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131232113);
        pg0 Z2 = jwb.Z(0, 0, 6, 6);
        this.h = Z2;
        imageView2.setBackground(Z2);
        frameLayout2.addView(imageView2, b1f.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        frameLayout2.addView(linearLayout, b1f.d(-1, -2.0f, 16, 54.0f, 9.0f, 54.0f, 9.0f));
        TextView textView = new TextView(activity);
        this.r = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(am.o());
        textView.setMaxLines(4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, b1f.t(-1, -2, 55, 0, 0, 0, 2));
        TextView textView2 = new TextView(activity);
        this.s = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        linearLayout.addView(textView2, b1f.t(-1, -2, 55, 0, 0, 0, 0));
        this.E = new fb(null, i, new c1(this, (byte) 6));
        this.w = new n82(activity, (byte) 1);
        int i3 = jwb.El;
        c(jwb.x0(null, i3, false), am.B(jwb.x0(null, i3, false)) >= 0.721f ? -16777216 : -1);
        setOpenProgress(0.0f);
        setImportantForAccessibility(4);
    }

    public static String a(ca7 ca7Var) {
        TLRPC.Message message = ca7Var.k;
        if (message != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                return messageMedia.webpage.url;
            }
        }
        CharSequence charSequence = ca7Var.v;
        if (charSequence != null && charSequence.length() > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ca7Var.v);
            for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                String url = uRLSpan.getURL();
                if (url != null && !url.startsWith("@") && !url.startsWith("#") && !url.startsWith("$")) {
                    return url;
                }
            }
            return null;
        }
        return null;
    }

    public static void b(android.content.Context r15, java.lang.String r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb.b(android.content.Context, java.lang.String):void");
    }

    public final void c(int i, int i2) {
        float f;
        if (this.F != i) {
            this.F = i;
            invalidate();
        }
        this.I = i2;
        if (am.B(i) >= 0.721f) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.H = vo2.f(am.U1(0.05f, 0.12f, f), i, i2);
        this.G = i;
        this.J = vo2.f(am.U1(0.12f, 0.22f, f), i, i2);
        int i3 = this.H;
        pg0 pg0Var = this.c;
        jwb.H1(pg0Var, i3, false);
        jwb.H1(pg0Var, this.J, true);
        this.e.invalidate();
        this.r.setTextColor(i2);
        this.s.setTextColor(jwb.r1(0.6f, i2));
        ImageView imageView = this.f;
        if (imageView.getColorFilter() != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.n.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        jwb.H1(this.h, jwb.r1(1.5f, this.J), true);
        int v = jwb.v(i, jwb.r1(0.05f, i2));
        int v2 = jwb.v(i, jwb.r1(0.55f, i2));
        gq5 gq5Var = this.a;
        SparseIntArray sparseIntArray = (SparseIntArray) gq5Var.b;
        ((SparseIntArray) gq5Var.b).put(jwb.d6, this.G);
        sparseIntArray.put(jwb.G6, i2);
        sparseIntArray.put(jwb.e7, v);
        sparseIntArray.put(jwb.f7, v2);
        sparseIntArray.put(jwb.G8, jwb.r1(0.2f, i2));
        sparseIntArray.put(jwb.i6, jwb.r1(am.U1(0.05f, 0.12f, f), i2));
        this.x.m1();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getHeight() * this.K);
        canvas.drawColor(this.G);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.K < 0.3f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fb fbVar = this.E;
        if (fbVar != null && this.L) {
            fbVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fb fbVar = this.E;
        if (fbVar != null) {
            fbVar.c();
        }
    }

    public void setInput(String str) {
        AsyncTask asyncTask = this.P;
        String str2 = null;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.P = null;
        }
        ArrayList arrayList = this.y;
        boolean z = !arrayList.isEmpty();
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            ya yaVar = this.x;
            yaVar.h3.O(true);
            if (z != (!arrayList.isEmpty())) {
                yaVar.g3.g1(0, 0);
                return;
            }
            return;
        }
        ao5 ao5Var = new ao5(new ua((byte) 0, this, z));
        String str3 = q3a.a().c;
        if (str3 != null) {
            str2 = str3 + URLEncoder.encode(str);
        }
        this.P = ao5Var.execute(str2);
    }

    public void setOpenProgress(float f) {
        int i;
        if (Math.abs(this.K - f) > 1.0E-4f) {
            this.K = f;
            if (f <= 1.0E-4f) {
                i = 4;
            } else {
                i = 0;
            }
            if (getImportantForAccessibility() != i) {
                setImportantForAccessibility(i);
            }
            invalidate();
        }
    }

    public void setOpened(boolean z) {
        boolean z2;
        fb fbVar = this.E;
        if (z && fbVar != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.L = z2;
        if (z2) {
            fbVar.a();
        }
    }
}
