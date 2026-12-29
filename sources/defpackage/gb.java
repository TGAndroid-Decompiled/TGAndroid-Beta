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
public final class gb extends FrameLayout {
    public final eb H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public float N;
    public boolean O;
    public xi7 P;
    public gu Q;
    public gu R;
    public AsyncTask S;
    public final jr5 a;
    public boolean b;
    public final qw9 c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final ImageView f;
    public final qw9 h;
    public final ImageView n;
    public final TextView r;
    public final TextView s;
    public final h82 w;
    public final xa x;
    public final ArrayList y;

    public gb(Activity activity) {
        super(activity);
        int i = t9f.w0;
        this.y = new ArrayList();
        this.N = 0.0f;
        setWillNotDraw(false);
        int i2 = t9f.w0;
        d dVar = new d(this, (byte) 5);
        va vaVar = new va(this);
        jr5 jr5Var = new jr5((ule) null);
        this.a = jr5Var;
        xa xaVar = new xa(this, activity, i2, dVar, vaVar, jr5Var);
        this.x = xaVar;
        xaVar.j3.r = false;
        xaVar.setOverScrollMode(2);
        xaVar.setPadding(0, 0, 0, 0);
        addView(xaVar, euh.e(-1, -1, 119));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.e = frameLayout2;
        qw9 X = yle.X(this.K, this.M, 15, 15);
        this.c = X;
        frameLayout2.setBackground(X);
        u0i.b(frameLayout2, 0.04f, 1.25f);
        frameLayout.addView(frameLayout2, euh.d(-1, -2.0f, 7, 12.0f, 0.0f, 12.0f, 15.0f));
        ImageView imageView = new ImageView(activity);
        this.f = imageView;
        frameLayout2.addView(imageView, euh.d(24, 24.0f, 19, 16.0f, 16.0f, 16.0f, 16.0f));
        ImageView imageView2 = new ImageView(activity);
        this.n = imageView2;
        u0i.a(imageView2);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131232118);
        qw9 X2 = yle.X(0, 0, 6, 6);
        this.h = X2;
        imageView2.setBackground(X2);
        frameLayout2.addView(imageView2, euh.d(32, 32.0f, 53, 14.0f, 14.0f, 14.0f, 14.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        frameLayout2.addView(linearLayout, euh.d(-1, -2.0f, 16, 54.0f, 9.0f, 54.0f, 9.0f));
        TextView textView = new TextView(activity);
        this.r = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(nm.o());
        textView.setMaxLines(4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(textView, euh.t(-1, -2, 55, 0, 0, 0, 2));
        TextView textView2 = new TextView(activity);
        this.s = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        linearLayout.addView(textView2, euh.t(-1, -2, 55, 0, 0, 0, 0));
        this.H = new eb(null, i, new b1(this, (byte) 6));
        this.w = new h82(activity, (byte) 1);
        int i3 = yle.yl;
        c(yle.v0(null, i3, false), nm.B(yle.v0(null, i3, false)) >= 0.721f ? -16777216 : -1);
        setOpenProgress(0.0f);
        setImportantForAccessibility(4);
    }

    public static String a(dc7 dc7Var) {
        TLRPC.Message message = dc7Var.k;
        if (message != null) {
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                return messageMedia.webpage.url;
            }
        }
        CharSequence charSequence = dc7Var.v;
        if (charSequence != null && charSequence.length() > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dc7Var.v);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gb.b(android.content.Context, java.lang.String):void");
    }

    public final void c(int i, int i2) {
        float f;
        if (this.I != i) {
            this.I = i;
            invalidate();
        }
        this.L = i2;
        if (nm.B(i) >= 0.721f) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.K = so2.f(nm.V1(0.05f, 0.12f, f), i, i2);
        this.J = i;
        this.M = so2.f(nm.V1(0.12f, 0.22f, f), i, i2);
        int i3 = this.K;
        qw9 qw9Var = this.c;
        yle.G1(qw9Var, i3, false);
        yle.G1(qw9Var, this.M, true);
        this.e.invalidate();
        this.r.setTextColor(i2);
        this.s.setTextColor(yle.q1(0.6f, i2));
        ImageView imageView = this.f;
        if (imageView.getColorFilter() != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        this.n.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        yle.G1(this.h, yle.q1(1.5f, this.M), true);
        int s = yle.s(i, yle.q1(0.05f, i2));
        int s2 = yle.s(i, yle.q1(0.55f, i2));
        jr5 jr5Var = this.a;
        SparseIntArray sparseIntArray = (SparseIntArray) jr5Var.b;
        ((SparseIntArray) jr5Var.b).put(yle.X5, this.J);
        sparseIntArray.put(yle.A6, i2);
        sparseIntArray.put(yle.Y6, s);
        sparseIntArray.put(yle.Z6, s2);
        sparseIntArray.put(yle.A8, yle.q1(0.2f, i2));
        sparseIntArray.put(yle.c6, yle.q1(nm.V1(0.05f, 0.12f, f), i2));
        this.x.n1();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getHeight() * this.N);
        canvas.drawColor(this.J);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.N < 0.3f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        eb ebVar = this.H;
        if (ebVar != null && this.O) {
            ebVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        eb ebVar = this.H;
        if (ebVar != null) {
            ebVar.c();
        }
    }

    public void setInput(String str) {
        AsyncTask asyncTask = this.S;
        String str2 = null;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.S = null;
        }
        ArrayList arrayList = this.y;
        boolean z = !arrayList.isEmpty();
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            xa xaVar = this.x;
            xaVar.j3.O(true);
            if (z != (!arrayList.isEmpty())) {
                xaVar.i3.g1(0, 0);
                return;
            }
            return;
        }
        dp5 dp5Var = new dp5(new ta(this, z, (byte) 0));
        String str3 = a6a.a().c;
        if (str3 != null) {
            str2 = str3 + URLEncoder.encode(str);
        }
        this.S = dp5Var.execute(str2);
    }

    public void setOpenProgress(float f) {
        int i;
        if (Math.abs(this.N - f) > 1.0E-4f) {
            this.N = f;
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
        eb ebVar = this.H;
        if (z && ebVar != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = z2;
        if (z2) {
            ebVar.a();
        }
    }
}
